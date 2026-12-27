package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.platform.GlStateManager.DstFactor;
import com.mojang.blaze3d.platform.GlStateManager.SrcFactor;
import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.gl.ShaderProgramKeys;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.util.Identifier;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.client.render.BuiltBuffer;
import net.minecraft.client.render.VertexFormat.DrawMode;
import org.joml.Matrix4f;
import us.movy.moondlc.Moondlc;

@ModuleInfo(name = "Comets", category = ModuleCategory.MOVEMENT, desc = "Horizontal comet streaks flying across the sky")
public class CometsModule extends ModuleBase {
    private static CometsModule instance;
    private final SliderSetting amount = new SliderSetting(this, "Amount")
        .min(1.0F)
        .max(50.0F)
        .step(1.0F)
        .defaultValue(8.0F);
    private final SliderSetting speed = new SliderSetting(this, "Speed")
        .min(0.5F)
        .max(8.0F)
        .step(0.1F)
        .defaultValue(2.5F);
    private final SliderSetting lifetime = new SliderSetting(this, "Lifetime")
        .min(1.0F)
        .max(15.0F)
        .step(0.5F)
        .defaultValue(5.0F);
    private final ModeSetting direction = new ModeSetting(this, "Direction");
    private final ModeOption north = new ModeOption(this.direction, "North");
    private final ModeOption south = new ModeOption(this.direction, "South");
    private final ModeOption east = new ModeOption(this.direction, "East");
    private final ModeOption west = new ModeOption(this.direction, "West");
    private final ModeOption northEast = new ModeOption(this.direction, "North-East");
    private final ModeOption northWest = new ModeOption(this.direction, "North-West");
    private final ModeOption southEast = new ModeOption(this.direction, "South-East");
    private final ModeOption southWest = new ModeOption(this.direction, "South-West");
    private final SliderSetting baseHeight = new SliderSetting(this, "Base Height")
        .min(5.0F)
        .max(60.0F)
        .step(1.0F)
        .defaultValue(20.0F);
    private final SliderSetting heightVariance = new SliderSetting(this, "Height Variance")
        .min(0.0F)
        .max(20.0F)
        .step(0.5F)
        .defaultValue(5.0F);
    private final SliderSetting spawnRadius = new SliderSetting(this, "Spawn Radius")
        .min(10.0F)
        .max(80.0F)
        .step(1.0F)
        .defaultValue(40.0F);
    public final SliderSetting trailLength = new SliderSetting(this, "Trail Length")
        .min(5.0F)
        .max(80.0F)
        .step(1.0F)
        .defaultValue(35.0F);
    private final SliderSetting trailWidth = new SliderSetting(this, "Trail Width")
        .min(0.01F)
        .max(0.3F)
        .step(0.005F)
        .defaultValue(0.06F);
    private final SliderSetting headSize = new SliderSetting(this, "Head Size")
        .min(0.5F)
        .max(6.0F)
        .step(0.25F)
        .defaultValue(2.5F);
    private final BooleanSetting headGlow = new BooleanSetting(this, "Head Glow").defaultValue(true);
    private final SliderSetting opacity = new SliderSetting(this, "Opacity")
        .min(50.0F)
        .max(255.0F)
        .step(5.0F)
        .defaultValue(220.0F);
    private final BooleanSetting themeColor = new BooleanSetting(this, "Theme Color").defaultValue(true);
    private final ColorSetting color = new ColorSetting(this, "Color", this::isThemeColor)
        .defaultColor(
            new ClientColor(
                200.0F,
                220.0F,
                255.0F,
                255.0F
            )
        );
    private final CopyOnWriteArrayList<Comet> comets = new CopyOnWriteArrayList<>();
    private long lastTime = 0L;
    private static Identifier starTexture = Moondlc.id("images/star.png");
    private static Identifier bloomTexture = Moondlc.id("images/bloom.png");
    private final EventListener<TickEvent> tickListener = this::onTick;
    private final EventListener<Render3DEvent> render3DListener = this::onRender3D;
    private static final int id_9825 = 1998841418;
    private static final int id_8344 = -634657710;

    public CometsModule() {
        instance = this;
    }

    @Override
    public void onDisable() {
        this.comets.clear();
    }

    private float id_11358() {
        if (this.north.isSelected()) {
            return -1.0F;
        } else if (this.south.isSelected()) {
            return 1.0F;
        } else if (this.east.isSelected()) {
            return 0.0F;
        } else if (this.west.isSelected()) {
            return 0.0F;
        } else if (this.northEast.isSelected()) {
            return -0.7071F;
        } else if (this.northWest.isSelected()) {
            return -0.7071F;
        } else if (this.southEast.isSelected()) {
            return 0.7071F;
        } else {
            return this.southWest.isSelected() ? 0.7071F : -1.0F;
        }
    }

    private void onRender3D(Render3DEvent event) {
        if (!this.comets.isEmpty()) {
            if (mc.getEntityRenderDispatcher() != null && mc.getEntityRenderDispatcher().camera != null) {
                MatrixStack matrices = event.getMatrices();
                matrices.push();

                try {
                    float tickDelta = event.getTickDelta();
                    Vec3d pos = mc.getEntityRenderDispatcher().camera.getPos();
                    RenderSystem.disableCull();
                    this.addQuad(matrices, tickDelta, pos);
                    RenderSystem.enableBlend();
                    RenderSystem.blendFunc(SrcFactor.SRC_ALPHA, DstFactor.ONE);
                    RenderSystem.enableDepthTest();
                    RenderSystem.depthMask(false);
                    RenderSystem.setShaderTexture(0, bloomTexture);
                    RenderSystem.setShader(ShaderProgramKeys.POSITION_TEX_COLOR);
                    BufferBuilder buffer = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);

                    for (Comet comet : this.comets) {
                        this.drawComet(matrices, buffer, comet, tickDelta, pos);
                    }

                    BuiltBuffer endNullable = buffer.endNullable();
                    if (endNullable != null) {
                        BufferRenderer.drawWithGlobalProgram(endNullable);
                    }

                    if (this.headGlow.isEnabled()) {
                        RenderSystem.setShaderTexture(0, starTexture);
                        RenderSystem.setShader(ShaderProgramKeys.POSITION_TEX_COLOR);
                        BufferBuilder buffer2 = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);

                        for (Comet comet : this.comets) {
                            this.id_11361(matrices, buffer2, comet, tickDelta, pos);
                        }

                        BuiltBuffer endNullable2 = buffer2.endNullable();
                        if (endNullable2 != null) {
                            BufferRenderer.drawWithGlobalProgram(endNullable2);
                        }
                    }
                } catch (Exception exception) {
                    Moondlc.LOGGER.error("Error rendering Comets", exception);
                } finally {
                    RenderSystem.depthMask(true);
                    RenderSystem.defaultBlendFunc();
                    RenderSystem.disableDepthTest();
                    RenderSystem.enableCull();
                    RenderSystem.disableBlend();
                    matrices.pop();
                }
            }
        }
    }

    private void id_11362() {
        float spawnRadius = 0.0F;
        float heightVariance = 0.0F;
        float baseHeight = 0.0F;
        float var5 = 0.0F;
        float var6 = 0.0F;
        float var7 = 0.0F;
        float var8 = 0.0F;
        float var9 = 0.0F;
        float var10 = 0.0F;
        double var11 = 0.0;
        double var13 = 0.0;
        double var15 = 0.0;
        float speed = 0.0F;
        float var18 = 0.0F;
        float var19 = 0.0F;
        float var20 = 0.0F;
        float var22 = 0.0F;

        if (mc.player == null) {
            return;
        }

        ThreadLocalRandom current = ThreadLocalRandom.current();
        spawnRadius = this.spawnRadius.getCurrentValue();
        heightVariance = this.heightVariance.getCurrentValue();
        baseHeight = this.baseHeight.getCurrentValue();
        var5 = this.id_11363();
        var6 = this.id_11358();
        var7 = -var6;
        var8 = var5;
        var9 = current.nextFloat(-spawnRadius, spawnRadius);
        var10 = current.nextFloat(spawnRadius * 0.3F, spawnRadius);
        var11 = mc.player.getX() - var5 * var10 + var7 * var9;
        var13 = mc.player.getZ() - var6 * var10 + var8 * var9;
        var15 = mc.player.getY() + baseHeight + current.nextDouble((double)(-heightVariance), (double)heightVariance);
        speed = this.speed.getCurrentValue();
        var18 = var5
            * speed
            * current.nextFloat(0.08F, 0.14F);
        var19 = var6 * speed * current.nextFloat(0.08F, 0.14F);
        var20 = current.nextFloat(-0.002F, 0.002F);
        ClientColor color = this.computeColor(current.nextInt(360));
        var22 = this.lifetime.getCurrentValue() + current.nextFloat(-0.5F, 0.5F);
        this.comets.add(new Comet(this, (float)var11, (float)var15, (float)var13, var18, var20, var19, color, Math.max(1.0F, var22)));
    }

    private boolean isThemeColor() {
        return this.themeColor.isEnabled();
    }

    private void onTick(TickEvent event) {
        if (mc.player != null && mc.world != null) {
            try {
                this.comets.removeIf(Comet::id_3363);
                long now = System.currentTimeMillis();
                if (now - this.lastTime > 150L) {
                    this.lastTime = now;
                    int amount = (int)this.amount.getCurrentValue();
                    int var5 = Math.min(amount - this.comets.size(), 2);

                    for (int i = 0; i < var5; i++) {
                        this.id_11362();
                    }
                }

                for (Comet comet : this.comets) {
                    comet.Cls_722();
                }
            } catch (Exception exception) {
                Moondlc.LOGGER.error("Error in Comets tick", exception);
            }
        }
    }

    private float id_11363() {
        if (this.north.isSelected()) {
            return 0.0F;
        } else if (this.south.isSelected()) {
            return 0.0F;
        } else if (this.east.isSelected()) {
            return 1.0F;
        } else if (this.west.isSelected()) {
            return -1.0F;
        } else if (this.northEast.isSelected()) {
            return 0.7071F;
        } else if (this.northWest.isSelected()) {
            return -0.7071F;
        } else if (this.southEast.isSelected()) {
            return 0.7071F;
        } else {
            return this.southWest.isSelected() ? -0.7071F : 0.0F;
        }
    }

    private void addQuad(MatrixStack matrices, float tickDelta, Vec3d pos) {
        RenderSystem.enableBlend();
        RenderSystem.blendFunc(SrcFactor.SRC_ALPHA, DstFactor.ONE);
        RenderSystem.setShader(ShaderProgramKeys.POSITION_COLOR);
        RenderSystem.enableDepthTest();
        RenderSystem.depthMask(false);
        float trailWidth = this.trailWidth.getCurrentValue();

        for (Comet comet : this.comets) {
            if (comet.list.size() >= 2) {
                float age = comet.getAge();
                float var8 = getFade(age) * (this.opacity.getCurrentValue() / 255.0F);
                if (!(var8 <= 0.001F)) {
                    int listCount = comet.list.size();
                    int var10 = comet.color.toArgb() >> 16 & 0xFF;
                    int var11 = comet.color.toArgb() >> 8 & 0xFF;
                    int var12 = comet.color.toArgb() & 0xFF;
                    BufferBuilder buffer = Tessellator.getInstance().begin(DrawMode.TRIANGLE_STRIP, VertexFormats.POSITION_COLOR);
                    Matrix4f matrix = matrices.peek().getPositionMatrix();

                    for (int i = 0; i < listCount; i++) {
                        float[] list = (float[])comet.list.get(i);
                        float x = list[0] - (float)pos.x;
                        float var18 = list[1] - (float)pos.y;
                        float z = list[2] - (float)pos.z;
                        float var20 = (float)(i + 1) / listCount;
                        float var21 = var8 * var20 * var20;
                        float var22 = trailWidth * var20;
                        int var23 = Math.min(255, (int)(var21 * 255.0F));
                        int argb = var23 << 24 | var10 << 16 | var11 << 8 | var12;
                        buffer.vertex(matrix, x, var18 + var22, z).color(argb);
                        buffer.vertex(matrix, x, var18 - var22, z).color(argb);
                    }

                    float x = lerp(comet.id_3350, comet.id_3347, tickDelta) - (float)pos.x;
                    float var26 = lerp(comet.id_3351, comet.id_3348, tickDelta) - (float)pos.y;
                    float z = lerp(comet.id_3352, comet.id_3349, tickDelta) - (float)pos.z;
                    int var28 = Math.min(255, (int)(var8 * 255.0F));
                    int argb = var28 << 24 | var10 << 16 | var11 << 8 | var12;
                    buffer.vertex(matrix, x, var26 + trailWidth, z).color(argb);
                    buffer.vertex(matrix, x, var26 - trailWidth, z).color(argb);
                    BuiltBuffer endNullable = buffer.endNullable();
                    if (endNullable != null) {
                        BufferRenderer.drawWithGlobalProgram(endNullable);
                    }
                }
            }
        }

        RenderSystem.defaultBlendFunc();
    }

    private static float getFade(float age) {
        float var1 = 0.0F;

        if (!(age < 0.1F)) {
            if (!(age > 0.75F)) {
                var1 = 1.0F;
            } else {
                var1 = Math.max(0.0F, (1.0F - age) / 0.25F);
            }
        } else {
            var1 = age / 0.1F;
        }

        return var1;
    }

    private static float lerp(float var0, float var1, float tickDelta) {
        float var3 = 0.0F;

        if (!LauncherSession.isTampered()) {
            var3 = var0 + (var1 - var0) * tickDelta;
            return var3;
        }

        throw null;
    }

    private void drawComet(MatrixStack matrices, BufferBuilder buffer, Comet comet, float tickDelta, Vec3d pos) {
        float headSize = this.headSize.getCurrentValue();
        float x2 = 0.07F;
        float x = lerp(comet.id_3350, comet.id_3347, tickDelta) - (float)pos.x;
        float y = lerp(comet.id_3351, comet.id_3348, tickDelta) - (float)pos.y;
        float z = lerp(comet.id_3352, comet.id_3349, tickDelta) - (float)pos.z;
        float age = comet.getAge();
        float var12 = getFade(age) * (this.opacity.getCurrentValue() / 255.0F);
        if (!(var12 <= 0.001F)) {
            int color = comet.color.toArgb();
            int var14 = color >> 16 & 0xFF;
            int var15 = color >> 8 & 0xFF;
            int var16 = color & 0xFF;
            int var17 = (int)(var12 * 255.0F);
            int argb = var17 << 24 | var14 << 16 | var15 << 8 | var16;
            matrices.push();
            matrices.translate(x, y, z);
            matrices.scale(x2, x2, x2);
            matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(-mc.gameRenderer.getCamera().getYaw()));
            matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(mc.gameRenderer.getCamera().getPitch()));
            Matrix4f matrix = matrices.peek().getPositionMatrix();
            float y2 = headSize / 2.0F;
            buffer.vertex(matrix, -y2, y2, 0.0F).texture(0.0F, 1.0F).color(argb);
            buffer.vertex(matrix, y2, y2, 0.0F).texture(1.0F, 1.0F).color(argb);
            buffer.vertex(matrix, y2, -y2, 0.0F).texture(1.0F, 0.0F).color(argb);
            buffer.vertex(matrix, -y2, -y2, 0.0F).texture(0.0F, 0.0F).color(argb);
            matrices.pop();
        }
    }

    private ClientColor computeColor(int var1) {
        ClientColor color = null;

        if (LauncherSession.isTampered()) {
            throw null;
        }

        if (!this.themeColor.isEnabled()) {
            color = this.color.getColor();
        } else {
            color = ClientColor.fromArgb(ThemeColorUtil.getCycledColor(var1).getRGB());
        }

        return color;
    }

    private void id_11361(MatrixStack matrices, BufferBuilder buffer, Comet comet, float tickDelta, Vec3d pos) {
        float var6 = this.headSize.getCurrentValue() * 3.0F;
        float x2 = 0.07F;
        float x = lerp(comet.id_3350, comet.id_3347, tickDelta) - (float)pos.x;
        float y = lerp(comet.id_3351, comet.id_3348, tickDelta) - (float)pos.y;
        float z = lerp(comet.id_3352, comet.id_3349, tickDelta) - (float)pos.z;
        float age = comet.getAge();
        float var12 = getFade(age) * (this.opacity.getCurrentValue() / 255.0F) * 0.35F;
        if (!(var12 <= 0.001F)) {
            int color = comet.color.toArgb();
            int var14 = color >> 16 & 0xFF;
            int var15 = color >> 8 & 0xFF;
            int var16 = color & 0xFF;
            int var17 = (int)(var12 * 255.0F);
            int argb = var17 << 24 | var14 << 16 | var15 << 8 | var16;
            matrices.push();
            matrices.translate(x, y, z);
            matrices.scale(x2, x2, x2);
            matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(-mc.gameRenderer.getCamera().getYaw()));
            matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(mc.gameRenderer.getCamera().getPitch()));
            Matrix4f matrix = matrices.peek().getPositionMatrix();
            float y2 = var6 / 2.0F;
            buffer.vertex(matrix, -y2, y2, 0.0F).texture(0.0F, 1.0F).color(argb);
            buffer.vertex(matrix, y2, y2, 0.0F).texture(1.0F, 1.0F).color(argb);
            buffer.vertex(matrix, y2, -y2, 0.0F).texture(1.0F, 0.0F).color(argb);
            buffer.vertex(matrix, -y2, -y2, 0.0F).texture(0.0F, 0.0F).color(argb);
            matrices.pop();
        }
    }

    public static CometsModule getInstance() {
        return instance;
    }
}
