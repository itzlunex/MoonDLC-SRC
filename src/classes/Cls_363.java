package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import net.minecraft.class_1923;
import net.minecraft.class_2338;

public class Cls_363 {
    private static final Map<Object, Object> id_6365 = new java.util.concurrent.ConcurrentHashMap<>();
    private static final Map<Long, Cls_404> id_6366 = new java.util.concurrent.ConcurrentHashMap<>();
    private static final int id_6367 = -298959036;
    private static final int id_2549 = 1911912310;
    private static final int dt6z38heaqvy = -1102789281;
    private static final int kh24at4lheq = 1479163106;



    private static AnimationModule id_6164() {
        int var0 = -993804716;
        var0 = Integer.rotateLeft(var0 * -1146671543, 3) ^ 265770963;
        int var1 = var0 ^ 11721317;
        if ((var1 ^ var0) != 11721317) {
            int var10000 = (-999201743 ^ var0) - 1134059071;
        }

        return AnimationModule.id_3934();
    }

    private static String[] k612eke56ux(String var0) {
        return var0.split("\u0001\u001b", -1);
    }

    public static Float id_6368(int var0, int var1, int var2) {
        int var7 = -604325221;
        var7 = Integer.rotateLeft(var7 * 997444113, 26) ^ 935220204;
        var7 = Integer.rotateLeft(var0 ^ var7, 19);
        var7 = var1 ^ var7;
        int var8 = var7 ^ -451878463;
        if ((var8 ^ var7) != -451878463) {
            int var10000 = (1055546202 ^ var7) - 591262572;
        }

        AnimationModule var3 = AnimationModule.id_3934();
        if (var3 != null && var3.id_0007() && var3.id_3935()) {
            Long var4 = id_4255(var0 >> 4, var2 >> 4);
            if (var4 == null) {
                return null;
            }

            long var5 = class_2338.method_10064(var0, var1, var2);
            return id_6369(var5, var4, var1, var3);
        } else {
            id_6370();
            return null;
        }
    }

    public static void id_0174(class_1923 var0, float var1) {
        int var3 = -759633988;
        var3 = Integer.rotateLeft(var3 * 371290819, 19) ^ 996630612;
        var3 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var3;
        int var4 = var3 ^ 745505804;
        if ((var4 ^ var3) != 745505804) {
            int var10000 = (-19438672 ^ var3) + -910807833;
        }

        AnimationModule var2 = AnimationModule.id_3934();
        if (var2 != null && var2.id_0007() && id_1902(var2)) {
            id_6365.put(Cls_139(var0.method_8324()), System.currentTimeMillis());
        }
    }

    private static Long id_4255(int var0, int var1) {
        int var12 = 661441643;
        var12 = Integer.rotateLeft(var12 * -229954177, 22) ^ -694708885;
        var12 = Integer.rotateRight(var1 ^ var12, 11);
        int var13 = var12 ^ -420103484;
        if ((var13 ^ var12) != -420103484) {
            int var10000 = (-1046907217 ^ var12) - 1092325094;
        }

        Long var2 = null;
        long var3 = id_5781();

        for (Entry var6 : id_6365.entrySet()) {
            long var7 = id_6371((Long)var6.getKey());
            int var9 = (int)var7;
            int var10 = (int)(var7 >> Integer.rotateLeft(-554627838 ^ -555676414, 17));
            Long var11 = (Long)var6.getValue();
            if (var3 - var11 > (4850414170339850800L ^ 4850414170339848584L)) {
                id_6365.remove(var7, var11);
            } else if (var9 >= var0
                && var9 < var0 + Integer.rotateLeft(1401675897 ^ 1938546809, 6)
                && var10 >= var1
                && var10 < var1 + Integer.rotateLeft(-1448224132 ^ 699259516, 4)
                && (var2 == null || var11 > id_4553(var2))) {
                var2 = var11;
            }
        }

        return var2;
    }

    private static void id_6372(AtomicLong var0, long var1) {
        int var3 = Cls_122.id_2606(-1547784952);
        var3 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var3;
        int var4 = var3 ^ -1852610420;
        if ((var4 ^ var3) != -1852610420) {
            int var10000 = Integer.rotateLeft(841860484 ^ var3, 9) - 401115703;
        }

        var0.set(var1);
    }

    private static void id_1655() {
        int var2 = 0;
        int var0 = -1318324969;
        var0 = Integer.rotateLeft(var0 * -328125567, 3) ^ 1909696992;
        int var1 = 692461874 * 458530243 + -1539171183 ^ var0;

        while (true) {
            switch (((var1 ^ var0) - -1539171183) * -909690133) {
                case -1911069425:
                    int var52 = (Integer.rotateLeft(-638495115 ^ var0, 14) - 1754732390) * -638495115;
                    var52 = (int)(1964686851253267279L ^ var0 ^ 999943265735777110L);
                    var1 = 1972148100 * 458530243 + -1539171183 ^ var0;
                    var52 = (Integer.rotateRight(814861522 ^ var0, 9) + -435852119) * 814861523;
                    var1 = 692461874 * 458530243 + -1539171183 ^ var0;
                    var2 -= 2;
                    break;
                case -1089736393:
                    int var49 = (Integer.rotateLeft(1321238805 ^ var0, 12) - -1918025530) * 1321238805;
                    var49 = (int)(-8326540911541163185L ^ var0 ^ -6692204897813088971L);
                    var1 = Integer.reverse(Integer.reverse(-758123067 * 458530243 + -1539171183 ^ var0));
                    var49 = Integer.rotateRight(1055838279 ^ var0, 10) - -1555507244;

                    try {
                        var2 += 2;
                        var1 = (692461874 * 458530243 + -1539171183 ^ var0) + 756150463 - 756150463;
                    } catch (UnsupportedOperationException var5) {
                        var1 = Integer.reverse(Integer.reverse(692461874 * 458530243 + -1539171183 ^ var0));
                    }
                    break;
                case -1087783397:
                    int var46 = Integer.rotateLeft(488812589 ^ var0, 6) - -1953434450;
                    var46 = (int)(-2337335151868712113L ^ var0 ^ -4516966277793180943L);
                    var1 = -1643111612 * 458530243 + -1539171183 ^ var0 ^ 1326448506 ^ 1326448506;
                    var46 = Integer.rotateLeft(-1465244820 ^ var0, 8) - 1895295311;

                    try {
                        if ((6719746344269545221L ^ var0 | 1L) == 0L) {
                            throw new UnsupportedOperationException();
                        }

                        var1 = (692461874 * 458530243 + -1539171183 ^ var0) + -2121456203 - -2121456203;
                    } catch (UnsupportedOperationException var4) {
                        var1 = 692461874 * 458530243 + -1539171183 ^ var0 ^ -1162056425 ^ -1162056425;
                    }

                    var2 -= 4;
                    break;
                case -545726969:
                    int var43 = (Integer.rotateRight(38050427 ^ var0, 3) + 1252807712) * 38050427;
                    var1 = (int)(1828156822 * 458530243 + -1539171183 ^ var0 ^ -3707814327283187172L ^ -3707814327283187172L);
                    var43 = (Integer.rotateRight(2004665590 ^ var0, 17) - 2088335621) * 2004665591;
                    var1 = -1517786027 * 458530243 + -1539171183 ^ var0;
                    var43 = (Integer.rotateRight(909249875 ^ var0, 9) + -1804780472) * 909249875;
                    var1 = (int)(692461874 * 458530243 + -1539171183 ^ var0 ^ 1947636941439386295L ^ 1947636941439386295L);
                    var2 += 3;
                    break;
                case -296486579:
                    int var42 = Integer.rotateLeft(-629943360 ^ var0, 14) + 2019836795;
                    id_6365.clear();
                    id_6366.clear();
                    return;
                case -230688945:
                    int var39 = (Integer.rotateLeft(-1602077096 ^ var0, 7) + 1948462051) * -1602077095;
                    var1 = -1866949794 * 458530243 + -1539171183 ^ var0 ^ 923811679 ^ 923811679;
                    var39 = Integer.rotateRight(269557415 ^ var0, 5) - -160410252;
                    var1 = -668582335 * 458530243 + -1539171183 ^ var0;
                    var39 = (Integer.rotateLeft(91761972 ^ var0, 3) - -1377101689) * 91761973;
                    var1 = (int)(692461874 * 458530243 + -1539171183 ^ var0 ^ 604677981675573500L ^ 604677981675573500L);
                    var2 -= 4;
                    break;
                case 127842388:
                    int var38 = Integer.rotateRight(-1871531549 ^ var0, 5) + -2109658696;
                    Cls_834.id_0022();

                    try {
                        var1 = Integer.reverse(Integer.reverse(-296486579 * 458530243 + -1539171183 ^ var0));
                    } catch (NoSuchElementException var9) {
                        var1 = -296486579 * 458530243 + -1539171183 ^ var0;
                    }

                    var2--;
                    break;
                case 685392493:
                    int var36 = (Integer.rotateRight(-1506052302 ^ var0, 7) + 630263369) * -1506052301;
                    var1 = (237436410 * 458530243 + -1539171183 ^ var0) + -575654087 - -575654087;
                    var36 = Integer.rotateRight(-1844817593 ^ var0, 5) - -1281526060;

                    try {
                        if ((8616817436227452991L ^ var0 | 1L) == 0L) {
                            throw new IllegalArgumentException();
                        }

                        var1 = Integer.reverse(Integer.reverse(692461874 * 458530243 + -1539171183 ^ var0));
                    } catch (IllegalArgumentException var8) {
                        var1 = Integer.reverse(Integer.reverse(692461874 * 458530243 + -1539171183 ^ var0));
                    }

                    var2 += 4;
                    break;
                case 692461874:
                    int var35 = Integer.rotateRight(-1701808798 ^ var0, 6) + -1143220711;
                    if (Cls_834.id_0021()) {
                        try {
                            var2 -= 3;
                            if ((108405066296392231L ^ var0 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var1 = -296486579 * 458530243 + -1539171183 ^ var0;
                        } catch (UnsupportedOperationException var11) {
                            var1 = -296486579 * 458530243 + -1539171183 ^ var0 ^ 1351509229 ^ 1351509229;
                        }

                        var2 -= 4;
                    } else {
                        try {
                            if ((6953368876734025009L ^ var0 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var1 = (int)(127842388 * 458530243 + -1539171183 ^ var0 ^ -4335651178063579739L ^ -4335651178063579739L);
                        } catch (ArithmeticException var10) {
                            var1 = 127842388 * 458530243 + -1539171183 ^ var0 ^ 2622706 ^ 2622706;
                        }
                    }
                    break;
                case 1658026461:
                    int var34 = Integer.rotateLeft(-1122199392 ^ var0, 10) + -355198309;

                    try {
                        var2 -= 5;
                        if ((4155508945465774117L ^ var0 | 1L) == 0L) {
                            throw new IllegalArgumentException();
                        }

                        var1 = (692461874 * 458530243 + -1539171183 ^ var0) + -381168553 - -381168553;
                    } catch (IllegalArgumentException var7) {
                        var1 = 692461874 * 458530243 + -1539171183 ^ var0 ^ -253981339 ^ -253981339;
                    }
                    break;
                case 1696983910:
                    int var32 = Integer.rotateRight(447252526 ^ var0, 6) - 1053170893;
                    var1 = Integer.reverse(Integer.reverse(202568879 * 458530243 + -1539171183 ^ var0));
                    var32 = (Integer.rotateRight(108249654 ^ var0, 3) - -865983547) * 108249655;

                    try {
                        var2 -= 2;
                        if ((1769114744602277669L ^ var0 | 1L) == 0L) {
                            throw new ArithmeticException();
                        }

                        var1 = (int)(692461874 * 458530243 + -1539171183 ^ var0 ^ -4695317505176106334L ^ -4695317505176106334L);
                    } catch (ArithmeticException var6) {
                        var1 = (int)(692461874 * 458530243 + -1539171183 ^ var0 ^ -5407268579068290818L ^ -5407268579068290818L);
                    }
                    break;
                case 1905330532:
                    int var30 = (Integer.rotateLeft(-298371015 ^ var0, 16) + -586322398) * -298371015;
                    var30 = (int)(3208135254163647311L ^ var0 ^ -3352785774117784358L);

                    try {
                        if ((-7293034113231735395L ^ var0 | 1L) == 0L) {
                            throw new NoSuchElementException();
                        }

                        var1 = 692461874 * 458530243 + -1539171183 ^ var0 ^ -287536628 ^ -287536628;
                    } catch (NoSuchElementException var3) {
                        var1 = (692461874 * 458530243 + -1539171183 ^ var0) + 130502150 - 130502150;
                    }

                    var2++;
                    break;
                case 2097337384:
                    int var26 = Integer.rotateLeft(-521334715 ^ var0, 15) - 1091737494;
                    var26 = (int)(2476907743350680399L ^ var0 ^ -9115141497338336914L);
                    var26 = (int)(-4056767483200466218L ^ var0 ^ 1414053617266729655L);
                    var1 = -1740881778 * 458530243 + -1539171183 ^ var0 ^ 49218501 ^ 49218501;
                    var26 = (int)(-5874128871070265960L ^ var0 ^ 3505165317021561124L);
                    var1 = 692461874 * 458530243 + -1539171183 ^ var0;
                    var2 -= 2;
                    break;
                case 2129067473:
                    int var24 = Integer.rotateRight(1751283746 ^ var0, 16) + -1471534247;
                    var1 = (int)(697875245 * 458530243 + -1539171183 ^ var0 ^ 8931098436522901840L ^ 8931098436522901840L);
                    var24 = Integer.rotateRight(-1959853201 ^ var0, 4) - -552662612;
                    var1 = 692461874 * 458530243 + -1539171183 ^ var0;
                    var2 -= 2;
                    break;
                default:
                    int var10000 = (Integer.rotateRight(610811642 ^ var0, 7) + 1828536193) * 610811643;
                    var1 = (692461874 * 458530243 + -1539171183 ^ var0) + -197795300 - -197795300;
            }
        }
    }

    private static boolean id_6373(AnimationModule var0) {
        int var1 = Cls_122.id_2606(997267325);
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 25);
        int var2 = var1 ^ 65866798;
        if ((var2 ^ var1) != 65866798) {
            int var10000 = (Integer.rotateRight(949754707 ^ var1, 10) + -549130680) * 949754707;
        }

        return var0.id_0007();
    }

    public static Float Cls_819(class_1923 var0) {
        int var1 = Cls_122.id_2606(-1129383499);
        int var2 = var1 ^ 127693924;
        if ((var2 ^ var1) != 127693924) {
            int var10000 = (Integer.rotateLeft(-1154314799 ^ var1, 10) + -1350775926) * -1154314799;
            var10000 = (int)(8755037172795763535L ^ var1 ^ -4996599638108053807L);
        }

        return null;
    }

    private static String[] id_6374(String var0) {
        int var1 = -107662960;
        var1 = Integer.rotateLeft(var1 * -763310477, 26) ^ -423798969;
        int var2 = var1 ^ -1099261838;
        if ((var2 ^ var1) != -1099261838) {
            int var10000 = (1206888930 ^ var1) - -1348932121;
        }

        return var0.split("\b\u0017", -1);
    }

    private static Cls_404 id_6375(long var0, Long var2) {
        int var3 = -560744164;
        var3 = Integer.rotateLeft(var3 * -1745470967, 14) ^ -513401374;
        int var4 = var3 ^ -143167352;
        if ((var4 ^ var3) != -143167352) {
            int var10000 = (702859668 ^ var3) + -1807229101;
        }

        return new Cls_404(var0);
    }

    private static void id_6370() {
        int var0 = Cls_122.id_2606(-1797867787);
        int var1 = var0 ^ -1896959749;
        if ((var1 ^ var0) != -1896959749) {
            int var10000 = Integer.rotateRight(439879182 ^ var0, 6) - 824597229;
        }

        id_1655();
    }

    private static Float id_6261(float var0) {
        int var1 = -1420732297;
        var1 = Integer.rotateLeft(var1 * -486842165, 14) ^ 2140256255;
        var1 = Integer.rotateRight(Float.floatToIntBits(var0) ^ var1, 5);
        int var2 = var1 ^ 980246538;
        if ((var2 ^ var1) != 980246538) {
            int var10000 = (-1858324355 ^ var1) + -1076615584;
        }

        return var0;
    }

    private static double id_6376(AnimationModule var0, double var1) {
        int var3 = -641205085;
        var3 = Integer.rotateLeft(var3 * -1314462209, 4) ^ 1334204149;
        var3 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var3;
        int var4 = var3 ^ -1380428353;
        if ((var4 ^ var3) != -1380428353) {
            int var10000 = (1954523420 ^ var3) + -1848449323;
        }

        return var0.id_3906(var1);
    }

    private static long id_4553(Long var0) {
        int var1 = -943349883;
        var1 = Integer.rotateLeft(var1 * 661522569, 28) ^ 773229491;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 339500802;
        if ((var2 ^ var1) != 339500802) {
            int var10000 = (-738606969 ^ var1) + -1991632059;
        }

        return var0;
    }

    private static Float id_6369(long var0, long var2, int var4, AnimationModule var5) {
        int var17 = 1607985778;
        var17 = Integer.rotateLeft(var17 * 1085616401, 8) ^ 1618579330;
        var17 = (int)var2 ^ var17;
        var17 = var4 ^ var17;
        int var18 = var17 ^ 956572188;
        if ((var18 ^ var17) != 956572188) {
            int var10000 = (1725155438 ^ var17) - -749065414;
        }

        Cls_404 var6 = id_6366.computeIfAbsent(id_6377(var0), k -> Cls_363.id_6375(var0, k));
        if (var6.id_6378 != var2) {
            var6.id_6378 = var2;
            var6.id_6379.set(-5281449235448087453L ^ 5281449235448087452L);
            var6.id_6380 = false;
        }

        if (var6.id_6380) {
            return null;
        }

        long var7 = var6.id_6379.get();
        if (var7 == (8749150073314084746L ^ -8749150073314084747L)) {
            var7 = System.currentTimeMillis();
            id_6372(var6.id_6379, var7);
        }

        long var9 = Math.max(1L, var5.id_3937());
        long var11 = System.currentTimeMillis() - var7;
        if (var11 > var9) {
            var6.id_6380 = true;
            return null;
        } else {
            double var13 = (double)var11 / var9;
            double var15 = id_6376(var5, var13);
            return id_6261((float)(-var4 + var4 * var15));
        }
    }

    private static CallSite mzxr81he(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ dt6z38heaqvy ^ var1.hashCode() ^ var5 + kh24at4lheq + var8 * 114279255) + dt6z38heaqvy) ^ kh24at4lheq
                );
            }

            String[] var9 = k612eke56ux(new String(var7));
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

    public static Float id_6381(class_2338 var0) {
        int var5 = 1062429777;
        var5 = Integer.rotateLeft(var5 * -177052751, 12) ^ 738797827;
        int var6 = var5 ^ -795789062;
        if ((var6 ^ var5) != -795789062) {
            int var10000 = (-272474965 ^ var5) - 973091720;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        AnimationModule var1 = id_6164();
        if (var1 != null && id_6373(var1) && var1.id_3935()) {
            long var2 = new class_1923(var0.method_10263() >> 4, id_6382(var0) >> 4).method_8324();
            Long var4 = (Long)id_6365.get(var2);
            return var4 == null ? null : id_6369(id_6383(var0), var4, var0.method_10264(), var1);
        } else {
            id_6384();
            return null;
        }
    }

    private static CallSite id_6385(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 1091236221;
            var15 = Integer.rotateLeft(var15 * -2089028315, 18) ^ 830536127;
            var15 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var15;
            var15 = var4 ^ var15;
            int var16 = var15 ^ 961407554;
            if ((var16 ^ var15) != 961407554) {
                int var10000 = (2017925951 ^ var15) + -1159462360;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ id_6367 ^ var1.hashCode()) + var5 + id_2549 + var8 ^ id_6367, 5) + id_2549);
            }

            String[] var9 = id_6374(new String(var7));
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

    private static void id_6384() {
        int var0 = -1924243668;
        var0 = Integer.rotateLeft(var0 * -737610049, 20) ^ -1656273689;
        int var1 = var0 ^ 568169037;
        if ((var1 ^ var0) != 568169037) {
            int var10000 = (-1399599775 ^ var0) + -1620478012;
        }

        id_1655();
    }

    private static long id_5781() {
        int var0 = 558751412;
        var0 = Integer.rotateLeft(var0 * -525345929, 24) ^ 32634544;
        int var1 = var0 ^ 1425250558;
        if ((var1 ^ var0) != 1425250558) {
            int var10000 = (1975404106 ^ var0) + 1476987990;
        }

        return System.currentTimeMillis();
    }

    private static int id_6382(class_2338 var0) {
        int var1 = -1020849782;
        var1 = Integer.rotateLeft(var1 * 1832981191, 15) ^ -1165263008;
        int var2 = var1 ^ -853778618;
        if ((var2 ^ var1) != -853778618) {
            int var10000 = (238767820 ^ var1) - -2039243012;
        }

        return var0.method_10260();
    }

    private static Long id_6377(long var0) {
        int var2 = 1584604436;
        var2 = Integer.rotateLeft(var2 * -1374908089, 26) ^ -397350950;
        var2 = Integer.rotateRight((int)var0 ^ var2, 7);
        int var3 = var2 ^ 1061393284;
        if ((var3 ^ var2) != 1061393284) {
            int var10000 = (1630582416 ^ var2) - 631959524;
        }

        return var0;
    }

    private static long id_6383(class_2338 var0) {
        int var1 = Cls_122.id_2606(-900254332);
        int var2 = var1 ^ -1657593944;
        if ((var2 ^ var1) != -1657593944) {
            int var10000 = Integer.rotateLeft(1466182188 ^ var1, 13) - -1719747953;
        }

        return var0.method_10063();
    }

    private static boolean id_1902(AnimationModule var0) {
        int var1 = -1266597310;
        var1 = Integer.rotateLeft(var1 * 1818269673, 26) ^ 1201411648;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 1525878627;
        if ((var2 ^ var1) != 1525878627) {
            int var10000 = (-294499039 ^ var1) + -448287799;
        }

        return var0.id_3935();
    }

    private static long id_6371(Long var0) {
        int var1 = -248669825;
        var1 = Integer.rotateLeft(var1 * -1081709277, 6) ^ -940048817;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 790581285;
        if ((var2 ^ var1) != 790581285) {
            int var10000 = (-567096998 ^ var1) - 282110351;
        }

        return var0;
    }

    private static Long Cls_139(long var0) {
        int var2 = Cls_122.id_2606(-2132753841);
        var2 = Integer.rotateRight((int)var0 ^ var2, 13);
        int var3 = var2 ^ 1754536;
        if ((var3 ^ var2) != 1754536) {
            int var10000 = Integer.rotateRight(-2131097625 ^ var2, 3) - -1566272460;
        }

        return var0;
    }
}
