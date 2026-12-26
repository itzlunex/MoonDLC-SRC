package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.NoSuchElementException;
import net.minecraft.class_10156;
import net.minecraft.class_10366;
import net.minecraft.class_284;
import net.minecraft.class_286;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_2960;
import net.minecraft.class_4184;
import net.minecraft.class_5944;
import net.minecraft.class_293.class_5596;
import org.joml.Matrix4f;
import org.joml.Matrix4fStack;

@ModuleInfo(name = "SkyShader", category = ModuleCategory.Cls_213, desc = "Draws shaders in the sky")
public class SkyShaderModule extends ModuleBase {
    private static SkyShaderModule id_2498;
    private final Cls_575 id_2499 = new Cls_575(this, "Mode");
    private final Cls_743 id_2500 = new Cls_743(this.id_2499, "Water");
    private final Cls_743 id_2501 = new Cls_743(this.id_2499, "Caustic");
    private final Cls_743 id_0080 = new Cls_743(this.id_2499, "Nebula");
    private final Cls_743 id_0905 = new Cls_743(this.id_2499, "Aurora");
    private final Cls_743 id_2502 = new Cls_743(this.id_2499, "Starfall");
    private final Cls_743 id_2503 = new Cls_743(this.id_2499, "BlackHole");
    private final Cls_743 id_2504 = new Cls_743(this.id_2499, "Plasma");
    private final Cls_743 id_2505 = new Cls_743(this.id_2499, "Voronoi");
    private final Cls_743 Cls_376 = new Cls_743(this.id_2499, "Stars");
    private final Cls_743 id_2506 = new Cls_743(this.id_2499, "Core C".concat("austic"));
    private final Cls_743 id_2507 = new Cls_743(this.id_2499, "Core Nebula");
    private final Cls_743 Cls_360 = new Cls_743(this.id_2499, "Radiant");
    private final Cls_743 id_1394 = new Cls_743(this.id_2499, "Sunset");
    private final Cls_366 id_2508 = new Cls_366(this, "Speed")
        .id_0154(Float.intBitsToFloat(Integer.reverse(-514660031) ^ -1084520886))
        .id_0155(Float.intBitsToFloat(-1696592102 ^ -633336038))
        .id_0156(Float.intBitsToFloat(-470043767 + 1506875716))
        .id_0157(1.0F);
    private final Cls_366 id_2509 = new Cls_366(this, "Scale")
        .id_0154(1.0F)
        .id_0155(Float.intBitsToFloat(-1121693637 ^ -58437573))
        .id_0156(Float.intBitsToFloat(-1645978388 - 1592024300))
        .id_0157(Float.intBitsToFloat(-1136334924 ^ -52107340));
    private final Cls_366 id_2510 = new Cls_366(this, "Intensity")
        .id_0154(Float.intBitsToFloat(Integer.reverse(-1138676948) ^ 240621138))
        .id_0155(Float.intBitsToFloat(Integer.rotateLeft(-1457598656 ^ 814180585, 19)))
        .id_0156(Float.intBitsToFloat(-196724332 ^ -825938949))
        .id_0157(Float.intBitsToFloat(Integer.reverse(1303633004) ^ 169351864));
    private final Cls_366 id_1799 = new Cls_366(this, "Alpha")
        .id_0154(Float.intBitsToFloat(-214661051 ^ -844295713))
        .id_0155(1.0F)
        .id_0156(Float.intBitsToFloat(-2050653811 ^ -1198961344))
        .id_0157(1.0F);
    private final Cls_214 id_2511 = new Cls_214(this, "Theme Color").id_0305(true);
    private final Cls_208 id_2512 = new Cls_208(this, "Custom Color", this::id_2513)
        .id_0303(
            new Cls_349(
                Float.intBitsToFloat(94851816 ^ 1188582120),
                Float.intBitsToFloat(Integer.rotateLeft(-1392030722 ^ -1357073410, 5)),
                Float.intBitsToFloat(Integer.reverse(1697097573) ^ -442833754),
                Float.intBitsToFloat(1931295044 ^ 811743556)
            )
        );
    public static Cls_733 id_2514 = new Cls_733(us.movy.moondlc.Moondlc.id("post/sky/water"), class_290.field_1592);
    private static class_10156 id_2515 = id_2514.id_10025;
    public static Cls_733 id_2516 = new Cls_733(us.movy.moondlc.Moondlc.id("post/sky/caustic"), class_290.field_1592);
    private static class_10156 id_2517 = id_2516.id_10025;
    public static Cls_733 id_2518 = new Cls_733(us.movy.moondlc.Moondlc.id("post/sky/nebula"), class_290.field_1592);
    private static class_10156 id_2519 = id_2518.id_10025;
    public static Cls_733 id_2520 = new Cls_733(us.movy.moondlc.Moondlc.id("post/sky/aurora"), class_290.field_1592);
    private static class_10156 id_2521 = id_2520.id_10025;
    public static Cls_733 id_2522 = new Cls_733(us.movy.moondlc.Moondlc.id("post/sky/starfall"), class_290.field_1592);
    private static class_10156 id_2523 = id_2522.id_10025;
    public static Cls_733 id_2524 = new Cls_733(us.movy.moondlc.Moondlc.id("post/sky/blackhole"), class_290.field_1592);
    private static class_10156 id_0163 = id_2524.id_10025;
    public static Cls_733 Cls_602 = new Cls_733(us.movy.moondlc.Moondlc.id("post/sky/plasma"), class_290.field_1592);
    private static class_10156 id_2525 = Cls_602.id_10025;
    public static Cls_733 id_2526 = new Cls_733(us.movy.moondlc.Moondlc.id("post/sky/voronoi"), class_290.field_1592);
    private static class_10156 id_2527 = id_2526.id_10025;
    public static Cls_733 id_2528 = new Cls_733(us.movy.moondlc.Moondlc.id("post/sky/stars"), class_290.field_1592);
    private static class_10156 id_2529 = id_2528.id_10025;
    private static Cls_733 id_2530 = new Cls_733(us.movy.moondlc.Moondlc.id("sky_caustic/data"), class_290.field_1575);
    private static class_10156 id_2475 = id_2530.id_10025;
    private static Cls_733 id_0083 = new Cls_733(us.movy.moondlc.Moondlc.id("sky_nebula/data"), class_290.field_1575);
    private static class_10156 id_2531 = id_0083.id_10025;
    private static Cls_733 id_0743 = new Cls_733(us.movy.moondlc.Moondlc.id("sky_radiant/data"), class_290.field_1575);
    private static class_10156 id_0343 = id_0743.id_10025;
    private static Cls_733 id_2532 = new Cls_733(us.movy.moondlc.Moondlc.id("sky_sunset/data"), class_290.field_1575);
    private static class_10156 Cls_724 = id_2532.id_10025;
    private long id_2533 = 7130890713223980857L ^ -7130890713223980858L;
    private static final int id_2534 = 2079226292;
    private static final int id_2535 = 1132132367;
    private static final int Cls_322 = 1054981149;
    private static final int id_2536 = 1830133494;
    private static final int l0gtl3h = 732038226;
    private static final int ynwskf8bs4 = 1678697368;

    private final Cls_255<Cls_657> onRender3D = e -> this.id_2562();

    public SkyShaderModule() {
        id_2498 = this;
    }



    @Override
    public void nc() {
        try {
            int var1 = -1991286000;
            var1 = Integer.rotateLeft(var1 * 272067573, 10) ^ -1438393437;
            var1 = System.identityHashCode(this) ^ var1;
            int var2 = var1 ^ -1125916255;
            if ((var2 ^ var1) != -1125916255) {
                int var10000 = (900498097 ^ var1) - 378768124;
            }

            if ((203 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        if (Cls_834.id_0025()) {
            throw null;
        }

        this.id_2533 = -2732704794783551835L ^ 2732704794783551834L;
    }

    private static Cls_743 id_2537(Cls_575 var0) {
        int var1 = -48965297;
        var1 = Integer.rotateLeft(var1 * -2130343567, 21) ^ 1932766801;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -167225473;
        if ((var2 ^ var1) != -167225473) {
            int var10000 = (186420784 ^ var1) + 1459579646;
        }

        return var0.id_0343();
    }

    private static String id_2538(String var0, int var1, int var2, int var3) {
        int var4 = 1725039829;
        var4 = Integer.rotateLeft(var4 * 2065048487, 6) ^ -2112578287;
        var4 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var4;
        var4 = var1 ^ var4;
        int var5 = var4 ^ -1587907305;
        if ((var5 ^ var4) != -1587907305) {
            int var10000 = (-947359294 ^ var4) + -150247474;
        }

        return id_2539(var0, var1, var2, var3);
    }

    private static boolean id_2540(String var0, Object var1) {
        int var2 = id_2541.id_2542(-1589741869);
        var2 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 24);
        int var3 = var2 ^ 1099821157;
        if ((var3 ^ var2) != 1099821157) {
            int var10000 = (Integer.rotateRight(-525105482 ^ var2, 15) - 974843717) * -525105481;
        }

        return var0.equals(var1);
    }

    private static CallSite id_2543(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 1516510068;
            var15 = Integer.rotateLeft(var15 * 2001713677, 4) ^ -454705055;
            int var16 = var15 ^ 2075107354;
            if ((var16 ^ var15) != 2075107354) {
                int var10000 = (566999918 ^ var15) - 1389023960;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.reverse((var4 ^ Cls_322 ^ var1.hashCode() ^ var5 + id_2536 + var8 * -2065909525) + Cls_322) ^ id_2536);
            }

            String[] var9 = id_2544(new String(var7));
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

    private static void id_2545(class_5944 var0, String var1, float var2) {
        try {
            int var3 = -1260369630;
            var3 = Integer.rotateLeft(var3 * 1948148427, 9) ^ -737056607;
            int var4 = var3 ^ 746160765;
            if ((var4 ^ var3) != 746160765) {
                int var10000 = (-1734751393 ^ var3) - 1093171323;
            }

            if ((947 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var5) {
            throw null;
        }

        if (Cls_834.id_0025()) {
            throw null;
        }

        if (var0.method_34582(var1) != null) {
            var0.method_34582(var1).method_1251(var2);
        }
    }

    private static void id_2546(class_5944 var0, String var1, float var2, float var3, float var4) {
        int var7 = 0;
        int var5 = id_2541.id_2542(2023869806);
        var5 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var5;
        var5 = Float.floatToIntBits(var4) ^ var5;
        int var6 = (var5 ^ 1156744731) + 1352434568 - 1352434568;

        while (true) {
            var7 = var6 ^ var5;
            if (var7 > -882662290) {
                if (var7 > -535102610) {
                    if (var7 > 1156744731) {
                        if (var7 == 1239963244) {
                            int var34 = (Integer.rotateLeft(-1879894315 ^ var5, 4) - 1926062854) * -1879894315;
                            var34 = (int)(5566933921646832463L ^ var5 ^ -8313500763666434222L);
                            var6 = var5 ^ -327276238;
                            var34 = Integer.rotateLeft(-629517599 ^ var5, 14) + 2033035386;
                            var34 = (int)(1785955274743671631L ^ var5 ^ 344669519953370176L);

                            try {
                                if ((-5838513461184240155L ^ var5 | 1L) == 0L) {
                                    throw new ArithmeticException();
                                }

                                var6 = (int)(var5 ^ 1156744731 ^ -2657577666881827774L ^ -2657577666881827774L);
                            } catch (ArithmeticException var8) {
                                var6 = var5 ^ 1156744731;
                            }

                            var7 += 5;
                            continue;
                        }

                        if (var7 == 1432806024) {
                            int var33 = Integer.rotateRight(-1480497241 ^ var5, 7) - 1422470260;
                            id_2547(var0, var1).method_1249(var2, var3, var4);

                            try {
                                var7 += 2;
                                if ((-3471995543737803211L ^ var5 | 1L) == 0L) {
                                    throw new IllegalStateException();
                                }

                                var6 = Integer.reverse(Integer.reverse(var5 ^ -1770723553));
                            } catch (IllegalStateException var11) {
                                var6 = Integer.reverse(Integer.reverse(var5 ^ -1770723553));
                            }

                            var7 += 3;
                            continue;
                        }

                        int var10000 = Integer.rotateRight(-621377370 ^ var5, 14) - -2009584811;
                    } else {
                        if (var7 == 313712982) {
                            int var44 = (Integer.rotateRight(-1334662821 ^ var5, 9) + 1648369984) * -1334662821;
                            var6 = Integer.reverse(Integer.reverse(var5 ^ -289601432));
                            var44 = (Integer.rotateLeft(-691940644 ^ var5, 13) - 97920991) * -691940643;
                            var44 = (int)(2123288380315354670L ^ var5 ^ 2477063776553899839L);
                            var6 = (var5 ^ 1156744731) + -1928767255 - -1928767255;
                            var7 -= 4;
                            continue;
                        }

                        if (var7 == 1156744731) {
                            int var40 = (Integer.rotateRight(-858824165 ^ var5, 12) + -780500864) * -858824165;
                            if (var0.method_34582(var1) != null) {
                                var6 = var5 ^ 1432806024;
                                var40 = Integer.rotateRight(-1615092990 ^ var5, 6) + 1544969337;
                            } else {
                                var6 = var5 ^ -1770723553;
                                var40 = Integer.rotateLeft(2052510305 ^ var5, 18) + -723445510;
                                var40 = (int)(-5123833740793681073L ^ var5 ^ 416727113991248921L);
                            }
                            continue;
                        }

                        int var38 = (Integer.rotateLeft(60745265 ^ var5, 3) + 1956347690) * 60745265;
                        var38 = (int)(-4527164308369118385L ^ var5 ^ 7883695296171487113L);
                    }
                } else {
                    if (var7 == -795099922) {
                        int var52 = (Integer.rotateLeft(-1502460620 ^ var5, 7) - 741605511) * -1502460619;
                        var52 = (int)(7067441427309062184L ^ var5 ^ -3719463161033168392L);
                        var6 = var5 ^ 1156744731 ^ 1667757663 ^ 1667757663;
                        var7 += 4;
                        continue;
                    }

                    if (var7 == -575836038) {
                        int var51 = Integer.rotateLeft(-1160356316 ^ var5, 10) - -1538062953;
                        var6 = (var5 ^ 1156744731) + 278870894 - 278870894;
                        var7 -= 4;
                        continue;
                    }

                    int var47 = Integer.rotateLeft(-1743558044 ^ var5, 6) - 1857519959;
                    if (var7 == -535102610) {
                        var47 = (Integer.rotateRight(492188306 ^ var5, 6) + -1848787223) * 492188307;
                        var47 = (int)(-6718423223229604886L ^ var5 ^ 5055851228717836375L);
                        var6 = Integer.reverse(Integer.reverse(var5 ^ 1276369460));
                        var47 = (int)(-7673248116494785456L ^ var5 ^ -5220532358729005353L);
                        var6 = var5 ^ 1156744731 ^ -1342331414 ^ -1342331414;
                        continue;
                    }
                }
            } else if (var7 > -1803871411) {
                if (var7 > -1770723553) {
                    if (var7 == -919184455) {
                        int var57 = Integer.rotateRight(523059875 ^ var5, 6) + -891768584;
                        var6 = (var5 ^ -531037227) + 1085527025 - 1085527025;
                        var57 = (Integer.rotateLeft(-1016697063 ^ var5, 11) + -1379593406) * -1016697063;
                        var57 = (int)(131942650131835727L ^ var5 ^ 9167221189972176504L);
                        var57 = (int)(-7010875901720103433L ^ var5 ^ 5077456680586350777L);
                        var6 = (var5 ^ 2141469169) + 207036700 - 207036700;
                        var57 = (int)(1317427363888480504L ^ var5 ^ 2241384502873524545L);
                        var6 = (var5 ^ 1156744731) + 1649818403 - 1649818403;
                        var7++;
                        continue;
                    }

                    if (var7 == -882662290) {
                        int var54 = (Integer.rotateLeft(1100424285 ^ var5, 11) - -173341058) * 1100424285;
                        var54 = (int)(-8996632535012938929L ^ var5 ^ -1607640918511801446L);
                        var6 = Integer.reverse(Integer.reverse(var5 ^ -2024352122));
                        var54 = Integer.rotateRight(-1596581533 ^ var5, 7) + 2118824504;

                        try {
                            if ((6223728696415624659L ^ var5 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var6 = Integer.reverse(Integer.reverse(var5 ^ 1156744731));
                        } catch (UnsupportedOperationException var9) {
                            var6 = (var5 ^ 1156744731) + 1196427875 - 1196427875;
                        }
                        continue;
                    }
                } else {
                    if (var7 == -1785497104) {
                        int var64 = (Integer.rotateRight(392430078 ^ var5, 5) - -646324995) * 392430079;
                        var64 = (int)(1389276688675937825L ^ var5 ^ -7285827804277142690L);
                        var6 = var5 ^ 1156744731;
                        var7 -= 2;
                        continue;
                    }

                    if (var7 == -1770723553) {
                        int var63 = (Integer.rotateRight(1875901402 ^ var5, 16) + -1903354207) * 1875901403;
                        return;
                    }

                    int var62 = Integer.rotateRight(-1201408478 ^ var5, 10) + 1484287321;
                }
            } else {
                if (var7 == -1857500713) {
                    int var71 = (Integer.rotateRight(145030550 ^ var5, 4) - 274224229) * 145030551;
                    var6 = var5 ^ 20467675;
                    var71 = Integer.rotateLeft(1091779180 ^ var5, 11) - -441339313;
                    var6 = (int)(var5 ^ 1156744731 ^ 5048745260002679933L ^ 5048745260002679933L);
                    var7++;
                    continue;
                }

                if (var7 == -1814258394) {
                    int var68 = (Integer.rotateRight(-1084896353 ^ var5, 10) - 801195900) * -1084896353;
                    var68 = (int)(784472494540368484L ^ var5 ^ -119513638222448617L);
                    var6 = (int)(var5 ^ -1176115450 ^ -5165298515000787044L ^ -5165298515000787044L);
                    var68 = (int)(2968044019998421798L ^ var5 ^ -4183861890332754000L);
                    var6 = (int)(var5 ^ 1156744731 ^ -4523850681463120795L ^ -4523850681463120795L);
                    var7 += 4;
                    continue;
                }

                if (var7 == -1803871411) {
                    int var67 = (Integer.rotateRight(-1237433737 ^ var5, 9) - 367504292) * -1237433737;

                    try {
                        var6 = (int)(var5 ^ 1156744731 ^ -6370289311383339127L ^ -6370289311383339127L);
                    } catch (NoSuchElementException var10) {
                        var6 = Integer.reverse(Integer.reverse(var5 ^ 1156744731));
                    }

                    var7 -= 3;
                    continue;
                }
            }

            int var66 = (Integer.rotateRight(-1214011914 ^ var5, 9) - 1093580805) * -1214011913;
            var6 = var5 ^ 1156744731 ^ -28649521 ^ -28649521;
        }
    }

    private void id_2548(class_10156 var1, float var2, float var3, float var4, float var5, float var6, float var7) {
        Matrix4f var8 = new Matrix4f(RenderSystem.getProjectionMatrix());
        Matrix4fStack var9 = RenderSystem.getModelViewStack();
        var9.pushMatrix();
        var9.identity();
        RenderSystem.setProjectionMatrix(new Matrix4f(), class_10366.field_54954);

        try {
            class_5944 var10 = RenderSystem.setShader(var1);
            if (var10 != null) {
                if (var10.method_34582("uTime") != null) var10.method_34582("uTime").method_1251(var2);
                if (var10.method_34582("uResolution") != null) var10.method_34582("uResolution").method_1255(var3, var4);
                if (var10.method_34582("uColor") != null) var10.method_34582("uColor").method_1249(var5, var6, var7);
                if (var10.method_34582("uAlpha") != null) var10.method_34582("uAlpha").method_1251(this.id_1799.id_0175());
                if (var10.method_34582("uSpeed") != null) var10.method_34582("uSpeed").method_1251(this.id_2508.id_0175());
                if (var10.method_34582("uScale") != null) var10.method_34582("uScale").method_1251(this.id_2509.id_0175());
                if (var10.method_34582("uIntensity") != null) var10.method_34582("uIntensity").method_1251(this.id_2510.id_0175());
                class_4184 var11 = mc.field_1773.method_19418();
                if (var10.method_34582("uCameraDir") != null) var10.method_34582("uCameraDir").method_1255((float)Math.toRadians(-var11.method_19330()), (float)Math.toRadians(var11.method_19329()));
                if (var10.method_34582("uFov") != null) var10.method_34582("uFov").method_1251(((Integer)mc.field_1690.method_41808().method_41753()).intValue());
                id_2549();
                Matrix4f var12 = new Matrix4f();
                class_287 var13 = class_289.method_1348().method_60827(class_5596.field_27382, class_290.field_1592);
                var13.method_22918(var12, -1.0F, -1.0F, 1.0F);
                var13.method_22918(var12, 1.0F, -1.0F, 1.0F);
                var13.method_22918(var12, 1.0F, 1.0F, 1.0F);
                var13.method_22918(var12, -1.0F, 1.0F, 1.0F);
                class_286.method_43433(var13.method_60800());
                return;
            }
        } finally {
            id_2550(var8);
            var9.popMatrix();
        }
    }

    private static String id_2551(Cls_743 var0) {
        int var1 = id_2541.id_2542(2107088882);
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -249596269;
        if ((var2 ^ var1) != -249596269) {
            int var10000 = Integer.rotateLeft(-1937184415 ^ var1, 4) + 150069754;
            var10000 = (int)(5636896344738425679L ^ var1 ^ 8343062458163343781L);
        }

        return var0.getName();
    }

    private static CallSite ouc7f58fg8nun(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ l0gtl3h ^ var1.hashCode() ^ var5 + ynwskf8bs4 + var8 * 183602575) + l0gtl3h) ^ ynwskf8bs4
                );
            }

            String[] var9 = g7ackolgy(new String(var7));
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

    private boolean id_2512() {
        int var1 = id_2541.id_2542(-548222444);
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 16);
        int var2 = var1 ^ -44790898;
        if ((var2 ^ var1) != -44790898) {
            int var10000 = (Integer.rotateRight(570835354 ^ var1, 7) + 589271265) * 570835355;
        }

        return this.id_2499.id_0343() == this.id_2506 || id_2537(this.id_2499) == this.id_2507 || id_2552(this.id_2499) == this.Cls_360 || this.id_2499.id_0343() == this.id_1394;
    }

    public static SkyShaderModule id_2553() {
        int var0 = -1289775050;
        var0 = Integer.rotateLeft(var0 * 326570573, 26) ^ -1565684634;
        int var1 = var0 ^ 1996424647;
        if ((var1 ^ var0) != 1996424647) {
            int var10000 = (-975135247 ^ var0) - 1108043474;
        }

        return id_2498;
    }

    private boolean id_2513() {
        try {
            int var1 = -1797886770;
            var1 = Integer.rotateLeft(var1 * 394321039, 17) ^ -430220813;
            int var2 = var1 ^ 459829258;
            if ((var2 ^ var1) != 459829258) {
                int var10000 = (-1883366204 ^ var1) + -1972250652;
            }

            if ((444 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        int var5 = !this.id_2511.id_0179() ? 1 : 0;
        if (Cls_834.id_0661() == 0) {
            var5 ^= 53307;
        }

        return var5 != 0;
    }

    private class_10156 id_2554() {
        class_10156 var1 = null;
        int var4 = 0;
        int var2 = -287543106;
        var2 = Integer.rotateLeft(var2 * -105347471, 26) ^ 234476267;
        var2 = Integer.rotateRight(System.identityHashCode(this) ^ var2, 27);
        int var3 = -10091023 + var2 + 932525214 - 932525214;

        while (true) {
            var4 = var3 - var2;
            if (var4 == -334921206) {
                int var10000 = (Integer.rotateRight(1375491379 ^ var2, 13) + -236195736) * 1375491379;
                var10000 = (int)(4489915459755432288L ^ var2 ^ 4166999743088021839L);
                var3 = Integer.reverse(Integer.reverse(-10091023 + var2));
                var4++;
            } else if (var4 != 1285874189) {
                if (var4 != -493036339) {
                    switch (var4) {
                        case -2146577719:
                            return var1;
                        case -1982073111:
                            int var83 = (Integer.rotateRight(894148414 ^ var2, 9) - 2022041533) * 894148415;
                            var1 = id_0343;

                            try {
                                if ((-7645846485344744431L ^ var2 | 1L) == 0L) {
                                    throw new ArithmeticException();
                                }

                                var3 = -2146577719 + var2 ^ -1631632336 ^ -1631632336;
                            } catch (ArithmeticException var11) {
                                var3 = Integer.reverse(Integer.reverse(-2146577719 + var2));
                            }

                            var4 -= 3;
                            break;
                        case -1846587295:
                            int var81 = (Integer.rotateLeft(896131057 ^ var2, 9) + 2083503466) * 896131057;
                            var81 = (int)(-586750204786185393L ^ var2 ^ 2227174164194148967L);
                            var1 = id_2475;

                            try {
                                var4 -= 5;
                                var3 = Integer.reverse(Integer.reverse(-2146577719 + var2));
                            } catch (IllegalStateException var9) {
                                var3 = (int)(-2146577719 + var2 ^ -886404341561125094L ^ -886404341561125094L);
                            }

                            var4 += 4;
                            break;
                        case -1843130813:
                            int var79 = (Integer.rotateRight(1049395127 ^ var2, 10) - -1755244956) * 1049395127;
                            if (id_2555(this.id_2499) != this.id_1394) {
                                try {
                                    var4++;
                                    if ((232241583477253289L ^ var2 | 1L) == 0L) {
                                        throw new NoSuchElementException();
                                    }

                                    var3 = -1982073111 + var2 ^ 1232464909 ^ 1232464909;
                                } catch (NoSuchElementException var12) {
                                    var3 = -1982073111 + var2 + 844327349 - 844327349;
                                }

                                var4--;
                            } else {
                                var79 = (int)(-2678281139355988220L ^ var2 ^ 6308466305572673656L);
                                var3 = 240847463 + var2;
                            }
                            break;
                        case -1784863641:
                            int var77 = (Integer.rotateLeft(1403319869 ^ var2, 13) - 626487454) * 1403319869;
                            var77 = (int)(-7992103731030856881L ^ var2 ^ 5580104086771503101L);
                            if (this.id_2499.id_0343() == this.id_2507) {
                                var3 = (int)(1736733232 + var2 ^ 7716097284138712917L ^ 7716097284138712917L);
                                var4--;
                            } else {
                                try {
                                    var4 -= 3;
                                    if ((5164119462952871679L ^ var2 | 1L) == 0L) {
                                        throw new IllegalArgumentException();
                                    }

                                    var3 = -1843130813 + var2;
                                } catch (IllegalArgumentException var8) {
                                    var3 = -1843130813 + var2 ^ 1847609903 ^ 1847609903;
                                }

                                var4++;
                            }
                            break;
                        case -1252013408:
                            int var75 = Integer.rotateRight(-1796077214 ^ var2, 5) + 229425689;
                            var3 = -1002878635 + var2 ^ 1335925177 ^ 1335925177;
                            var75 = Integer.rotateLeft(344414756 ^ var2, 5) - -2134799977;
                            var3 = (int)(-10091023 + var2 ^ -4942226093850813838L ^ -4942226093850813838L);
                            break;
                        case -146006801:
                            int var73 = Integer.rotateRight(-495824050 ^ var2, 15) - 1882568109;
                            var3 = 167647764 + var2 ^ 1745565447 ^ 1745565447;
                            var73 = (Integer.rotateLeft(1769543384 ^ var2, 16) + -905485469) * 1769543385;
                            var3 = (int)(-10091023 + var2 ^ -5051291469577590797L ^ -5051291469577590797L);
                            break;
                        case -10091023:
                            int var69 = (Integer.rotateRight(-557224558 ^ var2, 14) + -20847639) * -557224557;
                            if (id_2556(this.id_2499) != this.id_2506) {
                                var3 = -1755804577 + var2 ^ -673658674 ^ -673658674;
                                var69 = Integer.rotateLeft(-145018751 ^ var2, 17) + -127369510;
                                var69 = (int)(3884810684543069007L ^ var2 ^ -4609290070154164734L);
                                var3 = (int)(-1784863641 + var2 ^ 2579585740793618808L ^ 2579585740793618808L);
                            } else {
                                var3 = 1578405433 + var2 + 798474875 - 798474875;
                                var69 = Integer.rotateRight(-1699182517 ^ var2, 6) + -1061806000;
                                var3 = -1846587295 + var2;
                                var4--;
                            }
                            break;
                        case -3112206:
                            int var64 = Integer.rotateRight(566248387 ^ var2, 7) + 447075288;
                            var3 = Integer.reverse(Integer.reverse(-1810761531 + var2));
                            var64 = Integer.rotateLeft(-1891699327 ^ var2, 4) + 1560107482;
                            var64 = (int)(5587942101340187471L ^ var2 ^ 5334657907079853769L);
                            var3 = 2017338281 + var2 + -1974337678 - -1974337678;
                            var64 = (Integer.rotateLeft(895668149 ^ var2, 9) - 2069153318) * 895668149;
                            var64 = (int)(-589864313773823153L ^ var2 ^ 4494736576575193713L);
                            var3 = (int)(-10091023 + var2 ^ 3388995157079681388L ^ 3388995157079681388L);
                            var4 += 3;
                            break;
                        case 37621705:
                            int var63 = Integer.rotateRight(-943341433 ^ var2, 11) - 894431124;
                            var3 = -10091023 + var2;
                            var4 += 4;
                            break;
                        case 63658091:
                            int var59 = (Integer.rotateRight(-677321030 ^ var2, 13) + 551129025) * -677321029;
                            var3 = (int)(716738324 + var2 ^ -7744918599669838927L ^ -7744918599669838927L);
                            var59 = (Integer.rotateLeft(-408638255 ^ var2, 15) + 290360458) * -408638255;
                            var59 = (int)(2672326642194770767L ^ var2 ^ -529028807756486659L);
                            var3 = -1943638861 + var2 + -660534410 - -660534410;
                            var59 = Integer.rotateRight(1085919591 ^ var2, 11) - -622986572;
                            var3 = (int)(-10091023 + var2 ^ -1816323742034011410L ^ -1816323742034011410L);
                            break;
                        case 240847463:
                            int var58 = Integer.rotateRight(-652562801 ^ var2, 14) - 1318634124;
                            var1 = Cls_724;
                            var3 = -2146577719 + var2;
                            var4 -= 4;
                            break;
                        case 273093920:
                            int var55 = (Integer.rotateRight(-1226570502 ^ var2, 9) + 704264577) * -1226570501;
                            var3 = -1952993377 + var2 ^ 1879530103 ^ 1879530103;
                            var55 = Integer.rotateRight(437819723 ^ var2, 6) + 760754000;
                            var3 = 1613780061 + var2 + 758026447 - 758026447;
                            var55 = (Integer.rotateRight(25290294 ^ var2, 3) - 857243589) * 25290295;
                            var3 = -10091023 + var2 + -1581004960 - -1581004960;
                            break;
                        case 559390905:
                            int var54 = Integer.rotateRight(1720167822 ^ var2, 15) - 1858839405;
                            var1 = id_0343;
                            var3 = -2146577719 + var2 ^ -1808544232 ^ -1808544232;
                            break;
                        case 725290406:
                            int var53 = Integer.rotateLeft(-1219554680 ^ var2, 9) + 921755059;

                            try {
                                if ((1518992832288309281L ^ var2 | 1L) == 0L) {
                                    throw new IllegalArgumentException();
                                }

                                var3 = -10091023 + var2 ^ -1965627485 ^ -1965627485;
                            } catch (IllegalArgumentException var5) {
                                var3 = Integer.reverse(Integer.reverse(-10091023 + var2));
                            }

                            var4++;
                            break;
                        case 1071062707:
                            int var51 = Integer.rotateLeft(-679838291 ^ var2, 13) - 473093934;
                            var51 = (int)(1569737086235634511L ^ var2 ^ 6507845610009888320L);
                            var3 = -10091023 + var2 + 815287563 - 815287563;
                            break;
                        case 1380195795:
                            int var49 = (Integer.rotateRight(1682054966 ^ var2, 15) - 677340869) * 1682054967;
                            var3 = -763834666 + var2 ^ 1639843980 ^ 1639843980;
                            var49 = (Integer.rotateRight(-386352097 ^ var2, 16) - 981231356) * -386352097;

                            try {
                                var3 = Integer.reverse(Integer.reverse(-10091023 + var2));
                            } catch (IllegalArgumentException var7) {
                                var3 = (int)(-10091023 + var2 ^ 834060100717678774L ^ 834060100717678774L);
                            }

                            var4 += 5;
                            break;
                        case 1736733232:
                            int var48 = Integer.rotateRight(1001772422 ^ var2, 10) - 1063418485;
                            var1 = id_2531;

                            try {
                                if ((-4631817060332002445L ^ var2 | 1L) == 0L) {
                                    throw new IllegalArgumentException();
                                }

                                var3 = Integer.reverse(Integer.reverse(-2146577719 + var2));
                            } catch (IllegalArgumentException var10) {
                                var3 = -2146577719 + var2;
                            }

                            var4 -= 4;
                            break;
                        case 1762605815:
                            int var47 = Integer.rotateLeft(5032548 ^ var2, 3) - 229253463;

                            try {
                                if ((-609454460094922699L ^ var2 | 1L) == 0L) {
                                    throw new ArithmeticException();
                                }

                                var3 = Integer.reverse(Integer.reverse(-10091023 + var2));
                            } catch (ArithmeticException var6) {
                                var3 = -10091023 + var2 + 706735422 - 706735422;
                            }

                            var4 += 3;
                            break;
                        default:
                            int var45 = (Integer.rotateLeft(-1526910083 ^ var2, 7) - -16327842) * -1526910083;
                            var45 = (int)(7372284013900524367L ^ var2 ^ -4039584717291822770L);
                            var3 = -10091023 + var2 ^ -1373740776 ^ -1373740776;
                    }
                } else {
                    int var84 = Integer.rotateLeft(763479564 ^ var2, 8) - -2028692817;
                    var84 = (int)(-7886180760618482576L ^ var2 ^ -5930153212995270452L);
                    var3 = Integer.reverse(Integer.reverse(644692615 + var2));
                    var84 = (int)(3604660859856289688L ^ var2 ^ 6528110914281392605L);
                    var3 = (int)(-10091023 + var2 ^ -7413751010183536938L ^ -7413751010183536938L);
                    var4 += 2;
                }
            } else {
                int var87 = (Integer.rotateLeft(-1814790448 ^ var2, 5) + -350684565) * -1814790447;
                var3 = (int)(-10091023 + var2 ^ 8721827262580085701L ^ 8721827262580085701L);
                var4--;
            }
        }
    }

    private class_10156 id_2557() {
        int var3 = -1839647164;
        var3 = Integer.rotateLeft(var3 * -1483677807, 23) ^ -1775464148;
        int var4 = var3 ^ 272614875;
        if ((var4 ^ var3) != 272614875) {
            int var10000 = (-2107182177 ^ var3) - -2074138709;
        }

        if (id_1281(this.id_2499) == null) {
            return id_2515;
        }

        String var1 = id_2551(this.id_2499.id_0343());
        int var2 = -1;
        switch (var1.hashCode()) {
            case -2073142414:
                if (id_2540(var1, "Caustic")) {
                    var2 = 0;
                }
                break;
            case -1992528846:
                if (var1.equals("Voronoi")) {
                    var2 = 332778558 - 332778552;
                }
                break;
            case -1965582497:
                if (var1.equals("Nebula")) {
                    var2 = 1;
                }
                break;
            case -1901891230:
                if (var1.equals("Plasma")) {
                    var2 = 5;
                }
                break;
            case -959053505:
                if (id_2558(var1, "BlackHole")) {
                    var2 = 4;
                }
                break;
            case 80204865:
                if (var1.equals(id_2539("ê´ ë¶¬è°¬é€\ue3d4", id_2559(312585484) ^ -1570999729, 26571250 - 475120095, Integer.rotateLeft(-225258839 ^ 957166256, 28)))) {
                    var2 = 627080966 - 627080959;
                }
                break;
            case 1381026029:
                if (var1.equals(id_0911("ëŽ«êŒ§éŠ§è·‹id_2560\uece6\udc16ì¾", id_2561(2144332399 ^ 515261913, 3), 29376704 - -105964397, Integer.reverse(1156501305) ^ 4884771))) {
                    var2 = 3;
                }
                break;
            case 1972453248:
                if (var1.equals("Aurora")) {
                    var2 = 2;
                }
        }
        return switch (var2) {
            case 0 -> id_2517;
            case 1 -> id_2519;
            case 2 -> id_2521;
            case 3 -> id_2523;
            case 4 -> id_0163;
            case 5 -> id_2525;
            case 6 -> id_2527;
            case 7 -> id_2529;
            default -> id_2515;
        };
    }

    public void id_2562() {
        if (mc.field_1724 != null && mc.field_1687 != null) {
            if (this.id_2533 < 0L) {
                this.id_2533 = System.currentTimeMillis();
            }

            float var1 = (float)(System.currentTimeMillis() - this.id_2533) / 1000.0F;
            float var2 = mc.method_22683().method_4489();
            float var3 = mc.method_22683().method_4506();
            Cls_349 var4 = this.id_2511.id_0179() ? Cls_312.AutoToolModule() : this.id_2512.id_0337();
            float var5 = var4.id_0349() / 255.0F;
            float var6 = var4.id_0325() / 255.0F;
            float var7 = var4.id_0352() / 255.0F;
            if (this.id_2512()) {
                this.id_2563(this.id_2554(), var1, var5, var6, var7);
            } else {
                this.id_2548(this.id_2557(), var1, var2, var3, var5, var6, var7);
            }
        }
    }

    private void id_2563(class_10156 var1, float var2, float var3, float var4, float var5) {
        Matrix4f var6 = new Matrix4f(RenderSystem.getProjectionMatrix());
        Matrix4fStack var7 = RenderSystem.getModelViewStack();
        var7.pushMatrix();
        var7.identity();
        RenderSystem.setProjectionMatrix(new Matrix4f(), class_10366.field_54954);

        try {
            class_5944 var8 = RenderSystem.setShader(var1);
            if (var8 != null) {
                class_4184 var9 = mc.field_1773.method_19418();
                id_2545(var8, "Time", var2 * this.id_2508.id_0175());
                id_2546(var8, "Accent", var3, var4, var5);
                id_2545(var8, "CameraYaw", (float)Math.toRadians(-var9.method_19330()));
                id_2545(var8, "CameraPitch", (float)Math.toRadians(var9.method_19329()));
                if (var8.method_34582("ColorModulator") != null) {
                    var8.method_34582("ColorModulator").method_35657(1.0F, 1.0F, 1.0F, this.id_1799.id_0175());
                }

                id_2549();
                Matrix4f var10 = new Matrix4f();
                class_287 var11 = class_289.method_1348().method_60827(class_5596.field_27382, class_290.field_1575);
                var11.method_22918(var10, -1.0F, -1.0F, 1.0F).method_22913(0.0F, 0.0F).method_39415(-1);
                var11.method_22918(var10, 1.0F, -1.0F, 1.0F).method_22913(1.0F, 0.0F).method_39415(-1);
                var11.method_22918(var10, 1.0F, 1.0F, 1.0F).method_22913(1.0F, 1.0F).method_39415(-1);
                var11.method_22918(var10, -1.0F, 1.0F, 1.0F).method_22913(0.0F, 1.0F).method_39415(-1);
                class_286.method_43433(var11.method_60800());
                return;
            }
        } finally {
            id_2550(var6);
            var7.popMatrix();
        }
    }

    private static void id_2549() {
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.enableDepthTest();
        RenderSystem.depthFunc(515);
        RenderSystem.depthMask(false);
        RenderSystem.disableCull();
    }

    private static void id_2550(Matrix4f var0) {
        RenderSystem.depthMask(true);
        RenderSystem.enableCull();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableBlend();
        RenderSystem.depthFunc(515);
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
        RenderSystem.setProjectionMatrix(var0, class_10366.field_54953);
    }

    private static String[] g7ackolgy(String var0) {
        return var0.split("\u0006\u001b", -1);
    }

    private static Cls_743 id_2552(Cls_575 var0) {
        int var1 = -1353204916;
        var1 = Integer.rotateLeft(var1 * -11573233, 20) ^ -1896828992;
        int var2 = var1 ^ 2109915387;
        if ((var2 ^ var1) != 2109915387) {
            int var10000 = (-761955401 ^ var1) + 2040711250;
        }

        return var0.id_0343();
    }

    private static String id_0911(String var0, int var1, int var2, int var3) {
        int var4 = id_2541.id_2542(327662080);
        var4 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var4;
        var4 = var1 ^ var4;
        int var5 = var4 ^ 2062303919;
        if ((var5 ^ var4) != 2062303919) {
            int var10000 = Integer.rotateRight(1768683695 ^ var4, 16) - -932135828;
        }

        return id_2539(var0, var1, var2, var3);
    }

    private static String[] id_2544(String var0) {
        int var5 = -298868999;
        var5 = Integer.rotateLeft(var5 * -397929897, 20) ^ -268176756;
        int var6 = var5 ^ -356580914;
        if ((var6 ^ var5) != -356580914) {
            int var10000 = (76586807 ^ var5) + 1743565513;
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

    private static int id_2561(int var0, int var1) {
        int var2 = 1158529164;
        var2 = Integer.rotateLeft(var2 * -1337383683, 20) ^ 1896640134;
        var2 = var0 ^ var2;
        var2 = var1 ^ var2;
        int var3 = var2 ^ -732809424;
        if ((var3 ^ var2) != -732809424) {
            int var10000 = (-1855981636 ^ var2) - -718444431;
        }

        return Integer.rotateLeft(var0, var1);
    }

    private static Cls_743 id_1281(Cls_575 var0) {
        int var1 = -2003918217;
        var1 = Integer.rotateLeft(var1 * -32749675, 4) ^ -629363502;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 27);
        int var2 = var1 ^ 1212910494;
        if ((var2 ^ var1) != 1212910494) {
            int var10000 = (-1060820503 ^ var1) + 1124880509;
        }

        return var0.id_0343();
    }

    private static String id_2564(String var0, int var1, int var2, int var3) {
        int var4 = id_2541.id_2542(1431856908);
        var4 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var4;
        var4 = var1 ^ var4;
        int var5 = var4 ^ -1227231253;
        if ((var5 ^ var4) != -1227231253) {
            int var10000 = Integer.rotateRight(-478050073 ^ var4, 15) - -1861405900;
        }

        return id_2539(var0, var1, var2, var3);
    }

    private static int id_2559(int var0) {
        int var1 = -311744447;
        var1 = Integer.rotateLeft(var1 * -138563449, 17) ^ 270969052;
        var1 = Integer.rotateLeft(var0 ^ var1, 21);
        int var2 = var1 ^ 234944585;
        if ((var2 ^ var1) != 234944585) {
            int var10000 = (-479473656 ^ var1) + 350194565;
        }

        return Integer.reverse(var0);
    }

    private static Cls_743 id_2555(Cls_575 var0) {
        int var1 = 1559775425;
        var1 = Integer.rotateLeft(var1 * 432970985, 16) ^ -105044247;
        int var2 = var1 ^ -1160506846;
        if ((var2 ^ var1) != -1160506846) {
            int var10000 = (-433300765 ^ var1) + 48001090;
        }

        return var0.id_0343();
    }

    private static Cls_743 id_2556(Cls_575 var0) {
        int var1 = 329818932;
        var1 = Integer.rotateLeft(var1 * -626657641, 9) ^ -584760198;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -190121238;
        if ((var2 ^ var1) != -190121238) {
            int var10000 = (-419276322 ^ var1) + 1548407919;
        }

        return var0.id_0343();
    }

    private static boolean id_2558(String var0, Object var1) {
        int var2 = 1874470977;
        var2 = Integer.rotateLeft(var2 * 992878371, 24) ^ 1567105029;
        var2 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 6);
        int var3 = var2 ^ 1479256080;
        if ((var3 ^ var2) != 1479256080) {
            int var10000 = (932282449 ^ var2) + -833331647;
        }

        return var0.equals(var1);
    }

    private static class_284 id_2547(class_5944 var0, String var1) {
        int var2 = -938695716;
        var2 = Integer.rotateLeft(var2 * 2132178851, 18) ^ -700178108;
        var2 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 18);
        int var3 = var2 ^ -494901643;
        if ((var3 ^ var2) != -494901643) {
            int var10000 = (713868713 ^ var2) - 457186556;
        }

        return var0.method_34582(var1);
    }

    private static String id_2539(String var0, int var1, int var2, int var3) {
        int var6 = -1822460272;
        var6 = Integer.rotateLeft(var6 * 437972405, 16) ^ -329890848;
        var6 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var6, 19);
        int var7 = var6 ^ 594519635;
        if ((var7 ^ var6) != 594519635) {
            int var10000 = (-1338978109 ^ var6) - -155244000;
        }

        if (Cls_834.id_0025()) {
            throw null;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ 348888198 ^ var2 - var5) + id_2535, 10) ^ id_2534 + var5 * 1866395499);
        }

        return new String(var4);
    }
}
