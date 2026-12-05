package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public final class Cls_645 {
    private static final int id_2544 = -618203000;
    private static final int id_8427 = -2011130489;
    private static final int w5r89v4tkqsv = 203323675;
    private static final int fwtbhukbphcg = -945199214;

    private Cls_645() {
    }



    private static CallSite id_9324(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 491957526;
            var15 = Integer.rotateLeft(var15 * -350973453, 16) ^ -615335285;
            var15 = Integer.rotateRight(var4 ^ var15, 19);
            var15 = Integer.rotateLeft(var5 ^ var15, 13);
            int var16 = var15 ^ -1434606409;
            if ((var16 ^ var15) != -1434606409) {
                int var10000 = (-1221654111 ^ var15) - -1133518950;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.reverse((var4 ^ id_2544 ^ var1.hashCode() ^ var5 + id_8427 + var8 * -1183892059) + id_2544) ^ id_8427);
            }

            String[] var9 = id_9760(new String(var7));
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

    private static boolean id_9761() {
        int var0 = 1504531661;
        var0 = Integer.rotateLeft(var0 * -671158169, 9) ^ -1896459892;
        int var1 = var0 ^ 333903962;
        if ((var1 ^ var0) != 333903962) {
            int var10000 = (1246473367 ^ var0) + -286649191;
        }

        return HUDModule.id_1884();
    }

    private static String[] id_9760(String var0) {
        int var5 = 1072880601;
        var5 = Integer.rotateLeft(var5 * -1821176711, 12) ^ 781624492;
        var5 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var5;
        int var6 = var5 ^ 1191100481;
        if ((var6 ^ var5) != 1191100481) {
            int var10000 = (2030836632 ^ var5) - -603052984;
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

    private static float id_9762(int var0) {
        int var1 = -1000064024;
        var1 = Integer.rotateLeft(var1 * -922103011, 27) ^ 812034368;
        int var2 = var1 ^ 604209016;
        if ((var2 ^ var1) != 604209016) {
            int var10000 = (-530103152 ^ var1) - 2330225;
        }

        return Float.intBitsToFloat(var0);
    }

    private static boolean id_9763() {
        int var0 = -989806046;
        var0 = Integer.rotateLeft(var0 * -950247013, 16) ^ -1681894068;
        int var1 = var0 ^ -849624206;
        if ((var1 ^ var0) != -849624206) {
            int var10000 = (140181840 ^ var0) + -52526758;
        }

        return Cls_834.id_0025();
    }

    public static boolean id_9764() {
        int var0 = -782575097;
        var0 = Integer.rotateLeft(var0 * -1272157091, 5) ^ 4525554;
        int var1 = var0 ^ -1579380724;
        if ((var1 ^ var0) != -1579380724) {
            int var10000 = (1887848971 ^ var0) + -399524643;
        }

        return id_9761();
    }

    private static HUDModule id_7989() {
        int var0 = 98319779;
        var0 = Integer.rotateLeft(var0 * -597649573, 26) ^ 1500437553;
        int var1 = var0 ^ 59339627;
        if ((var1 ^ var0) != 59339627) {
            int var10000 = (106254024 ^ var0) + -678153097;
        }

        return HUDModule.id_1874();
    }

    public static float id_9765() {
        int var0 = 1507346099;
        var0 = Integer.rotateLeft(var0 * -1205780367, 28) ^ -1186608463;
        int var1 = var0 ^ -217692080;
        if ((var1 ^ var0) != -217692080) {
            int var10000 = (-1428287773 ^ var0) + -1029392657;
        }

        return Float.intBitsToFloat(1905731254 ^ 811542198);
    }

    public static boolean id_2369() {
        int var0 = 479538209;
        var0 = Integer.rotateLeft(var0 * -1829639477, 3) ^ 1074065024;
        int var1 = var0 ^ -78086281;
        if ((var1 ^ var0) != -78086281) {
            int var10000 = (-405974186 ^ var0) + 1125130441;
        }

        return !HUDModule.id_1884();
    }

    public static boolean id_2371() {
        int var0 = id_2404.id_9766(1723510758);
        int var1 = var0 ^ -1443735381;
        if ((var1 ^ var0) != -1443735381) {
            int var10000 = Integer.rotateLeft(-817301683 ^ var0, 12) - 506696078;
            var10000 = (int)(1007215804910201679L ^ var0 ^ 5733226474102175269L);
        }

        return HUDModule.id_1884();
    }

    public static float id_2366() {
        int var0 = -1168208415;
        var0 = Integer.rotateLeft(var0 * -1192611001, 19) ^ 61286409;
        int var1 = var0 ^ -1078769209;
        if ((var1 ^ var0) != -1078769209) {
            int var10000 = (99468326 ^ var0) - -981456891;
        }

        return HUDModule.id_1884() ? 1.0F : 0.0F;
    }

    public static float id_9767() {
        int var0 = 207120664;
        var0 = Integer.rotateLeft(var0 * 639452879, 20) ^ 1265233170;
        int var1 = var0 ^ 1538709653;
        if ((var1 ^ var0) != 1538709653) {
            int var10000 = (1475260813 ^ var0) - 550305962;
        }

        return Float.intBitsToFloat(1515826962 - 481679368);
    }

    public static float id_9768() {
        int var0 = -1362915363;
        var0 = Integer.rotateLeft(var0 * 1760320079, 22) ^ -156190638;
        int var1 = var0 ^ -1267576276;
        if ((var1 ^ var0) != -1267576276) {
            int var10000 = (447864305 ^ var0) + 204201792;
        }

        return id_7989() != null
            ? HUDModule.id_1874().id_0432.id_1840() * Float.intBitsToFloat(Integer.rotateLeft(1947831925 ^ 1964158581, 6))
            : Float.intBitsToFloat(Integer.reverse(-1083699883) ^ -351267075);
    }

    public static float id_2370() {
        int var0 = 980183323;
        var0 = Integer.rotateLeft(var0 * 1833867915, 10) ^ 1303137169;
        int var1 = var0 ^ 48801713;
        if ((var1 ^ var0) != 48801713) {
            int var10000 = (948227754 ^ var0) + 1989478824;
        }

        return HUDModule.id_1884() ? 0.0F : 1.0F;
    }

    public static float id_9769() {
        int var0 = 1217046096;
        var0 = Integer.rotateLeft(var0 * -86905817, 19) ^ 1291676147;
        int var1 = var0 ^ 1362321409;
        if ((var1 ^ var0) != 1362321409) {
            int var10000 = (431605329 ^ var0) + 859711459;
        }

        return id_9762(Integer.reverse(1834869826) ^ 46643894);
    }

    public static float id_0985() {
        int var0 = 1733175815;
        var0 = Integer.rotateLeft(var0 * -725197829, 11) ^ -1094433659;
        int var1 = var0 ^ -1315646106;
        if ((var1 ^ var0) != -1315646106) {
            int var10000 = (-690290847 ^ var0) + 1844038483;
        }

        if (id_9763()) {
            throw null;
        } else {
            return HUDModule.id_1874() != null ? HUDModule.id_1874().LogoutSpotModule.id_1840() : Float.intBitsToFloat(Integer.reverse(-1095828351) ^ -1103137411);
        }
    }

    private static String[] omydx7n3fo4jyg(String var0) {
        return var0.split("\u0004\u001c", -1);
    }

    private static CallSite ta1m966j0iq(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8]
                        ^ Integer.reverse((var4 ^ w5r89v4tkqsv ^ var1.hashCode() ^ var5 + fwtbhukbphcg + var8 * 1454323797) + w5r89v4tkqsv)
                        ^ fwtbhukbphcg
                );
            }

            String[] var9 = omydx7n3fo4jyg(new String(var7));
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
}
