package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.NoSuchElementException;
import net.minecraft.class_1309;
import net.minecraft.class_241;
import net.minecraft.class_3532;

@ModuleInfo(name = "ElytraBooster", category = ModuleCategory.id_2773, desc = "Adjusts firework acceleration while gliding")
public final class ElytraBoosterModule extends ModuleBase {
    private static String[] id_0062 = new String[0];
    private static final float id_6174 = 1.5F;
    private static final float id_6175 = 2.5F;
    private final Cls_575 id_4739 = new Cls_575(this, "Mode");
    private final Cls_743 id_6176 = new Cls_743(this.id_4739, "Custom").id_1416();
    private final Cls_743 id_4449 = new Cls_743(this.id_4739, "LonyGrief");
    private final Cls_743 id_6177 = new Cls_743(this.id_4739, "BravoHVH");
    private final Cls_743 id_2869 = new Cls_743(this.id_4739, "ReallyWorld");
    private final Cls_743 Cls_312 = new Cls_743(this.id_4739, "SlimeWorld");
    private final Cls_366[] id_6178;
    private final Cls_366[] id_6179;
    private static final int id_6180 = -2039649667;
    private static final int id_1962 = 654416570;
    private static final int id_6181 = 425348852;
    private static final int id_6182 = -1376608245;
    private static final int etmu3gm5e = 1616351489;
    private static final int rhrxrrom29o = -2054620379;

    public ElytraBoosterModule() {
        this.id_6178 = new Cls_366[id_0062.length];
        this.id_6179 = new Cls_366[id_0062.length];

        for (int var1 = 0; var1 < id_0062.length; var1++) {
            String var2 = id_0062[var1];
            this.id_6178[var1] = this.id_6183("Yaw " + var2);
            this.id_6179[var1] = this.id_6183("Pitch " + var2);
        }
    }



    private static CallSite id_6184(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 1570470705;
            var15 = Integer.rotateLeft(var15 * 185079499, 26) ^ 818891446;
            var15 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var15, 14);
            var15 = Integer.rotateRight((var2 != null ? System.identityHashCode(var2) : 0) ^ var15, 11);
            int var16 = var15 ^ 1563803850;
            if ((var16 ^ var15) != 1563803850) {
                int var10000 = (11451387 ^ var15) + -452628459;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ id_6181 ^ var1.hashCode()) + var5 + id_6182 + var8 ^ id_6181, 3) + id_6182);
            }

            String[] var9 = id_6185(new String(var7));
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
        } catch (Throwable var17) {
            throw new BootstrapMethodError(var17);
        }
    }

    private class_241 id_6186(float var1, float var2) {
        int var3 = 0;
        int var4 = 0;
        float var5 = 0.0F;
        float var6 = 0.0F;
        class_241 var7 = null;
        int var10 = 0;
        int var8 = -413502760;
        var8 = Integer.rotateLeft(var8 * 2129867685, 27) ^ -152714759;
        int var9 = var8 - -1197180890 + -1667570489 - -1667570489;

        while (true) {
            var10 = var8 - var9;
            switch (var10 & 7) {
                case 0:
                    if (var10 == 2125510928) {
                        int var80 = Integer.rotateLeft(1187241128 ^ var8, 11) + -1776986221;
                        var80 = (int)(-3146658480762348441L ^ var8 ^ 6404661634583233912L);
                        var9 = var8 - -1197180890;
                        var10 -= 4;
                        continue;
                    }

                    if (var10 == -1929625456) {
                        int var78 = Integer.rotateRight(480975107 ^ var8, 6) + 2098570904;
                        var7 = new class_241(var5, var6);
                        var9 = Integer.reverse(Integer.reverse(var8 - 1192725863));
                        var78 = Integer.rotateRight(-577448318 ^ var8, 14) + -647784199;
                        var10 -= 4;
                        continue;
                    }

                    int var75 = Integer.rotateRight(1930190703 ^ var8, 17) - -220385876;
                    break;
                case 1:
                    if (var10 == 1725497777) {
                        int var74 = Integer.rotateRight(-1680663574 ^ var8, 6) + -487718767;
                        var5 = var6;

                        try {
                            var10 += 3;
                            var9 = var8 - -1929625456;
                        } catch (IllegalArgumentException var13) {
                            var9 = var8 - -1929625456 ^ -2068468106 ^ -2068468106;
                        }
                        continue;
                    }

                    if (var10 == 1611130121) {
                        int var71 = (Integer.rotateRight(-1804418977 ^ var8, 5) - -29168964) * -1804418977;
                        var9 = var8 - 1990846232 ^ -658881604 ^ -658881604;
                        var71 = Integer.rotateLeft(-1309627263 ^ var8, 9) + -1870495014;
                        var71 = (int)(8305203669969988431L ^ var8 ^ -574064804030231723L);
                        var9 = var8 - -1197180890 + 1771084871 - 1771084871;
                        var10 += 2;
                        continue;
                    }
                    break;
                case 2:
                    if (var10 == -151171718) {
                        int var70 = Integer.rotateRight(-44756861 ^ var8, 18) + -1314218216;
                        var9 = var8 - -1197180890 ^ 761530117 ^ 761530117;
                        var10 -= 5;
                        continue;
                    }

                    if (var10 == -1482904054) {
                        int var66 = (Integer.rotateLeft(-357157795 ^ var8, 16) - 1886254718) * -357157795;
                        var66 = (int)(2883599399199763279L ^ var8 ^ -3913483927725408808L);
                        var9 = var8 - -2067312503 + -187501251 - -187501251;
                        var66 = (Integer.rotateLeft(1985711641 ^ var8, 17) + 1500763202) * 1985711641;
                        var66 = (int)(-5410758137649763505L ^ var8 ^ -4811952053385903101L);

                        try {
                            var10 -= 3;
                            if ((-2516497174471712071L ^ var8 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var9 = Integer.reverse(Integer.reverse(var8 - -1197180890));
                        } catch (NoSuchElementException var11) {
                            var9 = Integer.reverse(Integer.reverse(var8 - -1197180890));
                        }

                        var10 += 3;
                        continue;
                    }

                    int var65 = Integer.rotateLeft(1437241896 ^ var8, 13) + 1678070291;
                case 3:
                default:
                    break;
                case 4:
                    if (var10 == 1488852220) {
                        int var60 = (Integer.rotateLeft(948334716 ^ var8, 10) - -593150401) * 948334717;
                        var9 = Integer.reverse(Integer.reverse(var8 - -1428862762));
                        var60 = Integer.rotateLeft(551566657 ^ var8, 7) + -8058342;
                        var60 = (int)(-2138484711594071217L ^ var8 ^ -2627706234111235724L);
                        var60 = (int)(-501178035411475383L ^ var8 ^ 1659031756473655239L);
                        var9 = var8 - 1186470218;
                        var60 = (int)(1219250373151066847L ^ var8 ^ -5264000501970007034L);
                        var9 = var8 - -1197180890 ^ -1248728058 ^ -1248728058;
                        continue;
                    }

                    if (var10 == -2128155260) {
                        int var58 = Integer.rotateLeft(1217713605 ^ var8, 12) - -832339434;
                        var58 = (int)(-8491963741610120369L ^ var8 ^ 756748885857712541L);

                        try {
                            var10--;
                            if ((-7282901397816160053L ^ var8 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var9 = var8 - -1197180890;
                        } catch (NoSuchElementException var12) {
                            var9 = var8 - -1197180890 + 759306114 - 759306114;
                        }

                        var10 -= 3;
                        continue;
                    }

                    int var52 = (Integer.rotateLeft(20280061 ^ var8, 3) - 701926366) * 20280061;
                    var52 = (int)(-4357271396597568689L ^ var8 ^ 4967614537449089758L);
                    if (var10 == -1722376372) {
                        var52 = Integer.rotateLeft(1365353640 ^ var8, 13) + -550465645;
                        var9 = Integer.reverse(Integer.reverse(var8 - -2004897552));
                        var52 = Integer.rotateLeft(1706861541 ^ var8, 15) - 1446344694;
                        var52 = (int)(-6409169997669274801L ^ var8 ^ -1819310100998200371L);
                        var9 = var8 - 2019492728;
                        var52 = (Integer.rotateRight(-337426277 ^ var8, 16) + -1797035520) * -337426277;
                        var9 = Integer.reverse(Integer.reverse(var8 - -1197180890));
                        continue;
                    }
                    break;
                case 5:
                    if (var10 == 705986877) {
                        int var50 = Integer.rotateLeft(-432392224 ^ var8, 15) + -446012581;
                        var9 = Integer.reverse(Integer.reverse(var8 - -1197180890));
                        var50 = (Integer.rotateLeft(657056884 ^ var8, 7) - -1032828601) * 657056885;
                        var10--;
                        continue;
                    }
                    break;
                case 6:
                    if (var10 == -1197180890) {
                        int var46 = (Integer.rotateRight(548309271 ^ var8, 7) - -109037308) * 548309271;
                        var3 = id_6187(var1);
                        var4 = id_6187(var2);
                        var5 = id_6188(this.id_6178[var3]);
                        var6 = id_4786(this.id_6179[var4]);
                        if (var6 > var5) {
                            var46 = (int)(4551648246503147034L ^ var8 ^ -7305654429077482620L);
                            var9 = var8 - 647666658 + -106722907 - -106722907;
                            var46 = (int)(6696318730460543046L ^ var8 ^ -3917863972452494323L);
                            var9 = Integer.reverse(Integer.reverse(var8 - 1725497777));
                            var10++;
                        } else {
                            var9 = var8 - -1065045847 ^ 1706907233 ^ 1706907233;
                            var46 = Integer.rotateRight(645656998 ^ var8, 7) - -1386225067;
                            var9 = var8 - -1929625456;
                            var10--;
                        }
                        continue;
                    }

                    if (var10 == -1666782882) {
                        int var43 = (Integer.rotateLeft(1052408852 ^ var8, 10) - -1661819481) * 1052408853;
                        var43 = (int)(-2405273362891287987L ^ var8 ^ 8956902079754670316L);
                        var9 = (int)(var8 - -1085477562 ^ -6817559970573651477L ^ -6817559970573651477L);
                        var43 = (int)(-5058955629161189716L ^ var8 ^ 585897272839953988L);
                        var9 = var8 - -1197180890 ^ -2065976541 ^ -2065976541;
                        continue;
                    }
                    break;
                case 7:
                    if (var10 == 1192725863) {
                        return var7;
                    }

                    if (var10 == -517650169) {
                        int var10000 = (Integer.rotateRight(181575098 ^ var8, 4) + 1407105217) * 181575099;
                        var9 = (int)(var8 - 928329514 ^ 7990986783541678871L ^ 7990986783541678871L);
                        var10000 = Integer.rotateRight(928904007 ^ var8, 9) - -1195502380;
                        var10000 = (int)(-3272482401235552437L ^ var8 ^ 6935708308161431802L);
                        var9 = Integer.reverse(Integer.reverse(var8 - -1691160852));
                        var10000 = (int)(6427477045471899221L ^ var8 ^ 419940990670675892L);
                        var9 = var8 - -1197180890 ^ 1534604347 ^ 1534604347;
                        var10 += 3;
                        continue;
                    }
            }

            int var76 = (Integer.rotateLeft(-119331655 ^ var8, 18) + 668930466) * -119331655;
            var76 = (int)(4202292227521964879L ^ var8 ^ -1695461111245448846L);
            var9 = var8 - -1197180890;
        }
    }

    private Cls_366 id_6183(String var1) {
        int var2 = 834087954;
        var2 = Integer.rotateLeft(var2 * 683351955, 27) ^ -231942285;
        var2 = System.identityHashCode(this) ^ var2;
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ 2068439145;
        if ((var3 ^ var2) != 2068439145) {
            int var10000 = (1258212475 ^ var2) - 1804635187;
        }

        return new Cls_366(this, var1, this::id_6189)
            .id_0154(Float.intBitsToFloat(1768063106 + -698515586))
            .id_0155(id_4789(Integer.rotateLeft(-1188993450 ^ -1121884578, 27)))
            .id_0156(Float.intBitsToFloat(121301669 - -887680101))
            .id_0157(Float.intBitsToFloat(Integer.rotateLeft(146190731 ^ 146181707, 16)));
    }

    private boolean id_6189() {
        int var1 = 954611570;
        var1 = Integer.rotateLeft(var1 * -1140389765, 17) ^ 1947274214;
        int var2 = var1 ^ -117299496;
        if ((var2 ^ var1) != -117299496) {
            int var10000 = (-1042017878 ^ var1) + -838033407;
        }

        return !this.id_6176.id_0328();
    }

    private static float id_2848(float var0, float var1) {
        float var2 = 0.0F;
        float var3 = 0.0F;
        float var4 = 0.0F;
        float var5 = 0.0F;
        float var6 = 0.0F;
        int var9 = 0;
        int var7 = -1691110543;
        var7 = Integer.rotateLeft(var7 * 130216107, 9) ^ 1650032459;
        var7 = Integer.rotateRight(Float.floatToIntBits(var0) ^ var7, 21);
        var7 = Float.floatToIntBits(var1) ^ var7;
        int var8 = Integer.reverse(Integer.reverse(var7 ^ 1759928523));

        while (true) {
            var9 = var8 ^ var7;
            if (var9 == -1597628296) {
                int var10000 = Integer.rotateLeft(946058688 ^ var7, 10) + -663707269;
                var6 = Float.intBitsToFloat(Integer.rotateLeft(-1064953077 ^ 1056168346, 29));
                var10000 = (int)(123407242397151616L ^ var7 ^ 2380037117958401725L);
                var8 = Integer.reverse(Integer.reverse(var7 ^ -577549797));
                var10000 = (int)(-4021873062841239588L ^ var7 ^ 2518893137848319375L);
                var8 = (var7 ^ 1351453284) + 830457961 - 830457961;
            } else if (var9 != 1759928523) {
                switch (var9) {
                    case -2010476116:
                        int var86 = Integer.rotateLeft(1053019013 ^ var7, 10) - -1642904490;
                        var86 = (int)(-256311862166754481L ^ var7 ^ 3891254226507552051L);
                        var8 = (int)(var7 ^ 420146480 ^ -2626141995639042599L ^ -2626141995639042599L);
                        var86 = (Integer.rotateRight(1663491450 ^ var7, 15) + 101871873) * 1663491451;

                        try {
                            var9++;
                            if ((4261039214451866389L ^ var7 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var8 = var7 ^ 1759928523;
                        } catch (IllegalStateException var12) {
                            var8 = var7 ^ 1759928523;
                        }

                        var9 -= 2;
                        break;
                    case -2000831900:
                        int var83 = (Integer.rotateRight(916410875 ^ var7, 9) + -1582789472) * 916410875;
                        var8 = var7 ^ 779449605;
                        var83 = (Integer.rotateLeft(305392592 ^ var7, 5) + 950480235) * 305392593;
                        var8 = var7 ^ 1759928523;
                        var83 = Integer.rotateLeft(1667906976 ^ var7, 15) + 238753179;
                        var9 += 5;
                        break;
                    case -1905511375:
                        int var81 = Integer.rotateRight(227737679 ^ var7, 4) - -1456822068;
                        var8 = var7 ^ 1136062283 ^ 451510736 ^ 451510736;
                        var81 = Integer.rotateLeft(1504088676 ^ var7, 14) - -544646825;
                        var8 = var7 ^ 1759928523 ^ -2139391730 ^ -2139391730;
                        var9 += 2;
                        break;
                    case -1699200356:
                        int var78 = Integer.rotateRight(1544413638 ^ var7, 14) - 705426997;
                        var78 = (int)(-7529647605724508496L ^ var7 ^ 6897893282840740563L);
                        var8 = var7 ^ -1592674024 ^ -692060357 ^ -692060357;
                        var78 = (int)(-2211950432629130187L ^ var7 ^ -2816201057975374006L);
                        var8 = var7 ^ 1759928523;
                        var9 += 3;
                        break;
                    case -1625002516:
                        int var76 = Integer.rotateRight(-420501241 ^ var7, 15) - -77392108;
                        var2 = id_6190(var0);
                        var3 = Math.abs(
                            class_3532.method_15363(
                                var1, Float.intBitsToFloat(Integer.rotateLeft(183983358 ^ 180875774, 10)), Float.intBitsToFloat(466924762 + 652167974)
                            )
                        );
                        if (!(var3 >= Float.intBitsToFloat(-931970050 ^ -1962982402))) {
                            try {
                                var9--;
                                if ((734804974608646421L ^ var7 | 1L) == 0L) {
                                    throw new NoSuchElementException();
                                }

                                var8 = (var7 ^ -1426461833) + 449879101 - 449879101;
                            } catch (NoSuchElementException var13) {
                                var8 = var7 ^ -1426461833 ^ 2045566877 ^ 2045566877;
                            }

                            var9 -= 3;
                        } else {
                            var8 = (var7 ^ -1597628296) + -273823379 - -273823379;
                            var76 = (Integer.rotateRight(-1327885421 ^ var7, 9) + 1858469384) * -1327885421;
                        }
                        break;
                    case -1426461833:
                        int var73 = (Integer.rotateLeft(1979403833 ^ var7, 17) + 1305221154) * 1979403833;
                        var73 = (int)(-5239410383016105137L ^ var7 ^ 4429434381978354498L);
                        var4 = Float.intBitsToFloat(-860774899 + 1931245166)
                            + Float.intBitsToFloat(-973390523 ^ -87667231) * (float)Math.sin(Math.toRadians(var2 * 2.0F));
                        var5 = Float.intBitsToFloat(Integer.reverse(1997278241) ^ -1140972395)
                            + Float.intBitsToFloat(1792765793 ^ 1442457807)
                                * (float)Math.sin(Math.toRadians(id_6191(var3, Float.intBitsToFloat(-1580012063 - 1595862497)) * 2.0F));
                        var6 = id_6192(id_6193(Integer.rotateLeft(1800999973 ^ 985000733, 14)), Math.max(var4, var5));
                        var73 = (int)(808638374272099404L ^ var7 ^ 5031251727945284512L);
                        var8 = var7 ^ 1351453284 ^ 396358843 ^ 396358843;
                        var9 -= 5;
                        break;
                    case -1155588648:
                        int var71 = (Integer.rotateLeft(-223984392 ^ var7, 17) + 1719662915) * -223984391;
                        var8 = var7 ^ 1824832863 ^ 567737996 ^ 567737996;
                        var71 = (Integer.rotateRight(-8098082 ^ var7, 18) - -177796067) * -8098081;
                        var8 = Integer.reverse(Integer.reverse(var7 ^ 1759928523));
                        var9 -= 2;
                        break;
                    case -778388135:
                        int var70 = (Integer.rotateRight(472233374 ^ var7, 6) - 1827577181) * 472233375;

                        try {
                            if ((4886377307223974835L ^ var7 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var8 = (var7 ^ 1759928523) + -508097274 - -508097274;
                        } catch (UnsupportedOperationException var11) {
                            var8 = (var7 ^ 1759928523) + -2152794 - -2152794;
                        }

                        var9 += 3;
                        break;
                    case -226665378:
                        int var68 = (Integer.rotateLeft(505311192 ^ var7, 6) + -1441977757) * 505311193;
                        var8 = var7 ^ 1122447834 ^ -1817122546 ^ -1817122546;
                        var68 = (Integer.rotateRight(-1316164390 ^ var7, 9) + -2073145951) * -1316164389;
                        var8 = var7 ^ 1759928523 ^ -1258279506 ^ -1258279506;
                        var9 += 4;
                        break;
                    case -14210842:
                        int var65 = Integer.rotateRight(122412426 ^ var7, 3) + -426937615;
                        var8 = (var7 ^ 1531340272) + 1244153156 - 1244153156;
                        var65 = (Integer.rotateLeft(2120424405 ^ var7, 18) - 1381891590) * 2120424405;
                        var65 = (int)(-4840888115741267121L ^ var7 ^ -7592924823287180174L);
                        var8 = (var7 ^ 1759928523) + 12396657 - 12396657;
                        var9 -= 5;
                        break;
                    case 18833694:
                        int var64 = (Integer.rotateRight(-84057058 ^ var7, 18) - 1762442973) * -84057057;
                        id_6194();

                        try {
                            var9 -= 4;
                            if ((-1784000682130074219L ^ var7 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var8 = Integer.reverse(Integer.reverse(var7 ^ -1625002516));
                        } catch (ArithmeticException var14) {
                            var8 = Integer.reverse(Integer.reverse(var7 ^ -1625002516));
                        }

                        var9 += 3;
                        break;
                    case 322030391:
                        int var62 = (Integer.rotateRight(2084191806 ^ var7, 18) - 258681021) * 2084191807;
                        var8 = (int)(var7 ^ -946611271 ^ 1949162371666370016L ^ 1949162371666370016L);
                        var62 = Integer.rotateRight(-1423439830 ^ var7, 8) + -1103717295;
                        var8 = var7 ^ 1759928523 ^ 977741675 ^ 977741675;
                        break;
                    case 1028514881:
                        int var58 = (Integer.rotateRight(92848151 ^ var7, 3) - -1343430140) * 92848151;
                        var8 = Integer.reverse(Integer.reverse(var7 ^ 312139453));
                        var58 = Integer.rotateLeft(-782895195 ^ var7, 13) - 1573297206;
                        var58 = (int)(1434213516378958671L ^ var7 ^ 5638650881927383583L);
                        var8 = var7 ^ 1257231155;
                        var58 = Integer.rotateRight(-254675614 ^ var7, 17) + 768235033;
                        var8 = Integer.reverse(Integer.reverse(var7 ^ 1759928523));
                        var9 -= 2;
                        break;
                    case 1351453284:
                        return var6;
                    case 1548208246:
                        int var57 = (Integer.rotateLeft(916036500 ^ var7, 9) - -1594395097) * 916036501;

                        try {
                            var9 -= 4;
                            var8 = (var7 ^ 1759928523) + -1670470218 - -1670470218;
                        } catch (IllegalArgumentException var10) {
                            var8 = (int)(var7 ^ 1759928523 ^ -6439423193658086462L ^ -6439423193658086462L);
                        }

                        var9 += 4;
                        break;
                    case 2017200208:
                        int var52 = Integer.rotateLeft(1171955041 ^ var7, 11) + 2044112378;
                        var52 = (int)(-8689639010113098929L ^ var7 ^ -7221377854029126911L);
                        var8 = Integer.reverse(Integer.reverse(var7 ^ 1512371407));
                        var52 = (Integer.rotateLeft(707458448 ^ var7, 8) + 529619883) * 707458449;
                        var52 = (int)(-3368391631672511101L ^ var7 ^ -2440828720045355181L);
                        var8 = var7 ^ 821901273;
                        var52 = (int)(126004744733745780L ^ var7 ^ -6036108764274250066L);
                        var8 = var7 ^ 1759928523;
                        var9 += 2;
                        break;
                    default:
                        int var51 = Integer.rotateRight(1335066794 ^ var7, 12) + -1489357871;
                        var8 = Integer.reverse(Integer.reverse(var7 ^ 1759928523));
                }
            } else {
                int var89 = (Integer.rotateLeft(-127772047 ^ var7, 18) + 407278314) * -127772047;
                var89 = (int)(4238155857278593871L ^ var7 ^ 1578655817852901488L);
                if (id_6195()) {
                    var8 = var7 ^ -1625002516 ^ -654938645 ^ -654938645;
                    var9--;
                } else {
                    var8 = (int)(var7 ^ 18833694 ^ 5761282571213176048L ^ 5761282571213176048L);
                }
            }
        }
    }

    private static class_241 id_6196(float var0, float var1, float var2) {
        int var8 = -498769449;
        var8 = Integer.rotateLeft(var8 * 1844080299, 9) ^ 1488064406;
        var8 = Integer.rotateLeft(Float.floatToIntBits(var0) ^ var8, 6);
        var8 = Integer.rotateLeft(Float.floatToIntBits(var1) ^ var8, 20);
        int var9 = var8 ^ 515322982;
        if ((var9 ^ var8) != 515322982) {
            int var10000 = (-51227215 ^ var8) + -412260148;
        }

        float var3 = id_6197(var0);
        float var4 = 1.0F - var3 / id_6198(-1181357134 - 2002906034);
        float var5 = id_6199(var1);
        float var6 = Math.min(var2 * Float.intBitsToFloat(Integer.reverse(984919743) ^ -1035592081), Float.intBitsToFloat(-842926418 + 1913900001));
        float var7 = var6 + (var2 - var6) * var4 * var5;
        return new class_241(var7, var7);
    }

    private static int id_6187(float var0) {
        int var2 = 390144586;
        var2 = Integer.rotateLeft(var2 * -1120926983, 6) ^ -2075170446;
        var2 = Integer.rotateRight(Float.floatToIntBits(var0) ^ var2, 3);
        int var3 = var2 ^ 1850352198;
        if ((var3 ^ var2) != 1850352198) {
            int var10000 = (2030764044 ^ var2) - -1536568223;
        }

        float var1 = id_6200(var0);
        return Math.min((int)(var1 / Float.intBitsToFloat(Integer.reverse(402769482) ^ 314802200)), id_0062.length - 1);
    }

    private static float id_6190(float var0) {
        float var1 = 0.0F;
        float var2 = 0.0F;
        int var5 = 0;
        int var3 = -329253246;
        var3 = Integer.rotateLeft(var3 * -1365680993, 21) ^ 1688377407;
        var3 = Integer.rotateRight(Float.floatToIntBits(var0) ^ var3, 26);
        int var4 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var3 ^ -1617028835, 9)));

        while (true) {
            var5 = Integer.rotateRight(var4, 9) ^ var3;
            if (var5 > -555434632) {
                if (var5 > 670353973) {
                    if (var5 > 989874393) {
                        if (var5 == 1300192173) {
                            int var52 = (Integer.rotateLeft(-921081383 ^ var3, 12) + 1584492674) * -921081383;
                            var52 = (int)(840985538169465679L ^ var3 ^ 8266501264498080390L);
                            var52 = (int)(4759266566133992232L ^ var3 ^ 7062522920617585097L);
                            var4 = Integer.rotateLeft(var3 ^ -381190195, 9) + 1674822880 - 1674822880;
                            var52 = (int)(4729441417965245954L ^ var3 ^ 5666129896550903445L);
                            var4 = Integer.rotateLeft(var3 ^ -1617028835, 9) + -1252159167 - -1252159167;
                            var5 += 2;
                            continue;
                        }

                        if (var5 == 1537421373) {
                            int var49 = Integer.rotateLeft(1120882985 ^ var3, 11) + 460878642;
                            var49 = (int)(-9187907202733249713L ^ var3 ^ 241086728523787562L);
                            var4 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var3 ^ -1585859098, 9)));
                            var49 = (Integer.rotateRight(-418898085 ^ var3, 15) + -27694272) * -418898085;
                            var4 = Integer.rotateLeft(var3 ^ -1617028835, 9);
                            var5 += 3;
                            continue;
                        }

                        if (var5 == 2035363275) {
                            int var10000 = Integer.rotateRight(1380689571 ^ var3, 13) + -75051784;
                            var10000 = (int)(-6844741080505924457L ^ var3 ^ -3606849606974378028L);
                            var4 = Integer.rotateLeft(var3 ^ -1617028835, 9) + 268716452 - 268716452;
                            continue;
                        }
                    } else {
                        if (var5 == 928927152) {
                            int var60 = Integer.rotateRight(717395690 ^ var3, 8) + 837674385;
                            var4 = (int)(Integer.rotateLeft(var3 ^ -160760714, 9) ^ 5670107684893669546L ^ 5670107684893669546L);
                            var60 = (Integer.rotateLeft(1953404052 ^ var3, 17) - 499227943) * 1953404053;
                            var4 = Integer.rotateLeft(var3 ^ -1617028835, 9) + -665133578 - -665133578;
                            var5 += 2;
                            continue;
                        }

                        if (var5 == 989874393) {
                            int var57 = Integer.rotateLeft(-1873785139 ^ var3, 5) - 2115447310;
                            var57 = (int)(5972583377911737167L ^ var3 ^ 4364132187381499924L);
                            var4 = Integer.rotateLeft(var3 ^ -1173348960, 9) ^ -1707731279 ^ -1707731279;
                            var57 = (Integer.rotateLeft(-77357764 ^ var3, 18) - 1970121087) * -77357763;

                            try {
                                var5 -= 4;
                                if ((-6296240141990935215L ^ var3 | 1L) == 0L) {
                                    throw new ArithmeticException();
                                }

                                var4 = (int)(Integer.rotateLeft(var3 ^ -1617028835, 9) ^ -5412006479485343155L ^ -5412006479485343155L);
                            } catch (ArithmeticException var10) {
                                var4 = (int)(Integer.rotateLeft(var3 ^ -1617028835, 9) ^ -2787031752450619904L ^ -2787031752450619904L);
                            }

                            var5--;
                            continue;
                        }

                        int var56 = (Integer.rotateLeft(-575955852 ^ var3, 14) - -601517753) * -575955851;
                    }
                } else if (var5 > -91648376) {
                    if (var5 == 253176279) {
                        int var68 = Integer.rotateRight(1979599234 ^ var3, 17) + 1311278585;
                        var4 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var3 ^ 625552837, 9)));
                        var68 = (Integer.rotateRight(500073975 ^ var3, 6) - -1604331484) * 500073975;
                        var4 = Integer.rotateLeft(var3 ^ -1617028835, 9) ^ -981900505 ^ -981900505;
                        var68 = Integer.rotateLeft(-347741399 ^ var3, 16) + -2116804302;
                        var68 = (int)(3023970423765527375L ^ var3 ^ 7446846132316667455L);
                        var5 -= 2;
                        continue;
                    }

                    if (var5 == 532278048) {
                        return var2;
                    }

                    int var62 = (Integer.rotateLeft(816479801 ^ var3, 9) + -385685470) * 816479801;
                    var62 = (int)(-1001822200823223473L ^ var3 ^ 6735277391192017376L);
                    if (var5 == 670353973) {
                        var62 = Integer.rotateLeft(-803113175 ^ var3, 13) + 946539826;
                        var62 = (int)(1338652194850007887L ^ var3 ^ 5717463875406366966L);
                        var62 = (int)(2200252884835156189L ^ var3 ^ 4746246392385474752L);
                        var4 = (int)(Integer.rotateLeft(var3 ^ -505265403, 9) ^ -6015691185192695496L ^ -6015691185192695496L);
                        var62 = (int)(-4463931057789784706L ^ var3 ^ 2433599137725950408L);
                        var4 = Integer.rotateLeft(var3 ^ -1617028835, 9) + 1583868808 - 1583868808;
                        var5 += 5;
                        continue;
                    }
                } else {
                    if (var5 == -514612109) {
                        int var74 = (Integer.rotateRight(-70888737 ^ var3, 18) - -2124306372) * -70888737;
                        var1 = Float.intBitsToFloat(Integer.reverse(1063346779) ^ -1720547588) - var1;

                        try {
                            var5 -= 4;
                            if ((3780447647941617119L ^ var3 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var4 = (int)(Integer.rotateLeft(var3 ^ -882682302, 9) ^ -5609554324627891904L ^ -5609554324627891904L);
                        } catch (ArithmeticException var14) {
                            var4 = Integer.rotateLeft(var3 ^ -882682302, 9) + 527956861 - 527956861;
                        }

                        var5 += 5;
                        continue;
                    }

                    if (var5 == -91648376) {
                        int var73 = (Integer.rotateLeft(1880179064 ^ var3, 17) + -1770746685) * 1880179065;
                        var2 = class_3532.method_15363(var1, 0.0F, Float.intBitsToFloat(-315267569 ^ -1358862833));

                        try {
                            var5 -= 4;
                            if ((2309728136029644365L ^ var3 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var4 = Integer.rotateLeft(var3 ^ 532278048, 9) ^ 461363559 ^ 461363559;
                        } catch (UnsupportedOperationException var13) {
                            var4 = Integer.rotateLeft(var3 ^ 532278048, 9) + 1455668980 - 1455668980;
                        }

                        var5 -= 4;
                        continue;
                    }

                    int var72 = Integer.rotateRight(-1841460469 ^ var3, 5) + -1177455216;
                }
            } else if (var5 > -1587589083) {
                if (var5 > -882682302) {
                    if (var5 == -826262896) {
                        int var78 = Integer.rotateRight(-1256464414 ^ var3, 9) + -222446695;

                        try {
                            var5--;
                            if ((323715463380271377L ^ var3 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var4 = Integer.rotateLeft(var3 ^ -1617028835, 9) + 770471806 - 770471806;
                        } catch (ArithmeticException var8) {
                            var4 = Integer.rotateLeft(var3 ^ -1617028835, 9) + 1119670428 - 1119670428;
                        }
                        continue;
                    }

                    if (var5 == -801675509) {
                        int var77 = Integer.rotateLeft(-629764244 ^ var3, 14) - 2025389391;

                        try {
                            if ((8046201581060846891L ^ var3 | 1L) == 0L) {
                                throw new IllegalArgumentException();
                            }

                            var4 = Integer.rotateLeft(var3 ^ -1617028835, 9) + 963660266 - 963660266;
                        } catch (IllegalArgumentException var9) {
                            var4 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var3 ^ -1617028835, 9)));
                        }

                        var5++;
                        continue;
                    }

                    if (var5 == -555434632) {
                        int var75 = Integer.rotateLeft(-2111384627 ^ var3, 3) - -955169522;
                        var75 = (int)(4653482785394453327L ^ var3 ^ 473022109333400825L);

                        try {
                            var4 = Integer.rotateLeft(var3 ^ -1617028835, 9) ^ -356176497 ^ -356176497;
                        } catch (IllegalArgumentException var11) {
                            var4 = Integer.rotateLeft(var3 ^ -1617028835, 9) + 131308818 - 131308818;
                        }
                        continue;
                    }
                } else {
                    if (var5 == -1323176517) {
                        int var83 = Integer.rotateLeft(-816536916 ^ var3, 12) - 530403855;
                        var4 = Integer.rotateLeft(var3 ^ -1682135646, 9) + 130136224 - 130136224;
                        var83 = (Integer.rotateLeft(-511127024 ^ var3, 15) + 1408175915) * -511127023;
                        var4 = Integer.rotateLeft(var3 ^ -1617028835, 9) + 1900559479 - 1900559479;
                        var5 += 2;
                        continue;
                    }

                    if (var5 == -882682302) {
                        int var80 = (Integer.rotateLeft(-261262575 ^ var3, 17) + 564039242) * -261262575;
                        var80 = (int)(3665891803419437903L ^ var3 ^ 5127492324220848238L);
                        if (var1 > id_6201(414091200 - -696612928)) {
                            try {
                                var5 -= 5;
                                var4 = (int)(Integer.rotateLeft(var3 ^ -1587589083, 9) ^ -2288560507069078479L ^ -2288560507069078479L);
                            } catch (ArithmeticException var12) {
                                var4 = Integer.rotateLeft(var3 ^ -1587589083, 9) ^ -409052408 ^ -409052408;
                            }
                        } else {
                            var4 = Integer.rotateLeft(var3 ^ -1395921513, 9) + 1163862050 - 1163862050;
                            var80 = (Integer.rotateLeft(-351726056 ^ var3, 16) + 2054638627) * -351726055;
                            var4 = Integer.rotateLeft(var3 ^ -91648376, 9) ^ -459163986 ^ -459163986;
                            var5 += 5;
                        }
                        continue;
                    }

                    int var79 = Integer.rotateLeft(-846516860 ^ var3, 12) - -398974409;
                }
            } else if (var5 > -1947156453) {
                if (var5 == -1877206656) {
                    int var92 = Integer.rotateRight(-152571198 ^ var3, 17) + -361495367;
                    var4 = Integer.rotateLeft(var3 ^ 1384424763, 9);
                    var92 = Integer.rotateRight(-1978198173 ^ var3, 4) + -1121356744;

                    try {
                        var5 -= 5;
                        if ((7941374386808556591L ^ var3 | 1L) == 0L) {
                            throw new ArithmeticException();
                        }

                        var4 = Integer.rotateLeft(var3 ^ -1617028835, 9) + -1295645823 - -1295645823;
                    } catch (ArithmeticException var7) {
                        var4 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var3 ^ -1617028835, 9)));
                    }

                    var5 -= 4;
                    continue;
                }

                if (var5 == -1617028835) {
                    int var88 = (Integer.rotateLeft(-1179058192 ^ var3, 10) + -2117821109) * -1179058191;
                    var1 = Math.abs(class_3532.method_15393(var0));
                    if (!(var1 > Float.intBitsToFloat(-1845756034 + -1330118526))) {
                        var88 = (int)(1675577310346238936L ^ var3 ^ 5489779623679460176L);
                        var4 = Integer.rotateLeft(var3 ^ -392561505, 9);
                        var88 = (int)(-3291546105973478664L ^ var3 ^ -3029862683649898123L);
                        var4 = (int)(Integer.rotateLeft(var3 ^ -882682302, 9) ^ 7891363355163231891L ^ 7891363355163231891L);
                        var5 -= 5;
                    } else {
                        var4 = Integer.rotateLeft(var3 ^ 395829464, 9);
                        var88 = Integer.rotateLeft(487269036 ^ var3, 6) - -2001284593;
                        var4 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var3 ^ -514612109, 9)));
                        var5 += 5;
                    }
                    continue;
                }

                int var85 = (Integer.rotateLeft(-678934184 ^ var3, 13) + 501121251) * -678934183;
                if (var5 == -1587589083) {
                    var85 = Integer.rotateLeft(1260983820 ^ var3, 12) - 509037231;
                    var1 = Float.intBitsToFloat(Integer.reverse(126744694) ^ 749449696) - var1;
                    var85 = (int)(-8805395647587650326L ^ var3 ^ 2013022425736980040L);
                    var4 = Integer.rotateLeft(var3 ^ -91648376, 9);
                    continue;
                }
            } else {
                if (var5 == -2079174482) {
                    int var99 = (Integer.rotateRight(-1454324834 ^ var3, 8) - -2061152419) * -1454324833;
                    var4 = Integer.rotateLeft(var3 ^ -410341999, 9);
                    var99 = Integer.rotateLeft(-10396792 ^ var3, 18) + -249056077;
                    var4 = Integer.rotateLeft(var3 ^ -1617028835, 9) ^ -392667442 ^ -392667442;
                    var99 = (Integer.rotateRight(112886459 ^ var3, 3) + -722242592) * 112886459;
                    continue;
                }

                if (var5 == -1947156453) {
                    int var95 = (Integer.rotateLeft(1526290969 ^ var3, 14) + 143624258) * 1526290969;
                    var95 = (int)(-7472610720566940849L ^ var3 ^ 1529116221951745350L);
                    var4 = Integer.rotateLeft(var3 ^ -1573331976, 9) + -1801753426 - -1801753426;
                    var95 = Integer.rotateLeft(-1580937555 ^ var3, 7) - -1691179474;
                    var95 = (int)(7167022029266545487L ^ var3 ^ 4346117788872043325L);

                    try {
                        var5 -= 5;
                        var4 = Integer.rotateLeft(var3 ^ -1617028835, 9) ^ 181209642 ^ 181209642;
                    } catch (NoSuchElementException var6) {
                        var4 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var3 ^ -1617028835, 9)));
                    }

                    var5 += 2;
                    continue;
                }
            }

            int var94 = (Integer.rotateRight(1911229787 ^ var3, 17) + -808174272) * 1911229787;
            var4 = (int)(Integer.rotateLeft(var3 ^ -1617028835, 9) ^ -2972699892463451838L ^ -2972699892463451838L);
        }
    }

    private static float id_6202(float var0) {
        int var3 = id_6203.id_6204(1745214898);
        int var4 = var3 ^ 832904857;
        if ((var4 ^ var3) != 832904857) {
            int var10000 = Integer.rotateRight(1503707947 ^ var3, 14) + -556449424;
        }

        float var1 = Math.abs(class_3532.method_15393(var0));
        float var2 = Math.abs(var1 - Float.intBitsToFloat(-2101123434 ^ -1057528170));
        var2 = Math.min(var2, Math.abs(var1 - Float.intBitsToFloat(1511091038 - 386558814)));
        return Math.min(Float.intBitsToFloat(653949748 ^ 1691253556), var2);
    }

    private static float id_6205(float var0) {
        float var1 = 0.0F;
        float var2 = 0.0F;
        int var5 = 0;
        int var3 = -462661782;
        var3 = Integer.rotateLeft(var3 * -1434859511, 9) ^ 1530069711;
        var3 = Float.floatToIntBits(var0) ^ var3;
        int var4 = -301369990 * 1048517139 + 1319864695 ^ var3 ^ 408427561 ^ 408427561;

        while (true) {
            var5 = ((var4 ^ var3) - 1319864695) * -1206992869;
            switch (var5 & 15) {
                case 0:
                    if (var5 == -1789764576) {
                        int var165 = (Integer.rotateLeft(-1216932968 ^ var3, 9) + 1003028131) * -1216932967;
                        var2 = id_2916(-273401849 - -1328688735);
                        var165 = (int)(9174870029900141867L ^ var3 ^ -6760521424413043850L);
                        var4 = (731436404 * 1048517139 + 1319864695 ^ var3) + -1818025582 - -1818025582;
                        var165 = (int)(4277589416624016286L ^ var3 ^ -1971841048810628245L);
                        var4 = Integer.reverse(Integer.reverse(922043834 * 1048517139 + 1319864695 ^ var3));
                        continue;
                    }
                    break;
                case 1:
                    if (var5 == 1772293601) {
                        int var160 = Integer.rotateLeft(-2119679200 ^ var3, 3) + -1212301285;
                        if (var1 <= Float.intBitsToFloat(-1686680993 - 1497582175)) {
                            var4 = (int)(123172362 * 1048517139 + 1319864695 ^ var3 ^ 6959025156107243878L ^ 6959025156107243878L);
                            var160 = (Integer.rotateLeft(882802640 ^ var3, 9) + 1670322539) * 882802641;
                            var4 = 1400702764 * 1048517139 + 1319864695 ^ var3 ^ -2143742521 ^ -2143742521;
                        } else {
                            var160 = (int)(4536314396322680733L ^ var3 ^ -8169072153734557639L);
                            var4 = Integer.reverse(Integer.reverse(-1045213896 * 1048517139 + 1319864695 ^ var3));
                            var160 = (int)(-1290586288210156850L ^ var3 ^ 2902405923206754812L);
                            var4 = 1423339859 * 1048517139 + 1319864695 ^ var3;
                            var5 -= 5;
                        }
                        continue;
                    }
                    break;
                case 2:
                    if (var5 > -302091214) {
                        if (var5 == 483732530) {
                            int var150 = Integer.rotateLeft(533403872 ^ var3, 6) + -571104677;
                            var4 = 1536371963 * 1048517139 + 1319864695 ^ var3;
                            var150 = (Integer.rotateLeft(643941565 ^ var3, 7) - -1439403490) * 643941565;
                            var150 = (int)(-1958104314319410353L ^ var3 ^ 2913973107368158327L);

                            try {
                                var5 -= 4;
                                if ((3238524645201917979L ^ var3 | 1L) == 0L) {
                                    throw new NoSuchElementException();
                                }

                                var4 = -301369990 * 1048517139 + 1319864695 ^ var3;
                            } catch (NoSuchElementException var8) {
                                var4 = (int)(-301369990 * 1048517139 + 1319864695 ^ var3 ^ -2510642999766643368L ^ -2510642999766643368L);
                            }

                            var5 -= 3;
                            continue;
                        }

                        if (var5 == 711425586) {
                            int var147 = (Integer.rotateLeft(-1426435524 ^ var3, 8) - -1196583809) * -1426435523;
                            if (!(var1 <= Float.intBitsToFloat(Integer.rotateLeft(-1685185875 ^ -1150674259, 1)))) {
                                var147 = (int)(2298236991234993420L ^ var3 ^ 705706974611739160L);
                                var4 = -222737978 * 1048517139 + 1319864695 ^ var3 ^ -965224889 ^ -965224889;
                                var147 = (int)(-6621654704916647572L ^ var3 ^ -5966481158140140057L);
                                var4 = -1452430028 * 1048517139 + 1319864695 ^ var3 ^ -390024616 ^ -390024616;
                            } else {
                                try {
                                    var4 = (1650680811 * 1048517139 + 1319864695 ^ var3) + -1145124940 - -1145124940;
                                } catch (ArithmeticException var21) {
                                    var4 = 1650680811 * 1048517139 + 1319864695 ^ var3 ^ -1339776004 ^ -1339776004;
                                }
                            }
                            continue;
                        }

                        int var144 = (Integer.rotateRight(1352212027 ^ var3, 13) + -957855648) * 1352212027;
                        if (var5 == 1363745138) {
                            var144 = Integer.rotateRight(197976299 ^ var3, 4) + 1915542448;
                            var2 = 1.0F;
                            var4 = -2037203526 * 1048517139 + 1319864695 ^ var3;
                            var144 = (Integer.rotateRight(-608539046 ^ var3, 14) + -1611596767) * -608539045;
                            var4 = 922043834 * 1048517139 + 1319864695 ^ var3;
                            var5++;
                            continue;
                        }
                    } else {
                        if (var5 == -1216890990) {
                            int var158 = (Integer.rotateLeft(-322179792 ^ var3, 16) + -1324394485) * -322179791;
                            var4 = (int)(658234813 * 1048517139 + 1319864695 ^ var3 ^ -4505742111621101029L ^ -4505742111621101029L);
                            var158 = Integer.rotateLeft(1514087876 ^ var3, 14) - -234671625;

                            try {
                                var5 += 2;
                                if ((-4389554340854191673L ^ var3 | 1L) == 0L) {
                                    throw new UnsupportedOperationException();
                                }

                                var4 = -301369990 * 1048517139 + 1319864695 ^ var3;
                            } catch (UnsupportedOperationException var10) {
                                var4 = -301369990 * 1048517139 + 1319864695 ^ var3;
                            }

                            var5 += 2;
                            continue;
                        }

                        if (var5 == -688858318) {
                            int var156 = Integer.rotateRight(1926341410 ^ var3, 17) + -339713959;
                            var156 = (int)(5056755998210945225L ^ var3 ^ -7718194687324642933L);
                            var4 = (int)(-301369990 * 1048517139 + 1319864695 ^ var3 ^ 7468946702704341233L ^ 7468946702704341233L);
                            var5 -= 3;
                            continue;
                        }

                        int var153 = (Integer.rotateLeft(1498526000 ^ var3, 14) + -717089781) * 1498526001;
                        if (var5 == -302091214) {
                            var153 = Integer.rotateLeft(1752297068 ^ var3, 16) - -1440121265;
                            var4 = 224214814 * 1048517139 + 1319864695 ^ var3;
                            var153 = Integer.rotateRight(1923305835 ^ var3, 17) + -433816784;

                            try {
                                var5 -= 5;
                                var4 = (int)(-301369990 * 1048517139 + 1319864695 ^ var3 ^ 1856634483971970034L ^ 1856634483971970034L);
                            } catch (IllegalArgumentException var9) {
                                var4 = (int)(-301369990 * 1048517139 + 1319864695 ^ var3 ^ 5413636430809338979L ^ 5413636430809338979L);
                            }

                            var5 += 4;
                            continue;
                        }
                    }
                    break;
                case 3:
                    if (var5 == 1423339859) {
                        int var140 = (Integer.rotateLeft(461027836 ^ var3, 6) - 1480205503) * 461027837;
                        if (!(var1 <= Float.intBitsToFloat(1111910741 ^ 1730901))) {
                            var140 = (int)(-2075282179236736818L ^ var3 ^ -4124119160504816713L);
                            var4 = Integer.reverse(Integer.reverse(-1763270521 * 1048517139 + 1319864695 ^ var3));
                            var140 = (int)(-3990990513828942055L ^ var3 ^ -5477645740013241109L);
                            var4 = 1012517924 * 1048517139 + 1319864695 ^ var3;
                            var5 -= 4;
                        } else {
                            var140 = (int)(-5084651398501565175L ^ var3 ^ -7094137472947003634L);
                            var4 = -1693679813 * 1048517139 + 1319864695 ^ var3 ^ -214246745 ^ -214246745;
                            var5 += 3;
                        }
                        continue;
                    }
                    break;
                case 4:
                    if (var5 == -1452430028) {
                        int var137 = (Integer.rotateLeft(-1014908555 ^ var3, 11) - -1324149658) * -1014908555;
                        var137 = (int)(86438416523520847L ^ var3 ^ -3179397188464037961L);
                        if (var1 <= Float.intBitsToFloat(851115618 + 256967070)) {
                            var4 = -1258028206 * 1048517139 + 1319864695 ^ var3 ^ -1770195721 ^ -1770195721;
                            var137 = (Integer.rotateRight(21442683 ^ var3, 3) + 737967648) * 21442683;
                            var4 = (-506814181 * 1048517139 + 1319864695 ^ var3) + -1814645234 - -1814645234;
                            var5 -= 4;
                        } else {
                            var4 = (1772293601 * 1048517139 + 1319864695 ^ var3) + -818018569 - -818018569;
                            var5 += 5;
                        }
                        continue;
                    }

                    if (var5 == 1012517924) {
                        int var136 = (Integer.rotateRight(926817398 ^ var3, 9) - -1260187259) * 926817399;
                        if (!(var1 <= Float.intBitsToFloat(-1249097524 - 1930053836))) {
                            try {
                                var5 += 3;
                                if ((825783463929406483L ^ var3 | 1L) == 0L) {
                                    throw new ArithmeticException();
                                }

                                var4 = (407134252 * 1048517139 + 1319864695 ^ var3) + -1880917766 - -1880917766;
                            } catch (ArithmeticException var19) {
                                var4 = 407134252 * 1048517139 + 1319864695 ^ var3;
                            }
                        } else {
                            try {
                                if ((3157087996779365641L ^ var3 | 1L) == 0L) {
                                    throw new UnsupportedOperationException();
                                }

                                var4 = -1789764576 * 1048517139 + 1319864695 ^ var3;
                            } catch (UnsupportedOperationException var18) {
                                var4 = Integer.reverse(Integer.reverse(-1789764576 * 1048517139 + 1319864695 ^ var3));
                            }

                            var5--;
                        }
                        continue;
                    }
                    break;
                case 5:
                    if (var5 == 1129177893) {
                        int var133 = (Integer.rotateLeft(1734451965 ^ var3, 15) - -1993319458) * 1734451965;
                        var133 = (int)(-6497835817923974321L ^ var3 ^ -1949914490191944073L);
                        var4 = (int)(-301369990 * 1048517139 + 1319864695 ^ var3 ^ -3874381335723534322L ^ -3874381335723534322L);
                        var133 = Integer.rotateRight(-1999798518 ^ var3, 4) + -1790967439;
                        continue;
                    }
                    break;
                case 6:
                    if (var5 == -1021423930) {
                        int var131 = (Integer.rotateRight(1631810326 ^ var3, 15) - -880242971) * 1631810327;
                        var2 = Float.intBitsToFloat(Integer.reverse(133188155) ^ -484361005);
                        var4 = (2048169367 * 1048517139 + 1319864695 ^ var3) + 1099280194 - 1099280194;
                        var131 = (Integer.rotateLeft(-354330576 ^ var3, 16) + 1973898507) * -354330575;
                        var4 = (922043834 * 1048517139 + 1319864695 ^ var3) + 634051765 - 634051765;
                        var5 -= 2;
                        continue;
                    }

                    if (var5 == -1319543770) {
                        int var129 = (Integer.rotateLeft(1760418492 ^ var3, 16) - -1188357121) * 1760418493;
                        var4 = (-1727547213 * 1048517139 + 1319864695 ^ var3) + -1511768711 - -1511768711;
                        var129 = Integer.rotateRight(-304239089 ^ var3, 16) - -768232692;
                        var4 = Integer.reverse(Integer.reverse(-301369990 * 1048517139 + 1319864695 ^ var3));
                        var5 += 3;
                        continue;
                    }
                    break;
                case 7:
                    if (var5 == 790564103) {
                        int var125 = Integer.rotateRight(-1105009074 ^ var3, 10) - 177701549;
                        var4 = (1550784475 * 1048517139 + 1319864695 ^ var3) + 1553388944 - 1553388944;
                        var125 = Integer.rotateLeft(49644201 ^ var3, 3) + 1612214706;
                        var125 = (int)(-4591652280245884081L ^ var3 ^ -6604384705079399073L);
                        var125 = (int)(-4352326795394836306L ^ var3 ^ 2800500735462746851L);
                        var4 = (int)(-301369990 * 1048517139 + 1319864695 ^ var3 ^ -1082494908963388484L ^ -1082494908963388484L);
                        continue;
                    }
                    break;
                case 8:
                    if (var5 == -709286600) {
                        int var124 = Integer.rotateRight(2058808046 ^ var3, 18) - -528215539;
                        var2 = id_2916(-273401849 - -1328688735);

                        try {
                            var5 += 3;
                            if ((8357196207402758015L ^ var3 | 1L) == 0L) {
                                throw new IllegalArgumentException();
                            }

                            var4 = (922043834 * 1048517139 + 1319864695 ^ var3) + 694371946 - 694371946;
                        } catch (IllegalArgumentException var22) {
                            var4 = 922043834 * 1048517139 + 1319864695 ^ var3;
                        }
                        continue;
                    }
                case 9:
                case 13:
                default:
                    break;
                case 10:
                    if (var5 > -301369990) {
                        if (var5 == 922043834) {
                            return var2;
                        }

                        if (var5 == 1968971866) {
                            int var118 = (Integer.rotateLeft(1121316276 ^ var3, 11) - 474310663) * 1121316277;
                            var4 = 2116126727 * 1048517139 + 1319864695 ^ var3;
                            var118 = (Integer.rotateLeft(-636704711 ^ var3, 14) + 1810234914) * -636704711;
                            var118 = (int)(1782869117403196239L ^ var3 ^ -1046942764904112979L);

                            try {
                                var5 += 2;
                                if ((-2164628931576531547L ^ var3 | 1L) == 0L) {
                                    throw new IllegalStateException();
                                }

                                var4 = Integer.reverse(Integer.reverse(-301369990 * 1048517139 + 1319864695 ^ var3));
                            } catch (IllegalStateException var13) {
                                var4 = (-301369990 * 1048517139 + 1319864695 ^ var3) + -1423571485 - -1423571485;
                            }
                            continue;
                        }
                    } else {
                        if (var5 == -521023862) {
                            int var123 = (Integer.rotateRight(-2016560034 ^ var3, 3) - 1984392861) * -2016560033;
                            var2 = Float.intBitsToFloat(Integer.rotateLeft(-2114878512 ^ -2114879432, 20));

                            try {
                                var5 -= 4;
                                if ((8598895291058559347L ^ var3 | 1L) == 0L) {
                                    throw new NoSuchElementException();
                                }

                                var4 = (922043834 * 1048517139 + 1319864695 ^ var3) + 1187876027 - 1187876027;
                            } catch (NoSuchElementException var15) {
                                var4 = (922043834 * 1048517139 + 1319864695 ^ var3) + 1871564221 - 1871564221;
                            }

                            var5 -= 5;
                            continue;
                        }

                        if (var5 == -301369990) {
                            int var122 = (Integer.rotateRight(1402228415 ^ var3, 13) - 592652380) * 1402228415;
                            var1 = id_6206(
                                class_3532.method_15363(var0, Float.intBitsToFloat(-35122442 ^ 1062998774), id_6207(Integer.reverse(-684836567) ^ -701991701))
                            );
                            if (var1 <= Float.intBitsToFloat(Integer.reverse(-1699894915) ^ -30034599)) {
                                try {
                                    var5--;
                                    var4 = 1363745138 * 1048517139 + 1319864695 ^ var3 ^ -175357937 ^ -175357937;
                                } catch (IllegalStateException var17) {
                                    var4 = (int)(1363745138 * 1048517139 + 1319864695 ^ var3 ^ -6317886143564616078L ^ -6317886143564616078L);
                                }
                            } else {
                                try {
                                    var5 -= 5;
                                    if ((-7572843410980899295L ^ var3 | 1L) == 0L) {
                                        throw new NoSuchElementException();
                                    }

                                    var4 = (int)(-1606577026 * 1048517139 + 1319864695 ^ var3 ^ -5644739732718485699L ^ -5644739732718485699L);
                                } catch (NoSuchElementException var16) {
                                    var4 = Integer.reverse(Integer.reverse(-1606577026 * 1048517139 + 1319864695 ^ var3));
                                }

                                var5 += 3;
                            }
                            continue;
                        }

                        int var121 = Integer.rotateRight(416941798 ^ var3, 6) - 113538325;
                    }
                    break;
                case 11:
                    if (var5 == -1693679813) {
                        int var114 = (Integer.rotateLeft(1599772533 ^ var3, 14) - -1873414554) * 1599772533;
                        var114 = (int)(-7068336633089299633L ^ var3 ^ -8079313583043209727L);
                        var2 = Float.intBitsToFloat(Integer.rotateLeft(-334519119 ^ -1972815049, 17));
                        var114 = (int)(-3153205615105596008L ^ var3 ^ -2515591303277443670L);
                        var4 = Integer.reverse(Integer.reverse(-967538398 * 1048517139 + 1319864695 ^ var3));
                        var114 = (int)(5678175805320323067L ^ var3 ^ 2373357525439426632L);
                        var4 = (int)(922043834 * 1048517139 + 1319864695 ^ var3 ^ 7378326413552381078L ^ 7378326413552381078L);
                        var5 -= 4;
                        continue;
                    }

                    if (var5 == 841615259) {
                        int var111 = (Integer.rotateRight(1178766807 ^ var3, 11) - -2039690172) * 1178766807;
                        var4 = (int)(234073443 * 1048517139 + 1319864695 ^ var3 ^ 7124104972012745132L ^ 7124104972012745132L);
                        var111 = (Integer.rotateRight(-1061798566 ^ var3, 11) + 1517227297) * -1061798565;
                        var4 = (-1752214516 * 1048517139 + 1319864695 ^ var3) + -1926510761 - -1926510761;
                        var111 = Integer.rotateRight(592412903 ^ var3, 7) - 1258175284;
                        var4 = (-301369990 * 1048517139 + 1319864695 ^ var3) + 1596034019 - 1596034019;
                        var5++;
                        continue;
                    }

                    if (var5 == -311513861) {
                        int var109 = Integer.rotateLeft(-67608096 ^ var3, 18) + -2022606501;
                        var4 = (int)(-301369990 * 1048517139 + 1319864695 ^ var3 ^ -7283199649334482006L ^ -7283199649334482006L);
                        var109 = Integer.rotateLeft(-1858239324 ^ var3, 5) - -1697599721;
                        var5--;
                        continue;
                    }

                    if (var5 == 1650680811) {
                        int var107 = (Integer.rotateLeft(-1452509540 ^ var3, 8) - -2004878305) * -1452509539;
                        var2 = Float.intBitsToFloat(Integer.reverse(447722113) ^ -1105957694);
                        var4 = -320280067 * 1048517139 + 1319864695 ^ var3;
                        var107 = (Integer.rotateRight(232688115 ^ var3, 4) + -1303358552) * 232688115;
                        var4 = 922043834 * 1048517139 + 1319864695 ^ var3 ^ -169069933 ^ -169069933;
                        var5 += 3;
                        continue;
                    }

                    if (var5 == -506814181) {
                        int var104 = Integer.rotateRight(-1116929845 ^ var3, 10) + -191842352;
                        var2 = id_5911(-1963316227 + -1270492157);
                        var4 = 922043834 * 1048517139 + 1319864695 ^ var3;
                        var104 = (Integer.rotateLeft(1028324669 ^ var3, 10) - 1886538142) * 1028324669;
                        var104 = (int)(-2160539680314545L ^ var3 ^ 6588910403302478369L);
                        continue;
                    }

                    int var103 = Integer.rotateLeft(1363062824 ^ var3, 13) + -621480941;
                    break;
                case 12:
                    if (var5 > 335156012) {
                        if (var5 == 407134252) {
                            int var96 = (Integer.rotateLeft(-1391403496 ^ var3, 8) + -110590941) * -1391403495;
                            if (var1 <= Float.intBitsToFloat(20666616 + 1096460040)) {
                                var4 = Integer.reverse(Integer.reverse(-230793396 * 1048517139 + 1319864695 ^ var3));
                                var96 = Integer.rotateRight(-1143787537 ^ var3, 10) - -1024430804;
                                var5--;
                            } else {
                                var96 = (int)(-1802636042068721970L ^ var3 ^ 9031079449113288742L);
                                var4 = Integer.reverse(Integer.reverse(-1389053203 * 1048517139 + 1319864695 ^ var3));
                                var96 = (int)(8820624452543833109L ^ var3 ^ -5541220517856585469L);
                                var4 = (-521023862 * 1048517139 + 1319864695 ^ var3) + -249763311 - -249763311;
                                var5 += 2;
                            }
                            continue;
                        }

                        if (var5 == 1400702764) {
                            int var95 = (Integer.rotateRight(952385599 ^ var3, 10) - -467573028) * 952385599;
                            var2 = Float.intBitsToFloat(-1273939130 ^ -1959305952);

                            try {
                                var5 -= 4;
                                if ((-416759452880065347L ^ var3 | 1L) == 0L) {
                                    throw new IllegalStateException();
                                }

                                var4 = 922043834 * 1048517139 + 1319864695 ^ var3 ^ -491739856 ^ -491739856;
                            } catch (IllegalStateException var20) {
                                var4 = 922043834 * 1048517139 + 1319864695 ^ var3 ^ 1755193502 ^ 1755193502;
                            }
                            continue;
                        }

                        if (var5 == 1955676156) {
                            int var93 = Integer.rotateLeft(959831589 ^ var3, 10) - -236747338;
                            var93 = (int)(-322165599283909809L ^ var3 ^ 2107828774068837087L);
                            var4 = Integer.reverse(Integer.reverse(-301369990 * 1048517139 + 1319864695 ^ var3));
                            var5 -= 5;
                            continue;
                        }
                    } else {
                        if (var5 == -230793396) {
                            int var101 = (Integer.rotateRight(1117971698 ^ var3, 11) + 370628745) * 1117971699;
                            var2 = Float.intBitsToFloat(-1265046454 - 1977989399);
                            var101 = (int)(-3790253630276143512L ^ var3 ^ 6755260013934426909L);
                            var4 = Integer.reverse(Integer.reverse(922043834 * 1048517139 + 1319864695 ^ var3));
                            var5 += 5;
                            continue;
                        }

                        if (var5 == 335156012) {
                            int var100 = (Integer.rotateRight(711454227 ^ var3, 8) + 653489032) * 711454227;

                            try {
                                var5++;
                                if ((6194730180484438175L ^ var3 | 1L) == 0L) {
                                    throw new UnsupportedOperationException();
                                }

                                var4 = (int)(-301369990 * 1048517139 + 1319864695 ^ var3 ^ -2988034978949221052L ^ -2988034978949221052L);
                            } catch (UnsupportedOperationException var7) {
                                var4 = -301369990 * 1048517139 + 1319864695 ^ var3 ^ 1492659302 ^ 1492659302;
                            }

                            var5 += 2;
                            continue;
                        }
                    }
                    break;
                case 14:
                    if (var5 == 1609513086) {
                        int var91 = Integer.rotateRight(-2078163026 ^ var3, 3) - 74700109;
                        var4 = (1873035668 * 1048517139 + 1319864695 ^ var3) + -1738400734 - -1738400734;
                        var91 = (Integer.rotateLeft(1208621016 ^ var3, 12) + -1114209693) * 1208621017;

                        try {
                            var5 -= 3;
                            if ((4148814597735789901L ^ var3 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var4 = Integer.reverse(Integer.reverse(-301369990 * 1048517139 + 1319864695 ^ var3));
                        } catch (IllegalStateException var14) {
                            var4 = -301369990 * 1048517139 + 1319864695 ^ var3 ^ -2130660161 ^ -2130660161;
                        }
                        continue;
                    }

                    if (var5 == -1606577026) {
                        int var89 = (Integer.rotateRight(2029207806 ^ var3, 18) - -1445822979) * 2029207807;
                        if (var1 <= Float.intBitsToFloat(id_6208(-1692632700 ^ 1528592513, 22))) {
                            var4 = -1021423930 * 1048517139 + 1319864695 ^ var3 ^ 1088357460 ^ 1088357460;
                        } else {
                            var4 = (579183779 * 1048517139 + 1319864695 ^ var3) + 265278332 - 265278332;
                            var89 = (Integer.rotateLeft(-1111524400 ^ var3, 10) + -24273557) * -1111524399;
                            var4 = 711425586 * 1048517139 + 1319864695 ^ var3 ^ 572995565 ^ 572995565;
                            var5 -= 3;
                        }
                        continue;
                    }

                    int var86 = (Integer.rotateLeft(-1605242499 ^ var3, 7) - 1850334558) * -1605242499;
                    var86 = (int)(7125643764581067599L ^ var3 ^ 4895556943411243031L);
                    if (var5 == -1492658994) {
                        var86 = (Integer.rotateLeft(1763399736 ^ var3, 16) + -1095938557) * 1763399737;
                        var4 = Integer.reverse(Integer.reverse(-301369990 * 1048517139 + 1319864695 ^ var3));
                        continue;
                    }
                    break;
                case 15:
                    if (var5 == 152376671) {
                        int var85 = (Integer.rotateLeft(-353416976 ^ var3, 16) + 2002220107) * -353416975;

                        try {
                            var4 = Integer.reverse(Integer.reverse(-301369990 * 1048517139 + 1319864695 ^ var3));
                        } catch (NoSuchElementException var11) {
                            var4 = -301369990 * 1048517139 + 1319864695 ^ var3 ^ -224045001 ^ -224045001;
                        }
                        continue;
                    }

                    if (var5 == 1165728783) {
                        int var83 = Integer.rotateRight(-1615783029 ^ var3, 6) + 1523578128;
                        var4 = 53996767 * 1048517139 + 1319864695 ^ var3 ^ 1893854067 ^ 1893854067;
                        var83 = (Integer.rotateLeft(-2013783696 ^ var3, 3) + 2070459339) * -2013783695;

                        try {
                            var5 += 3;
                            if ((1920944809094745761L ^ var3 | 1L) == 0L) {
                                throw new IllegalArgumentException();
                            }

                            var4 = -301369990 * 1048517139 + 1319864695 ^ var3 ^ 923561985 ^ 923561985;
                        } catch (IllegalArgumentException var12) {
                            var4 = -301369990 * 1048517139 + 1319864695 ^ var3 ^ 1648629914 ^ 1648629914;
                        }

                        var5 += 4;
                        continue;
                    }

                    int var10000 = Integer.rotateRight(1714735818 ^ var3, 15) + 1690447281;
                    if (var5 == 1814655887) {
                        var10000 = Integer.rotateLeft(-1492961215 ^ var3, 7) + 1036087066;
                        var10000 = (int)(7327803528696884047L ^ var3 ^ -3348282174490450254L);

                        try {
                            var5 -= 4;
                            if ((3749727391272140421L ^ var3 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var4 = -301369990 * 1048517139 + 1319864695 ^ var3 ^ 942157333 ^ 942157333;
                        } catch (NoSuchElementException var6) {
                            var4 = -301369990 * 1048517139 + 1319864695 ^ var3;
                        }

                        var5 -= 4;
                        continue;
                    }
            }

            int var164 = Integer.rotateRight(-642356254 ^ var3, 14) + 1635037081;
            var4 = Integer.reverse(Integer.reverse(-301369990 * 1048517139 + 1319864695 ^ var3));
        }
    }

    private static String id_6209(String var0, int var1, int var2, int var3) {
        int var6 = -619249133;
        var6 = Integer.rotateLeft(var6 * 35054015, 13) ^ -1457275289;
        var6 = var1 ^ var6;
        int var7 = var6 ^ 1855370918;
        if ((var7 ^ var6) != 1855370918) {
            int var10000 = (-1249790795 ^ var6) + 1342309853;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ 1740038437) + var5 ^ id_6180, 17) ^ var2 + id_1962);
        }

        return new String(var4);
    }

    private static float id_6210(class_1309 var0) {
        int var1 = id_6203.id_6204(-608836706);
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -1561438993;
        if ((var2 ^ var1) != -1561438993) {
            int var10000 = (Integer.rotateLeft(2036053873 ^ var1, 18) + -1233594902) * 2036053873;
            var10000 = (int)(-4906362504166970545L ^ var1 ^ -3465375764802119165L);
        }

        return var0.method_36455();
    }

    private static float id_3189(float var0, float var1) {
        int var2 = -1647798926;
        var2 = Integer.rotateLeft(var2 * -2146039817, 4) ^ -1308076667;
        var2 = Integer.rotateLeft(Float.floatToIntBits(var1) ^ var2, 5);
        int var3 = var2 ^ 89576703;
        if ((var3 ^ var2) != 89576703) {
            int var10000 = (-1734458995 ^ var2) - -1322423812;
        }

        return id_2848(var0, var1);
    }

    private static float id_6211(int var0) {
        int var1 = -1847142613;
        var1 = Integer.rotateLeft(var1 * 682086729, 6) ^ -1280203638;
        int var2 = var1 ^ -328020210;
        if ((var2 ^ var1) != -328020210) {
            int var10000 = (2106857509 ^ var1) - 1540459040;
        }

        return Float.intBitsToFloat(var0);
    }

    private static class_241 id_1317(float var0, float var1, float var2) {
        int var3 = 390672641;
        var3 = Integer.rotateLeft(var3 * -2002546809, 3) ^ -1316136480;
        var3 = Integer.rotateLeft(Float.floatToIntBits(var0) ^ var3, 13);
        var3 = Integer.rotateLeft(Float.floatToIntBits(var1) ^ var3, 16);
        int var4 = var3 ^ -29107407;
        if ((var4 ^ var3) != -29107407) {
            int var10000 = (-385160656 ^ var3) + 1964485537;
        }

        return id_6196(var0, var1, var2);
    }

    private static class_241 id_0929(ElytraBoosterModule var0, float var1, float var2) {
        int var3 = -1571972815;
        var3 = Integer.rotateLeft(var3 * 713157059, 16) ^ -1711513134;
        var3 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var3, 19);
        var3 = Float.floatToIntBits(var1) ^ var3;
        int var4 = var3 ^ 594267040;
        if ((var4 ^ var3) != 594267040) {
            int var10000 = (-2128194927 ^ var3) - 1624129820;
        }

        return var0.id_6186(var1, var2);
    }

    private static boolean id_6212(Cls_575 var0, Cls_743 var1) {
        int var2 = id_6203.id_6204(1486397709);
        var2 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 27);
        var2 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 16);
        int var3 = var2 ^ 1726146257;
        if ((var3 ^ var2) != 1726146257) {
            int var10000 = (Integer.rotateLeft(1048201180 ^ var2, 10) - -1792257313) * 1048201181;
        }

        return var0.id_0172(var1);
    }

    private static float Cls_471(class_1309 var0) {
        int var1 = 1788635139;
        var1 = Integer.rotateLeft(var1 * 1384428163, 20) ^ -1035276681;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 173528303;
        if ((var2 ^ var1) != 173528303) {
            int var10000 = (1623964908 ^ var1) + 1388600688;
        }

        return var0.method_36454();
    }

    private static float id_6213(class_1309 var0) {
        int var1 = -2050410824;
        var1 = Integer.rotateLeft(var1 * 682627495, 28) ^ -1463104277;
        int var2 = var1 ^ -35078614;
        if ((var2 ^ var1) != -35078614) {
            int var10000 = (2015463570 ^ var1) + 466608232;
        }

        return var0.method_36454();
    }

    private static class_241 id_6214(float var0, float var1, float var2) {
        int var3 = -1660725332;
        var3 = Integer.rotateLeft(var3 * 1996713555, 20) ^ 1434499422;
        var3 = Float.floatToIntBits(var0) ^ var3;
        int var4 = var3 ^ -808308669;
        if ((var4 ^ var3) != -808308669) {
            int var10000 = (1389455343 ^ var3) + 1509356421;
        }

        return id_6196(var0, var1, var2);
    }

    private static float id_4789(int var0) {
        int var1 = 647722493;
        var1 = Integer.rotateLeft(var1 * -686858075, 6) ^ -1807299659;
        var1 = var0 ^ var1;
        int var2 = var1 ^ -1748984465;
        if ((var2 ^ var1) != -1748984465) {
            int var10000 = (-1319376750 ^ var1) + 1157619919;
        }

        return Float.intBitsToFloat(var0);
    }

    private static float id_6188(Cls_366 var0) {
        int var1 = 2084087363;
        var1 = Integer.rotateLeft(var1 * 1355353427, 28) ^ -1251742892;
        int var2 = var1 ^ -762756844;
        if ((var2 ^ var1) != -762756844) {
            int var10000 = (-1364072617 ^ var1) + -263406801;
        }

        return var0.id_0175();
    }

    private static float id_6197(float var0) {
        int var1 = id_6203.id_6204(-591020416);
        var1 = Integer.rotateRight(Float.floatToIntBits(var0) ^ var1, 12);
        int var2 = var1 ^ -1217420458;
        if ((var2 ^ var1) != -1217420458) {
            int var10000 = (Integer.rotateRight(1806310870 ^ var1, 16) - 234306597) * 1806310871;
        }

        return id_6202(var0);
    }

    private static float id_5911(int var0) {
        int var1 = id_6203.id_6204(-341836164);
        var1 = Integer.rotateRight(var0 ^ var1, 18);
        int var2 = var1 ^ 898426594;
        if ((var2 ^ var1) != 898426594) {
            int var10000 = (Integer.rotateRight(-569173858 ^ var1, 14) - -391275939) * -569173857;
        }

        return Float.intBitsToFloat(var0);
    }

    private static float id_6207(int var0) {
        int var1 = id_6203.id_6204(157694859);
        var1 = var0 ^ var1;
        int var2 = var1 ^ 2138140138;
        if ((var2 ^ var1) != 2138140138) {
            int var10000 = Integer.rotateLeft(1981240929 ^ var1, 17) + 1362171130;
            var10000 = (int)(-5429660701036319921L ^ var1 ^ 993187866294666394L);
        }

        return Float.intBitsToFloat(var0);
    }

    private static float id_2916(int var0) {
        int var1 = 1268097270;
        var1 = Integer.rotateLeft(var1 * -1318766775, 10) ^ -1809886139;
        var1 = Integer.rotateRight(var0 ^ var1, 21);
        int var2 = var1 ^ 28696724;
        if ((var2 ^ var1) != 28696724) {
            int var10000 = (1243627618 ^ var1) + -708561286;
        }

        return Float.intBitsToFloat(var0);
    }

    private static float id_6201(int var0) {
        int var1 = 1833829514;
        var1 = Integer.rotateLeft(var1 * 482729953, 13) ^ 993331840;
        int var2 = var1 ^ 2121123142;
        if ((var2 ^ var1) != 2121123142) {
            int var10000 = (321110476 ^ var1) + 856583356;
        }

        return Float.intBitsToFloat(var0);
    }

    private static float id_6198(int var0) {
        int var1 = -1903979081;
        var1 = Integer.rotateLeft(var1 * 690874695, 15) ^ -940487937;
        var1 = var0 ^ var1;
        int var2 = var1 ^ -722476467;
        if ((var2 ^ var1) != -722476467) {
            int var10000 = (1517058042 ^ var1) - 1144753949;
        }

        return Float.intBitsToFloat(var0);
    }

    private static String[] id_6185(String var0) {
        int var5 = -1710743344;
        var5 = Integer.rotateLeft(var5 * -1447399217, 23) ^ -568009777;
        var5 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var5;
        int var6 = var5 ^ -547291859;
        if ((var6 ^ var5) != -547291859) {
            int var10000 = (1164500477 ^ var5) + -2095002546;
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

    private static float id_6199(float var0) {
        int var1 = -1178568563;
        var1 = Integer.rotateLeft(var1 * 1912671843, 22) ^ 259924603;
        int var2 = var1 ^ 653172338;
        if ((var2 ^ var1) != 653172338) {
            int var10000 = (-1624316161 ^ var1) + -1502573388;
        }

        return id_6205(var0);
    }

    private static String[] vb8zyo6x(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static float id_6191(float var0, float var1) {
        int var2 = 4706335;
        var2 = Integer.rotateLeft(var2 * -947020853, 18) ^ -2090437816;
        var2 = Float.floatToIntBits(var0) ^ var2;
        var2 = Float.floatToIntBits(var1) ^ var2;
        int var3 = var2 ^ -1251920558;
        if ((var3 ^ var2) != -1251920558) {
            int var10000 = (-1255742131 ^ var2) + 304478405;
        }

        return Math.min(var0, var1);
    }

    private static float id_4786(Cls_366 var0) {
        int var1 = 225544984;
        var1 = Integer.rotateLeft(var1 * -358685821, 13) ^ -1473686982;
        int var2 = var1 ^ 1531546566;
        if ((var2 ^ var1) != 1531546566) {
            int var10000 = (1446510814 ^ var1) - 1488746342;
        }

        return var0.id_0175();
    }

    private static boolean id_6195() {
        int var0 = id_6203.id_6204(783046339);
        int var1 = var0 ^ 558008690;
        if ((var1 ^ var0) != 558008690) {
            int var10000 = (Integer.rotateLeft(267313073 ^ var0, 4) + -229984854) * 267313073;
            var10000 = (int)(-3648916751299318961L ^ var0 ^ 2191145367175182185L);
        }

        return Cls_834.id_0021();
    }

    private static float id_6200(float var0) {
        int var1 = id_6203.id_6204(1622572980);
        int var2 = var1 ^ 2124157776;
        if ((var2 ^ var1) != 2124157776) {
            int var10000 = Integer.rotateLeft(506096868 ^ var1, 6) - -1417621801;
        }

        return id_6190(var0);
    }

    private static int id_6208(int var0, int var1) {
        int var2 = id_6203.id_6204(426534726);
        var2 = Integer.rotateLeft(var0 ^ var2, 18);
        var2 = var1 ^ var2;
        int var3 = var2 ^ -1659314943;
        if ((var3 ^ var2) != -1659314943) {
            int var10000 = Integer.rotateRight(-2072724921 ^ var2, 3) - 243281364;
        }

        return Integer.rotateLeft(var0, var1);
    }

    private static float id_6193(int var0) {
        int var1 = 1957097242;
        var1 = Integer.rotateLeft(var1 * 1154780067, 22) ^ -789623331;
        var1 = var0 ^ var1;
        int var2 = var1 ^ 24044883;
        if ((var2 ^ var1) != 24044883) {
            int var10000 = (1976044105 ^ var1) + -1724597957;
        }

        return Float.intBitsToFloat(var0);
    }

    private static float id_6192(float var0, float var1) {
        int var2 = -397051934;
        var2 = Integer.rotateLeft(var2 * -1381536075, 26) ^ 426676485;
        var2 = Float.floatToIntBits(var0) ^ var2;
        int var3 = var2 ^ -1363367811;
        if ((var3 ^ var2) != -1363367811) {
            int var10000 = (1189732255 ^ var2) + -344369789;
        }

        return Math.max(var0, var1);
    }

    private static float id_6206(float var0) {
        int var1 = 331460928;
        var1 = Integer.rotateLeft(var1 * -687021987, 20) ^ 1796651604;
        int var2 = var1 ^ 1766406403;
        if ((var2 ^ var1) != 1766406403) {
            int var10000 = (2055768131 ^ var1) + -653648120;
        }

        return Math.abs(var0);
    }

    private static void id_6194() {
        int var0 = 1743231039;
        var0 = Integer.rotateLeft(var0 * -1799221121, 10) ^ -423620992;
        int var1 = var0 ^ -944041598;
        if ((var1 ^ var0) != -944041598) {
            int var10000 = (-1604548163 ^ var0) - 355374754;
        }

        Cls_834.id_0022();
    }

    public class_241 id_6215(class_1309 var1) {
        float var2 = 0.0F;
        class_241 var3 = null;
        int var6 = 0;
        int var4 = -815977589;
        var4 = Integer.rotateLeft(var4 * 1329103333, 12) ^ -2106975491;
        var4 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var4, 21);
        int var5 = var4 ^ -763668005;

        while (true) {
            var6 = var5 ^ var4;
            if (var6 > 115328230) {
                if (var6 > 997849189) {
                    if (var6 > 1669910796) {
                        if (var6 > 1920355069) {
                            if (var6 == 2027717981) {
                                int var66 = Integer.rotateLeft(1511194028 ^ var4, 14) - -324380913;
                                if (!this.id_4739.id_0172(this.id_2869)) {
                                    try {
                                        var5 = (int)(var4 ^ 997849189 ^ -68051599932959585L ^ -68051599932959585L);
                                    } catch (ArithmeticException var15) {
                                        var5 = var4 ^ 997849189 ^ -1547693505 ^ -1547693505;
                                    }

                                    var6--;
                                } else {
                                    try {
                                        if ((-4588593302695292469L ^ var4 | 1L) == 0L) {
                                            throw new IllegalStateException();
                                        }

                                        var5 = (var4 ^ 1669910796) + 1470059891 - 1470059891;
                                    } catch (IllegalStateException var14) {
                                        var5 = (var4 ^ 1669910796) + -1026479353 - -1026479353;
                                    }

                                    var6 += 5;
                                }
                                continue;
                            }

                            if (var6 == 2032970251) {
                                int var64 = (Integer.rotateRight(-2117878890 ^ var4, 3) - -1156491675) * -2117878889;
                                var3 = new class_241(
                                    Float.intBitsToFloat(Integer.rotateLeft(-756394737 ^ -756395273, 19)), Float.intBitsToFloat(-1820607586 - 1404812190)
                                );
                                var5 = Integer.reverse(Integer.reverse(var4 ^ 1621014088));
                                var64 = (Integer.rotateLeft(-828513284 ^ var4, 12) - 159136447) * -828513283;
                                var5 = (var4 ^ 1213076132) + 1959398239 - 1959398239;
                                continue;
                            }

                            int var10000 = (Integer.rotateLeft(1917194224 ^ var4, 17) + -623276725) * 1917194225;
                        } else {
                            if (var6 == 1903393993) {
                                int var69 = Integer.rotateLeft(-1983942332 ^ var4, 4) - -1299425673;
                                var5 = (var4 ^ -1838426569) + 1568177842 - 1568177842;
                                var69 = Integer.rotateLeft(912026728 ^ var4, 9) + -1718698029;

                                try {
                                    var5 = Integer.reverse(Integer.reverse(var4 ^ -763668005));
                                } catch (ArithmeticException var9) {
                                    var5 = Integer.reverse(Integer.reverse(var4 ^ -763668005));
                                }

                                var6++;
                                continue;
                            }

                            if (var6 == 1920355069) {
                                int var67 = (Integer.rotateLeft(1754430645 ^ var4, 16) - -1373980378) * 1754430645;
                                var67 = (int)(-6187714405781410993L ^ var4 ^ 6368234021561366928L);
                                var5 = Integer.reverse(Integer.reverse(var4 ^ -763668005));
                                var6 += 4;
                                continue;
                            }
                        }
                    } else if (var6 > 1171340032) {
                        if (var6 == 1213076132) {
                            return var3;
                        }

                        if (var6 == 1669910796) {
                            int var71 = (Integer.rotateLeft(1343830744 ^ var4, 13) + -1217675421) * 1343830745;
                            var3 = id_6214(id_6213(var1), var1.method_36455(), Float.intBitsToFloat(562034413 + 508855284));
                            var5 = var4 ^ 225170359;
                            var71 = (Integer.rotateLeft(355242652 ^ var4, 5) - -1799135201) * 355242653;
                            var5 = var4 ^ 1213076132 ^ 1990243891 ^ 1990243891;
                            var6 += 3;
                            continue;
                        }
                    } else {
                        if (var6 == 1134930230) {
                            int var75 = (Integer.rotateRight(-1899856994 ^ var4, 4) - 1307219805) * -1899856993;
                            if (id_6212(this.id_4739, this.id_4449)) {
                                try {
                                    var6++;
                                    var5 = var4 ^ -1888253284 ^ -1386435776 ^ -1386435776;
                                } catch (IllegalStateException var13) {
                                    var5 = (var4 ^ -1888253284) + 1332923771 - 1332923771;
                                }

                                var6 += 2;
                            } else {
                                var75 = (int)(4696109332478184228L ^ var4 ^ 2336758215711076230L);
                                var5 = (var4 ^ 885944242) + 460382191 - 460382191;
                                var75 = (int)(-1112751435974398244L ^ var4 ^ -7954181220674417460L);
                                var5 = (int)(var4 ^ -1634437086 ^ -1951816337907893735L ^ -1951816337907893735L);
                                var6 -= 3;
                            }
                            continue;
                        }

                        if (var6 == 1171340032) {
                            int var73 = (Integer.rotateRight(294185755 ^ var4, 5) + 603068288) * 294185755;
                            var5 = (var4 ^ -763668005) + 1491901593 - 1491901593;
                            var73 = Integer.rotateLeft(-1520311444 ^ var4, 7) - 188229967;
                            var6 += 3;
                            continue;
                        }
                    }
                } else if (var6 > 595720295) {
                    if (var6 > 645355926) {
                        if (var6 == 665400618) {
                            int var81 = Integer.rotateLeft(1084129445 ^ var4, 11) - -678481098;
                            var81 = (int)(-9066820718765479089L ^ var4 ^ -6899370480672134775L);
                            if (!this.id_4739.id_0172(this.id_6176)) {
                                var5 = var4 ^ 1226132407;
                                var81 = (Integer.rotateLeft(-1142013420 ^ var4, 10) - -969433177) * -1142013419;
                                var5 = (int)(var4 ^ 1134930230 ^ -5379657910889511152L ^ -5379657910889511152L);
                            } else {
                                var5 = var4 ^ -1613727543 ^ -224755100 ^ -224755100;
                                var81 = (Integer.rotateRight(-227832905 ^ var4, 17) - 1600359012) * -227832905;
                            }
                            continue;
                        }

                        if (var6 == 997849189) {
                            int var78 = Integer.rotateLeft(-1121151860 ^ var4, 10) - -322724817;
                            if (this.id_4739.id_0172(this.Cls_312)) {
                                var5 = Integer.reverse(Integer.reverse(var4 ^ -1431558164));
                                var78 = (Integer.rotateRight(1726161203 ^ var4, 15) + 2044634216) * 1726161203;
                                var5 = var4 ^ 597702630;
                                var6++;
                            } else {
                                var5 = (var4 ^ 300738608) + 182249712 - 182249712;
                                var78 = (Integer.rotateRight(2145121843 ^ var4, 18) + -2147455128) * 2145121843;
                                var5 = (int)(var4 ^ 2032970251 ^ -5881536255934910554L ^ -5881536255934910554L);
                                var6--;
                            }
                            continue;
                        }
                    } else {
                        if (var6 == 597702630) {
                            int var88 = Integer.rotateRight(-625375194 ^ var4, 14) - -2133517355;
                            var3 = id_6196(var1.method_36454(), var1.method_36455(), Float.intBitsToFloat(Integer.rotateLeft(-1535017516 ^ 1025043925, 18)));
                            var5 = (var4 ^ 1213076132) + -641116258 - -641116258;
                            var88 = Integer.rotateRight(-791618714 ^ var4, 13) - 1302868117;
                            var6 += 3;
                            continue;
                        }

                        if (var6 == 645355926) {
                            int var85 = (Integer.rotateRight(-1830225802 ^ var4, 5) - -829180539) * -1830225801;
                            var5 = var4 ^ 289659144;
                            var85 = (Integer.rotateRight(1557137171 ^ var4, 14) + 1099856520) * 1557137171;
                            var5 = var4 ^ -763668005;
                            var85 = (Integer.rotateLeft(1145490964 ^ var4, 11) - 1223725991) * 1145490965;
                            var6++;
                            continue;
                        }
                    }
                } else {
                    if (var6 == 118271805) {
                        int var94 = Integer.rotateLeft(517625357 ^ var4, 6) - -1060238642;
                        var94 = (int)(-2564527102077113521L ^ var4 ^ 941396470579860736L);
                        var5 = (int)(var4 ^ 719033319 ^ -7797230631643316833L ^ -7797230631643316833L);
                        var94 = (Integer.rotateLeft(1074253392 ^ var4, 11) + -984638741) * 1074253393;
                        var94 = (int)(7785147149235277291L ^ var4 ^ 3556621131923420613L);
                        var5 = var4 ^ -763668005;
                        var6 += 4;
                        continue;
                    }

                    if (var6 == 535512141) {
                        int var92 = (Integer.rotateLeft(-82072876 ^ var4, 18) - 1823952615) * -82072875;
                        var5 = (int)(var4 ^ -299851703 ^ 2757453525872251046L ^ 2757453525872251046L);
                        var92 = (Integer.rotateRight(1987797375 ^ var4, 17) - 1565420956) * 1987797375;
                        var5 = (var4 ^ -763668005) + 1672271595 - 1672271595;
                        continue;
                    }

                    if (var6 == 595720295) {
                        int var90 = (Integer.rotateRight(846836351 ^ var4, 9) - 555367580) * 846836351;
                        var90 = (int)(-3216832457338859033L ^ var4 ^ -385040114332988570L);
                        var5 = var4 ^ -763668005 ^ 2014414490 ^ 2014414490;
                        var6 += 2;
                        continue;
                    }
                }
            } else if (var6 > -1058740485) {
                if (var6 > -524471693) {
                    if (var6 > -395256472) {
                        if (var6 == -275191583) {
                            int var102 = Integer.rotateRight(1479104071 ^ var4, 14) - -1319169580;
                            var5 = (int)(var4 ^ -825399560 ^ 7568743615591538637L ^ 7568743615591538637L);
                            var102 = Integer.rotateRight(418987146 ^ var4, 6) + 176944113;
                            var5 = var4 ^ -763668005 ^ 1525451656 ^ 1525451656;
                            var6 -= 5;
                            continue;
                        }

                        if (var6 == 115328230) {
                            int var99 = (Integer.rotateRight(1656044147 ^ var4, 15) + -128994520) * 1656044147;
                            var5 = (int)(var4 ^ -1557197767 ^ -7999181899598152986L ^ -7999181899598152986L);
                            var99 = (Integer.rotateRight(357448243 ^ var4, 5) + -1730761880) * 357448243;
                            var5 = (int)(var4 ^ 2102618160 ^ 1856586565499312617L ^ 1856586565499312617L);
                            var99 = Integer.rotateRight(2142101187 ^ var4, 18) + 2053871832;
                            var5 = Integer.reverse(Integer.reverse(var4 ^ -763668005));
                            var6 += 2;
                            continue;
                        }

                        int var98 = (Integer.rotateRight(311274035 ^ var4, 5) + 1132804968) * 311274035;
                    } else {
                        if (var6 == -473823299) {
                            int var105 = Integer.rotateRight(848265794 ^ var4, 9) + 599680313;
                            var3 = new class_241(Float.intBitsToFloat(Integer.reverse(1414142683) ^ -459779542), Float.intBitsToFloat(-480560818 - -1550108338));

                            try {
                                var6 -= 2;
                                if ((8134278254386145311L ^ var4 | 1L) == 0L) {
                                    throw new IllegalStateException();
                                }

                                var5 = var4 ^ 1213076132;
                            } catch (IllegalStateException var16) {
                                var5 = (var4 ^ 1213076132) + -1663983423 - -1663983423;
                            }

                            var6 -= 2;
                            continue;
                        }

                        if (var6 == -395256472) {
                            int var104 = (Integer.rotateRight(564995451 ^ var4, 7) + 408234272) * 564995451;

                            try {
                                var5 = var4 ^ -763668005 ^ 1935909733 ^ 1935909733;
                            } catch (UnsupportedOperationException var7) {
                                var5 = var4 ^ -763668005 ^ 1007964981 ^ 1007964981;
                            }

                            var6--;
                            continue;
                        }
                    }
                } else {
                    if (var6 == -814701210) {
                        int var113 = Integer.rotateLeft(-475382043 ^ var4, 15) - -1778696970;
                        var113 = (int)(2384815260748278607L ^ var4 ^ -2539886041377411104L);
                        var113 = (int)(-8667397377310556939L ^ var4 ^ -8254147919833423169L);
                        var5 = (var4 ^ -262156310) + 699590611 - 699590611;
                        var113 = (int)(-287701776983448891L ^ var4 ^ 4392390613604783570L);
                        var5 = var4 ^ -763668005;
                        continue;
                    }

                    if (var6 == -763668005) {
                        int var110 = Integer.rotateRight(-1747359517 ^ var4, 5) + 1739674296;
                        if (var1 != null) {
                            var5 = (var4 ^ 665400618) + -2063226171 - -2063226171;
                            var110 = Integer.rotateRight(-658948818 ^ var4, 14) - 1120667597;
                            var6 -= 4;
                        } else {
                            var5 = Integer.reverse(Integer.reverse(var4 ^ -1461417729));
                            var110 = (Integer.rotateLeft(565225780 ^ var4, 7) - 415374471) * 565225781;
                            var5 = Integer.reverse(Integer.reverse(var4 ^ -473823299));
                            var6 -= 5;
                        }
                        continue;
                    }

                    int var106 = (Integer.rotateLeft(849326552 ^ var4, 9) + 632563811) * 849326553;
                    if (var6 == -524471693) {
                        var106 = Integer.rotateLeft(-2025422484 ^ var4, 3) - 1709656911;
                        var106 = (int)(-8802937683420365804L ^ var4 ^ -6858151983043402118L);
                        var5 = Integer.reverse(Integer.reverse(var4 ^ -1514678211));
                        var106 = (int)(786323055212277112L ^ var4 ^ -3152821062759630846L);
                        var5 = Integer.reverse(Integer.reverse(var4 ^ -763668005));
                        continue;
                    }
                }
            } else if (var6 > -1888253284) {
                if (var6 > -1634437086) {
                    if (var6 == -1613727543) {
                        int var119 = (Integer.rotateLeft(-1534198923 ^ var4, 7) - -242281882) * -1534198923;
                        var119 = (int)(7367701283795692367L ^ var4 ^ 6332205224542429615L);
                        var3 = id_0929(this, var1.method_36454(), id_6210(var1));
                        var5 = (int)(var4 ^ 1213076132 ^ 2411985864896396182L ^ 2411985864896396182L);
                        var119 = Integer.rotateRight(465629154 ^ var4, 6) + 1622846361;
                        var6 -= 5;
                        continue;
                    }

                    if (var6 == -1058740485) {
                        int var118 = (Integer.rotateRight(1196047007 ^ var4, 11) - -1504003972) * 1196047007;
                        var3 = id_6214(id_6213(var1), var1.method_36455(), Float.intBitsToFloat(562034413 + 508855284));

                        try {
                            var6 += 2;
                            if ((-2886686422573197365L ^ var4 | 1L) == 0L) {
                                throw new IllegalArgumentException();
                            }

                            var5 = (var4 ^ 1213076132) + 1880127184 - 1880127184;
                        } catch (IllegalArgumentException var12) {
                            var5 = var4 ^ 1213076132;
                        }

                        var6 -= 5;
                        continue;
                    }

                    int var117 = (Integer.rotateRight(1340424759 ^ var4, 12) - -1323260956) * 1340424759;
                } else {
                    if (var6 == -1725326275) {
                        int var124 = Integer.rotateLeft(-1064884380 ^ var4, 11) - 1421567063;

                        try {
                            var6 -= 2;
                            if ((-5329922511919359559L ^ var4 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var5 = (int)(var4 ^ -763668005 ^ -8536613619204600401L ^ -8536613619204600401L);
                        } catch (IllegalStateException var8) {
                            var5 = var4 ^ -763668005;
                        }

                        var6 += 5;
                        continue;
                    }

                    if (var6 == -1634437086) {
                        int var122 = Integer.rotateLeft(283961965 ^ var4, 5) - 286130798;
                        var122 = (int)(-3288115566877545649L ^ var4 ^ 8489429446052809069L);
                        if (!this.id_4739.id_0172(this.id_6177)) {
                            try {
                                if ((8008029284910972239L ^ var4 | 1L) == 0L) {
                                    throw new UnsupportedOperationException();
                                }

                                var5 = Integer.reverse(Integer.reverse(var4 ^ 2027717981));
                            } catch (UnsupportedOperationException var11) {
                                var5 = (var4 ^ 2027717981) + 207647788 - 207647788;
                            }

                            var6 -= 4;
                        } else {
                            try {
                                var6--;
                                if ((-1734964227984011977L ^ var4 | 1L) == 0L) {
                                    throw new ArithmeticException();
                                }

                                var5 = (var4 ^ -2107314765) + 1446414705 - 1446414705;
                            } catch (ArithmeticException var10) {
                                var5 = (int)(var4 ^ -2107314765 ^ 9020197729827911026L ^ 9020197729827911026L);
                            }
                        }
                        continue;
                    }
                }
            } else {
                if (var6 == -2107314765) {
                    int var132 = Integer.rotateLeft(-828249792 ^ var4, 12) + 167304699;
                    var3 = id_1317(Cls_471(var1), var1.method_36455(), id_6211(-723003516 ^ -350335458));
                    var5 = (int)(var4 ^ 1213076132 ^ -6775284075538093429L ^ -6775284075538093429L);
                    var132 = (Integer.rotateRight(-286429673 ^ var4, 16) - -216140796) * -286429673;
                    continue;
                }

                if (var6 == -1980996006) {
                    int var128 = Integer.rotateLeft(985975757 ^ var4, 10) - 573721870;
                    var128 = (int)(-543134622916744369L ^ var4 ^ 3931786623153888573L);
                    var5 = (var4 ^ -606885110) + -1754316910 - -1754316910;
                    var128 = Integer.rotateLeft(-711177436 ^ var4, 13) - -498419561;
                    var5 = var4 ^ 1297065413;
                    var128 = Integer.rotateRight(529365931 ^ var4, 6) + -696280848;
                    var5 = (int)(var4 ^ -763668005 ^ 6027008309421376741L ^ 6027008309421376741L);
                    continue;
                }

                int var125 = (Integer.rotateLeft(-2062465800 ^ var4, 3) + 561314115) * -2062465799;
                if (var6 == -1888253284) {
                    var125 = (Integer.rotateRight(-1825885602 ^ var4, 5) - -694634339) * -1825885601;
                    var2 = id_3189(var1.method_36454(), var1.method_36455());
                    var3 = new class_241(var2, var2);
                    var5 = (var4 ^ 1213076132) + -1326304092 - -1326304092;
                    continue;
                }
            }

            int var126 = (Integer.rotateLeft(29090076 ^ var4, 3) - 975036831) * 29090077;
            var5 = (var4 ^ -763668005) + -77317329 - -77317329;
        }
    }

    private static CallSite fb3er66zvqhz(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ etmu3gm5e ^ var1.hashCode()) + var5 + rhrxrrom29o + var8 ^ etmu3gm5e, 21) + rhrxrrom29o
                );
            }

            String[] var9 = vb8zyo6x(new String(var7));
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
}
