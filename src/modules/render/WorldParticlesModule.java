package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.platform.GlStateManager.DstFactor;
import com.mojang.blaze3d.platform.GlStateManager.SrcFactor;
import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.gl.ShaderProgramKeys;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.BuiltBuffer;
import net.minecraft.client.render.VertexFormat.DrawMode;
import org.joml.Matrix4f;
import us.movy.moondlc.Moondlc;

@ModuleInfo(name = "World Particles", category = ModuleCategory.RENDER, desc = "Animated ambient particles with block collisions")
public final class WorldParticlesModule extends ModuleBase {
    private static ParticleTexture[] particleTextures = new ParticleTexture[0];
    private final ModeSetting particleType = new ModeSetting(this, "Particle Type");
    private final ModeOption star = new ModeOption(this.particleType, "Star");
    private final ModeOption heart = new ModeOption(this.particleType, "Heart");
    private final ModeOption bloom = new ModeOption(this.particleType, "Bloom");
    private final ModeOption snowflake = new ModeOption(this.particleType, "Snowflake");
    private final ModeOption spark = new ModeOption(this.particleType, "Spark");
    private final ModeOption rhombus = new ModeOption(this.particleType, "Rhombus");
    private final ModeOption random = new ModeOption(this.particleType, "Random");
    private final SliderSetting amount = new SliderSetting(this, "Amount")
        .min(10.0F)
        .max(300.0F)
        .step(1.0F)
        .defaultValue(90.0F);
    private final SliderSetting size = new SliderSetting(this, "Size")
        .min(0.05F)
        .max(0.75F)
        .step(0.01F)
        .defaultValue(0.22F);
    private final SliderSetting speed = new SliderSetting(this, "Speed")
        .min(0.005F)
        .max(0.12F)
        .step(0.005F)
        .defaultValue(0.03F);
    private final SliderSetting gravity = new SliderSetting(this, "Gravity")
        .min(0.0F)
        .max(0.02F)
        .step(0.001F)
        .defaultValue(0.0F);
    private final SliderSetting lifetime = new SliderSetting(this, "Lifetime")
        .min(3.0F)
        .max(30.0F)
        .step(1.0F)
        .defaultValue(14.0F)
        .suffix("s");
    private final SliderSetting spawnDistance = new SliderSetting(this, "Spawn Distance")
        .min(4.0F)
        .max(32.0F)
        .step(1.0F)
        .defaultValue(13.0F);
    private final SliderSetting maximumDistance = new SliderSetting(this, "Maximum Distance")
        .min(12.0F)
        .max(96.0F)
        .step(1.0F)
        .defaultValue(38.0F);
    private final SliderSetting verticalRange = new SliderSetting(this, "Vertical Range")
        .min(2.0F)
        .max(24.0F)
        .step(1.0F)
        .defaultValue(8.0F);
    private final SliderSetting airResistance = new SliderSetting(this, "Air Resistance")
        .min(0.9F)
        .max(1.0F)
        .step(0.005F)
        .defaultValue(0.985F);
    private final SliderSetting rotationSpeed = new SliderSetting(this, "Rotation Speed")
        .min(0.0F)
        .max(12.0F)
        .step(0.5F)
        .defaultValue(3.5F);
    private final BooleanSetting blockCollision = new BooleanSetting(this, "Block Collision").defaultValue(true);
    private final SliderSetting bounciness = new SliderSetting(this, "Bounciness", this::id_7211)
        .min(0.1F)
        .max(0.95F)
        .step(0.05F)
        .defaultValue(0.62F);
    private final SliderSetting surfaceFriction = new SliderSetting(this, "Surface Friction", this::id_6142)
        .min(0.4F)
        .max(1.0F)
        .step(0.05F)
        .defaultValue(0.82F);
    private final BooleanSetting glow = new BooleanSetting(this, "Glow").defaultValue(true);
    private final SliderSetting glowStrength = new SliderSetting(this, "Glow Strength", this::id_7215)
        .min(0.1F)
        .max(1.0F)
        .step(0.05F)
        .defaultValue(0.45F);
    private final ModeSetting colorMode = new ModeSetting(this, "Color Mode");
    private final ModeOption theme = new ModeOption(this.colorMode, "Theme");
    private final ModeOption custom = new ModeOption(this.colorMode, "Custom");
    private final ModeOption rainbow = new ModeOption(this.colorMode, "Rainbow");
    private final ColorSetting color = new ColorSetting(this, "Color", this::id_7219)
        .defaultColor(
            new ClientColor(
                202.0F,
                167.0F,
                255.0F,
                255.0F
            )
        );
    private final ArrayList<WorldParticle> worldParticles = new ArrayList<>(300);
    private final EventListener<TickEvent> tickListener = this::onTick;
    private final EventListener<Render3DEvent> render3DListener = this::onRender3D;
    private static final int id_7224 = 326353009;
    private static final int id_7225 = -1685967009;

    @Override
    public void onEnable() {
        this.worldParticles.clear();
    }

    @Override
    public void onDisable() {
        this.worldParticles.clear();
    }

    private int Cls_231() {
        int color = 0;

        if (this.theme.isSelected()) {
            color = ThemeColorSetting.AutoToolModule().toArgb();
        } else {
            color = this.color.getColor().toArgb();
        }

        return color;
    }

    private void onRender3D(Render3DEvent event) {
        if (!this.worldParticles.isEmpty()) {
            Camera camera = event.getCamera();
            if (camera != null) {
                Vec3d pos = camera.getPos();
                float value = (float)Math.toRadians(-camera.getYaw());
                float value2 = (float)Math.toRadians(camera.getPitch());
                Matrix4f positionMatrix = event.getMatrices().peek().getPositionMatrix();
                float var7 = MathHelper.sin(value);
                float var8 = MathHelper.cos(value);
                float var9 = MathHelper.sin(value2);
                float var10 = MathHelper.cos(value2);
                int var11 = this.Cls_231();
                long now = System.currentTimeMillis();
                RenderSystem.enableBlend();
                RenderSystem.blendFunc(SrcFactor.SRC_ALPHA, DstFactor.ONE);
                RenderSystem.enableDepthTest();
                RenderSystem.depthMask(false);
                RenderSystem.disableCull();

                try {
                    for (ParticleTexture particleTexture : particleTextures) {
                        this.id_7230(particleTexture.identifier, event.getTickDelta(), pos, positionMatrix, var7, var8, var9, var10, var11, now, particleTexture, 1.0F);
                    }

                    if (this.glow.isEnabled()) {
                        this.id_7230(ParticleTexture.id_0737.identifier, event.getTickDelta(), pos, positionMatrix, var7, var8, var9, var10, var11, now, null, this.glowStrength.getValue());
                    }
                } catch (RuntimeException exception) {
                    Moondlc.LOGGER.error("Unable to render World Particles.", exception);
                } finally {
                    RenderSystem.depthMask(true);
                    RenderSystem.defaultBlendFunc();
                    RenderSystem.enableCull();
                    RenderSystem.disableBlend();
                }
            }
        }
    }

    private static void id_7231(
        BufferBuilder buffer,
        Matrix4f matrix,
        double var2,
        double var4,
        double var6,
        float var8,
        float var9,
        float var10,
        float var11,
        float var12,
        float value,
        int var14
    ) {
        float red = (var14 >>> 16 & 255) / 255.0F;
        float green = (var14 >>> 8 & 255) / 255.0F;
        float blue = (var14 & 255) / 255.0F;
        float alpha = (var14 >>> 24 & 255)
            / 255.0F;
        float var19 = MathHelper.sin(value);
        float var20 = MathHelper.cos(value);
        addVertex(buffer, matrix, var2, var4, var6, -var12, var12, var8, var9, var10, var11, var19, var20, 0.0F, 1.0F, red, green, blue, alpha);
        addVertex(buffer, matrix, var2, var4, var6, var12, var12, var8, var9, var10, var11, var19, var20, 1.0F, 1.0F, red, green, blue, alpha);
        addVertex(buffer, matrix, var2, var4, var6, var12, -var12, var8, var9, var10, var11, var19, var20, 1.0F, 0.0F, red, green, blue, alpha);
        addVertex(buffer, matrix, var2, var4, var6, -var12, -var12, var8, var9, var10, var11, var19, var20, 0.0F, 0.0F, red, green, blue, alpha);
    }

    private boolean id_7211() {
        return !this.blockCollision.isEnabled();
    }

    private void onTick(TickEvent event) {
        this.id_7237();
    }

    private void id_3171(int amount) {
        int var2 = 0;

        var2 = this.worldParticles.size() - 1;
        while (var2 >= amount) {
            this.worldParticles.remove(var2);
            var2--;
        }
    }

    private boolean id_6142() {
        return !this.blockCollision.isEnabled();
    }

    private boolean id_7215() {
        return !this.glow.isEnabled();
    }

    private void id_7237() {
        if (mc.player != null && mc.world != null) {
            try {
                int amount = Math.round(this.amount.getValue());
                this.id_3171(amount);
                double var2 = Math.max(this.maximumDistance.getValue(), this.spawnDistance.getValue() + 2.0);
                double var4 = var2 * var2;
                double speed = this.speed.getValue();
                double var8 = Math.max(0.035, speed * 2.6);
                double gravity = this.gravity.getValue();
                double airResistance = this.airResistance.getValue();
                double rotationSpeed = this.rotationSpeed.getValue();
                int var16 = Math.max(20, Math.round(this.lifetime.getValue() * 20.0F));
                Vec3d pos = mc.player.getPos();
                Iterator iterator = this.worldParticles.iterator();

                while (iterator.hasNext()) {
                    WorldParticle worldParticle = (WorldParticle)iterator.next();
                    if (worldParticle.id_7240(
                        mc.world,
                        mc.player,
                        pos.x,
                        pos.y,
                        pos.z,
                        var4,
                        speed,
                        var8,
                        gravity,
                        airResistance,
                        rotationSpeed,
                        this.blockCollision.isEnabled(),
                        this.bounciness.getValue(),
                        this.surfaceFriction.getValue()
                    )) {
                        iterator.remove();
                    }
                }

                int var22 = amount - this.worldParticles.size();

                for (int i = 0; i < Math.min(var22, 12); i++) {
                    this.id_7241(pos, var16);
                }
            } catch (RuntimeException exception) {
                this.worldParticles.clear();
                Moondlc.LOGGER.error("Unable to update World Particles; the particle cache was cleared.", exception);
            }
        } else {
            this.worldParticles.clear();
        }
    }

    private boolean id_7219() {
        return !this.custom.isSelected();
    }

    private void id_7241(Vec3d pos, int var2) {
        double spawnDistance = 0.0;
        double var6 = 0.0;
        double var8 = 0.0;
        double speed = 0.0;
        double var12 = 0.0;
        double x = 0.0;
        double y = 0.0;
        double z = 0.0;
        double var20 = 0.0;
        double var22 = 0.0;
        double var24 = 0.0;

        if (LauncherSession.isVerified()) {
            ThreadLocalRandom current = ThreadLocalRandom.current();
            spawnDistance = this.spawnDistance.getValue();
            var6 = current.nextDouble(spawnDistance * 0.45, spawnDistance);
            var8 = current.nextDouble(0.0, 6.283185307179586);
            speed = this.speed.getValue();
            var12 = current.nextDouble(0.0, 6.283185307179586);
            x = pos.x + Math.cos(var8) * var6;
            y = pos.y
                + current.nextDouble(
                    2.0,
                    this.verticalRange.getValue() + 2.0
                );
            z = pos.z + Math.sin(var8) * var6;
            var20 = Math.cos(var12) * speed;
            var22 = current.nextDouble(
                -speed * 0.25,
                speed * 0.55
            );
            var24 = Math.sin(var12) * speed;
            this.worldParticles
                .add(
                    new WorldParticle(
                        this.computeParticleTexture(current),
                        x,
                        y,
                        z,
                        var20,
                        var22,
                        var24,
                        current.nextFloat(0.75F, 1.25F),
                        current.nextFloat(0.0F, 360.0F),
                        current.nextFloat(-1.0F, 1.0F),
                        current.nextFloat(0.0F, 6.2831855F),
                        var2
                    )
                );
            return;
        }

        LauncherSession.markUnverified();
        throw null;
    }

    private ParticleTexture computeParticleTexture(ThreadLocalRandom current) {
        ParticleTexture particleTexture = null;

        if (this.random.isSelected()) {
            particleTexture = particleTextures[current.nextInt(particleTextures.length)];
        } else if (this.heart.isSelected()) {
            particleTexture = ParticleTexture.Cls_739;
        } else if (!this.bloom.isSelected()) {
            if (!this.snowflake.isSelected()) {
                if (!this.spark.isSelected()) {
                    if (this.rhombus.isSelected()) {
                        particleTexture = ParticleTexture.id_2756;
                    } else {
                        particleTexture = ParticleTexture.id_2752;
                    }
                } else {
                    particleTexture = ParticleTexture.id_2755;
                }
            } else {
                particleTexture = ParticleTexture.id_2754;
            }
        } else {
            particleTexture = ParticleTexture.id_2753;
        }

        return particleTexture;
    }

    private void id_7230(
        Identifier id,
        float tickDelta,
        Vec3d pos,
        Matrix4f matrix,
        float var5,
        float var6,
        float var7,
        float var8,
        int var9,
        long now,
        ParticleTexture particleTexture,
        float glowStrength
    ) {
        RenderSystem.setShader(ShaderProgramKeys.POSITION_TEX_COLOR);
        RenderSystem.setShaderTexture(0, id);
        BufferBuilder buffer = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);

        for (WorldParticle worldParticle : this.worldParticles) {
            if (particleTexture == null || worldParticle.particleTexture == particleTexture) {
                float var17 = worldParticle.id_7250() * glowStrength;
                if (!(var17 <= 0.01F)) {
                    double var18 = lerp(worldParticle.x22, worldParticle.x2, tickDelta) - pos.x;
                    double var20 = lerp(worldParticle.y22, worldParticle.y2, tickDelta) - pos.y;
                    double var22 = lerp(worldParticle.z22, worldParticle.z2, tickDelta) - pos.z;
                    float var24 = 0.92F + 0.08F * MathHelper.sin(worldParticle.id_7252 * 0.22F + worldParticle.Cls_358);
                    float var25 = this.size.getValue() * worldParticle.id_7253 * var24 * 0.5F;
                    int var26 = this.id_0478(var9, worldParticle, now, var17);
                    id_7231(buffer, matrix, var18, var20, var22, var5, var6, var7, var8, var25, worldParticle.id_7254, var26);
                }
            }
        }

        BuiltBuffer endNullable = buffer.endNullable();
        if (endNullable != null) {
            BufferRenderer.drawWithGlobalProgram(endNullable);
        }
    }

    private int id_0478(int var1, WorldParticle worldParticle, long now, float var5) {
        int var6 = var1;
        if (this.rainbow.isSelected()) {
            float var7 = (worldParticle.Cls_819 + (float)now * 8.0E-5F) % 1.0F;
            var6 = Color.HSBtoRGB(var7, 0.72F, 1.0F);
        }

        int var11 = var6 >>> 24 & 255;
        int var8 = MathHelper.clamp(Math.round(var11 * var5), 0, 255);
        int var15 = var8 << 24 | var6 & 16777215;
        if (LauncherSession.getStateCode() == 0) {
            var15 ^= 65244;
        }

        return var15;
    }

    private static double lerp(double x22, double x2, float tickDelta) {
        return x22 + (x2 - x22) * tickDelta;
    }

    private static void addVertex(
        BufferBuilder buffer,
        Matrix4f matrix,
        double var2,
        double var4,
        double var6,
        float var8,
        float var9,
        float var10,
        float var11,
        float var12,
        float var13,
        float var14,
        float var15,
        float u,
        float v,
        float red,
        float green,
        float blue,
        float alpha
    ) {
        float var22 = var8 * var15 - var9 * var14;
        float var23 = var8 * var14 + var9 * var15;
        float var24 = var23 * var13;
        float var25 = var23 * var12;
        float var26 = var22 * var11 + var25 * var10;
        float var27 = -var22 * var10 + var25 * var11;
        buffer.vertex(matrix, (float)var2 + var26, (float)var4 + var24, (float)var6 + var27)
            .texture(u, v)
            .color(red, green, blue, alpha);
    }
}
