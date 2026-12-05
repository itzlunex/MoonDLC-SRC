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
import java.util.NoSuchElementException;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.class_10142;
import net.minecraft.class_243;
import net.minecraft.class_286;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_2960;
import net.minecraft.class_4587;
import net.minecraft.class_746;
import net.minecraft.class_7833;
import net.minecraft.class_9801;
import net.minecraft.class_293.class_5596;
import org.joml.Matrix4f;
import us.movy.moondlc.Moondlc;

@ModuleInfo(name = "Comets", category = ModuleCategory.id_2773, desc = "Horizontal comet streaks flying across the sky")
public class CometsModule extends ModuleBase {
    private static CometsModule id_7382;
    private final Cls_366 id_0766 = new Cls_366(this, "Amount")
        .id_0154(1.0F)
        .id_0155(Float.intBitsToFloat(Integer.reverse(259646734) ^ 854564592))
        .id_0156(1.0F)
        .id_0157(Float.intBitsToFloat(-684871150 - -1775390190));
    private final Cls_366 id_10007 = new Cls_366(this, "Speed")
        .id_0154(Float.intBitsToFloat(1421234413 ^ 1807110381))
        .id_0155(Float.intBitsToFloat(1613631427 ^ 556666819))
        .id_0156(Float.intBitsToFloat(Integer.reverse(899189883) ^ -469904031))
        .id_0157(Float.intBitsToFloat(-112771989 + 1188610965));
    private final Cls_366 id_11348 = new Cls_366(this, "Lifetime")
        .id_0154(1.0F)
        .id_0155(Float.intBitsToFloat(230252966 + 867606106))
        .id_0156(Float.intBitsToFloat(Integer.rotateLeft(1243274099 ^ 1243273997, 23)))
        .id_0157(Float.intBitsToFloat(Integer.rotateLeft(-1119483759 ^ -1118429039, 10)));
    private final Cls_575 id_4980 = new Cls_575(this, "Direction");
    private final Cls_743 id_0417 = new Cls_743(this.id_4980, "North");
    private final Cls_743 id_4480 = new Cls_743(this.id_4980, "South");
    private final Cls_743 id_4882 = new Cls_743(this.id_4980, "East");
    private final Cls_743 id_9779 = new Cls_743(this.id_4980, "West");
    private final Cls_743 id_0680 = new Cls_743(this.id_4980, "North-East");
    private final Cls_743 id_7808 = new Cls_743(this.id_4980, "North-West");
    private final Cls_743 id_11349 = new Cls_743(this.id_4980, "South-East");
    private final Cls_743 id_0087 = new Cls_743(this.id_4980, "South-West");
    private final Cls_366 id_11350 = new Cls_366(this, "Base Height")
        .id_0154(Float.intBitsToFloat(Integer.reverse(1188214500) ^ 1741507426))
        .id_0155(Float.intBitsToFloat(1786423707 ^ 671787419))
        .id_0156(1.0F)
        .id_0157(Float.intBitsToFloat(Integer.reverse(-929363271) ^ -588195565));
    private final Cls_366 id_11153 = new Cls_366(this, "Height ".concat("Variance"))
        .id_0154(0.0F)
        .id_0155(Float.intBitsToFloat(Integer.rotateLeft(-1362616643 ^ -1396367683, 5)))
        .id_0156(Float.intBitsToFloat(277303963 + 779660645))
        .id_0157(Float.intBitsToFloat(Integer.rotateLeft(132842671 ^ 90899630, 30)));
    private final Cls_366 id_11351 = new Cls_366(this, "Spawn ".concat("Radius"))
        .id_0154(Float.intBitsToFloat(Integer.rotateLeft(126706007 ^ 60776791, 4)))
        .id_0155(Float.intBitsToFloat(-354482503 + 1472264519))
        .id_0156(1.0F)
        .id_0157(Float.intBitsToFloat(Integer.reverse(801695498) ^ 315036660));
    public final Cls_366 Cls_444 = new Cls_366(this, "Trail Length")
        .id_0154(Float.intBitsToFloat(Integer.reverse(1975999500) ^ 1889199022))
        .id_0155(Float.intBitsToFloat(-674692477 ^ -1788280189))
        .id_0156(1.0F)
        .id_0157(Float.intBitsToFloat(Integer.rotateLeft(-2083013830 ^ -2091670726, 7)));
    private final Cls_366 id_11352 = new Cls_366(this, "Trail Width")
        .id_0154(Float.intBitsToFloat(-384336255 - -1393318025))
        .id_0155(Float.intBitsToFloat(-1012649893 - -2062903615))
        .id_0156(Float.intBitsToFloat(Integer.rotateLeft(1735996388 ^ -1334638521, 16)))
        .id_0157(Float.intBitsToFloat(Integer.rotateLeft(49920074 ^ -1404966483, 27)));
    private final Cls_366 id_10367 = new Cls_366(this, "Head Size")
        .id_0154(Float.intBitsToFloat(-747847166 + 1804811774))
        .id_0155(Float.intBitsToFloat(Integer.rotateLeft(-1242618880 ^ -1310514176, 4)))
        .id_0156(Float.intBitsToFloat(853958133 ^ 208035317))
        .id_0157(Float.intBitsToFloat(Integer.reverse(74511771) ^ -1718677984));
    private final Cls_214 id_11353 = new Cls_214(this, "Head Glow").id_0305(true);
    private final Cls_366 id_8832 = new Cls_366(this, "Opacity")
        .id_0154(Float.intBitsToFloat(831272098 + 280742750))
        .id_0155(Float.intBitsToFloat(-295146062 ^ -1390973518))
        .id_0156(Float.intBitsToFloat(881976674 - -202250910))
        .id_0157(Float.intBitsToFloat(Integer.rotateLeft(1242902798 ^ 1522675982, 2)));
    private final Cls_214 Cls_642 = new Cls_214(this, "Theme Color").id_0305(true);
    private final Cls_208 id_5601 = new Cls_208(this, "Color", this::id_7572)
        .id_0303(
            new Cls_349(
                Float.intBitsToFloat(Integer.reverse(1381349987) ^ -2062177718),
                Float.intBitsToFloat(-1144253051 + -2020611461),
                Float.intBitsToFloat(-1723300781 + -1439269971),
                Float.intBitsToFloat(Integer.reverse(976876529) ^ -860840868)
            )
        );
    private final CopyOnWriteArrayList<Cls_176> id_11354 = new CopyOnWriteArrayList<>();
    private long id_4351 = 0L;
    private static class_2960 id_1511 = Moondlc.id("images/star.png");
    private static class_2960 id_11172 = Moondlc.id("images/bloom.png");
    private static final float id_5867 = 1.5707964F;
    private final Cls_255<Cls_024> id_2557 = this::id_11355;
    private final Cls_255<Cls_657> id_7134 = this::id_11356;
    private static final int id_9825 = 1998841418;
    private static final int id_8344 = -634657710;
    private static final int id_10862 = -1890962553;
    private static final int id_7429 = -356774786;
    private static final int askj0phkq = 15560897;
    private static final int i5f87oj1tjqj = -2067958904;

    public CometsModule() {
        id_7382 = this;
    }



    @Override
    public void nc() {
        int var1 = 1172673040;
        var1 = Integer.rotateLeft(var1 * 7967017, 23) ^ -1073131094;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 1964520884;
        if ((var2 ^ var1) != 1964520884) {
            int var10000 = (821929892 ^ var1) + -329071293;
        }

        this.id_11354.clear();
    }

    private static float id_10854(int var0) {
        int var1 = 231567868;
        var1 = Integer.rotateLeft(var1 * -1393066955, 23) ^ -1787891624;
        var1 = var0 ^ var1;
        int var2 = var1 ^ -1530396400;
        if ((var2 ^ var1) != -1530396400) {
            int var10000 = (-1459261204 ^ var1) - -1413417964;
        }

        return Float.intBitsToFloat(var0);
    }

    private static float id_8088(int var0) {
        int var1 = 556977717;
        var1 = Integer.rotateLeft(var1 * 909870531, 28) ^ -1933709935;
        int var2 = var1 ^ -1499259525;
        if ((var2 ^ var1) != -1499259525) {
            int var10000 = (-2020486322 ^ var1) + -1798844924;
        }

        return Float.intBitsToFloat(var0);
    }

    private static String[] id_8072(String var0) {
        int var1 = Cls_550.Cls_304(142449813);
        int var2 = var1 ^ 684196025;
        if ((var2 ^ var1) != 684196025) {
            int var10000 = Integer.rotateLeft(548772908 ^ var1, 7) - -94664561;
        }

        return var0.split("\u0001\u0011", -1);
    }

    private static CallSite id_11357(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 1184351257;
            var15 = Integer.rotateLeft(var15 * 937764391, 17) ^ 436421862;
            var15 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var15;
            var15 = (var2 != null ? System.identityHashCode(var2) : 0) ^ var15;
            int var16 = var15 ^ 1965850993;
            if ((var16 ^ var15) != 1965850993) {
                int var10000 = (867911016 ^ var15) - 555980321;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateLeft(var4 ^ id_10862 ^ var1.hashCode() ^ var5 + id_7429 ^ var8 * -795702391 ^ id_10862, 3) ^ id_7429);
            }

            String[] var9 = id_8072(new String(var7));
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

    private float id_11358() {
        if (this.id_0417.id_0328()) {
            return -1.0F;
        } else if (this.id_4480.id_0328()) {
            return 1.0F;
        } else if (this.id_4882.id_0328()) {
            return 0.0F;
        } else if (this.id_9779.id_0328()) {
            return 0.0F;
        } else if (this.id_0680.id_0328()) {
            return -0.7071F;
        } else if (this.id_7808.id_0328()) {
            return -0.7071F;
        } else if (this.id_11349.id_0328()) {
            return 0.7071F;
        } else {
            return this.id_0087.id_0328() ? 0.7071F : -1.0F;
        }
    }

    private static CallSite e2z7t1gmfzs(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateLeft(var4 ^ askj0phkq ^ var1.hashCode() ^ var5 + i5f87oj1tjqj ^ var8 * 721259037 ^ askj0phkq, 4) ^ i5f87oj1tjqj
                );
            }

            String[] var9 = bjudwwc4fs1e(new String(var7));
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

    private static String[] bjudwwc4fs1e(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private void id_11356(Cls_657 var1) {
        int var11 = -1442377558;
        var11 = Integer.rotateLeft(var11 * 1671951863, 18) ^ 1969439940;
        var11 = Integer.rotateLeft(System.identityHashCode(this) ^ var11, 18);
        int var12 = var11 ^ 506425051;
        if ((var12 ^ var11) != 506425051) {
            int var10000 = (-1272414607 ^ var11) + 675981510;
        }

        if (!this.id_11354.isEmpty()) {
            if (mc.method_1561() != null && mc.method_1561().field_4686 != null) {
                class_4587 var2 = var1.id_0335();
                var2.method_22903();

                try {
                    float var3 = var1.id_0333();
                    class_243 var4 = mc.method_1561().field_4686.method_19326();
                    RenderSystem.disableCull();
                    this.id_11359(var2, var3, var4);
                    RenderSystem.enableBlend();
                    RenderSystem.blendFunc(class_4535.SRC_ALPHA, class_4534.ONE);
                    RenderSystem.enableDepthTest();
                    RenderSystem.depthMask(false);
                    RenderSystem.setShaderTexture(0, id_11172);
                    RenderSystem.setShader(class_10142.field_53880);
                    class_287 var5 = class_289.method_1348().method_60827(class_5596.field_27382, class_290.field_1575);

                    for (Cls_176 var7 : this.id_11354) {
                        this.id_11360(var2, var5, var7, var3, var4);
                    }

                    class_9801 var17 = var5.method_60794();
                    if (var17 != null) {
                        class_286.method_43433(var17);
                    }

                    if (this.id_11353.id_0179()) {
                        RenderSystem.setShaderTexture(0, id_1511);
                        RenderSystem.setShader(class_10142.field_53880);
                        class_287 var18 = class_289.method_1348().method_60827(class_5596.field_27382, class_290.field_1575);

                        for (Cls_176 var9 : this.id_11354) {
                            this.id_11361(var2, var18, var9, var3, var4);
                        }

                        class_9801 var19 = var18.method_60794();
                        if (var19 != null) {
                            class_286.method_43433(var19);
                        }
                    }
                } catch (Exception var15) {
                    Moondlc.id_0872.error("Error rende".concat("ring Comets"), var15);
                } finally {
                    RenderSystem.depthMask(true);
                    RenderSystem.defaultBlendFunc();
                    RenderSystem.disableDepthTest();
                    RenderSystem.enableCull();
                    RenderSystem.disableBlend();
                    var2.method_22909();
                }
            }
        }
    }

    private void id_11362() {
        float var2 = 0.0F;
        float var3 = 0.0F;
        float var4 = 0.0F;
        float var5 = 0.0F;
        float var6 = 0.0F;
        float var7 = 0.0F;
        float var8 = 0.0F;
        float var9 = 0.0F;
        float var10 = 0.0F;
        double var11 = 0.0;
        double var13 = 0.0;
        double var15 = 0.0;
        float var17 = 0.0F;
        float var18 = 0.0F;
        float var19 = 0.0F;
        float var20 = 0.0F;
        float var22 = 0.0F;
        int var25 = 0;
        int var23 = -1176373157;
        var23 = Integer.rotateLeft(var23 * -292157611, 22) ^ 479320742;
        var23 = Integer.rotateRight(System.identityHashCode(this) ^ var23, 20);
        int var24 = (int)(-1896454912 * 275614767 + -618602417 ^ var23 ^ 1158096790201158874L ^ 1158096790201158874L);

        while (true) {
            var25 = ((var24 ^ var23) - -618602417) * -39372081;
            if (var25 > -649352771) {
                if (var25 > 1081559002) {
                    if (var25 > 1481798584) {
                        if (var25 == 1695568339) {
                            int var68 = (Integer.rotateRight(-1478479621 ^ var23, 7) + 1485016480) * -1478479621;
                            var24 = -1082357617 * 275614767 + -618602417 ^ var23 ^ 130460404 ^ 130460404;
                            var68 = Integer.rotateLeft(-906184568 ^ var23, 12) + 2046293939;
                            var24 = Integer.reverse(Integer.reverse(-415848421 * 275614767 + -618602417 ^ var23));
                            var68 = Integer.rotateLeft(1729738080 ^ var23, 15) + -2139449893;
                            var24 = -1896454912 * 275614767 + -618602417 ^ var23;
                            var25 -= 5;
                            continue;
                        }

                        if (var25 == 1793119538) {
                            int var10000 = (Integer.rotateLeft(-51081643 ^ var23, 18) - -1510286458) * -51081643;
                            var10000 = (int)(4487309710438230863L ^ var23 ^ -4782678655807925923L);

                            try {
                                if ((3263530585853718421L ^ var23 | 1L) == 0L) {
                                    throw new ArithmeticException();
                                }

                                var24 = Integer.reverse(Integer.reverse(-1896454912 * 275614767 + -618602417 ^ var23));
                            } catch (ArithmeticException var26) {
                                var24 = -1896454912 * 275614767 + -618602417 ^ var23;
                            }
                            continue;
                        }
                    } else {
                        if (var25 == 1219440337) {
                            int var76 = (Integer.rotateRight(-761163689 ^ var23, 13) - -2047993404) * -761163689;
                            var24 = -1896454912 * 275614767 + -618602417 ^ var23 ^ 1448366759 ^ 1448366759;
                            var76 = (Integer.rotateRight(-1004235938 ^ var23, 11) - -993298531) * -1004235937;
                            var25++;
                            continue;
                        }

                        if (var25 == 1481798584) {
                            int var71 = Integer.rotateLeft(-1067244916 ^ var23, 11) - 1348390447;
                            var24 = (int)(1714024680 * 275614767 + -618602417 ^ var23 ^ -76616425562338552L ^ -76616425562338552L);
                            var71 = (Integer.rotateLeft(201007165 ^ var23, 4) - 2009499294) * 201007165;
                            var71 = (int)(-3942463867466749105L ^ var23 ^ -2202116069324734654L);
                            var71 = (int)(-2040031116618119615L ^ var23 ^ 5221038405384956593L);
                            var24 = -34468097 * 275614767 + -618602417 ^ var23;
                            var71 = (int)(2028604330396432908L ^ var23 ^ -1966064772474497633L);
                            var24 = (int)(-1896454912 * 275614767 + -618602417 ^ var23 ^ 8670162331015687599L ^ 8670162331015687599L);
                            continue;
                        }
                    }
                } else {
                    if (var25 == -352323178) {
                        int var82 = (Integer.rotateRight(802955030 ^ var23, 8) - -804953371) * 802955031;
                        return;
                    }

                    if (var25 == -131626027) {
                        int var81 = (Integer.rotateLeft(1754577296 ^ var23, 16) + -1369434197) * 1754577297;
                        ThreadLocalRandom var1 = ThreadLocalRandom.current();
                        var2 = this.id_11351.id_1840();
                        var3 = this.id_11153.id_1840();
                        var4 = this.id_11350.id_1840();
                        var5 = this.id_11363();
                        var6 = this.id_11358();
                        var7 = -var6;
                        var8 = var5;
                        var9 = var1.nextFloat(-var2, var2);
                        var10 = var1.nextFloat(var2 * id_11364(422487793 ^ 666320747), var2);
                        var11 = mc.field_1724.method_23317() - var5 * var10 + var7 * var9;
                        var13 = id_5160(mc.field_1724) - var6 * var10 + var8 * var9;
                        var15 = mc.field_1724.method_23318() + var4 + id_11365(var1, -var3, var3);
                        var17 = this.id_10007.id_1840();
                        var18 = var5
                            * var17
                            * var1.nextFloat(id_2745(Integer.rotateLeft(561906974 ^ -889513009, 17)), Float.intBitsToFloat(-496952427 - -1538146452));
                        var19 = var6 * var17 * var1.nextFloat(id_8535(1944747002 ^ 1313451248), Float.intBitsToFloat(Integer.rotateLeft(506161782 ^ 593219214, 22)));
                        var20 = var1.nextFloat(Float.intBitsToFloat(-749726780 + -407699797), id_8088(Integer.reverse(2065969891) ^ -61917519));
                        Cls_349 var21 = this.id_4866(var1.nextInt(-649713374 + 649713734));
                        var22 = id_9130(this.id_11348) + var1.nextFloat(Float.intBitsToFloat(74940342 + -1165459382), id_10854(id_11366(499247967 ^ 501115743, 9)));
                        this.id_11354.add(new Cls_176(this, (float)var11, (float)var15, (float)var13, var18, var20, var19, var21, Math.max(1.0F, var22)));
                        return;
                    }

                    int var78 = Integer.rotateLeft(-1149558451 ^ var23, 10) - -1203329138;
                    var78 = (int)(8775703060775496527L ^ var23 ^ -2048993681994064318L);
                    if (var25 == 1081559002) {
                        var78 = Integer.rotateLeft(-79396888 ^ var23, 18) + 1906908243;
                        var24 = -1896454912 * 275614767 + -618602417 ^ var23;
                        var25 -= 2;
                        continue;
                    }
                }
            } else if (var25 > -1701103857) {
                if (var25 == -1073119255) {
                    int var90 = Integer.rotateRight(357857219 ^ var23, 5) + -1718083624;
                    var24 = Integer.reverse(Integer.reverse(678573275 * 275614767 + -618602417 ^ var23));
                    var90 = Integer.rotateLeft(1698164525 ^ var23, 15) - 1176737198;
                    var90 = (int)(-6375618159829521585L ^ var23 ^ 9173976589413180123L);
                    var24 = (-1896454912 * 275614767 + -618602417 ^ var23) + -1283740731 - -1283740731;
                    var25 -= 3;
                    continue;
                }

                if (var25 == -727671802) {
                    int var88 = Integer.rotateLeft(-445992083 ^ var23, 15) - -867608210;
                    var88 = (int)(2871076992551545679L ^ var23 ^ -4048591916546530719L);

                    try {
                        var25 -= 5;
                        if ((8772253994795110877L ^ var23 | 1L) == 0L) {
                            throw new ArithmeticException();
                        }

                        var24 = -1896454912 * 275614767 + -618602417 ^ var23 ^ -2140187325 ^ -2140187325;
                    } catch (ArithmeticException var27) {
                        var24 = (-1896454912 * 275614767 + -618602417 ^ var23) + 1468510816 - 1468510816;
                    }

                    var25++;
                    continue;
                }

                int var83 = (Integer.rotateRight(679752286 ^ var23, 8) - -329271139) * 679752287;
                if (var25 == -649352771) {
                    var83 = (Integer.rotateLeft(-768032011 ^ var23, 13) - 2034055910) * -768032011;
                    var83 = (int)(1191884658310441807L ^ var23 ^ 2657267928608115909L);
                    var24 = (1327058702 * 275614767 + -618602417 ^ var23) + -473586032 - -473586032;
                    var83 = Integer.rotateRight(661293579 ^ var23, 7) + -901491056;
                    var83 = (int)(3278025593673956266L ^ var23 ^ 4080555474308822826L);
                    var24 = Integer.reverse(Integer.reverse(-1896454912 * 275614767 + -618602417 ^ var23));
                    var25++;
                    continue;
                }
            } else {
                if (var25 == -1896454912) {
                    int var103 = Integer.rotateRight(643460046 ^ var23, 7) - -1454330579;
                    if (mc.field_1724 == null) {
                        var103 = (int)(6005372946928522980L ^ var23 ^ 4661778013005745023L);
                        var24 = -352323178 * 275614767 + -618602417 ^ var23;
                    } else {
                        try {
                            var25 -= 3;
                            var24 = (int)(-131626027 * 275614767 + -618602417 ^ var23 ^ 3428947877966416917L ^ 3428947877966416917L);
                        } catch (NoSuchElementException var29) {
                            var24 = (-131626027 * 275614767 + -618602417 ^ var23) + -691967613 - -691967613;
                        }

                        var25 += 3;
                    }
                    continue;
                }

                if (var25 == -1889291922) {
                    int var99 = (Integer.rotateLeft(561738193 ^ var23, 7) + 307259274) * 561738193;
                    var99 = (int)(-2032847551407527089L ^ var23 ^ 4803233151050082882L);
                    var24 = 697918779 * 275614767 + -618602417 ^ var23 ^ 1132632942 ^ 1132632942;
                    var99 = Integer.rotateLeft(223771013 ^ var23, 4) - -1579788714;
                    var99 = (int)(-3466408627226219697L ^ var23 ^ 5908866859569525272L);

                    try {
                        var25 -= 5;
                        if ((-7808533914832116133L ^ var23 | 1L) == 0L) {
                            throw new IllegalArgumentException();
                        }

                        var24 = (-1896454912 * 275614767 + -618602417 ^ var23) + -791350841 - -791350841;
                    } catch (IllegalArgumentException var28) {
                        var24 = (int)(-1896454912 * 275614767 + -618602417 ^ var23 ^ -6000100838302756679L ^ -6000100838302756679L);
                    }

                    var25--;
                    continue;
                }

                int var93 = Integer.rotateRight(-1065239698 ^ var23, 11) - 1410552205;
                if (var25 == -1701103857) {
                    var93 = Integer.rotateRight(-1214095825 ^ var23, 9) - 1090979564;
                    var93 = (int)(-3537533627763605051L ^ var23 ^ -5574949470389653503L);
                    var24 = (int)(-782648912 * 275614767 + -618602417 ^ var23 ^ -3324199077891656877L ^ -3324199077891656877L);
                    var93 = (int)(-5933713429586554243L ^ var23 ^ -7830332872058931553L);
                    var24 = -1896454912 * 275614767 + -618602417 ^ var23 ^ 1007727876 ^ 1007727876;
                    var25 -= 4;
                    continue;
                }
            }

            int var94 = Integer.rotateLeft(-2141094967 ^ var23, 3) + -1876190062;
            var94 = (int)(4815427671206193999L ^ var23 ^ 6239881432181319798L);
            var24 = -1896454912 * 275614767 + -618602417 ^ var23;
        }
    }

    private boolean id_7572() {
        int var1 = 154313311;
        var1 = Integer.rotateLeft(var1 * -926372723, 23) ^ 969890393;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 23);
        int var2 = var1 ^ 299192474;
        if ((var2 ^ var1) != 299192474) {
            int var10000 = (417854149 ^ var1) + 1324863377;
        }

        return this.Cls_642.id_0179();
    }

    private void id_11355(Cls_024 var1) {
        int var7 = 488735359;
        var7 = Integer.rotateLeft(var7 * 2123786349, 23) ^ -1878670754;
        var7 = System.identityHashCode(this) ^ var7;
        var7 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var7;
        int var8 = var7 ^ -1248928577;
        if ((var8 ^ var7) != -1248928577) {
            int var10000 = (-1464901952 ^ var7) - -1827595330;
        }

        if (mc.field_1724 != null && mc.field_1687 != null) {
            try {
                this.id_11354.removeIf(Cls_176::id_3363);
                long var2 = System.currentTimeMillis();
                if (var2 - this.id_4351 > (-5332778663581982110L ^ -5332778663581981964L)) {
                    this.id_4351 = var2;
                    int var4 = (int)this.id_0766.id_1840();
                    int var5 = Math.min(var4 - this.id_11354.size(), 2);

                    for (int var6 = 0; var6 < var5; var6++) {
                        this.id_11362();
                    }
                }

                for (Cls_176 var11 : this.id_11354) {
                    var11.Cls_722();
                }
            } catch (Exception var9) {
                Moondlc.id_0872.error("Error in".concat(" Comets tick"), var9);
            }
        }
    }

    private float id_11363() {
        if (this.id_0417.id_0328()) {
            return 0.0F;
        } else if (this.id_4480.id_0328()) {
            return 0.0F;
        } else if (this.id_4882.id_0328()) {
            return 1.0F;
        } else if (this.id_9779.id_0328()) {
            return -1.0F;
        } else if (this.id_0680.id_0328()) {
            return 0.7071F;
        } else if (this.id_7808.id_0328()) {
            return -0.7071F;
        } else if (this.id_11349.id_0328()) {
            return 0.7071F;
        } else {
            return this.id_0087.id_0328() ? -0.7071F : 0.0F;
        }
    }

    private void id_11359(class_4587 var1, float var2, class_243 var3) {
        RenderSystem.enableBlend();
        RenderSystem.blendFunc(class_4535.SRC_ALPHA, class_4534.ONE);
        RenderSystem.setShader(class_10142.field_53876);
        RenderSystem.enableDepthTest();
        RenderSystem.depthMask(false);
        float var4 = this.id_11352.id_1840();

        for (Cls_176 var6 : this.id_11354) {
            if (var6.Cls_417.size() >= 2) {
                float var7 = var6.id_3362();
                float var8 = id_11367(var7) * (this.id_8832.id_1840() / 255.0F);
                if (!(var8 <= 0.001F)) {
                    int var9 = var6.Cls_417.size();
                    int var10 = var6.id_3355.Cls_623() >> 16 & 0xFF;
                    int var11 = var6.id_3355.Cls_623() >> 8 & 0xFF;
                    int var12 = var6.id_3355.Cls_623() & 0xFF;
                    class_287 var13 = class_289.method_1348().method_60827(class_5596.field_27380, class_290.field_1576);
                    Matrix4f var14 = var1.method_23760().method_23761();

                    for (int var15 = 0; var15 < var9; var15++) {
                        float[] var16 = (float[])var6.Cls_417.get(var15);
                        float var17 = var16[0] - (float)var3.field_1352;
                        float var18 = var16[1] - (float)var3.field_1351;
                        float var19 = var16[2] - (float)var3.field_1350;
                        float var20 = (float)(var15 + 1) / var9;
                        float var21 = var8 * var20 * var20;
                        float var22 = var4 * var20;
                        int var23 = Math.min(255, (int)(var21 * 255.0F));
                        int var24 = var23 << 24 | var10 << 16 | var11 << 8 | var12;
                        var13.method_22918(var14, var17, var18 + var22, var19).method_39415(var24);
                        var13.method_22918(var14, var17, var18 - var22, var19).method_39415(var24);
                    }

                    float var25 = id_9215(var6.id_3350, var6.id_3347, var2) - (float)var3.field_1352;
                    float var26 = id_9215(var6.id_3351, var6.id_3348, var2) - (float)var3.field_1351;
                    float var27 = id_9215(var6.id_3352, var6.id_3349, var2) - (float)var3.field_1350;
                    int var28 = Math.min(255, (int)(var8 * 255.0F));
                    int var29 = var28 << 24 | var10 << 16 | var11 << 8 | var12;
                    var13.method_22918(var14, var25, var26 + var4, var27).method_39415(var29);
                    var13.method_22918(var14, var25, var26 - var4, var27).method_39415(var29);
                    class_9801 var30 = var13.method_60794();
                    if (var30 != null) {
                        class_286.method_43433(var30);
                    }
                }
            }
        }

        RenderSystem.defaultBlendFunc();
    }

    private static float id_11367(float var0) {
        float var1 = 0.0F;
        int var4 = 0;
        int var2 = -2082838692;
        var2 = Integer.rotateLeft(var2 * 48693123, 5) ^ -1022611525;
        var2 = Float.floatToIntBits(var0) ^ var2;
        int var3 = var2 ^ -1886038414;

        while (true) {
            var4 = var3 ^ var2;
            switch (var4 & 15) {
                case 0:
                    if (var4 == 326488368) {
                        int var88 = (Integer.rotateLeft(-1321522735 ^ var2, 9) + 2055712650) * -1321522735;
                        var88 = (int)(8325334834521369423L ^ var2 ^ -961374371984094526L);
                        var1 = var0 / Float.intBitsToFloat(Integer.reverse(2028546427) ^ -480748589);
                        var88 = (int)(9053354249734126910L ^ var2 ^ 1009561586552755862L);
                        var3 = Integer.reverse(Integer.reverse(var2 ^ 123856580));
                        var88 = (int)(7333816781025977228L ^ var2 ^ 1906127684786677340L);
                        var3 = Integer.reverse(Integer.reverse(var2 ^ 221247923));
                        var4--;
                        continue;
                    }

                    if (var4 == 1697234864) {
                        int var85 = Integer.rotateLeft(-995117724 ^ var2, 11) - -710633897;
                        var1 = Math.max(0.0F, (1.0F - var0) / Float.intBitsToFloat(id_11368(190369026 ^ -614937339, 27)));
                        var3 = (int)(var2 ^ -819854227 ^ -2615504596259016877L ^ -2615504596259016877L);
                        var85 = (Integer.rotateLeft(865227997 ^ var2, 9) - 1125508606) * 865227997;
                        var85 = (int)(-1071580870666294449L ^ var2 ^ 626144496663941008L);
                        var3 = Integer.reverse(Integer.reverse(var2 ^ 221247923));
                        var4 += 5;
                        continue;
                    }

                    if (var4 == -1970447216) {
                        int var83 = (Integer.rotateLeft(1324089945 ^ var2, 12) + -1829640190) * 1324089945;
                        var83 = (int)(-8332032714423866545L ^ var2 ^ -6505305513277213332L);

                        try {
                            var4++;
                            if ((-5576023440342224483L ^ var2 | 1L) == 0L) {
                                throw new IllegalArgumentException();
                            }

                            var3 = var2 ^ -1886038414 ^ -691833876 ^ -691833876;
                        } catch (IllegalArgumentException var6) {
                            var3 = (int)(var2 ^ -1886038414 ^ 1168200629339178977L ^ 1168200629339178977L);
                        }

                        var4 += 4;
                        continue;
                    }
                    break;
                case 1:
                    if (var4 == 1698927393) {
                        int var79 = (Integer.rotateLeft(-1719197232 ^ var2, 6) + -1682262165) * -1719197231;
                        var3 = var2 ^ 1390813329 ^ 909308256 ^ 909308256;
                        var79 = (Integer.rotateLeft(-1826721932 ^ var2, 5) - -720560569) * -1826721931;

                        try {
                            var4 += 2;
                            if ((-8058518591839336071L ^ var2 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var3 = Integer.reverse(Integer.reverse(var2 ^ -1886038414));
                        } catch (NoSuchElementException var7) {
                            var3 = var2 ^ -1886038414 ^ 1543626455 ^ 1543626455;
                        }
                        continue;
                    }
                    break;
                case 2:
                    if (var4 == -1886038414) {
                        int var76 = (Integer.rotateLeft(2086974420 ^ var2, 18) - 344942055) * 2086974421;
                        if (!(var0 < Float.intBitsToFloat(Integer.reverse(1265624414) ^ 1198209567))) {
                            var3 = var2 ^ -1474505420;
                            var76 = (Integer.rotateLeft(27501757 ^ var2, 3) - 925798942) * 27501757;
                            var76 = (int)(-4390716616169166001L ^ var2 ^ -1697712911059244045L);
                            var3 = var2 ^ 323752428;
                            var4 -= 5;
                        } else {
                            try {
                                var4 -= 5;
                                if ((5100494337406639655L ^ var2 | 1L) == 0L) {
                                    throw new IllegalStateException();
                                }

                                var3 = var2 ^ 326488368 ^ 1113229515 ^ 1113229515;
                            } catch (IllegalStateException var11) {
                                var3 = var2 ^ 326488368;
                            }

                            var4 -= 3;
                        }
                        continue;
                    }

                    if (var4 == 478634418) {
                        int var72 = (Integer.rotateLeft(-427639312 ^ var2, 15) + -298672309) * -427639311;
                        var3 = var2 ^ 1142206521 ^ -1764225016 ^ -1764225016;
                        var72 = (Integer.rotateLeft(1109770933 ^ var2, 11) - 116405030) * 1109770933;
                        var72 = (int)(-9180749983331849393L ^ var2 ^ 2621239131589094655L);
                        var3 = (int)(var2 ^ -1886038414 ^ 8557726720242407761L ^ 8557726720242407761L);
                        var72 = Integer.rotateRight(-1416720466 ^ var2, 8) - -895417011;
                        var4 += 3;
                        continue;
                    }
                    break;
                case 3:
                    if (var4 == -207555325) {
                        int var69 = Integer.rotateLeft(2070917448 ^ var2, 18) + -152824077;
                        var3 = Integer.reverse(Integer.reverse(var2 ^ -703470277));
                        var69 = Integer.rotateLeft(481679172 ^ var2, 6) - 2120396919;
                        var3 = var2 ^ -1163019742 ^ -291873402 ^ -291873402;
                        var69 = (Integer.rotateLeft(1374056344 ^ var2, 13) + -280681821) * 1374056345;
                        var3 = (var2 ^ -1886038414) + -891198491 - -891198491;
                        var4 += 2;
                        continue;
                    }

                    if (var4 == 1004223619) {
                        int var67 = (Integer.rotateLeft(1589485244 ^ var2, 14) - 2102646783) * 1589485245;
                        var3 = (int)(var2 ^ -509884870 ^ 3991037807879115235L ^ 3991037807879115235L);
                        var67 = Integer.rotateLeft(-1850235060 ^ var2, 5) - -1449467537;
                        var3 = (int)(var2 ^ -1886038414 ^ 4162799328639335297L ^ 4162799328639335297L);
                        var4 += 4;
                        continue;
                    }

                    if (var4 == 221247923) {
                        return var1;
                    }
                    break;
                case 6:
                    if (var4 == -1306539706) {
                        int var66 = (Integer.rotateRight(-2020265829 ^ var2, 3) + 1869513216) * -2020265829;
                        var1 = 1.0F;
                        var3 = var2 ^ 221247923;
                        var4 -= 2;
                        continue;
                    }

                    if (var4 == 1097976678) {
                        int var63 = Integer.rotateLeft(1961983525 ^ var2, 17) - 765191606;
                        var63 = (int)(-5313174333200995505L ^ var2 ^ 6719514792496251222L);
                        var3 = (int)(var2 ^ -663680339 ^ 8186256039120768725L ^ 8186256039120768725L);
                        var63 = (Integer.rotateLeft(-305847016 ^ var2, 16) + -818078429) * -305847015;

                        try {
                            var4 += 2;
                            if ((2781859732435685881L ^ var2 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var3 = var2 ^ -1886038414 ^ -1834738269 ^ -1834738269;
                        } catch (UnsupportedOperationException var10) {
                            var3 = var2 ^ -1886038414 ^ 466186886 ^ 466186886;
                        }

                        var4 += 5;
                        continue;
                    }

                    int var62 = Integer.rotateLeft(-872194872 ^ var2, 12) + -1194992781;
                    break;
                case 7:
                    if (var4 == 278509223) {
                        int var59 = (Integer.rotateRight(-1303720586 ^ var2, 9) - -1687388027) * -1303720585;
                        var3 = var2 ^ 1923555996;
                        var59 = Integer.rotateLeft(1719624645 ^ var2, 15) - 1842000918;
                        var59 = (int)(-6571369815559836849L ^ var2 ^ 7386047537347093578L);

                        try {
                            var4 -= 4;
                            var3 = (int)(var2 ^ -1886038414 ^ -7123370837065973924L ^ -7123370837065973924L);
                        } catch (UnsupportedOperationException var9) {
                            var3 = var2 ^ -1886038414;
                        }

                        var4 -= 4;
                        continue;
                    }
                    break;
                case 9:
                    if (var4 == -626355431) {
                        int var56 = (Integer.rotateLeft(-1251053960 ^ var2, 9) + -54722621) * -1251053959;
                        var3 = (var2 ^ 543538044) + 1194403597 - 1194403597;
                        var56 = (Integer.rotateLeft(-1737695695 ^ var2, 6) + 2039252778) * -1737695695;
                        var56 = (int)(6547794105753463631L ^ var2 ^ 2119087773137311853L);
                        var3 = (int)(var2 ^ -1886038414 ^ 2997284643641090849L ^ 2997284643641090849L);
                        var4 -= 3;
                        continue;
                    }
                    break;
                case 12:
                    if (var4 == 323752428) {
                        int var53 = Integer.rotateRight(-1858954874 ^ var2, 5) - -1719781771;
                        if (!(var0 > Float.intBitsToFloat(1848014142 - 786855230))) {
                            var3 = (var2 ^ -1306539706) + 1484867838 - 1484867838;
                        } else {
                            var3 = (int)(var2 ^ 1697234864 ^ -1898513723232132948L ^ -1898513723232132948L);
                            var53 = (Integer.rotateLeft(-868416811 ^ var2, 12) - -1077872890) * -868416811;
                            var53 = (int)(1049247351301270351L ^ var2 ^ -6584118506756132658L);
                        }
                        continue;
                    }
                    break;
                case 13:
                    if (var4 == -1813971651) {
                        int var50 = Integer.rotateLeft(-1709360447 ^ var2, 6) + -1377321830;
                        var50 = (int)(6390490206982957903L ^ var2 ^ -3132109392376685426L);
                        var3 = var2 ^ -1886038414;
                        var50 = Integer.rotateLeft(-762787828 ^ var2, 13) - -2098341713;
                        continue;
                    }
                    break;
                case 14:
                    if (var4 == -2079255666) {
                        int var45 = (Integer.rotateRight(680651323 ^ var2, 8) + -301400992) * 680651323;
                        var3 = var2 ^ 1753068191;
                        var45 = Integer.rotateLeft(-1862330715 ^ var2, 5) - -1824432842;
                        var45 = (int)(5930599247959616335L ^ var2 ^ -8340522361430668982L);
                        var3 = var2 ^ -1886038414 ^ 1182442739 ^ 1182442739;
                        var45 = Integer.rotateLeft(1901569893 ^ var2, 17) - -1107630986;
                        var45 = (int)(-5483966697023673521L ^ var2 ^ -1170791754656855525L);
                        continue;
                    }

                    if (var4 == -891677266) {
                        int var43 = (Integer.rotateLeft(714008497 ^ var2, 8) + 732671402) * 714008497;
                        var43 = (int)(-1712412891995116721L ^ var2 ^ 7955752890209435049L);

                        try {
                            var4++;
                            var3 = var2 ^ -1886038414 ^ -791173047 ^ -791173047;
                        } catch (ArithmeticException var8) {
                            var3 = var2 ^ -1886038414;
                        }

                        var4 -= 4;
                        continue;
                    }

                    int var42 = Integer.rotateLeft(-2017952092 ^ var2, 3) - 1941239063;
                    break;
                case 15:
                    if (var4 == -534470689) {
                        int var10000 = Integer.rotateRight(-1397206261 ^ var2, 8) + -290476656;

                        try {
                            if ((-638202764931507539L ^ var2 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var3 = var2 ^ -1886038414;
                        } catch (NoSuchElementException var5) {
                            var3 = Integer.reverse(Integer.reverse(var2 ^ -1886038414));
                        }

                        var4++;
                        continue;
                    }
            }

            int var81 = (Integer.rotateLeft(-170366147 ^ var2, 17) - -913138786) * -170366147;
            var81 = (int)(3993220624076303183L ^ var2 ^ 8606523036364555012L);
            var3 = (var2 ^ -1886038414) + -490236884 - -490236884;
        }
    }

    private static float id_9215(float var0, float var1, float var2) {
        float var3 = 0.0F;
        int var6 = 0;
        int var4 = 1302185655;
        var4 = Integer.rotateLeft(var4 * 1662111021, 24) ^ -398730846;
        var4 = Integer.rotateRight(Float.floatToIntBits(var0) ^ var4, 22);
        var4 = Float.floatToIntBits(var1) ^ var4;
        int var5 = Integer.reverse(Integer.reverse(var4 ^ 1994171106));

        while (true) {
            switch (var5 ^ var4) {
                case -2144941967:
                    int var58 = (Integer.rotateRight(-1211144198 ^ var4, 9) + 1182480001) * -1211144197;

                    try {
                        var6 += 4;
                        var5 = (var4 ^ 1994171106) + 347456948 - 347456948;
                    } catch (IllegalArgumentException var9) {
                        var5 = (int)(var4 ^ 1994171106 ^ 5840126304377551729L ^ 5840126304377551729L);
                    }

                    var6 += 5;
                    break;
                case -2081482124:
                    int var56 = (Integer.rotateLeft(1736754325 ^ var4, 15) - -1921946298) * 1736754325;
                    var56 = (int)(-6541924138253751473L ^ var4 ^ 2891455109231339453L);

                    try {
                        var5 = var4 ^ 1994171106 ^ 1840034822 ^ 1840034822;
                    } catch (IllegalStateException var8) {
                        var5 = Integer.reverse(Integer.reverse(var4 ^ 1994171106));
                    }
                    break;
                case -1044928496:
                    int var55 = (Integer.rotateLeft(194341276 ^ var4, 4) - 1802856735) * 194341277;
                    var5 = (int)(var4 ^ 1994171106 ^ -3672356638885756822L ^ -3672356638885756822L);
                    var6 -= 4;
                    break;
                case -759847027:
                    int var53 = (Integer.rotateLeft(-572926796 ^ var4, 14) - -507617017) * -572926795;
                    var5 = (int)(var4 ^ 956478689 ^ -1064951564953629903L ^ -1064951564953629903L);
                    var53 = Integer.rotateRight(912017738 ^ var4, 9) + -1718976719;

                    try {
                        if ((1717137694016232715L ^ var4 | 1L) == 0L) {
                            throw new IllegalStateException();
                        }

                        var5 = var4 ^ 1994171106;
                    } catch (IllegalStateException var7) {
                        var5 = var4 ^ 1994171106 ^ -1147373240 ^ -1147373240;
                    }

                    var6++;
                    break;
                case -508429351:
                    int var50 = (Integer.rotateRight(-1503083718 ^ var4, 7) + 722289473) * -1503083717;
                    var5 = var4 ^ -255584611 ^ 156771547 ^ 156771547;
                    var50 = Integer.rotateRight(-1777841266 ^ var4, 5) - 794740077;
                    var5 = var4 ^ 1553823 ^ -1881925364 ^ -1881925364;
                    var50 = Integer.rotateRight(379570574 ^ var4, 5) - -1044969619;
                    var5 = var4 ^ 1994171106;
                    break;
                case -333869540:
                    return var3;
                case 203083140:
                    int var47 = (Integer.rotateRight(-663408262 ^ var4, 14) + 982424833) * -663408261;
                    var5 = var4 ^ 1120003907 ^ 1973451234 ^ 1973451234;
                    var47 = (Integer.rotateRight(795294578 ^ var4, 8) + -1042427383) * 795294579;
                    var5 = (var4 ^ 118025675) + 1660356560 - 1660356560;
                    var47 = Integer.rotateRight(-1760467129 ^ var4, 5) - 1333338324;
                    var5 = Integer.reverse(Integer.reverse(var4 ^ 1994171106));
                    var6--;
                    break;
                case 297210627:
                    int var44 = (Integer.rotateRight(-1600694857 ^ var4, 7) - 1991311460) * -1600694857;
                    var3 = var0 + (var1 - var0) * var2;
                    var44 = (int)(899555272843932077L ^ var4 ^ 4968200265405412646L);
                    var5 = var4 ^ -290126093;
                    var44 = (int)(-3837283627604776632L ^ var4 ^ -8588653866412263249L);
                    var5 = (int)(var4 ^ -333869540 ^ -6714510565032805530L ^ -6714510565032805530L);
                    var6--;
                    break;
                case 963950301:
                    int var42 = (Integer.rotateLeft(770138197 ^ var4, 8) - -1822275194) * 770138197;
                    var42 = (int)(-1200826778884183217L ^ var4 ^ 7034766766412166010L);
                    throw null;
                case 1094710500:
                    int var40 = (Integer.rotateRight(2074647454 ^ var4, 18) - -37193891) * 2074647455;
                    var5 = var4 ^ -93045016;
                    var40 = Integer.rotateLeft(1438136096 ^ var4, 13) + 1705790491;
                    var5 = Integer.reverse(Integer.reverse(var4 ^ 1994171106));
                    var6--;
                    break;
                case 1527013561:
                    int var37 = (Integer.rotateLeft(-845053323 ^ var4, 12) - -353604762) * -845053323;
                    var37 = (int)(1086260623543954255L ^ var4 ^ -6494046514208721929L);
                    var5 = Integer.reverse(Integer.reverse(var4 ^ 1969227222));
                    var37 = (Integer.rotateRight(-1822360557 ^ var4, 5) + -585357944) * -1822360557;
                    var5 = (var4 ^ 1994171106) + -1131763296 - -1131763296;
                    var6 -= 2;
                    break;
                case 1577483867:
                    int var34 = (Integer.rotateLeft(-1938343276 ^ var4, 4) - 114145063) * -1938343275;
                    var5 = var4 ^ -1188581003 ^ -2132645115 ^ -2132645115;
                    var34 = Integer.rotateLeft(-882230079 ^ var4, 12) + -1506084198;
                    var34 = (int)(709478553008532303L ^ var4 ^ -2843879016224932256L);
                    var5 = (var4 ^ 1994171106) + -246373207 - -246373207;
                    var6 -= 4;
                    break;
                case 1994171106:
                    int var30 = (Integer.rotateLeft(-95500360 ^ var4, 18) + 1407700611) * -95500359;
                    if (!Cls_834.id_0025()) {
                        var5 = var4 ^ 297210627;
                        var30 = (Integer.rotateRight(395762203 ^ var4, 5) + -543029120) * 395762203;
                        var6--;
                    } else {
                        var30 = (int)(4089039961553763141L ^ var4 ^ -7121152945878606673L);
                        var5 = (var4 ^ 1014753467) + 871664948 - 871664948;
                        var30 = (int)(-3754540772853444085L ^ var4 ^ -6958419861333591525L);
                        var5 = Integer.reverse(Integer.reverse(var4 ^ 963950301));
                        var6 -= 4;
                    }
                    break;
                case 2024413339:
                    int var25 = Integer.rotateLeft(1597950409 ^ var4, 14) + -1929900398;
                    var25 = (int)(-7094181014677427377L ^ var4 ^ 3645808046815876809L);
                    var5 = var4 ^ 243107084;
                    var25 = Integer.rotateLeft(-1920701247 ^ var4, 4) + 661047962;
                    var25 = (int)(5707963965994494799L ^ var4 ^ 8685336029843502012L);
                    var5 = (var4 ^ -933423547) + -558184948 - -558184948;
                    var25 = (Integer.rotateRight(-2012882306 ^ var4, 4) - 2098402429) * -2012882305;
                    var5 = var4 ^ 1994171106 ^ 1166445706 ^ 1166445706;
                    var6 -= 5;
                    break;
                default:
                    int var10000 = (Integer.rotateRight(360286231 ^ var4, 5) - -1642784252) * 360286231;
                    var5 = Integer.reverse(Integer.reverse(var4 ^ 1994171106));
            }
        }
    }

    private void id_11360(class_4587 var1, class_287 var2, Cls_176 var3, float var4, class_243 var5) {
        float var6 = this.id_10367.id_1840();
        float var7 = 0.07F;
        float var8 = id_9215(var3.id_3350, var3.id_3347, var4) - (float)var5.field_1352;
        float var9 = id_9215(var3.id_3351, var3.id_3348, var4) - (float)var5.field_1351;
        float var10 = id_9215(var3.id_3352, var3.id_3349, var4) - (float)var5.field_1350;
        float var11 = var3.id_3362();
        float var12 = id_11367(var11) * (this.id_8832.id_1840() / 255.0F);
        if (!(var12 <= 0.001F)) {
            int var13 = var3.id_3355.Cls_623();
            int var14 = var13 >> 16 & 0xFF;
            int var15 = var13 >> 8 & 0xFF;
            int var16 = var13 & 0xFF;
            int var17 = (int)(var12 * 255.0F);
            int var18 = var17 << 24 | var14 << 16 | var15 << 8 | var16;
            var1.method_22903();
            var1.method_46416(var8, var9, var10);
            var1.method_22905(var7, var7, var7);
            var1.method_22907(class_7833.field_40716.rotationDegrees(-mc.field_1773.method_19418().method_19330()));
            var1.method_22907(class_7833.field_40714.rotationDegrees(mc.field_1773.method_19418().method_19329()));
            Matrix4f var19 = var1.method_23760().method_23761();
            float var20 = var6 / 2.0F;
            var2.method_22918(var19, -var20, var20, 0.0F).method_22913(0.0F, 1.0F).method_39415(var18);
            var2.method_22918(var19, var20, var20, 0.0F).method_22913(1.0F, 1.0F).method_39415(var18);
            var2.method_22918(var19, var20, -var20, 0.0F).method_22913(1.0F, 0.0F).method_39415(var18);
            var2.method_22918(var19, -var20, -var20, 0.0F).method_22913(0.0F, 0.0F).method_39415(var18);
            var1.method_22909();
        }
    }

    private Cls_349 id_4866(int var1) {
        Cls_349 var2 = null;
        int var5 = 0;
        int var3 = 1825052348;
        var3 = Integer.rotateLeft(var3 * 73709771, 22) ^ 663513555;
        int var4 = (int)(1253039634 + var3 ^ 7101496776955614339L ^ 7101496776955614339L);

        while (true) {
            var5 = var4 - var3;
            if (var5 == -724792021) {
                int var10000 = (Integer.rotateLeft(526467672 ^ var3, 6) + -786126877) * 526467673;
                var4 = 696633332 + var3 ^ 1152779843 ^ 1152779843;
                var10000 = Integer.rotateLeft(1760970980 ^ var3, 16) - -1171229993;

                try {
                    var5 += 2;
                    if ((-1084198246491850865L ^ var3 | 1L) == 0L) {
                        throw new IllegalArgumentException();
                    }

                    var4 = 1253039634 + var3 ^ -1944452607 ^ -1944452607;
                } catch (IllegalArgumentException var7) {
                    var4 = Integer.reverse(Integer.reverse(1253039634 + var3));
                }

                var5 += 5;
            } else if (var5 != 1428670328) {
                switch (var5) {
                    case -2126927654:
                        int var86 = (Integer.rotateLeft(-154604932 ^ var3, 17) - -424541121) * -154604931;

                        try {
                            var5 -= 4;
                            if ((7347776785906268893L ^ var3 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var4 = 1253039634 + var3 + 1515364901 - 1515364901;
                        } catch (ArithmeticException var10) {
                            var4 = 1253039634 + var3 ^ -1466740573 ^ -1466740573;
                        }
                        break;
                    case -1592889628:
                        int var82 = Integer.rotateLeft(-1217930747 ^ var3, 9) - 972096982;
                        var82 = (int)(8490820457012194127L ^ var3 ^ 1513353623255991931L);
                        var4 = -131601391 + var3 + 353316575 - 353316575;
                        var82 = Integer.rotateLeft(1222053665 ^ var3, 12) + -697797574;
                        var82 = (int)(-8474189981528298673L ^ var3 ^ -4663333265682679526L);

                        try {
                            if ((-6954855885054088333L ^ var3 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var4 = 1253039634 + var3 ^ -1501013943 ^ -1501013943;
                        } catch (IllegalStateException var11) {
                            var4 = 1253039634 + var3 + 1831548189 - 1831548189;
                        }

                        var5 += 3;
                        break;
                    case -910764592:
                        int var77 = Integer.rotateRight(1259289923 ^ var3, 12) + 456526424;
                        var4 = -389604439 + var3 ^ 1135320491 ^ 1135320491;
                        var77 = Integer.rotateLeft(585208937 ^ var3, 7) + 1034852338;
                        var77 = (int)(-2282416453026780337L ^ var3 ^ -8513910947084472969L);
                        var77 = (int)(286656901815167333L ^ var3 ^ 3219271662015719973L);
                        var4 = (int)(872313133 + var3 ^ 4868274731731484961L ^ 4868274731731484961L);
                        var77 = (int)(-8509239698511415550L ^ var3 ^ -3866560639482544637L);
                        var4 = Integer.reverse(Integer.reverse(1253039634 + var3));
                        break;
                    case -871591685:
                        int var73 = Integer.rotateRight(-267917433 ^ var3, 17) - 357738644;
                        var4 = -1543947787 + var3 + 827605740 - 827605740;
                        var73 = (Integer.rotateRight(1150489111 ^ var3, 11) - 1378668548) * 1150489111;
                        var4 = 1341589171 + var3 ^ 1117184101 ^ 1117184101;
                        var73 = (Integer.rotateLeft(1995865981 ^ var3, 17) - 1815547742) * 1995865981;
                        var73 = (int)(-5457006774989821105L ^ var3 ^ 6913169576473183576L);
                        var4 = Integer.reverse(Integer.reverse(1253039634 + var3));
                        var5 -= 5;
                        break;
                    case -88686892:
                        int var69 = Integer.rotateLeft(-1032860379 ^ var3, 11) - -1880656202;
                        var69 = (int)(62314925251685199L ^ var3 ^ 4269556595206761579L);
                        var2 = Cls_349.id_1261(id_11369(var1).getRGB());
                        var69 = (int)(-8504580936022775718L ^ var3 ^ -6046754126672249310L);
                        var4 = -1339533149 + var3 ^ 547932652 ^ 547932652;
                        var69 = (int)(2696920058585123553L ^ var3 ^ 4067581268817471243L);
                        var4 = 437594142 + var3 + 2018951494 - 2018951494;
                        var5++;
                        break;
                    case 397989282:
                        int var68 = (Integer.rotateRight(-1186374926 ^ var3, 10) + 1950327433) * -1186374925;
                        var2 = this.id_5601.id_0337();

                        try {
                            var5++;
                            var4 = (int)(437594142 + var3 ^ -4114974393357418744L ^ -4114974393357418744L);
                        } catch (UnsupportedOperationException var14) {
                            var4 = (int)(437594142 + var3 ^ -4147209868425478630L ^ -4147209868425478630L);
                        }

                        var5 += 2;
                        break;
                    case 437594142:
                        return var2;
                    case 951479960:
                        int var66 = Integer.rotateLeft(716144556 ^ var3, 8) - 798889231;
                        var4 = -1293437744 + var3 ^ -780871316 ^ -780871316;
                        var66 = Integer.rotateLeft(-581082108 ^ var3, 14) - -760431689;

                        try {
                            var5 += 2;
                            if ((7717525659119762527L ^ var3 | 1L) == 0L) {
                                throw new IllegalArgumentException();
                            }

                            var4 = 1253039634 + var3;
                        } catch (IllegalArgumentException var9) {
                            var4 = 1253039634 + var3 ^ -874614545 ^ -874614545;
                        }

                        var5 -= 2;
                        break;
                    case 975216302:
                        int var62 = Integer.rotateRight(-1236777877 ^ var3, 9) + 387835952;
                        var4 = -106725504 + var3;
                        var62 = Integer.rotateRight(-77581617 ^ var3, 18) - 1963181644;
                        var62 = (int)(6937986819560027580L ^ var3 ^ -6777507473552085696L);
                        var4 = -804877583 + var3;
                        var62 = (int)(5820697056313702070L ^ var3 ^ 8589641886057827423L);
                        var4 = (int)(1253039634 + var3 ^ 7283282314701477706L ^ 7283282314701477706L);
                        var5 += 3;
                        break;
                    case 1039372436:
                        int var60 = Integer.rotateLeft(778582373 ^ var3, 8) - -1560505738;
                        var60 = (int)(-1379623930954454193L ^ var3 ^ -3188404387718859676L);
                        var4 = (int)(1253039634 + var3 ^ 4628416497031993371L ^ 4628416497031993371L);
                        var5 += 4;
                        break;
                    case 1253039634:
                        int var58 = Integer.rotateRight(1590039695 ^ var3, 14) - 2119834764;
                        if (id_11370()) {
                            try {
                                if ((-3978217636664581143L ^ var3 | 1L) == 0L) {
                                    throw new IllegalArgumentException();
                                }

                                var4 = 1404866735 + var3 ^ -646353669 ^ -646353669;
                            } catch (IllegalArgumentException var15) {
                                var4 = Integer.reverse(Integer.reverse(1404866735 + var3));
                            }

                            var5 -= 3;
                        } else {
                            var4 = Integer.reverse(Integer.reverse(-1887326730 + var3));
                            var58 = Integer.rotateRight(479221763 ^ var3, 6) + 2044217240;
                            var4 = Integer.reverse(Integer.reverse(1428670328 + var3));
                        }
                        break;
                    case 1404866735:
                        int var57 = (Integer.rotateRight(-99591337 ^ var3, 18) - 1280880324) * -99591337;
                        throw null;
                    case 1592776962:
                        int var55 = (Integer.rotateRight(1984509818 ^ var3, 17) + 1463506689) * 1984509819;
                        var4 = (int)(1257375633 + var3 ^ -6232561894093436999L ^ -6232561894093436999L);
                        var55 = (Integer.rotateLeft(735402936 ^ var3, 8) + 1395899011) * 735402937;

                        try {
                            var5++;
                            var4 = Integer.reverse(Integer.reverse(1253039634 + var3));
                        } catch (ArithmeticException var6) {
                            var4 = 1253039634 + var3 + -461150049 - -461150049;
                        }

                        var5 -= 4;
                        break;
                    case 1617236199:
                        int var54 = (Integer.rotateLeft(2125779732 ^ var3, 18) - 1547906727) * 2125779733;

                        try {
                            var5 += 2;
                            if ((9005748684678349805L ^ var3 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var4 = 1253039634 + var3 ^ -89919908 ^ -89919908;
                        } catch (UnsupportedOperationException var8) {
                            var4 = 1253039634 + var3;
                        }

                        var5 -= 3;
                        break;
                    case 1704318882:
                        int var51 = (Integer.rotateLeft(1557897213 ^ var3, 14) - 1123417822) * 1557897213;
                        var51 = (int)(-7032034641790571697L ^ var3 ^ -6993946072846921469L);
                        var4 = -263603731 + var3 + -1899118688 - -1899118688;
                        var51 = Integer.rotateRight(-1095982553 ^ var3, 10) - 457523700;
                        var4 = 1253039634 + var3;
                        var5 -= 5;
                        break;
                    case 1863858494:
                        int var50 = (Integer.rotateRight(-75173674 ^ var3, 18) - 2037827877) * -75173673;

                        try {
                            var5 += 4;
                            if ((5909690378427764897L ^ var3 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var4 = Integer.reverse(Integer.reverse(1253039634 + var3));
                        } catch (ArithmeticException var12) {
                            var4 = 1253039634 + var3;
                        }

                        var5 += 3;
                        break;
                    default:
                        int var48 = Integer.rotateLeft(-699257907 ^ var3, 13) - -128914162;
                        var48 = (int)(1504349542048656207L ^ var3 ^ -679899395273423856L);
                        var4 = Integer.reverse(Integer.reverse(1253039634 + var3));
                }
            } else {
                int var87 = (Integer.rotateLeft(2077400441 ^ var3, 18) + 48148706) * 2077400441;
                var87 = (int)(-5089011211109602481L ^ var3 ^ -7207867055147000047L);
                if (!this.Cls_642.id_0179()) {
                    var87 = (int)(-7698887041404471921L ^ var3 ^ -2054280490877679743L);
                    var4 = 397989282 + var3 + 1399946907 - 1399946907;
                    var5 -= 4;
                } else {
                    try {
                        var5--;
                        if ((-702851688713058025L ^ var3 | 1L) == 0L) {
                            throw new UnsupportedOperationException();
                        }

                        var4 = -88686892 + var3 + -276726325 - -276726325;
                    } catch (UnsupportedOperationException var13) {
                        var4 = (int)(-88686892 + var3 ^ 8675207976540692701L ^ 8675207976540692701L);
                    }
                }
            }
        }
    }

    private void id_11361(class_4587 var1, class_287 var2, Cls_176 var3, float var4, class_243 var5) {
        float var6 = this.id_10367.id_1840() * 3.0F;
        float var7 = 0.07F;
        float var8 = id_9215(var3.id_3350, var3.id_3347, var4) - (float)var5.field_1352;
        float var9 = id_9215(var3.id_3351, var3.id_3348, var4) - (float)var5.field_1351;
        float var10 = id_9215(var3.id_3352, var3.id_3349, var4) - (float)var5.field_1350;
        float var11 = var3.id_3362();
        float var12 = id_11367(var11) * (this.id_8832.id_1840() / 255.0F) * 0.35F;
        if (!(var12 <= 0.001F)) {
            int var13 = var3.id_3355.Cls_623();
            int var14 = var13 >> 16 & 0xFF;
            int var15 = var13 >> 8 & 0xFF;
            int var16 = var13 & 0xFF;
            int var17 = (int)(var12 * 255.0F);
            int var18 = var17 << 24 | var14 << 16 | var15 << 8 | var16;
            var1.method_22903();
            var1.method_46416(var8, var9, var10);
            var1.method_22905(var7, var7, var7);
            var1.method_22907(class_7833.field_40716.rotationDegrees(-mc.field_1773.method_19418().method_19330()));
            var1.method_22907(class_7833.field_40714.rotationDegrees(mc.field_1773.method_19418().method_19329()));
            Matrix4f var19 = var1.method_23760().method_23761();
            float var20 = var6 / 2.0F;
            var2.method_22918(var19, -var20, var20, 0.0F).method_22913(0.0F, 1.0F).method_39415(var18);
            var2.method_22918(var19, var20, var20, 0.0F).method_22913(1.0F, 1.0F).method_39415(var18);
            var2.method_22918(var19, var20, -var20, 0.0F).method_22913(1.0F, 0.0F).method_39415(var18);
            var2.method_22918(var19, -var20, -var20, 0.0F).method_22913(0.0F, 0.0F).method_39415(var18);
            var1.method_22909();
        }
    }

    private static boolean id_11370() {
        int var0 = -291847979;
        var0 = Integer.rotateLeft(var0 * 942709313, 14) ^ 173274745;
        int var1 = var0 ^ 1659218195;
        if ((var1 ^ var0) != 1659218195) {
            int var10000 = (-1937806906 ^ var0) - 1390741772;
        }

        return Cls_834.id_0025();
    }

    private static Color id_11369(int var0) {
        int var1 = Cls_550.Cls_304(1621460891);
        int var2 = var1 ^ -2133282954;
        if ((var2 ^ var1) != -2133282954) {
            int var10000 = Integer.rotateLeft(-528668435 ^ var1, 15) - 864392174;
            var10000 = (int)(2508371746048240463L ^ var1 ^ -1094230560991483826L);
        }

        return Cls_217.id_1860(var0);
    }

    private static float id_2745(int var0) {
        int var1 = Cls_550.Cls_304(172154154);
        int var2 = var1 ^ -103113530;
        if ((var2 ^ var1) != -103113530) {
            int var10000 = Integer.rotateLeft(-208125460 ^ var1, 17) - -2083677489;
        }

        return Float.intBitsToFloat(var0);
    }

    private static double id_11365(ThreadLocalRandom var0, double var1, double var3) {
        int var5 = Cls_550.Cls_304(238971044);
        var5 = (int)Double.doubleToLongBits(var1) ^ var5;
        int var6 = var5 ^ 1865310364;
        if ((var6 ^ var5) != 1865310364) {
            int var10000 = (Integer.rotateLeft(1628440632 ^ var5, 15) + -984703485) * 1628440633;
        }

        return var0.nextDouble(var1, var3);
    }

    private static float id_11364(int var0) {
        int var1 = 967261326;
        var1 = Integer.rotateLeft(var1 * 202384121, 3) ^ 1910391906;
        int var2 = var1 ^ -535949894;
        if ((var2 ^ var1) != -535949894) {
            int var10000 = (-643223244 ^ var1) + -1139260255;
        }

        return Float.intBitsToFloat(var0);
    }

    public static CometsModule id_11371() {
        int var0 = -146108538;
        var0 = Integer.rotateLeft(var0 * -1186850967, 10) ^ 1314184482;
        int var1 = var0 ^ 828398523;
        if ((var1 ^ var0) != 828398523) {
            int var10000 = (-970271683 ^ var0) + 2030175540;
        }

        return id_7382;
    }

    private static double id_5160(class_746 var0) {
        int var1 = -310641047;
        var1 = Integer.rotateLeft(var1 * 1078946733, 26) ^ 1631804133;
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 5);
        int var2 = var1 ^ -1658464899;
        if ((var2 ^ var1) != -1658464899) {
            int var10000 = (1885219604 ^ var1) + 700294699;
        }

        return var0.method_23321();
    }

    private static String id_11372(String var0, int var1, int var2, int var3) {
        int var6 = -741589722;
        var6 = Integer.rotateLeft(var6 * -535355549, 7) ^ 250394187;
        var6 = Integer.rotateRight(var1 ^ var6, 26);
        var6 = var2 ^ var6;
        int var7 = var6 ^ 159136314;
        if ((var7 ^ var6) != 159136314) {
            int var10000 = (-625998052 ^ var6) + 1770892822;
        }

        if (Cls_834.id_0025()) {
            throw null;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft((var1 ^ var3 ^ 2014210147) + id_9825 ^ Integer.reverse(var2 + var5 * 1044782615), 17) - id_8344);
        }

        return new String(var4);
    }

    private static int id_11366(int var0, int var1) {
        int var2 = 150251640;
        var2 = Integer.rotateLeft(var2 * -272173345, 12) ^ -900590986;
        var2 = var0 ^ var2;
        var2 = Integer.rotateRight(var1 ^ var2, 18);
        int var3 = var2 ^ 794400574;
        if ((var3 ^ var2) != 794400574) {
            int var10000 = (665665350 ^ var2) + 1281118628;
        }

        return Integer.rotateLeft(var0, var1);
    }

    private static float id_8535(int var0) {
        int var1 = 1810495840;
        var1 = Integer.rotateLeft(var1 * -739928559, 8) ^ 1895007581;
        var1 = Integer.rotateRight(var0 ^ var1, 14);
        int var2 = var1 ^ -991004558;
        if ((var2 ^ var1) != -991004558) {
            int var10000 = (-1358462702 ^ var1) - -1541100039;
        }

        return Float.intBitsToFloat(var0);
    }

    private static float id_9130(Cls_366 var0) {
        int var1 = -1736068724;
        var1 = Integer.rotateLeft(var1 * -767582649, 18) ^ -512289858;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -1478978594;
        if ((var2 ^ var1) != -1478978594) {
            int var10000 = (1063068242 ^ var1) - 1541652459;
        }

        return var0.id_1840();
    }

    private static int id_11368(int var0, int var1) {
        int var2 = Cls_550.Cls_304(-2068865392);
        var2 = Integer.rotateRight(var0 ^ var2, 22);
        var2 = var1 ^ var2;
        int var3 = var2 ^ 1597291579;
        if ((var3 ^ var2) != 1597291579) {
            int var10000 = Integer.rotateRight(-610590037 ^ var2, 14) + -1675177488;
        }

        return Integer.rotateLeft(var0, var1);
    }
}
