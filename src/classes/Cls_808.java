package us.m0vy.moondlc.m0vyguard;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.nio.charset.StandardCharsets;
import java.util.Locale;
import javax.swing.JOptionPane;
import javax.swing.UIManager;

public final class Cls_808 {
    private static volatile boolean id_3326;
    private static final int id_11454 = -828632613;
    private static final int id_3222 = 42085507;
    private static final int id_10858 = 1668935349;
    private static final int id_5957 = 1699906965;
    private static final int mcaymxwsass = -854470069;
    private static final int g4pgujemx4l3u = -1537641339;

    private Cls_808() {
    }



    private static String[] r868if7hynx(String var0) {
        return var0.split("\u0006\u0014", -1);
    }

    public static void id_10277() {
        int var1 = -464397882;
        var1 = Integer.rotateLeft(var1 * 61970599, 13) ^ 235678232;
        int var2 = var1 ^ 235999885;
        if ((var2 ^ var1) != 235999885) {
            int var10000 = (-364852405 ^ var1) - -1746924110;
        }

        Cls_834 var0 = Cls_834.id_4767();
        if (!id_11455(var0)) {
            id_10887(
                id_5920("롞减\ue708ᠯ醞뽡塇\uf1abἲ蠒뒠彫\ue86cᓆ༞쀣哂꽽⁆Ӱ", id_6222(1272856417 ^ -423284748, 8), 621316067 ^ -256222728, 989696099 + 2060109595)
                    .concat(" official launcher.\nP")
                    .concat(
                        id_5920(
                            "妋\uef65⁚裏켳恉ꦱᝃq䧑圑뀞覍\uf77a偺\udcacꜤ途벣䝄\ud828곛蜔",
                            Integer.rotateLeft(-1651465995 ^ -1935564079, 23),
                            -738174333 + -448974400,
                            id_0184(697152902 ^ 1798717480, 21)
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
                            Integer.reverse(-1541421215) ^ 323469330,
                            -768547948 - 180527411,
                            id_9857(-583029194 ^ -2118460963, 28)
                        )
                    )
                    .concat("rt the game through MegaSelfCode.")
            );
        }

        if (var0.id_4714().isEmpty() || id_11460("UNKNOWN-HWID", id_11461(var0))) {
            id_2621("SpeedModule valid HWID provided by the launcher.\nPlease start the game through MegaSelfCode.");
        }

        if (var0.id_5042().isEmpty()) {
            id_10887("SpeedModule auth ticket provided by".concat(" the launcher.\nPlease start t").concat("he game through MegaSelfCode."));
        }

        id_3326 = true;
        System.out.println("[LauncherGuard] Session verified: " + id_11462(var0) + " (uid=" + var0.id_7616() + ")");
    }

    private static CallSite poz5di5vj(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8]
                        ^ Integer.rotateLeft(var4 ^ mcaymxwsass ^ var1.hashCode() ^ var5 + g4pgujemx4l3u ^ var8 * 389416937 ^ mcaymxwsass, 22)
                        ^ g4pgujemx4l3u
                );
            }

            String[] var9 = r868if7hynx(new String(var7));
            int var10 = Integer.parseInt(var9[0]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[3], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[2], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[2], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }

    private static CallSite id_11463(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -934484551;
            var15 = Integer.rotateLeft(var15 * -1825574953, 4) ^ -1560194724;
            var15 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var15;
            var15 = Integer.rotateRight((var2 != null ? System.identityHashCode(var2) : 0) ^ var15, 25);
            int var16 = var15 ^ 1176814027;
            if ((var16 ^ var15) != 1176814027) {
                int var10000 = (-1905777550 ^ var15) + -509873731;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.reverse((var4 ^ id_10858 ^ var1.hashCode() ^ var5 + id_5957 + var8 * -538393789) + id_10858) ^ id_5957);
            }

            String[] var9 = id_7514(new String(var7));
            int var10 = Integer.parseInt(var9[0]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[3], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[2], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[2], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var17) {
            throw new BootstrapMethodError(var17);
        }
    }

    public static void id_5260() {
        int var3 = -1566706597;
        var3 = Integer.rotateLeft(var3 * 1285439325, 15) ^ -282826553;
        int var4 = var3 ^ -509332408;
        if ((var4 ^ var3) != -509332408) {
            int var10000 = (1127858195 ^ var3) + 1034228095;
        }

        if (!id_3326) {
            RemovalsModule(
                id_11464("LauncherGuard was n", "ever verified.\nPleas")
                    .concat(id_9660("监잻派ᚖި終틣枌ᴪክ㞗씹狏韢ԡ䊋ퟵ敞ꈗ跊㔜", 66880961 + 1505505002, id_8722(268862196) ^ 148260287, 2104345740 + -1097159143))
                    .concat("ugh MegaSelfCode.")
            );
        }

        Cls_834 var0 = id_11465();
        if (var0.id_11458() > 0L && !id_11457(id_7259(var0))) {
            id_10887("Launcher was closed.\nThe game requires the launcher to be running.");
        }

        String var1 = var0.id_4714();
        if (var1 == null || var1.isEmpty() || "UNKNOWN-HWID".equalsIgnoreCase(var1)) {
            id_10887("HWID was in".concat("valid or missi").concat("ng.\nTampering").concat(" detected."));
        }

        String var2 = var0.id_4768();
        if (var2 == null || var2.isEmpty()) {
            SprintModule("Username was invalid or miss".concat("ing.\nTampering detected."));
        }
    }

    private static int id_6222(int var0, int var1) {
        int var2 = -1031448250;
        var2 = Integer.rotateLeft(var2 * 1378743363, 6) ^ 1296200773;
        var2 = Integer.rotateRight(var1 ^ var2, 21);
        int var3 = var2 ^ 325484519;
        if ((var3 ^ var2) != 325484519) {
            int var10000 = (-773642591 ^ var2) + 1248892028;
        }

        return Integer.rotateLeft(var0, var1);
    }

    private static void id_10887(String var0) {
        try {
            int var2 = -1317759060;
            var2 = Integer.rotateLeft(var2 * -546841331, 20) ^ -1150687926;
            var2 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 21);
            int var3 = var2 ^ -1083515301;
            if ((var3 ^ var2) != -1083515301) {
                int var10000 = (236866039 ^ var2) + -83173143;
            }

            if ((475 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var5) {
            throw null;
        }

        System.err.println("[LauncherGuard] FATAL: " + var0.replace("\n", " | "));

        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            JOptionPane.showMessageDialog(null, var0, "Moondlc - Launcher Required", 0);
        } catch (Exception var4) {
        }

        Runtime.getRuntime().halt(1);
    }

    public static boolean Cls_243() {
        int var0 = 587598314;
        var0 = Integer.rotateLeft(var0 * 185298937, 24) ^ 204542748;
        int var1 = var0 ^ -588878048;
        if ((var1 ^ var0) != -588878048) {
            int var10000 = (-2070838 ^ var0) - 668673922;
        }

        return id_3326;
    }

    private static String id_11466(String var0, int var1, int var2, int var3) {
        int var4 = -293827750;
        var4 = Integer.rotateLeft(var4 * -185993303, 20) ^ -2001255273;
        var4 = var1 ^ var4;
        var4 = Integer.rotateLeft(var2 ^ var4, 19);
        int var5 = var4 ^ -1099017210;
        if ((var5 ^ var4) != -1099017210) {
            int var10000 = (1342365532 ^ var4) + -2049220821;
        }

        return id_5920(var0, var1, var2, var3);
    }

    private static int id_0184(int var0, int var1) {
        int var2 = -1760914469;
        var2 = Integer.rotateLeft(var2 * -1903177905, 10) ^ -768935480;
        int var3 = var2 ^ -934649181;
        if ((var3 ^ var2) != -934649181) {
            int var10000 = (1598091640 ^ var2) - -209007077;
        }

        return Integer.rotateLeft(var0, var1);
    }

    private static String id_11467(String var0, int var1, int var2, int var3) {
        int var4 = 1190548205;
        var4 = Integer.rotateLeft(var4 * -27882865, 10) ^ -282736007;
        var4 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var4;
        var4 = var1 ^ var4;
        int var5 = var4 ^ -600279681;
        if ((var5 ^ var4) != -600279681) {
            int var10000 = (-1697765486 ^ var4) - -1817393386;
        }

        return id_5920(var0, var1, var2, var3);
    }

    private static String id_5920(String var0, int var1, int var2, int var3) {
        try {
            int var6 = -1286623881;
            var6 = Integer.rotateLeft(var6 * -1948176701, 19) ^ -863493433;
            var6 = var1 ^ var6;
            int var7 = var6 ^ 609521758;
            if ((var7 ^ var6) != 609521758) {
                int var10000 = (-1759822551 ^ var6) + -1658098556;
            }

            if ((599 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var8) {
            throw null;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft((var1 ^ var3 ^ 903547652) + id_11454 ^ Integer.reverse(var2 + var5 * -127096409), 24) - id_3222);
        }

        return new String(var4);
    }

    private static long id_11456(Cls_834 var0) {
        int var1 = -64559521;
        var1 = Integer.rotateLeft(var1 * -1982020421, 3) ^ -772996588;
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 21);
        int var2 = var1 ^ 1435198254;
        if ((var2 ^ var1) != 1435198254) {
            int var10000 = (-1448245903 ^ var1) + -978971900;
        }

        return var0.id_11458();
    }

    private static boolean id_11455(Cls_834 var0) {
        int var1 = -402138538;
        var1 = Integer.rotateLeft(var1 * 69363999, 12) ^ 1559605115;
        int var2 = var1 ^ -289366539;
        if ((var2 ^ var1) != -289366539) {
            int var10000 = (113723299 ^ var1) - 458779574;
        }

        return var0.id_5040();
    }

    private static int id_9857(int var0, int var1) {
        int var2 = 1138915721;
        var2 = Integer.rotateLeft(var2 * -1096437405, 25) ^ 2040301592;
        var2 = Integer.rotateLeft(var0 ^ var2, 24);
        var2 = Integer.rotateLeft(var1 ^ var2, 7);
        int var3 = var2 ^ -1075532471;
        if ((var3 ^ var2) != -1075532471) {
            int var10000 = (-66661184 ^ var2) - 1704068962;
        }

        return Integer.rotateLeft(var0, var1);
    }

    private static String id_8335(String var0, String var1) {
        int var2 = Cls_367.id_6406(-1002822183);
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        var2 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 7);
        int var3 = var2 ^ 776077936;
        if ((var3 ^ var2) != 776077936) {
            int var10000 = Integer.rotateLeft(-361224279 ^ var2, 16) + 1760193714;
            var10000 = (int)(2939312976229100367L ^ var2 ^ -1272122746272613308L);
        }

        return var0.concat(var1);
    }

    private static boolean id_11457(long var0) {
        try {
            int var9 = 736032389;
            var9 = Integer.rotateLeft(var9 * 188087381, 7) ^ 1221501770;
            int var10 = var9 ^ 958043852;
            if ((var10 ^ var9) != 958043852) {
                int var10000 = (314859593 ^ var9) + -1599328820;
            }

            String var2 = System.getProperty(id_11468("䶛\ue84e捈귿硛䕥\ueda6", id_11469(479216544 ^ 36065345, 23), -1248377329 + -1556535163, -1025038295 - -1581060710), "")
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
        int var4 = -1357864530;
        var4 = Integer.rotateLeft(var4 * 1196296293, 18) ^ -1098246916;
        var4 = Integer.rotateLeft(var2 ^ var4, 20);
        int var5 = var4 ^ -2058606021;
        if ((var5 ^ var4) != -2058606021) {
            int var10000 = (710708117 ^ var4) + 445358940;
        }

        return id_5920(var0, var1, var2, var3);
    }

    private static String id_7680(String var0, int var1, int var2, int var3) {
        int var4 = Cls_367.id_6406(-1800938133);
        var4 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var4, 8);
        var4 = Integer.rotateRight(var1 ^ var4, 21);
        int var5 = var4 ^ 1238529812;
        if ((var5 ^ var4) != 1238529812) {
            int var10000 = (Integer.rotateRight(-579491201 ^ var4, 14) - -711113572) * -579491201;
        }

        return id_5920(var0, var1, var2, var3);
    }

    private static long id_7259(Cls_834 var0) {
        int var1 = Cls_367.id_6406(79341656);
        int var2 = var1 ^ 1185057744;
        if ((var2 ^ var1) != 1185057744) {
            int var10000 = Integer.rotateLeft(1108878216 ^ var1, 11) + 88730803;
        }

        return var0.id_11458();
    }

    private static void id_2621(String var0) {
        int var1 = -1004917575;
        var1 = Integer.rotateLeft(var1 * -914149247, 26) ^ -118474881;
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 8);
        int var2 = var1 ^ -1088266519;
        if ((var2 ^ var1) != -1088266519) {
            int var10000 = (2067296848 ^ var1) + 1008177231;
        }

        id_10887(var0);
    }

    private static boolean id_11460(String var0, String var1) {
        int var2 = -78546130;
        var2 = Integer.rotateLeft(var2 * -717259211, 19) ^ -1321232556;
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        int var3 = var2 ^ 834639533;
        if ((var3 ^ var2) != 834639533) {
            int var10000 = (-890311293 ^ var2) - 191382508;
        }

        return var0.equalsIgnoreCase(var1);
    }

    private static String id_11461(Cls_834 var0) {
        int var1 = -719824055;
        var1 = Integer.rotateLeft(var1 * -1148016389, 19) ^ -245412384;
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 10);
        int var2 = var1 ^ -470124358;
        if ((var2 ^ var1) != -470124358) {
            int var10000 = (920790003 ^ var1) - 761319007;
        }

        return var0.id_4714();
    }

    private static int id_8722(int var0) {
        int var1 = Cls_367.id_6406(-1389152738);
        var1 = var0 ^ var1;
        int var2 = var1 ^ -1327096849;
        if ((var2 ^ var1) != -1327096849) {
            int var10000 = (Integer.rotateLeft(500510193 ^ var1, 6) + -1590808726) * 500510193;
            var10000 = (int)(-2348763767785591985L ^ var1 ^ -366899221171268834L);
        }

        return Integer.reverse(var0);
    }

    private static String id_11471(String var0, int var1, int var2, int var3) {
        int var4 = Cls_367.id_6406(-1206181151);
        var4 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var4;
        var4 = var1 ^ var4;
        int var5 = var4 ^ 1919042242;
        if ((var5 ^ var4) != 1919042242) {
            int var10000 = Integer.rotateRight(-898015197 ^ var4, 12) + -1995422856;
        }

        return id_5920(var0, var1, var2, var3);
    }

    private static String id_9660(String var0, int var1, int var2, int var3) {
        int var4 = 749774475;
        var4 = Integer.rotateLeft(var4 * 974914485, 8) ^ 1131831944;
        var4 = var1 ^ var4;
        int var5 = var4 ^ 42363420;
        if ((var5 ^ var4) != 42363420) {
            int var10000 = (775343255 ^ var4) - -1107444454;
        }

        return id_5920(var0, var1, var2, var3);
    }

    private static String id_11472(String var0, int var1, int var2, int var3) {
        int var4 = 495001911;
        var4 = Integer.rotateLeft(var4 * -974631797, 15) ^ -1299516135;
        var4 = var2 ^ var4;
        int var5 = var4 ^ -1011925718;
        if ((var5 ^ var4) != -1011925718) {
            int var10000 = (-567403491 ^ var4) - 1628866357;
        }

        return id_5920(var0, var1, var2, var3);
    }

    private static String id_11473(String var0, int var1, int var2, int var3) {
        int var4 = 1899899020;
        var4 = Integer.rotateLeft(var4 * -1505493221, 22) ^ -223008315;
        var4 = Integer.rotateLeft(var3 ^ var4, 27);
        int var5 = var4 ^ 1190464867;
        if ((var5 ^ var4) != 1190464867) {
            int var10000 = (936060399 ^ var4) - 371019568;
        }

        return id_5920(var0, var1, var2, var3);
    }

    private static String id_11474(String var0, int var1, int var2, int var3) {
        int var4 = 200856045;
        var4 = Integer.rotateLeft(var4 * 1244046231, 23) ^ 376985837;
        var4 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var4, 20);
        var4 = var1 ^ var4;
        int var5 = var4 ^ -1902916637;
        if ((var5 ^ var4) != -1902916637) {
            int var10000 = (-2056578546 ^ var4) - -1765042998;
        }

        return id_5920(var0, var1, var2, var3);
    }

    private static String[] id_7514(String var0) {
        int var1 = 319311173;
        var1 = Integer.rotateLeft(var1 * -1850666477, 25) ^ 133429384;
        int var2 = var1 ^ 1672481545;
        if ((var2 ^ var1) != 1672481545) {
            int var10000 = (1891124812 ^ var1) + -1328710957;
        }

        return var0.split("\u0006\u0017", -1);
    }

    private static String id_11464(String var0, String var1) {
        int var2 = 1147638807;
        var2 = Integer.rotateLeft(var2 * 64032161, 4) ^ 1349989329;
        var2 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 17);
        int var3 = var2 ^ 432413463;
        if ((var3 ^ var2) != 432413463) {
            int var10000 = (1570868992 ^ var2) - 467592484;
        }

        return var0.concat(var1);
    }

    private static void RemovalsModule(String var0) {
        int var1 = -46923298;
        var1 = Integer.rotateLeft(var1 * 2082280549, 23) ^ -1259579023;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 683315684;
        if ((var2 ^ var1) != 683315684) {
            int var10000 = (-712077254 ^ var1) + -2112130882;
        }

        id_10887(var0);
    }

    private static String id_11475(String var0, int var1, int var2, int var3) {
        int var4 = -1879023248;
        var4 = Integer.rotateLeft(var4 * 2081190999, 19) ^ 1903114981;
        var4 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var4, 25);
        var4 = Integer.rotateRight(var3 ^ var4, 9);
        int var5 = var4 ^ 1971873715;
        if ((var5 ^ var4) != 1971873715) {
            int var10000 = (-444070205 ^ var4) - -927684368;
        }

        return id_5920(var0, var1, var2, var3);
    }

    private static String id_11476(String var0, int var1, int var2, int var3) {
        int var4 = 1903593151;
        var4 = Integer.rotateLeft(var4 * -2032094093, 6) ^ -177016376;
        var4 = var1 ^ var4;
        var4 = Integer.rotateLeft(var3 ^ var4, 12);
        int var5 = var4 ^ -684352097;
        if ((var5 ^ var4) != -684352097) {
            int var10000 = (-1505551584 ^ var4) + 352116958;
        }

        return id_5920(var0, var1, var2, var3);
    }

    private static void SprintModule(String var0) {
        int var1 = -1786798198;
        var1 = Integer.rotateLeft(var1 * 555503289, 5) ^ 877596991;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -1980715678;
        if ((var2 ^ var1) != -1980715678) {
            int var10000 = (479146728 ^ var1) + 1248972889;
        }

        id_10887(var0);
    }

    private static String id_11477(String var0, int var1, int var2, int var3) {
        int var4 = 1397818346;
        var4 = Integer.rotateLeft(var4 * 1898745805, 13) ^ 794868267;
        var4 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var4, 26);
        var4 = var1 ^ var4;
        int var5 = var4 ^ -248331712;
        if ((var5 ^ var4) != -248331712) {
            int var10000 = (-1570520662 ^ var4) + 223066764;
        }

        return id_5920(var0, var1, var2, var3);
    }

    private static Cls_834 id_11465() {
        int var0 = -1690407058;
        var0 = Integer.rotateLeft(var0 * -1744641249, 18) ^ -2101784481;
        int var1 = var0 ^ 1497669093;
        if ((var1 ^ var0) != 1497669093) {
            int var10000 = (-1032129909 ^ var0) + 1724445451;
        }

        return Cls_834.id_4767();
    }

    private static String id_10908(String var0, int var1, int var2, int var3) {
        int var4 = 11622706;
        var4 = Integer.rotateLeft(var4 * -1201777617, 25) ^ 342545071;
        var4 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var4;
        var4 = Integer.rotateRight(var1 ^ var4, 20);
        int var5 = var4 ^ 1612469807;
        if ((var5 ^ var4) != 1612469807) {
            int var10000 = (1621954333 ^ var4) + 2043738355;
        }

        return id_5920(var0, var1, var2, var3);
    }

    private static String id_11462(Cls_834 var0) {
        int var1 = 2017393505;
        var1 = Integer.rotateLeft(var1 * -1897998843, 13) ^ 1146637434;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 1181381162;
        if ((var2 ^ var1) != 1181381162) {
            int var10000 = (1045727563 ^ var1) - -100197003;
        }

        return var0.id_4768();
    }

    private static int id_11469(int var0, int var1) {
        int var2 = 178677119;
        var2 = Integer.rotateLeft(var2 * 1238085601, 15) ^ 120594008;
        var2 = var0 ^ var2;
        var2 = Integer.rotateLeft(var1 ^ var2, 16);
        int var3 = var2 ^ -5402711;
        if ((var3 ^ var2) != -5402711) {
            int var10000 = (-183768362 ^ var2) - 1067276520;
        }

        return Integer.rotateLeft(var0, var1);
    }

    private static String id_11468(String var0, int var1, int var2, int var3) {
        int var4 = -1841134843;
        var4 = Integer.rotateLeft(var4 * 71769549, 16) ^ -590242512;
        var4 = var1 ^ var4;
        var4 = Integer.rotateLeft(var2 ^ var4, 11);
        int var5 = var4 ^ -898659532;
        if ((var5 ^ var4) != -898659532) {
            int var10000 = (1479346225 ^ var4) + -1370565114;
        }

        return id_5920(var0, var1, var2, var3);
    }

    private static void id_11014(BufferedReader var0) {
        int var1 = 655804275;
        var1 = Integer.rotateLeft(var1 * -210950711, 11) ^ -1055658049;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 19);
        int var2 = var1 ^ 568668988;
        if ((var2 ^ var1) != 568668988) {
            int var10000 = (116651087 ^ var1) - -912993798;
        }

        try {
            var0.close();
        } catch (java.io.IOException ignored) {
        }
    }
}
