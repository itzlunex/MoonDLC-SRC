package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.platform.GlStateManager.DstFactor;
import com.mojang.blaze3d.platform.GlStateManager.SrcFactor;
import com.mojang.blaze3d.systems.RenderSystem;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.gl.ShaderProgramKeys;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.util.Identifier;
import net.minecraft.client.render.Camera;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.render.BuiltBuffer;
import net.minecraft.client.render.VertexFormat.DrawMode;
import org.joml.Matrix4f;
import org.joml.Quaternionf;

@ModuleInfo(name = "3D Cube", category = ModuleCategory.MISC, desc = "Floating 3D cubes around you")
public class M3DCubeModule extends ModuleBase {
    private static M3DCubeModule instance;
    private static Box box = new Box(-0.5, -0.5, -0.5, 0.5, 0.5, 0.5);
    private final SliderSetting maxParticles = new SliderSetting(this, "Max Particles")
        .min(10.0F)
        .max(200.0F)
        .step(10.0F)
        .defaultValue(100.0F);
    private final SliderSetting range = new SliderSetting(this, "Range")
        .min(5.0F)
        .max(40.0F)
        .step(1.0F)
        .defaultValue(20.0F);
    private final SliderSetting size = new SliderSetting(this, "Size")
        .min(0.05F)
        .max(0.5F)
        .step(0.05F)
        .defaultValue(0.2F);
    private final BooleanSetting themeColor = new BooleanSetting(this, "Theme Color").defaultValue(true);
    private final ColorSetting color1 = new ColorSetting(this, "Color 1", this::id_7814)
        .defaultColor(
            new ClientColor(
                255.0F,
                50.0F,
                150.0F,
                255.0F
            )
        );
    private final ColorSetting color2 = new ColorSetting(this, "Color 2", this::isThemeColor)
        .defaultColor(
            new ClientColor(
                50.0F,
                150.0F,
                255.0F,
                255.0F
            )
        );
    private final List<CubeAnimation> cubeAnimations = new ArrayList<>(200);
    private final Quaternionf quaternionf = new Quaternionf();
    private static Identifier bloomTexture = Identifier.of("moondlc", "textures/images/bloom.png");
    private final EventListener<TickEvent> tickListener = this::onTick;
    private final EventListener<Render3DEvent> render3DListener = this::onRender3D;
    private static final int id_7820 = -1860835872;
    private static final int PacketLoggerModule = -1901393332;

    public M3DCubeModule() {
        instance = this;
    }

    @Override
    public void onDisable() {
        this.cubeAnimations.clear();
    }

    private void onRender3D(Render3DEvent event) {
        if (LauncherSession.isTampered()) {
            throw null;
        }

        if (mc.player != null && mc.world != null) {
            MatrixStack matrices = event.getMatrices();
            Camera camera = mc.gameRenderer.getCamera();
            Vec3d pos = camera.getPos();
            float tickDelta = event.getTickDelta();
            int var6 = this.themeColor.isEnabled()
                ? ThemeColorUtil.getCycledColor(0).getRGB()
                : this.color1.getColor().interpolate(this.color2.getColor(), 0.5F).toArgb();
            matrices.push();
            RenderSystem.enableBlend();
            RenderSystem.blendFunc(SrcFactor.SRC_ALPHA, DstFactor.ONE);
            RenderSystem.enableDepthTest();
            RenderSystem.disableCull();
            RenderSystem.depthMask(false);
            RenderSystem.setShaderTexture(0, bloomTexture);
            RenderSystem.setShader(ShaderProgramKeys.POSITION_TEX_COLOR);
            BufferBuilder buffer = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);

            for (CubeAnimation cubeAnimation : this.cubeAnimations) {
                float var10 = 4.0F * cubeAnimation.id_1327;
                double x = cubeAnimation.position.x + (cubeAnimation.position3.x - cubeAnimation.position.x) * tickDelta - pos.x;
                double y = cubeAnimation.position.y + (cubeAnimation.position3.y - cubeAnimation.position.y) * tickDelta - pos.y;
                double z = cubeAnimation.position.z + (cubeAnimation.position3.z - cubeAnimation.position.z) * tickDelta - pos.z;
                matrices.push();
                matrices.translate(x, y, z);
                matrices.multiply(camera.getRotation());
                int var17 = withAlpha(var6, cubeAnimation.id_1328 * 0.4F);
                this.addQuad(matrices, buffer, -var10 / 2.0F, -var10 / 2.0F, var10, var10, var17);
                matrices.pop();
            }

            BuiltBuffer endNullable = buffer.endNullable();
            if (endNullable != null) {
                BufferRenderer.drawWithGlobalProgram(endNullable);
            }

            RenderSystem.depthMask(true);
            RenderSystem.disableBlend();
            RenderSystem.enableCull();
            RenderSystem.disableDepthTest();
            matrices.pop();
            RenderSystem.enableBlend();
            RenderSystem.disableDepthTest();
            RenderSystem.blendFunc(SrcFactor.SRC_ALPHA, DstFactor.ONE);
            RenderSystem.enableDepthTest();
            RenderSystem.disableCull();
            RenderSystem.depthMask(false);
            RenderSystem.setShader(ShaderProgramKeys.POSITION_COLOR);
            BufferBuilder buffer2 = Tessellator.getInstance().begin(DrawMode.DEBUG_LINES, VertexFormats.POSITION_COLOR);

            for (CubeAnimation cubeAnimation : this.cubeAnimations) {
                cubeAnimation.id_1332();
                double x = cubeAnimation.position.x + (cubeAnimation.position3.x - cubeAnimation.position.x) * tickDelta - pos.x;
                double y = cubeAnimation.position.y + (cubeAnimation.position3.y - cubeAnimation.position.y) * tickDelta - pos.y;
                double z = cubeAnimation.position.z + (cubeAnimation.position3.z - cubeAnimation.position.z) * tickDelta - pos.z;
                float var18 = (float)(cubeAnimation.position2.x + (cubeAnimation.position4.x - cubeAnimation.position2.x) * tickDelta);
                float var19 = (float)(cubeAnimation.position2.y + (cubeAnimation.position4.y - cubeAnimation.position2.y) * tickDelta);
                float var20 = (float)(cubeAnimation.position2.z + (cubeAnimation.position4.z - cubeAnimation.position2.z) * tickDelta);
                matrices.push();
                matrices.translate(x, y, z);
                matrices.multiply(this.quaternionf.rotationXYZ(var18, var19, var20));
                matrices.scale(cubeAnimation.id_1327, cubeAnimation.id_1327, cubeAnimation.id_1327);
                int var21 = withAlpha(var6, cubeAnimation.id_1328 * 0.4F);
                int var22 = withAlpha(var6, cubeAnimation.id_1328 * 0.8F);
                this.id_7825(matrices, buffer2, box, var21);
                this.drawBox(matrices, buffer2, box, var22);
                matrices.pop();
            }

            BuiltBuffer endNullable2 = buffer2.endNullable();
            if (endNullable2 != null) {
                BufferRenderer.drawWithGlobalProgram(endNullable2);
            }

            RenderSystem.depthMask(true);
            RenderSystem.defaultBlendFunc();
            RenderSystem.enableCull();
            RenderSystem.enableDepthTest();
            RenderSystem.disableBlend();
        }
    }

    private static boolean id_7827(CubeAnimation cubeAnimation) {
        return cubeAnimation.id_1328 <= 0.0F && cubeAnimation.getAge() >= cubeAnimation.id_1324;
    }

    private void addQuad(MatrixStack matrices, BufferBuilder buffer, float x, float y, float var5, float var6, int var7) {
        float red = (var7 >> 16 & 0xFF) / 255.0F;
        float green = (var7 >> 8 & 0xFF) / 255.0F;
        float blue = (var7 & 0xFF) / 255.0F;
        float alpha = (var7 >> 24 & 0xFF) / 255.0F;
        Matrix4f matrix = matrices.peek().getPositionMatrix();
        buffer.vertex(matrix, x, y + var6, 0.0F).texture(0.0F, 1.0F).color(red, green, blue, alpha);
        buffer.vertex(matrix, x + var5, y + var6, 0.0F).texture(1.0F, 1.0F).color(red, green, blue, alpha);
        buffer.vertex(matrix, x + var5, y, 0.0F).texture(1.0F, 0.0F).color(red, green, blue, alpha);
        buffer.vertex(matrix, x, y, 0.0F).texture(0.0F, 0.0F).color(red, green, blue, alpha);
    }

    private boolean isThemeColor() {
        return this.themeColor.isEnabled();
    }

    public static M3DCubeModule getInstance() {
        return instance;
    }

    private static int withAlpha(int var0, float var1) {
        int var2 = Math.clamp((int)(var1 * 255.0F), 0, 255);
        return var2 << 24 | var0 & 16777215;
    }

    private void onTick(TickEvent event) {
        if (mc.player != null && mc.world != null) {
            this.cubeAnimations.removeIf(M3DCubeModule::id_7827);

            for (CubeAnimation cubeAnimation : this.cubeAnimations) {
                cubeAnimation.id_1334();
            }

            int maxParticles = (int)this.maxParticles.getCurrentValue();
            float range = this.range.getCurrentValue();

            while (this.cubeAnimations.size() < maxParticles) {
                this.cubeAnimations
                    .add(
                        new CubeAnimation(
                            mc.player
                                .getPos()
                                .add(randomBetween(-range, range), randomBetween(0.0, 5.0), randomBetween(-range, range)),
                            Vec3d.ZERO,
                            new Vec3d(
                                randomBetween(-1.0, 1.0),
                                randomBetween(0.0, 2.0),
                                randomBetween(-1.0, 1.0)
                            ),
                            new Vec3d(
                                randomBetween(-1.0, 1.0),
                                randomBetween(-1.0, 1.0),
                                randomBetween(-1.0, 1.0)
                            ),
                            (long)randomBetween(
                                1500.0,
                                4500.0
                            ),
                            this.size.getCurrentValue()
                                + (float)randomBetween(
                                    -0.05,
                                    0.1
                                )
                        )
                    );
            }
        }
    }

    private boolean id_7814() {
        return this.themeColor.isEnabled();
    }

    private void drawBox(MatrixStack matrices, BufferBuilder buffer, Box box, int var4) {
        float red = (var4 >> 16 & 0xFF) / 255.0F;
        float green = (var4 >> 8 & 0xFF) / 255.0F;
        float blue = (var4 & 0xFF) / 255.0F;
        float alpha = (var4 >> 24 & 0xFF) / 255.0F;
        Matrix4f matrix = matrices.peek().getPositionMatrix();
        float x = (float)box.minX;
        float y = (float)box.minY;
        float z = (float)box.minZ;
        float x2 = (float)box.maxX;
        float y2 = (float)box.maxY;
        float z2 = (float)box.maxZ;
        buffer.vertex(matrix, x, y, z).color(red, green, blue, alpha);
        buffer.vertex(matrix, x2, y, z).color(red, green, blue, alpha);
        buffer.vertex(matrix, x2, y, z).color(red, green, blue, alpha);
        buffer.vertex(matrix, x2, y, z2).color(red, green, blue, alpha);
        buffer.vertex(matrix, x2, y, z2).color(red, green, blue, alpha);
        buffer.vertex(matrix, x, y, z2).color(red, green, blue, alpha);
        buffer.vertex(matrix, x, y, z2).color(red, green, blue, alpha);
        buffer.vertex(matrix, x, y, z).color(red, green, blue, alpha);
        buffer.vertex(matrix, x, y2, z).color(red, green, blue, alpha);
        buffer.vertex(matrix, x2, y2, z).color(red, green, blue, alpha);
        buffer.vertex(matrix, x2, y2, z).color(red, green, blue, alpha);
        buffer.vertex(matrix, x2, y2, z2).color(red, green, blue, alpha);
        buffer.vertex(matrix, x2, y2, z2).color(red, green, blue, alpha);
        buffer.vertex(matrix, x, y2, z2).color(red, green, blue, alpha);
        buffer.vertex(matrix, x, y2, z2).color(red, green, blue, alpha);
        buffer.vertex(matrix, x, y2, z).color(red, green, blue, alpha);
        buffer.vertex(matrix, x, y, z).color(red, green, blue, alpha);
        buffer.vertex(matrix, x, y2, z).color(red, green, blue, alpha);
        buffer.vertex(matrix, x2, y, z).color(red, green, blue, alpha);
        buffer.vertex(matrix, x2, y2, z).color(red, green, blue, alpha);
        buffer.vertex(matrix, x2, y, z2).color(red, green, blue, alpha);
        buffer.vertex(matrix, x2, y2, z2).color(red, green, blue, alpha);
        buffer.vertex(matrix, x, y, z2).color(red, green, blue, alpha);
        buffer.vertex(matrix, x, y2, z2).color(red, green, blue, alpha);
    }

    private void id_7825(MatrixStack matrices, BufferBuilder buffer, Box box, int var4) {
        float red = (var4 >> 16 & 0xFF) / 255.0F;
        float green = (var4 >> 8 & 0xFF) / 255.0F;
        float blue = (var4 & 0xFF) / 255.0F;
        float alpha = (var4 >> 24 & 0xFF) / 255.0F;
        Matrix4f matrix = matrices.peek().getPositionMatrix();
        float x = (float)box.minX;
        float y = (float)box.minY;
        float z = (float)box.minZ;
        float x2 = (float)box.maxX;
        float y2 = (float)box.maxY;
        float z2 = (float)box.maxZ;
        buffer.vertex(matrix, x, y, z).color(red, green, blue, alpha);
        buffer.vertex(matrix, x2, y2, z2).color(red, green, blue, alpha);
        buffer.vertex(matrix, x2, y, z).color(red, green, blue, alpha);
        buffer.vertex(matrix, x, y2, z2).color(red, green, blue, alpha);
        buffer.vertex(matrix, x, y, z2).color(red, green, blue, alpha);
        buffer.vertex(matrix, x2, y2, z).color(red, green, blue, alpha);
        buffer.vertex(matrix, x2, y, z2).color(red, green, blue, alpha);
        buffer.vertex(matrix, x, y2, z).color(red, green, blue, alpha);
    }

    private static double randomBetween(double var0, double range) {
        return ThreadLocalRandom.current().nextDouble(var0, range);
    }
}
