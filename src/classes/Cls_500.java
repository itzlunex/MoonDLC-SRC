package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.NoSuchElementException;
import java.util.function.Predicate;
import net.minecraft.class_1713;
import net.minecraft.class_1792;
import net.minecraft.class_1799;

public abstract class Cls_500 implements Cls_412 {
    private static final int id_8399 = -1940631151;
    private static final int id_8400 = -234614513;
    private static final int lo4c05u1cj = 762438369;
    private static final int it52om99v = 1969741526;



    public boolean id_3379(Predicate var1) {
        int var2 = id_6466.Cls_379(-21440711);
        int var3 = var2 ^ 550312307;
        if ((var3 ^ var2) != 550312307) {
            int var10000 = Integer.rotateRight(-562704822 ^ var2, 14) + -190735823;
        }

        return var1.test(this.Cls_184());
    }

    public class_1792 id_8401() {
        int var1 = -1124986089;
        var1 = Integer.rotateLeft(var1 * -1451146589, 10) ^ 1494466792;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -1487911084;
        if ((var2 ^ var1) != -1487911084) {
            int var10000 = (463623235 ^ var1) - -2141799235;
        }

        return id_7539(this.Cls_184());
    }

    public boolean id_3381() {
        int var1 = id_6466.Cls_379(-2023325868);
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -1707964223;
        if ((var2 ^ var1) != -1707964223) {
            int var10000 = (Integer.rotateLeft(492107669 ^ var1, 6) - -1851286970) * 492107669;
            var10000 = (int)(-2313062779850527921L ^ var1 ^ 5629643682672546333L);
        }

        return this.Cls_184().method_7960();
    }

    public abstract int Cls_649();

    public abstract class_1799 Cls_184();

    public int id_8402() {
        int var1 = 293764560;
        var1 = Integer.rotateLeft(var1 * -1120512933, 9) ^ 558183290;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 10);
        int var2 = var1 ^ -338668636;
        if ((var2 ^ var1) != -338668636) {
            int var10000 = (-95277452 ^ var1) + -899025099;
        }

        return mc.field_1724 != null && mc.field_1724.field_7512 != null ? mc.field_1724.field_7512.field_7763 : 0;
    }

    private static CallSite id_8403(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 162297390;
            var15 = Integer.rotateLeft(var15 * -1435388965, 9) ^ 1416137053;
            var15 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var15;
            var15 = Integer.rotateLeft(var4 ^ var15, 26);
            int var16 = var15 ^ -1837921338;
            if ((var16 ^ var15) != -1837921338) {
                int var10000 = (-1679819288 ^ var15) + -590019701;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateLeft(var4 ^ id_8399 ^ var1.hashCode() ^ var5 + id_8400 ^ var8 * -1735627565 ^ id_8399, 27) ^ id_8400);
            }

            String[] var9 = id_8404(new String(var7));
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

    public void id_6967() {
        int var1 = 1635571715;
        var1 = Integer.rotateLeft(var1 * -750601243, 23) ^ -250374897;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 15);
        int var2 = var1 ^ -1167230472;
        if ((var2 ^ var1) != -1167230472) {
            int var10000 = (-619601413 ^ var1) + 2016761446;
        }

        id_3873.id_5789(this);
    }

    private static boolean id_1490() {
        int var0 = id_6466.Cls_379(1824143328);
        int var1 = var0 ^ -619767362;
        if ((var1 ^ var0) != -619767362) {
            int var10000 = (Integer.rotateRight(-1212862882 ^ var0, 9) - 1129200797) * -1212862881;
        }

        return Cls_834.id_0021();
    }

    private static String[] id_8404(String var0) {
        int var1 = -718210975;
        var1 = Integer.rotateLeft(var1 * 820177119, 21) ^ -385728171;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 378421021;
        if ((var2 ^ var1) != 378421021) {
            int var10000 = (-1010907268 ^ var1) + 667429624;
        }

        return var0.split("\u0006\u0016", -1);
    }

    private static class_1792 id_7539(class_1799 var0) {
        int var1 = 1954980515;
        var1 = Integer.rotateLeft(var1 * 1327689163, 15) ^ -409394834;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 1447611846;
        if ((var2 ^ var1) != 1447611846) {
            int var10000 = (583954277 ^ var1) - -1498587284;
        }

        return var0.method_7909();
    }

    public boolean Cls_539(class_1792 var1) {
        int var2 = 704196942;
        var2 = Integer.rotateLeft(var2 * 744823381, 27) ^ 1255295987;
        var2 = Integer.rotateLeft(System.identityHashCode(this) ^ var2, 8);
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ -1227947322;
        if ((var3 ^ var2) != -1227947322) {
            int var10000 = (-1623837816 ^ var2) - 222173123;
        }

        if (!id_1490()) {
            Cls_834.id_0022();
        }

        return id_8405(this).method_7909() == var1;
    }

    public void id_8406() {
        int var3 = 0;
        int var1 = -1742581485;
        var1 = Integer.rotateLeft(var1 * -1093885151, 19) ^ -662589392;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 18);
        int var2 = var1 ^ -2032042718;

        while (true) {
            var3 = var2 ^ var1;
            if (var3 > -213351958) {
                if (var3 > 553621837) {
                    if (var3 > 1238134351) {
                        if (var3 == 1631370859) {
                            int var32 = (Integer.rotateLeft(-1900075532 ^ var1, 4) - 1300445127) * -1900075531;

                            try {
                                var3 += 3;
                                if ((-6891591210684283935L ^ var1 | 1L) == 0L) {
                                    throw new NoSuchElementException();
                                }

                                var2 = (var1 ^ -2032042718) + -971727361 - -971727361;
                            } catch (NoSuchElementException var4) {
                                var2 = Integer.reverse(Integer.reverse(var1 ^ -2032042718));
                            }

                            var3 -= 3;
                            continue;
                        }

                        if (var3 == 2025842148) {
                            int var30 = (Integer.rotateLeft(-863213928 ^ var1, 12) + -916583517) * -863213927;
                            mc.field_1761.method_2906(id_8407(this), this.Cls_649(), 0, class_1713.field_7790, mc.field_1724);
                            var2 = var1 ^ 252172464 ^ 736667463 ^ 736667463;
                            var30 = Integer.rotateLeft(2046422092 ^ var1, 18) - -912180113;
                            var3 -= 4;
                            continue;
                        }

                        int var10000 = (Integer.rotateLeft(-178621967 ^ var1, 17) + -1169069206) * -178621967;
                        var10000 = (int)(4028715934617496399L ^ var1 ^ 4821247549559652864L);
                    } else {
                        if (var3 == 580702020) {
                            int var36 = (Integer.rotateLeft(1464019357 ^ var1, 13) - -1786795714) * 1464019357;
                            var36 = (int)(-7642177970738238641L ^ var1 ^ -995151369189423566L);
                            var2 = var1 ^ 1909121204;
                            var36 = Integer.rotateRight(-1048440821 ^ var1, 11) + 1931317392;
                            var2 = (var1 ^ -2032042718) + 631614697 - 631614697;
                            var3 -= 4;
                            continue;
                        }

                        if (var3 == 1238134351) {
                            int var34 = (Integer.rotateLeft(2031182968 ^ var1, 18) + -1384592957) * 2031182969;
                            var34 = (int)(-4775430513207819437L ^ var1 ^ 8867317102638323365L);
                            var2 = Integer.reverse(Integer.reverse(var1 ^ -2032042718));
                            var3 += 2;
                            continue;
                        }

                        int var33 = Integer.rotateRight(-377598738 ^ var1, 16) - 1252585485;
                    }
                } else {
                    if (var3 == 252172464) {
                        int var47 = Integer.rotateRight(-485296821 ^ var1, 15) + -2086055088;
                        return;
                    }

                    if (var3 == 273187468) {
                        int var43 = (Integer.rotateLeft(1896698201 ^ var1, 17) + -1258653438) * 1896698201;
                        var43 = (int)(-5494392214738638001L ^ var1 ^ 268108326288018094L);
                        var2 = Integer.reverse(Integer.reverse(var1 ^ 1486912390));
                        var43 = Integer.rotateRight(1097364810 ^ var1, 11) + -268184783;
                        var43 = (int)(7518186175005597435L ^ var1 ^ 1264583918834777466L);
                        var2 = var1 ^ -2032042718 ^ 345368186 ^ 345368186;
                        var3 += 4;
                        continue;
                    }

                    if (var3 == 553621837) {
                        int var39 = (Integer.rotateLeft(213409297 ^ var1, 4) + -1901001910) * 213409297;
                        var39 = (int)(-3599800879691797681L ^ var1 ^ 2101073374627770820L);
                        var2 = Integer.reverse(Integer.reverse(var1 ^ 687316324));
                        var39 = Integer.rotateLeft(561798724 ^ var1, 7) - 309135735;
                        if (!id_6466.UpwardPearlModule(var1, -476794970)) {
                            var39 = Integer.rotateLeft(1702220420 ^ var1, 15) - 1302469943;
                        }

                        var2 = var1 ^ -2032042718;
                        var3 += 5;
                        continue;
                    }
                }
            } else if (var3 > -1706906547) {
                if (var3 > -1626434322) {
                    if (var3 == -618150583) {
                        int var50 = Integer.rotateLeft(739120136 ^ var1, 8) + 1511132211;
                        var2 = (int)(var1 ^ -1876252309 ^ -7887557836414758858L ^ -7887557836414758858L);
                        var50 = Integer.rotateLeft(1087430276 ^ var1, 11) - -576155337;
                        if (!id_6466.UpwardPearlModule(var1, -1169616091)) {
                            var50 = Integer.rotateRight(1017671175 ^ var1, 10) - 1556279828;
                        }

                        var2 = var1 ^ -2032042718 ^ 1059400089 ^ 1059400089;
                        continue;
                    }

                    if (var3 == -213351958) {
                        int var49 = Integer.rotateRight(804885935 ^ var1, 8) - -745095316;

                        try {
                            var3 -= 2;
                            if ((5834370240459363913L ^ var1 | 1L) == 0L) {
                                throw new IllegalArgumentException();
                            }

                            var2 = (int)(var1 ^ -2032042718 ^ 5983315364707515799L ^ 5983315364707515799L);
                        } catch (IllegalArgumentException var8) {
                            var2 = Integer.reverse(Integer.reverse(var1 ^ -2032042718));
                        }

                        var3 -= 3;
                        continue;
                    }

                    int var48 = Integer.rotateRight(942743019 ^ var1, 10) + -766493008;
                } else {
                    if (var3 == -1684992341) {
                        int var54 = Integer.rotateRight(1878182790 ^ var1, 16) - -1832631179;

                        try {
                            var3 -= 3;
                            var2 = (var1 ^ -2032042718) + 1982468122 - 1982468122;
                        } catch (UnsupportedOperationException var5) {
                            var2 = (int)(var1 ^ -2032042718 ^ -2713627777370887025L ^ -2713627777370887025L);
                        }

                        var3 += 5;
                        continue;
                    }

                    if (var3 == -1626434322) {
                        int var53 = Integer.rotateRight(1669664195 ^ var1, 15) + 293226968;

                        try {
                            var3 += 2;
                            if ((-1405801704794710883L ^ var1 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var2 = (int)(var1 ^ -2032042718 ^ -673090899693313453L ^ -673090899693313453L);
                        } catch (ArithmeticException var7) {
                            var2 = (int)(var1 ^ -2032042718 ^ 509298778240237642L ^ 509298778240237642L);
                        }
                        continue;
                    }
                }
            } else {
                if (var3 == -2032042718) {
                    int var63 = (Integer.rotateRight(1084969563 ^ var1, 11) + -652437440) * 1084969563;
                    if (mc.field_1761 == null) {
                        var2 = (var1 ^ 252172464) + -713267330 - -713267330;
                        var3 -= 4;
                    } else {
                        if (!id_6466.UpwardPearlModule(var1, -1024212403)) {
                            var63 = Integer.rotateLeft(-1169414231 ^ var1, 10) + -1818858318;
                            var63 = (int)(8718557198052289359L ^ var1 ^ -1272122746272654292L);
                        }

                        var2 = (var1 ^ 2025842148) + 912021578 - 912021578;
                        var3 += 2;
                    }
                    continue;
                }

                if (var3 == -2028756986) {
                    int var59 = Integer.rotateRight(986641827 ^ var1, 10) + 594370040;
                    var2 = var1 ^ -963060623 ^ -148505959 ^ -148505959;
                    var59 = (Integer.rotateLeft(-1485222824 ^ var1, 7) + 1275977187) * -1485222823;
                    var2 = (var1 ^ -2032042718) + 599027074 - 599027074;
                    var59 = Integer.rotateLeft(1264983529 ^ var1, 12) + 633028210;
                    var59 = (int)(-8514983271668061361L ^ var1 ^ -7288931848439677320L);
                    continue;
                }

                int var55 = Integer.rotateRight(40337643 ^ var1, 3) + 1323711408;
                if (var3 == -1706906547) {
                    var55 = (Integer.rotateLeft(879441969 ^ var1, 9) + 1566141738) * 879441969;
                    var55 = (int)(-659330891481027761L ^ var1 ^ -3357289373745266590L);

                    try {
                        var3 += 2;
                        if ((-5497275501149929363L ^ var1 | 1L) == 0L) {
                            throw new NoSuchElementException();
                        }

                        var2 = Integer.reverse(Integer.reverse(var1 ^ -2032042718));
                    } catch (NoSuchElementException var6) {
                        var2 = (var1 ^ -2032042718) + -1688072505 - -1688072505;
                    }
                    continue;
                }
            }

            int var56 = (Integer.rotateRight(339998875 ^ var1, 5) + 2023275008) * 339998875;
            var2 = var1 ^ -2032042718;
        }
    }

    public void id_8408(Cls_500 var1) {
        int var2 = -1016241327;
        var2 = Integer.rotateLeft(var2 * -736852855, 9) ^ 100419450;
        var2 = Integer.rotateRight(System.identityHashCode(this) ^ var2, 8);
        int var3 = var2 ^ 1188817894;
        if ((var3 ^ var2) != 1188817894) {
            int var10000 = (-2051635017 ^ var2) - -453000504;
        }

        id_3873.id_8409(this, var1);
    }

    private static int id_8407(Cls_500 var0) {
        int var1 = 1528669822;
        var1 = Integer.rotateLeft(var1 * -476182613, 22) ^ -1682834471;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 15);
        int var2 = var1 ^ 108307210;
        if ((var2 ^ var1) != 108307210) {
            int var10000 = (1567163764 ^ var1) - -1500666869;
        }

        return var0.id_8402();
    }

    private static class_1799 id_8405(Cls_500 var0) {
        int var1 = -52690926;
        var1 = Integer.rotateLeft(var1 * 2003504553, 25) ^ 2081873572;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 3);
        int var2 = var1 ^ -36545445;
        if ((var2 ^ var1) != -36545445) {
            int var10000 = (17718345 ^ var1) + 1181227205;
        }

        return var0.Cls_184();
    }

    private static CallSite ymc4gldqa5e(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ lo4c05u1cj ^ var1.hashCode()) + var5 + it52om99v + var8 ^ lo4c05u1cj, 5) + it52om99v
                );
            }

            String[] var9 = fm7pxewxtuf0y(new String(var7));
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
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }

    private static String[] fm7pxewxtuf0y(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }
}
