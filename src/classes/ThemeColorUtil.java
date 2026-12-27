package us.m0vy.moondlc.m0vyguard;

import java.awt.Color;

public class ThemeColorUtil {
    public static Color getThemeColor() {
        return getThemeColor(255);
    }

    public static Color getColor() {
        return id_4504(255);
    }

    public static Color id_0886() {
        return id_2128(255);
    }

    public static Color computeColor() {
        return computeColor(255);
    }

    public static Color computeColor(int alpha) {
        return computeColor(getMoondlcTheme2().getColor(), alpha);
    }

    public static Color id_4509(int alpha) {
        return computeColor(getMoondlcTheme2().id_4510(), alpha);
    }

    public static Color computeThemeColor() {
        return computeThemeColor(255);
    }

    public static Color id_4512(int alpha) {
        return computeColor(getMoondlcTheme2().id_4513(), alpha);
    }

    public static Color getSecondaryAccentColor() {
        return getSecondaryAccentColor(255);
    }

    public static Color id_4515() {
        return id_4509(255);
    }

    public static Color id_4504(int alpha) {
        return computeColor(getMoondlcTheme2().id_4071(), alpha);
    }

    private static Color computeColor(Color color, int alpha) {
        int value = (int)(color.getAlpha() / 255.0F * alpha);
        return ColorUtil.createColor(color, value);
    }

    public static Color id_4516(int alpha) {
        return computeColor(getMoondlcTheme2().id_4517(), alpha);
    }

    public static Color id_4518() {
        return id_4516(255);
    }

    public static Color id_2128(int alpha) {
        return computeColor(getMoondlcTheme2().id_4519(), alpha);
    }

    public static Color computeThemeColor(int alpha) {
        return getThemeColor(alpha);
    }

    public static Color id_4520() {
        return id_4521(255);
    }

    public static Color computeColor(int var0, int alpha) {
        return computeColor(ColorUtil.cycleColors(15, var0, getThemeColor(alpha), getSecondaryAccentColor(alpha)), alpha);
    }

    public static Color id_4523(int alpha) {
        return computeColor(getMoondlcTheme2().id_4524(), alpha);
    }

    public static Color id_0608() {
        return id_4512(255);
    }

    public static Color getCycledColor(int var0) {
        return computeColor(var0, 255);
    }

    public static ColorTheme getMoondlcTheme2() {
        return GuiThemeManager.getInstance().getMoondlcTheme2();
    }

    public static Color getSecondaryColor() {
        return getSecondaryColor(255);
    }

    public static Color getSecondaryAccentColor(int alpha) {
        ClientColor secondaryAccentColor = ThemeSettings.getInstance().getSecondaryAccentColor();
        return secondaryAccentColor != null ? new Color((int)secondaryAccentColor.getRed(), (int)secondaryAccentColor.getGreen(), (int)secondaryAccentColor.getBlue(), Math.min(255, Math.max(0, alpha))) : computeColor(getMoondlcTheme2().getSecondaryColor(), alpha);
    }

    public static Color getSecondaryColor(int alpha) {
        return computeColor(getMoondlcTheme2().getTextColor(), alpha);
    }

    public static Color id_4527() {
        return id_4523(255);
    }

    public static Color id_4521(int alpha) {
        return computeColor(getMoondlcTheme2().Cls_333(), alpha);
    }

    public static Color getThemeColor(int alpha) {
        ClientColor primaryAccentColor = ThemeSettings.getInstance().getPrimaryAccentColor();
        return primaryAccentColor != null ? new Color((int)primaryAccentColor.getRed(), (int)primaryAccentColor.getGreen(), (int)primaryAccentColor.getBlue(), Math.min(255, Math.max(0, alpha))) : computeColor(getMoondlcTheme2().getPrimaryColor(), alpha);
    }
}
