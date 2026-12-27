package us.m0vy.moondlc.m0vyguard;

import java.awt.Color;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.client.util.math.MatrixStack;

@ModuleInfo(name = "CrossHair", category = ModuleCategory.RENDER, desc = "Custom crosshair with dynamic hit animation")
public class CrossHairModule extends ModuleBase {
    private final SliderSetting sizeOnHit = new SliderSetting(this, "Size on hit")
        .min(0.0F)
        .max(20.0F)
        .step(1.0F)
        .defaultValue(6.0F);
    private final SliderSetting affinity = new SliderSetting(this, "Affinity").min(0.0F).max(5.0F).step(1.0F).defaultValue(2.0F);
    private final SliderSetting lineHeight = new SliderSetting(this, "Line height")
        .min(2.0F)
        .max(10.0F)
        .step(1.0F)
        .defaultValue(6.0F);
    private final SliderSetting lineThickness = new SliderSetting(this, "Line thickness").min(2.0F).max(4.0F).step(1.0F).defaultValue(2.0F);
    private float id_1251 = 0.0F;
    private final EventListener<Render2DEvent> render2DListener = this::onRender2D;
    private static final int id_1253 = 879144707;
    private static final int id_1254 = 1089356322;

    private void drawRect(MatrixStack matrices, float baseTime) {
        if (!mc.options.hudHidden) {
            this.id_1251 = this.id_1258(2.0F, this.id_1251, mc.crosshairTarget instanceof EntityHitResult ? 5.0F : 1.0F);
            Color white = Color.WHITE;
            int argb2 = this.computeRgb(white.getRGB(), this.id_1251);
            int argb = Color.BLACK.getRGB();
            float var6 = mc.getWindow().getScaledWidth() / 2.0F;
            float var7 = mc.getWindow().getScaledHeight() / 2.0F;
            float var8 = mc.player != null ? this.sizeOnHit.getValue() - this.sizeOnHit.getValue() * mc.player.getAttackCooldownProgress(baseTime) : 0.0F;
            float lineHeight = this.lineHeight.getValue();
            float lineThickness = this.lineThickness.getValue();
            float var11 = lineThickness / 2.0F;
            float var12 = this.affinity.getValue() + var8;
            this.drawRect(matrices, var6, var7, lineHeight, lineThickness, 1.0F, var12, var11, ClientColor.fromArgb(argb));
            this.drawRect(matrices, var6, var7, lineHeight, lineThickness, 0.0F, var12, var11, ClientColor.fromArgb(argb2));
        }
    }

    private void onRender2D(Render2DEvent event) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        this.drawRect(event.getContext().getMatrices(), event.getTickDelta());
    }

    private int computeRgb(int rgb, float var2) {
        Color color = new Color(rgb);
        int var4 = Math.min(255, Math.max(0, (int)(color.getRed() * var2)));
        int var5 = Math.min(255, Math.max(0, (int)(color.getGreen() / var2)));
        int var6 = Math.min(255, Math.max(0, (int)(color.getBlue() / var2)));
        return new Color(var4, var5, var6, color.getAlpha()).getRGB();
    }

    private void drawRect(MatrixStack matrices, float var2, float var3, float lineHeight, float lineThickness, float var6, float var7, float var8, ClientColor color) {
        RenderUtil.drawRect(matrices, var2 - var8 - var6 / 2.0F, var3 - lineHeight - var7 - var6 / 2.0F, lineThickness + var6, lineHeight + var6, color);
        RenderUtil.drawRect(matrices, var2 - var8 - var6 / 2.0F, var3 + var7 - var6 / 2.0F, lineThickness + var6, lineHeight + var6, color);
        RenderUtil.drawRect(matrices, var2 - lineHeight - var7 - var6 / 2.0F, var3 - var8 - var6 / 2.0F, lineHeight + var6, lineThickness + var6, color);
        RenderUtil.drawRect(matrices, var2 + var7 - var6 / 2.0F, var3 - var8 - var6 / 2.0F, lineHeight + var6, lineThickness + var6, color);
    }

    private float id_1258(float var1, float var2, float var3) {
        float var4 = 0.0F;
        float var5 = 0.0F;

        var4 = var3 - var2;
        if (Math.abs(var4) < 0.05F) {
            var5 = var3;
        } else {
            var5 = var2 + var4 * (var1 * 0.1F);
        }

        return var5;
    }
}
