package us.m0vy.moondlc.m0vyguard;

import java.io.IOException;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.Locale;
import java.util.Map;
import net.minecraft.class_310;
import net.minecraft.class_337;
import net.minecraft.class_345;
import net.minecraft.class_638;
import net.minecraft.class_746;
import us.movy.moondlc.mixin.accessors.BossBarHudAccessor;

public class Cls_470 implements Cls_595 {
    private static final int id_8014 = 23875692;
    private static final int id_8015 = -177748264;
    private static final int id_1353 = 2088436614;
    private static final int id_8016 = -325243013;
    private static final int vqzghghm28r6 = 1941163161;
    private static final int hjz9xzlcvzs7 = -1190365189;



    private static int id_3429(int var0) {
        int var1 = 705575265;
        var1 = Integer.rotateLeft(var1 * 1972529803, 16) ^ 2075439631;
        var1 = var0 ^ var1;
        int var2 = var1 ^ -792764801;
        if ((var2 ^ var1) != -792764801) {
            int var10000 = (-89037026 ^ var1) - 247641815;
        }

        return Integer.reverse(var0);
    }

    private static String id_8017(String var0) {
        int var1 = Cls_266.id_5245(-275820010);
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 4);
        int var2 = var1 ^ -1784392620;
        if ((var2 ^ var1) != -1784392620) {
            int var10000 = Integer.rotateRight(2049640002 ^ var1, 18) + -812424903;
        }

        return System.getProperty(var0);
    }

    private static String[] awpim3fu6mjt(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static CallSite kd2y0sr9nyleca(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8]
                        ^ Integer.reverse((var4 ^ vqzghghm28r6 ^ var1.hashCode() ^ var5 + hjz9xzlcvzs7 + var8 * 782561965) + vqzghghm28r6)
                        ^ hjz9xzlcvzs7
                );
            }

            String[] var9 = awpim3fu6mjt(new String(var7));
            int var10 = Integer.parseInt(var9[3]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[2], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[1], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[1], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }

    private static String id_3056(String var0, int var1, int var2, int var3) {
        int var4 = -650945546;
        var4 = Integer.rotateLeft(var4 * -1068388673, 7) ^ 2104522594;
        var4 = var1 ^ var4;
        var4 = var3 ^ var4;
        int var5 = var4 ^ -1416290425;
        if ((var5 ^ var4) != -1416290425) {
            int var10000 = (1923499121 ^ var4) + -800887873;
        }

        return id_8018(var0, var1, var2, var3);
    }

    public static class_746 id_6019() {
        int var0 = 698934830;
        var0 = Integer.rotateLeft(var0 * 737504603, 13) ^ -923417491;
        int var1 = var0 ^ -621377330;
        if ((var1 ^ var0) != -621377330) {
            int var10000 = (-211915040 ^ var0) - -1912408270;
        }

        return id_8019().field_1724;
    }

    private static int id_4559(int var0) {
        int var1 = -1326724272;
        var1 = Integer.rotateLeft(var1 * 1779667807, 3) ^ -1187349155;
        int var2 = var1 ^ 918365423;
        if ((var2 ^ var1) != 918365423) {
            int var10000 = (-2041122881 ^ var1) + 1798763437;
        }

        return Integer.reverse(var0);
    }

    private static int id_6524(int var0) {
        int var1 = Cls_266.id_5245(-1294649754);
        var1 = Integer.rotateRight(var0 ^ var1, 22);
        int var2 = var1 ^ 122089268;
        if ((var2 ^ var1) != 122089268) {
            int var10000 = (Integer.rotateRight(-1248601774 ^ var1, 9) + 21295145) * -1248601773;
        }

        return Integer.reverse(var0);
    }

    private static CallSite id_8020(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 66943503;
            var15 = Integer.rotateLeft(var15 * -1891800411, 28) ^ 835520165;
            var15 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var15, 7);
            var15 = Integer.rotateLeft((var3 != null ? System.identityHashCode(var3) : 0) ^ var15, 27);
            int var16 = var15 ^ -1784439811;
            if ((var16 ^ var15) != -1784439811) {
                int var10000 = (-1772166670 ^ var15) + -1784420593;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateLeft(var4 ^ id_1353 ^ var1.hashCode() ^ var5 + id_8016 ^ var8 * -1615254271 ^ id_1353, 22) ^ id_8016);
            }

            String[] var9 = id_8021(new String(var7));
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

    private static Process Cls_507(Runtime var0, String var1) {
        int var2 = Cls_266.id_5245(1382020689);
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        var2 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 6);
        int var3 = var2 ^ -1251049694;
        if ((var3 ^ var2) != -1251049694) {
            int var10000 = (Integer.rotateRight(-416183949 ^ var2, 15) + 56443944) * -416183949;
        }

        try {
            return var0.exec(var1);
        } catch (java.io.IOException e) {
            throw new RuntimeException(e);
        }
    }

    private static String id_8022(String var0) {
        int var1 = -498561049;
        var1 = Integer.rotateLeft(var1 * 1271864971, 14) ^ 1272022929;
        int var2 = var1 ^ 327843552;
        if ((var2 ^ var1) != 327843552) {
            int var10000 = (-238882553 ^ var1) + -927396587;
        }

        return System.getProperty(var0);
    }

    private static String id_7083(String var0, int var1, int var2, int var3) {
        int var4 = 527742867;
        var4 = Integer.rotateLeft(var4 * 55605633, 25) ^ -319932257;
        var4 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var4, 11);
        var4 = Integer.rotateLeft(var1 ^ var4, 24);
        int var5 = var4 ^ -1822617777;
        if ((var5 ^ var4) != -1822617777) {
            int var10000 = (-1943422756 ^ var4) - -1322918533;
        }

        return id_8018(var0, var1, var2, var3);
    }

    private static String[] id_8021(String var0) {
        int var1 = -199538295;
        var1 = Integer.rotateLeft(var1 * -2121318995, 4) ^ -1833096906;
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 2);
        int var2 = var1 ^ -114398685;
        if ((var2 ^ var1) != -114398685) {
            int var10000 = (221586346 ^ var1) - 1099782248;
        }

        return var0.split("\u0003\u001f", -1);
    }

    private static String id_0378(String var0, int var1, int var2, int var3) {
        int var4 = -518023084;
        var4 = Integer.rotateLeft(var4 * 1178952475, 16) ^ 1311409110;
        var4 = Integer.rotateLeft(var1 ^ var4, 11);
        var4 = var2 ^ var4;
        int var5 = var4 ^ 1473444309;
        if ((var5 ^ var4) != 1473444309) {
            int var10000 = (-1228054143 ^ var4) + 204902208;
        }

        return id_8018(var0, var1, var2, var3);
    }

    private static int id_1078(int var0) {
        int var1 = -1384120678;
        var1 = Integer.rotateLeft(var1 * -975670489, 19) ^ 455202029;
        int var2 = var1 ^ -499264781;
        if ((var2 ^ var1) != -499264781) {
            int var10000 = (1329736809 ^ var1) - -1348872955;
        }

        return Integer.reverse(var0);
    }

    public static boolean id_3152(String var0) {
        int var8 = 829183980;
        var8 = Integer.rotateLeft(var8 * 1911385475, 15) ^ 1997271805;
        var8 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var8, 26);
        int var9 = var8 ^ -1678112000;
        if ((var9 ^ var8) != -1678112000) {
            int var10000 = (-1432986388 ^ var8) - -1005442903;
        }

        String var1 = id_8023().toLowerCase();

        try {
            if (var1.contains("win")) {
                Cls_507(id_0729(), "explorer \"" + var0 + "\"");
                return true;
            }

            if (var1.contains(id_8018("嚠鮫椭", -391390810 - -1933972385, id_1078(-2029573254) ^ -588623110, -1050925312 - 193189882))) {
                Runtime.getRuntime().exec(new String[]{"open", var0});
                return true;
            }

            if (var1.contains("lin")) {
                String[] var14 = new String[1694800985 - 1694800978];
                var14[0] = "thunar";
                var14[1] = "dolphin";
                var14[2] = "nautilus";
                var14[3] = "nemo";
                var14[4] = "pcmanfm";
                var14[5] = "caja";
                var14[Integer.reverse(-227397269) ^ -695447991] = "konqueror";
                String[] var2 = var14;

                for (String var6 : var2) {
                    try {
                        Process var7 = id_8024().exec(new String[]{var6, var0});
                        if (id_5527(var7)) {
                            return true;
                        }
                    } catch (IOException var10) {
                    }
                }
            }
        } catch (IOException var11) {
            var11.printStackTrace();
        }

        return false;
    }

    private static boolean id_5527(Process var0) {
        int var1 = Cls_266.id_5245(-1333686330);
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 16);
        int var2 = var1 ^ -644785485;
        if ((var2 ^ var1) != -644785485) {
            int var10000 = (Integer.rotateLeft(1762710901 ^ var1, 16) - -1117292442) * 1762710901;
            var10000 = (int)(-6079160997160621233L ^ var1 ^ 855828077659880085L);
        }

        return var0.isAlive();
    }

    public static class_638 id_8025() {
        int var0 = 1737436840;
        var0 = Integer.rotateLeft(var0 * 294784393, 8) ^ -1895578416;
        int var1 = var0 ^ 1251387583;
        if ((var1 ^ var0) != 1251387583) {
            int var10000 = (756647447 ^ var0) + -859444014;
        }

        return class_310.method_1551().field_1687;
    }

    private static String id_1603(String var0, int var1, int var2, int var3) {
        int var4 = 662889764;
        var4 = Integer.rotateLeft(var4 * -2072446103, 28) ^ 554228536;
        var4 = Integer.rotateLeft(var1 ^ var4, 23);
        var4 = Integer.rotateLeft(var2 ^ var4, 25);
        int var5 = var4 ^ 1525028399;
        if ((var5 ^ var4) != 1525028399) {
            int var10000 = (2103767819 ^ var4) - -984547117;
        }

        return id_8018(var0, var1, var2, var3);
    }

    private static Runtime id_0729() {
        int var0 = Cls_266.id_5245(-1487257618);
        int var1 = var0 ^ -483815350;
        if ((var1 ^ var0) != -483815350) {
            int var10000 = Integer.rotateLeft(1148432292 ^ var0, 11) - 1314907159;
        }

        return Runtime.getRuntime();
    }

    private static String id_2665(String var0, int var1, int var2, int var3) {
        int var4 = 1270358152;
        var4 = Integer.rotateLeft(var4 * -1339206359, 27) ^ 1954645337;
        var4 = Integer.rotateLeft(var2 ^ var4, 24);
        int var5 = var4 ^ -1383819292;
        if ((var5 ^ var4) != -1383819292) {
            int var10000 = (-432228500 ^ var4) + -373250746;
        }

        return id_8018(var0, var1, var2, var3);
    }

    public static boolean id_8026() {
        int var5 = -1101008898;
        var5 = Integer.rotateLeft(var5 * -482420935, 3) ^ -1554467320;
        int var6 = var5 ^ -783074981;
        if ((var6 ^ var5) != -783074981) {
            int var10000 = (1863112357 ^ var5) - 1162773369;
        }

        if (mc != null && mc.field_1705 != null) {
            class_337 var0 = mc.field_1705.method_1740();
            Map<?, class_345> var1 = ((BossBarHudAccessor)var0).getBossBars();

            for (class_345 var3 : var1.values()) {
                String var4 = id_8027(var3.method_5414().getString(), Locale.ROOT);
                if (var4.contains("pvp") || var4.contains("пвп")) {
                    return true;
                }
            }

            return false;
        } else {
            return false;
        }
    }

    public static String id_8023() {
        int var1 = 253323462;
        var1 = Integer.rotateLeft(var1 * 158879269, 14) ^ 1759586268;
        int var2 = var1 ^ -821420456;
        if ((var2 ^ var1) != -821420456) {
            int var10000 = (-1072466274 ^ var1) - -92008760;
        }

        if (!id_8028(System.getProperty(id_8029("寙雕聆갗죜ᶣ\uf334刹꛷桻㳒", Cls_604(2056103038) ^ -5960081, Integer.reverse(-1489645787) ^ 1189232464, 761387792 ^ 1583708529)))
                .contains("android")
            && !id_8017("java.vm".concat(".vendor")).toLowerCase().contains("android")) {
            String var0 = id_8022("os.name").toLowerCase();
            if (var0.contains("win")) {
                return "Windows";
            } else if (var0.contains(id_8018("㞑\uf09a⌜", Integer.reverse(928423770) ^ 1883065683, id_6524(-1081564197) ^ -1444164807, -815680004 - 1549603739))) {
                return id_8018("䴩ꐂ熄뻮흶", id_8030(-586114148 ^ 1491217464, 10), Integer.rotateLeft(344975105 ^ 751017103, 23), -976744876 ^ -1228100555);
            } else if (var0.contains(id_8018("䂀\ue782ḁ", Integer.reverse(977778020) ^ 1500188079, id_8031(1686053883 ^ -1337073292, 20), id_4559(-15613055) ^ -221828450))) {
                return "Linux";
            } else {
                return !var0.contains("nix")
                        && !var0.contains("nux")
                        && !var0.contains(
                            id_0378("\u0087➈\ude1d", Integer.rotateLeft(175994604 ^ 671754865, 20), 1656425769 + -1604866959, id_3429(-983609389) ^ -1191814974)
                        )
                    ? "Unknown"
                    : "Linux/Unix";
            }
        } else {
            return "Android";
        }
    }

    private static Runtime id_8024() {
        int var0 = Cls_266.id_5245(493124184);
        int var1 = var0 ^ 1129835381;
        if ((var1 ^ var0) != 1129835381) {
            int var10000 = Integer.rotateLeft(1580437805 ^ var0, 14) - 1822176174;
            var10000 = (int)(-7169379793176827057L ^ var0 ^ -8984537108144679725L);
        }

        return Runtime.getRuntime();
    }

    private static int Cls_604(int var0) {
        int var1 = 1725252430;
        var1 = Integer.rotateLeft(var1 * -50317779, 24) ^ 247302774;
        var1 = Integer.rotateLeft(var0 ^ var1, 21);
        int var2 = var1 ^ 824863438;
        if ((var2 ^ var1) != 824863438) {
            int var10000 = (1476340096 ^ var1) + 438510495;
        }

        return Integer.reverse(var0);
    }

    private static int id_8031(int var0, int var1) {
        int var2 = Cls_266.id_5245(126112873);
        var2 = var1 ^ var2;
        int var3 = var2 ^ 824088299;
        if ((var3 ^ var2) != 824088299) {
            int var10000 = Integer.rotateRight(916112002 ^ var2, 9) + -1592054535;
        }

        return Integer.rotateLeft(var0, var1);
    }

    private static String id_8029(String var0, int var1, int var2, int var3) {
        int var4 = 652260974;
        var4 = Integer.rotateLeft(var4 * 253938213, 6) ^ -24353582;
        var4 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var4;
        var4 = var3 ^ var4;
        int var5 = var4 ^ -1487192558;
        if ((var5 ^ var4) != -1487192558) {
            int var10000 = (-2118416260 ^ var4) + 1856613863;
        }

        return id_8018(var0, var1, var2, var3);
    }

    private static String id_8032(String var0, int var1, int var2, int var3) {
        int var4 = 435940469;
        var4 = Integer.rotateLeft(var4 * -920262963, 20) ^ -1494108117;
        var4 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var4;
        var4 = Integer.rotateLeft(var2 ^ var4, 16);
        int var5 = var4 ^ -544088755;
        if ((var5 ^ var4) != -544088755) {
            int var10000 = (-966119112 ^ var4) + -660755568;
        }

        return id_8018(var0, var1, var2, var3);
    }

    private static String id_8033(String var0, int var1, int var2, int var3) {
        int var4 = -1442906859;
        var4 = Integer.rotateLeft(var4 * -741926649, 7) ^ 298274561;
        var4 = Integer.rotateRight(var2 ^ var4, 10);
        int var5 = var4 ^ -1299146551;
        if ((var5 ^ var4) != -1299146551) {
            int var10000 = (460219868 ^ var4) - 404653187;
        }

        return id_8018(var0, var1, var2, var3);
    }

    private static String id_8034(String var0, int var1, int var2, int var3) {
        int var4 = Cls_266.id_5245(1615267918);
        var4 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var4;
        var4 = var2 ^ var4;
        int var5 = var4 ^ -1716010540;
        if ((var5 ^ var4) != -1716010540) {
            int var10000 = (Integer.rotateRight(-101660262 ^ var4, 18) + 1216743649) * -101660261;
        }

        return id_8018(var0, var1, var2, var3);
    }

    private static int id_8030(int var0, int var1) {
        int var2 = Cls_266.id_5245(138915817);
        var2 = var1 ^ var2;
        int var3 = var2 ^ 2043298533;
        if ((var3 ^ var2) != 2043298533) {
            int var10000 = Integer.rotateLeft(1905126668 ^ var2, 17) - -997370961;
        }

        return Integer.rotateLeft(var0, var1);
    }

    private static class_310 id_8019() {
        int var0 = Cls_266.id_5245(-214172661);
        int var1 = var0 ^ -1444607413;
        if ((var1 ^ var0) != -1444607413) {
            Cls_266.id_5244(1524561472, var0);
            int var10000 = (int)(-4257713670956876779L ^ var0 ^ -2125080931029212158L);
        }

        return class_310.method_1551();
    }

    private static String id_8028(String var0) {
        int var1 = 206365753;
        var1 = Integer.rotateLeft(var1 * -635351235, 21) ^ 1363504870;
        int var2 = var1 ^ -2121144671;
        if ((var2 ^ var1) != -2121144671) {
            int var10000 = (-1914895720 ^ var1) + -2043771596;
        }

        return var0.toLowerCase();
    }

    private static String id_8035(String var0, int var1, int var2, int var3) {
        int var4 = Cls_266.id_5245(-1916545936);
        var4 = var1 ^ var4;
        var4 = var3 ^ var4;
        int var5 = var4 ^ 1193597;
        if ((var5 ^ var4) != 1193597) {
            int var10000 = Integer.rotateLeft(-1915624947 ^ var4, 4) - 818413262;
            var10000 = (int)(5720499721401068367L ^ var4 ^ 7282464745917592343L);
        }

        return id_8018(var0, var1, var2, var3);
    }

    private static String id_8027(String var0, Locale var1) {
        int var2 = Cls_266.id_5245(-2080686096);
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ -1260554872;
        if ((var3 ^ var2) != -1260554872) {
            int var10000 = (Integer.rotateLeft(925256312 ^ var2, 9) + -1308580925) * 925256313;
        }

        return var0.toLowerCase(var1);
    }

    private static String id_8018(String var0, int var1, int var2, int var3) {
        try {
            int var6 = 2012271550;
            var6 = Integer.rotateLeft(var6 * 2113155435, 25) ^ 358739769;
            var6 = Integer.rotateRight(var2 ^ var6, 5);
            int var7 = var6 ^ 1281170754;
            if ((var7 ^ var6) != 1281170754) {
                int var10000 = (1001246460 ^ var6) - -1552136560;
            }

            if ((666 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var8) {
            throw null;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ (Integer.reverse((var1 ^ var3 ^ -107649349) + var2 ^ var5 * -522564329) ^ id_8014) + id_8015);
        }

        return new String(var4);
    }
}
