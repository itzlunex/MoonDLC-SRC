package us.m0vy.moondlc.m0vyguard;

import java.util.Locale;
import java.util.Objects;

public final class ConfigKeyUtil {
    private static final int id_0704 = 425468758;
    private static final int id_2704 = -1159213958;

    private ConfigKeyUtil() {
    }

    public static String id_5778(String text, String text2, Object... objects) {
        return id_4420(text, text2, objects);
    }

    public static String id_10646(String text) {
        return text;
    }

    public static String id_8529(EnumWidgetValue enumWidgetValue, String x) {
        return x;
    }

    public static String id_5779(String text) {
        String text2 = Objects.toString(text, "").trim().toLowerCase(Locale.ROOT).replaceAll("[^a-z0-9]+", "_")
            .replaceAll("_+", "_");
        if (text2.startsWith("_")) {
            text2 = text2.substring(1);
        }

        if (text2.endsWith("_")) {
            text2 = text2.substring(0, text2.length() - 1);
        }

        return text2;
    }

    public static String id_4420(String text, String text2, Object... objects) {
        if (LauncherSession.isTampered()) {
            throw null;
        }

        if (text2 == null) {
            return "";
        }

        if (objects != null && objects.length != 0) {
            try {
                return String.format(Locale.ROOT, text2, objects);
            } catch (Exception exception) {
                return text2;
            }
        } else {
            return text2;
        }
    }

    public static String id_5463(WidgetValue widgetValue) {
        return widgetValue == null ? "" : widgetValue.getText();
    }

    public static String id_0138(HudWidgetModule hudWidgetModule) {
        if (LauncherSession.isTampered()) {
            throw null;
        }

        if (hudWidgetModule == null) {
            return "";
        }

        String text = hudWidgetModule.id_0104();
        return text != null && !text.isBlank() ? text : text;
    }
}
