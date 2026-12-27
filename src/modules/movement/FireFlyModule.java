package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.platform.GlStateManager.DstFactor;
import com.mojang.blaze3d.platform.GlStateManager.SrcFactor;
import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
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
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.render.BuiltBuffer;
import net.minecraft.client.render.VertexFormat.DrawMode;
import org.joml.Matrix4f;

@ModuleInfo(name = "FireFly", category = ModuleCategory.MOVEMENT, desc = "Animated fireflies with glowing trails")
public class FireFlyModule extends ModuleBase {
    private final SliderSetting count = new SliderSetting(this, "Count")
        .min(10.0F)
        .max(300.0F)
        .step(10.0F)
        .defaultValue(100.0F);
    private final SliderSetting speed = new SliderSetting(this, "Speed")
        .min(0.05F)
        .max(0.5F)
        .step(0.05F)
        .defaultValue(0.15F);
    private final SliderSetting spawnRadius = new SliderSetting(this, "Spawn Radius")
        .min(10.0F)
        .max(50.0F)
        .step(5.0F)
        .defaultValue(25.0F);
    private final SliderSetting trailLength = new SliderSetting(this, "Trail Length")
        .min(5.0F)
        .max(40.0F)
        .step(1.0F)
        .defaultValue(20.0F);
    private final ModeSetting colorMode = new ModeSetting(this, "Color Mode");
    private final ModeOption random = new ModeOption(this.colorMode, "Random");
    private final ModeOption theme = new ModeOption(this.colorMode, "Theme");
    private final ModeOption custom = new ModeOption(this.colorMode, "Custom");
    private final ColorSetting customColor = new ColorSetting(this, "Custom Color", this::id_8878)
        .defaultColor(
            new ClientColor(
                255.0F,
                255.0F,
                255.0F,
                255.0F
            )
        );
    private final List<FireFly> fireFlies = new ArrayList<>(300);
    private final Identifier fireflyTexture = Identifier.of("moondlc", "images/particles/firefly.png");
    private final EventListener<TickEvent> tickListener = this::onTick;
    private final EventListener<Render3DEvent> render3DListener = this::onRender3D;
    private static final int id_9694 = -20082759;
    private static final int id_9695 = 1774576820;

    @Override
    public void onEnable() {
        this.fireFlies.clear();
    }

    @Override
    public void onDisable() {
        this.fireFlies.clear();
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
        float u,
        float v,
        float red,
        float green,
        float blue,
        float alpha
    ) {
        float var20 = 0.0F;
        float var21 = 0.0F;
        float var22 = 0.0F;
        float var23 = 0.0F;

        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        var20 = var9 * var13;
        var21 = var9 * var12;
        var22 = var8 * var11 + var21 * var10;
        var23 = -var8 * var10 + var21 * var11;
        buffer.vertex(matrix, (float)var2 + var22, (float)var4 + var20, (float)var6 + var23)
            .texture(u, v)
            .color(red, green, blue, alpha);
    }

    private void onRender3D(Render3DEvent event) {
        this.drawFireFly(event.getMatrices(), event.getTickDelta());
    }

    private void id_9703() {
        if (mc.player != null && mc.world != null) {
            int count = (int)this.count.getValue();

            while (this.fireFlies.size() > count) {
                this.fireFlies.removeFirst();
            }

            Vec3d pos = mc.player.getPos();
            float speed = this.speed.getValue();
            int trailLength = (int)this.trailLength.getValue();
            Iterator iterator = this.fireFlies.iterator();

            while (iterator.hasNext()) {
                FireFly fireFly = (FireFly)iterator.next();
                if (fireFly.id_3865(speed, trailLength, pos)) {
                    iterator.remove();
                }
            }

            while (this.fireFlies.size() < count) {
                this.id_9704();
            }
        } else {
            this.fireFlies.clear();
        }
    }

    private boolean id_8878() {
        return !this.custom.isSelected();
    }

    private void onTick(TickEvent event) {
        this.id_9703();
    }

    private void drawFireFly(
        BufferBuilder buffer, Matrix4f matrix, FireFly fireFly, Vec3d pos, float var5, float var6, float var7, float var8, int var9, float var10, float tickDelta
    ) {
        double var12 = fireFly.vec2.x + (fireFly.vec.x - fireFly.vec2.x) * tickDelta - pos.x;
        double var14 = fireFly.vec2.y + (fireFly.vec.y - fireFly.vec2.y) * tickDelta - pos.y;
        double var16 = fireFly.vec2.z + (fireFly.vec.z - fireFly.vec2.z) * tickDelta - pos.z;
        addBillboard(buffer, matrix, var12, var14, var16, var5, var6, var7, var8, 0.34F, this.withAlpha(var9, var10 * 0.45F));
        addBillboard(buffer, matrix, var12, var14, var16, var5, var6, var7, var8, 0.2F, this.withAlpha(var9, var10));
        addBillboard(buffer, matrix, var12, var14, var16, var5, var6, var7, var8, 0.09F, this.withAlpha(16777215, var10));
    }

    private static void addBillboard(
        BufferBuilder buffer, Matrix4f matrix, double var2, double var4, double var6, float var8, float var9, float var10, float var11, float var12, int var13
    ) {
        float red = (var13 >> 16 & 255) / 255.0F;
        float green = (var13 >> 8 & 255)
            / 255.0F;
        float blue = (var13 & (255)) / 255.0F;
        float alpha = (var13 >> 24 & 255) / 255.0F;
        addVertex(buffer, matrix, var2, var4, var6, -var12, var12, var8, var9, var10, var11, 0.0F, 1.0F, red, green, blue, alpha);
        addVertex(buffer, matrix, var2, var4, var6, var12, var12, var8, var9, var10, var11, 1.0F, 1.0F, red, green, blue, alpha);
        addVertex(buffer, matrix, var2, var4, var6, var12, -var12, var8, var9, var10, var11, 1.0F, 0.0F, red, green, blue, alpha);
        addVertex(buffer, matrix, var2, var4, var6, -var12, -var12, var8, var9, var10, var11, 0.0F, 0.0F, red, green, blue, alpha);
    }

    private void drawFireFly(BufferBuilder buffer, Matrix4f matrix, FireFly fireFly, Vec3d pos, float var5, float var6, float var7, float var8, int var9, float var10) {
        if (fireFly.positions.size() >= 2) {
            int positionCount = fireFly.positions.size();
            int var12 = Math.max(1, (positionCount + 20 - 1) / 20);
            int var13 = 0;

            for (Vec3d position : fireFly.positions) {
                if (var13 % var12 != 0 && var13 != positionCount - 1) {
                    var13++;
                } else {
                    float var16 = (float)(var13 + 1) / positionCount;
                    float var17 = var10 * var16 * 0.55F;
                    if (var17 > 0.01F) {
                        float var18 = 0.03F + 0.12F * var16;
                        addBillboard(
                            buffer,
                            matrix,
                            position.x - pos.x,
                            position.y - pos.y,
                            position.z - pos.z,
                            var5,
                            var6,
                            var7,
                            var8,
                            var18,
                            this.withAlpha(var9, var17)
                        );
                        if (var13 % 4 == 0 && var16 > 0.3F) {
                            for (int i = 0; i < 2; i++) {
                                double var20 = fireFly.count * 31.0 + var13 * 17.0 + i * 91.0;
                                addBillboard(
                                    buffer,
                                    matrix,
                                    position.x - pos.x + Math.sin(var20) * 0.11,
                                    position.y - pos.y + Math.cos(var20 * 1.37) * 0.08,
                                    position.z - pos.z + Math.sin(var20 * 0.77) * 0.11,
                                    var5,
                                    var6,
                                    var7,
                                    var8,
                                    var18 * 0.45F,
                                    this.withAlpha(var9, var17 * 0.55F)
                                );
                            }
                        }
                    }

                    var13++;
                }
            }
        }
    }

    private int id_3693(FireFly fireFly) {
        if (this.theme.isSelected()) {
            return ThemeColorSetting.AutoToolModule().toArgb();
        } else {
            return this.custom.isSelected() ? this.customColor.getColor().toArgb() : fireFly.rgb;
        }
    }

    private void id_9704() {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        if (mc.player != null) {
            ThreadLocalRandom current = ThreadLocalRandom.current();
            double var2 = current.nextDouble(5.0, this.spawnRadius.getValue());
            double var4 = Math.toRadians(current.nextDouble(0.0, 360.0));
            double x = -Math.sin(var4) * var2;
            double z = Math.cos(var4) * var2;
            double y = current.nextDouble(
                -5.0, 10.0
            );
            double speed = this.speed.getValue();
            double var14 = Math.toRadians(current.nextDouble(0.0, 360.0));
            double var16 = Math.toRadians(
                current.nextDouble(
                    -30.0,
                    30.0
                )
            );
            Vec3d position = new Vec3d(
                -Math.sin(var14) * Math.cos(var16) * speed,
                Math.sin(var16) * speed * 0.5,
                Math.cos(var14) * Math.cos(var16) * speed
            );
            Vec3d vec = mc.player.getPos().add(x, y, z);
            this.fireFlies.add(new FireFly(vec, position, this.fireFlies.size(), this.getColor().getRGB()));
        }
    }

    private void drawFireFly(MatrixStack matrices, float tickDelta) {
        if (!this.fireFlies.isEmpty() && mc.gameRenderer != null) {
            Camera camera = mc.gameRenderer.getCamera();
            Vec3d pos = camera.getPos();
            float value = (float)Math.toRadians(-camera.getYaw());
            float value2 = (float)Math.toRadians(camera.getPitch());
            float var7 = MathHelper.sin(value);
            float var8 = MathHelper.cos(value);
            float var9 = MathHelper.sin(value2);
            float var10 = MathHelper.cos(value2);
            Matrix4f positionMatrix = matrices.peek().getPositionMatrix();
            RenderSystem.enableBlend();
            RenderSystem.blendFunc(SrcFactor.SRC_ALPHA, DstFactor.ONE);
            RenderSystem.enableDepthTest();
            RenderSystem.disableCull();
            RenderSystem.depthMask(false);
            RenderSystem.setShader(ShaderProgramKeys.POSITION_TEX_COLOR);
            RenderSystem.setShaderTexture(0, this.fireflyTexture);
            BufferBuilder buffer = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);

            for (FireFly fireFly : this.fireFlies) {
                float var15 = fireFly.id_5491();
                if (!(var15 <= 0.01F)) {
                    int var16 = this.id_3693(fireFly);
                    this.drawFireFly(buffer, positionMatrix, fireFly, pos, var7, var8, var9, var10, var16, var15);
                    this.drawFireFly(buffer, positionMatrix, fireFly, pos, var7, var8, var9, var10, var16, var15, tickDelta);
                }
            }

            BuiltBuffer endNullable = buffer.endNullable();
            if (endNullable != null) {
                BufferRenderer.drawWithGlobalProgram(endNullable);
            }

            RenderSystem.depthMask(true);
            RenderSystem.defaultBlendFunc();
            RenderSystem.enableCull();
            RenderSystem.enableDepthTest();
            RenderSystem.disableBlend();
        }
    }

    private Color getColor() {
        Color hsbColor = null;

        if (!LauncherSession.isTampered()) {
            ThreadLocalRandom current = ThreadLocalRandom.current();
            hsbColor = Color.getHSBColor(
                current.nextFloat(),
                (float)current.nextDouble(
                    0.55, 0.95
                ),
                1.0F
            );
            return hsbColor;
        }

        throw null;
    }

    private int withAlpha(int var1, float var2) {
        int var3 = MathHelper.clamp(Math.round(var2 * 255.0F), 0, 255);
        return var3 << 24 | var1 & 16777215;
    }
}
