package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.NoSuchElementException;
import net.minecraft.class_1297;
import net.minecraft.class_238;
import net.minecraft.class_241;
import net.minecraft.class_243;
import net.minecraft.class_3532;
import net.minecraft.class_4050;
import net.minecraft.class_746;

public class Cls_449 implements Cls_595 {
    private static final int id_7797 = -997823212;
    private static final int id_5162 = 6118744;
    private static final int mryv2wfu1 = 247367977;
    private static final int emwladcndm = -610232363;



    private static double Cls_312(double var0, double var2, double var4) {
        int var6 = Cls_635.id_7798(2016962623);
        var6 = Integer.rotateLeft((int)Double.doubleToLongBits(var2) ^ var6, 7);
        int var7 = var6 ^ -402370704;
        if ((var7 ^ var6) != -402370704) {
            int var10000 = Integer.rotateRight(-1875105969 ^ var6, 5) - 2074501580;
        }

        return class_3532.method_15350(var0, var2, var4);
    }

    private static String[] id_7799(String var0) {
        int var5 = Cls_635.id_7798(-76675401);
        var5 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var5, 14);
        int var6 = var5 ^ -654492329;
        if ((var6 ^ var5) != -654492329) {
            Cls_635.id_5041(596851680, var5);
            int var10000 = (int)(-4781623952205513707L ^ var5 ^ 8773630167207433881L);
        }

        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    public static class_243 id_7800(class_1297 var0, class_243 var1) {
        class_238 var2 = var0.method_5829();
        class_243 var3 = mc.method_1560().method_5836(1.0F);
        class_243 var4 = new class_243(var2.field_1323, var2.field_1322, var2.field_1321);
        class_243 var5 = new class_243(var2.field_1320, var2.field_1325, var2.field_1324);
        double var6 = -1.7976931348623157E308;
        double var8 = 1.7976931348623157E308;
        class_243 var10 = var1.method_1020(var3);
        if (var10.method_1027() < 1.0E-7) {
            return var1;
        }

        class_243 var11 = var10.method_1029();

        for (int var12 = 0; var12 < 3; var12++) {
            double var13;
            double var15;
            double var17;
            double var19;
            switch (var12) {
                case 0:
                    var13 = var11.field_1352;
                    var15 = var4.field_1352;
                    var17 = var5.field_1352;
                    var19 = var3.field_1352;
                    break;
                case 1:
                    var13 = var11.field_1351;
                    var15 = var4.field_1351;
                    var17 = var5.field_1351;
                    var19 = var3.field_1351;
                    break;
                case 2:
                    var13 = var11.field_1350;
                    var15 = var4.field_1350;
                    var17 = var5.field_1350;
                    var19 = var3.field_1350;
                    break;
                default:
                    continue;
            }

            if (Math.abs(var13) < 1.0E-7) {
                if (var19 < var15 || var19 > var17) {
                    return var1;
                }
            } else {
                double var21 = (var15 - var19) / var13;
                double var23 = (var17 - var19) / var13;
                if (var21 > var23) {
                    double var25 = var21;
                    var21 = var23;
                    var23 = var25;
                }

                var6 = Math.max(var6, var21);
                var8 = Math.min(var8, var23);
                if (var6 > var8) {
                    return var1;
                }
            }
        }

        double var27 = var10.method_1033();
        return !(var6 > var27) && !(var6 < 0.0) ? var3.method_1019(var11.method_1021(var6)) : var1;
    }

    private static double id_7801(double var0) {
        int var2 = Cls_635.id_7798(-170006915);
        var2 = Integer.rotateRight((int)Double.doubleToLongBits(var0) ^ var2, 20);
        int var3 = var2 ^ -1003892265;
        if ((var3 ^ var2) != -1003892265) {
            int var10000 = Integer.rotateRight(838088618 ^ var2, 9) + 284187857;
        }

        return Math.toDegrees(var0);
    }

    private static float id_7802(class_746 var0, class_4050 var1) {
        int var2 = Cls_635.id_7798(1926979398);
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        int var3 = var2 ^ -250110916;
        if ((var3 ^ var2) != -250110916) {
            int var10000 = (Integer.rotateRight(-2083732614 ^ var2, 3) + -97957119) * -2083732613;
        }

        return var0.method_18381(var1);
    }

    private static String[] ye98569g(String var0) {
        return var0.split("\u0005\u0016", -1);
    }

    private static class_4050 id_7803(class_746 var0) {
        int var1 = -148308679;
        var1 = Integer.rotateLeft(var1 * 1023695121, 28) ^ -1714248170;
        int var2 = var1 ^ 524070964;
        if ((var2 ^ var1) != 524070964) {
            int var10000 = (-401322739 ^ var1) + -592281107;
        }

        return var0.method_18376();
    }

    public static Cls_356 id_5765(class_243 var0) {
        int var3 = 0;
        int var1 = 397022136;
        var1 = Integer.rotateLeft(var1 * -623092609, 26) ^ -25746788;
        int var2 = 808009462 + var1 ^ -1977927999 ^ -1977927999;

        while (true) {
            var3 = var2 - var1;
            switch (var3 & 7) {
                case 0:
                    if (var3 == -1333172232) {
                        int var63 = (Integer.rotateLeft(-1234159600 ^ var1, 9) + 469002539) * -1234159599;
                        return new Cls_356(
                            class_3532.method_15393(
                                (float)Math.toDegrees(Math.atan2(var0.field_1350, var0.field_1352))
                                    - Float.intBitsToFloat(Integer.rotateLeft(476808556 ^ -1670673094, 19))
                            ),
                            class_3532.method_15393((float)Math.toDegrees(-Math.atan2(var0.field_1351, Math.hypot(var0.field_1352, var0.field_1350))))
                        );
                    }

                    if (var3 == 1550412096) {
                        int var60 = Integer.rotateLeft(-664249751 ^ var1, 14) + 956338674;
                        var60 = (int)(1935127632191744847L ^ var1 ^ 1574152218225514596L);
                        var2 = 2142850241 + var1 + -1991620859 - -1991620859;
                        var60 = Integer.rotateLeft(1975208364 ^ var1, 17) - 1175161615;

                        try {
                            if ((6611454205639090357L ^ var1 | 1L) == 0L) {
                                throw new IllegalArgumentException();
                            }

                            var2 = 808009462 + var1 ^ -1868441638 ^ -1868441638;
                        } catch (IllegalArgumentException var9) {
                            var2 = 808009462 + var1;
                        }

                        var3 += 5;
                        continue;
                    }
                    break;
                case 2:
                    if (var3 == 1673542370) {
                        int var56 = (Integer.rotateLeft(698054713 ^ var1, 8) + 238104098) * 698054713;
                        var56 = (int)(-1501433687414871217L ^ var1 ^ 5870586262736894850L);
                        var2 = Integer.reverse(Integer.reverse(-156011098 + var1));
                        var56 = Integer.rotateRight(-848498486 ^ var1, 12) + -460404815;
                        var2 = (int)(808009462 + var1 ^ 6864283153034401803L ^ 6864283153034401803L);
                        var3++;
                        continue;
                    }
                    break;
                case 3:
                    if (var3 == -1652903877) {
                        int var52 = (Integer.rotateRight(2071070271 ^ var1, 18) - -148086564) * 2071070271;
                        var2 = Integer.reverse(Integer.reverse(-1016232164 + var1));
                        var52 = Integer.rotateLeft(-620748155 ^ var1, 14) - -1990079146;
                        var52 = (int)(1851697119372831567L ^ var1 ^ -2017468484602454348L);
                        var2 = 369563816 + var1 ^ -777177089 ^ -777177089;
                        var52 = Integer.rotateRight(-1971690333 ^ var1, 4) + -919613704;
                        var2 = Integer.reverse(Integer.reverse(808009462 + var1));
                        continue;
                    }
                    break;
                case 4:
                    if (var3 == -175876580) {
                        int var51 = (Integer.rotateRight(164213623 ^ var1, 4) - 868899492) * 164213623;
                        Cls_834.id_0022();
                        throw null;
                    }

                    if (var3 == -737745468) {
                        int var49 = Integer.rotateRight(-971968533 ^ var1, 11) + 6991024;
                        var2 = 531865941 + var1 ^ 2146017308 ^ 2146017308;
                        var49 = (Integer.rotateRight(-1795575841 ^ var1, 5) - 244968252) * -1795575841;

                        try {
                            var3--;
                            var2 = (int)(808009462 + var1 ^ -3963531547086304937L ^ -3963531547086304937L);
                        } catch (NoSuchElementException var6) {
                            var2 = 808009462 + var1 ^ 455297249 ^ 455297249;
                        }

                        var3 -= 3;
                        continue;
                    }

                    int var48 = (Integer.rotateRight(1942020795 ^ var1, 17) + 146346976) * 1942020795;
                    break;
                case 5:
                    if (var3 == 1226305173) {
                        int var47 = (Integer.rotateRight(-1096837538 ^ var1, 10) - 431019165) * -1096837537;

                        try {
                            var3++;
                            if ((9177204155264825023L ^ var1 | 1L) == 0L) {
                                throw new IllegalArgumentException();
                            }

                            var2 = (int)(808009462 + var1 ^ -6289057280032623213L ^ -6289057280032623213L);
                        } catch (IllegalArgumentException var7) {
                            var2 = Integer.reverse(Integer.reverse(808009462 + var1));
                        }
                        continue;
                    }

                    if (var3 == 218738941) {
                        int var44 = (Integer.rotateRight(327421363 ^ var1, 5) + 1633372136) * 327421363;
                        var2 = -81547432 + var1 ^ 1902956703 ^ 1902956703;
                        var44 = Integer.rotateLeft(2134773029 ^ var1, 18) - 1826698934;
                        var44 = (int)(-4788272979658871985L ^ var1 ^ -4953815441648068920L);

                        try {
                            var3 -= 4;
                            var2 = 808009462 + var1 ^ 60213150 ^ 60213150;
                        } catch (UnsupportedOperationException var8) {
                            var2 = (int)(808009462 + var1 ^ -998844220503094675L ^ -998844220503094675L);
                        }

                        var3 -= 4;
                        continue;
                    }

                    int var43 = Integer.rotateRight(2126581903 ^ var1, 18) - 1572774028;
                    break;
                case 6:
                    if (var3 == 808009462) {
                        int var39 = (Integer.rotateRight(876276726 ^ var1, 9) - 1468019205) * 876276727;
                        if (Cls_834.id_0021()) {
                            var2 = -1333172232 + var1;
                            var39 = Integer.rotateRight(-1495246682 ^ var1, 7) - 965237589;
                        } else {
                            var2 = 1589339756 + var1 + 856167624 - 856167624;
                            var39 = Integer.rotateLeft(1436116449 ^ var1, 13) + 1643181434;
                            var39 = (int)(-7553719803562366129L ^ var1 ^ 7694544111821947782L);
                            var2 = (int)(-175876580 + var1 ^ -6128576525418296825L ^ -6128576525418296825L);
                            var3 -= 5;
                        }
                        continue;
                    }

                    if (var3 == -1411197978) {
                        int var37 = (Integer.rotateRight(382022067 ^ var1, 5) + -968973336) * 382022067;
                        var2 = 808009462 + var1;
                        var37 = (Integer.rotateRight(1257396919 ^ var1, 12) - 397843300) * 1257396919;
                        var3--;
                        continue;
                    }

                    if (var3 == -452743186) {
                        int var34 = (Integer.rotateLeft(1382377337 ^ var1, 13) + -22731038) * 1382377337;
                        var34 = (int)(-8009712117691913393L ^ var1 ^ 8068342880893701246L);
                        var2 = 411223620 + var1 ^ -2081783301 ^ -2081783301;
                        var34 = (Integer.rotateRight(-1178771237 ^ var1, 10) + -2108925504) * -1178771237;

                        try {
                            var3 -= 3;
                            if ((-4561521864077136839L ^ var1 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var2 = Integer.reverse(Integer.reverse(808009462 + var1));
                        } catch (IllegalStateException var10) {
                            var2 = 808009462 + var1 + 1058671837 - 1058671837;
                        }

                        var3--;
                        continue;
                    }
                    break;
                case 7:
                    if (var3 == 1593392895) {
                        int var32 = (Integer.rotateRight(-1595955490 ^ var1, 7) - 2138231837) * -1595955489;
                        var2 = 2130959873 + var1 ^ -1358636009 ^ -1358636009;
                        var32 = (Integer.rotateRight(-2104078569 ^ var1, 3) - -728681724) * -2104078569;

                        try {
                            var3 += 2;
                            var2 = Integer.reverse(Integer.reverse(808009462 + var1));
                        } catch (IllegalArgumentException var5) {
                            var2 = (int)(808009462 + var1 ^ 8507820660890973304L ^ 8507820660890973304L);
                        }

                        var3 += 2;
                        continue;
                    }

                    if (var3 == -1892216601) {
                        int var10000 = (Integer.rotateRight(-842251754 ^ var1, 12) - -266756123) * -842251753;

                        try {
                            var3 += 4;
                            var2 = 808009462 + var1 + -190647188 - -190647188;
                        } catch (NoSuchElementException var4) {
                            var2 = 808009462 + var1 + 448948614 - 448948614;
                        }

                        var3 -= 4;
                        continue;
                    }
            }

            int var59 = Integer.rotateLeft(2030016300 ^ var1, 18) - -1420759665;
            var2 = Integer.reverse(Integer.reverse(808009462 + var1));
        }
    }

    private static float Cls_736(float var0) {
        int var1 = Cls_635.id_7798(891847063);
        int var2 = var1 ^ 1270480469;
        if ((var2 ^ var1) != 1270480469) {
            int var10000 = Integer.rotateRight(2123464642 ^ var1, 18) + 1476138937;
        }

        return class_3532.method_15393(var0);
    }

    private static CallSite z5320bwn6o(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ mryv2wfu1 ^ var1.hashCode()) + var5 + emwladcndm + var8 ^ mryv2wfu1, 23) + emwladcndm
                );
            }

            String[] var9 = ye98569g(new String(var7));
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

    private static CallSite id_7804(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 105024792;
            var15 = Integer.rotateLeft(var15 * 607750299, 20) ^ 280870311;
            var15 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var15;
            var15 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var15, 8);
            int var16 = var15 ^ -533944752;
            if ((var16 ^ var15) != -533944752) {
                int var10000 = (-428987576 ^ var15) - 1749346969;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateLeft(var4 ^ id_7797 ^ var1.hashCode() ^ var5 + id_5162 ^ var8 * 1832280769 ^ id_7797, 9) ^ id_5162);
            }

            String[] var9 = id_7799(new String(var7));
            int var10 = Integer.parseInt(var9[3]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[1], var11);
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

    public static Cls_356 id_7805(class_243 var0) {
        float var2 = 0.0F;
        float var3 = 0.0F;
        float var4 = 0.0F;
        float var5 = 0.0F;
        float var6 = 0.0F;
        float var7 = 0.0F;
        Cls_356 var8 = null;
        int var11 = 0;
        int var9 = 521121965;
        var9 = Integer.rotateLeft(var9 * -1552977823, 7) ^ -62954485;
        var9 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var9;
        int var10 = Integer.reverse(Integer.reverse(var9 ^ -962505105));

        while (true) {
            switch (var10 ^ var9) {
                case -1575155155:
                    int var73 = Integer.rotateLeft(-572372955 ^ var9, 14) - -490447946;
                    var73 = (int)(2256556404734487375L ^ var9 ^ 3548980654827475824L);

                    try {
                        var11 += 2;
                        if ((-5305587064878498483L ^ var9 | 1L) == 0L) {
                            throw new UnsupportedOperationException();
                        }

                        var10 = Integer.reverse(Integer.reverse(var9 ^ -962505105));
                    } catch (UnsupportedOperationException var18) {
                        var10 = var9 ^ -962505105 ^ 27949908 ^ 27949908;
                    }

                    var11 -= 2;
                    break;
                case -1261108908:
                    int var70 = (Integer.rotateLeft(408669849 ^ var9, 6) + -142892094) * 408669849;
                    var70 = (int)(-2672498645708510385L ^ var9 ^ 4339362389430900739L);
                    var10 = (int)(var9 ^ 1382051252 ^ 3168402620057411658L ^ 3168402620057411658L);
                    var70 = Integer.rotateLeft(1929672616 ^ var9, 17) + -236446573;

                    try {
                        var11 += 4;
                        var10 = (var9 ^ -962505105) + 2113919930 - 2113919930;
                    } catch (NoSuchElementException var14) {
                        var10 = var9 ^ -962505105 ^ 1977301975 ^ 1977301975;
                    }

                    var11++;
                    break;
                case -1230265489:
                    int var68 = Integer.rotateRight(-1916763222 ^ var9, 4) + 783126737;
                    var10 = (var9 ^ -1835734449) + 1422046552 - 1422046552;
                    var68 = (Integer.rotateRight(1156663358 ^ var9, 11) - 1570070205) * 1156663359;

                    try {
                        var10 = (var9 ^ -962505105) + -171632385 - -171632385;
                    } catch (IllegalStateException var17) {
                        var10 = (int)(var9 ^ -962505105 ^ 118576739656348748L ^ 118576739656348748L);
                    }
                    break;
                case -962505105:
                    int var66 = (Integer.rotateRight(1792459039 ^ var9, 16) - -195100164) * 1792459039;
                    if (var0 != null) {
                        try {
                            var11 += 5;
                            if ((1027445055244670535L ^ var9 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var10 = var9 ^ -826145051;
                        } catch (UnsupportedOperationException var19) {
                            var10 = var9 ^ -826145051;
                        }

                        var11++;
                    } else {
                        var10 = var9 ^ 1482859895 ^ -357894910 ^ -357894910;
                        var66 = (Integer.rotateRight(313731771 ^ var9, 5) + 1208994784) * 313731771;
                        var10 = var9 ^ -110371053;
                    }
                    break;
                case -826145051:
                    int var64 = Integer.rotateRight(-1649309526 ^ var9, 6) + 484256721;
                    class_243 var1 = mc.field_1724.method_19538().method_1031(0.0, id_7802(mc.field_1724, id_7803(mc.field_1724)), 0.0);
                    var2 = (float)(var0.field_1352 - var1.field_1352);
                    var3 = (float)(var0.field_1351 - var1.field_1351);
                    var4 = (float)(var0.field_1350 - var1.field_1350);
                    var5 = (float)Math.sqrt(var2 * var2 + var4 * var4);
                    var6 = (float)(Math.toDegrees(Math.atan2(var4, var2)) - Double.longBitsToDouble(7012211339299178163L ^ 2379836910083557043L));
                    var7 = (float)(-id_7801(Math.atan2(var3, var5)));
                    var8 = new Cls_356(var6, var7);
                    var10 = Integer.reverse(Integer.reverse(var9 ^ 1234665595));
                    var64 = (Integer.rotateRight(-1758361066 ^ var9, 5) - 1398626277) * -1758361065;
                    var10 = (int)(var9 ^ -372210136 ^ -4193677804245022206L ^ -4193677804245022206L);
                    break;
                case -665200959:
                    int var61 = (Integer.rotateLeft(-2004303279 ^ var9, 4) + -1930615030) * -2004303279;
                    var61 = (int)(5348706719236418383L ^ var9 ^ 2713562923950225829L);
                    var10 = (int)(var9 ^ -1856651399 ^ -2943136631155936676L ^ -2943136631155936676L);
                    var61 = (Integer.rotateLeft(1532678032 ^ var9, 14) + 341623211) * 1532678033;
                    var10 = var9 ^ -962505105 ^ 997990219 ^ 997990219;
                    var11 += 2;
                    break;
                case -372210136:
                    return var8;
                case -191967720:
                    int var58 = (Integer.rotateLeft(-1041445744 ^ var9, 11) + -2146802517) * -1041445743;
                    var10 = var9 ^ 1281987524;
                    var58 = Integer.rotateRight(2118505958 ^ var9, 18) - 1322419733;
                    var58 = (int)(5379715750579469117L ^ var9 ^ -3422437705976563584L);
                    var10 = var9 ^ -962505105;
                    break;
                case -110371053:
                    int var56 = (Integer.rotateRight(1836042546 ^ var9, 16) + 1155988553) * 1836042547;
                    var8 = Cls_356.id_6260;
                    var10 = var9 ^ -372210136 ^ -104775138 ^ -104775138;
                    var56 = (Integer.rotateLeft(-1341675364 ^ var9, 9) - 1430981151) * -1341675363;
                    var11 -= 4;
                    break;
                case 167236020:
                    int var50 = Integer.rotateLeft(860346989 ^ var9, 9) - 974197358;
                    var50 = (int)(-1011774653660337329L ^ var9 ^ 1571900418411744827L);
                    var10 = var9 ^ 117063629 ^ 1706892420 ^ 1706892420;
                    var50 = (Integer.rotateLeft(1431546909 ^ var9, 13) - 1501525694) * 1431546909;
                    var50 = (int)(-7502713167092061361L ^ var9 ^ -490748210923929069L);
                    var10 = (int)(var9 ^ -962505105 ^ 3195197572326585777L ^ 3195197572326585777L);
                    var50 = (Integer.rotateLeft(-2040831787 ^ var9, 3) - 1231968518) * -2040831787;
                    var50 = (int)(4965727560648682319L ^ var9 ^ 6962709172374283266L);
                    break;
                case 1013282563:
                    int var48 = (Integer.rotateRight(-1297594085 ^ var9, 9) + -1497466496) * -1297594085;
                    var10 = var9 ^ 1791367013 ^ -1609144328 ^ -1609144328;
                    var48 = Integer.rotateRight(594557674 ^ var9, 7) + 1324663185;

                    try {
                        if ((-9059319922459038541L ^ var9 | 1L) == 0L) {
                            throw new IllegalStateException();
                        }

                        var10 = (int)(var9 ^ -962505105 ^ 4862034538633674020L ^ 4862034538633674020L);
                    } catch (IllegalStateException var15) {
                        var10 = var9 ^ -962505105 ^ -1227545943 ^ -1227545943;
                    }
                    break;
                case 1073993795:
                    int var46 = Integer.rotateLeft(282365929 ^ var9, 5) + 236653682;
                    var46 = (int)(-3285901683035149489L ^ var9 ^ -4694858463074318051L);

                    try {
                        var11 += 4;
                        var10 = var9 ^ -962505105 ^ 176812722 ^ 176812722;
                    } catch (ArithmeticException var12) {
                        var10 = var9 ^ -962505105 ^ -551975249 ^ -551975249;
                    }

                    var11++;
                    break;
                case 1233711910:
                    int var45 = (Integer.rotateRight(-1362691205 ^ var9, 8) + 779490080) * -1362691205;

                    try {
                        var11 += 2;
                        if ((-3507325488793197847L ^ var9 | 1L) == 0L) {
                            throw new UnsupportedOperationException();
                        }

                        var10 = var9 ^ -962505105;
                    } catch (UnsupportedOperationException var13) {
                        var10 = Integer.reverse(Integer.reverse(var9 ^ -962505105));
                    }

                    var11 -= 2;
                    break;
                case 1652998484:
                    int var42 = Integer.rotateLeft(38703904 ^ var9, 3) + 1273065499;
                    var10 = (int)(var9 ^ -1933798299 ^ 9180219987114107894L ^ 9180219987114107894L);
                    var42 = Integer.rotateLeft(-495032371 ^ var9, 15) - 1907110158;
                    var42 = (int)(2363485937760267087L ^ var9 ^ 7967011889277955144L);

                    try {
                        var10 = var9 ^ -962505105 ^ 251032130 ^ 251032130;
                    } catch (NoSuchElementException var16) {
                        var10 = var9 ^ -962505105;
                    }

                    var11++;
                    break;
                case 1924567382:
                    int var38 = Integer.rotateLeft(-568245243 ^ var9, 14) - -362488874;
                    var38 = (int)(2059246981545782095L ^ var9 ^ 2954505504014570742L);
                    var10 = (var9 ^ -1603348708) + -1725137948 - -1725137948;
                    var38 = (Integer.rotateRight(-710631138 ^ var9, 13) - -481484323) * -710631137;
                    var38 = (int)(7851820643180525947L ^ var9 ^ 8645966832145101887L);
                    var10 = (int)(var9 ^ -962505105 ^ -4246452128937317721L ^ -4246452128937317721L);
                    var11 -= 2;
                    break;
                default:
                    int var10000 = (Integer.rotateLeft(-1817606724 ^ var9, 5) - -437989121) * -1817606723;
                    var10 = (var9 ^ -962505105) + -1467683692 - -1467683692;
            }
        }
    }

    private static float id_7806(float var0) {
        int var1 = 487369567;
        var1 = Integer.rotateLeft(var1 * -949350191, 27) ^ -944619148;
        int var2 = var1 ^ -727395834;
        if ((var2 ^ var1) != -727395834) {
            int var10000 = (-911705767 ^ var1) + -1225659244;
        }

        return class_3532.method_15393(var0);
    }

    public static boolean id_7807(class_243 var0, float var1) {
        try {
            int var5 = 1278237028;
            var5 = Integer.rotateLeft(var5 * 1596073857, 18) ^ 1980226145;
            var5 = Integer.rotateLeft(Float.floatToIntBits(var1) ^ var5, 29);
            int var6 = var5 ^ 1011428553;
            if ((var6 ^ var5) != 1011428553) {
                int var10000 = (1887008173 ^ var5) - -142291620;
            }

            if ((320 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var7) {
            throw null;
        }

        if (Cls_834.id_0025()) {
            throw null;
        }

        Cls_356 var2 = id_7805(var0);
        float var3 = id_7806(var2.id_4529() - mc.field_1724.method_36454());
        float var4 = Cls_736(var2.id_6263() - mc.field_1724.method_36455());
        return Math.abs(var3) <= var1 && Math.abs(var4) <= var1;
    }

    public static class_243 id_7808(class_1297 var0) {
        try {
            int var3 = 514339407;
            var3 = Integer.rotateLeft(var3 * -2069045631, 16) ^ -157924987;
            var3 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var3;
            int var4 = var3 ^ -575250580;
            if ((var4 ^ var3) != -575250580) {
                int var10000 = (-1021416157 ^ var3) + 1865341200;
            }

            if ((723 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var5) {
            throw null;
        }

        class_243 var1 = mc.field_1724.method_33571();
        class_238 var2 = var0.method_5829();
        return new class_243(
            Cls_312(var1.field_1352, var2.field_1323, var2.field_1320),
            id_4536(var1.field_1351, var2.field_1322, var2.field_1325),
            class_3532.method_15350(var1.field_1350, var2.field_1321, var2.field_1324)
        );
    }

    private static double id_4536(double var0, double var2, double var4) {
        int var6 = 128585926;
        var6 = Integer.rotateLeft(var6 * 149347403, 14) ^ 185238388;
        var6 = Integer.rotateRight((int)Double.doubleToLongBits(var2) ^ var6, 5);
        var6 = Integer.rotateRight((int)Double.doubleToLongBits(var4) ^ var6, 25);
        int var7 = var6 ^ -307187551;
        if ((var7 ^ var6) != -307187551) {
            int var10000 = (-367353753 ^ var6) + -1569837318;
        }

        return class_3532.method_15350(var0, var2, var4);
    }

    public static Cls_356 id_6030(class_241 var0) {
        int var1 = Cls_635.id_7798(-769749412);
        int var2 = var1 ^ -1091400566;
        if ((var2 ^ var1) != -1091400566) {
            int var10000 = (Integer.rotateRight(1827406550 ^ var1, 16) - 888272677) * 1827406551;
        }

        return new Cls_356(var0.field_1342, var0.field_1343);
    }

    public static Cls_356 Cls_002(Cls_356 var0, Cls_356 var1) {
        float var2 = class_3532.method_15393(var1.id_4529() - var0.id_4529());
        float var3 = class_3532.method_15393(var1.id_6263() - var0.id_6263());
        return new Cls_356(var2, var3);
    }
}
