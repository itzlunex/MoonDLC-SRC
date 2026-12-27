package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.platform.GlStateManager.DstFactor;
import com.mojang.blaze3d.platform.GlStateManager.SrcFactor;
import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import net.minecraft.client.gl.ShaderProgramKeys;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Items;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.client.render.BuiltBuffer;
import net.minecraft.client.render.VertexFormat.DrawMode;
import org.joml.Matrix4f;
import org.lwjgl.opengl.GL11;
import us.movy.moondlc.Moondlc;

@ModuleInfo(name = "Wings", category = ModuleCategory.RENDER, desc = "Translucent wings behind your back")
public class WingsModule extends ModuleBase {
    private static WingsModule instance;
    private static WingPoint[] wingPoints = new WingPoint[] {
        new WingPoint(0.08F, 0.10F, 0.88F),
        new WingPoint(0.28F, 0.34F, 0.78F),
        new WingPoint(0.56F, 0.82F, 0.62F),
        new WingPoint(0.86F, 0.30F, 0.52F),
        new WingPoint(1.14F, 0.46F, 0.40F),
        new WingPoint(1.24F, 0.04F, 0.30F),
        new WingPoint(1.02F, -0.18F, 0.28F),
        new WingPoint(1.18F, -0.64F, 0.22F),
        new WingPoint(0.86F, -0.46F, 0.20F),
        new WingPoint(0.80F, -0.98F, 0.14F),
        new WingPoint(0.54F, -0.74F, 0.16F),
        new WingPoint(0.30F, -1.16F, 0.12F),
        new WingPoint(0.10F, -0.54F, 0.18F),
    };
    public final MultiSelectSetting showTo = new MultiSelectSetting(this, "Show To");
    public final MultiSelectOption self = new MultiSelectOption(this.showTo, "Self").select();
    public final MultiSelectOption friends = new MultiSelectOption(this.showTo, "Friends").select();
    public final MultiSelectOption others = new MultiSelectOption(this.showTo, "Others");
    private final SliderSetting size = new SliderSetting(this, "Size")
        .min(0.75F)
        .max(1.35F)
        .step(0.05F)
        .defaultValue(1.0F);
    private final BooleanSetting themeColor = new BooleanSetting(this, "Theme Color").defaultValue(true);
    private final ColorSetting color1 = new ColorSetting(this, "Color 1", this::id_3737)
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
    private float id_3740;
    private boolean Cls_215;
    private final EventListener<Render3DEvent> render3DListener = this::onRender3D;
    private static final int id_3741 = -2119119841;
    private static final int id_3742 = 293139449;

    public WingsModule() {
        instance = this;
    }

    @Override
    public void onDisable() {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        this.Cls_215 = false;
        super.onDisable();
    }

    private float id_3072(PlayerEntity player, float delta) {
        float var3 = 0.0F;
        float var4 = 0.0F;

        block1: {
            var3 = MathHelper.lerpAngleDegrees(delta, player.prevBodyYaw, player.bodyYaw);
            if (player == mc.player) {
                if (this.Cls_215) {
                    if (!(player.age < 2)) {
                        this.id_3740 = id_3797(this.id_3740, var3, 14.0F);
                        var4 = this.id_3740;
                        break block1;
                    }
                }

                this.id_3740 = var3;
                this.Cls_215 = true;
                var4 = this.id_3740;
            } else {
                var4 = var3;
            }
        }

        return var4;
    }

    private int toArgb(int argb) {
        return ClientColor.fromArgb(argb).interpolate(new ClientColor(
                    255.0F,
                    255.0F,
                    255.0F,
                    255.0F
                ), 0.55F).toArgb();
    }

    private boolean isOf(PlayerEntity player) {
        return player.getEquippedStack(EquipmentSlot.CHEST).isOf(Items.ELYTRA);
    }

    private void render(MatrixStack matrices, float var2, float var3, int var4, int argb) {
        Matrix4f positionMatrix = matrices.peek().getPositionMatrix();
        BufferBuilder buffer = Tessellator.getInstance().begin(DrawMode.TRIANGLES, VertexFormats.POSITION_COLOR);

        for (int i = 0; i < wingPoints.length; i++) {
            WingPoint wingPoint = wingPoints[i];
            WingPoint wingPoint2 = wingPoints[(i + 1) % wingPoints.length];
            this.color(buffer, positionMatrix, 0.0F, 0.0F, 0.0F, var4);
            this.color(buffer, positionMatrix, var2 * wingPoint.id_3754 * var3, wingPoint.id_3755 * var3, 0.0F, this.multiplyAlpha(argb, wingPoint.Cls_035));
            this.color(buffer, positionMatrix, var2 * wingPoint2.id_3754 * var3, wingPoint2.id_3755 * var3, 0.0F, this.multiplyAlpha(argb, wingPoint2.Cls_035));
        }

        BuiltBuffer endNullable = buffer.endNullable();
        if (endNullable != null) {
            BufferRenderer.drawWithGlobalProgram(endNullable);
        }
    }

    private boolean isThemeColor() {
        return this.themeColor.isEnabled();
    }

    private void drawPlayer(MatrixStack matrices, PlayerEntity player, float delta, Vec3d pos) {
        double x = MathHelper.lerp(delta, player.prevX, player.getX()) - pos.x;
        double y = MathHelper.lerp(delta, player.prevY, player.getY()) - pos.y;
        double z = MathHelper.lerp(delta, player.prevZ, player.getZ()) - pos.z;
        float var11 = this.id_3072(player, delta);
        float speed = MathHelper.clamp(player.limbAnimator.getSpeed(delta), 0.0F, 1.0F);
        WingFeather wingFeather = this.computeWingFeather(player, delta);
        if (wingFeather != null) {
            float var14 = (float)Math.sin((player.age + delta) * wingFeather.id_3759) * wingFeather.id_3760;
            float var15 = (8.0F + var14 + speed * wingFeather.id_0262) * wingFeather.id_3761;
            float x2 = this.size.getCurrentValue() * wingFeather.id_3762;
            int argb = this.computeRgb();
            int argb3 = this.id_3764(argb);
            int argb4 = this.toArgb(argb);
            int argb2 = argb;
            matrices.push();
            matrices.translate(x, y, z);
            matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(180.0F - var11));
            if (wingFeather.id_1580 != 0.0F || wingFeather.id_3765 != 0.0F) {
                matrices.translate(0.0F, wingFeather.id_1580, wingFeather.id_3765);
            }

            if (wingFeather.id_3766 != 0.0F) {
                matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(wingFeather.id_3766));
            }

            if (wingFeather.id_3767 != 0.0F) {
                matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(wingFeather.id_3767));
            }

            matrices.translate(0.0F, wingFeather.id_3768, wingFeather.id_1975);
            matrices.scale(x2, x2, x2);
            this.drawWingFeather(matrices, -1.0F, var15, argb, argb3, argb4, argb2, wingFeather);
            this.drawWingFeather(matrices, 1.0F, var15, argb, argb3, argb4, argb2, wingFeather);
            matrices.pop();
        }
    }

    private void color(BufferBuilder buffer, Matrix4f matrix, float x, float y, float z, int var6) {
        buffer.vertex(matrix, x, y, z)
            .color(
                (var6 >> 16 & 255) / 255.0F,
                (var6 >> 8 & 255) / 255.0F,
                (var6 & 255) / 255.0F,
                (var6 >> 24 & 255) / 255.0F
            );
    }

    private void onRender3D(Render3DEvent event) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        if (mc.player != null && mc.world != null && mc.gameRenderer != null) {
            MatrixStack matrices = event.getMatrices();
            float tickDelta = event.getTickDelta();
            Vec3d pos = mc.gameRenderer.getCamera().getPos();
            matrices.push();
            RenderSystem.enableBlend();
            RenderSystem.disableCull();
            RenderSystem.enableDepthTest();
            RenderSystem.depthMask(false);
            RenderSystem.setShader(ShaderProgramKeys.POSITION_COLOR);
            if (this.showTo.isSelected("Self") && !mc.options.getPerspective().isFirstPerson() && mc.player.isAlive() && !this.isOf(mc.player)) {
                try {
                    this.drawPlayer(matrices, mc.player, tickDelta, pos);
                } catch (Exception exception) {
                }
            }

            for (Entity player2 : mc.world.getEntities()) {
                if (player2 instanceof PlayerEntity && player2 != mc.player) {
                    PlayerEntity player = (PlayerEntity)player2;
                    if (player.isAlive() && !this.isOf(player)) {
                        boolean friend = Moondlc.getInstance().getFriendManager().isFriend(player.getName().getString());
                        if ((!friend || this.showTo.isSelected("Friends")) && (friend || this.showTo.isSelected("Others"))) {
                            try {
                                this.drawPlayer(matrices, player, tickDelta, pos);
                            } catch (Exception exception) {
                            }
                        }
                    }
                }
            }

            RenderSystem.depthMask(true);
            RenderSystem.enableCull();
            RenderSystem.disableBlend();
            RenderSystem.blendFuncSeparate(SrcFactor.SRC_ALPHA, DstFactor.ONE_MINUS_SRC_ALPHA, SrcFactor.ONE, DstFactor.ZERO);
            RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
            matrices.pop();
        }
    }

    private int computeRgb(int var1) {
        float progress = 0.0F;
        int rgb = 0;

        if (!this.themeColor.isEnabled()) {
            progress = (float)(
                (
                        Math.sin(
                                var1 * 0.02
                                    + System.currentTimeMillis() * 0.002
                            )
                            + 1.0
                    )
                    / 2.0
            );
            rgb = this.color1.getColor().interpolate(this.color2.getColor(), progress).toArgb();
        } else {
            rgb = ThemeColorUtil.getCycledColor(var1).getRGB();
        }

        return rgb;
    }

    private WingFeather computeWingFeather(PlayerEntity player, float delta) {
        float var3 = 0.0F;
        float var4 = 0.0F;
        float var5 = 0.0F;
        float var6 = 0.0F;
        WingFeather wingFeather = null;

        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        var3 = MathHelper.lerp(delta, player.prevPitch, player.getPitch());
        if (!player.isGliding()) {
            if (player.isTouchingWater()) {
                wingFeather = null;
            } else if (player.isSneaking()) {
                wingFeather = new WingFeather(
                    0.0F,
                    0.0F,
                    0.96F,
                    0.1F,
                    18.0F,
                    0.0F,
                    1.0F,
                    1.0F,
                    0.18F,
                    4.5F,
                    0.06F,
                    0.02F,
                    -11.0F,
                    -4.0F,
                    0.12F
                );
            } else {
                wingFeather = new WingFeather(
                    0.0F,
                    0.0F,
                    1.38F,
                    0.1F,
                    0.0F,
                    0.0F,
                    1.0F,
                    1.0F,
                    0.18F,
                    4.5F,
                    0.06F,
                    0.02F,
                    -11.0F,
                    -4.0F,
                    0.12F
                );
            }
        } else {
            var4 = player.getGlidingTicks() + delta;
            var5 = MathHelper.clamp(var4 * var4 / 100.0F, 0.0F, 1.0F);
            var6 = var5 * (-90.0F - var3);
            wingFeather = new WingFeather(
                0.34F,
                0.46F,
                0.0F,
                0.0F,
                var6,
                0.0F,
                0.76F,
                0.92F,
                0.1F,
                0.58F,
                0.05F,
                0.06F,
                -5.0F,
                -2.0F,
                0.13F
            );
        }

        return wingFeather;
    }

    private boolean id_3737() {
        return this.themeColor.isEnabled();
    }

    private void render(MatrixStack matrices, float var2, float var3, int var4) {
        Matrix4f positionMatrix = matrices.peek().getPositionMatrix();
        RenderSystem.lineWidth(1.35F);
        GL11.glEnable(2848);
        BufferBuilder buffer = Tessellator.getInstance().begin(DrawMode.DEBUG_LINE_STRIP, VertexFormats.POSITION_COLOR);

        for (WingPoint wingPoint : wingPoints) {
            this.color(buffer, positionMatrix, var2 * wingPoint.id_3754 * var3, wingPoint.id_3755 * var3, 0.0F, var4);
        }

        this.color(buffer, positionMatrix, var2 * wingPoints[0].id_3754 * var3, wingPoints[0].id_3755 * var3, 0.0F, var4);
        BuiltBuffer endNullable = buffer.endNullable();
        if (endNullable != null) {
            BufferRenderer.drawWithGlobalProgram(endNullable);
        }

        GL11.glDisable(2848);
    }

    private void id_3789(MatrixStack matrices, float var2, float var3, int argb) {
        Matrix4f positionMatrix = matrices.peek().getPositionMatrix();
        int[] values = new int[]{2, 4, 7, 9, 11};
        RenderSystem.lineWidth(0.9F);
        BufferBuilder buffer = Tessellator.getInstance().begin(DrawMode.DEBUG_LINES, VertexFormats.POSITION_COLOR);

        for (int var11 : values) {
            WingPoint wingPoint = wingPoints[var11];
            this.color(buffer, positionMatrix, 0.0F, 0.0F, 0.0F, withAlpha(argb, Math.max(8, (int)((argb >> 24 & 255) * 0.75F))));
            this.color(buffer, positionMatrix, var2 * wingPoint.id_3754 * var3, wingPoint.id_3755 * var3, 0.0F, this.multiplyAlpha(argb, wingPoint.Cls_035));
        }

        BuiltBuffer endNullable = buffer.endNullable();
        if (endNullable != null) {
            BufferRenderer.drawWithGlobalProgram(endNullable);
        }
    }

    private int computeRgb() {
        return this.computeRgb(0);
    }

    private static int withAlpha(int argb, int value) {
        return MathHelper.clamp(value, 0, 255) << 24 | argb & 16777215;
    }

    private int multiplyAlpha(int argb, float var2) {
        if (LauncherSession.isTampered()) {
            throw null;
        } else {
            return withAlpha(argb, Math.max(0, Math.min(255, (int)((argb >> 24 & 255) * var2))));
        }
    }

    private int id_3764(int argb) {
        int var2 = 0;

        if (LauncherSession.isTampered()) {
            throw null;
        }

        var2 = ClientColor.fromArgb(argb).interpolate(new ClientColor(
                    255.0F,
                    255.0F,
                    255.0F,
                    255.0F
                ), 0.28F)
            .toArgb();
        return var2;
    }

    private void drawWingFeather(MatrixStack matrices, float var2, float var3, int argb, int argb3, int argb4, int argb2, WingFeather wingFeather) {
        matrices.push();
        matrices.translate(var2 * wingFeather.id_0039, wingFeather.id_3793, wingFeather.id_3794);
        matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(var2 * var3));
        matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(var2 * wingFeather.id_3795));
        matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(wingFeather.id_3796));
        RenderSystem.blendFunc(SrcFactor.SRC_ALPHA, DstFactor.ONE);
        this.render(matrices, var2, 1.22F, withAlpha(argb3, 48), withAlpha(argb3, 0));
        this.render(matrices, var2, 0.84F, withAlpha(argb4, 57), withAlpha(argb4, 0));
        RenderSystem.blendFunc(SrcFactor.SRC_ALPHA, DstFactor.ONE_MINUS_SRC_ALPHA);
        this.render(matrices, var2, 1.0F, withAlpha(argb, 220), withAlpha(argb, 10));
        RenderSystem.blendFunc(SrcFactor.SRC_ALPHA, DstFactor.ONE);
        this.render(matrices, var2, 1.0F, withAlpha(argb2, 136));
        this.id_3789(matrices, var2, 0.96F, withAlpha(argb3, 44));
        matrices.pop();
    }

    private static float id_3797(float var0, float var1, float max) {
        float value = MathHelper.wrapDegrees(var1 - var0);
        value = MathHelper.clamp(value, -max, max);
        return var0 + value;
    }

    public static WingsModule getInstance() {
        return instance;
    }
}
