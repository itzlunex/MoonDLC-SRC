package us.m0vy.moondlc.m0vyguard;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.Locale;
import javax.swing.JOptionPane;
import javax.swing.UIManager;

public final class LauncherGuard {
    private static volatile boolean id_3326;
    private static final int id_11454 = -828632613;
    private static final int id_3222 = 42085507;

    private LauncherGuard() {
    }

    public static void id_10277() {
        LauncherSession launcherSession = LauncherSession.getInstance();
        if (!launcherSession.isLauncherPresent()) {
            showFatalError(
                "Moondlc requires the official launcher.\nPlease start the game through MegaSelfCode."
            );
        }

        if (launcherSession.id_11458() > 0L && !id_11457(launcherSession.id_11458())) {
            showFatalError("Launcher process is not running.\nPlease start the game through MegaSelfCode.");
        }

        if (launcherSession.getUsername().isEmpty()) {
            showFatalError(
                "No username provided by the launcher.\nPlease log in and start the game through MegaSelfCode."
            );
        }

        if (launcherSession.getHwid().isEmpty() || "UNKNOWN-HWID".equalsIgnoreCase(launcherSession.getHwid())) {
            showFatalError("No valid HWID provided by the launcher.\nPlease start the game through MegaSelfCode.");
        }

        if (launcherSession.id_5042().isEmpty()) {
            showFatalError("No auth ticket provided by the launcher.\nPlease start the game through MegaSelfCode.");
        }

        id_3326 = true;
        System.out.println("[LauncherGuard] Session verified: " + launcherSession.getUsername() + " (uid=" + launcherSession.getUid() + ")");
    }

    public static void id_5260() {
        if (!id_3326) {
            showFatalError("LauncherGuard was never verified.\nPlease start the game through MegaSelfCode.");
        }

        LauncherSession launcherSession = LauncherSession.getInstance();
        if (launcherSession.id_11458() > 0L && !id_11457(launcherSession.id_11458())) {
            showFatalError("Launcher was closed.\nThe game requires the launcher to be running.");
        }

        String text = launcherSession.getHwid();
        if (text == null || text.isEmpty() || "UNKNOWN-HWID".equalsIgnoreCase(text)) {
            showFatalError("HWID was invalid or missing.\nTampering detected.");
        }

        String text2 = launcherSession.getUsername();
        if (text2 == null || text2.isEmpty()) {
            showFatalError("Username was invalid or missing.\nTampering detected.");
        }
    }

    private static void showFatalError(String text) {
        System.err.println("[LauncherGuard] FATAL: " + text.replace("\n", " | "));

        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            JOptionPane.showMessageDialog(null, text, "Moondlc - Launcher Required", 0);
        } catch (Exception exception) {
        }

        Runtime.getRuntime().halt(1);
    }

    public static boolean Cls_243() {
        return id_3326;
    }

    private static boolean id_11457(long var0) {
        try {
            String property = System.getProperty("os.name", "")
                .toLowerCase(Locale.ROOT);
            if (!property.contains("win")) {
                return true;
            }

            ProcessBuilder processBuilder = new ProcessBuilder("cmd.exe", "/c", "tasklist /FI \"PID eq " + var0 + "\" /NH");
            processBuilder.redirectErrorStream(true);
            Process process = processBuilder.start();
            StringBuilder builder = new StringBuilder();
            BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream(), StandardCharsets.UTF_8));

            String line;
            try {
                while ((line = reader.readLine()) != null) {
                    builder.append(line);
                }
            } catch (Throwable throwable) {
                try {
                    id_11014(reader);
                } catch (Throwable throwable2) {
                    throwable.addSuppressed(throwable2);
                }

                throw throwable;
            }

            reader.close();
            process.waitFor();
            String builder2 = builder.toString();
            return builder2.contains(String.valueOf(var0));
        } catch (Exception exception) {
            return true;
        }
    }

    private static void id_11014(BufferedReader reader) {
        try {
            reader.close();
        } catch (java.io.IOException ignored) {
        }
    }
}
