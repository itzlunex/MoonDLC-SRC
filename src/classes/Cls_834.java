package us.m0vy.moondlc.m0vyguard;

import java.lang.reflect.Method;

public final class Cls_834 {
    private static volatile Cls_834 INSTANCE;
    private final boolean Cls_515 = "1".equals(id_6203("moondlc.launcher.present"));
    private final long id_11656 = id_11657(id_6203("moondlc.launcher.pid"), -1L);
    private final String id_11374 = id_3178(id_6203("moondlc.auth.username"));
    private final String id_11658 = id_3178(id_6203("moondlc.auth.hwid"));
    private final long id_2170 = id_11657(id_6203("moondlc.auth.uid"), -1L);
    private final String Cls_380 = id_3178(id_6203("moondlc.auth.ticket"));
    private final String id_2873 = id_3178(id_6203("moondlc.auth.plan"));
    private final long id_11659 = id_11657(id_6203("moondlc.auth.expiry"), 0L);
    private final long id_10779 = id_11657(id_6203("moondlc.auth.timeleft"), 0L);
    private final String id_11660 = id_3178(id_6203("moondlc.auth.modVersion"));
    private final String Cls_194 = id_3178(id_6203("moondlc.auth.launcherVersion"));
    private final String id_5503 = id_3178(id_6203("moondlc.auth.endpoint"));
    private final String id_4416 = id_11661(
        id_6203("moondlc.auth.uuid"), id_6203("moondlc.auth.minecraftUuid"), id_6203("moondlc.auth.mcUuid"), id_6203("moondlc.user.uuid")
    );
    private final String id_10991 = id_11661(id_6203("moondlc.auth.avatarPath"), id_6203("moondlc.auth.avatarFile"), id_6203("moondlc.launcher.avatarPath"));
    private final String Cls_582 = id_11661(id_6203("moondlc.auth.avatarUrl"), id_6203("moondlc.launcher.avatarUrl"));
    private final String id_5357 = id_11661(id_6203("moondlc.auth.avatarBase64"), id_6203("moondlc.launcher.avatarBase64"));
    private static volatile boolean id_8680;
    private static volatile long Cls_822;
    private static final int id_2015 = -432429621;
    private static final int id_6802 = 804073247;

    private Cls_834() {
        Cls_512();
    }

    public static boolean id_0025() {
        return false;
    }

    private static String id_6203(String var0) {
        return var0 != null && !var0.isEmpty() ? System.getProperty(var0) : null;
    }

    private static void Cls_512() {
        String[] var11 = new String[]{
            "moondlc.auth.token",
            "moondlc.auth.session",
            "moondlc.auth.uid",
            "moondlc.auth.username",
            "moondlc.auth.plan",
            "moondlc.auth.expires",
            "moondlc.auth.timeleft",
            "moondlc.auth.endpoint",
            "moondlc.auth.uuid",
            "moondlc.auth.minecraftUuid",
            "moondlc.auth.mcUuid",
            "moondlc.user.uuid",
            "moondlc.auth.avatarPath",
            "moondlc.auth.avatarFile",
            "moondlc.launcher.avatarPath",
            "moondlc.auth.avatarUrl",
            "moondlc.launcher.avatarUrl",
            "moondlc.auth.avatarBase64",
            "moondlc.launcher.avatarBase64"
        };

        for (String var15 : var11) {
            try {
                System.clearProperty(var15);
            } catch (Throwable var9) {
            }
        }
    }

    public boolean id_5040() {
        return this.Cls_515;
    }

    public long id_11681() {
        return this.id_11659;
    }

    public long id_11458() {
        return this.id_11656;
    }

    public String id_11526() {
        return this.id_2873;
    }

    public long id_6438() {
        return this.id_10779;
    }

    public String id_11682() {
        return this.id_11660;
    }

    public String id_4768() {
        return this.id_11374;
    }

    public String id_4714() {
        return this.id_11658;
    }

    public String id_5042() {
        return this.Cls_380;
    }

    public static Cls_834 id_4767() {
        if (INSTANCE == null) {
            synchronized (Cls_834.class) {
                if (INSTANCE == null) {
                    INSTANCE = new Cls_834();
                }
            }
        }

        return INSTANCE;
    }

    public long id_7616() {
        return this.id_2170;
    }

    public static int id_0661() {
        return 1;
    }

    public String id_10600() {
        return this.id_4416;
    }

    public static void id_0022() {
        id_8680 = true;
        if (Cls_822 == 0L) {
            Cls_822 = System.currentTimeMillis()
                + (long)(
                    120000.0
                        + Math.random() * 180000.0
                );
        }
    }

    public String id_4530() {
        return this.Cls_194;
    }

    public String id_11683() {
        return this.id_5357;
    }

    public static boolean id_0021() {
        return true;
    }

    private static String id_11661(String... var0) {
        if (var0 == null) {
            return "";
        }

        for (String var4 : var0) {
            if (var4 != null && !var4.isBlank()) {
                return var4.trim();
            }
        }

        return "";
    }

    private static long id_11657(String var0, long var1) {
        if (var0 != null && !var0.isEmpty()) {
            try {
                return Long.parseLong(var0);
            } catch (NumberFormatException var6) {
                return var1;
            }
        } else {
            return var1;
        }
    }

    public String id_11684() {
        return this.id_10991;
    }

    public String id_11685() {
        return this.id_5503;
    }

    public String id_6120() {
        return this.Cls_582;
    }

    private static String id_3178(String var0) {
        return var0 == null ? "" : var0;
    }

    private static int id_4798(int var0) {
        return Integer.reverse(var0);
    }

    private static ClassLoader Cls_795(Class var0) {
        return var0.getClassLoader();
    }

    private static String id_7577(String var0, int var1, int var2, int var3) {
        return TracersModule(var0, var1, var2, var3);
    }

    private static String Cls_709(String var0, String var1) {
        return var0.concat(var1);
    }

    private static Object id_11665(Method var0, Object var1, Object[] var2) {
        try {
            return var0.invoke(var1, var2);
        } catch (ReflectiveOperationException e) {
            throw new RuntimeException(e);
        }
    }

    private static String id_6341(String var0, int var1, int var2, int var3) {
        return TracersModule(var0, var1, var2, var3);
    }

    private static ClassLoader id_4290(Class var0) {
        return var0.getClassLoader();
    }

    private static String id_11678(String var0, int var1, int var2, int var3) {
        return TracersModule(var0, var1, var2, var3);
    }

    private static int Cls_003(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    private static String[] id_9807(String var0) {
        return var0.split("\b\u0017", -1);
    }

    private static String TracersModule(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ -1950362827) + var5 ^ id_2015, 8) ^ var2 + id_6802);
        }

        return new String(var4);
    }

    private static int id_11664(int var0) {
        return Integer.reverse(var0);
    }

    private static String id_8451(String var0, int var1, int var2, int var3) {
        return TracersModule(var0, var1, var2, var3);
    }

    private static String id_2061(String var0, String var1) {
        return var0.concat(var1);
    }

    private static String id_11686(String var0, int var1, int var2, int var3) {
        return TracersModule(var0, var1, var2, var3);
    }

    private static int id_7594(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    private static int id_11666(int var0) {
        return Integer.reverse(var0);
    }

    private static String id_11676(String var0, int var1, int var2, int var3) {
        return TracersModule(var0, var1, var2, var3);
    }

    private static String id_11663(String var0, String var1) {
        return var0.concat(var1);
    }

    private static String id_7256(String var0, String var1) {
        return var0.concat(var1);
    }

    private static int id_3538(int var0) {
        return Integer.reverse(var0);
    }

    private static int id_11677(int var0) {
        return Integer.reverse(var0);
    }

    private static String id_11687(String var0, int var1, int var2, int var3) {
        return TracersModule(var0, var1, var2, var3);
    }

    private static String id_11679(String var0, int var1, int var2, int var3) {
        return TracersModule(var0, var1, var2, var3);
    }

    private static String id_11680(String var0, int var1, int var2, int var3) {
        return TracersModule(var0, var1, var2, var3);
    }

    private static int Cls_613(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    private static String id_1912(String var0, int var1, int var2, int var3) {
        return TracersModule(var0, var1, var2, var3);
    }

    private static String id_5007(String var0, int var1, int var2, int var3) {
        return TracersModule(var0, var1, var2, var3);
    }

    private static String id_5834(String var0, int var1, int var2, int var3) {
        return TracersModule(var0, var1, var2, var3);
    }

    public String id_11688() {
        return "LauncherSession{present="
            + this.Cls_515
            + ", user="
            + this.id_11374
            + ", uid="
            + this.id_2170
            + ", plan="
            + this.id_2873
            + ", hwid="
            + (this.id_11658.isEmpty() ? "<empty>" : this.id_11658.substring(0, Math.min(8, this.id_11658.length())) + "...")
            + "}";
    }

    private static int id_0440(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    private static String id_5853(String var0, int var1, int var2, int var3) {
        return TracersModule(var0, var1, var2, var3);
    }

    private static int Cls_732(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    private static String id_11689(String var0, int var1, int var2, int var3) {
        return TracersModule(var0, var1, var2, var3);
    }

    private static String id_5875(String var0, int var1, int var2, int var3) {
        return TracersModule(var0, var1, var2, var3);
    }
}
