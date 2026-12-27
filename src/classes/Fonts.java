package us.m0vy.moondlc.m0vyguard;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class Fonts {
    public static final String id_2584 = "sf_pro";
    public static final String Cls_764 = "product_sans";
    private static final Map<String, BasicFont> CACHE = new ConcurrentHashMap<>();
    public static final BasicFont SF_REGULAR = load("sf_pro/sf_regular");
    public static final BasicFont SF_BOLD_FONT = load("sf_pro/sf_bold");
    public static final BasicFont SF_MEDIUM_FONT = load("sf_pro/sf_medium");
    public static final BasicFont SF_SEMIBOLD_FONT = load("sf_pro/sf_semibold");
    public static final BasicFont SF_LIGHT_FONT = load("sf_pro/sf_light");
    public static final BasicFont PRODUCTSANS_REGULAR_FONT = load("product_sans/productsans_regular");
    public static final BasicFont PRODUCT_SANS_BOLD = load("product_sans/productsans_bold");
    public static final BasicFont PRODUCT_SANS_MEDIUM = load("product_sans/productsans_medium");
    public static final BasicFont PRODUCTSANS_LIGHT_FONT = load("product_sans/productsans_light");
    public static final BasicFont PRODUCTSANS_THIN_FONT = load("product_sans/productsans_thin");
    public static final BasicFont PRODUCTSANS_BLACK_FONT = load("product_sans/productsans_black");
    public static final BasicFont ICOMOON_FONT = load("other/icomoon");
    public static final BasicFont ICONS_EXTENDED_FONT = load("other/icons_extended");
    public static final BasicFont ICOMOON = load("other/icomoon");
    public static final BasicFont ICON_DESHUX_FONT = load("other/icon_deshux");
    public static final BasicFont LITKAICONS_FONT = load("other/litkaicons");
    public static final BasicFont SUISSEMEDIUM_FONT = load("other/suissemedium");
    public static final BasicFont LUCIDE_FONT = load("msdf/lucide");

    public static float id_2598() {
        return 0.1F;
    }

    private static BasicFont createBasicFont(String name) {
        return BasicFont.createBasicFont(name, () -> computeBasicFont(name));
    }

    private static BasicFont computeBasicFont(String name) {
        try {
            return BasicFont.createBasicFontBuilder().computeBasicFontBuilder(name).getBasicFont();
        } catch (Throwable t) {
            t.printStackTrace();
            return BasicFont.fallback(name);
        }
    }

    private static BasicFont load(String path) {
        return CACHE.computeIfAbsent(path, Fonts::createBasicFont);
    }

    public static float id_1201() {
        return 0.07F;
    }
}
