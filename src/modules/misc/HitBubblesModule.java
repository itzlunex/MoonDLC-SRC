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
import java.util.Random;
import net.minecraft.class_10142;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_286;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_2960;
import net.minecraft.class_3532;
import net.minecraft.class_3966;
import net.minecraft.class_4184;
import net.minecraft.class_4587;
import net.minecraft.class_746;
import net.minecraft.class_7833;
import net.minecraft.class_293.class_5596;
import org.joml.Matrix4f;
import us.movy.moondlc.Moondlc;

@ModuleInfo(name = "Hit Bubbles", category = ModuleCategory.id_2775, desc = "Shows a configurable glass bubble at the point of impact")
public final class HitBubblesModule extends ModuleBase {
    private static class_2960 id_7282 = Moondlc.id("images/circle/glow_fat.png");
    private static final int id_10343 = 64;
    private static final int id_9276 = 64;
    private static final long id_10344 = 65L;
    private static Cls_206[] id_10345 = new Cls_206[0];
    private final Cls_575 id_9404 = new Cls_575(this, "Color Mode");
    private final Cls_743 id_10346 = new Cls_743(this.id_9404, "Client");
    private final Cls_743 id_5681 = new Cls_743(this.id_9404, "Rainbow");
    private final Cls_743 id_10347 = new Cls_743(this.id_9404, "Picker");
    private final Cls_743 id_7041 = new Cls_743(this.id_9404, "Double Picker");
    private final Cls_208 id_5056 = new Cls_208(this, "Primary Color", this::id_10348)
        .id_0303(
            new Cls_349(
                Float.intBitsToFloat(2022465457 + -902062001),
                Float.intBitsToFloat(Integer.reverse(245725754) ^ 522298736),
                Float.intBitsToFloat(-1567642979 ^ -532174179),
                Float.intBitsToFloat(Integer.rotateLeft(-124735362 ^ 110145784, 23))
            )
        );
    private final Cls_208 id_5970 = new Cls_208(this, "Secondar".concat("y Color"), this::id_1565)
        .id_0303(
            new Cls_349(
                Float.intBitsToFloat(Integer.reverse(-241489814) ^ 342153615),
                Float.intBitsToFloat(Integer.rotateLeft(1065622107 ^ 1065748955, 13)),
                Float.intBitsToFloat(Integer.rotateLeft(452651087 ^ 452715955, 14)),
                Float.intBitsToFloat(-249026224 + 1381422768)
            )
        );
    private final Cls_366 id_10349 = new Cls_366(this, "Opacity")
        .id_0154(Float.intBitsToFloat(-674974452 ^ -368543295))
        .id_0155(1.0F)
        .id_0156(Float.intBitsToFloat(-143519125 - -1171962466))
        .id_0157(1.0F);
    private final Cls_366 id_9901 = new Cls_366(this, "Life Time")
        .id_0154(Float.intBitsToFloat(Integer.rotateLeft(-231305303 ^ 213290937, 26)))
        .id_0155(Float.intBitsToFloat(Integer.reverse(-1684518846) ^ 128555481))
        .id_0156(Float.intBitsToFloat(Integer.rotateLeft(1042851269 ^ 1059161541, 6)))
        .id_0157(Float.intBitsToFloat(-1246548440 + -1888939560))
        .id_4266("ms");
    private final Cls_366 id_9056 = new Cls_366(this, "Spawn Du".concat("ration"))
        .id_0154(Float.intBitsToFloat(579504697 - -532510151))
        .id_0155(Float.intBitsToFloat(-1821311712 ^ -682918624))
        .id_0156(Float.intBitsToFloat(Integer.rotateLeft(-82742265 ^ -1995344873, 26)))
        .id_0157(Float.intBitsToFloat(354611763 + 777457101))
        .id_4266("ms");
    private final Cls_366 id_5511 = new Cls_366(this, "Shatter Duration")
        .id_0154(Float.intBitsToFloat(-993442348 ^ -2015410732))
        .id_0155(Float.intBitsToFloat(Integer.rotateLeft(664699705 ^ -73498340, 21)))
        .id_0156(Float.intBitsToFloat(1870563963 - 758549115))
        .id_0157(Float.intBitsToFloat(2127560492 - 984448812))
        .id_4266("ms");
    private final Cls_366 id_10350 = new Cls_366(this, "Size")
        .id_0154(Float.intBitsToFloat(Integer.rotateLeft(768548135 ^ 519854836, 19)))
        .id_0155(Float.intBitsToFloat(1006556682 + 69282294))
        .id_0156(Float.intBitsToFloat(Integer.reverse(-1375588970) ^ 1425575096))
        .id_0157(Float.intBitsToFloat(Integer.rotateLeft(-1079916119 ^ -1079914915, 19)));
    private final Cls_366 id_5302 = new Cls_366(this, "Surface".concat(" Offset"))
        .id_0154(0.0F)
        .id_0155(1.0F)
        .id_0156(Float.intBitsToFloat(-1206743420 - 2059780535))
        .id_0157(Float.intBitsToFloat(-2110340205 - 1136051091));
    private final Cls_366 id_9172 = new Cls_366(this, "Rotation Speed")
        .id_0154(0.0F)
        .id_0155(Float.intBitsToFloat(Integer.reverse(-736554724) ^ 2092734507))
        .id_0156(Float.intBitsToFloat(-1404495298 + -1789467198))
        .id_0157(Float.intBitsToFloat(-246264976 ^ -1298510992))
        .id_4266("deg/s");
    private final Cls_214 id_10351 = new Cls_214(this, "Glass Ani".concat("mation")).id_0305(true);
    private final Cls_366 Cls_726 = new Cls_366(this, "Glass Pieces", this::Cls_405)
        .id_0154(Float.intBitsToFloat(-11129349 + 1093259781))
        .id_0155(Float.intBitsToFloat(Integer.rotateLeft(-892511880 ^ -892503592, 17)))
        .id_0156(1.0F)
        .id_0157(Float.intBitsToFloat(-1055978652 ^ -2115040412));
    private final Cls_366 Cls_814 = new Cls_366(this, "Scatter Distance", this::id_10352)
        .id_0154(Float.intBitsToFloat(Integer.rotateLeft(1790784012 ^ -1502685504, 12)))
        .id_0155(2.0F)
        .id_0156(Float.intBitsToFloat(-710499541 + 1747331490))
        .id_0157(Float.intBitsToFloat(Integer.rotateLeft(-1844010354 ^ -193970904, 17)));
    private final Cls_214 Cls_386 = new Cls_214(this, "More E".concat("ffects")).id_0305(true);
    private final Cls_214 Cls_305 = new Cls_214(this, "Throug".concat("h Walls")).id_0305(false);
    private final List<Cls_345> id_9328 = new ArrayList<>();
    private final Random id_3372 = new Random(3401508749942386152L ^ 3401508749934554091L);
    private boolean id_6797;
    private long id_5579;
    private int id_10353;
    private final Cls_255<Cls_048> id_10354 = this::id_10355;
    private final Cls_255<Cls_657> id_8286 = this::id_10356;
    private static final int id_4599 = 118087811;
    private static final int id_10221 = -189636108;
    private static final int id_10357 = -383655932;
    private static final int id_10358 = 1282333382;
    private static final int tu75jztqu = -557477802;
    private static final int d4wseaxkb = 36111270;



    @Override
    public void nc() {
        int var3 = 0;
        int var1 = -2116156648;
        var1 = Integer.rotateLeft(var1 * -579937149, 6) ^ -973943970;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = Integer.reverse(Integer.reverse(Integer.reverse(var1 ^ 1519364708 ^ 1158458532)));

        while (true) {
            var3 = Integer.reverse(var2) ^ var1 ^ 1158458532;
            switch (var3 & 7) {
                case 0:
                    if (var3 == -463127896) {
                        int var71 = (Integer.rotateRight(1467877594 ^ var1, 13) + -1667190367) * 1467877595;

                        try {
                            var3 -= 4;
                            if ((-1383935945719845755L ^ var1 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var2 = Integer.reverse(var1 ^ 1519364708 ^ 1158458532) + 1957795150 - 1957795150;
                        } catch (UnsupportedOperationException var5) {
                            var2 = Integer.reverse(var1 ^ 1519364708 ^ 1158458532) ^ -1355051025 ^ -1355051025;
                        }

                        var3 += 2;
                        continue;
                    }
                    break;
                case 1:
                    if (var3 == -1704227623) {
                        int var68 = Integer.rotateLeft(797458277 ^ var1, 8) - -975352714;
                        var68 = (int)(-1352608930259997873L ^ var1 ^ -2323713259263723612L);
                        this.id_9328.clear();
                        this.id_6797 = false;
                        return;
                    }

                    if (var3 == -715331607) {
                        int var66 = Integer.rotateLeft(1692404576 ^ var1, 15) + 998178779;
                        var2 = (int)(Integer.reverse(var1 ^ 1422559201 ^ 1158458532) ^ -5625623455179350888L ^ -5625623455179350888L);
                        var66 = Integer.rotateRight(247131842 ^ var1, 4) + -855603015;

                        try {
                            var3 += 5;
                            if ((5204727450966350593L ^ var1 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var2 = Integer.reverse(var1 ^ 1519364708 ^ 1158458532) + 1487871119 - 1487871119;
                        } catch (ArithmeticException var6) {
                            var2 = (int)(Integer.reverse(var1 ^ 1519364708 ^ 1158458532) ^ 985776346339252898L ^ 985776346339252898L);
                        }

                        var3 -= 2;
                        continue;
                    }
                case 2:
                case 3:
                default:
                    break;
                case 4:
                    if (var3 > 577789044) {
                        if (var3 == 1519364708) {
                            int var53 = (Integer.rotateLeft(-1105055751 ^ var1, 10) + 176254562) * -1105055751;
                            var53 = (int)(8975816736831236943L ^ var1 ^ -74165245392104208L);
                            if (!Cls_834.id_0025()) {
                                try {
                                    var3++;
                                    var2 = (int)(Integer.reverse(var1 ^ -1704227623 ^ 1158458532) ^ 9051363789405798373L ^ 9051363789405798373L);
                                } catch (ArithmeticException var8) {
                                    var2 = Integer.reverse(var1 ^ -1704227623 ^ 1158458532) + -2082846695 - -2082846695;
                                }
                            } else {
                                var2 = Integer.reverse(var1 ^ -1498320156 ^ 1158458532) ^ -233483483 ^ -233483483;
                                var53 = (Integer.rotateRight(386222454 ^ var1, 5) - -838761339) * 386222455;
                                var2 = (int)(Integer.reverse(var1 ^ -1815359882 ^ 1158458532) ^ 5824167040489014448L ^ 5824167040489014448L);
                            }
                            continue;
                        }

                        if (var3 == 1697856484) {
                            int var51 = Integer.rotateLeft(1809596268 ^ var1, 16) - 336153935;
                            var2 = (int)(Integer.reverse(var1 ^ 1519364708 ^ 1158458532) ^ -1555483910808966236L ^ -1555483910808966236L);
                            var51 = (Integer.rotateLeft(317432732 ^ var1, 5) - 1323724575) * 317432733;
                            var3 += 2;
                            continue;
                        }

                        int var49 = Integer.rotateLeft(-2087737779 ^ var1, 3) - -222117234;
                        var49 = (int)(4700922863842290511L ^ var1 ^ -1328417741614796885L);
                    } else {
                        if (var3 == -772365860) {
                            int var61 = Integer.rotateLeft(-697703927 ^ var1, 13) + -80740782;
                            var61 = (int)(1502878687548468047L ^ var1 ^ 7284716545731298407L);
                            var2 = (int)(Integer.reverse(var1 ^ -892445365 ^ 1158458532) ^ -6056245094619938131L ^ -6056245094619938131L);
                            var61 = Integer.rotateLeft(1069862925 ^ var1, 10) - -1120743218;
                            var61 = (int)(-182819989570131121L ^ var1 ^ 76705342124742461L);
                            var61 = (int)(-5131076035711956175L ^ var1 ^ 9115042717838400580L);
                            var2 = Integer.reverse(var1 ^ 1519364708 ^ 1158458532) ^ -773322843 ^ -773322843;
                            var3++;
                            continue;
                        }

                        if (var3 == 577789044) {
                            int var57 = (Integer.rotateLeft(-1128513136 ^ var1, 10) + -550924373) * -1128513135;
                            var2 = (int)(Integer.reverse(var1 ^ 206762589 ^ 1158458532) ^ 4329032595673193778L ^ 4329032595673193778L);
                            var57 = Integer.rotateLeft(1685782689 ^ var1, 15) + 792900282;
                            var57 = (int)(-6428415007388275889L ^ var1 ^ -6897118680858435518L);
                            var2 = Integer.reverse(var1 ^ 1519364708 ^ 1158458532) + 555618629 - 555618629;
                            var57 = (Integer.rotateRight(-1337713762 ^ var1, 9) - 1553790813) * -1337713761;
                            var3 += 2;
                            continue;
                        }

                        int var56 = Integer.rotateLeft(-418863808 ^ var1, 15) + -26631685;
                    }
                    break;
                case 5:
                    if (var3 == 996586677) {
                        int var46 = Integer.rotateLeft(-1029968896 ^ var1, 11) + -1791020229;
                        var46 = (int)(3792679896567823863L ^ var1 ^ 7060016743100040341L);
                        var2 = Integer.reverse(var1 ^ 958698483 ^ 1158458532) + -887105848 - -887105848;
                        var46 = (int)(1248666479235938921L ^ var1 ^ -5590955997067374727L);
                        var2 = Integer.reverse(Integer.reverse(Integer.reverse(var1 ^ 1519364708 ^ 1158458532)));
                        var3 += 5;
                        continue;
                    }

                    if (var3 == -774118499) {
                        int var44 = (Integer.rotateRight(-1616107366 ^ var1, 6) + 1513523681) * -1616107365;
                        var2 = Integer.reverse(var1 ^ 1545040609 ^ 1158458532);
                        var44 = Integer.rotateLeft(-1179447060 ^ var1, 10) - -2129876017;

                        try {
                            if ((-7785227020205289259L ^ var1 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var2 = Integer.reverse(var1 ^ 1519364708 ^ 1158458532);
                        } catch (IllegalStateException var4) {
                            var2 = Integer.reverse(var1 ^ 1519364708 ^ 1158458532) ^ -1628438517 ^ -1628438517;
                        }

                        var3 += 5;
                        continue;
                    }

                    int var43 = Integer.rotateRight(-1799912657 ^ var1, 5) - 110526956;
                    break;
                case 6:
                    if (var3 == -2012408770) {
                        int var39 = Integer.rotateLeft(-1001692887 ^ var1, 11) + -914463950;
                        var39 = (int)(502660518903081807L ^ var1 ^ 7158615756164931618L);
                        var2 = Integer.reverse(Integer.reverse(Integer.reverse(var1 ^ 1519364708 ^ 1158458532)));
                        var39 = Integer.rotateLeft(-843402911 ^ var1, 12) + -302441990;
                        var39 = (int)(1083150191048321871L ^ var1 ^ -4339074092511939647L);
                        var3 += 5;
                        continue;
                    }

                    if (var3 == -1815359882) {
                        int var38 = Integer.rotateLeft(1325919080 ^ var1, 12) + -1772937005;
                        throw null;
                    }

                    if (var3 == 1847920286) {
                        int var35 = Integer.rotateLeft(-1100223679 ^ var1, 10) + 326048794;
                        var35 = (int)(8996298130195802959L ^ var1 ^ 8613278435805582435L);
                        var2 = Integer.reverse(var1 ^ -371156314 ^ 1158458532) + 1847988840 - 1847988840;
                        var35 = (Integer.rotateRight(-1158160013 ^ var1, 10) + -1469977560) * -1158160013;

                        try {
                            var3 -= 2;
                            if ((-4867887631180578135L ^ var1 | 1L) == 0L) {
                                throw new IllegalArgumentException();
                            }

                            var2 = Integer.reverse(var1 ^ 1519364708 ^ 1158458532) + -906741652 - -906741652;
                        } catch (IllegalArgumentException var7) {
                            var2 = Integer.reverse(var1 ^ 1519364708 ^ 1158458532) + 553193377 - 553193377;
                        }
                        continue;
                    }
                    break;
                case 7:
                    if (var3 == 24470015) {
                        int var10000 = (Integer.rotateRight(105960022 ^ var1, 3) - -936962139) * 105960023;
                        var2 = Integer.reverse(var1 ^ 1799667872 ^ 1158458532) + 864011196 - 864011196;
                        var10000 = Integer.rotateLeft(2055608077 ^ var1, 18) - -627414578;
                        var10000 = (int)(-5173306455464023217L ^ var1 ^ -8137860378199007816L);
                        var2 = Integer.reverse(Integer.reverse(Integer.reverse(var1 ^ 40917914 ^ 1158458532)));
                        var10000 = (Integer.rotateRight(-1185209186 ^ var1, 10) - 1986465373) * -1185209185;
                        var2 = Integer.reverse(var1 ^ 1519364708 ^ 1158458532) + 80753294 - 80753294;
                        var3 -= 3;
                        continue;
                    }
            }

            int var70 = (Integer.rotateRight(-1102911562 ^ var1, 10) - 242724421) * -1102911561;
            var2 = (int)(Integer.reverse(var1 ^ 1519364708 ^ 1158458532) ^ -4748559339245935256L ^ -4748559339245935256L);
        }
    }

    private static float id_4446(float var0) {
        try {
            int var2 = 1262283737;
            var2 = Integer.rotateLeft(var2 * -587717325, 9) ^ -2056376357;
            var2 = Float.floatToIntBits(var0) ^ var2;
            int var3 = var2 ^ -494318123;
            if ((var3 ^ var2) != -494318123) {
                int var10000 = (-1447713268 ^ var2) - 2071620405;
            }

            if ((878 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var4) {
            throw null;
        }

        var0 = class_3532.method_15363(var0, 0.0F, 1.0F);
        float var1 = 1.0F - var0;
        return 1.0F - var1 * var1 * var1;
    }

    private void id_5125(class_4587 var1, Cls_345 var2, float var3, float var4) {
        RenderSystem.setShader(class_10142.field_53876);
        Matrix4f var5 = var1.method_23760().method_23761();
        class_287 var6 = class_289.method_1348().method_60827(class_5596.field_29344, class_290.field_1576);

        for (Cls_346 var8 : var2.id_6132) {
            float var9 = var8.id_6136(this.id_5579);
            float var10 = (float)Math.toRadians((var8.id_6133 + var8.id_3944 * var9) % 360.0F);
            float var11 = class_3532.method_16439(id_4446(var9), var3 * 0.65F, var3 * 1.35F);
            float var12 = (float)Math.sin(var10) * var11;
            float var13 = (float)(-Math.cos(var10)) * var11;
            float var14 = var9 * var8.id_6134 * var3 * 0.18F;
            float var15 = (1.0F - var9) * (1.0F - var9) * var4;
            int var16 = id_10359(this.id_8489(Math.round((float)Math.toDegrees(var10)), var15), var9 * 0.5F);
            var6.method_22918(var5, var12, var13, -var14).method_39415(var16);
            var6.method_22918(var5, var12, var13, var14).method_39415(var16);
        }

        class_286.method_43433(var6.method_60800());
        RenderSystem.setShader(class_10142.field_53880);
    }

    private static float id_10360(float var0) {
        int var1 = -686911351;
        var1 = Integer.rotateLeft(var1 * 1337849609, 12) ^ -1209068096;
        int var2 = var1 ^ 2145296683;
        if ((var2 ^ var1) != 2145296683) {
            int var10000 = (-1462750814 ^ var1) + -1001924117;
        }

        return (float)Math.sin(
            class_3532.method_15363(var0, 0.0F, 1.0F)
                * Double.longBitsToDouble(3937146232833990758L ^ 8550836340106874238L)
                * Double.longBitsToDouble(5428829581066546691L ^ 8410212534385815043L)
        );
    }

    private static class_243 id_3445(float var0, float var1) {
        int var5 = -1086594244;
        var5 = Integer.rotateLeft(var5 * -1493634005, 9) ^ 282950678;
        var5 = Float.floatToIntBits(var0) ^ var5;
        var5 = Integer.rotateLeft(Float.floatToIntBits(var1) ^ var5, 12);
        int var6 = var5 ^ -400262854;
        if ((var6 ^ var5) != -400262854) {
            int var10000 = (1461688838 ^ var5) + -86232348;
        }

        float var2 = var1 * Float.intBitsToFloat(-1837155253 + -1441808918);
        float var3 = -var0 * Float.intBitsToFloat(Integer.reverse(-1823139384) ^ 789991676);
        float var4 = class_3532.method_15362(var2);
        return new class_243(id_10361(var3) * var4, -class_3532.method_15374(var2), class_3532.method_15362(var3) * var4);
    }

    private static int Cls_518(int var0) {
        int var1 = -1942119781;
        var1 = Integer.rotateLeft(var1 * -2039873255, 12) ^ 602814591;
        int var2 = var1 ^ 820630885;
        if ((var2 ^ var1) != 820630885) {
            int var10000 = (-1126936578 ^ var1) - 1455215821;
        }

        return Integer.reverse(var0);
    }

    private void id_4683(class_4587 var1, Cls_345 var2, class_4184 var3, class_243 var4) {
        float var5 = var2.Cls_329(this.id_5579);
        float var6 = class_3532.method_15363(var5 / var2.id_6128, 0.0F, 1.0F);
        float var7 = id_10360(var6);
        float var8 = class_3532.method_15363((var5 - var2.id_1601()) / var2.id_2195, 0.0F, 1.0F);
        boolean var9 = var2.Cls_429 && var8 > 0.0F;
        float var10 = var9 ? 0.0F : var7 * (1.0F - id_4446(var8));
        float var11 = var2.Cls_521 * 0.5F;
        var1.method_22903();
        var1.method_22904(var2.id_6127.field_1352 - var4.field_1352, var2.id_6127.field_1351 - var4.field_1351, var2.id_6127.field_1350 - var4.field_1350);
        var1.method_22907(class_7833.field_40716.rotationDegrees(-var3.method_19330()));
        var1.method_22907(class_7833.field_40714.rotationDegrees(var3.method_19329()));
        float var12 = Math.min(var5, var2.id_1601());
        var1.method_22907(class_7833.field_40718.rotationDegrees(-var12 * var2.id_1933 / 1000.0F));
        Matrix4f var13 = var1.method_23760().method_23761();
        if (var10 > 0.001F) {
            float var14 = var11 * var7;
            this.id_10362(var13, var14, var10);
        }

        if (var2.Cls_429 && var8 > 0.0F) {
            this.id_3577(var13, var2, var11, var8);
        }

        if (!var2.id_6132.isEmpty()) {
            this.id_5125(var1, var2, var11, Math.max(var10, 1.0F - var8));
        }

        var1.method_22909();
    }

    private static boolean id_10000(Cls_743 var0) {
        int var1 = -1815813976;
        var1 = Integer.rotateLeft(var1 * 2012437589, 23) ^ 896262124;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 212240966;
        if ((var2 ^ var1) != 212240966) {
            int var10000 = (-1620940050 ^ var1) - -1416281458;
        }

        return var0.id_0328();
    }

    private static CallSite id_1319(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 1662798382;
            var15 = Integer.rotateLeft(var15 * 1601655121, 16) ^ 2098188417;
            var15 = (var2 != null ? System.identityHashCode(var2) : 0) ^ var15;
            var15 = Integer.rotateLeft(var4 ^ var15, 3);
            int var16 = var15 ^ -888562898;
            if ((var16 ^ var15) != -888562898) {
                int var10000 = (-1474965248 ^ var15) - -610129010;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.reverse((var4 ^ id_10357 ^ var1.hashCode() ^ var5 + id_10358 + var8 * -618615033) + id_10357) ^ id_10358);
            }

            String[] var9 = id_10363(new String(var7));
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

    private boolean id_10348() {
        int var1 = Cls_458.id_7899(2088933791);
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 23);
        int var2 = var1 ^ -497916210;
        if ((var2 ^ var1) != -497916210) {
            int var10000 = (Integer.rotateLeft(-1630470319 ^ var1, 6) + 1068272138) * -1630470319;
            var10000 = (int)(6656972724173597519L ^ var1 ^ 6892903378150036757L);
        }

        return !this.id_10347.id_0328() && !this.id_7041.id_0328();
    }

    private boolean id_10352() {
        int var1 = -2140426964;
        var1 = Integer.rotateLeft(var1 * -984363135, 9) ^ -258133552;
        int var2 = var1 ^ -1020874307;
        if ((var2 ^ var1) != -1020874307) {
            int var10000 = (1129127057 ^ var1) - 940838635;
        }

        int var4 = !this.id_10351.id_0179() ? 1 : 0;
        if (Cls_834.id_0661() == 0) {
            var4 ^= 60127;
        }

        return var4 != 0;
    }

    private void id_10356(Cls_657 var1) {
        if (!this.id_9328.isEmpty() && mc.field_1724 != null && mc.field_1687 != null) {
            this.id_5579 = System.currentTimeMillis();
            Iterator var2 = this.id_9328.iterator();

            while (var2.hasNext()) {
                Cls_345 var3 = (Cls_345)var2.next();
                if (var3.Cls_329(this.id_5579) >= var3.id_1471) {
                    var2.remove();
                } else {
                    var3.id_6132.removeIf(this::id_10364);
                    if (this.Cls_386.id_0179() && var3.Cls_329(this.id_5579) < var3.id_1601()) {
                        this.id_10365(var3);
                    }
                }
            }

            if (!this.id_9328.isEmpty()) {
                this.id_10353 = Cls_312.AutoToolModule().Cls_623();
                RenderSystem.enableBlend();
                RenderSystem.blendFunc(class_4535.SRC_ALPHA, class_4534.ONE);
                if (this.Cls_305.id_0179()) {
                    RenderSystem.disableDepthTest();
                } else {
                    RenderSystem.enableDepthTest();
                }

                RenderSystem.depthMask(false);
                RenderSystem.disableCull();
                RenderSystem.setShader(class_10142.field_53880);
                RenderSystem.setShaderTexture(0, id_7282);
                RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);

                try {
                    class_4184 var12 = mc.field_1773.method_19418();
                    class_243 var4 = var12.method_19326();

                    for (Cls_345 var6 : this.id_9328) {
                        this.id_4683(var1.id_0335(), var6, var12, var4);
                    }

                    this.id_6797 = false;
                } catch (RuntimeException var10) {
                    if (!this.id_6797) {
                        Moondlc.id_0872.error("Failed to render Hit Bubbles", var10);
                        this.id_6797 = true;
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

    private void id_10355(Cls_048 var1) {
        try {
            int var10 = 1226950316;
            var10 = Integer.rotateLeft(var10 * -822281221, 22) ^ -486482611;
            var10 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var10, 8);
            int var11 = var10 ^ -1043845834;
            if ((var11 ^ var10) != -1043845834) {
                int var10000 = (-1997935718 ^ var10) - -592620997;
            }

            if ((290 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var12) {
            throw null;
        }

        if (var1.id_0453() instanceof class_1309 var2 && var2.method_5805() && mc.field_1724 != null) {
            if (this.id_9328.size() >= Integer.rotateLeft(909479774 ^ 641044318, 10)) {
                this.id_9328.removeFirst();
            }

            class_243 var13 = this.id_7506(var2);
            float var4 = this.id_9901.id_0175();
            float var5 = Math.min(
                this.id_9056.id_0175(), Math.max(Float.intBitsToFloat(-653210519 ^ -1688679319), var4 - Float.intBitsToFloat(-739557605 - -1859961061))
            );
            float var6 = Math.min(this.id_5511.id_0175(), Math.max(Float.intBitsToFloat(-392577600 + 1504592448), var4 - var5));
            boolean var7 = this.id_10351.id_0179();
            int var8 = class_3532.method_15340(Math.round(this.Cls_726.id_0175()), 4, -1423255643 + 1423255655);
            Cls_206[] var9 = var7 ? this.id_9396(var8) : id_10345;
            this.id_9328.add(new Cls_345(var13, var4, var5, var6, this.id_10350.id_0175(), this.id_9172.id_0175(), var7, var9, this.Cls_814.id_0175(), System.currentTimeMillis()));
        }
    }

    private class_243 id_7506(class_1309 var1) {
        int var8 = 1510616517;
        var8 = Integer.rotateLeft(var8 * -1132197419, 16) ^ 429346170;
        var8 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var8, 21);
        int var9 = var8 ^ -205214788;
        if ((var9 ^ var8) != -205214788) {
            int var10000 = (-1446082951 ^ var8) - -2121914036;
        }

        class_243 var2 = null;
        if (mc.field_1765 instanceof class_3966 var3 && id_10366(var3) == var1) {
            var2 = id_10367(var3);
        }

        class_238 var10 = id_10368(var1).method_1014(var1.method_5871() + Double.longBitsToDouble(1107249556735271811L ^ 3515560318409652216L));
        if (var2 == null) {
            class_243 var11 = mc.field_1724.method_33571();
            class_243 var5 = id_5268(this);
            double var6 = Math.max(id_5212(7587307007499952639L ^ 2973369189258879487L), var11.method_1022(var10.method_1005()) + 1.0);
            var2 = (class_243)var10.method_992(var11, var11.method_1019(var5.method_1021(var6))).orElse(null);
            if (var2 == null) {
                var2 = var10.method_992(var11, var10.method_1005()).orElse(var10.method_1005());
            }
        }

        class_243 var12 = var2.method_1020(var10.method_1005());
        if (var12.method_1027() < id_10369(-1954785365360521650L ^ -2706676679489084477L)) {
            var12 = id_10370(mc.field_1724).method_1020(id_10371(var10));
        }

        if (id_7193(var12) < Double.longBitsToDouble(-6254978538398453160L ^ -7529705355775533099L)) {
            var12 = new class_243(0.0, 0.0, 1.0);
        } else {
            var12 = var12.method_1029();
        }

        return id_10372(var2, id_10373(var12, Cls_137(this.id_5302)));
    }

    private boolean id_10364(Cls_346 var1) {
        return var1.id_6136(this.id_5579) >= 1.0F;
    }

    private class_243 id_8595() {
        Cls_802 var1 = Moondlc.getInstance().getRotationHandler();
        if (var1 != null && !var1.id_0504()) {
            Cls_772 var2 = var1.id_0505();
            return id_3445(var2.id_0036(), var2.id_0029());
        } else {
            return mc.field_1724.method_5828(1.0F);
        }
    }

    private void id_10365(Cls_345 var1) {
        float var2 = 0.0F;
        int var5 = 0;
        int var3 = 2102009768;
        var3 = Integer.rotateLeft(var3 * -1743596417, 13) ^ 1619226892;
        var3 = System.identityHashCode(this) ^ var3;
        int var4 = 1077344627 + var3 ^ -1886182044 ^ -1886182044;

        while (true) {
            var5 = var4 - var3;
            if (var5 > 945563135) {
                if (var5 > 1374044239) {
                    if (var5 > 1851762949) {
                        if (var5 == 1965860386) {
                            int var43 = (Integer.rotateLeft(1305316569 ^ var3, 12) + 1883352450) * 1305316569;
                            var43 = (int)(-8106722440927450289L ^ var3 ^ -5136211226556583121L);

                            try {
                                var5 += 5;
                                if ((1575838917865653241L ^ var3 | 1L) == 0L) {
                                    throw new ArithmeticException();
                                }

                                var4 = Integer.reverse(Integer.reverse(1077344627 + var3));
                            } catch (ArithmeticException var8) {
                                var4 = 1077344627 + var3 + 1504519347 - 1504519347;
                            }
                            continue;
                        }

                        if (var5 == 2093846425) {
                            int var37 = (Integer.rotateLeft(1121536825 ^ var3, 11) + 481147682) * 1121536825;
                            var37 = (int)(-9193002408335840433L ^ var3 ^ 3997088817750781190L);
                            var4 = 917729285 + var3 ^ -1157862661 ^ -1157862661;
                            var37 = Integer.rotateLeft(170711041 ^ var3, 4) + 1070319450;
                            var37 = (int)(-3990622219065300145L ^ var3 ^ 1227375046917897453L);
                            var4 = Integer.reverse(Integer.reverse(-604614447 + var3));
                            var37 = Integer.rotateLeft(1987127177 ^ var3, 17) + 1544644818;
                            var37 = (int)(-5421338119568561329L ^ var3 ^ -1290137144782175146L);
                            var4 = (int)(1077344627 + var3 ^ 754078739800620070L ^ 754078739800620070L);
                            continue;
                        }

                        int var10000 = (Integer.rotateLeft(-892916876 ^ var3, 12) - -1837374905) * -892916875;
                    } else {
                        if (var5 == 1591015301) {
                            int var48 = Integer.rotateLeft(1904083048 ^ var3, 17) + -1029723181;
                            return;
                        }

                        if (var5 == 1851762949) {
                            int var45 = Integer.rotateRight(1805753034 ^ var3, 16) + 217013681;
                            var4 = (int)(1817035217 + var3 ^ 2308641569128103901L ^ 2308641569128103901L);
                            var45 = (Integer.rotateLeft(-557840807 ^ var3, 14) + -39951358) * -557840807;
                            var45 = (int)(2049885928525458255L ^ var3 ^ -5928844760973732556L);
                            var4 = 1077344627 + var3;
                            var5 -= 3;
                            continue;
                        }
                    }
                } else {
                    if (var5 == 1077344627) {
                        int var53 = (Integer.rotateLeft(91790813 ^ var3, 3) - -1376207618) * 91790813;
                        var53 = (int)(-4050367877032383665L ^ var3 ^ -7300190847508143547L);
                        if (this.id_5579 >= var1.id_1957) {
                            var4 = 945563135 + var3 + 1907570255 - 1907570255;
                            var53 = (Integer.rotateRight(-1161412585 ^ var3, 10) - -1570807292) * -1161412585;
                        } else {
                            try {
                                var5 -= 3;
                                if ((1639749041974990265L ^ var3 | 1L) == 0L) {
                                    throw new IllegalStateException();
                                }

                                var4 = Integer.reverse(Integer.reverse(1591015301 + var3));
                            } catch (IllegalStateException var10) {
                                var4 = Integer.reverse(Integer.reverse(1591015301 + var3));
                            }

                            var5 -= 5;
                        }
                        continue;
                    }

                    if (var5 == 1314819395) {
                        int var51 = (Integer.rotateLeft(1145286489 ^ var3, 11) + 1217387266) * 1145286489;
                        var51 = (int)(-8723189473563317425L ^ var3 ^ -20122049863704525L);
                        var2 = var1.id_2195
                            * (
                                Float.intBitsToFloat(2003030244 + -947743358)
                                    + this.id_3372.nextFloat() * Float.intBitsToFloat(Integer.reverse(1224579808) ^ 968874356)
                            );
                        var1.id_6132
                            .add(
                                new Cls_346(
                                    id_10374(this.id_3372) * id_7535(1755237658 + -619367706),
                                    Float.intBitsToFloat(102444144 ^ -991220624)
                                        + this.id_3372.nextFloat() * Float.intBitsToFloat(Integer.rotateLeft(-1740924360 ^ -1740956456, 15)),
                                    Float.intBitsToFloat(Integer.reverse(722116729) ^ -1593487148) + this.id_3372.nextFloat(),
                                    var2,
                                    var1.id_1957
                                )
                            );
                        var1.id_1957 += 7233716379538524875L ^ 7233716379538524810L;

                        try {
                            var5 += 3;
                            if ((-1669607611201298445L ^ var3 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var4 = 1077344627 + var3 + -1796807041 - -1796807041;
                        } catch (ArithmeticException var9) {
                            var4 = (int)(1077344627 + var3 ^ 8822876668440015597L ^ 8822876668440015597L);
                        }

                        var5--;
                        continue;
                    }

                    int var49 = (Integer.rotateLeft(-209564104 ^ var3, 17) + -2128275453) * -209564103;
                    if (var5 == 1374044239) {
                        var49 = (Integer.rotateLeft(1360546588 ^ var3, 13) - -699484257) * 1360546589;
                        var4 = (int)(1077344627 + var3 ^ -7369349574530558310L ^ -7369349574530558310L);
                        var5 -= 4;
                        continue;
                    }
                }
            } else if (var5 > -984541023) {
                if (var5 > -924398537) {
                    if (var5 == -138801650) {
                        int var59 = (Integer.rotateLeft(-352170988 ^ var3, 16) - 2040845735) * -352170987;
                        var4 = -398352437 + var3 ^ 1755809189 ^ 1755809189;
                        var59 = (Integer.rotateRight(1861911578 ^ var3, 16) + 1957928545) * 1861911579;

                        try {
                            if ((8100499512384272667L ^ var3 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var4 = Integer.reverse(Integer.reverse(1077344627 + var3));
                        } catch (NoSuchElementException var7) {
                            var4 = 1077344627 + var3 + 1449753116 - 1449753116;
                        }

                        var5 += 3;
                        continue;
                    }

                    if (var5 == 945563135) {
                        int var56 = Integer.rotateRight(-1301830461 ^ var3, 9) + -1628794152;
                        if (var1.id_6132.size() < 1274874697 - 1274874633) {
                            var56 = (int)(7450426541968846019L ^ var3 ^ -8386183198322629861L);
                            var4 = Integer.reverse(Integer.reverse(256511640 + var3));
                            var56 = (int)(1846435331181695524L ^ var3 ^ 5421756786660056814L);
                            var4 = 1314819395 + var3;
                            var5 += 3;
                        } else {
                            var4 = (int)(1591015301 + var3 ^ 7510046997613354175L ^ 7510046997613354175L);
                            var5 += 4;
                        }
                        continue;
                    }
                } else {
                    if (var5 == -978566729) {
                        int var64 = Integer.rotateLeft(-1441941907 ^ var3, 8) - -1677281682;
                        var64 = (int)(7547778233040956239L ^ var3 ^ -3616246352318989137L);
                        var4 = -2131358744 + var3 + -540920999 - -540920999;
                        var64 = (Integer.rotateLeft(2110061116 ^ var3, 18) - 1060629631) * 2110061117;
                        var4 = 1077344627 + var3;
                        var5 += 5;
                        continue;
                    }

                    if (var5 == -924398537) {
                        int var63 = (Integer.rotateLeft(84016572 ^ var3, 3) - -1617209089) * 84016573;
                        var4 = (int)(1077344627 + var3 ^ 7274918873906946487L ^ 7274918873906946487L);
                        var5++;
                        continue;
                    }

                    int var61 = (Integer.rotateLeft(-418344195 ^ var3, 15) - -10523682) * -418344195;
                    var61 = (int)(2711796721630112591L ^ var3 ^ -8867443517832960363L);
                }
            } else {
                if (var5 == -1664714839) {
                    int var75 = (Integer.rotateRight(-2027459438 ^ var3, 3) + 1646511337) * -2027459437;
                    var4 = 1713569887 + var3 ^ 652323523 ^ 652323523;
                    var75 = Integer.rotateLeft(-897892307 ^ var3, 12) - -1991613266;
                    var75 = (int)(633298975777418063L ^ var3 ^ 2400562749848009794L);

                    try {
                        if ((-6620063119265166025L ^ var3 | 1L) == 0L) {
                            throw new IllegalArgumentException();
                        }

                        var4 = (int)(1077344627 + var3 ^ 1628267104208416805L ^ 1628267104208416805L);
                    } catch (IllegalArgumentException var6) {
                        var4 = Integer.reverse(Integer.reverse(1077344627 + var3));
                    }
                    continue;
                }

                if (var5 == -1367829537) {
                    int var71 = (Integer.rotateRight(1065748574 ^ var3, 10) - -1248288099) * 1065748575;
                    var4 = (int)(-1542667171 + var3 ^ 1684007057522696568L ^ 1684007057522696568L);
                    var71 = (Integer.rotateRight(1737241338 ^ var3, 15) + -1906848895) * 1737241339;
                    var4 = (int)(504059285 + var3 ^ -8826290733094090049L ^ -8826290733094090049L);
                    var71 = Integer.rotateLeft(-1018758007 ^ var3, 11) + -1443482670;
                    var71 = (int)(140828422071184207L ^ var3 ^ 6347967823238245945L);
                    var4 = Integer.reverse(Integer.reverse(1077344627 + var3));
                    var5 += 3;
                    continue;
                }

                if (var5 == -984541023) {
                    int var68 = (Integer.rotateRight(1966420479 ^ var3, 17) - 902737180) * 1966420479;
                    var4 = -843989930 + var3;
                    var68 = Integer.rotateRight(1669326799 ^ var3, 15) - 282767692;
                    var68 = (int)(6714409821077047348L ^ var3 ^ 4404529033745733517L);
                    var4 = 1077344627 + var3 + -395479943 - -395479943;
                    var5 += 5;
                    continue;
                }
            }

            int var67 = (Integer.rotateRight(-217265609 ^ var3, 17) - 1927945188) * -217265609;
            var4 = Integer.reverse(Integer.reverse(1077344627 + var3));
        }
    }

    private void id_10362(Matrix4f var1, float var2, float var3) {
        RenderSystem.setShader(class_10142.field_53880);
        RenderSystem.setShaderTexture(0, id_7282);
        class_287 var4 = class_289.method_1348().method_60827(class_5596.field_27382, class_290.field_1575);
        var4.method_22918(var1, -var2, var2, 0.0F).method_22913(0.0F, 1.0F).method_39415(this.id_8489(0, var3));
        var4.method_22918(var1, var2, var2, 0.0F).method_22913(1.0F, 1.0F).method_39415(this.id_8489(90, var3));
        var4.method_22918(var1, var2, -var2, 0.0F).method_22913(1.0F, 0.0F).method_39415(this.id_8489(180, var3));
        var4.method_22918(var1, -var2, -var2, 0.0F).method_22913(0.0F, 0.0F).method_39415(this.id_8489(270, var3));
        class_286.method_43433(var4.method_60800());
    }

    private void id_3577(Matrix4f var1, Cls_345 var2, float var3, float var4) {
        float var5 = id_4446(var4);
        float var6 = (float)Math.pow(1.0F - var4, 1.35);
        if (!(var6 <= 0.001F)) {
            RenderSystem.setShader(class_10142.field_53880);
            RenderSystem.setShaderTexture(0, id_7282);
            class_287 var7 = class_289.method_1348().method_60827(class_5596.field_27379, class_290.field_1575);
            float var8 = class_3532.method_15374(var4 * 3.1415927F);

            for (int var9 = 0; var9 < var2.id_6129.length; var9++) {
                Cls_206 var10 = var2.id_6129[var9];
                float var11 = var2.id_6130 * var10.id_4139 * var5;
                float var12 = var10.id_4138 * var11;
                float var13 = var10.id_0633 * var11 - var2.id_6130 * 0.38F * var5 * var5;
                float var14 = var10.id_4140 * var2.id_6130 * var8;
                int var15 = this.id_8489(var9 * 43, var6);
                id_10375(var7, var1, var10.id_4135, var10.id_4136, var3, var12, var13, var14, var15);
                id_10375(var7, var1, var10.Cls_011, var10.Cls_283, var3, var12, var13, var14, var15);
                id_10375(var7, var1, var10.id_4137, var10.id_3473, var3, var12, var13, var14, var15);
                id_10375(var7, var1, var10.id_4135, var10.id_4136, var3, var12, var13, var14, var15);
                id_10375(var7, var1, var10.id_4137, var10.id_3473, var3, var12, var13, var14, var15);
                id_10375(var7, var1, var10.id_0839, var10.id_1536, var3, var12, var13, var14, var15);
            }

            class_286.method_43433(var7.method_60800());
        }
    }

    private int id_8489(int var1, float var2) {
        int var3 = 0;
        float var4 = 0.0F;
        int var5 = 0;
        int var6 = 0;
        int var9 = 0;
        int var7 = 1403797878;
        var7 = Integer.rotateLeft(var7 * 309773585, 26) ^ 1756260343;
        var7 = Integer.rotateRight(System.identityHashCode(this) ^ var7, 15);
        int var8 = (int)(Integer.rotateLeft(var7 ^ -1889423273, 8) ^ 2351013958506530383L ^ 2351013958506530383L);

        while (true) {
            var9 = Integer.rotateRight(var8, 8) ^ var7;
            if (var9 == 567660515) {
                return var6;
            }

            if (var9 != 1862693948) {
                int var10000 = (Integer.rotateRight(458986203 ^ var7, 6) + 1416914880) * 458986203;
                if (var9 != -1889423273) {
                    if (var9 != -262915662) {
                        switch (var9) {
                            case -1739038657:
                                var10000 = (Integer.rotateRight(-1002776837 ^ var7, 11) + -948066400) * -1002776837;
                                var8 = Integer.rotateLeft(var7 ^ 28751700, 8) + 577751333 - 577751333;
                                var10000 = Integer.rotateRight(527372366 ^ var7, 6) - -758081363;
                                var10000 = (int)(4439667246583315909L ^ var7 ^ 5106395478466877160L);
                                var8 = Integer.rotateLeft(var7 ^ -2135100940, 8) ^ -1135750975 ^ -1135750975;
                                var10000 = (int)(-8703939747597457322L ^ var7 ^ 3793351031074235323L);
                                var8 = Integer.rotateLeft(var7 ^ -1889423273, 8) ^ -745056408 ^ -745056408;
                                var9 += 4;
                                break;
                            case -1621938606:
                                var10000 = (Integer.rotateLeft(1805276177 ^ var7, 16) + 202231114) * 1805276177;
                                var10000 = (int)(-6257476614677533873L ^ var7 ^ 659921493869264768L);
                                if (id_10000(this.id_7041)) {
                                    try {
                                        if ((1470403757176291499L ^ var7 | 1L) == 0L) {
                                            throw new UnsupportedOperationException();
                                        }

                                        var8 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var7 ^ 1113063860, 8)));
                                    } catch (UnsupportedOperationException var20) {
                                        var8 = Integer.rotateLeft(var7 ^ 1113063860, 8) + -2083978589 - -2083978589;
                                    }
                                } else {
                                    try {
                                        var9 += 2;
                                        var8 = Integer.rotateLeft(var7 ^ -273507741, 8) ^ 191429472 ^ 191429472;
                                    } catch (ArithmeticException var19) {
                                        var8 = Integer.rotateLeft(var7 ^ -273507741, 8);
                                    }
                                }
                                break;
                            case -1449891150:
                                var10000 = (Integer.rotateLeft(-1489503599 ^ var7, 7) + 1143273162) * -1489503599;
                                var10000 = (int)(7315346268112612175L ^ var7 ^ 6064241046713886427L);

                                try {
                                    var9 -= 5;
                                    if ((-1623690824132358097L ^ var7 | 1L) == 0L) {
                                        throw new IllegalStateException();
                                    }

                                    var8 = Integer.rotateLeft(var7 ^ -1889423273, 8) + -881917402 - -881917402;
                                } catch (IllegalStateException var11) {
                                    var8 = Integer.rotateLeft(var7 ^ -1889423273, 8) ^ -1012556672 ^ -1012556672;
                                }
                                break;
                            case -1440237190:
                                var10000 = (Integer.rotateLeft(232072752 ^ var7, 4) + -1322434805) * 232072753;
                                var8 = Integer.rotateLeft(var7 ^ 405713927, 8);
                                var10000 = Integer.rotateRight(148980270 ^ var7, 4) - 396665549;

                                try {
                                    var9++;
                                    var8 = Integer.rotateLeft(var7 ^ -1889423273, 8) ^ 554229257 ^ 554229257;
                                } catch (ArithmeticException var12) {
                                    var8 = Integer.rotateLeft(var7 ^ -1889423273, 8) ^ -380224445 ^ -380224445;
                                }

                                var9 += 5;
                                break;
                            case -1312449542:
                                var10000 = (Integer.rotateRight(-1219230050 ^ var7, 9) - 931818589) * -1219230049;
                                var8 = (int)(Integer.rotateLeft(var7 ^ -1889423273, 8) ^ 1103008811041664466L ^ 1103008811041664466L);
                                var9 += 5;
                                break;
                            case -1015078054:
                                var10000 = (Integer.rotateRight(-111054470 ^ var7, 18) + 925523201) * -111054469;
                                var3 = this.id_5056.id_0337().Cls_623();
                                var10000 = (int)(-2614670030086291747L ^ var7 ^ 6600916968689900220L);
                                var8 = Integer.rotateLeft(var7 ^ 633644027, 8) + -1092341479 - -1092341479;
                                var10000 = (int)(5875232402261277023L ^ var7 ^ -861480588700741949L);
                                var8 = Integer.rotateLeft(var7 ^ 364471357, 8) ^ 1094666033 ^ 1094666033;
                                var9 -= 5;
                                break;
                            case -273507741:
                                var10000 = (Integer.rotateLeft(-1279714503 ^ var7, 9) + -943199454) * -1279714503;
                                var10000 = (int)(8145803380482435919L ^ var7 ^ -7532126228317646906L);
                                var3 = this.id_10353;

                                try {
                                    var9 += 2;
                                    if ((-8275193365175044789L ^ var7 | 1L) == 0L) {
                                        throw new IllegalStateException();
                                    }

                                    var8 = Integer.rotateLeft(var7 ^ 364471357, 8);
                                } catch (IllegalStateException var17) {
                                    var8 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var7 ^ 364471357, 8)));
                                }

                                var9 += 3;
                                break;
                            case 92202346:
                                var10000 = (Integer.rotateLeft(-1073333999 ^ var7, 11) + 1159628874) * -1073333999;
                                var10000 = (int)(194946899786394447L ^ var7 ^ -3231188584178800456L);

                                try {
                                    var9 -= 4;
                                    if ((2406196424100121605L ^ var7 | 1L) == 0L) {
                                        throw new NoSuchElementException();
                                    }

                                    var8 = Integer.rotateLeft(var7 ^ -1889423273, 8) + 740959175 - 740959175;
                                } catch (NoSuchElementException var15) {
                                    var8 = Integer.rotateLeft(var7 ^ -1889423273, 8) + 365651530 - 365651530;
                                }

                                var9 += 4;
                                break;
                            case 307736534:
                                var10000 = (Integer.rotateRight(-348712358 ^ var7, 16) + -2146904031) * -348712357;

                                try {
                                    var9 += 5;
                                    if ((-7005502753221444289L ^ var7 | 1L) == 0L) {
                                        throw new NoSuchElementException();
                                    }

                                    var8 = Integer.rotateLeft(var7 ^ -1889423273, 8);
                                } catch (NoSuchElementException var13) {
                                    var8 = Integer.rotateLeft(var7 ^ -1889423273, 8);
                                }

                                var9 += 4;
                                break;
                            case 364471357:
                                var10000 = Integer.rotateLeft(1608897793 ^ var7, 14) + -1590531494;
                                var10000 = (int)(-7109077988484519089L ^ var7 ^ 795029482690353023L);
                                var3 = id_10359(var3, Float.intBitsToFloat(Integer.reverse(-1395490268) ^ 440486709));
                                var4 = class_3532.method_15363(var2 * this.id_10349.id_0175(), 0.0F, 1.0F);
                                var5 = class_3532.method_15340(
                                    Math.round((var3 >>> Integer.rotateLeft(1594355150 ^ 1594354766, 28)) * var4), 0, -1477292738 + 1477292993
                                );
                                var6 = var5 << -758843752 - -758843776 | var3 & 1093367491 - 1076590276;

                                try {
                                    var8 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var7 ^ 567660515, 8)));
                                } catch (ArithmeticException var21) {
                                    var8 = Integer.rotateLeft(var7 ^ 567660515, 8) + 824503465 - 824503465;
                                }
                                break;
                            case 410085168:
                                var10000 = (Integer.rotateRight(122392022 ^ var7, 3) - -427570139) * 122392023;
                                var8 = Integer.rotateLeft(var7 ^ 391845757, 8) + -1124870098 - -1124870098;
                                var10000 = (Integer.rotateLeft(-1960853007 ^ var7, 4) + -583656598) * -1960853007;
                                var10000 = (int)(5309022458371959631L ^ var7 ^ 2515404540345925259L);
                                var8 = (int)(Integer.rotateLeft(var7 ^ -1889423273, 8) ^ 1948493765214857763L ^ 1948493765214857763L);
                                var9 += 3;
                                break;
                            case 549309700:
                                var10000 = Integer.rotateLeft(-1049496471 ^ var7, 11) + 1898592242;
                                var10000 = (int)(271159720064379727L ^ var7 ^ 5321147108197771863L);
                                var8 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var7 ^ -1895839718, 8)));
                                var10000 = Integer.rotateRight(-1290118874 ^ var7, 9) - -1265734955;
                                var10000 = (int)(812749351400699244L ^ var7 ^ 1370774229120695135L);
                                var8 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var7 ^ -1889423273, 8)));
                                var9 += 3;
                                break;
                            case 660450365:
                                var10000 = Integer.rotateRight(39629411 ^ var7, 3) + 1301756216;
                                var8 = Integer.rotateLeft(var7 ^ -1889423273, 8) + -645948547 - -645948547;
                                var9 -= 2;
                                break;
                            case 763474791:
                                var10000 = Integer.rotateRight(-1427650037 ^ var7, 8) + -1234233712;
                                var8 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var7 ^ -1889423273, 8)));
                                var9 -= 4;
                                break;
                            case 1009514644:
                                var10000 = Integer.rotateLeft(-945317115 ^ var7, 11) - 833184982;
                                var10000 = (int)(366257460003269455L ^ var7 ^ -7565903225522903045L);
                                var8 = Integer.rotateLeft(var7 ^ -1345567826, 8);
                                var10000 = (Integer.rotateRight(2023604919 ^ var7, 18) - -1619512476) * 2023604919;
                                var8 = Integer.rotateLeft(var7 ^ -1889423273, 8) + 1829977316 - 1829977316;
                                var9 -= 2;
                                break;
                            case 1113063860:
                                var10000 = (Integer.rotateRight(-1357584557 ^ var7, 8) + 937796168) * -1357584557;
                                var4 = Float.intBitsToFloat(Integer.reverse(1877628386) ^ 2024429558)
                                    + id_0017(1481081669 + -424117061)
                                        * (float)Math.sin(
                                            this.id_5579 / Double.longBitsToDouble(-663635962630016965L ^ -5280318161894019013L)
                                                + var1 * id_10376(321601389700850281L ^ 4310372552893003107L)
                                        );
                                var3 = id_9854(id_5536(this.id_5056).Cls_623(), JumpEffectModule(this.id_5970).Cls_623(), var4);

                                try {
                                    var9++;
                                    if ((1577804616310075409L ^ var7 | 1L) == 0L) {
                                        throw new NoSuchElementException();
                                    }

                                    var8 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var7 ^ 364471357, 8)));
                                } catch (NoSuchElementException var23) {
                                    var8 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var7 ^ 364471357, 8)));
                                }

                                var9 -= 4;
                                break;
                            case 1237360038:
                                var10000 = Integer.rotateLeft(-2102791068 ^ var7, 3) - -688769193;
                                var3 = this.id_10353;

                                try {
                                    var9 -= 5;
                                    var8 = Integer.rotateLeft(var7 ^ 364471357, 8) ^ 1191240823 ^ 1191240823;
                                } catch (UnsupportedOperationException var18) {
                                    var8 = Integer.rotateLeft(var7 ^ 364471357, 8);
                                }

                                var9 -= 5;
                                break;
                            case 1286636683:
                                var10000 = (Integer.rotateRight(-1801086082 ^ var7, 5) - 74150781) * -1801086081;
                                var8 = Integer.rotateLeft(var7 ^ 601157959, 8);
                                var10000 = (Integer.rotateLeft(-508952267 ^ var7, 15) - 1475593382) * -508952267;
                                var10000 = (int)(2528963640331397967L ^ var7 ^ -6674190499303527456L);

                                try {
                                    var9 -= 4;
                                    if ((5223947522022239095L ^ var7 | 1L) == 0L) {
                                        throw new IllegalStateException();
                                    }

                                    var8 = Integer.rotateLeft(var7 ^ -1889423273, 8) + -1510455388 - -1510455388;
                                } catch (IllegalStateException var16) {
                                    var8 = Integer.rotateLeft(var7 ^ -1889423273, 8) ^ 442069678 ^ 442069678;
                                }

                                var9 += 4;
                                break;
                            case 1969488594:
                                var10000 = (Integer.rotateRight(-381152994 ^ var7, 16) - 1142403549) * -381152993;
                                var4 = (float)(this.id_5579 % (-8488920499085464916L ^ -8488920499085467372L)) / id_0997(Integer.rotateLeft(567960594 ^ 568029436, 14))
                                    + var1 / Float.intBitsToFloat(Integer.reverse(-126910944) ^ 1204483615);
                                var3 = Integer.rotateLeft(-1991480661 ^ 1766615732, 27)
                                    | id_10377(var4 - (float)Math.floor(var4), Float.intBitsToFloat(Integer.rotateLeft(266997798 ^ 462495720, 18)), 1.0F)
                                        & -1819667457 + 1836444672;
                                var8 = (int)(Integer.rotateLeft(var7 ^ 204858971, 8) ^ -310149465370701372L ^ -310149465370701372L);
                                var10000 = Integer.rotateLeft(-812313724 ^ var7, 12) - 661322807;
                                var8 = Integer.rotateLeft(var7 ^ 364471357, 8);
                                var9--;
                                break;
                            case 1985266582:
                                var10000 = (Integer.rotateRight(879217179 ^ var7, 9) + 1559173248) * 879217179;

                                try {
                                    var9 += 2;
                                    if ((5238373739162017459L ^ var7 | 1L) == 0L) {
                                        throw new IllegalStateException();
                                    }

                                    var8 = Integer.rotateLeft(var7 ^ -1889423273, 8) ^ -1177554396 ^ -1177554396;
                                } catch (IllegalStateException var10) {
                                    var8 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var7 ^ -1889423273, 8)));
                                }
                                break;
                            default:
                                var10000 = Integer.rotateRight(-62534905 ^ var7, 18) - -1865337580;
                                var8 = Integer.rotateLeft(var7 ^ -1889423273, 8) + 386454842 - 386454842;
                        }
                    } else {
                        var10000 = (Integer.rotateRight(-1766867557 ^ var7, 5) + 1134925056) * -1766867557;

                        try {
                            var9 += 5;
                            var8 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var7 ^ -1889423273, 8)));
                        } catch (IllegalStateException var14) {
                            var8 = (int)(Integer.rotateLeft(var7 ^ -1889423273, 8) ^ 210478665755323978L ^ 210478665755323978L);
                        }

                        var9 -= 4;
                    }
                } else {
                    var10000 = (Integer.rotateRight(-867890658 ^ var7, 12) - -1061562147) * -867890657;
                    if (!this.id_5681.id_0328()) {
                        try {
                            if ((-2232346482010833967L ^ var7 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var8 = Integer.rotateLeft(var7 ^ 1862693948, 8) ^ -1674637915 ^ -1674637915;
                        } catch (IllegalStateException var22) {
                            var8 = Integer.rotateLeft(var7 ^ 1862693948, 8);
                        }

                        var9 += 2;
                    } else {
                        var8 = Integer.rotateLeft(var7 ^ -101493524, 8) ^ -755511471 ^ -755511471;
                        var10000 = (Integer.rotateRight(1594310074 ^ var7, 14) + -2042750783) * 1594310075;
                        var8 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var7 ^ 1969488594, 8)));
                    }
                }
            } else {
                int var111 = (Integer.rotateLeft(-274392872 ^ var7, 16) + 157000035) * -274392871;
                if (this.id_10347.id_0328()) {
                    var8 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var7 ^ -2059469995, 8)));
                    var111 = Integer.rotateRight(-670691838 ^ var7, 14) + 756633977;
                    var8 = Integer.rotateLeft(var7 ^ -1015078054, 8) ^ -895826748 ^ -895826748;
                    var9 += 2;
                } else {
                    try {
                        if ((7201511126221767903L ^ var7 | 1L) == 0L) {
                            throw new IllegalStateException();
                        }

                        var8 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var7 ^ -1621938606, 8)));
                    } catch (IllegalStateException var24) {
                        var8 = (int)(Integer.rotateLeft(var7 ^ -1621938606, 8) ^ 6233642961251986533L ^ 6233642961251986533L);
                    }

                    var9 -= 4;
                }
            }
        }
    }

    private static void id_10375(class_287 var0, Matrix4f var1, float var2, float var3, float var4, float var5, float var6, float var7, int var8) {
        int var13 = 1567171108;
        var13 = Integer.rotateLeft(var13 * 9725565, 22) ^ -1719110973;
        var13 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var13;
        var13 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var13, 27);
        int var14 = var13 ^ 963000212;
        if ((var14 ^ var13) != 963000212) {
            int var10000 = (1678710192 ^ var13) + -1423640845;
        }

        float var9 = var2 * var4 + var5;
        float var10 = var3 * var4 + var6;
        float var11 = Float.intBitsToFloat(1496254783 ^ 1714358591) + var2 * Float.intBitsToFloat(849597643 ^ 228840651);
        float var12 = id_10378(436796892 + 620167716) + var3 * Float.intBitsToFloat(1015516104 ^ 59214792);
        var0.method_22918(var1, var9, var10, var7).method_22913(var11, var12).method_39415(var8);
    }

    private static int id_10359(int var0, float var1) {
        int var6 = 1197948899;
        var6 = Integer.rotateLeft(var6 * -1644452355, 14) ^ -704703256;
        var6 = Integer.rotateRight(Float.floatToIntBits(var1) ^ var6, 19);
        int var7 = var6 ^ -164192944;
        if ((var7 ^ var6) != -164192944) {
            int var10000 = (-1320049997 ^ var6) + -756294718;
        }

        int var2 = var0 >>> -644210941 - -644210965;
        int var3 = var0 >> 1343811215 + -1343811199 & Integer.rotateLeft(-537423921 ^ -537424845, 30);
        int var4 = var0 >> -181972356 - -181972364 & Integer.rotateLeft(1888357606 ^ 1888358170, 30);
        int var5 = var0 & (-1699631225 ^ -1699631240);
        var3 = Math.round(class_3532.method_48781(var1, var3, Integer.reverse(-1080805962) ^ 1839999234));
        var4 = Math.round(class_3532.method_48781(var1, var4, 727568916 + -727568661));
        var5 = Math.round(class_3532.method_48781(var1, var5, Integer.rotateLeft(1632132351 ^ 1632609535, 21)));
        return var2 << 1117277726 - 1117277702 | var3 << -973635744 + 973635760 | var4 << (Integer.reverse(-41612135) ^ -1724866121) | var5;
    }

    private static int Cls_252(int var0, int var1, float var2) {
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var10 = 0;
        int var8 = -1008572283;
        var8 = Integer.rotateLeft(var8 * 608498165, 24) ^ 1696658113;
        int var9 = var8 ^ -1977800911 ^ -878485470 ^ -878485470;

        while (true) {
            var10 = var9 ^ var8;
            if (var10 != -1072169573) {
                if (var10 == -245304697) {
                    return var7;
                }

                int var41 = (Integer.rotateLeft(-190474660 ^ var8, 17) - -1536502689) * -190474659;
                switch (var10) {
                    case -1977800911:
                        var41 = Integer.rotateLeft(658265189 ^ var8, 7) - -995371146;
                        var41 = (int)(-1905310335798809777L ^ var8 ^ 702705690329245388L);
                        if (!Cls_834.id_0025()) {
                            var9 = Integer.reverse(Integer.reverse(var8 ^ 727294520));
                            var41 = Integer.rotateLeft(1009610221 ^ var8, 10) - 1306390254;
                            var41 = (int)(-99145367989982385L ^ var8 ^ 8849717416242467054L);
                            var10 += 2;
                        } else {
                            var41 = (int)(3819599733646580367L ^ var8 ^ 2161786023552075730L);
                            var9 = var8 ^ 390521053 ^ -1351055482 ^ -1351055482;
                            var10++;
                        }
                        break;
                    case -1746908467:
                        var41 = (Integer.rotateRight(983554226 ^ var8, 10) + 498654409) * 983554227;
                        var9 = var8 ^ 93552275 ^ 1764140988 ^ 1764140988;
                        var41 = Integer.rotateLeft(-1480557944 ^ var8, 7) + 1420588467;
                        var9 = (int)(var8 ^ -1977800911 ^ -6034580045874358189L ^ -6034580045874358189L);
                        break;
                    case -1247359990:
                        var41 = Integer.rotateLeft(-196967359 ^ var8, 17) + -1737776358;
                        var41 = (int)(3958710785191242575L ^ var8 ^ -6230585936007544783L);

                        try {
                            var10 -= 2;
                            if ((510318044011592359L ^ var8 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var9 = Integer.reverse(Integer.reverse(var8 ^ -1977800911));
                        } catch (NoSuchElementException var14) {
                            var9 = Integer.reverse(Integer.reverse(var8 ^ -1977800911));
                        }
                        break;
                    case -397954467:
                        var41 = Integer.rotateRight(-1437696310 ^ var8, 8) + -1545668175;
                        var9 = var8 ^ -1211290459 ^ 1683026075 ^ 1683026075;
                        var41 = Integer.rotateLeft(-1330858336 ^ var8, 9) + 1766309019;
                        var9 = var8 ^ -1977800911 ^ 61318369 ^ 61318369;
                        var41 = (Integer.rotateLeft(-1479123600 ^ var8, 7) + 1465053131) * -1479123599;
                        var10 -= 5;
                        break;
                    case -385368641:
                        var41 = (Integer.rotateLeft(-1913212968 ^ var8, 4) + 893184611) * -1913212967;
                        var9 = Integer.reverse(Integer.reverse(var8 ^ 2011088609));
                        var41 = (Integer.rotateRight(-1011024105 ^ var8, 11) - -1203731708) * -1011024105;
                        var9 = var8 ^ -1977800911 ^ 1574878036 ^ 1574878036;
                        var41 = (Integer.rotateLeft(-2134132943 ^ var8, 3) + -1660367318) * -2134132943;
                        var41 = (int)(4789887218683800399L ^ var8 ^ -3501404561821062877L);
                        var10 -= 5;
                        break;
                    case -323918548:
                        var41 = (Integer.rotateLeft(799694649 ^ var8, 8) + -906025182) * 799694649;
                        var41 = (int)(-1362073887129146545L ^ var8 ^ 2267706560840497120L);
                        var9 = var8 ^ 182757453;
                        var41 = (Integer.rotateRight(-137531457 ^ var8, 17) - 104736604) * -137531457;

                        try {
                            if ((7963774663110359285L ^ var8 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var9 = (int)(var8 ^ -1977800911 ^ 3670849578575161136L ^ 3670849578575161136L);
                        } catch (IllegalStateException var11) {
                            var9 = var8 ^ -1977800911;
                        }

                        var10 += 2;
                        break;
                    case -260836009:
                        var41 = (Integer.rotateLeft(166484221 ^ var8, 4) - 939288030) * 166484221;
                        var41 = (int)(-3792322531036959921L ^ var8 ^ 1220619647476841324L);
                        var9 = (var8 ^ 1390822211) + 1746687675 - 1746687675;
                        var41 = (Integer.rotateRight(1937635039 ^ var8, 17) - 10388540) * 1937635039;
                        var9 = (int)(var8 ^ -1977800911 ^ -4314837443972632594L ^ -4314837443972632594L);
                        var10 -= 5;
                        break;
                    case -254727887:
                        var41 = (Integer.rotateRight(-476616737 ^ var8, 15) - -1816972484) * -476616737;

                        try {
                            var10 += 5;
                            var9 = (int)(var8 ^ -1977800911 ^ -9141939453238016437L ^ -9141939453238016437L);
                        } catch (IllegalArgumentException var13) {
                            var9 = (var8 ^ -1977800911) + -580379357 - -580379357;
                        }

                        var10++;
                        break;
                    case -85047959:
                        var41 = (Integer.rotateRight(1008850611 ^ var8, 10) + 1282842344) * 1008850611;
                        var9 = var8 ^ 1394651626 ^ -266893713 ^ -266893713;
                        var41 = Integer.rotateRight(1306566286 ^ var8, 12) - 1922093677;
                        var9 = Integer.reverse(Integer.reverse(var8 ^ -1977800911));
                        var41 = Integer.rotateLeft(1601058689 ^ var8, 14) + -1833543718;
                        var41 = (int)(-7071608281477354673L ^ var8 ^ -3600483753623251352L);
                        var10 += 3;
                        break;
                    case 390521053:
                        var41 = (Integer.rotateRight(-2133058413 ^ var8, 3) + -1627056888) * -2133058413;
                        throw null;
                    case 617184018:
                        var41 = Integer.rotateLeft(152498529 ^ var8, 4) + 505731578;
                        var41 = (int)(-3772785738419737777L ^ var8 ^ 4884297944342739609L);

                        try {
                            if ((-7203354915671853593L ^ var8 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var9 = (int)(var8 ^ -1977800911 ^ -1150098797343344906L ^ -1150098797343344906L);
                        } catch (UnsupportedOperationException var12) {
                            var9 = (int)(var8 ^ -1977800911 ^ 5623826274093979721L ^ 5623826274093979721L);
                        }
                        break;
                    case 689991450:
                        var41 = (Integer.rotateLeft(-1003321776 ^ var8, 11) + -964959509) * -1003321775;
                        var9 = (int)(var8 ^ 104845024 ^ -5237065436154990614L ^ -5237065436154990614L);
                        var41 = Integer.rotateLeft(-837328860 ^ var8, 12) - -114146409;
                        var9 = Integer.reverse(Integer.reverse(var8 ^ -1977800911));
                        break;
                    case 727294520:
                        var41 = Integer.rotateLeft(357773056 ^ var8, 5) + -1720692677;
                        var2 = class_3532.method_15363(var2, 0.0F, 1.0F);
                        var3 = Math.round(class_3532.method_48781(var2, var0 >>> (1089017970 ^ 1089017962), var1 >>> (-1952333239 ^ -1952333231)));
                        var4 = Math.round(
                            class_3532.method_48781(
                                var2,
                                var0 >> (-1692709552 ^ -1692709568) & 1434979842 + -1434979587,
                                var1 >> -138265886 + 138265902 & Integer.rotateLeft(1738230840 ^ 1617120312, 13)
                            )
                        );
                        var5 = Math.round(
                            class_3532.method_48781(
                                var2,
                                var0 >> 2115577949 + -2115577941 & (Integer.reverse(-244342692) ^ 973469296),
                                var1 >> (Integer.reverse(1020355920) ^ 178686772) & -1111564351 + 1111564606
                            )
                        );
                        var6 = Math.round(
                            class_3532.method_48781(var2, var0 & -1514933815 + 1514934070, var1 & Integer.rotateLeft(1078288895 ^ -1136303620, 6))
                        );
                        var7 = var3 << Integer.rotateLeft(-1285443483 ^ -1285442715, 27)
                            | var4 << 1377587198 - 1377587182
                            | var5 << -313130726 + 313130734
                            | var6;
                        var41 = (int)(8560576849749524642L ^ var8 ^ 8350587620109271115L);
                        var9 = (var8 ^ -1931733243) + 1451582347 - 1451582347;
                        var41 = (int)(-2100385421457917769L ^ var8 ^ 2331740481065085026L);
                        var9 = (var8 ^ -245304697) + 546533500 - 546533500;
                        break;
                    default:
                        var41 = (Integer.rotateLeft(-1384375784 ^ var8, 8) + 107268131) * -1384375783;
                        var9 = (int)(var8 ^ -1977800911 ^ -5495293974718477674L ^ -5495293974718477674L);
                }
            } else {
                int var10000 = Integer.rotateRight(479283683 ^ var8, 6) + 2046136760;
                var9 = var8 ^ -337144678 ^ 893178986 ^ 893178986;
                var10000 = Integer.rotateRight(-557531121 ^ var8, 14) - -30351092;
                var9 = (int)(var8 ^ -1977800911 ^ -3442518922129115187L ^ -3442518922129115187L);
                var10000 = Integer.rotateRight(-556122834 ^ var8, 14) - 13305805;
            }
        }
    }

    private static class_243 id_10371(class_238 var0) {
        int var1 = -826116034;
        var1 = Integer.rotateLeft(var1 * -1952240191, 15) ^ -797027339;
        int var2 = var1 ^ -2004262319;
        if ((var2 ^ var1) != -2004262319) {
            int var10000 = (1179327087 ^ var1) + 867061746;
        }

        return var0.method_1005();
    }

    private static float id_1953(float var0) {
        int var1 = -1602530840;
        var1 = Integer.rotateLeft(var1 * 1616605863, 6) ^ -1535770025;
        var1 = Float.floatToIntBits(var0) ^ var1;
        int var2 = var1 ^ 853117232;
        if ((var2 ^ var1) != 853117232) {
            int var10000 = (-1834821416 ^ var1) + -1746091043;
        }

        return class_3532.method_15362(var0);
    }

    private static int id_10377(float var0, float var1, float var2) {
        int var3 = 472455828;
        var3 = Integer.rotateLeft(var3 * -2062692159, 15) ^ -764629407;
        var3 = Float.floatToIntBits(var0) ^ var3;
        var3 = Integer.rotateLeft(Float.floatToIntBits(var1) ^ var3, 22);
        int var4 = var3 ^ 1101414955;
        if ((var4 ^ var3) != 1101414955) {
            int var10000 = (1569675455 ^ var3) - 661766245;
        }

        return Color.HSBtoRGB(var0, var1, var2);
    }

    private static double id_10369(long var0) {
        int var2 = Cls_458.id_7899(-83964423);
        var2 = (int)var0 ^ var2;
        int var3 = var2 ^ -1218540222;
        if ((var3 ^ var2) != -1218540222) {
            int var10000 = (Integer.rotateRight(1302347963 ^ var2, 12) + 1791325664) * 1302347963;
        }

        return Double.longBitsToDouble(var0);
    }

    private static class_243 id_10370(class_746 var0) {
        int var1 = -1426249170;
        var1 = Integer.rotateLeft(var1 * 418982545, 28) ^ -208979037;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 774447469;
        if ((var2 ^ var1) != 774447469) {
            int var10000 = (-2066478269 ^ var1) - -539830351;
        }

        return var0.method_33571();
    }

    private static float id_10378(int var0) {
        int var1 = -1305165435;
        var1 = Integer.rotateLeft(var1 * 1560793411, 15) ^ 111521802;
        int var2 = var1 ^ 256342968;
        if ((var2 ^ var1) != 256342968) {
            int var10000 = (-1116489155 ^ var1) + 1274452332;
        }

        return Float.intBitsToFloat(var0);
    }

    private static class_1297 id_10366(class_3966 var0) {
        int var1 = -1033972391;
        var1 = Integer.rotateLeft(var1 * 319481675, 13) ^ -1594340620;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 2017252817;
        if ((var2 ^ var1) != 2017252817) {
            int var10000 = (-1167982456 ^ var1) - -455786936;
        }

        return var0.method_17782();
    }

    private static int id_9854(int var0, int var1, float var2) {
        int var3 = Cls_458.id_7899(-936695332);
        var3 = Integer.rotateRight(var0 ^ var3, 5);
        var3 = Integer.rotateLeft(var1 ^ var3, 5);
        int var4 = var3 ^ 442799837;
        if ((var4 ^ var3) != 442799837) {
            int var10000 = Integer.rotateLeft(-766525695 ^ var3, 13) + 2080751706;
            var10000 = (int)(1224153623778618191L ^ var3 ^ -2375504654978413525L);
        }

        return Cls_252(var0, var1, var2);
    }

    private static float id_8778(float var0) {
        int var1 = -1456812786;
        var1 = Integer.rotateLeft(var1 * -172820431, 6) ^ 150326744;
        var1 = Float.floatToIntBits(var0) ^ var1;
        int var2 = var1 ^ -1567943991;
        if ((var2 ^ var1) != -1567943991) {
            int var10000 = (195157959 ^ var1) - 178079698;
        }

        return class_3532.method_15374(var0);
    }

    private static String id_10379(String var0, int var1, int var2, int var3) {
        try {
            int var6 = -1499133119;
            var6 = Integer.rotateLeft(var6 * 1571534175, 12) ^ -2041842067;
            var6 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var6, 18);
            var6 = Integer.rotateRight(var1 ^ var6, 13);
            int var7 = var6 ^ 1238625432;
            if ((var7 ^ var6) != 1238625432) {
                int var10000 = (-277420071 ^ var6) + 778445797;
            }

            if ((386 & 0) != 0) {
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
            var4[var5] = (char)(var4[var5] ^ (Integer.reverse((var1 ^ var3 ^ 1753461300) + var2 ^ var5 * 1982618073) ^ id_4599) + id_10221);
        }

        return new String(var4);
    }

    private static float id_7535(int var0) {
        int var1 = 299656776;
        var1 = Integer.rotateLeft(var1 * -1495422243, 3) ^ 1364840955;
        var1 = var0 ^ var1;
        int var2 = var1 ^ 11122526;
        if ((var2 ^ var1) != 11122526) {
            int var10000 = (292933910 ^ var1) + -1369084713;
        }

        return Float.intBitsToFloat(var0);
    }

    private static float id_0017(int var0) {
        int var1 = -1627017904;
        var1 = Integer.rotateLeft(var1 * 890823951, 26) ^ -1095179718;
        var1 = var0 ^ var1;
        int var2 = var1 ^ 799543378;
        if ((var2 ^ var1) != 799543378) {
            int var10000 = (-1330791166 ^ var1) - 429324413;
        }

        return Float.intBitsToFloat(var0);
    }

    private static class_243 id_10367(class_3966 var0) {
        int var1 = 982801302;
        var1 = Integer.rotateLeft(var1 * -312784471, 12) ^ 805478424;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 24);
        int var2 = var1 ^ 1685151441;
        if ((var2 ^ var1) != 1685151441) {
            int var10000 = (1592067399 ^ var1) + 867838637;
        }

        return var0.method_17784();
    }

    private static float id_10380(int var0) {
        int var1 = 1434377;
        var1 = Integer.rotateLeft(var1 * -399743983, 19) ^ -853485891;
        int var2 = var1 ^ -1653433293;
        if ((var2 ^ var1) != -1653433293) {
            int var10000 = (-1654161606 ^ var1) + -1646055761;
        }

        return Float.intBitsToFloat(var0);
    }

    private static class_238 id_10368(class_1309 var0) {
        int var1 = -1045090692;
        var1 = Integer.rotateLeft(var1 * -1570456093, 8) ^ 1228745407;
        int var2 = var1 ^ -1540480814;
        if ((var2 ^ var1) != -1540480814) {
            int var10000 = (1704660654 ^ var1) + -1413973021;
        }

        return var0.method_5829();
    }

    private static double id_5212(long var0) {
        int var2 = Cls_458.id_7899(2034321636);
        var2 = Integer.rotateRight((int)var0 ^ var2, 14);
        int var3 = var2 ^ 625332073;
        if ((var3 ^ var2) != 625332073) {
            int var10000 = Integer.rotateLeft(1543800717 ^ var2, 14) - 686426446;
            var10000 = (int)(-7010369933396350129L ^ var2 ^ -5904074963023261507L);
        }

        return Double.longBitsToDouble(var0);
    }

    private static class_243 id_10373(class_243 var0, double var1) {
        int var3 = Cls_458.id_7899(1801075258);
        var3 = Integer.rotateLeft((int)Double.doubleToLongBits(var1) ^ var3, 5);
        int var4 = var3 ^ 754667571;
        if ((var4 ^ var3) != 754667571) {
            int var10000 = Integer.rotateLeft(1201760777 ^ var3, 11) + -1326877102;
            var10000 = (int)(-8857520313822024881L ^ var3 ^ 8437638050338088950L);
        }

        return var0.method_1021(var1);
    }

    private static float id_10374(Random var0) {
        int var1 = Cls_458.id_7899(-1869445088);
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 10);
        int var2 = var1 ^ 344709247;
        if ((var2 ^ var1) != 344709247) {
            int var10000 = (Integer.rotateRight(-2078715809 ^ var1, 3) - 57563836) * -2078715809;
        }

        return var0.nextFloat();
    }

    private static float id_10361(float var0) {
        int var1 = 1414175785;
        var1 = Integer.rotateLeft(var1 * 2077582391, 3) ^ 1953311873;
        var1 = Float.floatToIntBits(var0) ^ var1;
        int var2 = var1 ^ -1000316705;
        if ((var2 ^ var1) != -1000316705) {
            int var10000 = (-1876230922 ^ var1) + 1074073057;
        }

        return class_3532.method_15374(var0);
    }

    private static Cls_349 id_5536(Cls_208 var0) {
        int var1 = Cls_458.id_7899(-1243662770);
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 25);
        int var2 = var1 ^ -564816798;
        if ((var2 ^ var1) != -564816798) {
            int var10000 = Integer.rotateLeft(1804247596 ^ var1, 16) - 170345103;
        }

        return var0.id_0337();
    }

    private static String[] id_10363(String var0) {
        int var1 = Cls_458.id_7899(-1574028915);
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 117975258;
        if ((var2 ^ var1) != 117975258) {
            int var10000 = (Integer.rotateRight(-1524231849 ^ var1, 7) - 66697412) * -1524231849;
        }

        return var0.split("\u0002\u000e", -1);
    }

    private static float id_10381(int var0) {
        int var1 = -146215962;
        var1 = Integer.rotateLeft(var1 * -632107987, 22) ^ 376152934;
        int var2 = var1 ^ -289232596;
        if ((var2 ^ var1) != -289232596) {
            int var10000 = (428491466 ^ var1) - 1450218648;
        }

        return Float.intBitsToFloat(var0);
    }

    private static float id_0997(int var0) {
        int var1 = 310467917;
        var1 = Integer.rotateLeft(var1 * 1390711819, 8) ^ -364510403;
        var1 = Integer.rotateRight(var0 ^ var1, 19);
        int var2 = var1 ^ 206276318;
        if ((var2 ^ var1) != 206276318) {
            int var10000 = (516610963 ^ var1) + -1831004816;
        }

        return Float.intBitsToFloat(var0);
    }

    private static double id_10376(long var0) {
        int var2 = 2138657313;
        var2 = Integer.rotateLeft(var2 * -498972961, 5) ^ -2113983465;
        int var3 = var2 ^ -514289345;
        if ((var3 ^ var2) != -514289345) {
            int var10000 = (-1641954530 ^ var2) - -1631897530;
        }

        return Double.longBitsToDouble(var0);
    }

    private static double id_7193(class_243 var0) {
        int var1 = -303642824;
        var1 = Integer.rotateLeft(var1 * -1588363057, 8) ^ -1348912996;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 1873805806;
        if ((var2 ^ var1) != 1873805806) {
            int var10000 = (-2108242218 ^ var1) - 1953472916;
        }

        return var0.method_1027();
    }

    private static class_243 id_10372(class_243 var0, class_243 var1) {
        int var2 = 352967978;
        var2 = Integer.rotateLeft(var2 * 45764975, 25) ^ 633798314;
        int var3 = var2 ^ -1016769532;
        if ((var3 ^ var2) != -1016769532) {
            int var10000 = (-697530066 ^ var2) - 523827080;
        }

        return var0.method_1019(var1);
    }

    private static CallSite jkf4pvbr9ol73q(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ tu75jztqu ^ var1.hashCode()) + var5 + d4wseaxkb + var8 ^ tu75jztqu, 24) + d4wseaxkb
                );
            }

            String[] var9 = i6otugnj99454(new String(var7));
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
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }

    private static String[] i6otugnj99454(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private Cls_206[] id_9396(int var1) {
        try {
            int var24 = -1669448009;
            var24 = Integer.rotateLeft(var24 * -258134797, 7) ^ 504120008;
            var24 = System.identityHashCode(this) ^ var24;
            var24 = Integer.rotateLeft(var1 ^ var24, 27);
            int var25 = var24 ^ 1795643771;
            if ((var25 ^ var24) != 1795643771) {
                int var10000 = (-143038516 ^ var24) - -978119521;
            }

            if ((399 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var26) {
            throw null;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        float[] var2 = new float[var1];
        float var3 = 0.0F;

        for (int var4 = 0; var4 < var1; var4++) {
            float var5 = Float.intBitsToFloat(-349367559 + 1407171028) + this.id_3372.nextFloat() * id_3166(-1555826833 + -1675464969);
            var2[var4] = var5;
            var3 += var5;
        }

        Cls_206[] var27 = new Cls_206[var1];
        float var28 = (this.id_3372.nextFloat() - Float.intBitsToFloat(907149390 - -149815218)) * id_10381(1691728801 ^ 1518055386);
        float var6 = (this.id_3372.nextFloat() - id_5912(Integer.reverse(605054963) ^ -253360092))
            * Float.intBitsToFloat(Integer.rotateLeft(1269082857 ^ -1993618116, 19));
        float var7 = this.id_3372.nextFloat() * Float.intBitsToFloat(Integer.reverse(1538734434) ^ 106291713);

        for (int var8 = 0; var8 < var1; var8++) {
            float var9 = Float.intBitsToFloat(Integer.reverse(-544275582) ^ 17432096) * var2[var8] / var3;
            float var10 = var7 + var9;
            float var11 = var7
                + var9 * (Float.intBitsToFloat(-1499233452 ^ -1744808866) + this.id_3372.nextFloat() * Float.intBitsToFloat(1207615418 ^ 2034429526));
            float var12 = Float.intBitsToFloat(Integer.rotateLeft(-678026469 ^ -2038767709, 14))
                + this.id_3372.nextFloat() * Float.intBitsToFloat(1946443765 - 896190043);
            float var13 = id_1953(var7);
            float var14 = class_3532.method_15374(var7);
            float var15 = class_3532.method_15362(var11) * var12;
            float var16 = class_3532.method_15374(var11) * var12;
            float var17 = id_7696(var10);
            float var18 = id_8778(var10);
            float var19 = (var7 + var10) * id_10380(Cls_518(-661553285) ^ -503412453)
                + (this.id_3372.nextFloat() - Float.intBitsToFloat(Integer.rotateLeft(-1485854858 ^ 1466935157, 28)))
                    * Float.intBitsToFloat(Integer.rotateLeft(2064687243 ^ 1679819612, 1));
            float var20 = class_3532.method_15362(var19);
            float var21 = class_3532.method_15374(var19);
            float var22 = Float.intBitsToFloat(-9078008 - -1069733604) + this.id_3372.nextFloat() * Float.intBitsToFloat(1123956946 ^ 2112972027);
            float var23 = (this.id_3372.nextFloat() - Float.intBitsToFloat(1388047640 + -331083032)) * Float.intBitsToFloat(-1215798431 ^ -1993624469);
            var27[var8] = new Cls_206(var28, var6, var13, var14, var15, var16, var17, var18, var20, var21, var22, var23);
            var7 = var10;
        }

        return var27;
    }

    private static float Cls_137(Cls_366 var0) {
        int var1 = 271569606;
        var1 = Integer.rotateLeft(var1 * 1154270497, 12) ^ -1376604738;
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 23);
        int var2 = var1 ^ 116989131;
        if ((var2 ^ var1) != 116989131) {
            int var10000 = (383176205 ^ var1) + -1556913034;
        }

        return var0.id_0175();
    }

    private static class_243 id_5268(HitBubblesModule var0) {
        int var1 = 692311836;
        var1 = Integer.rotateLeft(var1 * 66868025, 21) ^ 155805024;
        int var2 = var1 ^ 863894396;
        if ((var2 ^ var1) != 863894396) {
            int var10000 = (440282208 ^ var1) - -1107659276;
        }

        return var0.id_8595();
    }

    private static float id_7696(float var0) {
        int var1 = Cls_458.id_7899(359641665);
        int var2 = var1 ^ 702145478;
        if ((var2 ^ var1) != 702145478) {
            int var10000 = Integer.rotateRight(1018581383 ^ var1, 10) - 1584496276;
        }

        return class_3532.method_15362(var0);
    }

    private static Cls_349 JumpEffectModule(Cls_208 var0) {
        int var1 = 1134607084;
        var1 = Integer.rotateLeft(var1 * 1793694679, 5) ^ 1229198383;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -349013834;
        if ((var2 ^ var1) != -349013834) {
            int var10000 = (-1466776998 ^ var1) - -1533092383;
        }

        return var0.id_0337();
    }

    private boolean id_1565() {
        int var1 = Cls_458.id_7899(434870730);
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 11);
        int var2 = var1 ^ -1634558569;
        if ((var2 ^ var1) != -1634558569) {
            int var10000 = (Integer.rotateLeft(-2022112163 ^ var1, 3) - 1812276862) * -2022112163;
            var10000 = (int)(5029300738851138383L ^ var1 ^ -6219326936939157946L);
        }

        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return !this.id_7041.id_0328();
        }
    }

    private static float id_3166(int var0) {
        int var1 = 874872775;
        var1 = Integer.rotateLeft(var1 * 1073721603, 26) ^ -222567535;
        int var2 = var1 ^ -255032355;
        if ((var2 ^ var1) != -255032355) {
            int var10000 = (-991298534 ^ var1) + -1393885590;
        }

        return Float.intBitsToFloat(var0);
    }

    private static float id_5912(int var0) {
        int var1 = -1346425377;
        var1 = Integer.rotateLeft(var1 * 159261383, 9) ^ -537687798;
        int var2 = var1 ^ 1515883370;
        if ((var2 ^ var1) != 1515883370) {
            int var10000 = (-169498955 ^ var1) + -1854850998;
        }

        return Float.intBitsToFloat(var0);
    }

    private boolean Cls_405() {
        try {
            int var1 = 150018134;
            var1 = Integer.rotateLeft(var1 * -216376941, 24) ^ -1028470239;
            var1 = System.identityHashCode(this) ^ var1;
            int var2 = var1 ^ 934723350;
            if ((var2 ^ var1) != 934723350) {
                int var10000 = (1061660480 ^ var1) + 205133617;
            }

            if ((585 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        return !this.id_10351.id_0179();
    }
}
