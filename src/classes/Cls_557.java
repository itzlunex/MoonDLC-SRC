package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.NoSuchElementException;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_1743;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1829;
import net.minecraft.class_1835;
import net.minecraft.class_1937;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_266;
import net.minecraft.class_269;
import net.minecraft.class_5250;
import net.minecraft.class_746;
import net.minecraft.class_8646;
import net.minecraft.class_9013;
import net.minecraft.class_9015;
import net.minecraft.class_9025;
import net.minecraft.class_9362;

public final class Cls_557 implements Cls_412 {
    private static float id_5279;
    private static final int id_6426 = -989386861;
    private static final int id_8997 = -2121394110;
    private static final int id_8998 = 1560428755;
    private static final int id_2446 = -2057276805;
    private static final int q0hipey = 1876612139;
    private static final int snx694j2m = -1096737687;

    private Cls_557() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }



    private static boolean Cls_168() {
        int var0 = Cls_213.id_4412(1296926359);
        int var1 = var0 ^ -1931602551;
        if ((var1 ^ var0) != -1931602551) {
            int var10000 = (Integer.rotateRight(-1047293154 ^ var0, 11) - 1966895069) * -1047293153;
        }

        return Cls_834.id_0025();
    }

    public static void id_5332(float var0) {
        int var1 = Cls_213.id_4412(-1669095400);
        int var2 = var1 ^ 1939296477;
        if ((var2 ^ var1) != 1939296477) {
            int var10000 = Integer.rotateLeft(-283840315 ^ var1, 16) - -135870698;
            var10000 = (int)(3289420997753891663L ^ var1 ^ 4647858963905902237L);
        }

        id_5279 = var0;
    }

    private static class_238 id_8999(class_1309 var0) {
        int var1 = 56451356;
        var1 = Integer.rotateLeft(var1 * -278433527, 10) ^ -1731744632;
        int var2 = var1 ^ 655982561;
        if ((var2 ^ var1) != 655982561) {
            int var10000 = (608444157 ^ var1) + -349552289;
        }

        return var0.method_5829();
    }

    public static void id_8787() {
        int var0 = 1422391472;
        var0 = Integer.rotateLeft(var0 * 1682794311, 26) ^ 369530795;
        int var1 = var0 ^ 1771013722;
        if ((var1 ^ var0) != 1771013722) {
            int var10000 = (1028161258 ^ var0) - -1244917280;
        }

        id_5279 = 1.0F;
    }

    private static CallSite id_9000(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -2045474912;
            var15 = Integer.rotateLeft(var15 * -1865645091, 23) ^ -471976000;
            var15 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var15;
            var15 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var15, 11);
            int var16 = var15 ^ 1622433837;
            if ((var16 ^ var15) != 1622433837) {
                int var10000 = (-425662579 ^ var15) + -786106535;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.reverse((var4 ^ id_8998 ^ var1.hashCode() ^ var5 + id_2446 + var8 * 2140351359) + id_8998) ^ id_2446);
            }

            String[] var9 = id_5156(new String(var7));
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

    public static float Cls_504() {
        int var0 = Cls_213.id_4412(1038991967);
        int var1 = var0 ^ -871004874;
        if ((var1 ^ var0) != -871004874) {
            int var10000 = Integer.rotateLeft(-235387031 ^ var0, 17) + 1366181106;
            var10000 = (int)(3696022991865703247L ^ var0 ^ 3447649663211653956L);
        }

        return id_5279;
    }

    private static class_238 id_8812(class_238 var0, double var1, double var3, double var5) {
        int var7 = -342067977;
        var7 = Integer.rotateLeft(var7 * 1845985717, 25) ^ -671064131;
        var7 = Integer.rotateRight((int)Double.doubleToLongBits(var1) ^ var7, 6);
        var7 = (int)Double.doubleToLongBits(var3) ^ var7;
        int var8 = var7 ^ 1888339899;
        if ((var8 ^ var7) != 1888339899) {
            int var10000 = (-1693338804 ^ var7) + -1401326910;
        }

        return var0.method_1009(var1, var3, var5);
    }

    private static double Cls_005(double var0) {
        int var2 = 1745044434;
        var2 = Integer.rotateLeft(var2 * -360010103, 8) ^ 1681392157;
        int var3 = var2 ^ -598431968;
        if ((var3 ^ var2) != -598431968) {
            int var10000 = (-1269308174 ^ var2) - 1648593839;
        }

        return Math.cos(var0);
    }

    private static float id_0557(class_746 var0) {
        int var1 = Cls_213.id_4412(-1051891855);
        int var2 = var1 ^ 301298910;
        if ((var2 ^ var1) != 301298910) {
            int var10000 = Integer.rotateRight(-793242705 ^ var1, 13) - 1252524396;
        }

        return var0.method_36454();
    }

    private static class_269 id_8884(class_1657 var0) {
        int var1 = 1309078711;
        var1 = Integer.rotateLeft(var1 * -1723715973, 6) ^ -1065542422;
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 11);
        int var2 = var1 ^ 1814489326;
        if ((var2 ^ var1) != 1814489326) {
            int var10000 = (572529753 ^ var1) + -1597017347;
        }

        return var0.method_7327();
    }

    public static boolean id_3210() {
        try {
            int var2 = 2111300280;
            var2 = Integer.rotateLeft(var2 * -778688341, 11) ^ 1646127297;
            int var3 = var2 ^ 1469619691;
            if ((var3 ^ var2) != 1469619691) {
                int var10000 = (709853011 ^ var2) - -1871500263;
            }

            if ((335 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var4) {
            throw null;
        }

        if (mc.field_1724 == null) {
            return false;
        }

        class_1799 var0 = mc.field_1724.method_6047();
        class_1792 var1 = var0.method_7909();
        return id_9001(var0) ? false : var1 instanceof class_1829 || var1 instanceof class_1743 || var1 instanceof class_1835 || var1 instanceof class_9362;
    }

    private static boolean id_9002() {
        int var0 = Cls_213.id_4412(1974623765);
        int var1 = var0 ^ -1418684665;
        if ((var1 ^ var0) != -1418684665) {
            int var10000 = (Integer.rotateRight(-557659886 ^ var0, 14) + -34342807) * -557659885;
        }

        return Cls_834.id_0021();
    }

    public static boolean id_5403() {
        int var0 = Cls_213.id_4412(-604505158);
        int var1 = var0 ^ 508228523;
        if ((var1 ^ var0) != 508228523) {
            int var10000 = (Integer.rotateLeft(-977467375 ^ var0, 11) + -163473078) * -977467375;
            var10000 = (int)(508807991493192527L ^ var0 ^ -5681146781468351538L);
        }

        return mc.field_1724 != null && mc.field_1687 != null && mc.field_1724.field_3913 != null
            ? mc.field_1724.field_6250 != 0.0 || mc.field_1724.field_3913.field_3907 != 0.0
            : false;
    }

    public static class_2248 id_7901() {
        if (mc.field_1724 != null && mc.field_1687 != null) {
            class_2338 var0 = mc.field_1724.method_24515().method_10084();
            return id_9003(var0, mc.field_1687);
        } else {
            return null;
        }
    }

    public static boolean id_4171(class_1309 var0) {
        int var1 = 153627841;
        var1 = Integer.rotateLeft(var1 * -1317039745, 12) ^ -1087315571;
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 23);
        int var2 = var1 ^ 1985168623;
        if ((var2 ^ var1) != 1985168623) {
            int var10000 = (2138794030 ^ var1) - 934427647;
        }

        return id_9004(var0, 0.0F);
    }

    public static double id_2209(float var0, double var1, double var3) {
        if (var1 < 0.0) {
            var0 += 180.0F;
        }

        float var5 = 1.0F;
        if (var1 < 0.0) {
            var5 = -0.5F;
        } else if (var1 > 0.0) {
            var5 = 0.5F;
        }

        if (var3 > 0.0) {
            var0 -= 90.0F * var5;
        }

        if (var3 < 0.0) {
            var0 += 90.0F * var5;
        }

        return Math.toRadians(var0);
    }

    private static double id_2635(double var0) {
        int var2 = Cls_213.id_4412(12509485);
        int var3 = var2 ^ 77208173;
        if ((var3 ^ var2) != 77208173) {
            int var10000 = Integer.rotateLeft(69532480 ^ var2, 3) + -2066215941;
        }

        return Math.cos(var0);
    }

    public static class_2248 id_1726() {
        if (mc.field_1724 != null && mc.field_1687 != null) {
            class_2338 var0 = mc.field_1724.method_24515();
            return id_9003(var0, mc.field_1687);
        } else {
            return null;
        }
    }

    public static class_2248 id_8746(double var0, double var2, double var4) {
        return !id_9005()
            ? class_2246.field_10124
            : mc.field_1687.method_8320(class_2338.method_49638(mc.field_1724.method_19538().method_1031(var0, var2, var4))).method_26204();
    }

    public static class_2248 id_9006(class_1297 var0) {
        if (var0 == null) {
            return null;
        }

        class_2338 var1 = var0.method_24515();
        return id_9003(var1, var0.method_37908());
    }

    public static class_2248 id_9007(class_1297 var0) {
        if (var0 == null) {
            return null;
        }

        class_2338 var1 = var0.method_24515().method_10069(0, Math.round(var0.method_17682()), 0).method_10084();
        return id_9003(var1, var0.method_37908());
    }

    public static void id_9008(double var0) {
        int var11 = Cls_213.id_4412(298920899);
        var11 = (int)Double.doubleToLongBits(var0) ^ var11;
        int var12 = var11 ^ -1535360707;
        if ((var12 ^ var11) != -1535360707) {
            int var10000 = (Integer.rotateRight(-1246926082 ^ var11, 9) - 73241597) * -1246926081;
        }

        double var2 = mc.field_1724.field_3913.field_3905;
        double var4 = mc.field_1724.field_3913.field_3907;
        float var6 = id_0557(mc.field_1724);
        if (var2 == 0.0 && var4 == 0.0) {
            id_9009(mc.field_1724, 0.0, mc.field_1724.method_18798().field_1351, 0.0);
        } else {
            if (var2 != 0.0) {
                if (var4 > 0.0) {
                    var6 += var2 > 0.0 ? Float.intBitsToFloat(Integer.reverse(-390804733) ^ 48704791) : Float.intBitsToFloat(-428510965 + 1539215093);
                } else if (var4 < 0.0) {
                    var6 += var2 > 0.0 ? Float.intBitsToFloat(-531017836 ^ -1569894508) : Float.intBitsToFloat(615640401 - 1652419921);
                }

                var4 = 0.0;
                var2 = var2 > 0.0 ? 1.0 : Double.longBitsToDouble(8126905210785931600L ^ -3514899825966800560L);
            }

            double var7 = var2 * var0 * Cls_005(id_9010(var6 + Double.longBitsToDouble(8994785848607346388L ^ 4361004044508171988L)))
                + var4 * var0 * id_8575(Math.toRadians(var6 + Double.longBitsToDouble(2962637408945938602L ^ 7587412013790372010L)));
            double var9 = var2 * var0 * Math.sin(Math.toRadians(var6 + Double.longBitsToDouble(-4792503952877593529L ^ -204039620028834745L)))
                - var4 * var0 * id_2635(Math.toRadians(var6 + Double.longBitsToDouble(1453093993041415863L ^ 6088001697047432887L)));
            mc.field_1724.method_18800(var7, mc.field_1724.method_18798().field_1351, var9);
        }
    }

    private static CallSite sv4nvap7(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ q0hipey ^ var1.hashCode() ^ var5 + snx694j2m + var8 * 737969513) + q0hipey) ^ snx694j2m
                );
            }

            String[] var9 = fiigi865(new String(var7));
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
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }

    public static boolean id_9004(class_1309 var0, float var1) {
        int var4 = 1030825071;
        var4 = Integer.rotateLeft(var4 * 532963277, 5) ^ 1338225095;
        var4 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var4;
        int var5 = var4 ^ -1010831768;
        if ((var5 ^ var4) != -1010831768) {
            int var10000 = (-20002297 ^ var4) + -2053692007;
        }

        class_238 var2 = mc.field_1724.method_5829();
        class_238 var3 = id_8812(id_8999(var0), var1, 0.0, var1);
        return var2.field_1320 > var3.field_1323
            && var2.field_1325 > var3.field_1322
            && var2.field_1324 > var3.field_1321
            && var2.field_1323 < var3.field_1320
            && var2.field_1322 < var3.field_1325
            && var2.field_1321 < var3.field_1324;
    }

    public static class_2248 id_9011() {
        if (mc.field_1724 != null && mc.field_1687 != null) {
            class_2338 var0 = mc.field_1724.method_24515().method_10074().method_10084();
            return id_9003(var0, mc.field_1687);
        } else {
            return null;
        }
    }

    public static double id_9012() {
        int var2 = 0;
        int var0 = 2134585558;
        var0 = Integer.rotateLeft(var0 * 1295661735, 9) ^ -748538587;
        int var1 = Integer.reverse(Integer.reverse((var0 ^ 1224747559 ^ -1259419505) + -1259419505));

        while (true) {
            var2 = var1 - -1259419505 ^ -1259419505 ^ var0;
            if (var2 > 230808607) {
                if (var2 > 1195924989) {
                    if (var2 > 1224747559) {
                        if (var2 == 1435211213) {
                            int var27 = Integer.rotateLeft(1561457892 ^ var0, 14) - 1233798871;
                            var1 = (var0 ^ -300479225 ^ -1259419505) + -1259419505 + 660544334 - 660544334;
                            var27 = (Integer.rotateRight(760213307 ^ var0, 8) + -2129946784) * 760213307;

                            try {
                                var2 -= 5;
                                if ((-269123821744036431L ^ var0 | 1L) == 0L) {
                                    throw new IllegalStateException();
                                }

                                var1 = (var0 ^ 1224747559 ^ -1259419505) + -1259419505 + 1050207418 - 1050207418;
                            } catch (IllegalStateException var3) {
                                var1 = (var0 ^ 1224747559 ^ -1259419505) + -1259419505 + 1749344032 - 1749344032;
                            }
                            continue;
                        }

                        if (var2 == 1998391559) {
                            int var10000 = Integer.rotateLeft(479182029 ^ var0, 6) - 2042985486;
                            var10000 = (int)(-2432767401040483505L ^ var0 ^ -2841627216411356757L);
                            var1 = (var0 ^ 1224747559 ^ -1259419505) + -1259419505 + 942519901 - 942519901;
                            continue;
                        }
                    } else {
                        if (var2 == 1223154088) {
                            int var33 = (Integer.rotateLeft(1677667032 ^ var0, 15) + 541314915) * 1677667033;
                            var1 = (var0 ^ -1100745362 ^ -1259419505) + -1259419505;
                            var33 = Integer.rotateLeft(-1157699475 ^ var0, 10) - -1455700882;
                            var33 = (int)(8668380692860955471L ^ var0 ^ 8201199069901184329L);
                            var1 = (int)((var0 ^ -1309930433 ^ -1259419505) + -1259419505 ^ 2445644771322480873L ^ 2445644771322480873L);
                            var33 = (Integer.rotateLeft(-1123370116 ^ var0, 10) - -391490753) * -1123370115;
                            var1 = (var0 ^ 1224747559 ^ -1259419505) + -1259419505;
                            continue;
                        }

                        if (var2 == 1224747559) {
                            int var29 = Integer.rotateLeft(1344694149 ^ var0, 13) - -1190909866;
                            var29 = (int)(-7884455254839465137L ^ var0 ^ 7926479492631529720L);
                            if (Cls_834.id_0021()) {
                                try {
                                    var2++;
                                    if ((-7825425828689801429L ^ var0 | 1L) == 0L) {
                                        throw new UnsupportedOperationException();
                                    }

                                    var1 = (var0 ^ 1195924989 ^ -1259419505) + -1259419505;
                                } catch (UnsupportedOperationException var5) {
                                    var1 = (int)((var0 ^ 1195924989 ^ -1259419505) + -1259419505 ^ -5035477909267910998L ^ -5035477909267910998L);
                                }
                            } else {
                                var29 = (int)(7885460104764323637L ^ var0 ^ 7867693201099683596L);
                                var1 = (int)((var0 ^ 1876969573 ^ -1259419505) + -1259419505 ^ 7304115985422879219L ^ 7304115985422879219L);
                                var29 = (int)(7653320085996721014L ^ var0 ^ -2210246145256752707L);
                                var1 = Integer.reverse(Integer.reverse((var0 ^ -1193970989 ^ -1259419505) + -1259419505));
                                var2 += 3;
                            }
                            continue;
                        }
                    }
                } else {
                    if (var2 == 827492483) {
                        int var39 = (Integer.rotateRight(211767314 ^ var0, 4) + -1951903383) * 211767315;
                        var1 = (var0 ^ 581998420 ^ -1259419505) + -1259419505;
                        var39 = (Integer.rotateRight(1553907346 ^ var0, 14) + 999731945) * 1553907347;
                        var1 = (var0 ^ -1425057482 ^ -1259419505) + -1259419505 + 199500034 - 199500034;
                        var39 = Integer.rotateRight(346750159 ^ var0, 5) - -2062402484;
                        var1 = (var0 ^ 1224747559 ^ -1259419505) + -1259419505 + -1005311205 - -1005311205;
                        var2 -= 4;
                        continue;
                    }

                    if (var2 == 1021727243) {
                        int var38 = (Integer.rotateLeft(-1672754252 ^ var0, 6) - -242529785) * -1672754251;

                        try {
                            var2 += 5;
                            if ((505324843751962797L ^ var0 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var1 = Integer.reverse(Integer.reverse((var0 ^ 1224747559 ^ -1259419505) + -1259419505));
                        } catch (NoSuchElementException var4) {
                            var1 = (var0 ^ 1224747559 ^ -1259419505) + -1259419505 ^ 1070336355 ^ 1070336355;
                        }

                        var2 -= 2;
                        continue;
                    }

                    if (var2 == 1195924989) {
                        int var37 = (Integer.rotateLeft(1124132472 ^ var0, 11) + 561612739) * 1124132473;
                        return Math.hypot(mc.field_1724.method_18798().field_1352, mc.field_1724.method_18798().field_1350);
                    }
                }
            } else if (var2 > -1193970989) {
                if (var2 == -329099912) {
                    int var49 = Integer.rotateLeft(-58056736 ^ var0, 18) + -1726514341;
                    var1 = (var0 ^ 1269536191 ^ -1259419505) + -1259419505 ^ -1969694733 ^ -1969694733;
                    var49 = (Integer.rotateRight(-1571770313 ^ var0, 7) - -1406994972) * -1571770313;
                    var1 = (var0 ^ 1224747559 ^ -1259419505) + -1259419505 + -1498550858 - -1498550858;
                    var2--;
                    continue;
                }

                if (var2 == -314356602) {
                    int var46 = (Integer.rotateLeft(527345808 ^ var0, 6) + -758904661) * 527345809;
                    var1 = (int)((var0 ^ 1469951993 ^ -1259419505) + -1259419505 ^ -4714835048754252655L ^ -4714835048754252655L);
                    var46 = Integer.rotateLeft(-1928290616 ^ var0, 4) + 425777523;
                    var1 = (var0 ^ -844563522 ^ -1259419505) + -1259419505 ^ -169553903 ^ -169553903;
                    var46 = (Integer.rotateRight(511174514 ^ var0, 6) + -1260214775) * 511174515;
                    var1 = (var0 ^ 1224747559 ^ -1259419505) + -1259419505 + 374365262 - 374365262;
                    continue;
                }

                if (var2 == 230808607) {
                    int var42 = (Integer.rotateRight(658310207 ^ var0, 7) - -993975588) * 658310207;
                    var1 = Integer.reverse(Integer.reverse((var0 ^ 1083477183 ^ -1259419505) + -1259419505));
                    var42 = (Integer.rotateLeft(860134233 ^ var0, 9) + 967601922) * 860134233;
                    var42 = (int)(-1011562362016830641L ^ var0 ^ -7514111829808230851L);
                    var1 = Integer.reverse(Integer.reverse((var0 ^ 1224747559 ^ -1259419505) + -1259419505));
                    var42 = Integer.rotateRight(-831468601 ^ var0, 12) - 67521620;
                    continue;
                }
            } else {
                if (var2 == -2014270629) {
                    int var58 = (Integer.rotateRight(-1757678661 ^ var0, 5) + 1419780832) * -1757678661;
                    var1 = Integer.reverse(Integer.reverse((var0 ^ 377731366 ^ -1259419505) + -1259419505));
                    var58 = Integer.rotateLeft(-1208372284 ^ var0, 9) - 1268409335;
                    var58 = (int)(-222224849245263666L ^ var0 ^ 156056170685682693L);
                    var1 = Integer.reverse(Integer.reverse((var0 ^ 1224747559 ^ -1259419505) + -1259419505));
                    continue;
                }

                if (var2 == -1310313200) {
                    int var56 = (Integer.rotateLeft(1874267024 ^ var0, 16) + -1954019925) * 1874267025;
                    var1 = (var0 ^ 1224747559 ^ -1259419505) + -1259419505 + 441351232 - 441351232;
                    var56 = (Integer.rotateRight(-1338112553 ^ var0, 9) - 1541428292) * -1338112553;
                    continue;
                }

                int var51 = Integer.rotateLeft(1488934948 ^ var0, 14) - -1014412393;
                if (var2 == -1193970989) {
                    var51 = Integer.rotateRight(1917847462 ^ var0, 17) - -603026347;
                    Cls_834.id_0022();
                    var51 = (int)(1983771606227740839L ^ var0 ^ 8572370822170778334L);
                    var1 = (int)((var0 ^ 1351931885 ^ -1259419505) + -1259419505 ^ -2190222013015388801L ^ -2190222013015388801L);
                    var51 = (int)(-4709678272913719554L ^ var0 ^ 4922554821566451862L);
                    var1 = Integer.reverse(Integer.reverse((var0 ^ 1195924989 ^ -1259419505) + -1259419505));
                    continue;
                }
            }

            int var52 = (Integer.rotateRight(-1785795341 ^ var0, 5) + 548163752) * -1785795341;
            var1 = (var0 ^ 1224747559 ^ -1259419505) + -1259419505;
        }
    }

    public static class_2248 id_9013(class_1297 var0) {
        if (var0 == null) {
            return null;
        }

        class_2338 var1 = var0.method_24515().method_10074();
        return id_9003(var1, var0.method_37908());
    }

    public static class_2248 id_9014() {
        return id_8746(0.0, 0.0, 0.0);
    }

    private static String id_9015(String var0, int var1, int var2, int var3) {
        try {
            int var6 = -455170130;
            var6 = Integer.rotateLeft(var6 * -567229995, 25) ^ -938059624;
            var6 = Integer.rotateRight(var1 ^ var6, 17);
            int var7 = var6 ^ -878774120;
            if ((var7 ^ var6) != -878774120) {
                int var10000 = (792747830 ^ var6) - 901119046;
            }

            if ((398 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var8) {
            throw null;
        }

        if (Cls_834.id_0025()) {
            throw null;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ (Integer.reverse((var1 ^ var3 ^ -1821958596) + var2 ^ var5 * -1868137587) ^ id_6426) + id_8997);
        }

        return new String(var4);
    }

    private static void id_9009(class_746 var0, double var1, double var3, double var5) {
        int var7 = -2023100544;
        var7 = Integer.rotateLeft(var7 * -874413421, 6) ^ -1142961393;
        var7 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var7, 19);
        var7 = Integer.rotateRight((int)Double.doubleToLongBits(var1) ^ var7, 21);
        int var8 = var7 ^ 300172838;
        if ((var8 ^ var7) != 300172838) {
            int var10000 = (-1769100890 ^ var7) + 1577076593;
        }

        var0.method_18800(var1, var3, var5);
    }

    private static double id_9010(double var0) {
        int var2 = -466360882;
        var2 = Integer.rotateLeft(var2 * -193941943, 8) ^ 1464708014;
        var2 = Integer.rotateRight((int)Double.doubleToLongBits(var0) ^ var2, 9);
        int var3 = var2 ^ 988620120;
        if ((var3 ^ var2) != 988620120) {
            int var10000 = (-555827050 ^ var2) - 1912495765;
        }

        return Math.toRadians(var0);
    }

    public static class_2248 id_9003(class_2338 var0, class_1937 var1) {
        return var1.method_8320(var0).method_26204();
    }

    public static float id_9016(class_1657 var0) {
        int var6 = 433735067;
        var6 = Integer.rotateLeft(var6 * 352334375, 8) ^ 411372102;
        var6 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var6;
        int var7 = var6 ^ 850098358;
        if ((var7 ^ var6) != 850098358) {
            int var10000 = (728841517 ^ var6) - -102079131;
        }

        if (!id_9002()) {
            Cls_834.id_0022();
            throw null;
        }

        if (var0 == null) {
            return 0.0F;
        }

        if (!Cls_238.id_4893()) {
            return var0.method_6032() + id_9017(var0);
        }

        class_266 var1 = id_8884(var0).method_1189(class_8646.field_45158);
        if (var1 != null) {
            class_9013 var2 = id_9018(id_9019(var0), var0, var1);
            String var3 = id_9020(class_9013.method_55398(var2, var1.method_55380(class_9025.field_47566)));
            String var4 = var3.replaceAll("[^0-9.]", "");

            try {
                return Float.parseFloat(var4);
            } catch (NumberFormatException var8) {
            }
        }

        return TargetEspModule(var0);
    }

    public static boolean id_9005() {
        try {
            int var0 = -1171674941;
            var0 = Integer.rotateLeft(var0 * 1618752273, 27) ^ 141357254;
            int var1 = var0 ^ -1578976299;
            if ((var1 ^ var0) != -1578976299) {
                int var10000 = (466293526 ^ var0) - -1618656240;
            }

            if ((299 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var2) {
            throw null;
        }

        if (Cls_168()) {
            throw null;
        } else {
            return mc.field_1724 != null && mc.field_1687 != null;
        }
    }

    private static float id_9017(class_1657 var0) {
        int var1 = 2078059672;
        var1 = Integer.rotateLeft(var1 * -338282487, 26) ^ -1489668300;
        int var2 = var1 ^ 1743219710;
        if ((var2 ^ var1) != 1743219710) {
            int var10000 = (473679718 ^ var1) + 592443823;
        }

        return var0.method_6067();
    }

    private static String[] id_5156(String var0) {
        int var5 = 218045108;
        var5 = Integer.rotateLeft(var5 * -930295341, 15) ^ 1411206088;
        var5 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var5;
        int var6 = var5 ^ -354059010;
        if ((var6 ^ var5) != -354059010) {
            int var10000 = (-434477494 ^ var5) - -553771445;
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

    private static class_269 id_9019(class_1657 var0) {
        int var1 = 1493486561;
        var1 = Integer.rotateLeft(var1 * -2120350155, 13) ^ -71299783;
        int var2 = var1 ^ -1250746519;
        if ((var2 ^ var1) != -1250746519) {
            int var10000 = (-327691128 ^ var1) - -1720316256;
        }

        return var0.method_7327();
    }

    private static float TargetEspModule(class_1657 var0) {
        int var1 = 1264797243;
        var1 = Integer.rotateLeft(var1 * 373130601, 4) ^ -1380582299;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -1125002369;
        if ((var2 ^ var1) != -1125002369) {
            int var10000 = (-141388476 ^ var1) + 2106301917;
        }

        return var0.method_6063();
    }

    private static String[] fiigi865(String var0) {
        return var0.split("\u0005\u001b", -1);
    }

    private static String id_9020(class_5250 var0) {
        int var1 = 708658024;
        var1 = Integer.rotateLeft(var1 * -162940265, 21) ^ 1644025245;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -1088481887;
        if ((var2 ^ var1) != -1088481887) {
            int var10000 = (-1792911671 ^ var1) + 1545175996;
        }

        return var0.getString();
    }

    private static double id_8575(double var0) {
        int var2 = -1168673958;
        var2 = Integer.rotateLeft(var2 * -1738033571, 4) ^ 829879873;
        var2 = (int)Double.doubleToLongBits(var0) ^ var2;
        int var3 = var2 ^ -1081840177;
        if ((var3 ^ var2) != -1081840177) {
            int var10000 = (97722005 ^ var2) + -307838582;
        }

        return Math.sin(var0);
    }

    private static class_9013 id_9018(class_269 var0, class_9015 var1, class_266 var2) {
        int var3 = -544559991;
        var3 = Integer.rotateLeft(var3 * 785742279, 23) ^ -1603274663;
        var3 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var3, 19);
        var3 = Integer.rotateLeft((var2 != null ? System.identityHashCode(var2) : 0) ^ var3, 3);
        int var4 = var3 ^ 1918487769;
        if ((var4 ^ var3) != 1918487769) {
            int var10000 = (-1378656176 ^ var3) - 460026728;
        }

        return var0.method_55430(var1, var2);
    }

    private static boolean id_9001(class_1799 var0) {
        int var1 = 1426906596;
        var1 = Integer.rotateLeft(var1 * -949149947, 27) ^ -224355367;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 1324946700;
        if ((var2 ^ var1) != 1324946700) {
            int var10000 = (469092584 ^ var1) - -1252483724;
        }

        return var0.method_7960();
    }
}
