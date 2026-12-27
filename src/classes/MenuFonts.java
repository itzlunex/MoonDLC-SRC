package us.m0vy.moondlc.m0vyguard;

public final class MenuFonts {
    public static MenuFont regularFont = load("regular", "regular");
    public static MenuFont mediumFont = load("medium", "medium");
    public static MenuFont semiboldFont = load("semibold", "semibold");
    public static MenuFont iconsFont = load("icons", "icons");
    public static MenuFont boldFont = load("bold", "bold");
    public static MenuFont roundBold = load("roundbold", "roundbold");

    private static boolean loaded = false;

    public static void ensureLoaded() {
        if (loaded) return;
        MenuFont test = load("bold", "bold");
        if (test.getGlId() == 0) return;
        loaded = true;
        regularFont = load("regular", "regular");
        mediumFont = load("medium", "medium");
        semiboldFont = load("semibold", "semibold");
        iconsFont = load("icons", "icons");
        boldFont = test;
        roundBold = load("roundbold", "roundbold");
    }

    private static MenuFont load(String name, String file) {
        try {
            return new MenuFontBuilder().withName(name).computeMenuFontBuilder(file).id_5754(file).getMenuFont();
        } catch (Throwable t) {
            t.printStackTrace();
            return MenuFont.fallback(name);
        }
    }

    private MenuFonts() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
}
