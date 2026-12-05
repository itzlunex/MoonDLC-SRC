package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Predicate;
import net.minecraft.class_1297;
import net.minecraft.class_1937;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_239;
import net.minecraft.class_243;
import net.minecraft.class_2533;
import net.minecraft.class_2561;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_337;
import net.minecraft.class_345;
import net.minecraft.class_3532;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_638;
import net.minecraft.class_746;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;

public final class Cls_478 implements Cls_412 {
    private static final int id_6337 = 65536;
    private static final double id_5050 = 6.283185307179586;
    private static double[] id_8234 = new double[65536];
    static {
        for (int i = 0; i < 65536; i++) {
            id_8234[i] = Math.sin(i * 6.283185307179586 / 65536.0);
        }
    }
    private static final int id_3594 = -1244664419;
    private static final int id_8235 = -353673032;
    private static final int id_4321 = -2662300;
    private static final int id_2398 = -398784932;
    private static final int b8ml6uv = 1667903937;
    private static final int srk34wak3d33 = 967912579;

    private Cls_478() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }



    public static int id_4952(String var0, String var1) {
        int var11 = -1793382242;
        var11 = Integer.rotateLeft(var11 * 809669093, 20) ^ 534132020;
        var11 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var11;
        var11 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var11;
        int var12 = var11 ^ -747573195;
        if ((var12 ^ var11) != -747573195) {
            int var10000 = (1181472939 ^ var11) - 1724798573;
        }

        int var2 = id_2844(var0);
        int var3 = var1.length();
        int[] var4 = new int[var3 + 1];
        int var5 = 0;

        while (var5 <= var3) {
            var4[var5] = var5++;
        }

        for (int var6 = 1; var6 <= var2; var6++) {
            int var7 = var4[0];
            var4[0] = var6;

            for (int var8 = 1; var8 <= var3; var8++) {
                int var9 = var4[var8];
                int var10 = var0.charAt(var6 - 1) == var1.charAt(var8 - 1) ? 0 : 1;
                var4[var8] = Math.min(Math.min(var4[var8] + 1, var4[var8 - 1] + 1), var7 + var10);
                var7 = var9;
            }
        }

        return var4[var3];
    }

    private static class_243 id_8236(class_238 var0) {
        int var1 = -1900798320;
        var1 = Integer.rotateLeft(var1 * 805757993, 26) ^ -252944076;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 28);
        int var2 = var1 ^ 575001428;
        if ((var2 ^ var1) != 575001428) {
            int var10000 = (-1393439292 ^ var1) - 657617160;
        }

        return var0.method_1005();
    }

    public static class_239 id_8237(double var0, float var2, float var3, class_1297 var4) {
        class_243 var5 = mc.field_1724.method_5836(1.0F);
        class_243 var6 = id_8238(var3, var2);
        class_243 var7 = var5.method_1031(var6.field_1352 * var0, var6.field_1351 * var0, var6.field_1350 * var0);
        return mc.field_1687.method_17742(new class_3959(var5, var7, class_3960.field_17559, class_242.field_1348, var4));
    }

    private static class_2680 id_5379(class_638 var0, class_2338 var1) {
        int var2 = -1058764430;
        var2 = Integer.rotateLeft(var2 * -1896326053, 9) ^ -84380091;
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        int var3 = var2 ^ -778729448;
        if ((var3 ^ var2) != -778729448) {
            int var10000 = (292618602 ^ var2) + -1840307542;
        }

        return var0.method_8320(var1);
    }

    public static boolean id_8239(class_1297 var0, class_243 var1, class_243 var2, class_238 var3, Predicate var4, double var5, class_1297 var7) {
        int var18 = -180225464;
        var18 = Integer.rotateLeft(var18 * -357644797, 27) ^ 1708888374;
        var18 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var18, 20);
        var18 = Integer.rotateLeft((var2 != null ? System.identityHashCode(var2) : 0) ^ var18, 7);
        int var19 = var18 ^ -940634503;
        if ((var19 ^ var18) != -940634503) {
            int var10000 = (850326577 ^ var18) + -1482117285;
        }

        if (!Cls_834.id_0021()) {
            Cls_607();
            throw null;
        }

        class_1937 var8 = var0.method_37908();
        double var9 = var5;

        for (class_1297 var12 : var8.method_8333(var0, var3, (java.util.function.Predicate<class_1297>)var4)) {
            class_238 var13 = var12.method_5829().method_1014(id_8240(var12));
            Optional var14 = id_7684(var13, var1, var2);
            if (var13.method_1006(var1)) {
                if (var9 >= 0.0) {
                    if (var12 == var7) {
                        return true;
                    }

                    var9 = 0.0;
                }
            } else if (var14.isPresent()) {
                class_243 var15 = (class_243)var14.get();
                double var16 = var1.method_1025(var15);
                if (var12.method_5668() == id_7581(var0)) {
                    if (var9 == 0.0 && var12 == var7) {
                        return true;
                    }
                } else {
                    if (var12 == var7) {
                        return true;
                    }

                    var9 = var16;
                }
            }
        }

        return false;
    }

    private static float id_7419(float var0) {
        int var1 = -1106176160;
        var1 = Integer.rotateLeft(var1 * 484048341, 16) ^ 205326350;
        int var2 = var1 ^ 1316901057;
        if ((var2 ^ var1) != 1316901057) {
            int var10000 = (-261142623 ^ var1) + -573475362;
        }

        return class_3532.method_15362(var0);
    }

    private static int TimerModule(int var0) {
        int var1 = -723820732;
        var1 = Integer.rotateLeft(var1 * -898757323, 25) ^ -235343518;
        int var2 = var1 ^ -287262676;
        if ((var2 ^ var1) != -287262676) {
            int var10000 = (977004392 ^ var1) - 716620344;
        }

        return Integer.reverse(var0);
    }

    public static double id_0256(double var0) {
        try {
            int var3 = -383252713;
            var3 = Integer.rotateLeft(var3 * 201782353, 16) ^ -1182490492;
            var3 = Integer.rotateRight((int)Double.doubleToLongBits(var0) ^ var3, 19);
            int var4 = var3 ^ 363385407;
            if ((var4 ^ var3) != 363385407) {
                int var10000 = (-58665688 ^ var3) - 276753620;
            }

            if ((982 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var5) {
            throw null;
        }

        if (!Cls_834.id_0021()) {
            id_8241();
            throw null;
        } else {
            int var2 = (int)(var0 * Double.longBitsToDouble(7991662580766464237L ^ 3327115549499199598L)) & -323365452 + 323430987;
            return id_8234[var2];
        }
    }

    public static double id_8242(double var0) {
        int var3 = 1999717078;
        var3 = Integer.rotateLeft(var3 * 240676265, 8) ^ 735449479;
        int var4 = var3 ^ 459612348;
        if ((var4 ^ var3) != 459612348) {
            int var10000 = (1817469546 ^ var3) - -909080596;
        }

        int var2 = (int)(var0 * Double.longBitsToDouble(-8154423466914965964L ^ -3597826071583170889L) + id_8243(-6363192743202681583L ^ -1774024722912146159L))
            & -2037761697 + 2037827232;
        return id_8234[var2];
    }

    private static boolean id_4937() {
        int var0 = -779691500;
        var0 = Integer.rotateLeft(var0 * 773552525, 28) ^ -338926936;
        int var1 = var0 ^ 1981424074;
        if ((var1 ^ var0) != 1981424074) {
            int var10000 = (-1482884130 ^ var0) - 1033250511;
        }

        return Cls_834.id_0021();
    }

    private static Optional id_7684(class_238 var0, class_243 var1, class_243 var2) {
        int var3 = -2080222555;
        var3 = Integer.rotateLeft(var3 * -1507117407, 4) ^ -1108841722;
        var3 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var3, 29);
        var3 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var3;
        int var4 = var3 ^ -1403187009;
        if ((var4 ^ var3) != -1403187009) {
            int var10000 = (677331482 ^ var3) - -42576633;
        }

        return var0.method_992(var1, var2);
    }

    public static float Cls_010(float var0, float var1) {
        try {
            int var3 = 299103669;
            var3 = Integer.rotateLeft(var3 * -1456443169, 24) ^ 382746369;
            var3 = Integer.rotateLeft(Float.floatToIntBits(var0) ^ var3, 4);
            int var4 = var3 ^ 1076655002;
            if ((var4 ^ var3) != 1076655002) {
                int var10000 = (1375700527 ^ var3) + -1127012419;
            }

            if ((432 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var5) {
            throw null;
        }

        float var2 = (var0 - var1) % Float.intBitsToFloat(id_8244(-1792314348 ^ -1861209068, 4));
        if (var2 < id_1057(-6977560 - 1013024744)) {
            var2 += id_5991(622658927 - -513211025);
        } else if (var2 > Float.intBitsToFloat(748430543 + 379050801)) {
            var2 -= Float.intBitsToFloat(Integer.reverse(-69532514) ^ 982834143);
        }

        return var2;
    }

    private static class_243 id_2511(class_243 var0, class_243 var1) {
        int var2 = -778789576;
        var2 = Integer.rotateLeft(var2 * 1086389305, 10) ^ -879833431;
        var2 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 13);
        int var3 = var2 ^ -92459876;
        if ((var3 ^ var2) != -92459876) {
            int var10000 = (736735652 ^ var2) - -345486793;
        }

        return var0.method_1019(var1);
    }

    public static float id_0264(double var0, double var2) {
        float var4 = 0.0F;
        int var7 = 0;
        int var5 = -2051940947;
        var5 = Integer.rotateLeft(var5 * -833036981, 27) ^ 43650181;
        int var6 = (int)((var5 ^ 1642891928 ^ 740114717) + 740114717 ^ -832169574116689886L ^ -832169574116689886L);

        while (true) {
            var7 = var6 - 740114717 ^ 740114717 ^ var5;
            if (var7 > 167272494) {
                if (var7 > 1523127246) {
                    if (var7 > 1995012068) {
                        if (var7 == 2049669664) {
                            int var33 = (Integer.rotateRight(-83418818 ^ var5, 18) - 1782228413) * -83418817;
                            var6 = (int)((var5 ^ 1642891928 ^ 740114717) + 740114717 ^ -8639891767550005534L ^ -8639891767550005534L);
                            var33 = Integer.rotateLeft(-359587219 ^ var5, 16) - 1810942574;
                            var33 = (int)(2892309661595528015L ^ var5 ^ -1886864095408685674L);
                            continue;
                        }

                        if (var7 == 2100335804) {
                            int var10000 = (Integer.rotateRight(1410093298 ^ var5, 13) + 836463753) * 1410093299;
                            var6 = Integer.reverse(Integer.reverse((var5 ^ 2144467449 ^ 740114717) + 740114717));
                            var10000 = (Integer.rotateRight(-947843850 ^ var5, 11) - 754856197) * -947843849;
                            var6 = (var5 ^ 1642891928 ^ 740114717) + 740114717 + -7399347 - -7399347;
                            var7 += 2;
                            continue;
                        }
                    } else {
                        if (var7 == 1642891928) {
                            int var40 = (Integer.rotateRight(588219186 ^ var5, 7) + 1128170057) * 588219187;
                            if (id_4937()) {
                                try {
                                    var7 += 2;
                                    if ((-1187476304163868145L ^ var5 | 1L) == 0L) {
                                        throw new NoSuchElementException();
                                    }

                                    var6 = (var5 ^ 167272494 ^ 740114717) + 740114717 + 632617720 - 632617720;
                                } catch (NoSuchElementException var11) {
                                    var6 = Integer.reverse(Integer.reverse((var5 ^ 167272494 ^ 740114717) + 740114717));
                                }

                                var7++;
                            } else {
                                try {
                                    var6 = (int)((var5 ^ -1209754766 ^ 740114717) + 740114717 ^ -8382823891838775157L ^ -8382823891838775157L);
                                } catch (IllegalArgumentException var10) {
                                    var6 = (int)((var5 ^ -1209754766 ^ 740114717) + 740114717 ^ -2228630446130283888L ^ -2228630446130283888L);
                                }
                            }
                            continue;
                        }

                        if (var7 == 1995012068) {
                            int var36 = Integer.rotateLeft(492145540 ^ var5, 6) - -1850112969;
                            var6 = (int)((var5 ^ -1352358682 ^ 740114717) + 740114717 ^ 7244626375672160429L ^ 7244626375672160429L);
                            var36 = Integer.rotateLeft(-98729879 ^ var5, 18) + 1307585522;
                            var36 = (int)(4084534326028725071L ^ var5 ^ -6784528690174108529L);
                            var6 = Integer.reverse(Integer.reverse((var5 ^ -1914840322 ^ 740114717) + 740114717));
                            var36 = Integer.rotateRight(1791394382 ^ var5, 16) - -228104531;
                            var6 = (int)((var5 ^ 1642891928 ^ 740114717) + 740114717 ^ 2612723165539605794L ^ 2612723165539605794L);
                            var7 += 3;
                            continue;
                        }
                    }
                } else if (var7 > 1056608080) {
                    if (var7 == 1077125981) {
                        int var43 = (Integer.rotateRight(-1410666638 ^ var5, 8) + -707748343) * -1410666637;
                        var6 = (int)((var5 ^ 1642891928 ^ 740114717) + 740114717 ^ -6511991017472481021L ^ -6511991017472481021L);
                        var43 = (Integer.rotateLeft(-1428488323 ^ var5, 8) - -1260220578) * -1428488323;
                        var43 = (int)(7523352513510435663L ^ var5 ^ 6913169576473230593L);
                        var7 -= 3;
                        continue;
                    }

                    if (var7 == 1523127246) {
                        return var4;
                    }

                    int var41 = Integer.rotateLeft(1039993069 ^ var5, 10) - -2046708754;
                    var41 = (int)(-49637657926112433L ^ var5 ^ -5705916579418975410L);
                } else {
                    if (var7 == 991227975) {
                        int var50 = (Integer.rotateLeft(1406304221 ^ var5, 13) - 719002366) * 1406304221;
                        var50 = (int)(-7971140579774633137L ^ var5 ^ 6823097583925759760L);
                        var50 = (int)(2008215573709649487L ^ var5 ^ -4059447446756287892L);
                        var6 = (var5 ^ 2027947483 ^ 740114717) + 740114717;
                        var50 = (int)(7164502023561535547L ^ var5 ^ 2608702749345409803L);
                        var6 = (var5 ^ 1642891928 ^ 740114717) + 740114717 ^ -1655295508 ^ -1655295508;
                        var7 += 5;
                        continue;
                    }

                    if (var7 == 1056608080) {
                        int var46 = (Integer.rotateRight(2135975762 ^ var5, 18) + 1863983657) * 2135975763;
                        var6 = (int)((var5 ^ -1414556150 ^ 740114717) + 740114717 ^ -314456885659412275L ^ -314456885659412275L);
                        var46 = (Integer.rotateLeft(1251501840 ^ var5, 12) + 215095851) * 1251501841;
                        var6 = Integer.reverse(Integer.reverse((var5 ^ 1642891928 ^ 740114717) + 740114717));
                        var46 = (Integer.rotateLeft(306602865 ^ var5, 5) + 987998698) * 306602865;
                        var46 = (int)(-3389858892533666993L ^ var5 ^ 7487378528962874424L);
                        var7 += 3;
                        continue;
                    }
                }
            } else if (var7 > -1802844597) {
                if (var7 > -1209754766) {
                    if (var7 == -763666278) {
                        int var56 = Integer.rotateLeft(514611685 ^ var5, 6) - -1153662474;
                        var56 = (int)(-2585356628310824113L ^ var5 ^ 1351224036670576108L);
                        var6 = (var5 ^ -1678508448 ^ 740114717) + 740114717 ^ 559177985 ^ 559177985;
                        var56 = (Integer.rotateRight(1975391967 ^ var5, 17) - 1180853308) * 1975391967;
                        var6 = (int)((var5 ^ 1883355143 ^ 740114717) + 740114717 ^ 34526753916767127L ^ 34526753916767127L);
                        var56 = (Integer.rotateRight(1464799730 ^ var5, 13) + -1762604151) * 1464799731;
                        var6 = (var5 ^ 1642891928 ^ 740114717) + 740114717;
                        continue;
                    }

                    if (var7 == 167272494) {
                        int var55 = Integer.rotateRight(-242582782 ^ var5, 17) + 1143112825;
                        var4 = (float)(var0 + (var2 - var0) * Math.random());

                        try {
                            var7--;
                            var6 = (var5 ^ 1523127246 ^ 740114717) + 740114717 ^ 1150700184 ^ 1150700184;
                        } catch (IllegalArgumentException var9) {
                            var6 = (int)((var5 ^ 1523127246 ^ 740114717) + 740114717 ^ 6545874975941761328L ^ 6545874975941761328L);
                        }

                        var7++;
                        continue;
                    }

                    int var54 = Integer.rotateRight(-358898517 ^ var5, 16) + 1832292336;
                } else {
                    if (var7 == -1786715126) {
                        int var62 = Integer.rotateLeft(543249316 ^ var5, 7) - -265895913;
                        var62 = (int)(2595771109863295315L ^ var5 ^ -1345345329859271203L);
                        var6 = (var5 ^ 1642891928 ^ 740114717) + 740114717;
                        continue;
                    }

                    if (var7 == -1209754766) {
                        int var60 = Integer.rotateLeft(-1900170168 ^ var5, 4) + 1297511411;
                        Cls_834.id_0022();
                        var60 = (int)(-6802376437134331469L ^ var5 ^ -4024172364949295389L);
                        var6 = Integer.reverse(Integer.reverse((var5 ^ 167272494 ^ 740114717) + 740114717));
                        var7 -= 2;
                        continue;
                    }
                }
            } else {
                if (var7 == -2094430263) {
                    int var70 = (Integer.rotateLeft(533769488 ^ var5, 6) + -559770581) * 533769489;
                    var70 = (int)(-6647128434175426595L ^ var5 ^ -5575247888812021168L);
                    var6 = (var5 ^ 1642891928 ^ 740114717) + 740114717 + -845288783 - -845288783;
                    var7++;
                    continue;
                }

                if (var7 == -1995490827) {
                    int var67 = Integer.rotateRight(212650338 ^ var5, 4) + -1924529639;
                    var6 = Integer.reverse(Integer.reverse((var5 ^ -1570065645 ^ 740114717) + 740114717));
                    var67 = Integer.rotateLeft(-411927895 ^ var5, 15) + 188381618;
                    var67 = (int)(2720407907720293199L ^ var5 ^ 6077751845596030544L);
                    var6 = Integer.reverse(Integer.reverse((var5 ^ 1642891928 ^ 740114717) + 740114717));
                    continue;
                }

                int var64 = Integer.rotateRight(-1870778289 ^ var5, 5) - -2086307636;
                if (var7 == -1802844597) {
                    var64 = (Integer.rotateLeft(-1248631024 ^ var5, 9) + 20388395) * -1248631023;

                    try {
                        var7--;
                        if ((8757060880647693431L ^ var5 | 1L) == 0L) {
                            throw new UnsupportedOperationException();
                        }

                        var6 = (var5 ^ 1642891928 ^ 740114717) + 740114717 ^ 95417406 ^ 95417406;
                    } catch (UnsupportedOperationException var8) {
                        var6 = (var5 ^ 1642891928 ^ 740114717) + 740114717 ^ 1008004099 ^ 1008004099;
                    }

                    var7 += 4;
                    continue;
                }
            }

            int var65 = (Integer.rotateLeft(111084816 ^ var5, 3) + -778093525) * 111084817;
            var6 = (var5 ^ 1642891928 ^ 740114717) + 740114717 + 771184540 - 771184540;
        }
    }

    private static class_3965 id_7094(class_638 var0, class_3959 var1) {
        int var2 = id_8245.id_8246(-1624182813);
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        var2 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 29);
        int var3 = var2 ^ 1951247764;
        if ((var3 ^ var2) != 1951247764) {
            int var10000 = (Integer.rotateRight(-344112521 ^ var2, 16) - -2004309084) * -344112521;
        }

        return var0.method_17742(var1);
    }

    public static float id_3554(double var0, double var2, double var4) {
        int var8 = 0;
        int var6 = -455200071;
        var6 = Integer.rotateLeft(var6 * -1150755289, 10) ^ 616334199;
        var6 = Integer.rotateLeft((int)Double.doubleToLongBits(var0) ^ var6, 25);
        var6 = (int)Double.doubleToLongBits(var4) ^ var6;
        int var7 = Integer.reverse(Integer.reverse(var6 ^ -1207495182));

        while (true) {
            switch (var7 ^ var6) {
                case -1772574867:
                    int var56 = Integer.rotateLeft(1606756228 ^ var6, 14) - -1656920009;
                    var7 = var6 ^ -1815543910 ^ 163395165 ^ 163395165;
                    var56 = (Integer.rotateRight(710859903 ^ var6, 8) - 635064988) * 710859903;

                    try {
                        var8 -= 3;
                        var7 = Integer.reverse(Integer.reverse(var6 ^ -1207495182));
                    } catch (NoSuchElementException var12) {
                        var7 = (var6 ^ -1207495182) + -278211510 - -278211510;
                    }
                    break;
                case -1207495182:
                    int var53 = Integer.rotateLeft(1003525637 ^ var6, 10) - 1117768150;
                    var53 = (int)(-476756796710261937L ^ var6 ^ -8286479165902266603L);
                    if (!id_8247()) {
                        var7 = Integer.reverse(Integer.reverse(var6 ^ 221864812));
                        var8 -= 2;
                    } else {
                        var53 = (int)(2452956295876991612L ^ var6 ^ -5696281468257441340L);
                        var7 = (var6 ^ 276313007) + 802418259 - 802418259;
                        var8 += 5;
                    }
                    break;
                case -287035911:
                    int var49 = Integer.rotateRight(988119330 ^ var6, 10) + 640172633;
                    var7 = var6 ^ -1826876552;
                    var49 = Integer.rotateRight(-378201562 ^ var6, 16) - 1233897941;
                    var49 = (int)(660074935873195254L ^ var6 ^ -2296669734800998525L);
                    var7 = var6 ^ 1062211805;
                    var49 = (int)(-3001980593031977498L ^ var6 ^ 6371572985025397116L);
                    var7 = (var6 ^ -1207495182) + -787136554 - -787136554;
                    break;
                case -220931067:
                    int var46 = (Integer.rotateRight(1036783034 ^ var6, 10) + -2146219839) * 1036783035;
                    var7 = (int)(var6 ^ 234056556 ^ 3604772721697009958L ^ 3604772721697009958L);
                    var46 = (Integer.rotateLeft(-1304188007 ^ var6, 9) + -1701878078) * -1304188007;
                    var46 = (int)(8138292204236237647L ^ var6 ^ -704669193223975885L);

                    try {
                        var8 -= 2;
                        var7 = var6 ^ -1207495182;
                    } catch (IllegalArgumentException var11) {
                        var7 = var6 ^ -1207495182 ^ -714117189 ^ -714117189;
                    }

                    var8 -= 5;
                    break;
                case -12943580:
                    int var43 = (Integer.rotateRight(-1124094797 ^ var6, 10) + -413955864) * -1124094797;
                    var7 = (int)(var6 ^ -782602157 ^ 3864889560683778976L ^ 3864889560683778976L);
                    var43 = (Integer.rotateLeft(451452468 ^ var6, 6) - 1183369095) * 451452469;
                    var7 = (int)(var6 ^ -538900765 ^ 7743356932758853787L ^ 7743356932758853787L);
                    var43 = (Integer.rotateLeft(1923897264 ^ var6, 17) + -415482485) * 1923897265;
                    var7 = var6 ^ -1207495182 ^ 1784152979 ^ 1784152979;
                    var8 -= 3;
                    break;
                case 40659597:
                    int var40 = (Integer.rotateLeft(967519448 ^ var6, 10) + 1576291) * 967519449;
                    var7 = (int)(var6 ^ -1791282651 ^ 8798678248609827640L ^ 8798678248609827640L);
                    var40 = Integer.rotateLeft(1821780001 ^ var6, 16) + 713849658;
                    var40 = (int)(-5898442156463035569L ^ var6 ^ -1060453563786268264L);

                    try {
                        var8 += 2;
                        if ((-7215834921825863429L ^ var6 | 1L) == 0L) {
                            throw new ArithmeticException();
                        }

                        var7 = Integer.reverse(Integer.reverse(var6 ^ -1207495182));
                    } catch (ArithmeticException var14) {
                        var7 = (var6 ^ -1207495182) + 1430183167 - 1430183167;
                    }

                    var8 -= 4;
                    break;
                case 221864812:
                    int var38 = Integer.rotateLeft(778702245 ^ var6, 8) - -1556789706;
                    var38 = (int)(-1380173411890435249L ^ var6 ^ -5025873035686022048L);
                    Cls_834.id_0022();
                    throw null;
                case 264224085:
                    int var35 = Integer.rotateLeft(-293974716 ^ var6, 16) - -450037129;
                    var7 = var6 ^ -1864263795;
                    var35 = Integer.rotateRight(-338042397 ^ var6, 16) + -1816135240;
                    var35 = (int)(-9063839720643419016L ^ var6 ^ 8567947940169427388L);
                    var7 = (var6 ^ -1207495182) + 1970541891 - 1970541891;
                    var8 += 5;
                    break;
                case 276313007:
                    int var34 = (Integer.rotateRight(989487482 ^ var6, 10) + 682585345) * 989487483;
                    return (float)(var0 + (var2 - var0) * var4);
                case 322277471:
                    int var31 = (Integer.rotateLeft(-989005712 ^ var6, 11) + -521161525) * -989005711;
                    var7 = (int)(var6 ^ -1941797649 ^ 5224407105398457728L ^ 5224407105398457728L);
                    var31 = (Integer.rotateRight(253975615 ^ var6, 4) - -643446052) * 253975615;
                    var7 = var6 ^ -1207495182;
                    var31 = Integer.rotateRight(1712257410 ^ var6, 15) + 1613616633;
                    var8 -= 2;
                    break;
                case 1033786976:
                    int var30 = (Integer.rotateRight(-20935589 ^ var6, 18) + -575758784) * -20935589;

                    try {
                        var8--;
                        var7 = Integer.reverse(Integer.reverse(var6 ^ -1207495182));
                    } catch (UnsupportedOperationException var9) {
                        var7 = (var6 ^ -1207495182) + -393200725 - -393200725;
                    }
                    break;
                case 1290415508:
                    int var29 = Integer.rotateRight(420261163 ^ var6, 6) + 216438640;

                    try {
                        var8 += 5;
                        if ((-5160435470411649719L ^ var6 | 1L) == 0L) {
                            throw new NoSuchElementException();
                        }

                        var7 = var6 ^ -1207495182 ^ -958202445 ^ -958202445;
                    } catch (NoSuchElementException var10) {
                        var7 = Integer.reverse(Integer.reverse(var6 ^ -1207495182));
                    }

                    var8 -= 4;
                    break;
                case 1946717833:
                    int var28 = (Integer.rotateLeft(-538454444 ^ var6, 14) - 561025895) * -538454443;

                    try {
                        var8 -= 5;
                        var7 = var6 ^ -1207495182 ^ 1041067952 ^ 1041067952;
                    } catch (ArithmeticException var13) {
                        var7 = (int)(var6 ^ -1207495182 ^ 4359922309922643932L ^ 4359922309922643932L);
                    }

                    var8 += 2;
                    break;
                default:
                    int var10000 = (Integer.rotateLeft(190705661 ^ var6, 4) - 1690152670) * 190705661;
                    var10000 = (int)(-3895822859094398129L ^ var6 ^ 9146954991648914959L);
                    var7 = (int)(var6 ^ -1207495182 ^ -2192308107339943332L ^ -2192308107339943332L);
            }
        }
    }

    public static double id_1979(double var0, double var2, double var4, double var6, double var8) {
        try {
            int var10 = 1989080389;
            var10 = Integer.rotateLeft(var10 * -73257755, 15) ^ -2032446289;
            var10 = Integer.rotateRight((int)Double.doubleToLongBits(var4) ^ var10, 14);
            var10 = Integer.rotateRight((int)Double.doubleToLongBits(var6) ^ var10, 21);
            int var11 = var10 ^ -1411516601;
            if ((var11 ^ var10) != -1411516601) {
                int var10000 = (-581762558 ^ var10) - 1894955351;
            }

            if ((201 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var12) {
            throw null;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        } else {
            return Math.pow(1.0 - var0, Double.longBitsToDouble(-7547731442427020204L ^ -2933793624185947052L)) * var2
                + Double.longBitsToDouble(8775604516199248011L ^ 4161666697958174859L)
                    * var0
                    * Math.pow(1.0 - var0, id_8248(1411456394678069639L ^ 6023142413105457543L))
                    * var4
                + id_8249(8746526974970750380L ^ 4137092756357047724L)
                    * Math.pow(var0, Double.longBitsToDouble(-3701366976902292045L ^ -8313052995329679949L))
                    * (1.0 - var0)
                    * var6
                + Math.pow(var0, Double.longBitsToDouble(-5972914018480502237L ^ -1363479799866799581L)) * var8;
        }
    }

    private static double id_8243(long var0) {
        int var2 = id_8245.id_8246(1335826992);
        int var3 = var2 ^ 922993582;
        if ((var3 ^ var2) != 922993582) {
            int var10000 = (Integer.rotateRight(2023545246 ^ var2, 18) - -1621362339) * 2023545247;
        }

        return Double.longBitsToDouble(var0);
    }

    private static String[] id_8250(String var0) {
        int var1 = -1068791128;
        var1 = Integer.rotateLeft(var1 * 674983259, 15) ^ 944035893;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 9);
        int var2 = var1 ^ 2061405919;
        if ((var2 ^ var1) != 2061405919) {
            int var10000 = (-1164639113 ^ var1) + -553152309;
        }

        return var0.split("\u0006\u000f", -1);
    }

    private static class_243 id_2687(class_243 var0, double var1) {
        int var3 = 459084935;
        var3 = Integer.rotateLeft(var3 * 92123229, 4) ^ 2096096691;
        var3 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var3;
        var3 = Integer.rotateRight((int)Double.doubleToLongBits(var1) ^ var3, 5);
        int var4 = var3 ^ 133287116;
        if ((var4 ^ var3) != 133287116) {
            int var10000 = (481089611 ^ var3) + 1227623709;
        }

        return var0.method_1021(var1);
    }

    private static class_1297 id_7581(class_1297 var0) {
        int var1 = 1754077260;
        var1 = Integer.rotateLeft(var1 * 1457958869, 18) ^ -1711752107;
        int var2 = var1 ^ -1816167328;
        if ((var2 ^ var1) != -1816167328) {
            int var10000 = (-80583636 ^ var1) + 1605705345;
        }

        return var0.method_5668();
    }

    private static float id_5991(int var0) {
        int var1 = id_8245.id_8246(-1533722120);
        int var2 = var1 ^ -1970116894;
        if ((var2 ^ var1) != -1970116894) {
            int var10000 = (Integer.rotateRight(772220698 ^ var1, 8) + -1757717663) * 772220699;
        }

        return Float.intBitsToFloat(var0);
    }

    private static class_240 id_7288(class_239 var0) {
        int var1 = 288070748;
        var1 = Integer.rotateLeft(var1 * 1698013067, 3) ^ 634467727;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -1838866345;
        if ((var2 ^ var1) != -1838866345) {
            int var10000 = (-2091992053 ^ var1) - 312646487;
        }

        return var0.method_17783();
    }

    private static double id_8248(long var0) {
        int var2 = id_8245.id_8246(-1641303256);
        int var3 = var2 ^ 1012028362;
        if ((var3 ^ var2) != 1012028362) {
            int var10000 = Integer.rotateRight(-1569070878 ^ var2, 7) + -1323312487;
        }

        return Double.longBitsToDouble(var0);
    }

    private static int id_2844(String var0) {
        int var1 = id_8245.id_8246(1683600074);
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -227344394;
        if ((var2 ^ var1) != -227344394) {
            int var10000 = (Integer.rotateLeft(-1775547076 ^ var1, 5) - 865859967) * -1775547075;
        }

        return var0.length();
    }

    public static boolean id_8251(class_243 var0) {
        try {
            int var1 = 1289306841;
            var1 = Integer.rotateLeft(var1 * 818247197, 17) ^ -1638521921;
            int var2 = var1 ^ -41361431;
            if ((var2 ^ var1) != -41361431) {
                int var10000 = (-1320051408 ^ var1) + -372919100;
            }

            if ((316 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        return mc.field_1687.method_17742(new class_3959(id_8252(mc.field_1724), var0, class_3960.field_17558, class_242.field_1348, mc.field_1724)).method_17783()
            == class_240.field_1333;
    }

    public static String id_8253(String var0) {
        var0 = var0.replaceAll("\\s+", "");
        if (var0.isEmpty()) {
            return "";
        }

        try {
            double var1 = new id_2213(var0).id_8254().id_8255();
            return String.valueOf(var1);
        } catch (IllegalArgumentException var3) {
            var3.printStackTrace();
            return var0;
        }
    }

    private static boolean id_8256(class_265 var0) {
        int var1 = id_8245.id_8246(442898859);
        int var2 = var1 ^ 641688615;
        if ((var2 ^ var1) != 641688615) {
            int var10000 = Integer.rotateLeft(1012497804 ^ var1, 10) - 1395905327;
        }

        return var0.method_1110();
    }

    private static String[] dowbr979xnho22(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static CallSite id_8257(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 1866263403;
            var15 = Integer.rotateLeft(var15 * 1556505403, 27) ^ 1603675675;
            var15 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var15, 14);
            var15 = Integer.rotateLeft((var2 != null ? System.identityHashCode(var2) : 0) ^ var15, 2);
            int var16 = var15 ^ -1288791282;
            if ((var16 ^ var15) != -1288791282) {
                int var10000 = (-602771355 ^ var15) + 195962518;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.reverse((var4 ^ id_4321 ^ var1.hashCode() ^ var5 + id_2398 + var8 * -515591895) + id_4321) ^ id_2398);
            }

            String[] var9 = id_8250(new String(var7));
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

    private static CallSite p7ro50lfr(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ b8ml6uv ^ var1.hashCode() ^ var5 + srk34wak3d33 + var8 * 912689841) + b8ml6uv) ^ srk34wak3d33
                );
            }

            String[] var9 = dowbr979xnho22(new String(var7));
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

    public static boolean id_8258(class_243 var0) {
        int var18 = -1083415049;
        var18 = Integer.rotateLeft(var18 * -2080794725, 13) ^ 632866849;
        int var19 = var18 ^ 1298515643;
        if ((var19 ^ var18) != 1298515643) {
            int var10000 = (-234249396 ^ var18) + 1048623525;
        }

        class_243 var1 = mc.field_1724.method_33571();
        class_243 var2 = var0.method_1020(var1);
        double var3 = id_8259(var2);
        var2 = var2.method_1029();
        HashSet var5 = new HashSet();
        int var6 = 0;
        double var7 = Double.longBitsToDouble(9141476100718005804L ^ 4687416069248585260L);

        for (double var9 = 0.0; var9 <= var3; var9 += var7) {
            class_243 var11 = var1.method_1019(var2.method_1021(var9));
            class_2338 var12 = class_2338.method_49638(var11);
            if (!var5.contains(var12)) {
                var5.add(var12);
                class_2680 var13 = id_5379(mc.field_1687, var12);
                if (!var13.method_26215()) {
                    class_2248 var14 = var13.method_26204();
                    if (!var13.method_27852(class_2246.field_10033)
                        && !var13.method_27852(class_2246.field_10285)
                        && !(var13.method_26204() instanceof class_2533)) {
                        class_265 var15 = var13.method_26220(mc.field_1687, var12);
                        if (!id_8256(var15)) {
                            var6++;
                        }
                    }
                }
            }
        }

        AtomicBoolean var22 = new AtomicBoolean(false);
        class_337 var10 = mc.field_1705.method_1740();
        if (var10 != null) {
            Class<class_337> var23 = class_337.class;

            try {
                Field var24 = var23.getDeclaredField("byName");
                Map<UUID, class_345> var25 = (Map<UUID, class_345>)var24.get(var10);

                for (UUID var27 : var25.keySet()) {
                    class_345 var16 = (class_345)var25.get(var27);
                    List<class_2561> var17 = var16.method_5414().method_10855();
                    var17.stream().allMatch(x -> Cls_478.id_8264(var22, x));
                }
            } catch (Exception var20) {
            }
        }

        return var6 <= (var22.get() ? 3 : (mc.field_1724.method_31548().field_7545 == 0 ? 2 : 1));
    }

    private static boolean id_8264(AtomicBoolean var0, class_2561 var1) {
        try {
            int var2 = 2017872920;
            var2 = Integer.rotateLeft(var2 * -1677929707, 5) ^ 643494630;
            var2 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 25);
            int var3 = var2 ^ -86529651;
            if ((var3 ^ var2) != -86529651) {
                int var10000 = (-2104367723 ^ var2) - 862392442;
            }

            if ((229 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var4) {
            throw null;
        }

        if (var1.getString().contains("ëŁłę\u0088Łę\u0088\u0083ëŁ˛ę\u0088Łę\u0088…")) {
            var0.set(true);
        }

        return true;
    }

    public static class_243 id_8238(float var0, float var1) {
        int var8 = id_8245.id_8246(-875302416);
        var8 = Integer.rotateRight(Float.floatToIntBits(var0) ^ var8, 14);
        int var9 = var8 ^ 1638209961;
        if ((var9 ^ var8) != 1638209961) {
            int var10000 = (Integer.rotateLeft(-1435047847 ^ var8, 8) + -1463565822) * -1435047847;
            var10000 = (int)(7549236271358733135L ^ var8 ^ 8194443670460136537L);
        }

        float var2 = -var1 * Float.intBitsToFloat(Integer.reverse(-287051727) ^ -1333707454) - Float.intBitsToFloat(-683890291 + 1762420302);
        float var3 = -var0 * Float.intBitsToFloat(-1537975191 ^ -1730501028);
        float var4 = id_7419(var2);
        float var5 = id_8265(var2);
        float var6 = -class_3532.method_15362(var3);
        float var7 = class_3532.method_15374(var3);
        return new class_243(var5 * var6, var7, var4 * var6);
    }

    private static class_243 id_8266(class_239 var0) {
        int var1 = id_8245.id_8246(1894317077);
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 1638409461;
        if ((var2 ^ var1) != 1638409461) {
            int var10000 = Integer.rotateLeft(289462496 ^ var1, 5) + 456647259;
        }

        return var0.method_17784();
    }

    private static boolean id_8267(class_1297 var0) {
        try {
            int var1 = -709924578;
            var1 = Integer.rotateLeft(var1 * -1524905917, 22) ^ 272723219;
            int var2 = var1 ^ 26003400;
            if ((var2 ^ var1) != 26003400) {
                int var10000 = (-735858986 ^ var1) + -1112401000;
            }

            if ((199 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        return !var0.method_7325() && var0.method_5863();
    }

    private static void id_8241() {
        int var0 = 39945433;
        var0 = Integer.rotateLeft(var0 * -12178139, 3) ^ 1462241776;
        int var1 = var0 ^ -2103951433;
        if ((var1 ^ var0) != -2103951433) {
            int var10000 = (-2131117202 ^ var0) - 164661535;
        }

        Cls_834.id_0022();
    }

    private static double id_8249(long var0) {
        int var2 = 375022405;
        var2 = Integer.rotateLeft(var2 * -1820707165, 11) ^ 1055017261;
        int var3 = var2 ^ -1904600675;
        if ((var3 ^ var2) != -1904600675) {
            int var10000 = (-1742701864 ^ var2) - -262890978;
        }

        return Double.longBitsToDouble(var0);
    }

    private static class_243 id_8252(class_746 var0) {
        int var1 = id_8245.id_8246(-1462352240);
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 928303925;
        if ((var2 ^ var1) != 928303925) {
            int var10000 = Integer.rotateLeft(-1618834011 ^ var1, 6) - 1428997686;
            var10000 = (int)(6714906180819675983L ^ var1 ^ -5025873035685980239L);
        }

        return var0.method_33571();
    }

    private static boolean id_8247() {
        int var0 = -1963525805;
        var0 = Integer.rotateLeft(var0 * -218809975, 4) ^ 1870780000;
        int var1 = var0 ^ 138964104;
        if ((var1 ^ var0) != 138964104) {
            int var10000 = (-2101439013 ^ var0) - 300676812;
        }

        return Cls_834.id_0021();
    }

    private static class_243 id_8268(float var0, float var1) {
        int var2 = 1699940311;
        var2 = Integer.rotateLeft(var2 * 452385023, 25) ^ -1116259345;
        int var3 = var2 ^ -1643015161;
        if ((var3 ^ var2) != -1643015161) {
            int var10000 = (-79522864 ^ var2) - -1869464983;
        }

        return id_8238(var0, var1);
    }

    private static class_238 id_8269(class_1297 var0) {
        int var1 = 1146732091;
        var1 = Integer.rotateLeft(var1 * 966509129, 26) ^ -619986450;
        int var2 = var1 ^ 1604775211;
        if ((var2 ^ var1) != 1604775211) {
            int var10000 = (469717776 ^ var1) + 1744642033;
        }

        return var0.method_5829();
    }

    private static class_238 id_8270(class_238 var0, class_243 var1) {
        int var2 = 128087698;
        var2 = Integer.rotateLeft(var2 * 551603603, 10) ^ -2002013659;
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        int var3 = var2 ^ 914766674;
        if ((var3 ^ var2) != 914766674) {
            int var10000 = (824462784 ^ var2) + -1207046181;
        }

        return var0.method_18804(var1);
    }

    private static float id_8265(float var0) {
        int var1 = 1160377573;
        var1 = Integer.rotateLeft(var1 * 492789567, 11) ^ 284582530;
        var1 = Float.floatToIntBits(var0) ^ var1;
        int var2 = var1 ^ 504703358;
        if ((var2 ^ var1) != 504703358) {
            int var10000 = (1530715547 ^ var1) + -1109191427;
        }

        return class_3532.method_15374(var0);
    }

    private static double id_8259(class_243 var0) {
        int var1 = 156196644;
        var1 = Integer.rotateLeft(var1 * 1784828599, 26) ^ 1801698722;
        int var2 = var1 ^ 1067456046;
        if ((var2 ^ var1) != 1067456046) {
            int var10000 = (921651466 ^ var1) - 1923287481;
        }

        return var0.method_1033();
    }

    private static void Cls_607() {
        int var0 = 9275009;
        var0 = Integer.rotateLeft(var0 * 16055137, 8) ^ -2141097622;
        int var1 = var0 ^ 1143177808;
        if ((var1 ^ var0) != 1143177808) {
            int var10000 = (1152255185 ^ var0) + -1236299894;
        }

        Cls_834.id_0022();
    }

    private static String id_8261(String var0, int var1, int var2, int var3) {
        try {
            int var6 = 310204016;
            var6 = Integer.rotateLeft(var6 * 1039374401, 27) ^ 1973905174;
            var6 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var6;
            var6 = Integer.rotateLeft(var2 ^ var6, 2);
            int var7 = var6 ^ -1772050840;
            if ((var7 ^ var6) != -1772050840) {
                int var10000 = (-2078412776 ^ var6) + 1505223949;
            }

            if ((489 & 0) != 0) {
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
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft((var1 ^ var3 ^ -926887347) + id_3594 ^ Integer.reverse(var2 + var5 * 870221835), 18) - id_8235);
        }

        return new String(var4);
    }

    private static float id_8240(class_1297 var0) {
        int var1 = id_8245.id_8246(11275460);
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -2143694390;
        if ((var2 ^ var1) != -2143694390) {
            int var10000 = Integer.rotateRight(-2137662194 ^ var1, 3) - -1769774099;
        }

        return var0.method_5871();
    }

    private static int id_8244(int var0, int var1) {
        int var2 = 1325337680;
        var2 = Integer.rotateLeft(var2 * 907437817, 24) ^ -917866711;
        var2 = Integer.rotateLeft(var1 ^ var2, 8);
        int var3 = var2 ^ 511924320;
        if ((var3 ^ var2) != 511924320) {
            int var10000 = (1350325296 ^ var2) - 368828817;
        }

        return Integer.rotateLeft(var0, var1);
    }

    public static boolean id_8271(double var0, float var2, float var3, class_1297 var4, class_1297 var5, boolean var6) {
        int var15 = -1640084559;
        var15 = Integer.rotateLeft(var15 * -942541523, 19) ^ 1914781584;
        var15 = Integer.rotateLeft((int)Double.doubleToLongBits(var0) ^ var15, 9);
        var15 = Integer.rotateRight(Float.floatToIntBits(var3) ^ var15, 11);
        int var16 = var15 ^ -261578798;
        if ((var16 ^ var15) != -261578798) {
            int var10000 = (1851184227 ^ var15) + -1993148982;
        }

        if (var5 != null && var4 != null && mc.field_1687 != null) {
            float var7 = mc.method_61966().method_60637(false);
            class_243 var8 = var4.method_5836(var7);
            class_243 var9 = id_8236(var5.method_5829());
            if (var6) {
                class_3965 var10 = id_7094(mc.field_1687, new class_3959(var8, var9, class_3960.field_17558, class_242.field_1348, var4));
                if (var10 != null && id_7288(var10) == class_240.field_1332) {
                    double var11 = id_8266(var10).method_1025(var8);
                    double var13 = var9.method_1025(var8);
                    if (var11 < var13) {
                        int var22 = 0;
                        if (Cls_834.id_0661() == 0) {
                            var22 = 0 ^ 24432;
                        }

                        return var22 != 0;
                    }
                }
            }

            class_243 var17 = id_8268(var3, var2);
            class_243 var18 = id_2511(var8, var17.method_1021(var0));
            class_238 var12 = id_8270(id_8269(var4), id_2687(var17, var0)).method_1014(1.0);
            return id_8239(var4, var8, var18, var12, e -> Cls_478.id_8267((class_1297)e), var0 * var0, var5);
        } else {
            return false;
        }
    }

    private static float id_1057(int var0) {
        int var1 = id_8245.id_8246(389603559);
        int var2 = var1 ^ 1277198905;
        if ((var2 ^ var1) != 1277198905) {
            int var10000 = (Integer.rotateRight(1528324830 ^ var1, 14) - 206673949) * 1528324831;
        }

        return Float.intBitsToFloat(var0);
    }
}
