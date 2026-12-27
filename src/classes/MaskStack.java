package us.m0vy.moondlc.m0vyguard;

import java.awt.Color;
import net.minecraft.client.util.math.MatrixStack;
import org.joml.Vector4f;

public final class MaskStack {
    public static final float id_3764 = 5.0F;
    public static Vector4f vector4f = new Vector4f();

    private MaskStack() {
    }

    public static Color computeColor(float alpha) {
        Color themeColor = ThemeColorUtil.getThemeColor();
        int var2 = Math.round((86.0F + 40.0F * Math.max(0.0F, Math.min(1.0F, HUDModule.getCurrentValue() / 100.0F))) * alpha);
        return new Color(themeColor.getRed(), themeColor.getGreen(), themeColor.getBlue(), var2);
    }

    public static int getRGB(float alpha) {
        return whiteWithAlpha(alpha).getRGB();
    }

    public static void render(MatrixStack matrices, float x, float y, float width, String text, String text2, BasicFont icomoon, float alpha) {
        render(matrices, x, y, width, text, text2, icomoon, alpha, 1.0F);
    }

    public static void render(MatrixStack matrices, float x, float y, float width, String text, String text2, float alpha) {
        render(matrices, x, y, width, text, text2, Fonts.ICOMOON, alpha, 1.0F);
    }

    private static int id_0452(float var0, float scale) {
        float var2 = 0.82F + Math.max(0.0F, Math.min(1.0F, HUDModule.getCurrentValue() / 100.0F)) * 0.78F;
        return Math.round(255.0F * Math.min(0.85F, var0 * var2) * scale);
    }

    public static void drawGlass(MatrixStack matrices, float x, float y, float width, float height, float scale, float alpha) {
        if (HUDModule.isLiquidGlassEnabled()) {
            float spread = 7.0F;
            BorderRadius borderRadius = new BorderRadius(alpha * spread / 2.0F, alpha * spread / 2.0F, alpha * spread / 2.0F, alpha * spread / 2.0F);
            ClientColor black = ClientColor.BLACK.withAlpha(255.0F * scale);
            RenderUtil.drawLiquidGlass(
                matrices,
                x,
                y,
                width,
                height,
                borderRadius,
                black,
                scale,
                25.0F + (height == 240.0F ? 2.0F : 1.0F),
                black.withAlpha(255.0F),
                1.0F,
                true,
                0.0F,
                0.08F,
                spread,
                false
            );
            BorderRadius borderRadius2 = BorderRadius.all(alpha);
            ClientColor clientColor = ThemeColorSetting.getBackgroundColor().withAlpha(51.0F * scale);
            RenderUtil.drawSoftRoundedRect(matrices, x, y, width, height, spread, borderRadius2, clientColor);
        } else {
            float var7 = Math.max(0.0F, Math.min(1.0F, HUDModule.getCurrentValue() / 100.0F));
            int var8 = HUDModule.isClassicStyle() ? Math.round(255.0F * scale) : Math.round((82.0F + 92.0F * var7) * scale);
            int var9 = HUDModule.isClassicStyle() ? 10 : 15;
            RenderHelpers.ARC_RENDERER.drawRoundedRect(matrices, x, y, width, height, alpha, new Color(var9, var9, var9, var8));
        }
    }

    public static Color createColor(float var0) {
        return new Color(170, 170, 170, Math.round(255.0F * var0));
    }

    public static float getLabelWidth(String text, String text2) {
        return 9.0F + Fonts.SF_MEDIUM_FONT.getWidth(text, 6.5F) + 8.0F + Fonts.ICOMOON.getWidth(text2, 9.0F) + 8.0F;
    }

    public static void drawRoundedRect(MatrixStack matrices, float x, float y, float width, float height, float radius, float var6, float scale) {
        RenderHelpers.ARC_RENDERER.drawRoundedRect(matrices, x, y, width, height, radius, new Color(0, 0, 0, id_0452(var6, scale)));
    }

    public static Color whiteWithAlpha(float alpha) {
        return new Color(255, 255, 255, Math.round(255.0F * alpha));
    }

    public static void drawGlass(MatrixStack matrices, float x, float y, float width, float height, float scale) {
        drawGlass(matrices, x, y, width, height, scale, 5.0F);
    }

    public static void drawRoundedRect(MatrixStack matrices, float x, float y, float width, float scale) {
        RenderHelpers.ARC_RENDERER.drawRoundedRect(matrices, x, y, width, 0.8F, 0.0F, new Color(255, 255, 255, Math.round((5.0F - Math.max(0.0F, Math.min(1.0F, HUDModule.getCurrentValue() / 100.0F))) * scale)));
    }

    public static void drawRoundedRect(MatrixStack matrices, float x, float y, float width, float height, Vector4f radii, float var6, float scale) {
        RenderHelpers.ARC_RENDERER.drawRoundedRect(matrices, x, y, width, height, radii, new Color(0, 0, 0, id_0452(var6, scale)));
    }

    public static Color getThemeColor(float alpha) {
        return ColorUtil.createColor(ThemeColorUtil.getThemeColor(), Math.round(255.0F * alpha));
    }

    public static void render(MatrixStack matrices, float x4, float y, float width2, String text2, String text, BasicFont icomoon, float alpha, float current4) {
        float size = 9.0F;
        float width = icomoon.getWidth(text, size);
        float var11 = x4 + 7.0F;
        float var12 = x4 + width2 - 8.0F - width;
        float x2 = var11 * (1.0F - current4) + var12 * current4;
        float var14 = x4 + 7.0F + width + 4.5F;
        float var15 = x4 + 9.0F;
        float x = var14 * (1.0F - current4) + var15 * current4;
        Fonts.SF_MEDIUM_FONT.draw(matrices, text2, x, y + 5.05F, 6.5F, whiteWithAlpha(alpha), 0.0F);
        if (icomoon == Fonts.ICOMOON) {
            icomoon.render(matrices, text, x2, y + 3.6F, size, getThemeColor(alpha), getThemeColor(alpha), 1.1F);
        } else {
            icomoon.draw(matrices, text, x2, y + 3.6F, size, getThemeColor(alpha), 0.0F);
        }
    }

    public static Color id_6423(float var0) {
        return ColorUtil.createColor(ThemeColorUtil.getThemeColor(), Math.round((95.0F + 40.0F * Math.max(0.0F, Math.min(1.0F, HUDModule.getCurrentValue() / 100.0F))) * var0));
    }
}
