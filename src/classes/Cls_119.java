package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import net.minecraft.class_310;
import org.lwjgl.glfw.GLFW;

public final class Cls_119 {
    private static Map id_2435 = new java.util.concurrent.ConcurrentHashMap<>();
    private static final int id_1561 = 189307011;
    private static final int id_2436 = 229849201;
    private static final int Cls_069 = -1866077783;
    private static final int id_2437 = 1044518747;
    private static final int zo2a5ps441 = -1879176777;
    private static final int omvxhn9i9i6c = -123019579;

    private Cls_119() {
        throw new UnsupportedOperationException("This is a u".concat("tility class").concat(" and cannot").concat(" be instantiated"));
    }



    private static String id_2438(String var0, int var1, int var2, int var3) {
        int var4 = 1209371511;
        var4 = Integer.rotateLeft(var4 * 211463799, 28) ^ -1338974302;
        var4 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var4, 14);
        var4 = var1 ^ var4;
        int var5 = var4 ^ -200706119;
        if ((var5 ^ var4) != -200706119) {
            int var10000 = (-1138950962 ^ var4) - -1240763220;
        }

        return id_2439(var0, var1, var2, var3);
    }

    private static String id_2440(String var0) {
        int var1 = 1865292355;
        var1 = Integer.rotateLeft(var1 * -311726777, 22) ^ -80233132;
        int var2 = var1 ^ 1640740845;
        if ((var2 ^ var1) != 1640740845) {
            int var10000 = (249933230 ^ var1) + -380558770;
        }

        return id_2441(var0);
    }

    public static Set Cls_814() {
        int var0 = -17520981;
        var0 = Integer.rotateLeft(var0 * -1654171395, 20) ^ -752700085;
        int var1 = var0 ^ 856700272;
        if ((var1 ^ var0) != 856700272) {
            int var10000 = (-840657957 ^ var0) + -462605081;
        }

        return id_2435.keySet();
    }

    private static String[] xpo3pbd9eml5(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static CallSite ne3j0kgcxq4(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8]
                        ^ Integer.rotateLeft(var4 ^ zo2a5ps441 ^ var1.hashCode() ^ var5 + omvxhn9i9i6c ^ var8 * 596582311 ^ zo2a5ps441, 18)
                        ^ omvxhn9i9i6c
                );
            }

            String[] var9 = xpo3pbd9eml5(new String(var7));
            int var10 = Integer.parseInt(var9[1]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[0], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[4], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[4], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }

    private static int id_1301(int var0) {
        int var1 = Cls_149.id_2442(310803834);
        int var2 = var1 ^ -1707685275;
        if ((var2 ^ var1) != -1707685275) {
            int var10000 = (Integer.rotateRight(-2001684705 ^ var1, 4) - -1849439236) * -2001684705;
        }

        return Integer.reverse(var0);
    }

    private static String id_2443(String var0) {
        int var3 = Cls_149.id_2442(91613183);
        var3 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var3, 16);
        int var4 = var3 ^ -1914490268;
        if ((var4 ^ var3) != -1914490268) {
            int var10000 = (Integer.rotateRight(-2003380837 ^ var3, 4) + -1902019328) * -2003380837;
        }

        if (var0 == null || var0.isEmpty()) {
            return var0;
        }

        if (var0.startsWith("LEFT_")) {
            return "L" + id_2444(var0.substring(5));
        }

        if (var0.startsWith("RIGHT_")) {
            return "R" + id_2445(var0.substring(id_2446(1103220477 ^ 1103217405, 23)));
        }

        if (var0.startsWith(id_2439("⚑郐丱", -736904325 + -897937150, id_2447(608673069 ^ 437176677, 15), 503838789 - -1440084452))) {
            return "Numpad" + id_2441(var0.substring(3));
        }

        if (var0.equals("PRINT_S".concat(id_2448("䦛\uffd0℩嚒飿", -925253198 ^ 826784927, id_2449(-133654927) ^ -2082426128, 1110425060 + 833498181)))) {
            return id_2450(
                "id_2451䯳锆\ue2baⳆ穌잦ᇐ彭ꢓ\uf63d", Integer.reverse(2100485118) ^ -1375701095, 753027058 + -128138218, id_2452(299711293 ^ 90494408, 9)
            );
        } else if (var0.equals("CAPS_LOCK")) {
            return "CapsLock";
        } else if (var0.equals("NUM_LOCK")) {
            return id_2439(
                "︒䡳隅\ue11f⽚移쐩", Integer.rotateLeft(1838817894 ^ -1237729251, 16), Integer.rotateLeft(-601150721 ^ 543677886, 16), id_1301(-806494356) ^ 1160142298
            );
        } else if (var0.equals("PAGE_UP")) {
            return "PageUp";
        } else if (var0.equals(id_2453("᭦괭珅Ѽ쨀鲶Ⅷ\uf718릫", id_2454(-1036361308 ^ 1144415920, 1), 246172188 + 886788515, -636881348 + -1714162707))) {
            return "PageDown";
        } else {
            return id_2440(id_2455(var0, "_", ""));
        }
    }

    public static int id_0940(String var0) {
        int var6 = -1540237420;
        var6 = Integer.rotateLeft(var6 * -1837721785, 20) ^ 196160394;
        var6 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var6;
        int var7 = var6 ^ -1132330276;
        if ((var7 ^ var6) != -1132330276) {
            int var10000 = (414438728 ^ var6) + -163416101;
        }

        if (var0 == null || var0.isEmpty()) {
            return -1;
        }

        if (var0.equalsIgnoreCase("None")) {
            return -1;
        }

        if (id_2435.containsKey(var0)) {
            return id_2456((Integer)id_2435.get(var0));
        }

        if (var0.startsWith("Mouse")) {
            try {
                int var10 = Integer.parseInt(var0.substring(5)) - 1;
                if (var10 >= 0 && var10 <= 1063857905 + -1063857898) {
                    return (Integer.reverse(-1970465566) ^ -1193849139) + var10;
                }
            } catch (NumberFormatException var8) {
            }

            return -1;
        } else {
            try {
                for (Field var4 : GLFW.class.getDeclaredFields()) {
                    if (var4.getName().startsWith("GLFW_KEY_") && var4.getType() == int.class) {
                        String var5 = var4.getName().substring("GLFW_KEY_".length());
                        if (id_2443(var5).equalsIgnoreCase(var0) || var5.equalsIgnoreCase(var0)) {
                            return var4.getInt(null);
                        }
                    }
                }
            } catch (IllegalAccessException var9) {
                var9.printStackTrace();
            }

            return -1;
        }
    }

    private static String id_2441(String var0) {
        try {
            int var2 = -1750097212;
            var2 = Integer.rotateLeft(var2 * 586330397, 20) ^ 564183447;
            var2 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 5);
            int var3 = var2 ^ -1221750379;
            if ((var3 ^ var2) != -1221750379) {
                int var10000 = (545403729 ^ var2) - -726584636;
            }

            if ((449 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var4) {
            throw null;
        }

        if (Cls_834.id_0025()) {
            throw null;
        } else if (var0 != null && !var0.isEmpty()) {
            String var1 = var0.toLowerCase();
            var1 = var1.replace(
                id_2464("뎷ׯ\udb01겼拑㑦", id_2465(1052490843 ^ -624257302, 12), Integer.rotateLeft(889627053 ^ -1231839224, 26), Integer.reverse(-180716827) ^ 665892539),
                ""
            );
            var1 = var1.replace("control", "ctrl");
            var1 = var1.replace("super", "Super");
            var1 = var1.replace("minus", "Minus");
            var1 = var1.replace(id_2438("\uf06a䘤风\uef61ℊ瞸", -1892245154 + -1941421993, -317667002 ^ -2068021598, id_2466(-256203737 ^ -1328688851, 1)), "Equals");
            return Character.toUpperCase(var1.charAt(0)) + var1.substring(1);
        } else {
            return "";
        }
    }

    private static String Cls_116(String var0, int var1, int var2, int var3) {
        int var4 = -363353120;
        var4 = Integer.rotateLeft(var4 * -1160337663, 26) ^ 856875577;
        var4 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var4, 8);
        var4 = Integer.rotateLeft(var2 ^ var4, 16);
        int var5 = var4 ^ 88998338;
        if ((var5 ^ var4) != 88998338) {
            int var10000 = (-283530718 ^ var4) + 34474446;
        }

        return id_2439(var0, var1, var2, var3);
    }

    private static String id_2467(String var0, int var1, int var2, int var3) {
        int var4 = 1312501779;
        var4 = Integer.rotateLeft(var4 * -47837941, 8) ^ -176012131;
        var4 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var4, 28);
        var4 = var2 ^ var4;
        int var5 = var4 ^ 65720018;
        if ((var5 ^ var4) != 65720018) {
            int var10000 = (1305607873 ^ var4) - -1534633089;
        }

        return id_2439(var0, var1, var2, var3);
    }

    private static String id_2464(String var0, int var1, int var2, int var3) {
        int var4 = -132110417;
        var4 = Integer.rotateLeft(var4 * -924070991, 3) ^ -1907823376;
        var4 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var4, 4);
        var4 = Integer.rotateRight(var1 ^ var4, 18);
        int var5 = var4 ^ -1377509675;
        if ((var5 ^ var4) != -1377509675) {
            int var10000 = (1438972282 ^ var4) + -319674762;
        }

        return id_2439(var0, var1, var2, var3);
    }

    private static String id_2445(String var0) {
        int var1 = Cls_149.id_2442(-391975702);
        int var2 = var1 ^ 660523061;
        if ((var2 ^ var1) != 660523061) {
            int var10000 = (Integer.rotateRight(-805559073 ^ var1, 12) - 870716988) * -805559073;
        }

        return id_2441(var0);
    }

    private static String id_2468(String var0, int var1, int var2, int var3) {
        int var4 = 263858977;
        var4 = Integer.rotateLeft(var4 * -749630243, 25) ^ 754118373;
        var4 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var4, 24);
        var4 = Integer.rotateRight(var2 ^ var4, 11);
        int var5 = var4 ^ -1443586566;
        if ((var5 ^ var4) != -1443586566) {
            int var10000 = (-1504790821 ^ var4) + -873078807;
        }

        return id_2439(var0, var1, var2, var3);
    }

    private static String id_2469(String var0, int var1, int var2, int var3) {
        int var4 = 547915235;
        var4 = Integer.rotateLeft(var4 * 449565041, 26) ^ 297590306;
        var4 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var4, 10);
        var4 = Integer.rotateLeft(var1 ^ var4, 6);
        int var5 = var4 ^ -1865815687;
        if ((var5 ^ var4) != -1865815687) {
            int var10000 = (-1335792486 ^ var4) - -1560900978;
        }

        return id_2439(var0, var1, var2, var3);
    }

    private static String id_2455(String var0, CharSequence var1, CharSequence var2) {
        int var3 = -1501443916;
        var3 = Integer.rotateLeft(var3 * 1399995171, 28) ^ 681936980;
        var3 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var3;
        var3 = Integer.rotateLeft((var2 != null ? System.identityHashCode(var2) : 0) ^ var3, 9);
        int var4 = var3 ^ 643646950;
        if ((var4 ^ var3) != 643646950) {
            int var10000 = (-2133029550 ^ var3) - 1579786152;
        }

        return var0.replace(var1, var2);
    }

    private static int id_2466(int var0, int var1) {
        int var2 = 1081670106;
        var2 = Integer.rotateLeft(var2 * 1698652071, 22) ^ -2012672403;
        var2 = Integer.rotateRight(var0 ^ var2, 11);
        var2 = var1 ^ var2;
        int var3 = var2 ^ -1803639848;
        if ((var3 ^ var2) != -1803639848) {
            int var10000 = (-737781246 ^ var2) + -224621447;
        }

        return Integer.rotateLeft(var0, var1);
    }

    private static int id_2456(Integer var0) {
        int var1 = -569589657;
        var1 = Integer.rotateLeft(var1 * 7870745, 11) ^ -1064021170;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 1572168389;
        if ((var2 ^ var1) != 1572168389) {
            int var10000 = (-2084986206 ^ var1) - -1581192688;
        }

        return var0;
    }

    private static String id_2470(String var0, int var1, int var2, int var3) {
        int var4 = Cls_149.id_2442(1680104239);
        var4 = var2 ^ var4;
        var4 = Integer.rotateRight(var3 ^ var4, 29);
        int var5 = var4 ^ -1551460074;
        if ((var5 ^ var4) != -1551460074) {
            int var10000 = (Integer.rotateLeft(-945634759 ^ var4, 11) + 823338018) * -945634759;
            var10000 = (int)(364910334920944463L ^ var4 ^ 2700052125068142577L);
        }

        return id_2439(var0, var1, var2, var3);
    }

    private static int id_2449(int var0) {
        int var1 = 1359090986;
        var1 = Integer.rotateLeft(var1 * 960553439, 28) ^ -1784670202;
        var1 = var0 ^ var1;
        int var2 = var1 ^ -452982564;
        if ((var2 ^ var1) != -452982564) {
            int var10000 = (-1274929674 ^ var1) + -281690160;
        }

        return Integer.reverse(var0);
    }

    private static String id_2448(String var0, int var1, int var2, int var3) {
        int var4 = -617875862;
        var4 = Integer.rotateLeft(var4 * -889369453, 4) ^ -525236684;
        int var5 = var4 ^ 1348886577;
        if ((var5 ^ var4) != 1348886577) {
            int var10000 = (-1957849509 ^ var4) + -976108951;
        }

        return id_2439(var0, var1, var2, var3);
    }

    private static int id_2452(int var0, int var1) {
        int var2 = 538436053;
        var2 = Integer.rotateLeft(var2 * 1890283109, 12) ^ 1338053236;
        var2 = var0 ^ var2;
        int var3 = var2 ^ -107220790;
        if ((var3 ^ var2) != -107220790) {
            int var10000 = (-645132001 ^ var2) + -1443750807;
        }

        return Integer.rotateLeft(var0, var1);
    }

    private static int id_2465(int var0, int var1) {
        int var2 = 1238413068;
        var2 = Integer.rotateLeft(var2 * 2076482301, 16) ^ 122262477;
        var2 = Integer.rotateRight(var0 ^ var2, 29);
        var2 = Integer.rotateLeft(var1 ^ var2, 11);
        int var3 = var2 ^ -518513781;
        if ((var3 ^ var2) != -518513781) {
            int var10000 = (-1463241593 ^ var2) - -837722424;
        }

        return Integer.rotateLeft(var0, var1);
    }

    private static String id_2453(String var0, int var1, int var2, int var3) {
        int var4 = -40122096;
        var4 = Integer.rotateLeft(var4 * -439280743, 27) ^ -1123643459;
        var4 = var1 ^ var4;
        var4 = var3 ^ var4;
        int var5 = var4 ^ 253256227;
        if ((var5 ^ var4) != 253256227) {
            int var10000 = (-226251981 ^ var4) - -1306027208;
        }

        return id_2439(var0, var1, var2, var3);
    }

    private static String id_2450(String var0, int var1, int var2, int var3) {
        int var4 = Cls_149.id_2442(2008227051);
        int var5 = var4 ^ -1894196083;
        if ((var5 ^ var4) != -1894196083) {
            int var10000 = Integer.rotateRight(-122961818 ^ var4, 18) - 556395413;
        }

        return id_2439(var0, var1, var2, var3);
    }

    private static String id_2471(String var0, int var1, int var2, int var3) {
        int var4 = -1162998680;
        var4 = Integer.rotateLeft(var4 * -763243563, 15) ^ 1722724203;
        var4 = var1 ^ var4;
        var4 = var3 ^ var4;
        int var5 = var4 ^ -245966381;
        if ((var5 ^ var4) != -245966381) {
            int var10000 = (1274598843 ^ var4) - -1423045103;
        }

        return id_2439(var0, var1, var2, var3);
    }

    public static boolean id_0080(int var0) {
        int var4 = 1969601917;
        var4 = Integer.rotateLeft(var4 * -740061445, 8) ^ -861269106;
        int var5 = var4 ^ -727120802;
        if ((var5 ^ var4) != -727120802) {
            int var10000 = (-1580418781 ^ var4) + -1028623998;
        }

        if (var0 != -1 && var0 != -1882291441 + 1882290442) {
            class_310 var1 = id_2472();
            if (var1 != null && var1.method_22683() != null) {
                long var2 = var1.method_22683().method_4490();
                return var0 <= 527535031 - 527535124 ? id_2473(var2, (1340503953 ^ 1340504053) + var0) == 1 : GLFW.glfwGetKey(var2, var0) == 1;
            } else {
                return false;
            }
        } else {
            return false;
        }
    }

    private static class_310 id_2472() {
        int var0 = 1365474954;
        var0 = Integer.rotateLeft(var0 * 1737464461, 22) ^ -31344147;
        int var1 = var0 ^ 1791691525;
        if ((var1 ^ var0) != 1791691525) {
            int var10000 = (1000895887 ^ var0) + 1074749692;
        }

        return class_310.method_1551();
    }

    private static String id_2474(String var0, int var1, int var2, int var3) {
        int var4 = Cls_149.id_2442(1718020173);
        var4 = Integer.rotateLeft(var1 ^ var4, 17);
        var4 = Integer.rotateRight(var2 ^ var4, 10);
        int var5 = var4 ^ -1403908003;
        if ((var5 ^ var4) != -1403908003) {
            int var10000 = (Integer.rotateLeft(-902498288 ^ var4, 12) + -2134398677) * -902498287;
        }

        return id_2439(var0, var1, var2, var3);
    }

    private static String id_2444(String var0) {
        int var1 = -1092282778;
        var1 = Integer.rotateLeft(var1 * -625707623, 24) ^ -647038622;
        int var2 = var1 ^ -451532808;
        if ((var2 ^ var1) != -451532808) {
            int var10000 = (1542664606 ^ var1) + -864129952;
        }

        return id_2441(var0);
    }

    private static int id_2454(int var0, int var1) {
        int var2 = 602972022;
        var2 = Integer.rotateLeft(var2 * 940367013, 5) ^ 1316360060;
        var2 = var0 ^ var2;
        var2 = var1 ^ var2;
        int var3 = var2 ^ 1594093681;
        if ((var3 ^ var2) != 1594093681) {
            int var10000 = (2096328455 ^ var2) - -2105528008;
        }

        return Integer.rotateLeft(var0, var1);
    }

    private static String[] id_2475(String var0) {
        int var5 = -127226355;
        var5 = Integer.rotateLeft(var5 * -1199012319, 28) ^ 1505187853;
        int var6 = var5 ^ -1703674549;
        if ((var6 ^ var5) != -1703674549) {
            int var10000 = (1645826886 ^ var5) + 1323448352;
        }

        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static int Cls_267(int var0, int var1) {
        int var2 = 202941510;
        var2 = Integer.rotateLeft(var2 * -436860327, 26) ^ -1596408107;
        var2 = Integer.rotateLeft(var0 ^ var2, 20);
        int var3 = var2 ^ 434252483;
        if ((var3 ^ var2) != 434252483) {
            int var10000 = (368742021 ^ var2) + -2008041575;
        }

        return Integer.rotateLeft(var0, var1);
    }

    private static String id_1810(String var0, int var1, int var2, int var3) {
        int var4 = 389854467;
        var4 = Integer.rotateLeft(var4 * -1590007463, 7) ^ 642826571;
        var4 = var1 ^ var4;
        var4 = var3 ^ var4;
        int var5 = var4 ^ 363180660;
        if ((var5 ^ var4) != 363180660) {
            int var10000 = (43583351 ^ var4) - 61994276;
        }

        return id_2439(var0, var1, var2, var3);
    }

    private static CallSite id_2457(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 2073480693;
            var15 = Integer.rotateLeft(var15 * 1443115489, 15) ^ 405434630;
            var15 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var15;
            var15 = var4 ^ var15;
            int var16 = var15 ^ 1213982754;
            if ((var16 ^ var15) != 1213982754) {
                int var10000 = (869082583 ^ var15) + 1295122068;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ Cls_069 ^ var1.hashCode()) + var5 + id_2437 + var8 ^ Cls_069, 19) + id_2437);
            }

            String[] var9 = id_2475(new String(var7));
            int var10 = Integer.parseInt(var9[2]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[3], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[0], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[0], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var17) {
            throw new BootstrapMethodError(var17);
        }
    }

    private static int id_2447(int var0, int var1) {
        int var2 = 445165742;
        var2 = Integer.rotateLeft(var2 * 221341123, 5) ^ 1404031657;
        int var3 = var2 ^ -574160679;
        if ((var3 ^ var2) != -574160679) {
            int var10000 = (-951078793 ^ var2) + 474875085;
        }

        return Integer.rotateLeft(var0, var1);
    }

    public static String id_0944(int var0) {
        int var6 = 1562736462;
        var6 = Integer.rotateLeft(var6 * 1982597803, 22) ^ -1475994320;
        int var7 = var6 ^ -1616338923;
        if ((var7 ^ var6) != -1616338923) {
            int var10000 = (-1030891685 ^ var6) + -584458069;
        }

        if (var0 != -1 && var0 != (201881107 ^ -201881078)) {
            for (int var1 = 0; var1 <= Integer.rotateLeft(-104953210 ^ -125924730, 10); var1++) {
                if (var0 == 1173022820 + -1173022920 + var1) {
                    return "Mouse" + (var1 + 1);
                }
            }

            try {
                for (Field var4 : GLFW.class.getDeclaredFields()) {
                    if (var4.getName()
                            .startsWith(
                                id_2439("윷煦꾂\ud828ᙆ䃿id_2476⭐旼", id_2477(-1636108896) ^ 1898370274, Integer.rotateLeft(258205263 ^ 1170581252, 23), 1919689199 + -1973637884)
                            )
                        && var4.getType() == int.class
                        && var4.getInt(null)
                            == var0) {
                        String var5 = var4.getName().substring("GLFW_KEY_".length());
                        return id_1761(var5);
                    }
                }
            } catch (IllegalAccessException var8) {
                var8.printStackTrace();
            }

            return id_2468("蛩を\uee7d駍", 1627018275 - -1270644388, Cls_267(1485864463 ^ 1554266009, 1), Integer.reverse(-974994509) ^ 822839632);
        } else {
            return "None";
        }
    }

    private static int id_2477(int var0) {
        int var1 = 712375372;
        var1 = Integer.rotateLeft(var1 * 928107439, 3) ^ 546227019;
        var1 = var0 ^ var1;
        int var2 = var1 ^ 733545377;
        if ((var2 ^ var1) != 733545377) {
            int var10000 = (30212077 ^ var1) + 812071592;
        }

        return Integer.reverse(var0);
    }

    private static String id_1761(String var0) {
        int var1 = Cls_149.id_2442(-1343481706);
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 20);
        int var2 = var1 ^ -1530814907;
        if ((var2 ^ var1) != -1530814907) {
            int var10000 = (Integer.rotateRight(187533011 ^ var1, 4) + 1591800520) * 187533011;
        }

        return id_2443(var0);
    }

    private static String id_2439(String var0, int var1, int var2, int var3) {
        try {
            int var6 = -973720901;
            var6 = Integer.rotateLeft(var6 * -132992015, 27) ^ -2021149429;
            var6 = Integer.rotateRight(var1 ^ var6, 12);
            var6 = Integer.rotateRight(var2 ^ var6, 15);
            int var7 = var6 ^ 382008365;
            if ((var7 ^ var6) != 382008365) {
                int var10000 = (-751645034 ^ var6) + -1967461781;
            }

            if ((951 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var8) {
            throw null;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft(var1 ^ var3 ^ -420754572 ^ var2 ^ var5 * -1768178195 ^ id_1561, 10) ^ id_2436);
        }

        return new String(var4);
    }

    private static String id_2478(String var0, int var1, int var2, int var3) {
        int var4 = -1339615580;
        var4 = Integer.rotateLeft(var4 * -2087009915, 21) ^ -505588285;
        var4 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var4, 24);
        var4 = var1 ^ var4;
        int var5 = var4 ^ 1318120633;
        if ((var5 ^ var4) != 1318120633) {
            int var10000 = (-21497315 ^ var4) + 623021048;
        }

        return id_2439(var0, var1, var2, var3);
    }

    private static int id_2473(long var0, int var2) {
        int var3 = 1189082048;
        var3 = Integer.rotateLeft(var3 * 1480578605, 11) ^ 2117684400;
        var3 = var2 ^ var3;
        int var4 = var3 ^ -642492580;
        if ((var4 ^ var3) != -642492580) {
            int var10000 = (-1620335460 ^ var3) + 2051762207;
        }

        return GLFW.glfwGetMouseButton(var0, var2);
    }

    private static int id_2446(int var0, int var1) {
        int var2 = 1994349307;
        var2 = Integer.rotateLeft(var2 * 1768395093, 28) ^ -985106532;
        int var3 = var2 ^ -1289428841;
        if ((var3 ^ var2) != -1289428841) {
            int var10000 = (-973358484 ^ var2) + 1545683450;
        }

        return Integer.rotateLeft(var0, var1);
    }
}
