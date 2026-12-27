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

    private static String[] r868if7hynx(String var0) {
        return var0.split("\u0006\u0014", -1);
    }

    public static void id_10277() {
        Cls_834 var0 = Cls_834.id_4767();
        if (!id_11455(var0)) {
            id_10887(
                id_5920("롞减\ue708ᠯ醞뽡塇\uf1abἲ蠒뒠彫\ue86cᓆ༞쀣哂꽽⁆Ӱ", id_6222(-1390735211, 8), -709698021, -1245161602)
                    .concat(" official launcher.\nP")
                    .concat(
                        id_5920(
                            "妋\uef65⁚裏켳恉ꦱᝃq䧑圑뀞覍\uf77a偺\udcacꜤ途벣䝄\ud828곛蜔",
                            302553217,
                            -1187148733,
                            id_0184(1119614382, 21)
                        )
                    )
                    .concat("rough MegaSelfCode.")
            );
        }

        if (id_11456(var0) > 0L && !id_11457(var0.id_11458())) {
            id_10887("Launcher process is not running.\nPlease start the game through MegaSelfCode.");
        }

        if (var0.id_4768().isEmpty()) {
            id_10887(
                id_8335(
                        "SpeedModule username provided by the lau",
                        id_5920(
                            "\ue413㟉칹芽ឝ\uee6a䊬쟝癖ꊔ\ue7a1㘘ዱ箖陥犭㮀id_11459㋒鯫显몈\u0bbc☓\udaac毐셡ય",
                            -1784399817,
                            -949075359,
                            id_9857(1552250859, 28)
                        )
                    )
                    .concat("rt the game through MegaSelfCode.")
            );
        }

        if (var0.id_4714().isEmpty() || id_11460("UNKNOWN-HWID", id_11461(var0))) {
            id_2621("SpeedModule valid HWID provided by the launcher.\nPlease start the game through MegaSelfCode.");
        }

        if (var0.id_5042().isEmpty()) {
            id_10887("SpeedModule auth ticket provided by the launcher.\nPlease start the game through MegaSelfCode.");
        }

        id_3326 = true;
        System.out.println("[LauncherGuard] Session verified: " + id_11462(var0) + " (uid=" + var0.id_7616() + ")");
    }

    public static void id_5260() {
        if (!id_3326) {
            RemovalsModule(
                id_11464("LauncherGuard was n", "ever verified.\nPleas")
                    .concat(id_9660("监잻派ᚖި終틣枌ᴪክ㞗씹狏韢ԡ䊋ퟵ敞ꈗ跊㔜", 1572385963, id_8722(268862196) ^ 148260287, 1007186597))
                    .concat("ugh MegaSelfCode.")
            );
        }

        Cls_834 var0 = id_11465();
        if (var0.id_11458() > 0L && !id_11457(id_7259(var0))) {
            id_10887("Launcher was closed.\nThe game requires the launcher to be running.");
        }

        String var1 = var0.id_4714();
        if (var1 == null || var1.isEmpty() || "UNKNOWN-HWID".equalsIgnoreCase(var1)) {
            id_10887("HWID was invalid or missing.\nTampering detected.");
        }

        String var2 = var0.id_4768();
        if (var2 == null || var2.isEmpty()) {
            SprintModule("Username was invalid or missing.\nTampering detected.");
        }
    }

    private static int id_6222(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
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

    private static String id_11466(String var0, int var1, int var2, int var3) {
        return id_5920(var0, var1, var2, var3);
    }

    private static int id_0184(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    private static String id_11467(String var0, int var1, int var2, int var3) {
        return id_5920(var0, var1, var2, var3);
    }

    private static String id_5920(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft((var1 ^ var3 ^ 903547652) + id_11454 ^ Integer.reverse(var2 + var5 * -127096409), 24) - id_3222);
        }

        return new String(var4);
    }

    private static long id_11456(Cls_834 var0) {
        return var0.id_11458();
    }

    private static boolean id_11455(Cls_834 var0) {
        return var0.id_5040();
    }

    private static int id_9857(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    private static String id_8335(String var0, String var1) {
        return var0.concat(var1);
    }

    private static boolean id_11457(long var0) {
        try {
            String var2 = System.getProperty(id_11468("䶛\ue84e捈귿硛䕥\ueda6", id_11469(515249121, 23), 1490054804, 556022415), "")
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

    private static String id_11470(String var0, int var1, int var2, int var3) {
        return id_5920(var0, var1, var2, var3);
    }

    private static String id_7680(String var0, int var1, int var2, int var3) {
        return id_5920(var0, var1, var2, var3);
    }

    private static long id_7259(Cls_834 var0) {
        return var0.id_11458();
    }

    private static void id_2621(String var0) {
        id_10887(var0);
    }

    private static boolean id_11460(String var0, String var1) {
        return var0.equalsIgnoreCase(var1);
    }

    private static String id_11461(Cls_834 var0) {
        return var0.id_4714();
    }

    private static int id_8722(int var0) {
        return Integer.reverse(var0);
    }

    private static String id_11471(String var0, int var1, int var2, int var3) {
        return id_5920(var0, var1, var2, var3);
    }

    private static String id_9660(String var0, int var1, int var2, int var3) {
        return id_5920(var0, var1, var2, var3);
    }

    private static String id_11472(String var0, int var1, int var2, int var3) {
        return id_5920(var0, var1, var2, var3);
    }

    private static String id_11473(String var0, int var1, int var2, int var3) {
        return id_5920(var0, var1, var2, var3);
    }

    private static String id_11474(String var0, int var1, int var2, int var3) {
        return id_5920(var0, var1, var2, var3);
    }

    private static String[] id_7514(String var0) {
        return var0.split("\u0006\u0017", -1);
    }

    private static String id_11464(String var0, String var1) {
        return var0.concat(var1);
    }

    private static void RemovalsModule(String var0) {
        id_10887(var0);
    }

    private static String id_11475(String var0, int var1, int var2, int var3) {
        return id_5920(var0, var1, var2, var3);
    }

    private static String id_11476(String var0, int var1, int var2, int var3) {
        return id_5920(var0, var1, var2, var3);
    }

    private static void SprintModule(String var0) {
        id_10887(var0);
    }

    private static String id_11477(String var0, int var1, int var2, int var3) {
        return id_5920(var0, var1, var2, var3);
    }

    private static Cls_834 id_11465() {
        return Cls_834.id_4767();
    }

    private static String id_10908(String var0, int var1, int var2, int var3) {
        return id_5920(var0, var1, var2, var3);
    }

    private static String id_11462(Cls_834 var0) {
        return var0.id_4768();
    }

    private static int id_11469(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    private static String id_11468(String var0, int var1, int var2, int var3) {
        return id_5920(var0, var1, var2, var3);
    }

    private static void id_11014(BufferedReader var0) {
        try {
            var0.close();
        } catch (java.io.IOException ignored) {
        }
    }
}
