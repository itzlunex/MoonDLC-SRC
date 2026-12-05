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
import net.minecraft.class_10142;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_286;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_2960;
import net.minecraft.class_3532;
import net.minecraft.class_4587;
import net.minecraft.class_638;
import net.minecraft.class_7833;
import net.minecraft.class_2350.class_2351;
import net.minecraft.class_293.class_5596;
import org.joml.Matrix4f;
import us.movy.moondlc.Moondlc;

@ModuleInfo(name = "Jump Circles", category = ModuleCategory.Cls_213, desc = "Draws animated Vega circles when you jump")
public final class JumpCirclesModule extends ModuleBase {
    private static class_2960 id_1687 = Moondlc.id("images/circle/glow_fat.png");
    private static class_2960 id_8865 = Moondlc.id("images/circle/lean.png");
    private static class_2960 id_4756 = Moondlc.id("images/circle/glow_fat.png");
    private static class_2960 id_2976 = Moondlc.id("images/circle/lean.png");
    private static class_2960[] id_10238 = new class_2960[0];
    private static class_2960[] id_4191 = new class_2960[0];
    private static final int id_7940 = 128;
    private final Cls_366 id_11045 = new Cls_366(this, "Max Time", this::id_5831)
        .id_0154(Float.intBitsToFloat(Integer.rotateLeft(2123360608 ^ 1499457890, 29)))
        .id_0155(Float.intBitsToFloat(Integer.rotateLeft(1982602714 ^ 1982112410, 11)))
        .id_0156(Float.intBitsToFloat(-171668184 ^ -1223914200))
        .id_0157(Float.intBitsToFloat(-290993677 ^ -1409480205))
        .id_4266("ms");
    private final Cls_366 id_2305 = new Cls_366(this, "Range", this::id_5831)
        .id_0154(1.0F)
        .id_0155(Float.intBitsToFloat(Integer.rotateLeft(-704628860 ^ -700418172, 8)))
        .id_0156(Float.intBitsToFloat(-1775079977 + -1483055370))
        .id_0157(2.0F);
    private final Cls_575 id_11046 = new Cls_575(this, "Texture");
    private final Cls_743 id_8373 = new Cls_743(this.id_11046, "Circle");
    private final Cls_743 id_7806 = new Cls_743(this.id_11046, "KonchalEbal");
    private final Cls_743 id_11047 = new Cls_743(this.id_11046, "CubicalPieces");
    private final Cls_743 id_11048 = new Cls_743(this.id_11046, "Leeches");
    private final Cls_743 id_1717 = new Cls_743(this.id_11046, "Lean");
    private final Cls_743 id_11049 = new Cls_743(this.id_11046, "Glow");
    private final Cls_743 id_11050 = new Cls_743(this.id_11046, "Mercury");
    private final Cls_575 id_11051 = new Cls_575(this, "Color Mode");
    private final Cls_743 WaypointsModule = new Cls_743(this.id_11051, "Client");
    private final Cls_743 id_5462 = new Cls_743(this.id_11051, "Rainbow").id_1416();
    private final Cls_743 id_3926 = new Cls_743(this.id_11051, "Picker");
    private final Cls_743 id_11052 = new Cls_743(this.id_11051, "Picker Fade");
    private final Cls_208 id_3752 = new Cls_208(this, "Primary Color", this::id_11053)
        .id_0303(
            new Cls_349(
                Float.intBitsToFloat(536430634 + 595965910), Float.intBitsToFloat(-1306953595 ^ -256280443), 0.0F, Float.intBitsToFloat(1620731362 - 488334818)
            )
        );
    private final Cls_208 id_9345 = new Cls_208(this, "Secondary Color", this::id_11054)
        .id_0303(
            new Cls_349(
                Float.intBitsToFloat(Integer.reverse(510670170) ^ 433262200),
                Float.intBitsToFloat(1273560556 + -148569580),
                0.0F,
                Float.intBitsToFloat(Integer.reverse(-117300249) ^ -1531232097)
            )
        );
    private final Cls_214 id_11055 = new Cls_214(this, "Deep".concat("est Light"), this::id_5831).id_0305(true);
    private final Cls_366 id_10048 = new Cls_366(this, "Mercu".concat("ry Layers"), this::Cls_006)
        .id_0154(2.0F)
        .id_0155(Float.intBitsToFloat(488975316 ^ 1555377108))
        .id_0156(1.0F)
        .id_0157(Float.intBitsToFloat(-1626498963 - 1571657837));
    private final Cls_366 id_11056 = new Cls_366(this, "Mercury Height", this::id_5705)
        .id_0154(Float.intBitsToFloat(1533095533 ^ 1732442471))
        .id_0155(Float.intBitsToFloat(-1143842969 - 2116976733))
        .id_0156(Float.intBitsToFloat(-1971375450 - 1322998684))
        .id_0157(Float.intBitsToFloat(615469780 + 407269307));
    private final Cls_366 Cls_231 = new Cls_366(this, "Size", this::id_10196)
        .id_0154(Float.intBitsToFloat(Integer.reverse(2089924722) ^ 1943094771))
        .id_0155(Float.intBitsToFloat(268046093 ^ 1337593613))
        .id_0156(Float.intBitsToFloat(Integer.rotateLeft(467005925 ^ 790807254, 6)))
        .id_0157(2.0F);
    private final Cls_366 id_11057 = new Cls_366(this, "Life Time", this::id_11058)
        .id_0154(1.0F)
        .id_0155(Float.intBitsToFloat(Integer.reverse(1403364448) ^ 1205183946))
        .id_0156(1.0F)
        .id_0157(Float.intBitsToFloat(1180047181 + -87430989));
    private final Cls_366 id_4508 = new Cls_366(this, "Spawn Dur", this::id_11059)
        .id_0154(1.0F)
        .id_0155(Float.intBitsToFloat(-2024378973 ^ -962171485))
        .id_0156(1.0F)
        .id_0157(Float.intBitsToFloat(-1435554621 ^ -357618493));
    private final Cls_366 id_1357 = new Cls_366(this, "Dying Dur", this::id_11060)
        .id_0154(1.0F)
        .id_0155(Float.intBitsToFloat(458492685 ^ 1520700173))
        .id_0156(1.0F)
        .id_0157(Float.intBitsToFloat(-1487659337 ^ -405528905));
    private final List<Cls_455> id_9268 = new ArrayList<>();
    private int id_8931;
    private long id_7228;
    private int Cls_065;
    private boolean id_7770;
    private final Cls_255<Cls_479> id_8604 = this::id_11061;
    private final Cls_255<Cls_657> id_6266 = this::id_11062;
    private static final int id_11063 = -2045827420;
    private static final int id_9903 = -227169343;
    private static final int id_11064 = 259337844;
    private static final int id_8166 = 985275735;
    private static final int fadh5ck0 = 2116829158;
    private static final int lan8b3puon = 1368762953;



    @Override
    public void nc() {
        int var3 = 0;
        int var1 = 1872733412;
        var1 = Integer.rotateLeft(var1 * 2054580915, 18) ^ -65081031;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 12);
        int var2 = Integer.reverse(Integer.reverse(var1 ^ -1460363528));

        while (true) {
            var3 = var2 ^ var1;
            if (var3 > -1001888334) {
                if (var3 > -305297935) {
                    if (var3 > 351760217) {
                        if (var3 == 974598098) {
                            int var37 = (Integer.rotateLeft(139366456 ^ var1, 4) + 98637315) * 139366457;
                            var2 = (var1 ^ -65831232) + -821696121 - -821696121;
                            var37 = Integer.rotateLeft(1886143680 ^ var1, 17) + -1585843589;
                            var2 = var1 ^ -1148086992 ^ -1059600215 ^ -1059600215;
                            var37 = Integer.rotateLeft(2131419141 ^ var1, 18) - 1722728406;
                            var37 = (int)(-4775981401733010609L ^ var1 ^ 6989730770138486433L);
                            var2 = var1 ^ -1460363528 ^ -877190316 ^ -877190316;
                            continue;
                        }

                        if (var3 == 984680500) {
                            int var10000 = Integer.rotateRight(-799688693 ^ var1, 13) + 1052698768;
                            var10000 = (int)(-7711621444999763313L ^ var1 ^ 6863061084244837412L);
                            var2 = (var1 ^ -1373081472) + 1540018554 - 1540018554;
                            var10000 = (int)(9107471272787495946L ^ var1 ^ -8877213244684283623L);
                            var2 = (int)(var1 ^ -1460363528 ^ -3073642969209108567L ^ -3073642969209108567L);
                            continue;
                        }
                    } else {
                        if (var3 == 19430963) {
                            int var48 = (Integer.rotateLeft(530126108 ^ var1, 6) - -672715361) * 530126109;
                            var2 = var1 ^ -232942849 ^ 1556196360 ^ 1556196360;
                            var48 = (Integer.rotateLeft(-1261214952 ^ var1, 9) + -369713373) * -1261214951;
                            var2 = Integer.reverse(Integer.reverse(var1 ^ 810692186));
                            var48 = (Integer.rotateRight(1161355511 ^ var1, 11) - 1715526948) * 1161355511;
                            var2 = var1 ^ -1460363528;
                            var3 += 3;
                            continue;
                        }

                        if (var3 == 351760217) {
                            int var43 = Integer.rotateLeft(24957441 ^ var1, 3) + 846925146;
                            var43 = (int)(-4337392793303061681L ^ var1 ^ 362683918462757453L);
                            var2 = Integer.reverse(Integer.reverse(var1 ^ 826583189));
                            var43 = Integer.rotateRight(-679759606 ^ var1, 13) + 475533169;
                            var2 = var1 ^ 646735701;
                            var43 = Integer.rotateLeft(-1538869695 ^ var1, 7) + -387075814;
                            var43 = (int)(7418581407709326159L ^ var1 ^ -3636512550642163655L);
                            var2 = (var1 ^ -1460363528) + 2017965398 - 2017965398;
                            var3 += 3;
                            continue;
                        }

                        int var41 = Integer.rotateLeft(1854599397 ^ var1, 16) - 1731250934;
                        var41 = (int)(-6036971018015937713L ^ var1 ^ 4665873362415318433L);
                    }
                } else {
                    if (var3 == -652447257) {
                        int var58 = Integer.rotateLeft(-912965304 ^ var1, 12) + 1836091123;
                        var2 = Integer.reverse(Integer.reverse(var1 ^ -1477551539));
                        var58 = Integer.rotateLeft(-1806218495 ^ var1, 5) + -84954022;
                        var58 = (int)(6261662903457606479L ^ var1 ^ 3965563620359208986L);

                        try {
                            var3 += 5;
                            var2 = var1 ^ -1460363528;
                        } catch (UnsupportedOperationException var4) {
                            var2 = (var1 ^ -1460363528) + -636199574 - -636199574;
                        }

                        var3--;
                        continue;
                    }

                    if (var3 == -324856144) {
                        int var56 = Integer.rotateLeft(665514792 ^ var1, 7) + -770633453;
                        Cls_834.id_0022();
                        var2 = Integer.reverse(Integer.reverse(var1 ^ 732164377));
                        var56 = (Integer.rotateLeft(1525531988 ^ var1, 14) - 120095847) * 1525531989;
                        var2 = Integer.reverse(Integer.reverse(var1 ^ -1887175631));
                        var3 += 2;
                        continue;
                    }

                    int var51 = (Integer.rotateLeft(1927279857 ^ var1, 17) + -310622102) * 1927279857;
                    var51 = (int)(-5733826917684679857L ^ var1 ^ 5253593113787157771L);
                    if (var3 == -305297935) {
                        var51 = Integer.rotateLeft(1345826568 ^ var1, 13) + -1155804877;
                        var2 = var1 ^ -642292570;
                        var51 = Integer.rotateLeft(-1145441208 ^ var1, 10) + -1075694605;
                        var2 = (int)(var1 ^ 1191422231 ^ 5262508581124539925L ^ 5262508581124539925L);
                        var51 = (Integer.rotateRight(-2086962145 ^ var1, 3) - -198072580) * -2086962145;
                        var2 = (int)(var1 ^ -1460363528 ^ 5464257276340891269L ^ 5464257276340891269L);
                        var3 += 2;
                        continue;
                    }
                }
            } else if (var3 > -1887175631) {
                if (var3 > -1460363528) {
                    if (var3 == -1085158569) {
                        int var63 = (Integer.rotateLeft(1727228656 ^ var1, 15) + 2077725259) * 1727228657;

                        try {
                            var3 -= 4;
                            if ((7510917367674120011L ^ var1 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var2 = (var1 ^ -1460363528) + 764068408 - 764068408;
                        } catch (NoSuchElementException var5) {
                            var2 = (int)(var1 ^ -1460363528 ^ 9118948313217848383L ^ 9118948313217848383L);
                        }

                        var3++;
                        continue;
                    }

                    if (var3 == -1001888334) {
                        int var61 = Integer.rotateRight(564910851 ^ var1, 7) + 405611672;
                        var2 = (int)(var1 ^ -1460363528 ^ 3323898799749295015L ^ 3323898799749295015L);
                        var61 = Integer.rotateRight(1239462242 ^ var1, 12) + -158131687;
                        var3--;
                        continue;
                    }
                } else {
                    if (var3 == -1788689745) {
                        int var65 = Integer.rotateRight(1933512939 ^ var1, 17) + -117396560;
                        var2 = (int)(var1 ^ 903359013 ^ -5772765114725826524L ^ -5772765114725826524L);
                        var65 = Integer.rotateRight(-598885913 ^ var1, 14) - -1312349644;
                        var65 = (int)(3068058539375251522L ^ var1 ^ 2344184707788568822L);
                        var2 = Integer.reverse(Integer.reverse(var1 ^ -1460363528));
                        var3 += 4;
                        continue;
                    }

                    if (var3 == -1460363528) {
                        int var64 = Integer.rotateRight(1235489002 ^ var1, 12) + -281302127;
                        if (Cls_834.id_0021()) {
                            var2 = Integer.reverse(Integer.reverse(var1 ^ -1887175631));
                            var3 -= 5;
                        } else {
                            try {
                                var3 += 3;
                                if ((-384594118814172893L ^ var1 | 1L) == 0L) {
                                    throw new ArithmeticException();
                                }

                                var2 = var1 ^ -324856144 ^ 1253754061 ^ 1253754061;
                            } catch (ArithmeticException var6) {
                                var2 = Integer.reverse(Integer.reverse(var1 ^ -324856144));
                            }

                            var3++;
                        }
                        continue;
                    }
                }
            } else {
                if (var3 == -2029774293) {
                    int var74 = Integer.rotateLeft(-917183259 ^ var1, 12) - 1705334518;
                    var74 = (int)(857455071302314831L ^ var1 ^ 7548177123932486173L);
                    var2 = var1 ^ 1852990951;
                    var74 = Integer.rotateLeft(-903789079 ^ var1, 12) + 2120554098;
                    var74 = (int)(618096870313749327L ^ var1 ^ 3087361693022010614L);
                    var2 = var1 ^ -1460363528;
                    var3 += 3;
                    continue;
                }

                if (var3 == -2024143993) {
                    int var71 = (Integer.rotateLeft(292254556 ^ var1, 5) - 543201119) * 292254557;
                    var71 = (int)(-3614410060031728241L ^ var1 ^ -1218686764588714369L);
                    var2 = (var1 ^ -639666788) + -1727374486 - -1727374486;
                    var71 = (int)(-7390692469864807884L ^ var1 ^ 416213153803575052L);
                    var2 = var1 ^ -1460363528;
                    continue;
                }

                if (var3 == -1887175631) {
                    int var70 = (Integer.rotateRight(2064186491 ^ var1, 18) + -361483744) * 2064186491;
                    this.id_9268.clear();
                    this.id_8931 = 0;
                    this.id_7770 = false;
                    return;
                }
            }

            int var68 = (Integer.rotateLeft(-2137346403 ^ var1, 3) - -1759984578) * -2137346403;
            var68 = (int)(4767060893434702671L ^ var1 ^ -274575428810102399L);
            var2 = var1 ^ -1460363528;
        }
    }

    private int id_11065(int var1, float var2) {
        int var5 = 226555726;
        var5 = Integer.rotateLeft(var5 * 2072498615, 27) ^ 1590954221;
        var5 = Float.floatToIntBits(var2) ^ var5;
        int var6 = var5 ^ 1753159163;
        if ((var6 ^ var5) != 1753159163) {
            int var10000 = (1711268533 ^ var5) + -886154070;
        }

        int var3;
        if (Cls_811(this.id_5462)) {
            float var4 = (float)(this.id_7228 % (8357741437194609819L ^ 8357741437194612515L)) / Float.intBitsToFloat(id_11066(1950736233 ^ 1950700830, 15))
                + var1 / Float.intBitsToFloat(-1999716936 - 1159380408);
            var3 = Integer.rotateLeft(1442844920 ^ 1375211768, 5)
                | id_10426(var4 - (float)Math.floor(var4), Float.intBitsToFloat(Integer.reverse(218160053) ^ -1830596260), 1.0F) & -97184059 - -113961274;
        } else if (this.id_3926.id_0328()) {
            var3 = id_0723(this.id_3752).Cls_623();
        } else if (this.id_11052.id_0328()) {
            float var8 = Float.intBitsToFloat(-1888897780 ^ -1335249652)
                + Float.intBitsToFloat(945997224 ^ 123913640)
                    * (float)Math.sin(
                        this.id_7228 / Double.longBitsToDouble(-7927112331615322048L ^ -3346177454393573312L)
                            + var1 * Double.longBitsToDouble(-3679021677440591623L ^ -912410501586956301L)
                    );
            var3 = Cls_605(id_10264(id_11067(this.id_3752)), id_5030(id_11068(this.id_9345)), var8);
        } else {
            var3 = this.Cls_065;
        }

        var3 = id_11069(var3, -1, Float.intBitsToFloat(-714420688 + 1754608080));
        int var9 = Cls_016(Math.round((var3 >>> -914853344 - -914853368) * class_3532.method_15363(var2, 0.0F, 1.0F)), 0, 1444545886 ^ 1444545953);
        int var12 = var9 << (Integer.reverse(-146652380) ^ 616710903) | var3 & (Integer.reverse(554439804) ^ 1054330747);
        if (id_10857() == 0) {
            var12 ^= 51364;
        }

        return var12;
    }

    private static int id_10857() {
        int var0 = -1477812771;
        var0 = Integer.rotateLeft(var0 * 1425749441, 22) ^ 238317308;
        int var1 = var0 ^ -1565109193;
        if ((var1 ^ var0) != -1565109193) {
            int var10000 = (89917930 ^ var0) + 230379671;
        }

        return Cls_834.id_0661();
    }

    private static CallSite bl8l168fowc5v4(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateLeft(var4 ^ fadh5ck0 ^ var1.hashCode() ^ var5 + lan8b3puon ^ var8 * -531922591 ^ fadh5ck0, 17) ^ lan8b3puon
                );
            }

            String[] var9 = qkejbscq58uw8(new String(var7));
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

    private static String[] qkejbscq58uw8(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static double id_7690(long var0) {
        int var2 = Cls_578.id_9233(-2109706543);
        var2 = (int)var0 ^ var2;
        int var3 = var2 ^ 1781806930;
        if ((var3 ^ var2) != 1781806930) {
            int var10000 = Integer.rotateRight(-395028093 ^ var2, 16) + 712275480;
        }

        return Double.longBitsToDouble(var0);
    }

    private static class_2960[] id_6295(String var0, int var1, String var2) {
        int var5 = Cls_578.id_9233(-1312435930);
        var5 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var5;
        var5 = Integer.rotateLeft(var1 ^ var5, 9);
        int var6 = var5 ^ -1913714719;
        if ((var6 ^ var5) != -1913714719) {
            int var10000 = Integer.rotateRight(1009440455 ^ var5, 10) - 1301127508;
        }

        if (Cls_834.id_0025()) {
            throw null;
        }

        class_2960[] var3 = new class_2960[var1];

        for (int var4 = 0; var4 < var1; var4++) {
            var3[var4] = id_3288("animated/" + var0 + "/circleframe_" + (var4 + 1) + "." + var2);
        }

        return var3;
    }

    private boolean id_5831() {
        try {
            int var1 = -854618259;
            var1 = Integer.rotateLeft(var1 * -296553251, 18) ^ -518228405;
            int var2 = var1 ^ -494940816;
            if ((var2 ^ var1) != -494940816) {
                int var10000 = (795886109 ^ var1) + -1809646617;
            }

            if ((212 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        if (id_4090()) {
            throw null;
        } else {
            return this.id_1717 != null && this.id_11049 != null && (this.id_1717.id_0328() || this.id_11049.id_0328());
        }
    }

    private boolean id_11054() {
        try {
            int var1 = -312311130;
            var1 = Integer.rotateLeft(var1 * -429681447, 5) ^ -91599125;
            var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 14);
            int var2 = var1 ^ 672544448;
            if ((var2 ^ var1) != 672544448) {
                int var10000 = (-982207386 ^ var1) - -1486575251;
            }

            if ((164 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        int var6 = !this.id_11052.id_0328() ? 1 : 0;
        if (Cls_834.id_0661() == 0) {
            var6 ^= 37543;
        }

        return var6 != 0;
    }

    private boolean Cls_006() {
        int var1 = -289057323;
        var1 = Integer.rotateLeft(var1 * -1990005381, 22) ^ 77275400;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 9);
        int var2 = var1 ^ -514336676;
        if ((var2 ^ var1) != -514336676) {
            int var10000 = (261262729 ^ var1) - 1349526027;
        }

        return !this.id_11050.id_0328();
    }

    private boolean id_11053() {
        try {
            int var1 = 696248861;
            var1 = Integer.rotateLeft(var1 * 1905697781, 24) ^ 1939353700;
            var1 = System.identityHashCode(this) ^ var1;
            int var2 = var1 ^ 1769095291;
            if ((var2 ^ var1) != 1769095291) {
                int var10000 = (1074637414 ^ var1) + -1373193755;
            }

            if ((498 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        int var6 = !this.id_3926.id_0328() && !this.id_11052.id_0328() ? 1 : 0;
        if (Cls_834.id_0661() == 0) {
            var6 ^= 34245;
        }

        return var6 != 0;
    }

    private void id_11062(Cls_657 var1) {
        if (!this.id_9268.isEmpty() && mc.field_1724 != null && mc.field_1687 != null) {
            this.id_7228 = System.currentTimeMillis();
            Iterator var2 = this.id_9268.iterator();

            while (var2.hasNext()) {
                if (((Cls_455)var2.next()).Cls_717(this.id_7228) >= 1.0F) {
                    var2.remove();
                }
            }

            if (!this.id_9268.isEmpty()) {
                this.Cls_065 = Cls_312.AutoToolModule().Cls_623();
                RenderSystem.enableBlend();
                if (this.id_5831()) {
                    RenderSystem.defaultBlendFunc();
                    RenderSystem.disableDepthTest();
                } else {
                    RenderSystem.blendFunc(class_4535.SRC_ALPHA, class_4534.ONE);
                    RenderSystem.enableDepthTest();
                }

                RenderSystem.depthMask(false);
                RenderSystem.disableCull();
                RenderSystem.setShader(class_10142.field_53880);
                RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);

                try {
                    class_243 var3 = mc.field_1773.method_19418().method_19326();

                    for (Cls_455 var5 : this.id_9268) {
                        this.id_11070(var1.id_0335(), var5, var3);
                    }

                    this.id_7770 = false;
                } catch (RuntimeException var9) {
                    if (!this.id_7770) {
                        Moondlc.id_0872.error("Failed to render Jump Circles", var9);
                        this.id_7770 = true;
                    }
                } finally {
                    RenderSystem.depthMask(true);
                    RenderSystem.enableDepthTest();
                    RenderSystem.enableCull();
                    RenderSystem.defaultBlendFunc();
                    RenderSystem.disableBlend();
                    RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
                }
            }
        }
    }

    private boolean id_11059() {
        int var1 = -444023051;
        var1 = Integer.rotateLeft(var1 * 205734801, 14) ^ -792188297;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -1908135721;
        if ((var2 ^ var1) != -1908135721) {
            int var10000 = (1808569890 ^ var1) - -1356107991;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        return !this.id_5831();
    }

    private boolean id_11060() {
        int var1 = -1129150525;
        var1 = Integer.rotateLeft(var1 * 420363709, 5) ^ -1478255485;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 8);
        int var2 = var1 ^ 802538386;
        if ((var2 ^ var1) != 802538386) {
            int var10000 = (-1821948847 ^ var1) - 835331071;
        }

        return !this.id_5831();
    }

    private void id_11061(Cls_479 var1) {
        try {
            int var7 = -1069204267;
            var7 = Integer.rotateLeft(var7 * 1112076325, 20) ^ 1922345087;
            var7 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var7;
            int var8 = var7 ^ 1619776234;
            if ((var8 ^ var7) != 1619776234) {
                int var10000 = (-1597051329 ^ var7) + -292443579;
            }

            if ((387 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var9) {
            throw null;
        }

        if (var1.id_8272() == mc.field_1724 && mc.field_1724 != null && mc.field_1687 != null) {
            if (this.id_9268.size() >= (Integer.reverse(-1770842849) ^ -123154711)) {
                this.id_9268.removeFirst();
            }

            long var2 = System.currentTimeMillis();
            if (this.id_5831()) {
                float var4 = this.id_4508.id_0175() * Float.intBitsToFloat(Integer.reverse(-589998845) ^ -2099074245);
                float var5 = this.id_11057.id_0175() * Float.intBitsToFloat(-1256462026 - 1926490422);
                float var6 = this.id_1357.id_0175() * Float.intBitsToFloat(1591419402 - 479404554);
                this.id_9268
                    .add(
                        new Cls_455(
                            mc.field_1724.method_19538().method_1031(0.0, Double.longBitsToDouble(2042391013891881280L ^ 2565702675698715251L), 0.0),
                            this.id_8931++,
                            var4 + var5 + var6,
                            var2,
                            var4,
                            var5,
                            var6
                        )
                    );
            } else {
                class_243 var10 = mc.field_1724.method_18798();
                class_243 var11 = mc.field_1724
                    .method_19538()
                    .method_1031(
                        var10.field_1352 * Double.longBitsToDouble(3848464187524932081L ^ 8460150205952319985L),
                        0.0,
                        var10.field_1350 * Double.longBitsToDouble(2882080124633717400L ^ 7493766143061105304L)
                    );
                this.id_9268.add(new Cls_455(this.Cls_068(var11), this.id_8931++, this.id_11045.id_0175(), var2, 0.0F, 0.0F, 0.0F));
            }
        }
    }

    private class_243 Cls_068(class_243 var1) {
        int var7 = 1689437739;
        var7 = Integer.rotateLeft(var7 * 1175884583, 7) ^ 1174280546;
        var7 = System.identityHashCode(this) ^ var7;
        int var8 = var7 ^ -715054058;
        if ((var8 ^ var7) != -715054058) {
            int var10000 = (-1311514051 ^ var7) - -464535286;
        }

        class_2338 var2 = id_5246(var1.field_1352, var1.field_1351 - Double.longBitsToDouble(-6430547241053652181L ^ -7391670588156583247L), var1.field_1350);
        class_2680 var3 = id_3364(mc.field_1687, var2);
        class_265 var4 = var3.method_26220(mc.field_1687, var2);
        double var5 = var1.field_1351 + id_11071(-5961378766753023822L ^ -7872125598744761143L);
        if (!var4.method_1110()) {
            var5 = id_6380(var2) + var4.method_1105(class_2351.field_11052) + id_7690(-850447467278348693L ^ -3767577294339548656L);
        } else if (var3.method_27852(class_2246.field_10477) || id_7364(var3, class_2246.field_10114)) {
            var5 += id_11072(-8458008887070750450L ^ -5377590151004989214L);
        }

        return new class_243(var1.field_1352, var5, var1.field_1350);
    }

    private boolean id_5705() {
        try {
            int var1 = 746772067;
            var1 = Integer.rotateLeft(var1 * 329406669, 21) ^ 2077539319;
            var1 = System.identityHashCode(this) ^ var1;
            int var2 = var1 ^ 997362339;
            if ((var2 ^ var1) != 997362339) {
                int var10000 = (401628352 ^ var1) + 1505201978;
            }

            if ((412 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        int var6 = !this.id_11050.id_0328() ? 1 : 0;
        if (Cls_834.id_0661() == 0) {
            var6 ^= 31925;
        }

        return var6 != 0;
    }

    private boolean id_11058() {
        int var1 = 891381205;
        var1 = Integer.rotateLeft(var1 * 2093752195, 24) ^ -1671629592;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 370464566;
        if ((var2 ^ var1) != 370464566) {
            int var10000 = (590721763 ^ var1) + -609494850;
        }

        int var5 = !this.id_5831() ? 1 : 0;
        if (Cls_834.id_0661() == 0) {
            var5 ^= 761;
        }

        return var5 != 0;
    }

    private static float id_11073(float var0) {
        int var1 = -369566212;
        var1 = Integer.rotateLeft(var1 * 926905121, 3) ^ 1338938989;
        int var2 = var1 ^ 985976516;
        if ((var2 ^ var1) != 985976516) {
            int var10000 = (-751037640 ^ var1) - -951713687;
        }

        return (var0 > Float.intBitsToFloat(677797410 ^ 392584738) ? 1.0F - var0 : var0) * 2.0F;
    }

    private void id_11074(class_4587 var1, Cls_455 var2, class_243 var3) {
        float var4 = (float)(this.id_7228 - var2.id_1578);
        float var5;
        if (var4 < var2.id_7893) {
            var5 = id_0614(var4 / var2.id_7893);
        } else if (var4 < var2.id_7893 + var2.id_7894) {
            var5 = 1.0F;
        } else {
            float var6 = (var4 - var2.id_7893 - var2.id_7894) / var2.id_5070;
            var5 = 1.0F - id_0614(class_3532.method_15363(var6, 0.0F, 1.0F));
        }

        if (!(var5 <= 0.001F)) {
            RenderSystem.setShaderTexture(0, this.id_1717.id_0328() ? id_4756 : id_2976);
            var1.method_22903();
            var1.method_22904(var2.id_7891.field_1352 - var3.field_1352, var2.id_7891.field_1351 - var3.field_1351, var2.id_7891.field_1350 - var3.field_1350);
            var1.method_22907(class_7833.field_40716.rotationDegrees(var4 * 0.1F));
            Matrix4f var10 = var1.method_23760().method_23761();
            float var7 = this.Cls_231.id_0175() * var5;
            int var8 = id_11075(this.Cls_065, var5);
            class_287 var9 = class_289.method_1348().method_60827(class_5596.field_27382, class_290.field_1575);
            var9.method_22918(var10, var7, 0.0F, -var7).method_22913(0.0F, 1.0F).method_39415(var8);
            var9.method_22918(var10, -var7, 0.0F, -var7).method_22913(1.0F, 1.0F).method_39415(var8);
            var9.method_22918(var10, -var7, 0.0F, var7).method_22913(1.0F, 0.0F).method_39415(var8);
            var9.method_22918(var10, var7, 0.0F, var7).method_22913(0.0F, 0.0F).method_39415(var8);
            class_286.method_43433(var9.method_60800());
            var1.method_22909();
        }
    }

    private static float id_9446(float var0) {
        float var1 = 0.0F;
        float var2 = 0.0F;
        int var5 = 0;
        int var3 = -1366673835;
        var3 = Integer.rotateLeft(var3 * -163386559, 8) ^ 2022937725;
        var3 = Float.floatToIntBits(var0) ^ var3;
        int var4 = (var3 ^ -1667034981 ^ -44742435) + -44742435 + 179553430 - 179553430;

        while (true) {
            var5 = var4 - -44742435 ^ -44742435 ^ var3;
            if (var5 == 466929118) {
                return var2;
            }

            if (var5 != 960963335) {
                switch (var5) {
                    case -2038374417:
                        int var62 = (Integer.rotateLeft(-407823439 ^ var3, 15) + 315619754) * -407823439;
                        var62 = (int)(2667175017901779791L ^ var3 ^ -7608687421982906410L);
                        Cls_834.id_0022();
                        throw null;
                    case -1865443508:
                        int var58 = (Integer.rotateLeft(1285464272 ^ var3, 12) + 1267931243) * 1285464273;
                        var4 = (var3 ^ 337536743 ^ -44742435) + -44742435 + 1173936979 - 1173936979;
                        var58 = (Integer.rotateLeft(2051709592 ^ var3, 18) + -748267613) * 2051709593;
                        var58 = (int)(-2827368911764874854L ^ var3 ^ -6298259645747028905L);
                        var4 = Integer.reverse(Integer.reverse((var3 ^ -820936190 ^ -44742435) + -44742435));
                        var58 = (int)(6646245631767794583L ^ var3 ^ -7561425343382743639L);
                        var4 = (var3 ^ -1667034981 ^ -44742435) + -44742435 ^ -674479704 ^ -674479704;
                        var5 -= 5;
                        break;
                    case -1667034981:
                        int var55 = (Integer.rotateLeft(-848669355 ^ var3, 12) - -465701754) * -848669355;
                        var55 = (int)(1141938930301856591L ^ var3 ^ 837813679150445152L);
                        if (!Cls_834.id_0021()) {
                            var4 = (var3 ^ -2038374417 ^ -44742435) + -44742435;
                            var55 = (Integer.rotateLeft(-1663453224 ^ var3, 6) + 45802083) * -1663453223;
                            var5 -= 5;
                        } else {
                            try {
                                var5--;
                                var4 = Integer.reverse(Integer.reverse((var3 ^ 465253877 ^ -44742435) + -44742435));
                            } catch (NoSuchElementException var12) {
                                var4 = (var3 ^ 465253877 ^ -44742435) + -44742435;
                            }

                            var5 += 4;
                        }
                        break;
                    case -1661716748:
                        int var54 = (Integer.rotateLeft(1031005628 ^ var3, 10) - 1969647871) * 1031005629;

                        try {
                            var5 += 2;
                            var4 = (int)((var3 ^ -1667034981 ^ -44742435) + -44742435 ^ -4005824530417807204L ^ -4005824530417807204L);
                        } catch (IllegalArgumentException var10) {
                            var4 = (var3 ^ -1667034981 ^ -44742435) + -44742435 ^ 1078768720 ^ 1078768720;
                        }
                        break;
                    case -1105214133:
                        int var52 = (Integer.rotateRight(-1987336865 ^ var3, 4) - -1404656196) * -1987336865;
                        var4 = (var3 ^ 1451156639 ^ -44742435) + -44742435 ^ -150800317 ^ -150800317;
                        var52 = (Integer.rotateLeft(-813462160 ^ var3, 12) + 625721291) * -813462159;

                        try {
                            var5 -= 5;
                            if ((2188434656425482853L ^ var3 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var4 = (var3 ^ -1667034981 ^ -44742435) + -44742435 + -109466662 - -109466662;
                        } catch (NoSuchElementException var7) {
                            var4 = Integer.reverse(Integer.reverse((var3 ^ -1667034981 ^ -44742435) + -44742435));
                        }

                        var5 -= 5;
                        break;
                    case -79400850:
                        int var49 = (Integer.rotateRight(1891215922 ^ var3, 17) + -1428604087) * 1891215923;
                        var4 = Integer.reverse(Integer.reverse((var3 ^ -1824854382 ^ -44742435) + -44742435));
                        var49 = Integer.rotateLeft(-1052709627 ^ var3, 11) - 1798984406;
                        var49 = (int)(284363634943257423L ^ var3 ^ 8863228215124666933L);

                        try {
                            if ((6125583693254006295L ^ var3 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var4 = (int)((var3 ^ -1667034981 ^ -44742435) + -44742435 ^ -3299458778365002561L ^ -3299458778365002561L);
                        } catch (NoSuchElementException var11) {
                            var4 = Integer.reverse(Integer.reverse((var3 ^ -1667034981 ^ -44742435) + -44742435));
                        }

                        var5--;
                        break;
                    case 465253877:
                        int var48 = (Integer.rotateLeft(1429640856 ^ var3, 13) + 1442438051) * 1429640857;
                        var1 = var0 - 1.0F;
                        var2 = 1.0F
                            + Float.intBitsToFloat(1499262360 + -422577896) * var1 * var1 * var1
                            + Float.intBitsToFloat(-1474408728 ^ -1748532344) * var1 * var1;

                        try {
                            var5 -= 5;
                            if ((-738038264223785139L ^ var3 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var4 = Integer.reverse(Integer.reverse((var3 ^ 466929118 ^ -44742435) + -44742435));
                        } catch (IllegalStateException var13) {
                            var4 = (var3 ^ 466929118 ^ -44742435) + -44742435;
                        }

                        var5--;
                        break;
                    case 559698592:
                        int var47 = Integer.rotateLeft(846648904 ^ var3, 9) + 549556723;

                        try {
                            var5 -= 5;
                            var4 = (var3 ^ -1667034981 ^ -44742435) + -44742435;
                        } catch (IllegalArgumentException var8) {
                            var4 = (var3 ^ -1667034981 ^ -44742435) + -44742435 + -1800732092 - -1800732092;
                        }

                        var5 += 5;
                        break;
                    case 975044062:
                        int var45 = (Integer.rotateLeft(-1456477900 ^ var3, 8) - -2127897465) * -1456477899;
                        var4 = (var3 ^ -1780156019 ^ -44742435) + -44742435 + 1597626881 - 1597626881;
                        var45 = Integer.rotateRight(94366530 ^ var3, 3) + -1296360391;

                        try {
                            var5 -= 5;
                            if ((5806000969779541183L ^ var3 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var4 = (var3 ^ -1667034981 ^ -44742435) + -44742435 + -1096341675 - -1096341675;
                        } catch (IllegalStateException var9) {
                            var4 = (int)((var3 ^ -1667034981 ^ -44742435) + -44742435 ^ -3835352598013791962L ^ -3835352598013791962L);
                        }
                        break;
                    case 1754774888:
                        int var42 = Integer.rotateRight(-1381124701 ^ var3, 8) + 208051704;
                        var4 = (var3 ^ 495452765 ^ -44742435) + -44742435;
                        var42 = (Integer.rotateLeft(-215058159 ^ var3, 17) + 1996376138) * -215058159;
                        var42 = (int)(3574968788872129359L ^ var3 ^ 5992183452675985128L);
                        var4 = (var3 ^ -1667034981 ^ -44742435) + -44742435;
                        break;
                    case 1776802173:
                        int var40 = Integer.rotateLeft(-1744718460 ^ var3, 6) - 1821547063;
                        var40 = (int)(1846550425066186416L ^ var3 ^ 8852053107648470673L);
                        var4 = Integer.reverse(Integer.reverse((var3 ^ -1667034981 ^ -44742435) + -44742435));
                        break;
                    case 2028915676:
                        int var37 = (Integer.rotateLeft(-223797871 ^ var3, 17) + 1725445066) * -223797871;
                        var37 = (int)(3466561890175740751L ^ var3 ^ -7338471444340683290L);
                        var4 = (var3 ^ -160122390 ^ -44742435) + -44742435;
                        var37 = (Integer.rotateLeft(1685832092 ^ var3, 15) - 794431775) * 1685832093;

                        try {
                            var5 -= 4;
                            if ((-8101695722025261767L ^ var3 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var4 = (int)((var3 ^ -1667034981 ^ -44742435) + -44742435 ^ -6755404719996613752L ^ -6755404719996613752L);
                        } catch (NoSuchElementException var6) {
                            var4 = (var3 ^ -1667034981 ^ -44742435) + -44742435 ^ 1582565680 ^ 1582565680;
                        }

                        var5 -= 4;
                        break;
                    default:
                        int var10000 = (Integer.rotateRight(-1469678185 ^ var3, 8) - 1757860996) * -1469678185;
                        var4 = (var3 ^ -1667034981 ^ -44742435) + -44742435 + -1390724195 - -1390724195;
                }
            } else {
                int var64 = (Integer.rotateLeft(-892614564 ^ var3, 12) - -1828003233) * -892614563;
                var4 = (var3 ^ -744645984 ^ -44742435) + -44742435 ^ -221098089 ^ -221098089;
                var64 = Integer.rotateLeft(1290402693 ^ var3, 12) - 1421022294;
                var64 = (int)(-8188857248012506289L ^ var3 ^ 6197097235721269607L);
                var64 = (int)(-5737502854850641040L ^ var3 ^ 7668048101286268177L);
                var4 = (int)((var3 ^ 1174147895 ^ -44742435) + -44742435 ^ 6089332418874638020L ^ 6089332418874638020L);
                var64 = (int)(-7536997942868284450L ^ var3 ^ -7643822105613925601L);
                var4 = (var3 ^ -1667034981 ^ -44742435) + -44742435;
            }
        }
    }

    private void id_11076(Matrix4f var1, float var2, int var3, float var4) {
        float var5 = this.Cls_397();
        if (!(var5 <= 0.0F)) {
            int var6 = Math.max(2, Math.round(18.0F * var4));
            if (!(var4 * var5 * (1.0F - 1.0F / var6) <= 0.003921569F)) {
                float var7 = var2 * var4 * 0.5F;
                float var8 = var2 / 6.0F;
                class_287 var9 = class_289.method_1348().method_60827(class_5596.field_27382, class_290.field_1575);

                for (int var10 = 1; var10 <= var6; var10++) {
                    float var11 = (float)var10 / var6;
                    float var12 = class_3532.method_16439(var11, var4 * var5, 0.0F);
                    if (!(var12 <= 0.003921569F)) {
                        float var13 = id_8330(id_11073(class_3532.method_15363(var11 - 1.5F / var6, 0.0F, 1.0F))) * var8;
                        float var14 = var2 + var13;
                        float var15 = var7 * var11;
                        var9.method_22918(var1, -var14, var15, -var14).method_22913(0.0F, 0.0F).method_39415(id_6088(this.id_11065(var3, var12)));
                        var9.method_22918(var1, -var14, var15, var14).method_22913(0.0F, 1.0F).method_39415(id_6088(this.id_11065(var3 + 324, var12)));
                        var9.method_22918(var1, var14, var15, var14).method_22913(1.0F, 1.0F).method_39415(id_6088(this.id_11065(var3 + 648, var12)));
                        var9.method_22918(var1, var14, var15, -var14).method_22913(1.0F, 0.0F).method_39415(id_6088(this.id_11065(var3 + 972, var12)));
                    }
                }

                class_286.method_43433(var9.method_60800());
            }
        }
    }

    private static float id_7560(float var0) {
        int var3 = 712204156;
        var3 = Integer.rotateLeft(var3 * -484190443, 23) ^ 189914664;
        int var4 = var3 ^ -36076754;
        if ((var4 ^ var3) != -36076754) {
            int var10000 = (-676668334 ^ var3) - 839619749;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        if (var0 <= 0.0F) {
            return 0.0F;
        }

        if (var0 >= 1.0F) {
            return 1.0F;
        }

        double var1 = Double.longBitsToDouble(894574672454618904L ^ 3718985881413962655L);
        return var0 < Float.intBitsToFloat(Integer.rotateLeft(-250597930 ^ -250630698, 9))
            ? (float)(
                -(
                        Math.pow(
                                Double.longBitsToDouble(1273002942764925264L ^ 5884688961192313168L),
                                Float.intBitsToFloat(-1548886968 + -1645075528) * var0 - Float.intBitsToFloat(Integer.rotateLeft(1204243968 ^ 1206377984, 9))
                            )
                            * Math.sin(
                                (Float.intBitsToFloat(1253075038 ^ 185624670) * var0 - Float.intBitsToFloat(Integer.reverse(1812198660) ^ 1637728310)) * var1
                            )
                    )
                    * Double.longBitsToDouble(-7816010309854638135L ^ -6023577658161180727L)
            )
            : (float)(
                Math.pow(
                            Double.longBitsToDouble(3896927783264148981L ^ 8508613801691536885L),
                            Float.intBitsToFloat(Integer.reverse(146471163) ^ 515857680) * var0
                                + Float.intBitsToFloat(Integer.rotateLeft(-658145534 ^ -666419454, 7))
                        )
                        * Math.sin(
                            (Float.intBitsToFloat(Integer.rotateLeft(855671383 ^ 856746583, 10)) * var0 - Float.intBitsToFloat(1427611871 - 333816031)) * var1
                        )
                        * Double.longBitsToDouble(8525465055578658273L ^ 5309894921636124129L)
                    + 1.0
            );
    }

    private class_2960 id_11077(int var1, float var2) {
        int var5 = 1125054727;
        var5 = Integer.rotateLeft(var5 * -684837909, 24) ^ -1612187380;
        var5 = Integer.rotateLeft(System.identityHashCode(this) ^ var5, 20);
        var5 = Float.floatToIntBits(var2) ^ var5;
        int var6 = var5 ^ 1370255716;
        if ((var6 ^ var5) != 1370255716) {
            int var10000 = (312641635 ^ var5) - -1213476011;
        }

        if (Cls_834.id_0025()) {
            throw null;
        } else if (id_11078(this.id_11047)) {
            int var7 = (int)(
                (this.id_7228 + var1 * (-5809154326282703679L ^ -5809154326282703649L))
                    % (-4153533744343683067L ^ -4153533744343681575L)
                    * id_10238.length
                    / (2646578777748352873L ^ 2646578777748351669L)
            );
            return id_10238[id_11079(var7, 0, id_10238.length - 1)];
        } else if (this.id_11048.id_0328()) {
            float var3 = (var2 + Float.intBitsToFloat(Integer.rotateLeft(-1377935535 ^ -1628607697, 23))) % 1.0F;
            int var4 = Math.min((int)(var3 * (id_4191.length - Float.intBitsToFloat(id_11080(1588212730) ^ 1624003962))), id_4191.length - 1);
            return id_4191[id_11081(0, var4)];
        } else {
            return this.id_7806.id_0328() ? id_8865 : id_1687;
        }
    }

    private float Cls_397() {
        float var1 = 0.0F;
        int var4 = 0;
        int var2 = 514605220;
        var2 = Integer.rotateLeft(var2 * -1978478077, 14) ^ 92197860;
        var2 = Integer.rotateLeft(System.identityHashCode(this) ^ var2, 28);
        int var3 = (int)(759436686 * -569849339 + -1615730312 ^ var2 ^ -3648205444074320214L ^ -3648205444074320214L);

        while (true) {
            var4 = ((var3 ^ var2) - -1615730312) * 1962963661;
            switch (var4 & 15) {
                case 0:
                    if (var4 == -337341184) {
                        int var123 = Integer.rotateLeft(-153541600 ^ var2, 17) + -391577829;
                        var3 = Integer.reverse(Integer.reverse(844653882 * -569849339 + -1615730312 ^ var2));
                        var123 = Integer.rotateRight(-450010993 ^ var2, 15) - -992194420;
                        var3 = -692866240 * -569849339 + -1615730312 ^ var2;
                        var123 = (Integer.rotateLeft(817195409 ^ var2, 9) + -363501622) * 817195409;
                        var123 = (int)(-1006616449477448881L ^ var2 ^ 8225968867851651550L);
                        var3 = (int)(759436686 * -569849339 + -1615730312 ^ var2 ^ -3910087318397613591L ^ -3910087318397613591L);
                        continue;
                    }
                    break;
                case 1:
                    if (var4 == -1490193759) {
                        int var119 = Integer.rotateRight(385062755 ^ var2, 5) + -874712008;
                        var3 = (-707271319 * -569849339 + -1615730312 ^ var2) + -1830683789 - -1830683789;
                        var119 = (Integer.rotateLeft(265198233 ^ var2, 4) + -295544894) * 265198233;
                        var119 = (int)(-3639976519174657201L ^ var2 ^ -7766313408940984535L);
                        var3 = (759436686 * -569849339 + -1615730312 ^ var2) + -1337242468 - -1337242468;
                        var4 += 4;
                        continue;
                    }
                    break;
                case 2:
                    if (var4 == -558835198) {
                        int var117 = (Integer.rotateRight(575116467 ^ var2, 7) + 721985768) * 575116467;
                        var3 = Integer.reverse(Integer.reverse(-492465149 * -569849339 + -1615730312 ^ var2));
                        var117 = Integer.rotateRight(916218955 ^ var2, 9) + -1588738992;

                        try {
                            var3 = (int)(759436686 * -569849339 + -1615730312 ^ var2 ^ -6200355013557594658L ^ -6200355013557594658L);
                        } catch (ArithmeticException var7) {
                            var3 = (759436686 * -569849339 + -1615730312 ^ var2) + 879966794 - 879966794;
                        }

                        var4 -= 3;
                        continue;
                    }

                    if (var4 == 1379502354) {
                        int var114 = (Integer.rotateLeft(-443359535 ^ var2, 15) + -785999222) * -443359535;
                        var114 = (int)(2819377526316788559L ^ var2 ^ 2065044577608917905L);
                        var1 = Float.intBitsToFloat(2077198091 - 1051439105);
                        var3 = 238635948 * -569849339 + -1615730312 ^ var2;
                        var114 = (Integer.rotateRight(98126326 ^ var2, 3) - -1179806715) * 98126327;
                        var3 = Integer.reverse(Integer.reverse(31130330 * -569849339 + -1615730312 ^ var2));
                        var4++;
                        continue;
                    }

                    int var113 = Integer.rotateLeft(860192748 ^ var2, 9) - 969415887;
                    break;
                case 3:
                    if (var4 == -1392257053) {
                        int var111 = (Integer.rotateLeft(-738463279 ^ var2, 13) + -1344280694) * -738463279;
                        var111 = (int)(1245632239829838671L ^ var2 ^ 4803233151050157891L);
                        if (!this.id_7806.id_0328()) {
                            try {
                                var4 += 4;
                                if ((1104412532261689649L ^ var2 | 1L) == 0L) {
                                    throw new NoSuchElementException();
                                }

                                var3 = (int)(2100587051 * -569849339 + -1615730312 ^ var2 ^ 1663825279389493528L ^ 1663825279389493528L);
                            } catch (NoSuchElementException var15) {
                                var3 = (int)(2100587051 * -569849339 + -1615730312 ^ var2 ^ 5748552737461896960L ^ 5748552737461896960L);
                            }
                        } else {
                            try {
                                var4 += 5;
                                if ((-2479302153595902545L ^ var2 | 1L) == 0L) {
                                    throw new UnsupportedOperationException();
                                }

                                var3 = (int)(1379502354 * -569849339 + -1615730312 ^ var2 ^ 8712214508551496469L ^ 8712214508551496469L);
                            } catch (UnsupportedOperationException var14) {
                                var3 = 1379502354 * -569849339 + -1615730312 ^ var2 ^ -733666328 ^ -733666328;
                            }

                            var4 -= 5;
                        }
                        continue;
                    }

                    if (var4 == -1229494429) {
                        int var109 = (Integer.rotateRight(-1646016361 ^ var2, 6) - 586344836) * -1646016361;
                        var1 = Float.intBitsToFloat(1026906834 - -1536507);
                        var109 = (int)(-8377491504674127417L ^ var2 ^ -6140294546683544917L);
                        var3 = 31130330 * -569849339 + -1615730312 ^ var2 ^ -363899874 ^ -363899874;
                        var4 -= 5;
                        continue;
                    }

                    int var108 = Integer.rotateLeft(-565699488 ^ var2, 14) + -283570469;
                    break;
                case 4:
                    if (var4 == 704670372) {
                        int var106 = Integer.rotateLeft(-671288695 ^ var2, 13) + 738131410;
                        var106 = (int)(1535266451812051791L ^ var2 ^ 4906815942479677261L);
                        Cls_834.id_0022();
                        throw null;
                    }
                    break;
                case 5:
                    if (var4 == -1664711339) {
                        int var102 = Integer.rotateLeft(530849345 ^ var2, 6) + -650295014;
                        var102 = (int)(-2515629294549144753L ^ var2 ^ -7095277064462788612L);
                        var3 = Integer.reverse(Integer.reverse(628309958 * -569849339 + -1615730312 ^ var2));
                        var102 = (Integer.rotateLeft(1538578896 ^ var2, 14) + 524549995) * 1538578897;
                        var3 = -547149401 * -569849339 + -1615730312 ^ var2 ^ 1924398849 ^ 1924398849;
                        var102 = Integer.rotateRight(763755782 ^ var2, 8) - -2020130059;
                        var3 = (759436686 * -569849339 + -1615730312 ^ var2) + -1153800754 - -1153800754;
                        continue;
                    }
                    break;
                case 6:
                    if (var4 == -1617381274) {
                        int var100 = Integer.rotateLeft(-1522977568 ^ var2, 7) + 105580123;
                        var3 = (int)(1719068774 * -569849339 + -1615730312 ^ var2 ^ 721054324307359414L ^ 721054324307359414L);
                        var100 = (Integer.rotateRight(858319743 ^ var2, 9) - 911352732) * 858319743;

                        try {
                            var4 += 4;
                            if ((2922046472445891267L ^ var2 | 1L) == 0L) {
                                throw new IllegalArgumentException();
                            }

                            var3 = (int)(759436686 * -569849339 + -1615730312 ^ var2 ^ -649562334140487996L ^ -649562334140487996L);
                        } catch (IllegalArgumentException var9) {
                            var3 = (759436686 * -569849339 + -1615730312 ^ var2) + -1960361653 - -1960361653;
                        }

                        var4 -= 2;
                        continue;
                    }
                    break;
                case 7:
                    if (var4 == -657665113) {
                        int var98 = (Integer.rotateRight(-37479013 ^ var2, 18) + -1088604928) * -37479013;
                        var3 = Integer.reverse(Integer.reverse(-1543581644 * -569849339 + -1615730312 ^ var2));
                        var98 = Integer.rotateLeft(-2100094484 ^ var2, 3) - -605175089;
                        var3 = (int)(759436686 * -569849339 + -1615730312 ^ var2 ^ 8517697431796110526L ^ 8517697431796110526L);
                        var4 += 3;
                        continue;
                    }

                    if (var4 == 1905150007) {
                        int var96 = Integer.rotateRight(-287014161 ^ var2, 16) - -234259924;
                        var1 = Float.intBitsToFloat(1026906834 - -1536507);
                        var3 = -1362807801 * -569849339 + -1615730312 ^ var2 ^ -663054840 ^ -663054840;
                        var96 = (Integer.rotateRight(1571660991 ^ var2, 14) - 1550094940) * 1571660991;
                        var3 = (int)(31130330 * -569849339 + -1615730312 ^ var2 ^ 56233806551898554L ^ 56233806551898554L);
                        var4 += 5;
                        continue;
                    }

                    int var94 = (Integer.rotateLeft(237382140 ^ var2, 4) - -1157843777) * 237382141;
                    if (var4 == 1516368615) {
                        var94 = (Integer.rotateRight(472426003 ^ var2, 6) + 1833548680) * 472426003;

                        try {
                            var4 += 4;
                            if ((-8935069636197406393L ^ var2 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var3 = Integer.reverse(Integer.reverse(759436686 * -569849339 + -1615730312 ^ var2));
                        } catch (IllegalStateException var6) {
                            var3 = 759436686 * -569849339 + -1615730312 ^ var2;
                        }

                        var4 += 3;
                        continue;
                    }
                    break;
                case 8:
                    if (var4 == 1982649512) {
                        int var92 = Integer.rotateRight(-1245829909 ^ var2, 9) + 107222960;
                        var1 = id_9026(Integer.rotateLeft(1275948597 ^ 1392616184, 1));
                        var3 = -1672334634 * -569849339 + -1615730312 ^ var2 ^ 1675724300 ^ 1675724300;
                        var92 = (Integer.rotateRight(-449589865 ^ var2, 15) - -979139452) * -449589865;
                        var3 = 31130330 * -569849339 + -1615730312 ^ var2;
                        var4 += 4;
                        continue;
                    }
                    break;
                case 9:
                    if (var4 == -1575253143) {
                        int var91 = (Integer.rotateRight(1829050871 ^ var2, 16) - 939246628) * 1829050871;

                        try {
                            var4 -= 4;
                            if ((-7748849602999660769L ^ var2 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var3 = Integer.reverse(Integer.reverse(759436686 * -569849339 + -1615730312 ^ var2));
                        } catch (IllegalStateException var10) {
                            var3 = Integer.reverse(Integer.reverse(759436686 * -569849339 + -1615730312 ^ var2));
                        }
                        continue;
                    }

                    if (var4 == 437335401) {
                        int var87 = (Integer.rotateLeft(1525515989 ^ var2, 14) - 119599878) * 1525515989;
                        var87 = (int)(-7467204679591204017L ^ var2 ^ -6007657754452779665L);
                        var3 = Integer.reverse(Integer.reverse(66761948 * -569849339 + -1615730312 ^ var2));
                        var87 = (Integer.rotateLeft(-1324703243 ^ var2, 9) - 1957116902) * -1324703243;
                        var87 = (int)(8338432062412614479L ^ var2 ^ -2098533277895144799L);
                        var3 = (759436686 * -569849339 + -1615730312 ^ var2) + 1048423091 - 1048423091;
                        var4 += 2;
                        continue;
                    }

                    int var86 = (Integer.rotateLeft(1293352280 ^ var2, 12) + 1512459491) * 1293352281;
                    break;
                case 10:
                    if (var4 == 104417866) {
                        int var83 = (Integer.rotateLeft(-376795848 ^ var2, 16) + 1277475075) * -376795847;
                        var3 = 961551767 * -569849339 + -1615730312 ^ var2;
                        var83 = Integer.rotateLeft(-1358280927 ^ var2, 8) + 916208698;
                        var83 = (int)(7906325452985527119L ^ var2 ^ 3407117266565297824L);

                        try {
                            var4 -= 2;
                            var3 = (int)(759436686 * -569849339 + -1615730312 ^ var2 ^ -3372743064879668124L ^ -3372743064879668124L);
                        } catch (UnsupportedOperationException var8) {
                            var3 = Integer.reverse(Integer.reverse(759436686 * -569849339 + -1615730312 ^ var2));
                        }

                        var4++;
                        continue;
                    }

                    if (var4 == 31130330) {
                        return var1;
                    }

                    if (var4 == 1535662362) {
                        int var79 = Integer.rotateRight(1862491662 ^ var2, 16) - 1975911149;
                        if (id_11082(this.id_8373)) {
                            var79 = (int)(-2677115751717857805L ^ var2 ^ 1125904518844782688L);
                            var3 = (int)(254742663 * -569849339 + -1615730312 ^ var2 ^ -2059817790475426392L ^ -2059817790475426392L);
                            var79 = (int)(128989598597784403L ^ var2 ^ 8918891960060718661L);
                            var3 = -1229494429 * -569849339 + -1615730312 ^ var2 ^ 1261932253 ^ 1261932253;
                            var4 -= 2;
                        } else {
                            var3 = (int)(-1392257053 * -569849339 + -1615730312 ^ var2 ^ -801096898678590051L ^ -801096898678590051L);
                            var79 = Integer.rotateRight(-1159173918 ^ var2, 10) + -1501408615;
                        }
                        continue;
                    }
                    break;
                case 11:
                    if (var4 == 2100587051) {
                        int var76 = (Integer.rotateLeft(889907824 ^ var2, 9) + 1890583243) * 889907825;
                        if (!this.id_11047.id_0328()) {
                            try {
                                var4 -= 5;
                                if ((1928239008041749433L ^ var2 | 1L) == 0L) {
                                    throw new ArithmeticException();
                                }

                                var3 = (int)(1982649512 * -569849339 + -1615730312 ^ var2 ^ 7693175536077463377L ^ 7693175536077463377L);
                            } catch (ArithmeticException var12) {
                                var3 = 1982649512 * -569849339 + -1615730312 ^ var2 ^ -1238858920 ^ -1238858920;
                            }

                            var4 -= 4;
                        } else {
                            var76 = (int)(-6973197493310834819L ^ var2 ^ -8154240380991401051L);
                            var3 = 1532512204 * -569849339 + -1615730312 ^ var2 ^ -641748062 ^ -641748062;
                            var76 = (int)(5111673214408109025L ^ var2 ^ 7068854721383309361L);
                            var3 = Integer.reverse(Integer.reverse(83045484 * -569849339 + -1615730312 ^ var2));
                        }
                        continue;
                    }

                    if (var4 == -1209893) {
                        int var72 = (Integer.rotateLeft(-1870157775 ^ var2, 5) + -2067071702) * -1870157775;
                        var72 = (int)(5923647534153395023L ^ var2 ^ -1051446364531521093L);
                        var3 = Integer.reverse(Integer.reverse(-1382944300 * -569849339 + -1615730312 ^ var2));
                        var72 = (Integer.rotateLeft(1176738773 ^ var2, 11) - -2102559226) * 1176738773;
                        var72 = (int)(-8894268517863068849L ^ var2 ^ -7592924823287192333L);

                        try {
                            var4 -= 3;
                            var3 = 759436686 * -569849339 + -1615730312 ^ var2 ^ 1940665879 ^ 1940665879;
                        } catch (IllegalStateException var11) {
                            var3 = (759436686 * -569849339 + -1615730312 ^ var2) + -1478350940 - -1478350940;
                        }

                        var4 += 5;
                        continue;
                    }

                    int var71 = (Integer.rotateLeft(1433134520 ^ var2, 13) + 1550741635) * 1433134521;
                    break;
                case 12:
                    if (var4 == 83045484) {
                        int var70 = Integer.rotateLeft(-1566700344 ^ var2, 7) + -1249825933;
                        var1 = Float.intBitsToFloat(id_11083(-1436388638) ^ 2062389599);

                        try {
                            var4 -= 4;
                            if ((2602501813211136709L ^ var2 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var3 = 31130330 * -569849339 + -1615730312 ^ var2 ^ 1927253859 ^ 1927253859;
                        } catch (IllegalStateException var13) {
                            var3 = (31130330 * -569849339 + -1615730312 ^ var2) + -527067597 - -527067597;
                        }

                        var4 += 2;
                        continue;
                    }

                    if (var4 == -1442789588) {
                        int var67 = (Integer.rotateLeft(-705534184 ^ var2, 13) + -323478749) * -705534183;
                        var3 = -1439111638 * -569849339 + -1615730312 ^ var2;
                        var67 = Integer.rotateRight(1293324738 ^ var2, 12) + 1511605689;
                        var3 = (759436686 * -569849339 + -1615730312 ^ var2) + 1992173003 - 1992173003;
                        var67 = Integer.rotateLeft(1386702180 ^ var2, 13) - 111339095;
                        var4 += 3;
                        continue;
                    }

                    int var66 = (Integer.rotateRight(467710714 ^ var2, 6) + 1687374721) * 467710715;
                    break;
                case 14:
                    if (var4 == 759436686) {
                        int var61 = (Integer.rotateLeft(16884024 ^ var2, 3) + 596649219) * 16884025;
                        if (!Cls_834.id_0021()) {
                            var3 = (int)(-1436688992 * -569849339 + -1615730312 ^ var2 ^ -7698463599817273821L ^ -7698463599817273821L);
                            var61 = (Integer.rotateLeft(-1827107147 ^ var2, 5) - -732502234) * -1827107147;
                            var61 = (int)(5884551632268880719L ^ var2 ^ -4872750648355385723L);
                            var3 = 704670372 * -569849339 + -1615730312 ^ var2 ^ -759904393 ^ -759904393;
                            var4 -= 3;
                        } else {
                            var3 = -54681908 * -569849339 + -1615730312 ^ var2;
                            var61 = (Integer.rotateLeft(-1269644075 ^ var2, 9) - -631016186) * -1269644075;
                            var61 = (int)(8565964036591905615L ^ var2 ^ 2927483906250326033L);
                            var3 = Integer.reverse(Integer.reverse(1535662362 * -569849339 + -1615730312 ^ var2));
                        }
                        continue;
                    }
                    break;
                case 15:
                    if (var4 == -14428017) {
                        int var10000 = Integer.rotateRight(670026722 ^ var2, 7) + -630763623;
                        var3 = -897746863 * -569849339 + -1615730312 ^ var2 ^ -2076025025 ^ -2076025025;
                        var10000 = Integer.rotateRight(-2023878590 ^ var2, 3) + 1757517625;

                        try {
                            var4 -= 2;
                            var3 = 759436686 * -569849339 + -1615730312 ^ var2;
                        } catch (ArithmeticException var5) {
                            var3 = (759436686 * -569849339 + -1615730312 ^ var2) + -1982510484 - -1982510484;
                        }

                        var4 -= 5;
                        continue;
                    }
            }

            int var122 = Integer.rotateRight(949792003 ^ var2, 10) + -547974504;
            var3 = (759436686 * -569849339 + -1615730312 ^ var2) + -806565906 - -806565906;
        }
    }

    private static float id_6427(float var0) {
        float var1 = 0.0F;
        int var4 = 0;
        int var2 = 453903669;
        var2 = Integer.rotateLeft(var2 * 137194455, 28) ^ -139542888;
        int var3 = var2 - 67512638;

        while (true) {
            switch (var2 - var3) {
                case -2094323980:
                    int var81 = Integer.rotateLeft(-2053420416 ^ var2, 3) + 841721019;
                    var3 = var2 - 714709029 + -1533881736 - -1533881736;
                    var81 = (Integer.rotateRight(-1524764353 ^ var2, 7) - 50189788) * -1524764353;

                    try {
                        var4 += 2;
                        var3 = var2 - 67512638 ^ -885512526 ^ -885512526;
                    } catch (IllegalArgumentException var11) {
                        var3 = var2 - 67512638 + -1212105018 - -1212105018;
                    }

                    var4 += 4;
                    break;
                case -2069057011:
                    int var80 = Integer.rotateRight(1869164654 ^ var2, 16) - -2112193395;
                    var1 = 1.0F;

                    try {
                        var4--;
                        if ((-6869736085477667575L ^ var2 | 1L) == 0L) {
                            throw new NoSuchElementException();
                        }

                        var3 = var2 - -979438995 + -2139954919 - -2139954919;
                    } catch (NoSuchElementException var16) {
                        var3 = var2 - -979438995;
                    }

                    var4 -= 3;
                    break;
                case -1969527734:
                    int var78 = (Integer.rotateRight(1049422963 ^ var2, 10) + -1754382040) * 1049422963;
                    var3 = var2 - -269847165 ^ 967065534 ^ 967065534;
                    var78 = (Integer.rotateLeft(458733104 ^ var2, 6) + 1409068811) * 458733105;

                    try {
                        var4 += 3;
                        var3 = Integer.reverse(Integer.reverse(var2 - 67512638));
                    } catch (IllegalArgumentException var6) {
                        var3 = var2 - 67512638;
                    }

                    var4 += 2;
                    break;
                case -1961682390:
                    int var77 = Integer.rotateRight(1998084771 ^ var2, 17) + 1884330232;
                    if (!(var0 >= 1.0F)) {
                        try {
                            if ((2041556646308930031L ^ var2 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var3 = Integer.reverse(Integer.reverse(var2 - -430664606));
                        } catch (UnsupportedOperationException var15) {
                            var3 = var2 - -430664606 + 794526666 - 794526666;
                        }

                        var4++;
                    } else {
                        try {
                            var4--;
                            if ((-3830727599171086377L ^ var2 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var3 = Integer.reverse(Integer.reverse(var2 - -2069057011));
                        } catch (UnsupportedOperationException var14) {
                            var3 = (int)(var2 - -2069057011 ^ -3740991948881197941L ^ -3740991948881197941L);
                        }

                        var4 += 5;
                    }
                    break;
                case -1932063909:
                    int var74 = Integer.rotateRight(123102498 ^ var2, 3) + -405545383;
                    if (!(var0 >= 1.0F)) {
                        var3 = Integer.reverse(Integer.reverse(var2 - 660592520));
                        var74 = (Integer.rotateLeft(1920334448 ^ var2, 17) + -525929781) * 1920334449;
                        var3 = Integer.reverse(Integer.reverse(var2 - -430664606));
                        var4++;
                    } else {
                        var74 = (int)(-590502445486512866L ^ var2 ^ -4089304478424350131L);
                        var3 = var2 - -2069057011 + -1523146558 - -1523146558;
                    }
                    break;
                case -1800686701:
                    int var71 = Integer.rotateLeft(1188211657 ^ var2, 11) + -1746899822;
                    var71 = (int)(-8908113516740416689L ^ var2 ^ -677647595459795695L);
                    var3 = var2 - 67512638 + 488754961 - 488754961;
                    var71 = (Integer.rotateLeft(-1282399116 ^ var2, 9) - -1026422457) * -1282399115;
                    var4 += 3;
                    break;
                case -1717411496:
                    int var69 = Integer.rotateRight(814969734 ^ var2, 9) - -432497547;
                    var1 = 0.0F;
                    var3 = var2 - 2084947435 ^ 2110241136 ^ 2110241136;
                    var69 = Integer.rotateRight(-1213070993 ^ var2, 9) - 1122749356;
                    var3 = (int)(var2 - -979438995 ^ 5805068457313576963L ^ 5805068457313576963L);
                    var4 += 2;
                    break;
                case -1606410359:
                    int var67 = (Integer.rotateRight(1915812062 ^ var2, 17) - -666123747) * 1915812063;
                    var67 = (int)(-4932389225581631573L ^ var2 ^ -5101598920376526136L);
                    var3 = var2 - 67512638 ^ 1770841651 ^ 1770841651;
                    var4 -= 3;
                    break;
                case -1484715680:
                    int var63 = (Integer.rotateLeft(2102268829 ^ var2, 18) - 819068734) * 2102268829;
                    var63 = (int)(-4612603422773548209L ^ var2 ^ -8777371525285621208L);
                    var3 = var2 - 67512638 + -1610784307 - -1610784307;
                    var63 = Integer.rotateLeft(-455461751 ^ var2, 15) + -1161167918;
                    var63 = (int)(2767632069572225871L ^ var2 ^ -4028325718223363840L);
                    var4 -= 2;
                    break;
                case -1412753648:
                    int var60 = (Integer.rotateRight(1049095034 ^ var2, 10) + -1764547839) * 1049095035;
                    var3 = Integer.reverse(Integer.reverse(var2 - -979846673));
                    var60 = Integer.rotateLeft(1753846733 ^ var2, 16) - -1392081650;
                    var60 = (int)(-6180277961966163121L ^ var2 ^ -8750349927521388121L);

                    try {
                        if ((-9034280247559688155L ^ var2 | 1L) == 0L) {
                            throw new UnsupportedOperationException();
                        }

                        var3 = Integer.reverse(Integer.reverse(var2 - 67512638));
                    } catch (UnsupportedOperationException var9) {
                        var3 = var2 - 67512638;
                    }

                    var4 -= 3;
                    break;
                case -1349125536:
                    int var57 = (Integer.rotateLeft(1961394749 ^ var2, 17) - 746939550) * 1961394749;
                    var57 = (int)(-5306880831722820785L ^ var2 ^ -6525571711600377499L);
                    var3 = (int)(var2 - 1367915066 ^ 9190999871646383141L ^ 9190999871646383141L);
                    var57 = Integer.rotateRight(-981966834 ^ var2, 11) - -302956307;
                    var3 = var2 - 67512638 ^ 479125234 ^ 479125234;
                    var4 -= 3;
                    break;
                case -979438995:
                    return var1;
                case -430664606:
                    int var54 = Integer.rotateLeft(-1788718068 ^ var2, 5) - 457559215;
                    var1 = (float)(
                        Math.pow(Double.longBitsToDouble(5877168563983523047L ^ 1265482545556135143L), Float.intBitsToFloat(-1382008484 ^ 1820342620) * var0)
                                * Math.sin(
                                    (var0 * Float.intBitsToFloat(-163468142 + 1256084334) - Float.intBitsToFloat(Integer.reverse(973194476) ^ 140738652))
                                        * Double.longBitsToDouble(-4517020723405130120L ^ -9128637257447209699L)
                                )
                            + 1.0
                    );
                    var54 = (int)(-6501903272675927865L ^ var2 ^ -3483300301372856744L);
                    var3 = Integer.reverse(Integer.reverse(var2 - 1023689298));
                    var54 = (int)(1203767531841167331L ^ var2 ^ -5399055474414744392L);
                    var3 = var2 - -979438995;
                    var4 -= 4;
                    break;
                case 67512638:
                    int var51 = Integer.rotateRight(-978315710 ^ var2, 11) + -189771463;
                    if (Cls_834.id_0021()) {
                        var3 = var2 - -967905034 ^ 894697205 ^ 894697205;
                        var51 = (Integer.rotateLeft(-1522134919 ^ var2, 7) + 131702242) * -1522134919;
                        var51 = (int)(7490821280159296335L ^ var2 ^ -9081364500133092808L);
                        var3 = Integer.reverse(Integer.reverse(var2 - 935525563));
                        var4--;
                    } else {
                        try {
                            var4--;
                            var3 = var2 - 69869693 ^ -171361113 ^ -171361113;
                        } catch (UnsupportedOperationException var13) {
                            var3 = var2 - 69869693 + -1094676032 - -1094676032;
                        }

                        var4 += 5;
                    }
                    break;
                case 69869693:
                    int var50 = Integer.rotateRight(292354127 ^ var2, 5) - 546287820;
                    Cls_834.id_0022();

                    try {
                        var4 += 5;
                        if ((-4654415352395062883L ^ var2 | 1L) == 0L) {
                            throw new NoSuchElementException();
                        }

                        var3 = var2 - 935525563;
                    } catch (NoSuchElementException var12) {
                        var3 = var2 - 935525563 + 160971998 - 160971998;
                    }

                    var4 -= 3;
                    break;
                case 73523192:
                    int var47 = (Integer.rotateRight(124125718 ^ var2, 3) - -373825563) * 124125719;
                    var3 = (int)(var2 - -1152787566 ^ 1733132096456080632L ^ 1733132096456080632L);
                    var47 = Integer.rotateLeft(1145593961 ^ var2, 11) + 1226918898;
                    var47 = (int)(-8720430867608704177L ^ var2 ^ 7050529365107974180L);

                    try {
                        var4++;
                        if ((9222261318488760829L ^ var2 | 1L) == 0L) {
                            throw new IllegalArgumentException();
                        }

                        var3 = var2 - 67512638 ^ 2078910746 ^ 2078910746;
                    } catch (IllegalArgumentException var10) {
                        var3 = var2 - 67512638 ^ 1388729132 ^ 1388729132;
                    }

                    var4 += 4;
                    break;
                case 78269695:
                    int var45 = Integer.rotateLeft(-937616252 ^ var2, 12) - 1071911735;
                    var45 = (int)(787443430902832080L ^ var2 ^ -2147799307484940278L);
                    var3 = Integer.reverse(Integer.reverse(var2 - 67512638));
                    var4 -= 5;
                    break;
                case 514886021:
                    int var43 = (Integer.rotateRight(653264887 ^ var2, 7) - -1150380508) * 653264887;
                    var3 = var2 - -1521799650;
                    var43 = Integer.rotateLeft(-1089062260 ^ var2, 10) - 672052783;

                    try {
                        if ((6068596050534331177L ^ var2 | 1L) == 0L) {
                            throw new IllegalStateException();
                        }

                        var3 = var2 - 67512638 + 1284543908 - 1284543908;
                    } catch (IllegalStateException var5) {
                        var3 = var2 - 67512638 ^ -889711020 ^ -889711020;
                    }
                    break;
                case 597201254:
                    int var40 = (Integer.rotateRight(-2069865189 ^ var2, 3) + 331933056) * -2069865189;
                    var3 = var2 - 1754599820;
                    var40 = (Integer.rotateLeft(1823625809 ^ var2, 16) + 771069706) * 1823625809;
                    var40 = (int)(-5908445169655157937L ^ var2 ^ 407719914736513488L);

                    try {
                        var4 -= 2;
                        if ((4663752424365145965L ^ var2 | 1L) == 0L) {
                            throw new ArithmeticException();
                        }

                        var3 = var2 - 67512638 ^ 1956731797 ^ 1956731797;
                    } catch (ArithmeticException var8) {
                        var3 = Integer.reverse(Integer.reverse(var2 - 67512638));
                    }

                    var4--;
                    break;
                case 935525563:
                    int var37 = Integer.rotateLeft(1175971684 ^ var2, 11) - -2126338985;
                    if (var0 <= 0.0F) {
                        var37 = (int)(2347345296264981803L ^ var2 ^ 1821889316087000311L);
                        var3 = var2 - -1717411496 + 898021489 - 898021489;
                        var4 += 4;
                    } else {
                        var3 = var2 - 569096362 + -596883954 - -596883954;
                        var37 = Integer.rotateRight(-594133086 ^ var2, 14) + -1165012007;
                        var3 = var2 - -1932063909 ^ -984742700 ^ -984742700;
                    }
                    break;
                case 1475148675:
                    int var35 = Integer.rotateLeft(652516717 ^ var2, 7) - -1173573778;
                    var35 = (int)(-1993349365706200241L ^ var2 ^ -7219126054215457411L);

                    try {
                        var4 -= 2;
                        if ((7885898135003825527L ^ var2 | 1L) == 0L) {
                            throw new IllegalArgumentException();
                        }

                        var3 = var2 - 67512638 ^ 1232981647 ^ 1232981647;
                    } catch (IllegalArgumentException var7) {
                        var3 = var2 - 67512638;
                    }
                    break;
                case 1493992373:
                    int var33 = Integer.rotateLeft(-1531732316 ^ var2, 7) - -165817065;
                    var3 = var2 - 67512638 ^ 2003468957 ^ 2003468957;
                    var33 = (Integer.rotateLeft(-1044116652 ^ var2, 11) - 2065366631) * -1044116651;
                    var4 -= 2;
                    break;
                case 1735370687:
                    int var30 = Integer.rotateLeft(-149373759 ^ var2, 17) + -262374758;
                    var30 = (int)(3866924104260315983L ^ var2 ^ -2843879016224930171L);
                    var3 = var2 - 67512638 + -1594029283 - -1594029283;
                    var30 = Integer.rotateLeft(787223460 ^ var2, 8) - -1292632041;
                    var4 += 3;
                    break;
                default:
                    int var10000 = Integer.rotateRight(1510708322 ^ var2, 14) + -339437799;
                    var3 = Integer.reverse(Integer.reverse(var2 - 67512638));
            }
        }
    }

    private static float id_0614(float var0) {
        try {
            int var1 = -594302540;
            var1 = Integer.rotateLeft(var1 * 1822990039, 23) ^ 1220695049;
            int var2 = var1 ^ 665925902;
            if ((var2 ^ var1) != 665925902) {
                int var10000 = (-81620806 ^ var1) + -1396672752;
            }

            if ((562 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        return (float)Math.sin(
            class_3532.method_15363(var0, 0.0F, 1.0F)
                * Double.longBitsToDouble(3085367736933293524L ^ 7698987569548636364L)
                * Double.longBitsToDouble(-2096585817890342651L ^ -2519924182863169275L)
        );
    }

    private static int id_11075(int var0, float var1) {
        try {
            int var3 = -395239340;
            var3 = Integer.rotateLeft(var3 * -197222995, 6) ^ -1816953879;
            var3 = Float.floatToIntBits(var1) ^ var3;
            int var4 = var3 ^ 1013404153;
            if ((var4 ^ var3) != 1013404153) {
                int var10000 = (-736726611 ^ var3) - 647370066;
            }

            if ((456 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var5) {
            throw null;
        }

        int var2 = id_11084(Math.round((var0 >>> (Integer.reverse(-1634879577) ^ -437407391)) * id_11085(var1, 0.0F, 1.0F)), 0, -433605692 ^ -433605829);
        return var2 << (678495832 ^ 678495808) | var0 & (Integer.reverse(-134789608) ^ 412946448);
    }

    private void id_11070(class_4587 var1, Cls_455 var2, class_243 var3) {
        if (this.id_5831()) {
            this.id_11074(var1, var2, var3);
        } else if (this.id_11050.id_0328()) {
            this.id_2589(var1, var2, var3);
        } else {
            float var4 = var2.Cls_717(this.id_7228);
            float var5 = 1.0F - var4;
            float var6 = id_11073(var4);
            float var7 = id_8330(var6);
            if (var5 < 0.5F) {
                var7 *= id_11086(var7);
            }

            float var8 = (var5 > 0.5F ? id_6427(var6 * var6) : id_9446(var6)) * this.id_2305.id_0175();
            if (!(var8 <= 0.001F) && !(var7 <= 0.001F)) {
                float var9 = id_7560(var6) * 90.0F / (1.0F + var6);
                class_2960 var10 = this.id_11077(var2.id_7892, var5);
                RenderSystem.setShaderTexture(0, var10);
                var1.method_22903();
                var1.method_22904(var2.id_7891.field_1352 - var3.field_1352, var2.id_7891.field_1351 - var3.field_1351, var2.id_7891.field_1350 - var3.field_1350);
                var1.method_22907(class_7833.field_40716.rotationDegrees(var9));
                Matrix4f var11 = var1.method_23760().method_23761();
                float var12 = var8 * 0.5F;
                int var13 = var2.id_7892 * 30;
                class_287 var14 = class_289.method_1348().method_60827(class_5596.field_27382, class_290.field_1575);
                var14.method_22918(var11, -var12, 0.0F, -var12).method_22913(0.0F, 0.0F).method_39415(this.id_11065(var13, var7));
                var14.method_22918(var11, -var12, 0.0F, var12).method_22913(0.0F, 1.0F).method_39415(this.id_11065(var13 + 324, var7));
                var14.method_22918(var11, var12, 0.0F, var12).method_22913(1.0F, 1.0F).method_39415(this.id_11065(var13 + 648, var7));
                var14.method_22918(var11, var12, 0.0F, -var12).method_22913(1.0F, 0.0F).method_39415(this.id_11065(var13 + 972, var7));
                class_286.method_43433(var14.method_60800());
                if (this.id_11055.id_0179()) {
                    this.id_11076(var11, var12, var13, var7);
                }

                var1.method_22909();
            }
        }
    }

    private void id_2589(class_4587 var1, Cls_455 var2, class_243 var3) {
        float var4 = var2.Cls_717(this.id_7228);
        float var5 = id_9446(class_3532.method_15363((float)(this.id_7228 - var2.id_1578) / 700.0F, 0.0F, 1.0F));
        float var6 = var4 <= 0.55F ? 1.0F : 1.0F - (float)Math.pow(class_3532.method_15363((var4 - 0.55F) / 0.45F, 0.0F, 1.0F), 3.0);
        float var7 = this.id_2305.id_0175() * var5 * 0.5F;
        if (!(var7 <= 0.001F) && !(var6 <= 0.001F)) {
            RenderSystem.setShaderTexture(0, id_1687);
            var1.method_22903();
            var1.method_22904(var2.id_7891.field_1352 - var3.field_1352, var2.id_7891.field_1351 - var3.field_1351, var2.id_7891.field_1350 - var3.field_1350);
            var1.method_22907(class_7833.field_40716.rotationDegrees((float)(this.id_7228 - var2.id_1578) * 0.018F));
            Matrix4f var8 = var1.method_23760().method_23761();
            int var9 = var2.id_7892 * 30;
            int var10 = Math.round(this.id_10048.id_0175());
            float var11 = this.id_11056.id_0175();
            class_287 var12 = class_289.method_1348().method_60827(class_5596.field_27382, class_290.field_1575);

            for (int var13 = 0; var13 < var10; var13++) {
                float var14 = (float)var13 / var10;
                float var15 = var6 * (1.0F - var14) * 0.5F;
                if (!(var15 <= 0.003921569F)) {
                    float var16 = var7 * (1.0F + var14 * 0.08F);
                    float var17 = var13 * var11;
                    var12.method_22918(var8, -var16, var17, -var16).method_22913(0.0F, 0.0F).method_39415(this.id_11065(var9 + 90, var15));
                    var12.method_22918(var8, -var16, var17, var16).method_22913(0.0F, 1.0F).method_39415(this.id_11065(var9 + 360, var15));
                    var12.method_22918(var8, var16, var17, var16).method_22913(1.0F, 1.0F).method_39415(this.id_11065(var9 + 630, var15));
                    var12.method_22918(var8, var16, var17, -var16).method_22913(1.0F, 0.0F).method_39415(this.id_11065(var9 + 900, var15));
                }
            }

            class_286.method_43433(var12.method_60800());
            var1.method_22909();
        }
    }

    private static float id_8330(float var0) {
        try {
            int var1 = 1282875822;
            var1 = Integer.rotateLeft(var1 * 231715561, 18) ^ -667814769;
            int var2 = var1 ^ -700084572;
            if ((var2 ^ var1) != -700084572) {
                int var10000 = (-1707954422 ^ var1) - 1878465818;
            }

            if ((885 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        return (float)Math.sqrt(Math.max(0.0F, 1.0F - (var0 - 1.0F) * (var0 - 1.0F)));
    }

    private static float id_11086(float var0) {
        int var1 = Cls_578.id_9233(1029726086);
        int var2 = var1 ^ -72310226;
        if ((var2 ^ var1) != -72310226) {
            int var10000 = Integer.rotateLeft(-959382104 ^ var1, 11) + 397170323;
        }

        if (var0 <= 0.0F) {
            return 0.0F;
        } else if (var0 >= 1.0F) {
            return 1.0F;
        } else {
            return var0 < Float.intBitsToFloat(Integer.rotateLeft(1682280506 ^ 1682284538, 18))
                ? (float)Math.pow(
                        Double.longBitsToDouble(2289101246080556477L ^ 6900787264507944381L),
                        Float.intBitsToFloat(Integer.reverse(-1029050964) ^ 1947702595) * var0
                            - Float.intBitsToFloat(Integer.rotateLeft(1380752776 ^ 1389288840, 7))
                    )
                    * Float.intBitsToFloat(-837499515 - -1894464123)
                : (
                        2.0F
                            - (float)Math.pow(
                                Double.longBitsToDouble(2004902625631192386L ^ 6616588644058580290L),
                                Float.intBitsToFloat(Integer.reverse(-1588217567) ^ 1161669253) * var0 + Float.intBitsToFloat(501784648 ^ 1556652104)
                            )
                    )
                    * Float.intBitsToFloat(Integer.reverse(-1035703533) ^ -136961469);
        }
    }

    private static int Cls_605(int var0, int var1, float var2) {
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var10 = 0;
        int var8 = 1865358136;
        var8 = Integer.rotateLeft(var8 * 352162591, 11) ^ -2107444369;
        var8 = Integer.rotateRight(var1 ^ var8, 4);
        int var9 = Integer.reverse(Integer.reverse(var8 ^ 457441482));

        while (true) {
            switch (var9 ^ var8) {
                case -1744660786:
                    int var62 = (Integer.rotateRight(9917854 ^ var8, 3) - 380697949) * 9917855;
                    var9 = (int)(var8 ^ 1231548048 ^ 5021560317282400585L ^ 5021560317282400585L);
                    var62 = (Integer.rotateRight(521112982 ^ var8, 6) - -952122267) * 521112983;

                    try {
                        var10 += 3;
                        if ((-1313658170309397855L ^ var8 | 1L) == 0L) {
                            throw new UnsupportedOperationException();
                        }

                        var9 = Integer.reverse(Integer.reverse(var8 ^ 457441482));
                    } catch (UnsupportedOperationException var11) {
                        var9 = var8 ^ 457441482;
                    }

                    var10 += 4;
                    break;
                case -935723609:
                    int var60 = (Integer.rotateRight(1458247839 ^ var8, 13) - -1965712772) * 1458247839;
                    var60 = (int)(5198591284133577033L ^ var8 ^ -3817571710388585061L);
                    var9 = var8 ^ 457441482;
                    var10 -= 3;
                    break;
                case -907227585:
                    int var58 = (Integer.rotateLeft(-365934792 ^ var8, 16) + 1614167811) * -365934791;
                    var9 = (int)(var8 ^ -1227835800 ^ 6160671359145553035L ^ 6160671359145553035L);
                    var58 = (Integer.rotateRight(-1773119818 ^ var8, 5) - 941104965) * -1773119817;
                    var9 = var8 ^ 457441482 ^ -204902592 ^ -204902592;
                    break;
                case -405441331:
                    int var55 = (Integer.rotateRight(-605618434 ^ var8, 14) - -1521057795) * -605618433;
                    var9 = (var8 ^ 706564465) + -927989764 - -927989764;
                    var55 = (Integer.rotateLeft(261626704 ^ var8, 4) + -406262293) * 261626705;
                    var55 = (int)(8173723206635057558L ^ var8 ^ 3933528141834440460L);
                    var9 = var8 ^ 457441482;
                    break;
                case -235131285:
                    int var54 = Integer.rotateRight(1882716455 ^ var8, 17) - -1692087564;

                    try {
                        var10--;
                        if ((3774434660681622225L ^ var8 | 1L) == 0L) {
                            throw new ArithmeticException();
                        }

                        var9 = (int)(var8 ^ 457441482 ^ 492883976411654930L ^ 492883976411654930L);
                    } catch (ArithmeticException var12) {
                        var9 = var8 ^ 457441482 ^ 1063763767 ^ 1063763767;
                    }

                    var10++;
                    break;
                case 457441482:
                    int var53 = (Integer.rotateLeft(-530043816 ^ var8, 15) + 821755363) * -530043815;
                    if (!id_11087()) {
                        try {
                            var10 += 5;
                            var9 = (int)(var8 ^ 457978996 ^ -7650366658353196911L ^ -7650366658353196911L);
                        } catch (UnsupportedOperationException var16) {
                            var9 = var8 ^ 457978996 ^ 1826363112 ^ 1826363112;
                        }
                    } else {
                        var9 = var8 ^ 590758671;
                        var10--;
                    }
                    break;
                case 457978996:
                    int var52 = Integer.rotateLeft(91146412 ^ var8, 3) - -1396184049;
                    Cls_834.id_0022();
                    throw null;
                case 549048969:
                    return var7;
                case 590758671:
                    int var51 = Integer.rotateRight(1803837510 ^ var8, 16) - 157632437;
                    var2 = id_8872(var2, 0.0F, 1.0F);
                    var3 = id_7078(id_11088(var2, var0 >>> -160718349 - -160718373, var1 >>> (-821957891 ^ -821957915)));
                    var4 = Math.round(
                        class_3532.method_48781(
                            var2,
                            var0 >> (878622619 ^ 878622603) & (Integer.reverse(1093882379) ^ -800404355),
                            var1 >> 849267906 - 849267890 & Integer.rotateLeft(126599257 ^ 126500441, 23)
                        )
                    );
                    var5 = Math.round(
                        class_3532.method_48781(
                            var2,
                            var0 >> 258312289 - 258312281 & (1378462523 ^ 1378462660),
                            var1 >> (-359709799 ^ -359709807) & (Integer.reverse(-517681067) ^ -1442110344)
                        )
                    );
                    var6 = Math.round(
                        class_3532.method_48781(var2, var0 & (Integer.reverse(1402975607) ^ -290588363), var1 & Integer.rotateLeft(519561754 ^ 519568890, 27))
                    );
                    var7 = var3 << (Integer.reverse(-1053312493) ^ -933368677) | var4 << -1468845886 + 1468845902 | var5 << 353019746 + -353019738 | var6;

                    try {
                        var10 += 2;
                        if ((3790817231390902551L ^ var8 | 1L) == 0L) {
                            throw new NoSuchElementException();
                        }

                        var9 = (var8 ^ 549048969) + -1350670256 - -1350670256;
                    } catch (NoSuchElementException var17) {
                        var9 = (int)(var8 ^ 549048969 ^ -3288969277594655217L ^ -3288969277594655217L);
                    }
                    break;
                case 889841936:
                    int var50 = (Integer.rotateLeft(-996233580 ^ var8, 11) - -745225433) * -996233579;

                    try {
                        var9 = Integer.reverse(Integer.reverse(var8 ^ 457441482));
                    } catch (IllegalStateException var13) {
                        var9 = (int)(var8 ^ 457441482 ^ 3514239456287775143L ^ 3514239456287775143L);
                    }

                    var10 += 3;
                    break;
                case 1182306518:
                    int var48 = (Integer.rotateRight(-753451914 ^ var8, 13) - -1808928379) * -753451913;
                    var9 = var8 ^ 396893986;
                    var48 = Integer.rotateRight(-126894193 ^ var8, 18) - 434491788;

                    try {
                        var10++;
                        if ((-1775160846699598305L ^ var8 | 1L) == 0L) {
                            throw new UnsupportedOperationException();
                        }

                        var9 = var8 ^ 457441482 ^ 1001930021 ^ 1001930021;
                    } catch (UnsupportedOperationException var15) {
                        var9 = (int)(var8 ^ 457441482 ^ -1722062824448995084L ^ -1722062824448995084L);
                    }

                    var10 += 5;
                    break;
                case 1188030504:
                    int var44 = Integer.rotateLeft(-502263860 ^ var8, 15) - 1682933999;
                    var9 = (int)(var8 ^ -1752513573 ^ 7338027284235126321L ^ 7338027284235126321L);
                    var44 = Integer.rotateRight(-98502397 ^ var8, 18) + 1314637464;
                    var9 = Integer.reverse(Integer.reverse(var8 ^ 457441482));
                    var44 = Integer.rotateLeft(-1105355775 ^ var8, 10) + 166953818;
                    var44 = (int)(8984455015575120719L ^ var8 ^ -7419536237633383281L);
                    var10 += 2;
                    break;
                case 1454437049:
                    int var41 = Integer.rotateRight(680266435 ^ var8, 8) + -313332520;
                    var9 = (int)(var8 ^ 527952111 ^ 2053204514063340798L ^ 2053204514063340798L);
                    var41 = Integer.rotateLeft(-407151772 ^ var8, 15) - 336441431;
                    var9 = Integer.reverse(Integer.reverse(var8 ^ 1358726791));
                    var41 = Integer.rotateRight(1994243054 ^ var8, 17) - 1765237005;
                    var9 = Integer.reverse(Integer.reverse(var8 ^ 457441482));
                    var10 += 2;
                    break;
                case 1967046933:
                    int var37 = (Integer.rotateRight(-1327676905 ^ var8, 9) - 1864933380) * -1327676905;
                    var9 = Integer.reverse(Integer.reverse(var8 ^ 1091615856));
                    var37 = Integer.rotateRight(2079386346 ^ var8, 18) + 109711761;
                    var37 = (int)(2774665796846493727L ^ var8 ^ -3252159270730735406L);
                    var9 = var8 ^ 2106310883;
                    var37 = (int)(-6063243209273218939L ^ var8 ^ -1321485144767530393L);
                    var9 = var8 ^ 457441482 ^ 1635329713 ^ 1635329713;
                    var10 -= 4;
                    break;
                case 2017572230:
                    int var34 = (Integer.rotateLeft(553084017 ^ var8, 7) + 38979818) * 553084017;
                    var34 = (int)(-2142083619310212273L ^ var8 ^ 7631493717038754138L);
                    var9 = Integer.reverse(Integer.reverse(var8 ^ -1355248962));
                    var34 = (Integer.rotateRight(756566718 ^ var8, 8) - 2051976253) * 756566719;

                    try {
                        var10 -= 4;
                        if ((7583944001542006849L ^ var8 | 1L) == 0L) {
                            throw new ArithmeticException();
                        }

                        var9 = (var8 ^ 457441482) + 1126315752 - 1126315752;
                    } catch (ArithmeticException var14) {
                        var9 = (int)(var8 ^ 457441482 ^ 6565902272354691241L ^ 6565902272354691241L);
                    }
                    break;
                default:
                    int var10000 = (Integer.rotateLeft(-800679760 ^ var8, 13) + 1021975691) * -800679759;
                    var9 = (var8 ^ 457441482) + 772709413 - 772709413;
            }
        }
    }

    private static int id_6088(int var0) {
        try {
            int var5 = -2125182940;
            var5 = Integer.rotateLeft(var5 * -2024144641, 3) ^ -1308062330;
            var5 = var0 ^ var5;
            int var6 = var5 ^ -842870838;
            if ((var6 ^ var5) != -842870838) {
                int var10000 = (1284933614 ^ var5) + 557219276;
            }

            if ((884 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var7) {
            throw null;
        }

        int var1 = var0 >>> (-704954893 ^ -704954901);
        int var2 = Math.round(
            (var0 >> (-656352880 ^ -656352896) & -649149972 + 649150227) * Float.intBitsToFloat(Integer.rotateLeft(609510437 ^ -2136057515, 6))
        );
        int var3 = Math.round((var0 >> 2136892788 - 2136892780 & (-764279897 ^ -764279976)) * Float.intBitsToFloat(Integer.reverse(1088992431) ^ -878556373));
        int var4 = Math.round((var0 & 567844226 - 567843971) * Float.intBitsToFloat(1290303514 - 240720881));
        return var1 << -312291494 - -312291518 | var2 << (Integer.reverse(-174281244) ^ 666188223) | var3 << (Integer.reverse(-924498037) ^ -773675237) | var4;
    }

    private static class_2960 id_3288(String var0) {
        int var3 = 0;
        int var1 = -2077637646;
        var1 = Integer.rotateLeft(var1 * 656854221, 3) ^ 684115804;
        int var2 = 1295229496 * -373703921 + -1188394265 ^ var1 ^ 1522173344 ^ 1522173344;

        while (true) {
            switch (((var2 ^ var1) - -1188394265) * 650367983) {
                case -1853106358:
                    int var52 = Integer.rotateLeft(817582852 ^ var1, 9) - -351490889;
                    var2 = Integer.reverse(Integer.reverse(805037867 * -373703921 + -1188394265 ^ var1));
                    var52 = (Integer.rotateRight(-195016174 ^ var1, 17) + -1677289623) * -195016173;

                    try {
                        var3 += 5;
                        var2 = Integer.reverse(Integer.reverse(1295229496 * -373703921 + -1188394265 ^ var1));
                    } catch (UnsupportedOperationException var4) {
                        var2 = (int)(1295229496 * -373703921 + -1188394265 ^ var1 ^ -5186683963607952991L ^ -5186683963607952991L);
                    }

                    var3 += 5;
                    break;
                case -1735191016:
                    int var48 = Integer.rotateLeft(1358224544 ^ var1, 13) + -771467621;
                    var2 = -568355012 * -373703921 + -1188394265 ^ var1 ^ -252485678 ^ -252485678;
                    var48 = Integer.rotateRight(319367111 ^ var1, 5) - 1383690324;
                    var48 = (int)(2405352473064778912L ^ var1 ^ -875450985174536430L);
                    var2 = Integer.reverse(Integer.reverse(-456397888 * -373703921 + -1188394265 ^ var1));
                    var48 = (int)(2333673510902468311L ^ var1 ^ 4761415978167430420L);
                    var2 = Integer.reverse(Integer.reverse(1295229496 * -373703921 + -1188394265 ^ var1));
                    var3 -= 5;
                    break;
                case -1684692962:
                    int var46 = (Integer.rotateLeft(1310258328 ^ var1, 12) + 2036546979) * 1310258329;
                    var2 = (int)(782224561 * -373703921 + -1188394265 ^ var1 ^ 6155068593671551325L ^ 6155068593671551325L);
                    var46 = (Integer.rotateRight(401631734 ^ var1, 5) - -361073659) * 401631735;

                    try {
                        if ((6271503654321341553L ^ var1 | 1L) == 0L) {
                            throw new IllegalStateException();
                        }

                        var2 = 1295229496 * -373703921 + -1188394265 ^ var1;
                    } catch (IllegalStateException var6) {
                        var2 = (int)(1295229496 * -373703921 + -1188394265 ^ var1 ^ -2575172993499671419L ^ -2575172993499671419L);
                    }
                    break;
                case -1122688533:
                    int var45 = Integer.rotateRight(1103558083 ^ var1, 11) + -76193320;

                    try {
                        var2 = (int)(1295229496 * -373703921 + -1188394265 ^ var1 ^ -8583359147801639337L ^ -8583359147801639337L);
                    } catch (ArithmeticException var5) {
                        var2 = (1295229496 * -373703921 + -1188394265 ^ var1) + -1064727833 - -1064727833;
                    }

                    var3 -= 2;
                    break;
                case -174207038:
                    int var42 = (Integer.rotateLeft(-1734488459 ^ var1, 6) - 2138677094) * -1734488459;
                    var42 = (int)(6498518650341092175L ^ var1 ^ 4458707779556284815L);
                    var2 = -1821746041 * -373703921 + -1188394265 ^ var1;
                    var42 = (Integer.rotateRight(-1262251117 ^ var1, 9) + -401834488) * -1262251117;

                    try {
                        var3--;
                        var2 = (int)(1295229496 * -373703921 + -1188394265 ^ var1 ^ 6676233161391987872L ^ 6676233161391987872L);
                    } catch (ArithmeticException var10) {
                        var2 = 1295229496 * -373703921 + -1188394265 ^ var1 ^ 747654057 ^ 747654057;
                    }

                    var3--;
                    break;
                case 430941489:
                    int var39 = Integer.rotateRight(1827599879 ^ var1, 16) - 894265876;
                    var2 = -1119058082 * -373703921 + -1188394265 ^ var1;
                    var39 = Integer.rotateRight(1861337870 ^ var1, 16) - 1940143597;
                    var2 = Integer.reverse(Integer.reverse(307004782 * -373703921 + -1188394265 ^ var1));
                    var39 = Integer.rotateRight(846088866 ^ var1, 9) + 532195545;
                    var2 = Integer.reverse(Integer.reverse(1295229496 * -373703921 + -1188394265 ^ var1));
                    var3 += 3;
                    break;
                case 505287708:
                    int var37 = (Integer.rotateRight(1364801599 ^ var1, 13) - -567578916) * 1364801599;
                    var2 = (1480515255 * -373703921 + -1188394265 ^ var1) + 167038183 - 167038183;
                    var37 = Integer.rotateRight(1898216451 ^ var1, 17) + -1211587688;

                    try {
                        var3 -= 3;
                        if ((1886518932794155941L ^ var1 | 1L) == 0L) {
                            throw new NoSuchElementException();
                        }

                        var2 = 1295229496 * -373703921 + -1188394265 ^ var1;
                    } catch (NoSuchElementException var8) {
                        var2 = (1295229496 * -373703921 + -1188394265 ^ var1) + 877654244 - 877654244;
                    }
                    break;
                case 712413040:
                    int var33 = (Integer.rotateRight(1756898335 ^ var1, 16) - -1297481988) * 1756898335;
                    var2 = (1130041836 * -373703921 + -1188394265 ^ var1) + 1161749622 - 1161749622;
                    var33 = (Integer.rotateLeft(541587740 ^ var1, 7) - -317404769) * 541587741;
                    var2 = Integer.reverse(Integer.reverse(1398629359 * -373703921 + -1188394265 ^ var1));
                    var33 = (Integer.rotateLeft(162972125 ^ var1, 4) - 830413054) * 162972125;
                    var33 = (int)(-3817803575571715249L ^ var1 ^ 2499641941650062297L);
                    var2 = 1295229496 * -373703921 + -1188394265 ^ var1;
                    var3 += 2;
                    break;
                case 1282391007:
                    int var31 = (Integer.rotateRight(2135752827 ^ var1, 18) + 1857072672) * 2135752827;
                    var2 = 1295229496 * -373703921 + -1188394265 ^ var1 ^ -645195144 ^ -645195144;
                    var31 = Integer.rotateLeft(-1314424276 ^ var1, 9) - -2019202417;
                    var3 += 4;
                    break;
                case 1295229496:
                    int var28 = (Integer.rotateLeft(-332361579 ^ var1, 16) - -1640029882) * -332361579;
                    var28 = (int)(3351309964660763471L ^ var1 ^ -9214220689140485931L);
                    if (Cls_834.id_0025()) {
                        try {
                            var3 -= 4;
                            if ((-4892340046260254551L ^ var1 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var2 = 1727449818 * -373703921 + -1188394265 ^ var1 ^ -1419301025 ^ -1419301025;
                        } catch (ArithmeticException var11) {
                            var2 = (1727449818 * -373703921 + -1188394265 ^ var1) + -1014492459 - -1014492459;
                        }

                        var3 += 3;
                    } else {
                        var2 = (1310113216 * -373703921 + -1188394265 ^ var1) + -1463129823 - -1463129823;
                        var28 = Integer.rotateRight(1798864522 ^ var1, 16) + 3469809;
                        var3 -= 2;
                    }
                    break;
                case 1310113216:
                    int var26 = Integer.rotateLeft(-1246849819 ^ var1, 9) - 75605750;
                    var26 = (int)(8582799689916934991L ^ var1 ^ -8592723940563401751L);
                    return class_2960.method_60655("minecraft", "vegaline/modules/jumpcircles/" + var0);
                case 1498548001:
                    int var25 = (Integer.rotateRight(-1699764449 ^ var1, 6) - -1079845892) * -1699764449;

                    try {
                        var3 += 2;
                        if ((-7654589667436506961L ^ var1 | 1L) == 0L) {
                            throw new NoSuchElementException();
                        }

                        var2 = 1295229496 * -373703921 + -1188394265 ^ var1;
                    } catch (NoSuchElementException var7) {
                        var2 = 1295229496 * -373703921 + -1188394265 ^ var1;
                    }

                    var3 -= 3;
                    break;
                case 1727449818:
                    int var24 = (Integer.rotateRight(-19324613 ^ var1, 18) + -525818528) * -19324613;
                    throw null;
                case 2123106564:
                    int var23 = (Integer.rotateRight(855923102 ^ var1, 9) - 837056861) * 855923103;

                    try {
                        var3 += 3;
                        if ((-8234808216108452439L ^ var1 | 1L) == 0L) {
                            throw new NoSuchElementException();
                        }

                        var2 = Integer.reverse(Integer.reverse(1295229496 * -373703921 + -1188394265 ^ var1));
                    } catch (NoSuchElementException var9) {
                        var2 = 1295229496 * -373703921 + -1188394265 ^ var1 ^ 2063191369 ^ 2063191369;
                    }
                    break;
                default:
                    int var10000 = (Integer.rotateRight(-1115751745 ^ var1, 10) - -155321252) * -1115751745;
                    var2 = (int)(1295229496 * -373703921 + -1188394265 ^ var1 ^ -3830903833662262966L ^ -3830903833662262966L);
            }
        }
    }

    private boolean id_10196() {
        int var1 = Cls_578.id_9233(261198836);
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 922818353;
        if ((var2 ^ var1) != 922818353) {
            int var10000 = Integer.rotateLeft(948995269 ^ var1, 10) - -572673258;
            var10000 = (int)(-422728169710884017L ^ var1 ^ -6304895329859249771L);
        }

        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return !this.id_5831();
        }
    }

    private static float id_9026(int var0) {
        int var1 = 1554681264;
        var1 = Integer.rotateLeft(var1 * -2081235009, 24) ^ 1739299937;
        int var2 = var1 ^ 1497384278;
        if ((var2 ^ var1) != 1497384278) {
            int var10000 = (99272934 ^ var1) + 546224809;
        }

        return Float.intBitsToFloat(var0);
    }

    private static CallSite DamageMarkersModule(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 500500064;
            var15 = Integer.rotateLeft(var15 * 651177597, 19) ^ 570658053;
            var15 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var15, 4);
            var15 = (var2 != null ? System.identityHashCode(var2) : 0) ^ var15;
            int var16 = var15 ^ -193489546;
            if ((var16 ^ var15) != -193489546) {
                int var10000 = (-375221482 ^ var15) + 2064393197;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateLeft(var4 ^ id_11064 ^ var1.hashCode() ^ var5 + id_8166 ^ var8 * -962764425 ^ id_11064, 23) ^ id_8166);
            }

            String[] var9 = id_11089(new String(var7));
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

    private static float id_8872(float var0, float var1, float var2) {
        int var3 = 866577969;
        var3 = Integer.rotateLeft(var3 * 1694533109, 11) ^ -644676972;
        var3 = Float.floatToIntBits(var0) ^ var3;
        var3 = Float.floatToIntBits(var1) ^ var3;
        int var4 = var3 ^ 226650931;
        if ((var4 ^ var3) != 226650931) {
            int var10000 = (1042580738 ^ var3) + 197938634;
        }

        return class_3532.method_15363(var0, var1, var2);
    }

    private static double id_11071(long var0) {
        int var2 = Cls_578.id_9233(-393075800);
        int var3 = var2 ^ -723775194;
        if ((var3 ^ var2) != -723775194) {
            int var10000 = Integer.rotateRight(1011757710 ^ var2, 10) - 1372962413;
        }

        return Double.longBitsToDouble(var0);
    }

    private static boolean id_7364(class_2680 var0, class_2248 var1) {
        int var2 = 641772857;
        var2 = Integer.rotateLeft(var2 * 2092043709, 4) ^ -1137466617;
        var2 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 10);
        var2 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 10);
        int var3 = var2 ^ -304459632;
        if ((var3 ^ var2) != -304459632) {
            int var10000 = (-879034967 ^ var2) - 830386266;
        }

        return var0.method_27852(var1);
    }

    private static Cls_349 id_11068(Cls_208 var0) {
        int var1 = 541982723;
        var1 = Integer.rotateLeft(var1 * -991420741, 17) ^ 320738021;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -992599824;
        if ((var2 ^ var1) != -992599824) {
            int var10000 = (-459792141 ^ var1) - -1574600687;
        }

        return var0.id_0337();
    }

    private static int Cls_016(int var0, int var1, int var2) {
        int var3 = -1918294145;
        var3 = Integer.rotateLeft(var3 * 931693527, 17) ^ 1095331408;
        var3 = var0 ^ var3;
        var3 = Integer.rotateLeft(var1 ^ var3, 27);
        int var4 = var3 ^ -937504788;
        if ((var4 ^ var3) != -937504788) {
            int var10000 = (1169680531 ^ var3) + -440179364;
        }

        return class_3532.method_15340(var0, var1, var2);
    }

    private static String[] id_11089(String var0) {
        int var1 = 2015944047;
        var1 = Integer.rotateLeft(var1 * -1030298867, 20) ^ 308218556;
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 3);
        int var2 = var1 ^ 1455779070;
        if ((var2 ^ var1) != 1455779070) {
            int var10000 = (787329425 ^ var1) - -1090477893;
        }

        return var0.split("\u0007\u0016", -1);
    }

    private static boolean id_11087() {
        int var0 = -1823301139;
        var0 = Integer.rotateLeft(var0 * -474094527, 26) ^ 1330960498;
        int var1 = var0 ^ -16377205;
        if ((var1 ^ var0) != -16377205) {
            int var10000 = (1817492326 ^ var0) - 1680256145;
        }

        return Cls_834.id_0021();
    }

    private static boolean id_11082(Cls_743 var0) {
        int var1 = -1185351330;
        var1 = Integer.rotateLeft(var1 * 1584009985, 10) ^ 391706085;
        int var2 = var1 ^ -1959136000;
        if ((var2 ^ var1) != -1959136000) {
            int var10000 = (845220958 ^ var1) - 273176887;
        }

        return var0.id_0328();
    }

    private static Cls_349 id_11067(Cls_208 var0) {
        int var1 = -44290963;
        var1 = Integer.rotateLeft(var1 * 552968489, 19) ^ -856091183;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 26);
        int var2 = var1 ^ -2136990802;
        if ((var2 ^ var1) != -2136990802) {
            int var10000 = (2113681347 ^ var1) + 1567363590;
        }

        return var0.id_0337();
    }

    private static Cls_349 id_0723(Cls_208 var0) {
        int var1 = 1951582455;
        var1 = Integer.rotateLeft(var1 * -851935959, 18) ^ 1562627469;
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 25);
        int var2 = var1 ^ -177345847;
        if ((var2 ^ var1) != -177345847) {
            int var10000 = (-2126568898 ^ var1) + -1408358742;
        }

        return var0.id_0337();
    }

    private static int id_11080(int var0) {
        int var1 = Cls_578.id_9233(-1067509312);
        var1 = var0 ^ var1;
        int var2 = var1 ^ 1932324616;
        if ((var2 ^ var1) != 1932324616) {
            int var10000 = Integer.rotateLeft(-1284245816 ^ var1, 9) + -1083670157;
        }

        return Integer.reverse(var0);
    }

    private static float id_11085(float var0, float var1, float var2) {
        int var3 = -170750799;
        var3 = Integer.rotateLeft(var3 * -226259637, 17) ^ -1837113878;
        var3 = Integer.rotateLeft(Float.floatToIntBits(var0) ^ var3, 21);
        var3 = Float.floatToIntBits(var1) ^ var3;
        int var4 = var3 ^ 2092843593;
        if ((var4 ^ var3) != 2092843593) {
            int var10000 = (-1989357832 ^ var3) + -247366420;
        }

        return class_3532.method_15363(var0, var1, var2);
    }

    private static int id_11084(int var0, int var1, int var2) {
        int var3 = 498138530;
        var3 = Integer.rotateLeft(var3 * -1148533143, 22) ^ 1384302346;
        var3 = Integer.rotateLeft(var0 ^ var3, 13);
        var3 = Integer.rotateRight(var1 ^ var3, 14);
        int var4 = var3 ^ -2113416687;
        if ((var4 ^ var3) != -2113416687) {
            int var10000 = (-1615384653 ^ var3) - -1289103640;
        }

        return class_3532.method_15340(var0, var1, var2);
    }

    private static boolean id_11078(Cls_743 var0) {
        int var1 = -1732047964;
        var1 = Integer.rotateLeft(var1 * -1270627539, 6) ^ -551338725;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 41898251;
        if ((var2 ^ var1) != 41898251) {
            int var10000 = (-1698932049 ^ var1) - -517807693;
        }

        return var0.id_0328();
    }

    private static int id_7078(float var0) {
        int var1 = -794418057;
        var1 = Integer.rotateLeft(var1 * 1299311489, 15) ^ 632677932;
        int var2 = var1 ^ 1560063227;
        if ((var2 ^ var1) != 1560063227) {
            int var10000 = (-1940223860 ^ var1) + 1308988870;
        }

        return Math.round(var0);
    }

    private static int id_11081(int var0, int var1) {
        int var2 = 1293784398;
        var2 = Integer.rotateLeft(var2 * 9051655, 16) ^ -1537939005;
        var2 = Integer.rotateLeft(var1 ^ var2, 11);
        int var3 = var2 ^ 1625534254;
        if ((var3 ^ var2) != 1625534254) {
            int var10000 = (771635808 ^ var2) + 1606802707;
        }

        return Math.max(var0, var1);
    }

    private static int id_11069(int var0, int var1, float var2) {
        int var3 = -2088929970;
        var3 = Integer.rotateLeft(var3 * 1306729151, 23) ^ -1594501373;
        var3 = var0 ^ var3;
        var3 = Integer.rotateRight(var1 ^ var3, 20);
        int var4 = var3 ^ -736674017;
        if ((var4 ^ var3) != -736674017) {
            int var10000 = (1466583633 ^ var3) - 174200945;
        }

        return Cls_605(var0, var1, var2);
    }

    private static String id_11090(String var0, int var1, int var2, int var3) {
        try {
            int var6 = 1973107117;
            var6 = Integer.rotateLeft(var6 * 1582101259, 5) ^ 156231739;
            var6 = Integer.rotateRight(var1 ^ var6, 2);
            var6 = Integer.rotateRight(var3 ^ var6, 29);
            int var7 = var6 ^ -969513831;
            if ((var7 ^ var6) != -969513831) {
                int var10000 = (-1280484044 ^ var6) - 2145919326;
            }

            if ((560 & 0) != 0) {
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
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft((var1 ^ var3 ^ -1717981570) + id_11063 ^ Integer.reverse(var2 + var5 * -659527041), 3) - id_9903);
        }

        return new String(var4);
    }

    private static class_2680 id_3364(class_638 var0, class_2338 var1) {
        int var2 = -1989217455;
        var2 = Integer.rotateLeft(var2 * 298845877, 20) ^ 1763970316;
        var2 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 28);
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ 977689823;
        if ((var3 ^ var2) != 977689823) {
            int var10000 = (-1289179250 ^ var2) + -1555884619;
        }

        return var0.method_8320(var1);
    }

    private static double id_11072(long var0) {
        int var2 = 1844727822;
        var2 = Integer.rotateLeft(var2 * 22997931, 26) ^ -1139843940;
        int var3 = var2 ^ 1788359327;
        if ((var3 ^ var2) != 1788359327) {
            int var10000 = (124543633 ^ var2) - -811006321;
        }

        return Double.longBitsToDouble(var0);
    }

    private static int id_6380(class_2338 var0) {
        int var1 = -673802081;
        var1 = Integer.rotateLeft(var1 * 1514001323, 26) ^ 533653794;
        int var2 = var1 ^ 2126726773;
        if ((var2 ^ var1) != 2126726773) {
            int var10000 = (-1458184470 ^ var1) + -1152642411;
        }

        return var0.method_10264();
    }

    private static int id_11083(int var0) {
        int var1 = Cls_578.id_9233(-1933992698);
        int var2 = var1 ^ 104682655;
        if ((var2 ^ var1) != 104682655) {
            int var10000 = (Integer.rotateLeft(-1971009127 ^ var1, 4) + -898496318) * -1971009127;
            var10000 = (int)(5203460374213749583L ^ var1 ^ 3618786449051696573L);
        }

        return Integer.reverse(var0);
    }

    private static int id_11079(int var0, int var1, int var2) {
        int var3 = Cls_578.id_9233(963761063);
        int var4 = var3 ^ 183618185;
        if ((var4 ^ var3) != 183618185) {
            int var10000 = Integer.rotateRight(864033070 ^ var3, 9) - 1088465869;
        }

        return class_3532.method_15340(var0, var1, var2);
    }

    private static class_2338 id_5246(double var0, double var2, double var4) {
        int var6 = -1883812691;
        var6 = Integer.rotateLeft(var6 * 337077375, 15) ^ 1023968889;
        var6 = (int)Double.doubleToLongBits(var0) ^ var6;
        var6 = (int)Double.doubleToLongBits(var4) ^ var6;
        int var7 = var6 ^ -76077120;
        if ((var7 ^ var6) != -76077120) {
            int var10000 = (1958767469 ^ var6) + 1790349015;
        }

        return class_2338.method_49637(var0, var2, var4);
    }

    private static int id_10264(Cls_349 var0) {
        int var1 = Cls_578.id_9233(-592210426);
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 15);
        int var2 = var1 ^ -58183033;
        if ((var2 ^ var1) != -58183033) {
            int var10000 = Integer.rotateLeft(540779649 ^ var1, 7) + -342455590;
            var10000 = (int)(-2123153946090083505L ^ var1 ^ -1726986308637136701L);
        }

        return var0.Cls_623();
    }

    private static int id_5030(Cls_349 var0) {
        int var1 = 780846781;
        var1 = Integer.rotateLeft(var1 * -1006559019, 19) ^ 1164397751;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 23);
        int var2 = var1 ^ -244899293;
        if ((var2 ^ var1) != -244899293) {
            int var10000 = (-538057570 ^ var1) - 1318726345;
        }

        return var0.Cls_623();
    }

    private static int id_11088(float var0, int var1, int var2) {
        int var3 = -1558134023;
        var3 = Integer.rotateLeft(var3 * 1680866697, 10) ^ -1744387311;
        var3 = Integer.rotateRight(var1 ^ var3, 17);
        int var4 = var3 ^ 1193281225;
        if ((var4 ^ var3) != 1193281225) {
            int var10000 = (-469711824 ^ var3) + 1303296245;
        }

        return class_3532.method_48781(var0, var1, var2);
    }

    private static boolean id_4090() {
        int var0 = Cls_578.id_9233(1235099369);
        int var1 = var0 ^ -186757746;
        if ((var1 ^ var0) != -186757746) {
            int var10000 = Integer.rotateRight(-1119857817 ^ var0, 10) - -282609484;
        }

        return Cls_834.id_0025();
    }

    private static boolean Cls_811(Cls_743 var0) {
        int var1 = -640561278;
        var1 = Integer.rotateLeft(var1 * -1442392433, 17) ^ 1102434543;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 24);
        int var2 = var1 ^ -1739990774;
        if ((var2 ^ var1) != -1739990774) {
            int var10000 = (1100486280 ^ var1) - 9210751;
        }

        return var0.id_0328();
    }

    private static int id_10426(float var0, float var1, float var2) {
        int var3 = -1159467937;
        var3 = Integer.rotateLeft(var3 * -1693039887, 6) ^ -1365347719;
        int var4 = var3 ^ -1177454818;
        if ((var4 ^ var3) != -1177454818) {
            int var10000 = (53648193 ^ var3) - -560736546;
        }

        return Color.HSBtoRGB(var0, var1, var2);
    }

    private static int id_11066(int var0, int var1) {
        int var2 = -1442920871;
        var2 = Integer.rotateLeft(var2 * -1786215195, 14) ^ -790538293;
        var2 = Integer.rotateRight(var1 ^ var2, 27);
        int var3 = var2 ^ -498753242;
        if ((var3 ^ var2) != -498753242) {
            int var10000 = (1270572927 ^ var2) + 490726986;
        }

        return Integer.rotateLeft(var0, var1);
    }
}
