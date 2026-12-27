package us.m0vy.moondlc.m0vyguard;

import java.awt.Color;
import java.util.regex.Pattern;
import net.minecraft.util.math.MathHelper;

public final class GuiColorUtil {
    public static int id_7177;
    private static Pattern pattern = Pattern.compile("(?i)§[0-9A-FK-OR]");

    private GuiColorUtil() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }

    public static int Cls_335(int rgb, float var1) {
        return id_3733(getRed(rgb), getGreen(rgb), getBlue(rgb), Math.round(getAlpha(rgb) * var1));
    }

    public static float[] id_7178(int rgb) {
        return new float[]{getRedFloat(rgb), getGreenFloat(rgb), getBlueFloat(rgb), id_7182(rgb)};
    }

    public static int[] id_7183(int rgb) {
        return new int[]{getRed(rgb), getGreen(rgb), getBlue(rgb), getAlpha(rgb)};
    }

    public static float[] id_7184(int rgb) {
        return new float[]{getRedFloat(rgb), getGreenFloat(rgb), getBlueFloat(rgb)};
    }

    public static int getGreen(int rgb) {
        return rgb >> 8 & 0xFF;
    }

    public static int getBlue(int rgb) {
        return rgb & 0xFF;
    }

    public static int getRed(int rgb) {
        return rgb >> 16 & 0xFF;
    }

    public static int getAlpha(int rgb) {
        return rgb >> 24 & 0xFF;
    }

    public static float id_7182(int rgb) {
        return getAlpha(rgb) / 255.0F;
    }

    public static int toArgb(int var0) {
        return GuiClient.getInstance().getThemeManager().computeColor(var0).toArgb();
    }

    public static GuiColor computeColor(String text, GuiColor color) {
        if (!id_4154(text)) {
            return color;
        }

        int var2 = Integer.parseInt(text, 16);
        int var3 = var2 >> 16 & 0xFF;
        int var4 = var2 >> 8 & 0xFF;
        int var5 = var2 & 0xFF;
        return new GuiColor(new Color(var3, var4, var5));
    }

    public static GuiColor computeColor(int var0, int var1, GuiColor from, GuiColor to) {
        int var4 = (int)((System.currentTimeMillis() / var0 + var1) % 360L);
        var4 = (var4 >= 180 ? 360 - var4 : var4) * 2;
        return interpolate(from, to, var4 / 360.0F);
    }

    public static GuiColor id_1647(int var0, int var1, GuiColor... colors) {
        int var3 = (int)((System.currentTimeMillis() / var0 + var1) % 360L);
        var3 = (var3 > 180 ? 360 - var3 : var3) + 180;
        int var4 = (int)(var3 / 360.0F * colors.length);
        if (var4 == colors.length) {
            var4--;
        }

        GuiColor from = colors[var4];
        GuiColor to = colors[var4 == colors.length - 1 ? 0 : var4 + 1];
        return interpolate(from, to, var3 / 360.0F * colors.length - var4);
    }

    public static String id_7189(GuiColor color) {
        int color2 = color.toArgb();
        return String.format("%06X", color2 & 16777215);
    }

    public static String id_4139(String text) {
        return text != null && !text.isEmpty() ? pattern.matcher(text).replaceAll("") : null;
    }

    public static GuiColor interpolate(GuiColor from, GuiColor to, float progress) {
        return from.interpolate(to, progress);
    }

    public static float getGreenFloat(int rgb) {
        return getGreen(rgb) / 255.0F;
    }

    public static float getRedFloat(int rgb) {
        return getRed(rgb) / 255.0F;
    }

    public static int[] id_0621(int rgb) {
        return new int[]{getRed(rgb), getGreen(rgb), getBlue(rgb)};
    }

    public static float getBlueFloat(int rgb) {
        return getBlue(rgb) / 255.0F;
    }

    private static int id_3733(int value2, int value3, int value4, int value) {
        return MathHelper.clamp(value, 0, 255) << 24
            | MathHelper.clamp(value2, 0, 255) << 16
            | MathHelper.clamp(value3, 0, 255) << 8
            | MathHelper.clamp(value4, 0, 255);
    }

    public static boolean id_4154(String text) {
        return text != null && text.matches("(?i)^[a-f0-9]{6}$");
    }
}
