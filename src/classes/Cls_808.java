package us.m0vy.moondlc.m0vyguard;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.Locale;
import javax.swing.JOptionPane;
import javax.swing.UIManager;

public final class Cls_808 {
    private static volatile boolean id_3326;
    private static final int id_11454 = -828632613;
    private static final int id_3222 = 42085507;

    private Cls_808() {
    }

    public static void id_10277() {
        Cls_834 var0 = Cls_834.id_4767();
        if (!var0.id_5040()) {
            id_10887(
                "Moondlc requires the official launcher.\nPlease start the game through MegaSelfCode."
            );
        }

        if (var0.id_11458() > 0L && !id_11457(var0.id_11458())) {
            id_10887("Launcher process is not running.\nPlease start the game through MegaSelfCode.");
        }

        if (var0.id_4768().isEmpty()) {
            id_10887(
                "No username provided by the launcher.\nPlease log in and start the game through MegaSelfCode."
            );
        }

        if (var0.id_4714().isEmpty() || "UNKNOWN-HWID".equalsIgnoreCase(var0.id_4714())) {
            id_10887("No valid HWID provided by the launcher.\nPlease start the game through MegaSelfCode.");
        }

        if (var0.id_5042().isEmpty()) {
            id_10887("No auth ticket provided by the launcher.\nPlease start the game through MegaSelfCode.");
        }

        id_3326 = true;
        System.out.println("[LauncherGuard] Session verified: " + var0.id_4768() + " (uid=" + var0.id_7616() + ")");
    }

    public static void id_5260() {
        if (!id_3326) {
            id_10887("LauncherGuard was never verified.\nPlease start the game through MegaSelfCode.");
        }

        Cls_834 var0 = Cls_834.id_4767();
        if (var0.id_11458() > 0L && !id_11457(var0.id_11458())) {
            id_10887("Launcher was closed.\nThe game requires the launcher to be running.");
        }

        String var1 = var0.id_4714();
        if (var1 == null || var1.isEmpty() || "UNKNOWN-HWID".equalsIgnoreCase(var1)) {
            id_10887("HWID was invalid or missing.\nTampering detected.");
        }

        String var2 = var0.id_4768();
        if (var2 == null || var2.isEmpty()) {
            id_10887("Username was invalid or missing.\nTampering detected.");
        }
    }

    private static void id_10887(String var0) {
        System.err.println("[LauncherGuard] FATAL: " + var0.replace("\n", " | "));

        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            JOptionPane.showMessageDialog(null, var0, "Moondlc - Launcher Required", 0);
        } catch (Exception var4) {
        }

        Runtime.getRuntime().halt(1);
    }

    public static boolean Cls_243() {
        return id_3326;
    }

    private static boolean id_11457(long var0) {
        try {
            String var2 = System.getProperty("os.name", "")
                .toLowerCase(Locale.ROOT);
            if (!var2.contains("win")) {
                return true;
            }

            ProcessBuilder var3 = new ProcessBuilder("cmd.exe", "/c", "tasklist /FI \"PID eq " + var0 + "\" /NH");
            var3.redirectErrorStream(true);
            Process var4 = var3.start();
            StringBuilder var5 = new StringBuilder();
            BufferedReader var6 = new BufferedReader(new InputStreamReader(var4.getInputStream(), StandardCharsets.UTF_8));

            String var7;
            try {
                while ((var7 = var6.readLine()) != null) {
                    var5.append(var7);
                }
            } catch (Throwable var12) {
                try {
                    id_11014(var6);
                } catch (Throwable var11) {
                    var12.addSuppressed(var11);
                }

                throw var12;
            }

            var6.close();
            var4.waitFor();
            String var14 = var5.toString();
            return var14.contains(String.valueOf(var0));
        } catch (Exception var13) {
            return true;
        }
    }

    private static void id_11014(BufferedReader var0) {
        try {
            var0.close();
        } catch (java.io.IOException ignored) {
        }
    }
}
