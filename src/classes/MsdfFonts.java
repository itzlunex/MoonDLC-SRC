package us.m0vy.moondlc.m0vyguard;

public final class MsdfFonts {
    public static MsdfFont BOLD = load("bold", "bold");
    public static MsdfFont SEMIBOLD = load("semibold", "semibold");
    public static MsdfFont REGULAR = load("regular", "regular");
    public static MsdfFont MEDIUM = load("medium", "medium");
    public static MsdfFont iconsFont = load("icons", "icons");
    public static MsdfFont hudIconsFont = load("hud_icons", "hud_icons");
    public static MsdfFont roundboldFont = load("roundbold", "roundbold");
    public static MsdfFont LUCIDE = load("lucide", "lucide");
    public static MsdfFont lupaFont = load("lupa", "lupa");
    public static MsdfFont moonLogoFont = load("moon_logo", "moon_logo");

    private static boolean loaded = false;

    public static void ensureLoaded() {
        if (loaded) return;
        MsdfFont test = load("bold", "bold");
        if (test.getGlId() == 0) return;
        loaded = true;
        BOLD = test;
        SEMIBOLD = load("semibold", "semibold");
        REGULAR = load("regular", "regular");
        MEDIUM = load("medium", "medium");
        iconsFont = load("icons", "icons");
        hudIconsFont = load("hud_icons", "hud_icons");
        roundboldFont = load("roundbold", "roundbold");
        LUCIDE = load("lucide", "lucide");
        lupaFont = load("lupa", "lupa");
        moonLogoFont = load("moon_logo", "moon_logo");
    }

    private static MsdfFont load(String name, String file) {
        try {
            return MsdfFont.createMsdfFontBuilder().withName(name).computeMsdfFontBuilder(file).id_0956(file).getMsdfFont();
        } catch (Throwable t) {
            t.printStackTrace();
            return MsdfFont.fallback(name);
        }
    }
    private static final int id_5528 = -845891133;
    private static final int id_5529 = 2030437396;

    private MsdfFonts() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
}
