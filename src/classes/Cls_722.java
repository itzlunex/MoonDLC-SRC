package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.Locale;
import java.util.Objects;

public final class Cls_722 {
    private static final int id_0704 = 425468758;
    private static final int id_2704 = -1159213958;
    private static final int id_10643 = -1160201681;
    private static final int id_5640 = 2116149145;
    private static final int x2oa0af = 211646342;
    private static final int qhmgi71u5 = 586024890;

    private Cls_722() {
    }



    private static boolean Cls_102() {
        int var0 = -1253290656;
        var0 = Integer.rotateLeft(var0 * 1076129721, 5) ^ 985674054;
        int var1 = var0 ^ 1582965683;
        if ((var1 ^ var0) != 1582965683) {
            int var10000 = (-350851373 ^ var0) + 1345175183;
        }

        return Cls_834.id_0025();
    }

    private static String id_2907(String var0, int var1, int var2, int var3) {
        int var4 = 1712874792;
        var4 = Integer.rotateLeft(var4 * -1224649171, 9) ^ -1959743232;
        var4 = Integer.rotateLeft(var1 ^ var4, 12);
        var4 = Integer.rotateLeft(var2 ^ var4, 11);
        int var5 = var4 ^ 1637285922;
        if ((var5 ^ var4) != 1637285922) {
            int var10000 = (126838026 ^ var4) - 2073945736;
        }

        return id_10644(var0, var1, var2, var3);
    }

    private static CallSite ss3fl3ee(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateLeft(var4 ^ x2oa0af ^ var1.hashCode() ^ var5 + qhmgi71u5 ^ var8 * 864421889 ^ x2oa0af, 17) ^ qhmgi71u5
                );
            }

            String[] var9 = rtgyylt6(new String(var7));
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

    public static String id_5778(String var0, String var1, Object... var2) {
        int var3 = Cls_091.id_1919(965046042);
        var3 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var3;
        var3 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var3;
        int var4 = var3 ^ -691155814;
        if ((var4 ^ var3) != -691155814) {
            int var10000 = Integer.rotateLeft(-280452224 ^ var3, 16) + -30839877;
        }

        return id_4420(var0, var1, var2);
    }

    private static String id_10645(String var0, String var1, String var2) {
        int var3 = -1617150412;
        var3 = Integer.rotateLeft(var3 * -2098775061, 7) ^ -947245418;
        var3 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var3;
        var3 = (var2 != null ? System.identityHashCode(var2) : 0) ^ var3;
        int var4 = var3 ^ -963126249;
        if ((var4 ^ var3) != -963126249) {
            int var10000 = (1493951011 ^ var3) - 548245751;
        }

        return var0.replaceAll(var1, var2);
    }

    private static String id_10644(String var0, int var1, int var2, int var3) {
        int var6 = 1326199412;
        var6 = Integer.rotateLeft(var6 * -1561219955, 20) ^ -471431056;
        var6 = Integer.rotateRight(var1 ^ var6, 18);
        var6 = Integer.rotateRight(var2 ^ var6, 17);
        int var7 = var6 ^ -390318822;
        if ((var7 ^ var6) != -390318822) {
            int var10000 = (-1481635986 ^ var6) + -1125015917;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft(var1 ^ var3 ^ 1261058873 ^ var2 ^ var5 * 1704185759 ^ id_0704, 15) ^ id_2704);
        }

        return new String(var4);
    }

    public static String id_10646(String var0) {
        int var1 = 1741743970;
        var1 = Integer.rotateLeft(var1 * 398188647, 22) ^ -1780255000;
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 6);
        int var2 = var1 ^ -1078958608;
        if ((var2 ^ var1) != -1078958608) {
            int var10000 = (-664763758 ^ var1) + 1659006741;
        }

        return var0;
    }

    private static int id_10647(int var0) {
        int var1 = -79719504;
        var1 = Integer.rotateLeft(var1 * 376378355, 15) ^ 1924882811;
        var1 = Integer.rotateRight(var0 ^ var1, 20);
        int var2 = var1 ^ -1187808418;
        if ((var2 ^ var1) != -1187808418) {
            int var10000 = (1108142318 ^ var1) - 1492057455;
        }

        return Integer.reverse(var0);
    }

    private static String[] rtgyylt6(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static String id_2613(Cls_281 var0) {
        int var1 = -1597107854;
        var1 = Integer.rotateLeft(var1 * 1716024681, 3) ^ 205792244;
        int var2 = var1 ^ -2029572716;
        if ((var2 ^ var1) != -2029572716) {
            int var10000 = (667499750 ^ var1) + 728657337;
        }

        return var0.id_5461();
    }

    private static int id_1879(int var0, int var1) {
        int var2 = Cls_091.id_1919(-1738581323);
        var2 = Integer.rotateLeft(var0 ^ var2, 15);
        var2 = var1 ^ var2;
        int var3 = var2 ^ 1917311023;
        if ((var3 ^ var2) != 1917311023) {
            int var10000 = (Integer.rotateRight(-367492454 ^ var2, 16) + 1565880289) * -367492453;
        }

        return Integer.rotateLeft(var0, var1);
    }

    public static String id_8529(Cls_520 var0, String var1) {
        int var2 = 1219922722;
        var2 = Integer.rotateLeft(var2 * 1239532919, 23) ^ 1791492205;
        int var3 = var2 ^ -1977320866;
        if ((var3 ^ var2) != -1977320866) {
            int var10000 = (-1030557316 ^ var2) + 1819947636;
        }

        return var1;
    }

    public static String id_5779(String var0) {
        try {
            int var2 = 1505946714;
            var2 = Integer.rotateLeft(var2 * -1115376027, 6) ^ -1379853550;
            int var3 = var2 ^ -2002782816;
            if ((var3 ^ var2) != -2002782816) {
                int var10000 = (-782427654 ^ var2) + -1395534916;
            }

            if ((464 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var4) {
            throw null;
        }

        String var1 = id_10645(Objects.toString(var0, "").trim().toLowerCase(Locale.ROOT), "[^a-z0-9]+", "_")
            .replaceAll("_+", id_10644("溩", 1070732843 - -1379106428, id_10647(53126597) ^ -1448895243, Integer.reverse(-141662715) ^ 789267779));
        if (var1.startsWith(id_10644("컬", Integer.reverse(1977830164) ^ 1511031293, 380839800 ^ -1124588944, id_1879(-866337418 ^ -2122867027, 18)))) {
            var1 = var1.substring(1);
        }

        if (var1.endsWith("_")) {
            var1 = var1.substring(0, var1.length() - 1);
        }

        return var1;
    }

    public static String id_4420(String var0, String var1, Object... var2) {
        try {
            int var4 = 76833134;
            var4 = Integer.rotateLeft(var4 * 487597211, 21) ^ 1742729236;
            var4 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var4;
            var4 = Integer.rotateLeft((var2 != null ? System.identityHashCode(var2) : 0) ^ var4, 3);
            int var5 = var4 ^ 2042858679;
            if ((var5 ^ var4) != 2042858679) {
                int var10000 = (2102914521 ^ var4) - -1718276888;
            }

            if ((698 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var7) {
            throw null;
        }

        if (Cls_102()) {
            throw null;
        }

        if (var1 == null) {
            return "";
        }

        if (var2 != null && var2.length != 0) {
            try {
                return String.format(Locale.ROOT, var1, var2);
            } catch (Exception var6) {
                return var1;
            }
        } else {
            return var1;
        }
    }

    public static String id_5463(Cls_281 var0) {
        int var1 = 77359271;
        var1 = Integer.rotateLeft(var1 * 1894459977, 11) ^ 1495431094;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 713142733;
        if ((var2 ^ var1) != 713142733) {
            int var10000 = (773708138 ^ var1) - -1591583111;
        }

        return var0 == null ? "" : id_2613(var0);
    }

    public static String id_0138(Cls_005 var0) {
        int var2 = 1151462143;
        var2 = Integer.rotateLeft(var2 * 1356603551, 17) ^ -698677750;
        var2 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 8);
        int var3 = var2 ^ 590304628;
        if ((var3 ^ var2) != 590304628) {
            int var10000 = (1737408395 ^ var2) - -38705863;
        }

        if (Cls_834.id_0025()) {
            throw null;
        }

        if (var0 == null) {
            return "";
        }

        String var1 = id_10383(var0);
        return var1 != null && !var1.isBlank() ? var1 : var1;
    }

    private static CallSite id_4021(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -1949452001;
            var15 = Integer.rotateLeft(var15 * 1486954179, 13) ^ 923658587;
            var15 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var15;
            var15 = Integer.rotateLeft((var2 != null ? System.identityHashCode(var2) : 0) ^ var15, 29);
            int var16 = var15 ^ -1819454413;
            if ((var16 ^ var15) != -1819454413) {
                int var10000 = (406908204 ^ var15) - -1424594551;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateLeft(var4 ^ id_10643 ^ var1.hashCode() ^ var5 + id_5640 ^ var8 * -891284995 ^ id_10643, 13) ^ id_5640);
            }

            String[] var9 = id_4973(new String(var7));
            int var10 = Integer.parseInt(var9[2]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[0], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[3], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[3], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var17) {
            throw new BootstrapMethodError(var17);
        }
    }

    private static String[] id_4973(String var0) {
        int var1 = -1715213553;
        var1 = Integer.rotateLeft(var1 * 1818037497, 8) ^ -1199541155;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 22);
        int var2 = var1 ^ -1999277586;
        if ((var2 ^ var1) != -1999277586) {
            int var10000 = (286694113 ^ var1) - 1226607493;
        }

        return var0.split("\u0002\u0018", -1);
    }

    private static String id_10383(Cls_005 var0) {
        int var1 = 148434228;
        var1 = Integer.rotateLeft(var1 * -226203205, 5) ^ 1287446685;
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 22);
        int var2 = var1 ^ -885465082;
        if ((var2 ^ var1) != -885465082) {
            int var10000 = (-1008726734 ^ var1) + -1906811879;
        }

        return var0.id_0104();
    }
}
