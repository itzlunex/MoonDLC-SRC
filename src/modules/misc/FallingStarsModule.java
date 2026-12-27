package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.platform.GlStateManager.DstFactor;
import com.mojang.blaze3d.platform.GlStateManager.SrcFactor;
import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.gl.ShaderProgramKeys;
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

@ModuleInfo(name = "FallingStars", category = ModuleCategory.MISC, desc = "Falling stars with ground physics")
public class FallingStarsModule extends ModuleBase {
    private static FallingStarsModule instance;
    private final SliderSetting amount = new SliderSetting(this, "Amount")
        .min(5.0F)
        .max(100.0F)
        .step(1.0F)
        .defaultValue(30.0F);
    private final SliderSetting speed = new SliderSetting(this, "Speed")
        .min(1.0F)
        .max(10.0F)
        .step(0.5F)
        .defaultValue(3.0F);
    private final SliderSetting size = new SliderSetting(this, "Size")
        .min(1.0F)
        .max(8.0F)
        .step(0.5F)
        .defaultValue(3.0F);
    private final SliderSetting trail = new SliderSetting(this, "Trail")
        .min(1.0F)
        .max(15.0F)
        .step(1.0F)
        .defaultValue(6.0F);
    private final SliderSetting opacity = new SliderSetting(this, "Opacity")
        .min(50.0F)
        .max(255.0F)
        .step(5.0F)
        .defaultValue(200.0F);
    private final SliderSetting radius = new SliderSetting(this, "Radius")
        .min(5.0F)
        .max(50.0F)
        .step(1.0F)
        .defaultValue(20.0F);
    private final SliderSetting height = new SliderSetting(this, "Height")
        .min(5.0F)
        .max(40.0F)
        .step(1.0F)
        .defaultValue(15.0F);
    private final BooleanSetting physics = new BooleanSetting(this, "Physics").defaultValue(true);
    private final SliderSetting bounciness = new SliderSetting(this, "Bounciness", this::id_1814)
        .min(0.1F)
        .max(0.95F)
        .step(0.05F)
        .defaultValue(0.6F);
    private final SliderSetting friction = new SliderSetting(this, "Friction", this::id_1816)
        .min(0.5F)
        .max(0.99F)
        .step(0.05F)
        .defaultValue(0.85F);
    private final BooleanSetting themeColor = new BooleanSetting(this, "Theme Color").defaultValue(true);
    private final ColorSetting color = new ColorSetting(this, "Color", this::isThemeColor)
        .defaultColor(
            new ClientColor(
                255.0F,
                180.0F,
                255.0F,
                255.0F
            )
        );
    private final BooleanSetting glow = new BooleanSetting(this, "Glow").defaultValue(true);
    private final CopyOnWriteArrayList<FallingStar> fallingStars = new CopyOnWriteArrayList<>();
    private long lastTime = 0L;
    private static Identifier glowTexture = Moondlc.id("images/particles/glow.png");
    private static Identifier starTexture = Moondlc.id("images/particles/star.png");
    private final EventListener<TickEvent> tickListener = this::onTick;
    private final EventListener<Render3DEvent> render3DListener = this::onRender3D;
    private static final int id_1827 = -545131431;
    private static final int id_1828 = 1071413969;

    public FallingStarsModule() {
        instance = this;
    }

    @Override
    public void onDisable() {
        this.fallingStars.clear();
    }

    private void onRender3D(Render3DEvent event) {
        if (!this.fallingStars.isEmpty() && mc.getEntityRenderDispatcher() != null && mc.getEntityRenderDispatcher().camera != null) {
            try {
                MatrixStack matrices = event.getMatrices();
                float tickDelta = event.getTickDelta();
                matrices.push();
                this.addLine(matrices, tickDelta);
                RenderSystem.enableBlend();
                RenderSystem.blendFunc(SrcFactor.SRC_ALPHA, DstFactor.ONE);
                RenderSystem.enableDepthTest();
                RenderSystem.depthMask(false);
                RenderSystem.setShaderTexture(0, glowTexture);
                RenderSystem.setShader(ShaderProgramKeys.POSITION_TEX_COLOR);
                BufferBuilder buffer = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);

                for (FallingStar fallingStar : this.fallingStars) {
                    this.drawFallingStar(matrices, buffer, fallingStar, tickDelta);
                }

                BuiltBuffer endNullable = buffer.endNullable();
                if (endNullable != null) {
                    BufferRenderer.drawWithGlobalProgram(endNullable);
                }

                if (this.glow.isEnabled()) {
                    RenderSystem.setShaderTexture(0, starTexture);
                    RenderSystem.setShader(ShaderProgramKeys.POSITION_TEX_COLOR);
                    BufferBuilder buffer2 = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);

                    for (FallingStar fallingStar : this.fallingStars) {
                        this.id_1834(matrices, buffer2, fallingStar, tickDelta);
                    }

                    BuiltBuffer endNullable2 = buffer2.endNullable();
                    if (endNullable2 != null) {
                        BufferRenderer.drawWithGlobalProgram(endNullable2);
                    }
                }

                RenderSystem.depthMask(true);
                RenderSystem.defaultBlendFunc();
                RenderSystem.disableDepthTest();
                RenderSystem.disableBlend();
                matrices.pop();
            } catch (Exception exception) {
                Moondlc.LOGGER.error("Error rendering FallingStars", exception);
            }
        }
    }

    private boolean isThemeColor() {
        return this.themeColor.isEnabled();
    }

    private boolean id_1816() {
        return !this.physics.isEnabled();
    }

    private void onTick(TickEvent event) {
        if (mc.player != null && mc.world != null) {
            try {
                this.fallingStars.removeIf(FallingStar::id_1839);
                long now = System.currentTimeMillis();
                if (now - this.lastTime > 100L) {
                    this.lastTime = now;
                    int amount = (int)this.amount.getCurrentValue();
                    int var5 = Math.min(amount - this.fallingStars.size(), 3);

                    for (int i = 0; i < var5; i++) {
                        this.id_1841();
                    }
                }

                for (FallingStar fallingStar : this.fallingStars) {
                    fallingStar.id_1842();
                }
            } catch (Exception exception) {
                Moondlc.LOGGER.error("Error in FallingStars tick listener", exception);
            }
        }
    }

    private void id_1841() {
        if (mc.player != null) {
            ThreadLocalRandom current = ThreadLocalRandom.current();
            float radius = this.radius.getCurrentValue();
            float height = this.height.getCurrentValue();
            double x = mc.player.getX() + current.nextDouble(-radius, radius);
            double y = mc.player.getY() + current.nextDouble(height * 0.5, height);
            double z = mc.player.getZ() + current.nextDouble(-radius, radius);
            float speed = this.speed.getCurrentValue();
            float vx = current.nextFloat(-0.02F, 0.02F)
                * speed;
            float vy = -current.nextFloat(0.05F, 0.12F) * speed;
            float vz = current.nextFloat(-0.02F, 0.02F) * speed;
            ClientColor color = this.computeColor(current.nextInt(360));
            float rot = current.nextFloat(0.0F, 360.0F);
            float rotSpeed = current.nextFloat(30.0F, 100.0F)
                * (current.nextBoolean() ? 1 : -1);
            float life = current.nextFloat(3.0F, 7.0F);
            this.fallingStars.add(new FallingStar(this, (float)x, (float)y, (float)z, vx, vy, vz, color, rot, rotSpeed, life));
        }
    }

    private boolean id_1814() {
        return !this.physics.isEnabled();
    }

    private ClientColor computeColor(int var1) {
        ClientColor color = null;

        if (this.themeColor.isEnabled()) {
            color = ClientColor.fromArgb(ThemeColorUtil.getCycledColor(var1).getRGB());
        } else {
            color = this.color.getColor();
        }

        return color;
    }

    private void drawFallingStar(MatrixStack matrices, BufferBuilder buffer, FallingStar fallingStar, float tickDelta) {
        float size = this.size.getCurrentValue();
        float x2 = 0.07F;
        double x = lerp(fallingStar.x, fallingStar.x2, tickDelta) - mc.getEntityRenderDispatcher().camera.getPos().getX();
        double y = lerp(fallingStar.y, fallingStar.y2, tickDelta) - mc.getEntityRenderDispatcher().camera.getPos().getY();
        double z = lerp(fallingStar.z, fallingStar.z2, tickDelta) - mc.getEntityRenderDispatcher().camera.getPos().getZ();
        float var13 = (float)(System.currentTimeMillis() - fallingStar.lastTime) / (fallingStar.life * 1000.0F);
        float var14;
        if (var13 < 0.1F) {
            var14 = var13 / 0.1F;
        } else if (var13 > 0.7F) {
            var14 = Math.max(0.0F, (1.0F - var13) / 0.3F);
        } else {
            var14 = 1.0F;
        }

        var14 *= this.opacity.getCurrentValue() / 255.0F;
        int color = fallingStar.color.toArgb();
        int var16 = color >> 16 & 0xFF;
        int var17 = color >> 8 & 0xFF;
        int var18 = color & 0xFF;
        int var19 = (int)(var14 * 255.0F);
        int argb = var19 << 24 | var16 << 16 | var17 << 8 | var18;
        matrices.push();
        matrices.translate(x, y, z);
        matrices.scale(x2, x2, x2);
        matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(-mc.gameRenderer.getCamera().getYaw()));
        matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(mc.gameRenderer.getCamera().getPitch()));
        matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(fallingStar.rot));
        Matrix4f matrix = matrices.peek().getPositionMatrix();
        float y2 = size / 2.0F;
        buffer.vertex(matrix, -y2, y2, 0.0F).texture(0.0F, 1.0F).color(argb);
        buffer.vertex(matrix, y2, y2, 0.0F).texture(1.0F, 1.0F).color(argb);
        buffer.vertex(matrix, y2, -y2, 0.0F).texture(1.0F, 0.0F).color(argb);
        buffer.vertex(matrix, -y2, -y2, 0.0F).texture(0.0F, 0.0F).color(argb);
        matrices.pop();
    }

    private static double lerp(double x, double x2, double tickDelta) {
        return x + (x2 - x) * tickDelta;
    }

    private void id_1834(MatrixStack matrices, BufferBuilder buffer, FallingStar fallingStar, float tickDelta) {
        float var5 = this.size.getCurrentValue() * 2.5F;
        float x2 = 0.07F;
        double x = lerp(fallingStar.x, fallingStar.x2, tickDelta) - mc.getEntityRenderDispatcher().camera.getPos().getX();
        double y = lerp(fallingStar.y, fallingStar.y2, tickDelta) - mc.getEntityRenderDispatcher().camera.getPos().getY();
        double z = lerp(fallingStar.z, fallingStar.z2, tickDelta) - mc.getEntityRenderDispatcher().camera.getPos().getZ();
        float var13 = (float)(System.currentTimeMillis() - fallingStar.lastTime) / (fallingStar.life * 1000.0F);
        float var14;
        if (var13 < 0.1F) {
            var14 = var13 / 0.1F;
        } else if (var13 > 0.7F) {
            var14 = Math.max(0.0F, (1.0F - var13) / 0.3F);
        } else {
            var14 = 1.0F;
        }

        var14 *= this.opacity.getCurrentValue() / 255.0F * 0.3F;
        int color = fallingStar.color.toArgb();
        int var16 = color >> 16 & 0xFF;
        int var17 = color >> 8 & 0xFF;
        int var18 = color & 0xFF;
        int var19 = (int)(var14 * 255.0F);
        int argb = var19 << 24 | var16 << 16 | var17 << 8 | var18;
        matrices.push();
        matrices.translate(x, y, z);
        matrices.scale(x2, x2, x2);
        matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(-mc.gameRenderer.getCamera().getYaw()));
        matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(mc.gameRenderer.getCamera().getPitch()));
        Matrix4f matrix = matrices.peek().getPositionMatrix();
        float y2 = var5 / 2.0F;
        buffer.vertex(matrix, -y2, y2, 0.0F).texture(0.0F, 1.0F).color(argb);
        buffer.vertex(matrix, y2, y2, 0.0F).texture(1.0F, 1.0F).color(argb);
        buffer.vertex(matrix, y2, -y2, 0.0F).texture(1.0F, 0.0F).color(argb);
        buffer.vertex(matrix, -y2, -y2, 0.0F).texture(0.0F, 0.0F).color(argb);
        matrices.pop();
    }

    private void addLine(MatrixStack matrices, float tickDelta) {
        RenderSystem.enableBlend();
        RenderSystem.blendFunc(SrcFactor.SRC_ALPHA, DstFactor.ONE);
        RenderSystem.setShader(ShaderProgramKeys.POSITION_COLOR);
        RenderSystem.enableDepthTest();
        RenderSystem.depthMask(false);

        for (FallingStar fallingStar : this.fallingStars) {
            if (!fallingStar.valueses.isEmpty()) {
                float var5 = (float)(System.currentTimeMillis() - fallingStar.lastTime) / (fallingStar.life * 1000.0F);
                float var6;
                if (var5 < 0.1F) {
                    var6 = var5 / 0.1F;
                } else if (var5 > 0.7F) {
                    var6 = Math.max(0.0F, (1.0F - var5) / 0.3F);
                } else {
                    var6 = 1.0F;
                }

                var6 *= this.opacity.getCurrentValue() / 255.0F;
                BufferBuilder buffer = Tessellator.getInstance().begin(DrawMode.DEBUG_LINE_STRIP, VertexFormats.POSITION_COLOR);

                for (int i = 0; i < fallingStar.valueses.size(); i++) {
                    float[] valueses = (float[])fallingStar.valueses.get(i);
                    double x = valueses[0] - mc.getEntityRenderDispatcher().camera.getPos().getX();
                    double y = valueses[1] - mc.getEntityRenderDispatcher().camera.getPos().getY();
                    double z = valueses[2] - mc.getEntityRenderDispatcher().camera.getPos().getZ();
                    float var16 = var6 * ((float)(i + 1) / fallingStar.valueses.size()) * 0.7F;
                    int color = fallingStar.color.toArgb();
                    int var18 = color >> 16 & 0xFF;
                    int var19 = color >> 8 & 0xFF;
                    int var20 = color & 0xFF;
                    int var21 = (int)(var16 * 255.0F);
                    int argb = var21 << 24 | var18 << 16 | var19 << 8 | var20;
                    Matrix4f positionMatrix = matrices.peek().getPositionMatrix();
                    buffer.vertex(positionMatrix, (float)x, (float)y, (float)z).color(argb);
                }

                double x = lerp(fallingStar.x, fallingStar.x2, tickDelta) - mc.getEntityRenderDispatcher().camera.getPos().getX();
                double y = lerp(fallingStar.y, fallingStar.y2, tickDelta) - mc.getEntityRenderDispatcher().camera.getPos().getY();
                double z = lerp(fallingStar.z, fallingStar.z2, tickDelta) - mc.getEntityRenderDispatcher().camera.getPos().getZ();
                int color = fallingStar.color.toArgb();
                int var15 = color >> 16 & 0xFF;
                int var29 = color >> 8 & 0xFF;
                int var30 = color & 0xFF;
                int var31 = (int)(var6 * 255.0F);
                int argb = var31 << 24 | var15 << 16 | var29 << 8 | var30;
                buffer.vertex(matrices.peek().getPositionMatrix(), (float)x, (float)y, (float)z).color(argb);
                BuiltBuffer endNullable = buffer.endNullable();
                if (endNullable != null) {
                    BufferRenderer.drawWithGlobalProgram(endNullable);
                }
            }
        }

        RenderSystem.defaultBlendFunc();
    }

    public static FallingStarsModule getInstance() {
        return instance;
    }
}
