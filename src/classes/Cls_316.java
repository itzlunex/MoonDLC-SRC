package us.m0vy.moondlc.m0vyguard;

public final class Cls_316 {
    public static Cls_701 id_3384 = load("regular", "regular");
    public static Cls_701 id_3133 = load("medium", "medium");
    public static Cls_701 id_3020 = load("semibold", "semibold");
    public static Cls_701 id_5752 = load("icons", "icons");
    public static Cls_701 Cls_636 = load("bold", "bold");
    public static Cls_701 roundBold = load("roundbold", "roundbold");

    private static boolean loaded = false;

    public static void ensureLoaded() {
        if (loaded) return;
        Cls_701 test = load("bold", "bold");
        if (test.id_6618() == 0) return;
        loaded = true;
        id_3384 = load("regular", "regular");
        id_3133 = load("medium", "medium");
        id_3020 = load("semibold", "semibold");
        id_5752 = load("icons", "icons");
        Cls_636 = test;
        roundBold = load("roundbold", "roundbold");
    }

    private static Cls_701 load(String name, String file) {
        try {
            return new Cls_319().id_5761(name).id_5755(file).id_5754(file).id_5756();
        } catch (Throwable t) {
            t.printStackTrace();
            return Cls_701.fallback(name);
        }
    }

    private Cls_316() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
}
