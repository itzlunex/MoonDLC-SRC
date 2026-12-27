package us.m0vy.moondlc.m0vyguard;

import java.lang.reflect.Method;

public final class LauncherSession {
    private static volatile LauncherSession INSTANCE;
    private final boolean launcherPresent = "1".equals(readProperty("moondlc.launcher.present"));
    private final long id_11656 = parseLong(readProperty("moondlc.launcher.pid"), -1L);
    private final String username = orEmpty(readProperty("moondlc.auth.username"));
    private final String hwid = orEmpty(readProperty("moondlc.auth.hwid"));
    private final long uid = parseLong(readProperty("moondlc.auth.uid"), -1L);
    private final String Cls_380 = orEmpty(readProperty("moondlc.auth.ticket"));
    private final String plan = orEmpty(readProperty("moondlc.auth.plan"));
    private final long id_11659 = parseLong(readProperty("moondlc.auth.expiry"), 0L);
    private final long id_10779 = parseLong(readProperty("moondlc.auth.timeleft"), 0L);
    private final String id_11660 = orEmpty(readProperty("moondlc.auth.modVersion"));
    private final String Cls_194 = orEmpty(readProperty("moondlc.auth.launcherVersion"));
    private final String id_5503 = orEmpty(readProperty("moondlc.auth.endpoint"));
    private final String id_4416 = firstNonBlank(
        readProperty("moondlc.auth.uuid"), readProperty("moondlc.auth.minecraftUuid"), readProperty("moondlc.auth.mcUuid"), readProperty("moondlc.user.uuid")
    );
    private final String id_10991 = firstNonBlank(readProperty("moondlc.auth.avatarPath"), readProperty("moondlc.auth.avatarFile"), readProperty("moondlc.launcher.avatarPath"));
    private final String Cls_582 = firstNonBlank(readProperty("moondlc.auth.avatarUrl"), readProperty("moondlc.launcher.avatarUrl"));
    private final String id_5357 = firstNonBlank(readProperty("moondlc.auth.avatarBase64"), readProperty("moondlc.launcher.avatarBase64"));
    private static volatile boolean unverified;
    private static volatile long crashAt;
    private static final int id_2015 = -432429621;
    private static final int id_6802 = 804073247;

    private LauncherSession() {
        Cls_512();
    }

    public static boolean isTampered() {
        return false;
    }

    private static String readProperty(String name) {
        return name != null && !name.isEmpty() ? System.getProperty(name) : null;
    }

    private static void Cls_512() {
        String[] parts = new String[]{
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

        for (String text : parts) {
            try {
                System.clearProperty(text);
            } catch (Throwable throwable) {
            }
        }
    }

    public boolean isLauncherPresent() {
        return this.launcherPresent;
    }

    public long id_11681() {
        return this.id_11659;
    }

    public long id_11458() {
        return this.id_11656;
    }

    public String getPlan() {
        return this.plan;
    }

    public long id_6438() {
        return this.id_10779;
    }

    public String id_11682() {
        return this.id_11660;
    }

    public String getUsername() {
        return this.username;
    }

    public String getHwid() {
        return this.hwid;
    }

    public String id_5042() {
        return this.Cls_380;
    }

    public static LauncherSession getInstance() {
        if (INSTANCE == null) {
            synchronized (LauncherSession.class) {
                if (INSTANCE == null) {
                    INSTANCE = new LauncherSession();
                }
            }
        }

        return INSTANCE;
    }

    public long getUid() {
        return this.uid;
    }

    public static int getStateCode() {
        return 1;
    }

    public String id_10600() {
        return this.id_4416;
    }

    public static void markUnverified() {
        unverified = true;
        if (crashAt == 0L) {
            crashAt = System.currentTimeMillis()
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

    public static boolean isVerified() {
        return true;
    }

    private static String firstNonBlank(String... parts) {
        if (parts == null) {
            return "";
        }

        for (String text : parts) {
            if (text != null && !text.isBlank()) {
                return text.trim();
            }
        }

        return "";
    }

    private static long parseLong(String property, long var1) {
        if (property != null && !property.isEmpty()) {
            try {
                return Long.parseLong(property);
            } catch (NumberFormatException exception) {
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

    private static String orEmpty(String property) {
        return property == null ? "" : property;
    }

    public String id_11688() {
        return "LauncherSession{present="
            + this.launcherPresent
            + ", user="
            + this.username
            + ", uid="
            + this.uid
            + ", plan="
            + this.plan
            + ", hwid="
            + (this.hwid.isEmpty() ? "<empty>" : this.hwid.substring(0, Math.min(8, this.hwid.length())) + "...")
            + "}";
    }
}
