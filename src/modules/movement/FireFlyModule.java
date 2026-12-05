package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.platform.GlStateManager.class_4534;
import com.mojang.blaze3d.platform.GlStateManager.class_4535;
import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.class_10142;
import net.minecraft.class_243;
import net.minecraft.class_286;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_2960;
import net.minecraft.class_3532;
import net.minecraft.class_4184;
import net.minecraft.class_4587;
import net.minecraft.class_9801;
import net.minecraft.class_293.class_5596;
import org.joml.Matrix4f;

@ModuleInfo(name = "FireFly", category = ModuleCategory.id_2773, desc = "Animated fireflies with glowing trails")
public class FireFlyModule extends ModuleBase {
    private static final long id_9686 = 8000L;
    private static final long id_7853 = 500L;
    private static final double id_7722 = 60.0;
    private static final int id_0260 = 20;
    private final Cls_366 id_3517 = new Cls_366(this, "Count")
        .id_0154(Float.intBitsToFloat(Integer.rotateLeft(808567081 ^ 874758441, 4)))
        .id_0155(Float.intBitsToFloat(Integer.reverse(971026076) ^ 2061698972))
        .id_0156(Float.intBitsToFloat(1278348035 ^ 219286275))
        .id_0157(Float.intBitsToFloat(-1817425954 + -1357137886));
    private final Cls_366 id_8934 = new Cls_366(this, "Speed")
        .id_0154(Float.intBitsToFloat(Integer.reverse(-274892610) ^ 1079145786))
        .id_0155(Float.intBitsToFloat(Integer.reverse(1911314844) ^ 110770062))
        .id_0156(Float.intBitsToFloat(-1309887712 ^ -1935638547))
        .id_0157(Float.intBitsToFloat(1589891149 ^ 1624918487));
    private final Cls_366 id_9687 = new Cls_366(this, "Spawn Radius")
        .id_0154(Float.intBitsToFloat(-158287173 + 1250903365))
        .id_0155(Float.intBitsToFloat(Integer.rotateLeft(-445295640 ^ -1049275447, 25)))
        .id_0156(Float.intBitsToFloat(1360864118 + -276636534))
        .id_0157(Float.intBitsToFloat(2104482231 - 1000855991));
    private final Cls_366 id_9688 = new Cls_366(this, "Trail ".concat("Length"))
        .id_0154(Float.intBitsToFloat(910075687 - -174151897))
        .id_0155(Float.intBitsToFloat(Integer.reverse(1033060102) ^ 584894908))
        .id_0156(1.0F)
        .id_0157(Float.intBitsToFloat(Integer.reverse(-600248240) ^ 1269767227));
    private final Cls_575 id_9689 = new Cls_575(this, "Color Mode");
    private final Cls_743 id_4371 = new Cls_743(this.id_9689, "Random");
    private final Cls_743 id_4790 = new Cls_743(this.id_9689, "Theme");
    private final Cls_743 id_7401 = new Cls_743(this.id_9689, "Custom");
    private final Cls_208 id_2252 = new Cls_208(this, "Custom Color", this::id_8878)
        .id_0303(
            new Cls_349(
                Float.intBitsToFloat(302961282 ^ 1366413954),
                Float.intBitsToFloat(-598775401 ^ -1624217193),
                Float.intBitsToFloat(Integer.reverse(1218171079) ^ -1602954990),
                Float.intBitsToFloat(Integer.reverse(-1145651053) ^ -1971556899)
            )
        );
    private final List<Cls_285> id_9690 = new ArrayList<>(Integer.reverse(-1651998153) ^ -331280235);
    private final class_2960 id_8988 = class_2960.method_60655("moondlc", "images/particle".concat("s/firefly.png"));
    private final Cls_255<Cls_024> id_9691 = this::id_9118;
    private final Cls_255<Cls_657> id_9692 = this::id_9693;
    private static final int id_9694 = -20082759;
    private static final int id_9695 = 1774576820;
    private static final int id_9696 = -747027549;
    private static final int id_9697 = -1533321563;
    private static final int iv4v505o9vh7u = 227049162;
    private static final int oglxragto93 = 1918140049;



    @Override
    public void nt() {
        int var1 = -27270123;
        var1 = Integer.rotateLeft(var1 * 182368295, 17) ^ -1670532260;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 1114570952;
        if ((var2 ^ var1) != 1114570952) {
            int var10000 = (-1137646371 ^ var1) - -1345016300;
        }

        this.id_9690.clear();
    }

    @Override
    public void nc() {
        int var1 = id_1079.id_8085(-1370469350);
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 41886948;
        if ((var2 ^ var1) != 41886948) {
            int var10000 = (Integer.rotateRight(-1406179074 ^ var1, 8) - -568633859) * -1406179073;
        }

        this.id_9690.clear();
    }

    private static CallSite Cls_555(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -1030501816;
            var15 = Integer.rotateLeft(var15 * -594658193, 10) ^ -308984003;
            var15 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var15, 16);
            var15 = (var2 != null ? System.identityHashCode(var2) : 0) ^ var15;
            int var16 = var15 ^ -727264783;
            if ((var16 ^ var15) != -727264783) {
                int var10000 = (372579257 ^ var15) + 42392451;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ id_9696 ^ var1.hashCode()) + var5 + id_9697 + var8 ^ id_9696, 5) + id_9697);
            }

            String[] var9 = id_9698(new String(var7));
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
        } catch (Throwable var17) {
            throw new BootstrapMethodError(var17);
        }
    }

    private static double id_9699(long var0) {
        int var2 = 211071615;
        var2 = Integer.rotateLeft(var2 * 1197423865, 12) ^ 48337436;
        var2 = Integer.rotateLeft((int)var0 ^ var2, 14);
        int var3 = var2 ^ -62737723;
        if ((var3 ^ var2) != -62737723) {
            int var10000 = (-254410566 ^ var2) + 1497891651;
        }

        return Double.longBitsToDouble(var0);
    }

    private static boolean id_6632() {
        int var0 = 1886845259;
        var0 = Integer.rotateLeft(var0 * -1996113503, 15) ^ 1888742904;
        int var1 = var0 ^ 1116748541;
        if ((var1 ^ var0) != 1116748541) {
            int var10000 = (853984182 ^ var0) - -668151855;
        }

        return Cls_834.id_0021();
    }

    private static void id_9700(
        class_287 var0,
        Matrix4f var1,
        double var2,
        double var4,
        double var6,
        float var8,
        float var9,
        float var10,
        float var11,
        float var12,
        float var13,
        float var14,
        float var15,
        float var16,
        float var17,
        float var18,
        float var19
    ) {
        float var20 = 0.0F;
        float var21 = 0.0F;
        float var22 = 0.0F;
        float var23 = 0.0F;
        int var26 = 0;
        int var24 = -1554175570;
        var24 = Integer.rotateLeft(var24 * 1729632873, 6) ^ 1813605514;
        var24 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var24;
        var24 = Integer.rotateLeft((int)Double.doubleToLongBits(var2) ^ var24, 15);
        int var25 = var24 - 31420897;

        while (true) {
            var26 = var24 - var25;
            if (var26 > -692805082) {
                if (var26 > 31420897) {
                    if (var26 > 353432901) {
                        if (var26 == 644309755) {
                            int var60 = (Integer.rotateLeft(160358392 ^ var24, 4) + 749387331) * 160358393;
                            var25 = Integer.reverse(Integer.reverse(var24 - 1365073137));
                            var60 = (Integer.rotateLeft(-1705161703 ^ var24, 6) + -1247160766) * -1705161703;
                            var60 = (int)(6408589439686470479L ^ var24 ^ 4123189607317183502L);

                            try {
                                if ((-4425146108079227287L ^ var24 | 1L) == 0L) {
                                    throw new ArithmeticException();
                                }

                                var25 = var24 - 31420897;
                            } catch (ArithmeticException var28) {
                                var25 = var24 - 31420897 + 430904824 - 430904824;
                            }

                            var26 += 3;
                            continue;
                        }

                        if (var26 == 1952564917) {
                            int var59 = Integer.rotateRight(838444615 ^ var24, 9) - 295223764;

                            try {
                                var26 += 4;
                                if ((800856249621394477L ^ var24 | 1L) == 0L) {
                                    throw new NoSuchElementException();
                                }

                                var25 = var24 - 31420897 + 127070185 - 127070185;
                            } catch (NoSuchElementException var27) {
                                var25 = var24 - 31420897 + -1877709166 - -1877709166;
                            }

                            var26 += 2;
                            continue;
                        }

                        int var10000 = (Integer.rotateRight(-196381258 ^ var24, 17) - -1719607227) * -196381257;
                    } else {
                        if (var26 == 256113379) {
                            int var64 = Integer.rotateRight(1886158415 ^ var24, 17) - -1585386804;
                            var64 = (int)(1149598481611651929L ^ var24 ^ -7060490660287761863L);
                            var25 = var24 - -863888769 + -2087546641 - -2087546641;
                            var64 = (int)(5047708676983169275L ^ var24 ^ -2456512619191655989L);
                            var25 = var24 - 31420897 + 315408431 - 315408431;
                            continue;
                        }

                        if (var26 == 353432901) {
                            int var63 = (Integer.rotateRight(240245174 ^ var24, 4) - -1069089723) * 240245175;
                            var20 = var9 * var13;
                            var21 = var9 * var12;
                            var22 = var8 * var11 + var21 * var10;
                            var23 = -var8 * var10 + var21 * var11;
                            var0.method_22918(var1, (float)var2 + var22, (float)var4 + var20, (float)var6 + var23)
                                .method_22913(var14, var15)
                                .method_22915(var16, var17, var18, var19);
                            return;
                        }
                    }
                } else {
                    if (var26 == -567097072) {
                        int var76 = Integer.rotateRight(-1192141301 ^ var24, 10) + 1771569808;
                        var25 = var24 - -439311406 + 346392797 - 346392797;
                        var76 = (Integer.rotateRight(523889302 ^ var24, 6) - -866056347) * 523889303;
                        var25 = Integer.reverse(Integer.reverse(var24 - 31420897));
                        var76 = (Integer.rotateRight(-2135673154 ^ var24, 3) - -1708113859) * -2135673153;
                        var26 += 3;
                        continue;
                    }

                    if (var26 == -261297741) {
                        int var71 = Integer.rotateLeft(-584239379 ^ var24, 14) - -858307090;
                        var71 = (int)(2278707956261645135L ^ var24 ^ -3688303946356911378L);
                        var25 = var24 - -854751780;
                        var71 = Integer.rotateLeft(1409679560 ^ var24, 13) + 823637875;
                        var71 = (int)(6589054373044609946L ^ var24 ^ -1052238476519204045L);
                        var25 = var24 - -1215084348 ^ -2106770473 ^ -2106770473;
                        var71 = (int)(1499185826063936852L ^ var24 ^ -6462277212554951603L);
                        var25 = var24 - 31420897 + 1987400708 - 1987400708;
                        var26 += 2;
                        continue;
                    }

                    if (var26 == 31420897) {
                        int var67 = (Integer.rotateLeft(-1369987471 ^ var24, 8) + 553305834) * -1369987471;
                        var67 = (int)(7846687048941759311L ^ var24 ^ -1303647943664241637L);
                        if (id_6632()) {
                            var67 = (int)(6736320168082505980L ^ var24 ^ -7894279061275470039L);
                            var25 = (int)(var24 - 353432901 ^ 6248431221383849413L ^ 6248431221383849413L);
                        } else {
                            var25 = var24 - 2079563609 + 1820630382 - 1820630382;
                            var67 = Integer.rotateLeft(-1445664248 ^ var24, 8) + -1792674253;
                            var25 = var24 - -1025483366 + 1222460865 - 1222460865;
                        }
                        continue;
                    }
                }
            } else if (var26 > -1376262355) {
                if (var26 > -846937437) {
                    if (var26 == -798952368) {
                        int var81 = Integer.rotateRight(-479769429 ^ var24, 15) + -1914705936;
                        var25 = (int)(var24 - -1973757886 ^ -2439238857067781052L ^ -2439238857067781052L);
                        var81 = (Integer.rotateRight(955062422 ^ var24, 10) - -384591515) * 955062423;
                        var81 = (int)(-7490540031782216930L ^ var24 ^ 9114976948464557513L);
                        var25 = Integer.reverse(Integer.reverse(var24 - 31420897));
                        var26 += 3;
                        continue;
                    }

                    if (var26 == -692805082) {
                        int var79 = Integer.rotateRight(1795777283 ^ var24, 16) + -92234600;
                        var25 = Integer.reverse(Integer.reverse(var24 - 31420897));
                        var79 = (Integer.rotateRight(-613090478 ^ var24, 14) + -1752691159) * -613090477;
                        var26++;
                        continue;
                    }
                } else {
                    if (var26 == -1025483366) {
                        int var89 = Integer.rotateRight(-184288478 ^ var24, 17) + -1344731047;
                        id_9701();
                        var89 = (int)(-7230338029554247150L ^ var24 ^ -6427287148319040896L);
                        var25 = var24 - 353432901 + 1966599998 - 1966599998;
                        var26 += 5;
                        continue;
                    }

                    if (var26 == -846937437) {
                        int var86 = (Integer.rotateLeft(1524045493 ^ var24, 14) - 74014502) * 1524045493;
                        var86 = (int)(-7465357912373400753L ^ var24 ^ -8331515162175955686L);
                        var25 = var24 - 356952519 ^ -592307461 ^ -592307461;
                        var86 = Integer.rotateRight(-701228821 ^ var24, 13) + -190012496;

                        try {
                            var26 += 2;
                            if ((7744706103326002313L ^ var24 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var25 = var24 - 31420897 + -877705510 - -877705510;
                        } catch (UnsupportedOperationException var29) {
                            var25 = Integer.reverse(Integer.reverse(var24 - 31420897));
                        }
                        continue;
                    }

                    int var84 = (Integer.rotateLeft(-444180071 ^ var24, 15) + -811435838) * -444180071;
                    var84 = (int)(2825155150683106127L ^ var24 ^ 1312943439838045112L);
                }
            } else {
                if (var26 == -1527287704) {
                    int var98 = Integer.rotateLeft(-2101032799 ^ var24, 3) + -634262854;
                    var98 = (int)(4645012886548441935L ^ var24 ^ 3479174860603206973L);
                    var25 = var24 - 1382762414 ^ 245205377 ^ 245205377;
                    var98 = (Integer.rotateLeft(-1598405004 ^ var24, 7) - 2062296903) * -1598405003;
                    var98 = (int)(7511877631454158404L ^ var24 ^ -1963786325736850002L);
                    var25 = (int)(var24 - -635042461 ^ 3819633271828166913L ^ 3819633271828166913L);
                    var98 = (int)(-4535786651704099582L ^ var24 ^ -5668874299715211318L);
                    var25 = var24 - 31420897 ^ 374728505 ^ 374728505;
                    var26++;
                    continue;
                }

                if (var26 == -1509157828) {
                    int var95 = Integer.rotateRight(690603946 ^ var24, 8) + 7130321;
                    var25 = var24 - -1477180169 + 2107422831 - 2107422831;
                    var95 = (Integer.rotateLeft(-1196817607 ^ var24, 10) + 1626604322) * -1196817607;
                    var95 = (int)(8797972105428003663L ^ var24 ^ -6379204723710797344L);
                    var25 = var24 - 31420897;
                    continue;
                }

                if (var26 == -1376262355) {
                    int var93 = Integer.rotateRight(-1187133501 ^ var24, 10) + 1926811608;
                    var25 = Integer.reverse(Integer.reverse(var24 - 1796603099));
                    var93 = (Integer.rotateLeft(-2018078312 ^ var24, 3) + 1937326243) * -2018078311;
                    var25 = var24 - 31420897;
                    continue;
                }
            }

            int var91 = Integer.rotateLeft(263601541 ^ var24, 4) - -345042346;
            var91 = (int)(-3673648976875951281L ^ var24 ^ -2738044424981825576L);
            var25 = Integer.reverse(Integer.reverse(var24 - 31420897));
        }
    }

    private void id_9693(Cls_657 var1) {
        int var2 = -1168412634;
        var2 = Integer.rotateLeft(var2 * -300176081, 21) ^ 1021336019;
        int var3 = var2 ^ -1886858025;
        if ((var3 ^ var2) != -1886858025) {
            int var10000 = (903062769 ^ var2) + -1140285737;
        }

        this.id_9702(var1.id_0335(), var1.id_0333());
    }

    private void id_9703() {
        if (mc.field_1724 != null && mc.field_1687 != null) {
            int var1 = (int)this.id_3517.id_0175();

            while (this.id_9690.size() > var1) {
                this.id_9690.removeFirst();
            }

            class_243 var2 = mc.field_1724.method_19538();
            float var3 = this.id_8934.id_0175();
            int var4 = (int)this.id_9688.id_0175();
            Iterator var5 = this.id_9690.iterator();

            while (var5.hasNext()) {
                Cls_285 var6 = (Cls_285)var5.next();
                if (var6.id_3865(var3, var4, var2)) {
                    var5.remove();
                }
            }

            while (this.id_9690.size() < var1) {
                this.id_9704();
            }
        } else {
            this.id_9690.clear();
        }
    }

    private boolean id_8878() {
        int var1 = -1501556873;
        var1 = Integer.rotateLeft(var1 * 1958197163, 13) ^ 1113151237;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -808915028;
        if ((var2 ^ var1) != -808915028) {
            int var10000 = (1766383835 ^ var1) + -1684236798;
        }

        return !this.id_7401.id_0328();
    }

    private void id_9118(Cls_024 var1) {
        int var2 = 526127161;
        var2 = Integer.rotateLeft(var2 * 329679715, 6) ^ -367594934;
        var2 = Integer.rotateLeft(System.identityHashCode(this) ^ var2, 15);
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ -252383340;
        if ((var3 ^ var2) != -252383340) {
            int var10000 = (-274137171 ^ var2) + 2089518168;
        }

        this.id_9703();
    }

    private void id_9705(
        class_287 var1, Matrix4f var2, Cls_285 var3, class_243 var4, float var5, float var6, float var7, float var8, int var9, float var10, float var11
    ) {
        double var12 = var3.id_5485.field_1352 + (var3.id_5486.field_1352 - var3.id_5485.field_1352) * var11 - var4.field_1352;
        double var14 = var3.id_5485.field_1351 + (var3.id_5486.field_1351 - var3.id_5485.field_1351) * var11 - var4.field_1351;
        double var16 = var3.id_5485.field_1350 + (var3.id_5486.field_1350 - var3.id_5485.field_1350) * var11 - var4.field_1350;
        id_6259(var1, var2, var12, var14, var16, var5, var6, var7, var8, 0.34F, this.id_9706(var9, var10 * 0.45F));
        id_6259(var1, var2, var12, var14, var16, var5, var6, var7, var8, 0.2F, this.id_9706(var9, var10));
        id_6259(var1, var2, var12, var14, var16, var5, var6, var7, var8, 0.09F, this.id_9706(16777215, var10));
    }

    private static void id_6259(
        class_287 var0, Matrix4f var1, double var2, double var4, double var6, float var8, float var9, float var10, float var11, float var12, int var13
    ) {
        int var18 = id_1079.id_8085(-635570703);
        var18 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var18, 13);
        var18 = (int)Double.doubleToLongBits(var4) ^ var18;
        int var19 = var18 ^ -1789259346;
        if ((var19 ^ var18) != -1789259346) {
            int var10000 = (Integer.rotateRight(1330111583 ^ var18, 12) - -1642969412) * 1330111583;
        }

        float var14 = (var13 >> 119547002 - 119546986 & 1976749393 + -1976749138) / Float.intBitsToFloat(id_9707(-1387998202) ^ 592716469);
        float var15 = (var13 >> -700887944 - -700887952 & Integer.rotateLeft(-826123659 ^ -1321051531, 9))
            / Float.intBitsToFloat(Integer.rotateLeft(1905928884 ^ 1905945035, 16));
        float var16 = (var13 & (id_7908(-1966101167) ^ -1967787090)) / Float.intBitsToFloat(-1534440442 + -1628130310);
        float var17 = (var13 >> -241000305 + 241000329 & 1645310364 - 1645310109) / id_9708(467217001 - -665179543);
        id_9700(var0, var1, var2, var4, var6, -var12, var12, var8, var9, var10, var11, 0.0F, 1.0F, var14, var15, var16, var17);
        Cls_150(var0, var1, var2, var4, var6, var12, var12, var8, var9, var10, var11, 1.0F, 1.0F, var14, var15, var16, var17);
        id_9700(var0, var1, var2, var4, var6, var12, -var12, var8, var9, var10, var11, 1.0F, 0.0F, var14, var15, var16, var17);
        id_9700(var0, var1, var2, var4, var6, -var12, -var12, var8, var9, var10, var11, 0.0F, 0.0F, var14, var15, var16, var17);
    }

    private void id_7209(class_287 var1, Matrix4f var2, Cls_285 var3, class_243 var4, float var5, float var6, float var7, float var8, int var9, float var10) {
        if (var3.id_1826.size() >= 2) {
            int var11 = var3.id_1826.size();
            int var12 = Math.max(1, (var11 + 20 - 1) / 20);
            int var13 = 0;

            for (class_243 var15 : var3.id_1826) {
                if (var13 % var12 != 0 && var13 != var11 - 1) {
                    var13++;
                } else {
                    float var16 = (float)(var13 + 1) / var11;
                    float var17 = var10 * var16 * 0.55F;
                    if (var17 > 0.01F) {
                        float var18 = 0.03F + 0.12F * var16;
                        id_6259(
                            var1,
                            var2,
                            var15.field_1352 - var4.field_1352,
                            var15.field_1351 - var4.field_1351,
                            var15.field_1350 - var4.field_1350,
                            var5,
                            var6,
                            var7,
                            var8,
                            var18,
                            this.id_9706(var9, var17)
                        );
                        if (var13 % 4 == 0 && var16 > 0.3F) {
                            for (int var19 = 0; var19 < 2; var19++) {
                                double var20 = var3.id_5482 * 31.0 + var13 * 17.0 + var19 * 91.0;
                                id_6259(
                                    var1,
                                    var2,
                                    var15.field_1352 - var4.field_1352 + Math.sin(var20) * 0.11,
                                    var15.field_1351 - var4.field_1351 + Math.cos(var20 * 1.37) * 0.08,
                                    var15.field_1350 - var4.field_1350 + Math.sin(var20 * 0.77) * 0.11,
                                    var5,
                                    var6,
                                    var7,
                                    var8,
                                    var18 * 0.45F,
                                    this.id_9706(var9, var17 * 0.55F)
                                );
                            }
                        }
                    }

                    var13++;
                }
            }
        }
    }

    private int id_3693(Cls_285 var1) {
        try {
            int var2 = 1242736675;
            var2 = Integer.rotateLeft(var2 * 119594575, 23) ^ -1267100199;
            var2 = Integer.rotateLeft(System.identityHashCode(this) ^ var2, 2);
            int var3 = var2 ^ 1426524398;
            if ((var3 ^ var2) != 1426524398) {
                int var10000 = (521511117 ^ var2) - 984064987;
            }

            if ((378 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var4) {
            throw null;
        }

        if (this.id_4790.id_0328()) {
            return id_9709().Cls_623();
        } else {
            return this.id_7401.id_0328() ? id_9710(id_5993(this.id_2252)) : var1.id_4814;
        }
    }

    private void id_9704() {
        try {
            int var20 = 2026094472;
            var20 = Integer.rotateLeft(var20 * 1210329159, 26) ^ -737550;
            var20 = Integer.rotateRight(System.identityHashCode(this) ^ var20, 29);
            int var21 = var20 ^ -79430632;
            if ((var21 ^ var20) != -79430632) {
                int var10000 = (-2088746096 ^ var20) - 102319727;
            }

            if ((109 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var22) {
            throw null;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        if (mc.field_1724 != null) {
            ThreadLocalRandom var1 = ThreadLocalRandom.current();
            double var2 = var1.nextDouble(Double.longBitsToDouble(-8402662736530514208L ^ -3785347218568913184L), this.id_9687.id_0175());
            double var4 = Math.toRadians(var1.nextDouble(0.0, Double.longBitsToDouble(-2757562447226401036L ^ -7364041178584641804L)));
            double var6 = -id_9711(var4) * var2;
            double var8 = Math.cos(var4) * var2;
            double var10 = var1.nextDouble(
                Double.longBitsToDouble(7997976575676321371L ^ -5842710979140055461L), Double.longBitsToDouble(-522532494063805299L ^ -5144351611652776819L)
            );
            double var12 = id_9712(this.id_8934);
            double var14 = Cls_525(var1.nextDouble(0.0, id_9699(7026827527377407192L ^ 2446244493876546776L)));
            double var16 = Math.toRadians(
                var1.nextDouble(
                    Double.longBitsToDouble(-5927972246497805719L ^ 7891886160041982569L),
                    Double.longBitsToDouble(-3184550056745131505L ^ -7786665925964357105L)
                )
            );
            class_243 var18 = new class_243(
                -Math.sin(var14) * Math.cos(var16) * var12,
                id_3844(var16) * var12 * Double.longBitsToDouble(6474611133731724452L ^ 7366323859951082660L),
                Math.cos(var14) * Math.cos(var16) * var12
            );
            class_243 var19 = mc.field_1724.method_19538().method_1031(var6, var10, var8);
            this.id_9690.add(new Cls_285(var19, var18, this.id_9690.size(), this.id_9713().getRGB()));
        }
    }

    private void id_9702(class_4587 var1, float var2) {
        if (!this.id_9690.isEmpty() && mc.field_1773 != null) {
            class_4184 var3 = mc.field_1773.method_19418();
            class_243 var4 = var3.method_19326();
            float var5 = (float)Math.toRadians(-var3.method_19330());
            float var6 = (float)Math.toRadians(var3.method_19329());
            float var7 = class_3532.method_15374(var5);
            float var8 = class_3532.method_15362(var5);
            float var9 = class_3532.method_15374(var6);
            float var10 = class_3532.method_15362(var6);
            Matrix4f var11 = var1.method_23760().method_23761();
            RenderSystem.enableBlend();
            RenderSystem.blendFunc(class_4535.SRC_ALPHA, class_4534.ONE);
            RenderSystem.enableDepthTest();
            RenderSystem.disableCull();
            RenderSystem.depthMask(false);
            RenderSystem.setShader(class_10142.field_53880);
            RenderSystem.setShaderTexture(0, this.id_8988);
            class_287 var12 = class_289.method_1348().method_60827(class_5596.field_27382, class_290.field_1575);

            for (Cls_285 var14 : this.id_9690) {
                float var15 = var14.id_5491();
                if (!(var15 <= 0.01F)) {
                    int var16 = this.id_3693(var14);
                    this.id_7209(var12, var11, var14, var4, var7, var8, var9, var10, var16, var15);
                    this.id_9705(var12, var11, var14, var4, var7, var8, var9, var10, var16, var15, var2);
                }
            }

            class_9801 var17 = var12.method_60794();
            if (var17 != null) {
                class_286.method_43433(var17);
            }

            RenderSystem.depthMask(true);
            RenderSystem.defaultBlendFunc();
            RenderSystem.enableCull();
            RenderSystem.enableDepthTest();
            RenderSystem.disableBlend();
        }
    }

    private Color id_9713() {
        Color var2 = null;
        int var5 = 0;
        int var3 = -1853155085;
        var3 = Integer.rotateLeft(var3 * -703401387, 27) ^ 1745182908;
        var3 = System.identityHashCode(this) ^ var3;
        int var4 = Integer.reverse(Integer.reverse((var3 ^ 636426366 ^ -1966905580) + -1966905580));

        while (true) {
            var5 = var4 - -1966905580 ^ -1966905580 ^ var3;
            if (var5 > 636426366) {
                if (var5 > 1148664129) {
                    if (var5 > 2059644562) {
                        if (var5 == 2060977444) {
                            int var41 = Integer.rotateLeft(112933000 ^ var3, 3) + -720799821;

                            try {
                                if ((-7844043232830453951L ^ var3 | 1L) == 0L) {
                                    throw new UnsupportedOperationException();
                                }

                                var4 = (var3 ^ 636426366 ^ -1966905580) + -1966905580;
                            } catch (UnsupportedOperationException var7) {
                                var4 = (int)((var3 ^ 636426366 ^ -1966905580) + -1966905580 ^ 1714080484658255742L ^ 1714080484658255742L);
                            }

                            var5 += 2;
                            continue;
                        }

                        if (var5 == 2090997056) {
                            int var10000 = Integer.rotateLeft(-875396471 ^ var3, 12) + -1294242350;
                            var10000 = (int)(675589096379575119L ^ var3 ^ -6622399103588778223L);

                            try {
                                var5 += 2;
                                if ((4815493738347028745L ^ var3 | 1L) == 0L) {
                                    throw new IllegalStateException();
                                }

                                var4 = (var3 ^ 636426366 ^ -1966905580) + -1966905580 + 163083071 - 163083071;
                            } catch (IllegalStateException var6) {
                                var4 = (var3 ^ 636426366 ^ -1966905580) + -1966905580;
                            }

                            var5 -= 5;
                            continue;
                        }
                    } else {
                        if (var5 == 1221221254) {
                            int var46 = (Integer.rotateLeft(447900924 ^ var3, 6) - 1073271231) * 447900925;
                            var4 = Integer.reverse(Integer.reverse((var3 ^ 711880773 ^ -1966905580) + -1966905580));
                            var46 = (Integer.rotateRight(1543917599 ^ var3, 14) - 690049788) * 1543917599;
                            var4 = (var3 ^ 174973332 ^ -1966905580) + -1966905580 + -1826768502 - -1826768502;
                            var46 = (Integer.rotateLeft(1837539865 ^ var3, 16) + 1202405442) * 1837539865;
                            var46 = (int)(-5822015068856587441L ^ var3 ^ -1929648291868773447L);
                            var4 = (var3 ^ 636426366 ^ -1966905580) + -1966905580 + -1921853388 - -1921853388;
                            var5 += 2;
                            continue;
                        }

                        if (var5 == 2059644562) {
                            int var43 = Integer.rotateLeft(-363991611 ^ var3, 16) - 1674406422;
                            var43 = (int)(2954154613677550415L ^ var3 ^ 8827199418105723951L);
                            var4 = (var3 ^ 310815384 ^ -1966905580) + -1966905580 + 761694186 - 761694186;
                            var43 = (Integer.rotateRight(1585193342 ^ var3, 14) - 1969597821) * 1585193343;

                            try {
                                if ((-2877874457074049305L ^ var3 | 1L) == 0L) {
                                    throw new IllegalStateException();
                                }

                                var4 = (var3 ^ 636426366 ^ -1966905580) + -1966905580 + -496434952 - -496434952;
                            } catch (IllegalStateException var9) {
                                var4 = (var3 ^ 636426366 ^ -1966905580) + -1966905580 ^ 542185126 ^ 542185126;
                            }

                            var5--;
                            continue;
                        }

                        int var42 = Integer.rotateLeft(-916147192 ^ var3, 12) + 1737452595;
                    }
                } else if (var5 > 804100232) {
                    if (var5 == 912727191) {
                        int var51 = Integer.rotateLeft(664341284 ^ var3, 7) - -807012201;
                        var4 = Integer.reverse(Integer.reverse((var3 ^ 816464564 ^ -1966905580) + -1966905580));
                        var51 = (Integer.rotateLeft(-623208428 ^ var3, 14) - -2066347609) * -623208427;
                        var4 = (var3 ^ 636426366 ^ -1966905580) + -1966905580 + 7361247 - 7361247;
                        continue;
                    }

                    if (var5 == 1148664129) {
                        return var2;
                    }

                    int var50 = Integer.rotateRight(-2039551294 ^ var3, 3) + 1271663801;
                } else {
                    if (var5 == 719673587) {
                        int var55 = Integer.rotateRight(185840066 ^ var3, 4) + 1539319225;
                        ThreadLocalRandom var1 = ThreadLocalRandom.current();
                        var2 = Color.getHSBColor(
                            var1.nextFloat(),
                            (float)var1.nextDouble(
                                Double.longBitsToDouble(8053707075878520656L ^ 5775051182142889674L), id_2193(-6314949789588250485L ^ -7515754639471655187L)
                            ),
                            1.0F
                        );
                        var4 = (var3 ^ 215320756 ^ -1966905580) + -1966905580 ^ -1176915575 ^ -1176915575;
                        var55 = Integer.rotateLeft(337749664 ^ var3, 5) + 1953549467;
                        var4 = (var3 ^ 1148664129 ^ -1966905580) + -1966905580;
                        var5 += 5;
                        continue;
                    }

                    if (var5 == 804100232) {
                        int var53 = Integer.rotateLeft(1783158085 ^ var3, 16) - -483429738;
                        var53 = (int)(-6270563775165437105L ^ var3 ^ 828806479895657509L);

                        try {
                            var5 += 4;
                            if ((-187408216017807723L ^ var3 | 1L) == 0L) {
                                throw new IllegalArgumentException();
                            }

                            var4 = Integer.reverse(Integer.reverse((var3 ^ 636426366 ^ -1966905580) + -1966905580));
                        } catch (IllegalArgumentException var8) {
                            var4 = (var3 ^ 636426366 ^ -1966905580) + -1966905580 + -536789809 - -536789809;
                        }

                        var5 += 4;
                        continue;
                    }
                }
            } else if (var5 > -1392108122) {
                if (var5 > -866129069) {
                    if (var5 == 376802196) {
                        int var60 = (Integer.rotateRight(1595424155 ^ var3, 14) + -2008214272) * 1595424155;
                        var4 = (var3 ^ 2084672485 ^ -1966905580) + -1966905580 ^ -1121556671 ^ -1121556671;
                        var60 = Integer.rotateRight(601471971 ^ var3, 7) + 1539006392;

                        try {
                            var4 = (int)((var3 ^ 636426366 ^ -1966905580) + -1966905580 ^ -5205431036621598941L ^ -5205431036621598941L);
                        } catch (IllegalArgumentException var10) {
                            var4 = (var3 ^ 636426366 ^ -1966905580) + -1966905580 + -2145545674 - -2145545674;
                        }

                        var5--;
                        continue;
                    }

                    if (var5 == 636426366) {
                        int var57 = Integer.rotateRight(1440965603 ^ var3, 13) + 1793505208;
                        if (!Cls_834.id_0025()) {
                            var4 = Integer.reverse(Integer.reverse((var3 ^ -1933499799 ^ -1966905580) + -1966905580));
                            var57 = Integer.rotateLeft(779181253 ^ var3, 8) - -1541940458;
                            var57 = (int)(-1385997112665904305L ^ var3 ^ 1765555202388685910L);
                            var4 = (var3 ^ 719673587 ^ -1966905580) + -1966905580 ^ 544659544 ^ 544659544;
                            var5++;
                        } else {
                            try {
                                var5 += 5;
                                if ((-5400696579766255531L ^ var3 | 1L) == 0L) {
                                    throw new NoSuchElementException();
                                }

                                var4 = (var3 ^ -866129069 ^ -1966905580) + -1966905580;
                            } catch (NoSuchElementException var12) {
                                var4 = Integer.reverse(Integer.reverse((var3 ^ -866129069 ^ -1966905580) + -1966905580));
                            }
                        }
                        continue;
                    }
                } else {
                    if (var5 == -1041386790) {
                        int var66 = Integer.rotateLeft(-1441359348 ^ var3, 8) - -1659222353;

                        try {
                            var5 += 3;
                            var4 = (var3 ^ 636426366 ^ -1966905580) + -1966905580 ^ 21992677 ^ 21992677;
                        } catch (ArithmeticException var11) {
                            var4 = (var3 ^ 636426366 ^ -1966905580) + -1966905580 + -1652157639 - -1652157639;
                        }

                        var5 -= 2;
                        continue;
                    }

                    if (var5 == -866129069) {
                        int var64 = (Integer.rotateLeft(-1211597483 ^ var3, 9) - 1168428166) * -1211597483;
                        var64 = (int)(8465310893894593359L ^ var3 ^ 6602421202184652580L);
                        throw null;
                    }

                    int var62 = (Integer.rotateLeft(216224369 ^ var3, 4) + -1813734678) * 216224369;
                    var62 = (int)(-3579802824766854321L ^ var3 ^ 425734313245946226L);
                }
            } else {
                if (var5 == -1924229806) {
                    int var79 = Integer.rotateRight(-1860154938 ^ var3, 5) - -1756983755;
                    var4 = (var3 ^ -248856133 ^ -1966905580) + -1966905580 + 116961791 - 116961791;
                    var79 = (Integer.rotateLeft(-1926242251 ^ var3, 4) - 489276838) * -1926242251;
                    var79 = (int)(5736827297274850127L ^ var3 ^ 7016752367902733035L);
                    var79 = (int)(5669627776738727444L ^ var3 ^ -2474201510245879668L);
                    var4 = (var3 ^ 2139284723 ^ -1966905580) + -1966905580;
                    var79 = (int)(-8724722117379671052L ^ var3 ^ -2045857310595702778L);
                    var4 = (var3 ^ 636426366 ^ -1966905580) + -1966905580;
                    var5 += 4;
                    continue;
                }

                if (var5 == -1520961495) {
                    int var77 = (Integer.rotateRight(428050099 ^ var3, 6) + 457895656) * 428050099;
                    var4 = Integer.reverse(Integer.reverse((var3 ^ -1544597764 ^ -1966905580) + -1966905580));
                    var77 = Integer.rotateRight(-887209566 ^ var3, 12) + -1660448295;
                    var4 = (var3 ^ 636426366 ^ -1966905580) + -1966905580 ^ -15116272 ^ -15116272;
                    continue;
                }

                int var67 = (Integer.rotateLeft(242907065 ^ var3, 4) + -986571102) * 242907065;
                var67 = (int)(-3690460733002945713L ^ var3 ^ 5654413480623092800L);
                if (var5 == -1392108122) {
                    var67 = (Integer.rotateLeft(-819046851 ^ var3, 12) - 452595870) * -819046851;
                    var67 = (int)(980931498411879247L ^ var3 ^ 968418068344190696L);
                    var4 = Integer.reverse(Integer.reverse((var3 ^ -836408598 ^ -1966905580) + -1966905580));
                    var67 = (Integer.rotateLeft(-497670891 ^ var3, 15) - 1825316038) * -497670891;
                    var67 = (int)(2370172308486941519L ^ var3 ^ -1504058127082197992L);
                    var67 = (int)(2835056453312181280L ^ var3 ^ -5416300930726894751L);
                    var4 = Integer.reverse(Integer.reverse((var3 ^ 1628085364 ^ -1966905580) + -1966905580));
                    var67 = (int)(8516113861920116527L ^ var3 ^ 6750616279414555023L);
                    var4 = (var3 ^ 636426366 ^ -1966905580) + -1966905580 ^ -1595717381 ^ -1595717381;
                    var5--;
                    continue;
                }
            }

            int var69 = Integer.rotateLeft(1945175589 ^ var3, 17) - 244145590;
            var69 = (int)(-5673506283855746225L ^ var3 ^ -5962621758179061930L);
            var4 = (int)((var3 ^ 636426366 ^ -1966905580) + -1966905580 ^ -7027454301225708797L ^ -7027454301225708797L);
        }
    }

    private int id_9706(int var1, float var2) {
        int var4 = -611294281;
        var4 = Integer.rotateLeft(var4 * -41189859, 20) ^ 936762496;
        var4 = System.identityHashCode(this) ^ var4;
        var4 = Integer.rotateLeft(var1 ^ var4, 25);
        int var5 = var4 ^ -93503444;
        if ((var5 ^ var4) != -93503444) {
            int var10000 = (570237851 ^ var4) + -1764353560;
        }

        int var3 = class_3532.method_15340(Math.round(var2 * Float.intBitsToFloat(-1048390869 + -2114179883)), 0, 1535638916 ^ 1535638907);
        return var3 << (Integer.reverse(-394431180) ^ 749649423) | var1 & -1101867277 - -1118644492;
    }

    private static float id_9712(Cls_366 var0) {
        int var1 = -383833018;
        var1 = Integer.rotateLeft(var1 * -2097330493, 3) ^ -462426838;
        int var2 = var1 ^ -1156570648;
        if ((var2 ^ var1) != -1156570648) {
            int var10000 = (1376718254 ^ var1) + -1695391820;
        }

        return var0.id_0175();
    }

    private static int id_7908(int var0) {
        int var1 = -884018491;
        var1 = Integer.rotateLeft(var1 * -805541263, 22) ^ -2054821889;
        var1 = var0 ^ var1;
        int var2 = var1 ^ -316895100;
        if ((var2 ^ var1) != -316895100) {
            int var10000 = (642933313 ^ var1) + -298383754;
        }

        return Integer.reverse(var0);
    }

    private static double Cls_525(double var0) {
        int var2 = id_1079.id_8085(-756658512);
        int var3 = var2 ^ 570446232;
        if ((var3 ^ var2) != 570446232) {
            int var10000 = Integer.rotateLeft(-253354200 ^ var2, 17) + 809198867;
        }

        return Math.toRadians(var0);
    }

    private static int id_9707(int var0) {
        int var1 = -478925616;
        var1 = Integer.rotateLeft(var1 * -1986625867, 7) ^ -991654282;
        var1 = var0 ^ var1;
        int var2 = var1 ^ 1474626951;
        if ((var2 ^ var1) != 1474626951) {
            int var10000 = (-1265555113 ^ var1) + 1596245408;
        }

        return Integer.reverse(var0);
    }

    private static void Cls_150(
        class_287 var0,
        Matrix4f var1,
        double var2,
        double var4,
        double var6,
        float var8,
        float var9,
        float var10,
        float var11,
        float var12,
        float var13,
        float var14,
        float var15,
        float var16,
        float var17,
        float var18,
        float var19
    ) {
        int var20 = 31632090;
        var20 = Integer.rotateLeft(var20 * -1865648449, 19) ^ -1917943940;
        var20 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var20;
        var20 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var20;
        int var21 = var20 ^ -1855399560;
        if ((var21 ^ var20) != -1855399560) {
            int var10000 = (-1869974622 ^ var20) - -1142260305;
        }

        id_9700(var0, var1, var2, var4, var6, var8, var9, var10, var11, var12, var13, var14, var15, var16, var17, var18, var19);
    }

    private static void id_9701() {
        int var0 = -775478894;
        var0 = Integer.rotateLeft(var0 * -1195845171, 14) ^ -1567628052;
        int var1 = var0 ^ 199669900;
        if ((var1 ^ var0) != 199669900) {
            int var10000 = (-635332322 ^ var0) + 32340358;
        }

        Cls_834.id_0022();
    }

    private static double id_9711(double var0) {
        int var2 = id_1079.id_8085(1269879469);
        int var3 = var2 ^ -1379166768;
        if ((var3 ^ var2) != -1379166768) {
            int var10000 = (Integer.rotateLeft(-428128387 ^ var2, 15) - -313833634) * -428128387;
            var10000 = (int)(2650906317439691599L ^ var2 ^ 3454405062652716098L);
        }

        return Math.sin(var0);
    }

    private static float id_9708(int var0) {
        int var1 = 1524908845;
        var1 = Integer.rotateLeft(var1 * -1469623929, 17) ^ -153136718;
        int var2 = var1 ^ -1805272114;
        if ((var2 ^ var1) != -1805272114) {
            int var10000 = (-830342941 ^ var1) + -839123932;
        }

        return Float.intBitsToFloat(var0);
    }

    private static Cls_349 id_5993(Cls_208 var0) {
        int var1 = -624813625;
        var1 = Integer.rotateLeft(var1 * -1588985037, 24) ^ -45378268;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -422039976;
        if ((var2 ^ var1) != -422039976) {
            int var10000 = (1008351135 ^ var1) + -1733933863;
        }

        return var0.id_0337();
    }

    private static int id_9710(Cls_349 var0) {
        int var1 = 152865092;
        var1 = Integer.rotateLeft(var1 * -346535203, 19) ^ -2119543525;
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 9);
        int var2 = var1 ^ 2128924885;
        if ((var2 ^ var1) != 2128924885) {
            int var10000 = (2012764561 ^ var1) + -1174956406;
        }

        return var0.Cls_623();
    }

    private static double id_2193(long var0) {
        int var2 = id_1079.id_8085(-542252092);
        var2 = Integer.rotateRight((int)var0 ^ var2, 21);
        int var3 = var2 ^ -812050225;
        if ((var3 ^ var2) != -812050225) {
            int var10000 = Integer.rotateRight(271907595 ^ var2, 5) + -87554672;
        }

        return Double.longBitsToDouble(var0);
    }

    private static String id_9714(String var0, int var1, int var2, int var3) {
        try {
            int var6 = -1938855093;
            var6 = Integer.rotateLeft(var6 * -1496807957, 27) ^ 1313854615;
            var6 = var1 ^ var6;
            var6 = Integer.rotateLeft(var2 ^ var6, 14);
            int var7 = var6 ^ 582923087;
            if ((var7 ^ var6) != 582923087) {
                int var10000 = (-1361979388 ^ var6) + -1555817110;
            }

            if ((149 & 0) != 0) {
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
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ 511314557 ^ var2 - var5) + id_9695, 26) ^ id_9694 + var5 * -2083241413);
        }

        return new String(var4);
    }

    private static double id_3844(double var0) {
        int var2 = -1873113899;
        var2 = Integer.rotateLeft(var2 * 1674885319, 21) ^ -1473332501;
        var2 = (int)Double.doubleToLongBits(var0) ^ var2;
        int var3 = var2 ^ -986485105;
        if ((var3 ^ var2) != -986485105) {
            int var10000 = (1433002586 ^ var2) - -879169647;
        }

        return Math.sin(var0);
    }

    private static Cls_349 id_9709() {
        int var0 = 1814623784;
        var0 = Integer.rotateLeft(var0 * 1257250323, 20) ^ -554820150;
        int var1 = var0 ^ -808028464;
        if ((var1 ^ var0) != -808028464) {
            int var10000 = (-1543601928 ^ var0) - -1354159869;
        }

        return Cls_312.AutoToolModule();
    }

    private static String[] id_9698(String var0) {
        int var5 = 1147664172;
        var5 = Integer.rotateLeft(var5 * -560705319, 11) ^ 1727712402;
        var5 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var5, 8);
        int var6 = var5 ^ -2083181998;
        if ((var6 ^ var5) != -2083181998) {
            int var10000 = (-944579202 ^ var5) + -57077584;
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

    private static String[] r14xjupai(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static CallSite frnyrzvwy8vtg(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8]
                        ^ Integer.reverse((var4 ^ iv4v505o9vh7u ^ var1.hashCode() ^ var5 + oglxragto93 + var8 * 1220038643) + iv4v505o9vh7u)
                        ^ oglxragto93
                );
            }

            String[] var9 = r14xjupai(new String(var7));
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
}
