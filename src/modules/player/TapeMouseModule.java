package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.NoSuchElementException;
import us.movy.moondlc.mixin.accessors.MinecraftClientAccessor;

@ModuleInfo(name = "Tape Mouse", category = ModuleCategory.id_2774, desc = "Automatically holds down mouse buttons")
public class TapeMouseModule extends ModuleBase {
    private final Cls_214 id_1688 = new Cls_214(this, "Attack").id_0305(true);
    private final Cls_214 id_2879 = new Cls_214(this, "Use").id_0305(false);
    private final Cls_366 id_5080 = new Cls_366(this, "Attack delay", this::PositionRenderModule)
        .id_0154(1.0F)
        .id_0155(Float.intBitsToFloat(1628843386 ^ 548810106))
        .id_0156(1.0F)
        .id_0157(Float.intBitsToFloat(-996125316 ^ -2055187076));
    private final Cls_366 id_7256 = new Cls_366(this, "Use delay", this::id_1944)
        .id_0154(1.0F)
        .id_0155(Float.intBitsToFloat(Integer.rotateLeft(-1585797302 ^ -1587906742, 9)))
        .id_0156(1.0F)
        .id_0157(Float.intBitsToFloat(496139901 - -596476291));
    private final Cls_447 id_7257 = new Cls_447();
    private final Cls_447 id_7258 = new Cls_447();
    private final Cls_255<Cls_024> id_7259 = this::id_7260;
    private static final int id_7261 = -102266505;
    private static final int Cls_245 = -1126216868;
    private static final int id_1128 = 1299631296;
    private static final int id_7262 = -640596432;
    private static final int wx8nqgccrf = 543986839;
    private static final int c5f2wrcv = 1556481710;



    private static CallSite wbfxm6doo(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ wx8nqgccrf ^ var1.hashCode()) + var5 + c5f2wrcv + var8 ^ wx8nqgccrf, 11) + c5f2wrcv
                );
            }

            String[] var9 = pwz7pytm2u(new String(var7));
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

    private boolean id_1944() {
        int var1 = -662716222;
        var1 = Integer.rotateLeft(var1 * -1485958933, 16) ^ -1503657884;
        int var2 = var1 ^ 543451219;
        if ((var2 ^ var1) != 543451219) {
            int var10000 = (-132405103 ^ var1) + -1018057867;
        }

        return !this.id_2879.id_0179();
    }

    private void id_7260(Cls_024 var1) {
        int var4 = 0;
        int var2 = -2055726554;
        var2 = Integer.rotateLeft(var2 * -870639755, 15) ^ -968529676;
        var2 = Integer.rotateLeft(System.identityHashCode(this) ^ var2, 25);
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = Integer.rotateLeft(var2 ^ -1963995478, 10);

        while (true) {
            var4 = Integer.rotateRight(var3, 10) ^ var2;
            switch (var4 & 15) {
                case 0:
                case 1:
                case 5:
                case 9:
                case 14:
                case 15:
                default:
                    break;
                case 2:
                    if (var4 == -1813001982) {
                        int var95 = (Integer.rotateLeft(1575076604 ^ var2, 14) - 1655978943) * 1575076605;
                        var3 = Integer.rotateLeft(var2 ^ -1963995478, 10);
                        var4++;
                        continue;
                    }

                    if (var4 == 291283810) {
                        int var94 = Integer.rotateRight(2141373867 ^ var2, 18) + 2031324912;
                        return;
                    }

                    int var91 = Integer.rotateLeft(564400616 ^ var2, 7) + 389794387;
                    if (var4 == 687834450) {
                        var91 = (Integer.rotateLeft(-855361544 ^ var2, 12) + -673159613) * -855361543;
                        var3 = Integer.rotateLeft(var2 ^ -1898301405, 10);
                        var91 = Integer.rotateRight(-1100722097 ^ var2, 10) - 310597836;
                        var3 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var2 ^ -1963995478, 10)));
                        continue;
                    }
                    break;
                case 3:
                    if (var4 == -2041428173) {
                        int var89 = Integer.rotateRight(-699237334 ^ var2, 13) + -128276399;
                        var3 = Integer.rotateLeft(var2 ^ -1963995478, 10);
                        var89 = Integer.rotateLeft(1033240332 ^ var2, 10) - 2038923695;
                        var4 += 2;
                        continue;
                    }
                    break;
                case 4:
                    if (var4 == -1607064332) {
                        int var87 = (Integer.rotateRight(-100207373 ^ var2, 18) + 1261783208) * -100207373;
                        var3 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var2 ^ 1941652675, 10)));
                        var87 = (Integer.rotateRight(-1126875853 ^ var2, 10) + -500168600) * -1126875853;
                        var3 = Integer.rotateLeft(var2 ^ -1963995478, 10) ^ 53469937 ^ 53469937;
                        var4 += 2;
                        continue;
                    }

                    if (var4 == 883223652) {
                        int var85 = (Integer.rotateLeft(1760556156 ^ var2, 16) - -1184089537) * 1760556157;
                        var3 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var2 ^ -2003853597, 10)));
                        var85 = (Integer.rotateRight(-1212993474 ^ var2, 9) - 1125152445) * -1212993473;

                        try {
                            var4 -= 4;
                            if ((6996745642654416887L ^ var2 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var3 = Integer.rotateLeft(var2 ^ -1963995478, 10) + -662323144 - -662323144;
                        } catch (ArithmeticException var6) {
                            var3 = Integer.rotateLeft(var2 ^ -1963995478, 10) + -1324624400 - -1324624400;
                        }

                        var4 -= 4;
                        continue;
                    }

                    if (var4 == -678697196) {
                        int var84 = Integer.rotateLeft(1525511236 ^ var2, 14) - 119452535;
                        this.id_7263(this.id_5080.id_0175(), this.id_7257, TapeMouseModule::id_6015);

                        try {
                            var4 += 5;
                            if ((7645043501321176759L ^ var2 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var3 = Integer.rotateLeft(var2 ^ -794993955, 10);
                        } catch (NoSuchElementException var9) {
                            var3 = Integer.rotateLeft(var2 ^ -794993955, 10) + -1216002973 - -1216002973;
                        }

                        var4--;
                        continue;
                    }
                    break;
                case 6:
                    if (var4 == 1745196838) {
                        int var80 = Integer.rotateLeft(460741120 ^ var2, 6) + 1471317307;
                        var3 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var2 ^ 140094062, 10)));
                        var80 = (Integer.rotateRight(1136638710 ^ var2, 11) - 949306117) * 1136638711;
                        var3 = (int)(Integer.rotateLeft(var2 ^ -1963995478, 10) ^ -8373349290392778064L ^ -8373349290392778064L);
                        var80 = Integer.rotateLeft(1361105537 ^ var2, 13) + -682156838;
                        var80 = (int)(-7813045255970428081L ^ var2 ^ 290626324424854261L);
                        var4 -= 5;
                        continue;
                    }

                    if (var4 == 827687862) {
                        int var78 = Integer.rotateLeft(572111816 ^ var2, 7) + 628841587;
                        var3 = Integer.rotateLeft(var2 ^ 1350583104, 10) ^ -621903883 ^ -621903883;
                        var78 = (Integer.rotateRight(195656799 ^ var2, 4) - 1843637948) * 195656799;
                        var3 = Integer.rotateLeft(var2 ^ -1963995478, 10) + -551582984 - -551582984;
                        continue;
                    }

                    int var77 = Integer.rotateLeft(1714804652 ^ var2, 15) - 1692581135;
                    break;
                case 7:
                    if (var4 == 1947925239) {
                        int var74 = Integer.rotateLeft(1116330372 ^ var2, 11) - 319747639;
                        var3 = Integer.rotateLeft(var2 ^ -1238228582, 10) ^ 1106806480 ^ 1106806480;
                        var74 = (Integer.rotateRight(-1266668302 ^ var2, 9) + -538767223) * -1266668301;
                        var3 = Integer.rotateLeft(var2 ^ -185335897, 10) ^ -2091175431 ^ -2091175431;
                        var74 = Integer.rotateRight(-14225330 ^ var2, 18) - -367740755;
                        var3 = Integer.rotateLeft(var2 ^ -1963995478, 10);
                        var4 -= 4;
                        continue;
                    }
                    break;
                case 8:
                    if (var4 == -1020686440) {
                        int var71 = Integer.rotateRight(1628325734 ^ var2, 15) - -988265323;
                        var3 = Integer.rotateLeft(var2 ^ 1174870697, 10);
                        var71 = (Integer.rotateLeft(-1370359727 ^ var2, 8) + 541765898) * -1370359727;
                        var71 = (int)(7846209998334257999L ^ var2 ^ 5884097061619069975L);
                        var3 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var2 ^ -1963995478, 10)));
                        var4 += 5;
                        continue;
                    }
                    break;
                case 10:
                    if (var4 == 418837162) {
                        int var67 = Integer.rotateLeft(-1426908927 ^ var2, 8) + -1211259302;
                        var67 = (int)(7512487122424884047L ^ var2 ^ -7851881801860940462L);
                        var67 = (int)(2732723972378726783L ^ var2 ^ -2989799595210840568L);
                        var3 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var2 ^ 1067254764, 10)));
                        var67 = (int)(3001415900085780260L ^ var2 ^ -6140927373393002849L);
                        var3 = Integer.rotateLeft(var2 ^ -1963995478, 10) + -1777980155 - -1777980155;
                        var4 -= 3;
                        continue;
                    }

                    if (var4 == 174337994) {
                        int var66 = (Integer.rotateRight(1537885623 ^ var2, 14) - 503058532) * 1537885623;
                        this.id_7263(this.id_7256.id_0175(), this.id_7258, TapeMouseModule::id_7264);

                        try {
                            var4 += 5;
                            if ((-4998446548009370769L ^ var2 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var3 = Integer.rotateLeft(var2 ^ -1056387204, 10);
                        } catch (IllegalStateException var8) {
                            var3 = Integer.rotateLeft(var2 ^ -1056387204, 10);
                        }
                        continue;
                    }

                    int var61 = (Integer.rotateRight(402447798 ^ var2, 5) - -335775675) * 402447799;
                    if (var4 == -1963995478) {
                        var61 = Integer.rotateLeft(2032403333 ^ var2, 18) - -1346761642;
                        var61 = (int)(-4929561735656576177L ^ var2 ^ -6485039314954036484L);
                        if (mc.field_1724 != null) {
                            var61 = (int)(-1987512778410649321L ^ var2 ^ 2459488913480770820L);
                            var3 = (int)(Integer.rotateLeft(var2 ^ 108190834, 10) ^ -4902762904225235531L ^ -4902762904225235531L);
                            var61 = (int)(-6239439134502561841L ^ var2 ^ -2079466585974046973L);
                            var3 = (int)(Integer.rotateLeft(var2 ^ 1053433501, 10) ^ -5636594234657562368L ^ -5636594234657562368L);
                            var4--;
                        } else {
                            try {
                                var4 -= 5;
                                if ((-5871900384480098443L ^ var2 | 1L) == 0L) {
                                    throw new IllegalArgumentException();
                                }

                                var3 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var2 ^ 291283810, 10)));
                            } catch (IllegalArgumentException var7) {
                                var3 = (int)(Integer.rotateLeft(var2 ^ 291283810, 10) ^ 2380268641641518647L ^ 2380268641641518647L);
                            }

                            var4 -= 3;
                        }
                        continue;
                    }
                    break;
                case 11:
                    if (var4 == 1028724699) {
                        int var58 = Integer.rotateRight(-2118172086 ^ var2, 3) + -1165580751;
                        var3 = Integer.rotateLeft(var2 ^ -1963995478, 10) ^ 1430320604 ^ 1430320604;
                        var58 = Integer.rotateLeft(-1389214495 ^ var2, 8) + -42731910;
                        var58 = (int)(8034679966510934863L ^ var2 ^ 2938742905318765264L);
                        var4 += 5;
                        continue;
                    }

                    if (var4 == -18048565) {
                        int var55 = Integer.rotateLeft(1611972004 ^ var2, 15) - -1495230953;
                        var3 = Integer.rotateLeft(var2 ^ 570968091, 10);
                        var55 = Integer.rotateRight(-113623806 ^ var2, 18) + 845873785;
                        var55 = (int)(4774738641862574559L ^ var2 ^ 8326675956594452823L);
                        var3 = Integer.rotateLeft(var2 ^ -1963995478, 10);
                        var4 -= 2;
                        continue;
                    }
                    break;
                case 12:
                    if (var4 == -1056387204) {
                        int var54 = (Integer.rotateRight(-1915777 ^ var2, 18) - 13855388) * -1915777;
                        return;
                    }
                    break;
                case 13:
                    if (var4 > 700968365) {
                        if (var4 == 809774621) {
                            int var47 = Integer.rotateRight(984884046 ^ var2, 10) - 539878829;
                            var3 = Integer.rotateLeft(var2 ^ -452935934, 10) ^ -1018190749 ^ -1018190749;
                            var47 = (Integer.rotateLeft(-238262888 ^ var2, 17) + 1277029539) * -238262887;
                            var3 = (int)(Integer.rotateLeft(var2 ^ -1963995478, 10) ^ 4072338815505773162L ^ 4072338815505773162L);
                            var47 = Integer.rotateLeft(-58914292 ^ var2, 18) - -1753098577;
                            var4--;
                            continue;
                        }

                        if (var4 == 1053433501) {
                            int var10000 = Integer.rotateRight(-1849706490 ^ var2, 5) - -1433081867;
                            if (!this.id_1688.id_0179()) {
                                try {
                                    var4 += 2;
                                    var3 = Integer.rotateLeft(var2 ^ -794993955, 10);
                                } catch (IllegalArgumentException var5) {
                                    var3 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var2 ^ -794993955, 10)));
                                }

                                var4 -= 5;
                            } else {
                                try {
                                    var4 -= 5;
                                    if ((5961071745033678693L ^ var2 | 1L) == 0L) {
                                        throw new IllegalStateException();
                                    }

                                    var3 = (int)(Integer.rotateLeft(var2 ^ -678697196, 10) ^ 6022036455846703439L ^ 6022036455846703439L);
                                } catch (IllegalStateException var10) {
                                    var3 = Integer.rotateLeft(var2 ^ -678697196, 10) + -1520778490 - -1520778490;
                                }
                            }
                            continue;
                        }
                    } else {
                        if (var4 == -794993955) {
                            int var51 = (Integer.rotateLeft(2036716881 ^ var2, 18) + -1213041654) * 2036716881;
                            var51 = (int)(-4911321164169286833L ^ var2 ^ 840065478964075135L);
                            if (!this.id_2879.id_0179()) {
                                var3 = (int)(Integer.rotateLeft(var2 ^ -1056387204, 10) ^ -5192042407060060731L ^ -5192042407060060731L);
                                var4 -= 2;
                            } else {
                                var3 = (int)(Integer.rotateLeft(var2 ^ -1582326501, 10) ^ 7585510438011506995L ^ 7585510438011506995L);
                                var51 = (Integer.rotateRight(888747478 ^ var2, 9) - 1854612517) * 888747479;
                                var3 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var2 ^ 174337994, 10)));
                                var4 += 3;
                            }
                            continue;
                        }

                        if (var4 == 700968365) {
                            int var50 = (Integer.rotateRight(-1657613422 ^ var2, 6) + 226835945) * -1657613421;
                            return;
                        }
                    }
            }

            int var96 = (Integer.rotateLeft(1895248017 ^ var2, 17) + -1303609142) * 1895248017;
            var96 = (int)(-5600896099325514929L ^ var2 ^ -4600282870899488422L);
            var3 = Integer.rotateLeft(var2 ^ -1963995478, 10) ^ -1739071629 ^ -1739071629;
        }
    }

    private static CallSite id_7265(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -1938149481;
            var15 = Integer.rotateLeft(var15 * -1358471331, 9) ^ 1975237422;
            var15 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var15;
            var15 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var15, 5);
            int var16 = var15 ^ 1903422996;
            if ((var16 ^ var15) != 1903422996) {
                int var10000 = (-49692285 ^ var15) - -1181195008;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateLeft(var4 ^ id_1128 ^ var1.hashCode() ^ var5 + id_7262 ^ var8 * 653445907 ^ id_1128, 15) ^ id_7262);
            }

            String[] var9 = id_7266(new String(var7));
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

    private boolean PositionRenderModule() {
        int var1 = 205881068;
        var1 = Integer.rotateLeft(var1 * -1752994881, 18) ^ -423356050;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -467129390;
        if ((var2 ^ var1) != -467129390) {
            int var10000 = (-395487938 ^ var1) - 938087146;
        }

        return !this.id_1688.id_0179();
    }

    private void id_7263(float var1, Cls_447 var2, Runnable var3) {
        int var6 = 0;
        int var4 = -747859069;
        var4 = Integer.rotateLeft(var4 * 271444347, 14) ^ -1131034038;
        var4 = System.identityHashCode(this) ^ var4;
        var4 = Integer.rotateLeft(Float.floatToIntBits(var1) ^ var4, 5);
        int var5 = (int)(var4 - -1061266936 ^ -5353795590031672751L ^ -5353795590031672751L);

        while (true) {
            switch (var4 - var5) {
                case -1061266937:
                    int var57 = Integer.rotateRight(-126741182 ^ var4, 18) + 439235129;
                    var3.run();
                    var2.id_0237();
                    var5 = (int)(var4 - -1061266935 ^ 1287262983882959195L ^ 1287262983882959195L);
                    var57 = Integer.rotateRight(-346018297 ^ var4, 16) - -2063388140;
                    break;
                case -1061266936:
                    int var55 = Integer.rotateRight(339994282 ^ var4, 5) + 2023132625;
                    if (var2.Cls_363((long)(var1 * Float.intBitsToFloat(id_7267(-1612549003 ^ -1075677828, 22))))) {
                        try {
                            var6--;
                            if ((6971114070315191039L ^ var4 | 1L) == 0L) {
                                throw new IllegalArgumentException();
                            }

                            var5 = var4 - -1061266937 + 974831668 - 974831668;
                        } catch (IllegalArgumentException var12) {
                            var5 = Integer.reverse(Integer.reverse(var4 - -1061266937));
                        }
                    } else {
                        var5 = var4 - -1061266935 ^ 32619900 ^ 32619900;
                        var55 = Integer.rotateRight(1341574210 ^ var4, 12) + -1287627975;
                    }
                    break;
                case -1061266935:
                    int var54 = (Integer.rotateRight(-816760833 ^ var4, 12) - 523462428) * -816760833;
                    return;
                case -1061266934:
                    int var49 = Integer.rotateRight(1886259403 ^ var4, 17) + -1582256176;
                    var5 = var4 - 999179485 + -2051933411 - -2051933411;
                    var49 = (Integer.rotateLeft(1959311057 ^ var4, 17) + 682345098) * 1959311057;
                    var49 = (int)(-5297894609088353457L ^ var4 ^ -3699562945425391323L);
                    var49 = (int)(-2951149502909567974L ^ var4 ^ 3396766015098586055L);
                    var5 = var4 - -1098048888;
                    var49 = (int)(-4335642477518779807L ^ var4 ^ -7694874402900137352L);
                    var5 = var4 - -1061266936;
                    var6 += 3;
                    break;
                case -1061266933:
                    int var47 = (Integer.rotateRight(-593258925 ^ var4, 14) + -1137913016) * -593258925;
                    var5 = Integer.reverse(Integer.reverse(var4 - -1026255759));
                    var47 = (Integer.rotateRight(1869462495 ^ var4, 16) - -2102960324) * 1869462495;

                    try {
                        var6 += 4;
                        var5 = var4 - -1061266936 ^ 1627777943 ^ 1627777943;
                    } catch (ArithmeticException var11) {
                        var5 = var4 - -1061266936 + 1880964249 - 1880964249;
                    }

                    var6 += 4;
                    break;
                case -1061266932:
                    int var44 = (Integer.rotateRight(-1787163937 ^ var4, 5) - 505737276) * -1787163937;
                    var5 = var4 - 116881811 + 10223308 - 10223308;
                    var44 = Integer.rotateLeft(467224961 ^ var4, 6) + 1672316378;
                    var44 = (int)(-2779873549663016113L ^ var4 ^ 3605275650169511686L);
                    var5 = var4 - -1061266936 + 1334975182 - 1334975182;
                    break;
                case -1061266931:
                    int var40 = Integer.rotateRight(890735331 ^ var4, 9) + 1916235960;
                    var5 = var4 - -743645414 + 1739925063 - 1739925063;
                    var40 = Integer.rotateRight(1511645999 ^ var4, 14) - -310369812;
                    var40 = (int)(6181499897132437696L ^ var4 ^ -3476959432579545533L);
                    var5 = var4 - 1390033250 + -1866312912 - -1866312912;
                    var40 = (int)(-8809915378124048518L ^ var4 ^ 3762546277574944424L);
                    var5 = var4 - -1061266936;
                    var6 -= 3;
                    break;
                case -1061266930:
                    int var38 = (Integer.rotateLeft(275275668 ^ var4, 5) - 16855591) * 275275669;
                    var5 = var4 - 808893823 + 1995010459 - 1995010459;
                    var38 = Integer.rotateLeft(-917736916 ^ var4, 12) - 1688171151;
                    var5 = var4 - -1061266936 + 1472032101 - 1472032101;
                    var6 += 2;
                    break;
                case -1061266929:
                    int var36 = Integer.rotateRight(1892595758 ^ var4, 17) - -1385829171;
                    var5 = var4 - 1863724237;
                    var36 = (Integer.rotateLeft(-429930060 ^ var4, 15) - -369685497) * -429930059;
                    var5 = var4 - -1061266936;
                    var6++;
                    break;
                case -1061266928:
                    int var33 = (Integer.rotateLeft(-1701185648 ^ var4, 6) + -1123903061) * -1701185647;
                    var5 = (int)(var4 - 402915249 ^ -7325139397063574015L ^ -7325139397063574015L);
                    var33 = (Integer.rotateLeft(-1867569903 ^ var4, 5) + -1986847670) * -1867569903;
                    var33 = (int)(5917038507197786959L ^ var4 ^ -1501806327268570646L);

                    try {
                        var6 -= 2;
                        if ((5860536106592002139L ^ var4 | 1L) == 0L) {
                            throw new IllegalArgumentException();
                        }

                        var5 = Integer.reverse(Integer.reverse(var4 - -1061266936));
                    } catch (IllegalArgumentException var10) {
                        var5 = var4 - -1061266936;
                    }

                    var6 -= 4;
                    break;
                case -1061266927:
                    int var32 = (Integer.rotateLeft(761379348 ^ var4, 8) - -2093799513) * 761379349;

                    try {
                        var6 -= 3;
                        if ((5055366476833238019L ^ var4 | 1L) == 0L) {
                            throw new NoSuchElementException();
                        }

                        var5 = var4 - -1061266936;
                    } catch (NoSuchElementException var9) {
                        var5 = (int)(var4 - -1061266936 ^ -1429906923582754310L ^ -1429906923582754310L);
                    }

                    var6 -= 4;
                    break;
                case -1061266926:
                    int var29 = Integer.rotateLeft(2008882796 ^ var4, 17) - -2075898289;
                    var29 = (int)(-2199590766423196247L ^ var4 ^ 775996310736367395L);
                    var5 = (int)(var4 - -854166210 ^ 3963815318450937408L ^ 3963815318450937408L);
                    var29 = (int)(-5194218100563623811L ^ var4 ^ 2387031718685884933L);
                    var5 = var4 - -1061266936;
                    break;
                case -1061266925:
                    int var27 = Integer.rotateLeft(1753790661 ^ var4, 16) - -1393819882;
                    var27 = (int)(-6180602283536618673L ^ var4 ^ -3422591568342091355L);

                    try {
                        var5 = var4 - -1061266936 ^ 1473990284 ^ 1473990284;
                    } catch (UnsupportedOperationException var8) {
                        var5 = var4 - -1061266936 ^ 2081673479 ^ 2081673479;
                    }

                    var6 += 4;
                    break;
                case -1061266924:
                    int var26 = Integer.rotateRight(-972306961 ^ var4, 11) - -3500244;

                    try {
                        var6 += 4;
                        if ((455394609656451217L ^ var4 | 1L) == 0L) {
                            throw new UnsupportedOperationException();
                        }

                        var5 = var4 - -1061266936 + 109274729 - 109274729;
                    } catch (UnsupportedOperationException var7) {
                        var5 = (int)(var4 - -1061266936 ^ -525556607172406750L ^ -525556607172406750L);
                    }

                    var6 += 3;
                    break;
                default:
                    int var10000 = Integer.rotateRight(710719695 ^ var4, 8) - 630718540;
                    var5 = var4 - -1061266936;
            }
        }
    }

    private static int id_7267(int var0, int var1) {
        int var2 = id_4591.id_7268(-1789831960);
        var2 = Integer.rotateRight(var1 ^ var2, 29);
        int var3 = var2 ^ -1732650476;
        if ((var3 ^ var2) != -1732650476) {
            int var10000 = (Integer.rotateLeft(233344764 ^ var2, 4) - -1283002433) * 233344765;
        }

        return Integer.rotateLeft(var0, var1);
    }

    private static String[] pwz7pytm2u(String var0) {
        return var0.split("\u0005\u001a", -1);
    }

    private static void id_7264() {
        int var0 = 928652559;
        var0 = Integer.rotateLeft(var0 * -556394967, 13) ^ -527108632;
        int var1 = var0 ^ 1831157196;
        if ((var1 ^ var0) != 1831157196) {
            int var10000 = (1518280899 ^ var0) - 641940664;
        }

        ((MinecraftClientAccessor)mc).invokeDoItemUse();
    }

    private static String id_7269(String var0, int var1, int var2, int var3) {
        try {
            int var6 = 46008516;
            var6 = Integer.rotateLeft(var6 * 1288403065, 4) ^ 1140072425;
            var6 = Integer.rotateRight(var2 ^ var6, 6);
            int var7 = var6 ^ 413185799;
            if ((var7 ^ var6) != 413185799) {
                int var10000 = (438222787 ^ var6) - -1072221032;
            }

            if ((915 & 0) != 0) {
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
            var4[var5] = (char)(var4[var5] ^ (Integer.reverse((var1 ^ var3 ^ -1087548128) + var2 ^ var5 * 1077628667) ^ id_7261) + Cls_245);
        }

        return new String(var4);
    }

    private static String[] id_7266(String var0) {
        int var5 = 543857900;
        var5 = Integer.rotateLeft(var5 * -918216053, 27) ^ 2142762435;
        var5 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var5;
        int var6 = var5 ^ -851039804;
        if ((var6 ^ var5) != -851039804) {
            int var10000 = (-315837144 ^ var5) + 1027739760;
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

    private static void id_6015() {
        int var0 = -1525272628;
        var0 = Integer.rotateLeft(var0 * -1081075937, 15) ^ -1420809950;
        int var1 = var0 ^ -589836480;
        if ((var1 ^ var0) != -589836480) {
            int var10000 = (2042749068 ^ var0) - -970352571;
        }

        ((MinecraftClientAccessor)mc).invokeDoAttack();
    }
}
