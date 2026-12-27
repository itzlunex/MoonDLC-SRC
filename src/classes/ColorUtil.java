package us.m0vy.moondlc.m0vyguard;

import java.awt.Color;
import net.minecraft.util.math.MathHelper;

public class ColorUtil {
    public static Color computeColor(Color color, Color color2) {
        return id_2398(color, color2, 1.0F);
    }

    public static float[] id_2399(int var0) {
        int[] values = id_2400(var0);
        return new float[]{values[0] / 255.0F, values[1] / 255.0F, values[2] / 255.0F, values[3] / 255.0F};
    }

    public static int[] id_2400(int var0) {
        return new int[]{var0 >> 16 & 0xFF, var0 >> 8 & 0xFF, var0 & 0xFF, var0 >> 24 & 0xFF};
    }

    public static int id_2401(int argb2, int rgb, float var2, float width, float var4, float var5) {
        float var6 = 18.0F / var5;
        float var7 = (var4 + var2 / (width * var6)) % 1.0F;
        float var8 = (float)Math.sin(var7 * 3.141592653589793 * 2.0) * 0.5F + 0.5F;
        int var9 = argb2 >> 24 & 0xFF;
        int var10 = argb2 >> 16 & 0xFF;
        int var11 = argb2 >> 8 & 0xFF;
        int var12 = argb2 & 0xFF;
        int var13 = rgb >> 24 & 0xFF;
        int var14 = rgb >> 16 & 0xFF;
        int var15 = rgb >> 8 & 0xFF;
        int var16 = rgb & 0xFF;
        int var17 = (int)(var9 + (var13 - var9) * var8);
        int var18 = (int)(var10 + (var14 - var10) * var8);
        int var19 = (int)(var11 + (var15 - var11) * var8);
        int var20 = (int)(var12 + (var16 - var12) * var8);
        return var17 << 24 | var18 << 16 | var19 << 8 | var20;
    }

    public static Color computeColor(float var0, Color color, Color color2) {
        if (var0 < 0.0F || var0 > 1.0F) {
            var0 %= 1.0F;
            if (var0 < 0.0F) {
                var0++;
            }
        }

        int var3 = (int)(color.getRed() + (color2.getRed() - color.getRed()) * var0);
        int var4 = (int)(color.getGreen() + (color2.getGreen() - color.getGreen()) * var0);
        int var5 = (int)(color.getBlue() + (color2.getBlue() - color.getBlue()) * var0);
        return new Color(var3, var4, var5);
    }

    public static Color computeColor(Color color, Color color2, double value) {
        return interpolate(color, color2, (float)value);
    }

    public static Color id_2398(Color color, Color color2, float var2) {
        double var3 = System.currentTimeMillis() % 1000L / 1000.0;
        float var5 = (float)(Math.sin(var3 * 3.141592653589793 * 2.0) * 0.5 + 0.5);
        return createColor(color, color2, var2, var5);
    }

    public static int id_2405(int var0, int value) {
        int var2 = var0 >> 16 & 0xFF;
        int var3 = var0 >> 8 & 0xFF;
        int var4 = var0 & 0xFF;
        int value2 = MathHelper.clamp(value, 0, 255);
        return value2 << 24 | var2 << 16 | var3 << 8 | var4;
    }

    public static Color interpolate(Color color, Color color2, float value) {
        float var3 = 1.0F - MathHelper.clamp(value, 0.0F, 1.0F);
        int red = color.getRed();
        int green = color.getGreen();
        int blue = color.getBlue();
        int alpha = color.getAlpha();
        int red2 = color2.getRed();
        int green2 = color2.getGreen();
        int blue2 = color2.getBlue();
        int alpha2 = color2.getAlpha();
        int var12 = RandomMath.id_2406(red, red2, var3);
        int var13 = RandomMath.id_2406(green, green2, var3);
        int var14 = RandomMath.id_2406(blue, blue2, var3);
        int var15 = RandomMath.id_2406(alpha, alpha2, var3);
        return new Color(var12, var13, var14, var15);
    }

    public static Color cycleColors(int var0, int var1, Color... colors) {
        int var3 = (int)((System.currentTimeMillis() / var0 + var1) % 360L);
        var3 = (var3 > 180 ? 360 - var3 : var3) + 180;
        int var4 = (int)(var3 / 360.0F * colors.length);
        if (var4 == colors.length) {
            var4--;
        }

        Color color = colors[var4];
        Color color2 = colors[var4 == colors.length - 1 ? 0 : var4 + 1];
        return interpolate(color, color2, var3 / 360.0F * colors.length - var4);
    }

    public static Color createColor(Color color, Color color2, float var2, float var3) {
        return new Color(id_2407(color.getRGB(), color2.getRGB(), var2, var3), true);
    }

    public static int Cls_417(int var0, float var1) {
        int var2 = MathHelper.clamp((int)((var0 >> 16 & 0xFF) * var1), 0, 255);
        int var3 = var0 >> 8 & 0xFF;
        int var4 = var0 & 0xFF;
        int var5 = var0 >> 24 & 0xFF;
        return var5 << 24 | var2 << 16 | var3 << 8 | var4;
    }

    public static int interpolate(int rgb, int rgb2, float value) {
        float var3 = 1.0F - MathHelper.clamp(value, 0.0F, 1.0F);
        int red = rgb >> 24 & 0xFF;
        int red3 = rgb >> 16 & 0xFF;
        int red5 = rgb >> 8 & 0xFF;
        int red7 = rgb & 0xFF;
        int red2 = rgb2 >> 24 & 0xFF;
        int red4 = rgb2 >> 16 & 0xFF;
        int red6 = rgb2 >> 8 & 0xFF;
        int red8 = rgb2 & 0xFF;
        int var12 = RandomMath.id_2406(red, red2, var3);
        int var13 = RandomMath.id_2406(red3, red4, var3);
        int var14 = RandomMath.id_2406(red5, red6, var3);
        int var15 = RandomMath.id_2406(red7, red8, var3);
        return var12 << 24 | var13 << 16 | var14 << 8 | var15;
    }

    public static Color createColor(Color themeColor, int value) {
        return new Color(themeColor.getRed(), themeColor.getGreen(), themeColor.getBlue(), MathHelper.clamp(value, 0, 255));
    }

    public static int id_2407(int rgb, int rgb2, float var2, float var3) {
        int var5 = rgb >> 16 & 0xFF;
        int var6 = rgb >> 8 & 0xFF;
        int var7 = rgb & 0xFF;
        int var9 = rgb2 >> 16 & 0xFF;
        int var10 = rgb2 >> 8 & 0xFF;
        int var11 = rgb2 & 0xFF;
        int var12 = (int)(var5 * var3 + var9 * (1.0F - var3));
        int var13 = (int)(var6 * var3 + var10 * (1.0F - var3));
        int var14 = (int)(var7 * var3 + var11 * (1.0F - var3));
        int var15 = (int)(var2 * 255.0F);
        return var15 << 24 | var12 << 16 | var13 << 8 | var14;
    }

    public static float[] toFloatArray(Color color) {
        return new float[]{color.getRed() / 255.0F, color.getGreen() / 255.0F, color.getBlue() / 255.0F, color.getAlpha() / 255.0F};
    }
}
