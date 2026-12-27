package us.m0vy.moondlc.m0vyguard;

public final class Cls_295 {
    public static Cls_258 id_1147 = load("bold", "bold");
    public static Cls_258 id_2372 = load("semibold", "semibold");
    public static Cls_258 id_1294 = load("regular", "regular");
    public static Cls_258 Cls_821 = load("medium", "medium");
    public static Cls_258 id_5526 = load("icons", "icons");
    public static Cls_258 id_0415 = load("hud_icons", "hud_icons");
    public static Cls_258 Cls_313 = load("roundbold", "roundbold");
    public static Cls_258 id_5527 = load("lucide", "lucide");
    public static Cls_258 Cls_132 = load("lupa", "lupa");
    public static Cls_258 Cls_456 = load("moon_logo", "moon_logo");

    private static boolean loaded = false;

    public static void ensureLoaded() {
        if (loaded) return;
        Cls_258 test = load("bold", "bold");
        if (test.id_1187() == 0) return;
        loaded = true;
        id_1147 = test;
        id_2372 = load("semibold", "semibold");
        id_1294 = load("regular", "regular");
        Cls_821 = load("medium", "medium");
        id_5526 = load("icons", "icons");
        id_0415 = load("hud_icons", "hud_icons");
        Cls_313 = load("roundbold", "roundbold");
        id_5527 = load("lucide", "lucide");
        Cls_132 = load("lupa", "lupa");
        Cls_456 = load("moon_logo", "moon_logo");
    }

    private static Cls_258 load(String name, String file) {
        try {
            return Cls_258.id_5151().id_1252(name).id_2953(file).id_0956(file).id_2955();
        } catch (Throwable t) {
            t.printStackTrace();
            return Cls_258.fallback(name);
        }
    }
    private static final int id_5528 = -845891133;
    private static final int id_5529 = 2030437396;

    private Cls_295() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }

    private static String[] quq5vlugxy4q8a(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static String id_4718(String var0, int var1, int var2, int var3) {
        if (Cls_834.id_0025()) {
            throw null;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ -2072056741 ^ var2 - var5) + id_5529, 26) ^ id_5528 + var5 * 898370713);
        }

        return new String(var4);
    }
}
