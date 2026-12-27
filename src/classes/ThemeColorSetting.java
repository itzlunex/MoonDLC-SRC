package us.m0vy.moondlc.m0vyguard;

import java.awt.Color;
import us.movy.moondlc.Moondlc;

public final class ThemeColorSetting {
    public static ClientColor color = new ClientColor(18.0F, 20.0F, 28.0F, 240.0F);
    public static ClientColor color2 = new ClientColor(26.0F, 29.0F, 40.0F, 230.0F);
    public static ClientColor color3 = new ClientColor(240.0F, 242.0F, 248.0F, 255.0F);
    public static ClientColor textColor = new ClientColor(255.0F, 255.0F, 255.0F, 255.0F);
    public static ClientColor backgroundColor = new ClientColor(32.0F, 36.0F, 48.0F, 235.0F);
    public static ClientColor color4 = new ClientColor(165.0F, 95.0F, 255.0F, 255.0F);
    private static final long DURATION = 500L;
    private static AnimatedColor animatedColor = new AnimatedColor(DURATION, color);
    private static AnimatedColor animatedColor2 = new AnimatedColor(DURATION, color2);
    private static AnimatedColor animatedColor3 = new AnimatedColor(DURATION, color3);
    private static AnimatedColor animatedColor4 = new AnimatedColor(DURATION, textColor);
    private static AnimatedColor animatedColor5 = new AnimatedColor(DURATION, backgroundColor);
    private static AnimatedColor animatedColor6 = new AnimatedColor(DURATION, color4);
    private static AnimatedColor animatedColor7 = new AnimatedColor(DURATION, color);
    private static AnimatedColor animatedColor8 = new AnimatedColor(DURATION, color4);
    private static int rgb2;
    private static ClientColor color5 = new ClientColor(255.0F, 255.0F, 255.0F, 255.0F);

    private ThemeColorSetting() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }

    public static ClientColor id_5714() {
        return computeColor(animatedColor4, Moondlc.getInstance().getThemeManager().getTheme().getOutlineColor());
    }

    private static ClientColor id_5716() {
        ColorTheme moondlcTheme2 = GuiThemeManager.getInstance().getMoondlcTheme2();
        if (moondlcTheme2 == null) {
            ClientTheme theme = Moondlc.getInstance().getThemeManager().getTheme();
            return theme == null ? color4 : theme.getAccentColor();
        }

        Color color = moondlcTheme2.getPrimaryColor();
        int rgb = color.getRGB();
        if (rgb != rgb2) {
            rgb2 = rgb;
            color5 = new ClientColor(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha());
        }

        return color5;
    }

    public static ClientColor AutoToolModule() {
        return computeColor(animatedColor6, id_5716());
    }

    public static ClientColor id_5717() {
        return computeColor(animatedColor8, Moondlc.getInstance().getThemeManager().getTheme().getEnabledModulesColor());
    }

    public static ClientColor id_5718() {
        return computeColor(animatedColor5, Moondlc.getInstance().getThemeManager().getTheme().getFlatColor());
    }

    private static ClientColor computeColor(AnimatedColor animatedColor4, ClientColor outlineColor) {
        animatedColor4.animateTo(outlineColor);
        return animatedColor4.createColor();
    }

    public static ClientColor computeColor() {
        return computeColor(animatedColor3, Moondlc.getInstance().getThemeManager().getTheme().getTextColor());
    }

    public static ClientColor getBackgroundColor() {
        return computeColor(animatedColor, Moondlc.getInstance().getThemeManager().getTheme().getBackgroundColor());
    }

    public static ClientColor getAdditionalColor() {
        return computeColor(animatedColor2, Moondlc.getInstance().getThemeManager().getTheme().getAdditionalColor());
    }

    public static ClientColor id_5719() {
        return computeColor(animatedColor7, Moondlc.getInstance().getThemeManager().getTheme().getIconsColor());
    }

    public static ClientColor getColor() {
        return ClientColor.COLOR.withAlpha(255.0F * (Moondlc.getInstance().getThemeManager().getTheme() == ClientTheme.id_0523 ? 0.08F : 0.05F));
    }
}
