package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.HashSet;
import java.util.NoSuchElementException;
import java.util.Set;
import net.minecraft.class_10151;
import net.minecraft.class_1297;
import net.minecraft.class_1657;
import net.minecraft.class_2561;
import net.minecraft.class_279;
import net.minecraft.class_2960;
import net.minecraft.class_9960;
import us.movy.moondlc.Moondlc;

@ModuleInfo(name = "Outlines", category = ModuleCategory.Cls_213, desc = "Player outlines and shader glow ESP effects")
public class OutlinesModule extends ModuleBase {
    private static OutlinesModule id_5771;
    private static class_2960 id_7335 = class_2960.method_60654("entity_outline");
    private static final float id_6985 = 2.0F;
    private static final float id_7336 = 0.2F;
    private static final float id_4462 = 1.0F;
    private final Cls_575 id_7337 = new Cls_575(this, "Mode");
    private final Cls_743 id_4995 = new Cls_743(this.id_7337, "Outline");
    private final Cls_743 id_0770 = new Cls_743(this.id_7337, "Glow");
    private final Cls_214 id_7338 = new Cls_214(this, "Show Friends").id_0305(true);
    private final Cls_366 id_7339 = new Cls_366(this, "Max Dis".concat("tance"))
        .id_0154(Float.intBitsToFloat(-6575162 ^ -1105482810))
        .id_0155(Float.intBitsToFloat(1139294574 + -6832494))
        .id_0156(Float.intBitsToFloat(1977265235 - 886746195))
        .id_0157(Float.intBitsToFloat(714569764 - -409503708));
    private final Cls_208 id_7340 = new Cls_208(this, "Outline Color", this::id_7341)
        .id_0303(
            new Cls_349(
                Float.intBitsToFloat(1695017849 ^ 645458809),
                Float.intBitsToFloat(Integer.reverse(-567865065) ^ -1409817477),
                Float.intBitsToFloat(Integer.reverse(1647218643) ^ -2003930042),
                Float.intBitsToFloat(-1052471044 + -2110099708)
            )
        );
    private final Cls_366 id_0430 = new Cls_366(this, "Glow Radius", this::id_0865)
        .id_0154(Float.intBitsToFloat(Integer.rotateLeft(1169863750 ^ 180979573, 2)))
        .id_0155(Float.intBitsToFloat(Integer.reverse(-573965166) ^ 161452987))
        .id_0156(Float.intBitsToFloat(641625686 + 395206263))
        .id_0157(1.0F);
    private final Cls_366 id_7342 = new Cls_366(this, "Glow Inte".concat("nsity"), this::id_7037)
        .id_0154(0.0F)
        .id_0155(Float.intBitsToFloat(Integer.reverse(932400222) ^ 991087084))
        .id_0156(Float.intBitsToFloat(698168718 + 338663231))
        .id_0157(Float.intBitsToFloat(Integer.rotateLeft(-263822755 ^ -985247378, 6)));
    private final Cls_366 Cls_784 = new Cls_366(this, "Outline ".concat("Sharpness"), this::id_6737)
        .id_0154(0.0F)
        .id_0155(Float.intBitsToFloat(-999890364 - -2084117948))
        .id_0156(Float.intBitsToFloat(Integer.rotateLeft(-1138311083 ^ 1894514073, 16)))
        .id_0157(Float.intBitsToFloat(Integer.rotateLeft(-1566895911 ^ -1006315841, 9)));
    private final Cls_366 Cls_662 = new Cls_366(this, "Blur Radius", this::id_7343)
        .id_0154(1.0F)
        .id_0155(Float.intBitsToFloat(-878991651 - -1965316387))
        .id_0156(1.0F)
        .id_0157(Float.intBitsToFloat(Integer.reverse(1887927039) ^ -1075912434));
    private final Cls_366 id_7344 = new Cls_366(this, "Brightness", this::id_7345)
        .id_0154(Float.intBitsToFloat(-1064360946 ^ -7396338))
        .id_0155(Float.intBitsToFloat(-312487327 - -1396714911))
        .id_0156(Float.intBitsToFloat(-1911532008 ^ -1277388075))
        .id_0157(2.0F);
    private final Cls_366 id_7346 = new Cls_366(this, "Saturation", this::id_7336).id_0154(0.0F).id_0155(2.0F).id_0156(Float.intBitsToFloat(1374249815 ^ 1814409114)).id_0157(1.0F);
    private final Cls_214 id_7347 = new Cls_214(this, "Auto Color", this::id_3826).id_0305(true);
    private final Cls_214 id_7348 = new Cls_214(this, "Render Self", this::id_7349).id_0305(false);
    private final Cls_208 id_6483 = new Cls_208(this, "Color 1", this::id_3611).id_0303(Cls_349.id_2386("#8A98FFFF"));
    private final Cls_208 id_6372 = new Cls_208(this, "Color 2", this::id_7350).id_0303(Cls_349.id_2386("#FF6BACFF"));
    private final Cls_214 id_5898 = new Cls_214(this, "Rainbow", this::id_7351).id_0305(false);
    private final Cls_366 id_4609 = new Cls_366(this, "Rainbo".concat("w Speed"), this::Cls_796)
        .id_0154(Float.intBitsToFloat(Integer.reverse(857999772) ^ 73197569))
        .id_0155(Float.intBitsToFloat(Integer.reverse(-1796874945) ^ -1139038423))
        .id_0156(Float.intBitsToFloat(Integer.rotateLeft(-733044473 ^ -1113536671, 5)))
        .id_0157(1.0F);
    private final Cls_366 id_5512 = new Cls_366(this, "Rain".concat("bow Scale"), this::id_7352)
        .id_0154(Float.intBitsToFloat(-1482818415 + -1775316932))
        .id_0155(Float.intBitsToFloat(-391808343 - -1476035927))
        .id_0156(Float.intBitsToFloat(-977608411 ^ -126472728))
        .id_0157(1.0F);
    private final Cls_214 id_7353 = new Cls_214(this, "Outline", this::id_3428).id_0305(false);
    private final Cls_366 id_7354 = new Cls_366(this, "Outline".concat(" Width"), this::id_7355)
        .id_0154(Float.intBitsToFloat(-176197090 ^ -897617378))
        .id_0155(Float.intBitsToFloat(-312636631 - -1390572759))
        .id_0156(Float.intBitsToFloat(-155784107 + 1212748715))
        .id_0157(1.0F);
    private final Cls_208 id_7356 = new Cls_208(this, "Outline Col".concat("or (Glow)"), this::id_7357).id_0303(Cls_349.id_2386("#8A98FFFF"));
    private final Set id_7358 = new HashSet();
    private boolean id_7359;
    private final Cls_255<Cls_832> id_7360 = this::id_7361;
    private final Cls_255<Cls_657> id_7362 = this::id_1140;
    private final Cls_255<Cls_166> id_7363 = this::Cls_064;
    private static final int id_7364 = -1440514868;
    private static final int id_7365 = 726397884;
    private static final int id_0526 = 1055345032;
    private static final int id_5700 = -2089387540;
    private static final int nz1oaww = -1599342810;
    private static final int g8uipayb6 = 1219961874;

    public OutlinesModule() {
        id_5771 = this;
    }



    @Override
    public void nt() {
        try {
            int var1 = 145285843;
            var1 = Integer.rotateLeft(var1 * 1462155711, 19) ^ -567533934;
            var1 = System.identityHashCode(this) ^ var1;
            int var2 = var1 ^ -366047315;
            if ((var2 ^ var1) != -366047315) {
                int var10000 = (-494506626 ^ var1) - -1934505646;
            }

            if ((209 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        if (Cls_834.id_0025()) {
            throw null;
        }

        this.id_7358.clear();
        this.id_7359 = false;
        if (mc.field_1687 != null && mc.field_1724 != null) {
            if (this.id_7337.id_0343() == this.id_4995) {
                id_7366(this);
            } else {
                this.id_7367();
            }
        }
    }

    @Override
    public void nc() {
        int var3 = 0;
        int var1 = 1937391711;
        var1 = Integer.rotateLeft(var1 * -768462017, 28) ^ 2136317374;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 2);
        int var2 = 1193794584 + var1 ^ -308434367 ^ -308434367;

        while (true) {
            var3 = var2 - var1;
            if (var3 > 305895700) {
                if (var3 > 1193794584) {
                    if (var3 > 1422434515) {
                        if (var3 == 1425420793) {
                            int var40 = (Integer.rotateRight(-1155733158 ^ var1, 10) + -1394745055) * -1155733157;
                            var2 = Integer.reverse(Integer.reverse(-260415558 + var1));
                            var40 = Integer.rotateRight(335573803 ^ var1, 5) + 1886097776;
                            var2 = 1193794584 + var1 ^ 1275229247 ^ 1275229247;
                            var3 -= 3;
                            continue;
                        }

                        if (var3 == 1919181725) {
                            int var39 = Integer.rotateRight(664274382 ^ var1, 7) - -809086163;
                            us.m0vy.moondlc.m0vyguard.id_1358.id_7368().id_7369();
                            return;
                        }

                        int var10000 = Integer.rotateLeft(-1891569939 ^ var1, 4) - 1564118510;
                        var10000 = (int)(5616622948050070351L ^ var1 ^ 8993832604318381621L);
                    } else {
                        if (var3 == 1372869473) {
                            int var45 = (Integer.rotateRight(-1953342025 ^ var1, 4) - -350816156) * -1953342025;
                            var2 = (int)(1768966732 + var1 ^ -4431817417662204720L ^ -4431817417662204720L);
                            var45 = (Integer.rotateLeft(549068368 ^ var1, 7) + -85505301) * 549068369;

                            try {
                                var3 += 2;
                                if ((-2387962937106736403L ^ var1 | 1L) == 0L) {
                                    throw new IllegalStateException();
                                }

                                var2 = Integer.reverse(Integer.reverse(1193794584 + var1));
                            } catch (IllegalStateException var5) {
                                var2 = 1193794584 + var1;
                            }

                            var3 += 4;
                            continue;
                        }

                        if (var3 == 1422434515) {
                            int var44 = (Integer.rotateLeft(-86160396 ^ var1, 18) - 1697239495) * -86160395;

                            try {
                                var3 += 3;
                                if ((-8506488459655581023L ^ var1 | 1L) == 0L) {
                                    throw new UnsupportedOperationException();
                                }

                                var2 = 1193794584 + var1 ^ -1259081980 ^ -1259081980;
                            } catch (UnsupportedOperationException var6) {
                                var2 = 1193794584 + var1 + -1083141770 - -1083141770;
                            }

                            var3 += 5;
                            continue;
                        }

                        int var42 = Integer.rotateLeft(2056020421 ^ var1, 18) - -614631914;
                        var42 = (int)(-5170466657447646385L ^ var1 ^ 7097817161195380140L);
                    }
                } else if (var3 > 753078899) {
                    if (var3 == 1064813135) {
                        int var52 = Integer.rotateLeft(1154294888 ^ var1, 11) + 1496647635;
                        this.id_7367();
                        var2 = 1693582649 + var1 + -67786372 - -67786372;
                        var52 = (Integer.rotateRight(1960901595 ^ var1, 17) + 731651776) * 1960901595;
                        var2 = Integer.reverse(Integer.reverse(1919181725 + var1));
                        continue;
                    }

                    if (var3 == 1193794584) {
                        int var49 = (Integer.rotateLeft(1756943321 ^ var1, 16) + -1296087422) * 1756943321;
                        var49 = (int)(-6193999918620415153L ^ var1 ^ 484281108401813957L);
                        this.id_7358.clear();
                        this.id_7359 = false;
                        if (mc.field_1687 != null) {
                            try {
                                var3++;
                                if ((-2609842537771258061L ^ var1 | 1L) == 0L) {
                                    throw new ArithmeticException();
                                }

                                var2 = -1632869259 + var1 ^ 1541286645 ^ 1541286645;
                            } catch (ArithmeticException var9) {
                                var2 = -1632869259 + var1 + 1400066697 - 1400066697;
                            }

                            var3 += 2;
                        } else {
                            var2 = 1838021155 + var1;
                            var49 = Integer.rotateLeft(-1688697108 ^ var1, 6) - -736758321;
                            var2 = 1919181725 + var1;
                        }
                        continue;
                    }

                    int var47 = Integer.rotateLeft(-827809023 ^ var1, 12) + 180968538;
                    var47 = (int)(872024029867076431L ^ var1 ^ -1799043902674979355L);
                } else {
                    if (var3 == 674946282) {
                        int var57 = Integer.rotateRight(-1203386485 ^ var1, 10) + 1422969104;
                        var2 = -1400094948 + var1 ^ 1176614228 ^ 1176614228;
                        var57 = (Integer.rotateLeft(1109768656 ^ var1, 11) + 116334443) * 1109768657;

                        try {
                            var3 -= 2;
                            var2 = Integer.reverse(Integer.reverse(1193794584 + var1));
                        } catch (ArithmeticException var8) {
                            var2 = 1193794584 + var1;
                        }
                        continue;
                    }

                    if (var3 == 753078899) {
                        int var54 = Integer.rotateRight(1159945859 ^ var1, 11) + 1671827736;
                        var2 = 1193794584 + var1 ^ -248522262 ^ -248522262;
                        var54 = (Integer.rotateLeft(241198649 ^ var1, 4) + -1039531998) * 241198649;
                        var54 = (int)(-3687665224689325233L ^ var1 ^ 7888198895798858868L);
                        var3 -= 4;
                        continue;
                    }
                }
            } else if (var3 > -1632869259) {
                if (var3 > -58289191) {
                    if (var3 == 299091350) {
                        int var61 = (Integer.rotateLeft(-2007889668 ^ var1, 4) - -2041793089) * -2007889667;
                        var2 = -37153454 + var1 ^ -1003346363 ^ -1003346363;
                        var61 = Integer.rotateRight(1447493250 ^ var1, 13) + 1995862265;

                        try {
                            var3 += 3;
                            if ((-6697794836357059685L ^ var1 | 1L) == 0L) {
                                throw new IllegalArgumentException();
                            }

                            var2 = Integer.reverse(Integer.reverse(1193794584 + var1));
                        } catch (IllegalArgumentException var4) {
                            var2 = (int)(1193794584 + var1 ^ -2155304402653312773L ^ -2155304402653312773L);
                        }

                        var3 -= 2;
                        continue;
                    }

                    if (var3 == 305895700) {
                        int var59 = (Integer.rotateLeft(-261747792 ^ var1, 17) + 548997515) * -261747791;
                        var2 = (int)(-215200111 + var1 ^ 6526420773574007471L ^ 6526420773574007471L);
                        var59 = Integer.rotateLeft(-2079274292 ^ var1, 3) - 40250863;
                        var2 = Integer.reverse(Integer.reverse(1193794584 + var1));
                        var3--;
                        continue;
                    }
                } else {
                    if (var3 == -1581602281) {
                        int var65 = Integer.rotateRight(-340460505 ^ var1, 16) - -1891096588;
                        var2 = (int)(126783823 + var1 ^ -6100955718286508758L ^ -6100955718286508758L);
                        var65 = Integer.rotateRight(744093154 ^ var1, 8) + 1665295769;
                        var2 = (int)(-1821671537 + var1 ^ 4757106257854670929L ^ 4757106257854670929L);
                        var65 = Integer.rotateRight(-1966652402 ^ var1, 4) - -763437843;
                        var2 = Integer.reverse(Integer.reverse(1193794584 + var1));
                        var3 += 4;
                        continue;
                    }

                    if (var3 == -58289191) {
                        int var63 = Integer.rotateRight(553807267 ^ var1, 7) + 61400568;
                        var63 = (int)(4790619018826812539L ^ var1 ^ -7472735679486547674L);
                        var2 = 1193794584 + var1 + -1226700940 - -1226700940;
                        var3 -= 3;
                        continue;
                    }
                }
            } else {
                if (var3 == -1892996446) {
                    int var79 = (Integer.rotateLeft(1621868984 ^ var1, 15) + -1188424573) * 1621868985;
                    var2 = (int)(815438368 + var1 ^ -2867934292978851983L ^ -2867934292978851983L);
                    var79 = (Integer.rotateLeft(-94404904 ^ var1, 18) + 1441659747) * -94404903;

                    try {
                        var3 -= 3;
                        if ((-8112441975992546819L ^ var1 | 1L) == 0L) {
                            throw new ArithmeticException();
                        }

                        var2 = Integer.reverse(Integer.reverse(1193794584 + var1));
                    } catch (ArithmeticException var7) {
                        var2 = 1193794584 + var1 ^ -708548045 ^ -708548045;
                    }

                    var3 -= 3;
                    continue;
                }

                if (var3 == -1802312908) {
                    int var74 = Integer.rotateLeft(2098142181 ^ var1, 18) - 691142646;
                    var74 = (int)(-4630344901881173169L ^ var1 ^ -7583917624032439638L);
                    var2 = -1638237343 + var1 + -826085806 - -826085806;
                    var74 = Integer.rotateLeft(1163198849 ^ var1, 11) + 1772670426;
                    var74 = (int)(-8653754936312140977L ^ var1 ^ -6771017891292077538L);
                    var2 = Integer.reverse(Integer.reverse(1193794584 + var1));
                    var74 = (Integer.rotateLeft(699671256 ^ var1, 8) + 288216931) * 699671257;
                    var3--;
                    continue;
                }

                int var68 = Integer.rotateRight(-1209056785 ^ var1, 9) - 1247189804;
                if (var3 == -1632869259) {
                    var68 = (Integer.rotateRight(915450678 ^ var1, 9) - -1612555579) * 915450679;
                    if (mc.field_1724 != null) {
                        var2 = 1064813135 + var1 + -1582854778 - -1582854778;
                        var3 += 5;
                    } else {
                        var2 = 1919181725 + var1 + 1837211070 - 1837211070;
                        var68 = Integer.rotateLeft(-119364027 ^ var1, 18) - 667926934;
                        var68 = (int)(4201867764494035791L ^ var1 ^ -1332921341242123919L);
                        var3 += 3;
                    }
                    continue;
                }
            }

            int var69 = Integer.rotateLeft(-1235695039 ^ var1, 9) + 421403930;
            var69 = (int)(8424656537356921679L ^ var1 ^ 3857477229302334469L);
            var2 = 1193794584 + var1 ^ 1388327390 ^ 1388327390;
        }
    }

    private void id_7361(Cls_832 var1) {
        int var4 = 0;
        int var2 = 1874334708;
        var2 = Integer.rotateLeft(var2 * 932583833, 4) ^ 2051683720;
        var2 = System.identityHashCode(this) ^ var2;
        int var3 = (var2 ^ -1150944205 ^ 2106985856) + 2106985856 ^ 816494856 ^ 816494856;

        while (true) {
            var4 = var3 - 2106985856 ^ 2106985856 ^ var2;
            switch (var4 & 15) {
                case 0:
                    if (var4 == -489057584) {
                        int var92 = Integer.rotateLeft(-832297843 ^ var2, 12) - 41815118;
                        var92 = (int)(925079262658358095L ^ var2 ^ -1724734508823366532L);
                        var3 = (var2 ^ -1150944205 ^ 2106985856) + 2106985856 ^ 877713142 ^ 877713142;
                        var4 -= 4;
                        continue;
                    }
                    break;
                case 3:
                    if (var4 == -1150944205) {
                        int var87 = (Integer.rotateRight(2077048406 ^ var2, 18) - 37235621) * 2077048407;
                        if (Cls_834.id_0021()) {
                            var3 = (var2 ^ 1276311895 ^ 2106985856) + 2106985856;
                            var4 += 4;
                        } else {
                            var87 = (int)(-8445434320770007954L ^ var2 ^ 7567909444235475014L);
                            var3 = (var2 ^ -166266217 ^ 2106985856) + 2106985856;
                            var87 = (int)(3783766247437443351L ^ var2 ^ -4916405161766042412L);
                            var3 = Integer.reverse(Integer.reverse((var2 ^ -1091169702 ^ 2106985856) + 2106985856));
                        }
                        continue;
                    }

                    if (var4 == 1794503123) {
                        int var85 = Integer.rotateLeft(715877384 ^ var2, 8) + 790606899;
                        var85 = (int)(5486058909040068655L ^ var2 ^ 3924069955233461653L);
                        var3 = (var2 ^ -1150944205 ^ 2106985856) + 2106985856;
                        var4 += 2;
                        continue;
                    }

                    int var83 = Integer.rotateLeft(748466861 ^ var2, 8) - 1800880686;
                    var83 = (int)(-1284057438284879025L ^ var2 ^ -4300793495679372915L);
                    break;
                case 4:
                    if (var4 == 774901060) {
                        int var81 = Integer.rotateLeft(1059314305 ^ var2, 10) + -1447750438;
                        var81 = (int)(-175230559019799729L ^ var2 ^ 1443547829031687923L);

                        try {
                            var4 += 4;
                            var3 = Integer.reverse(Integer.reverse((var2 ^ -1150944205 ^ 2106985856) + 2106985856));
                        } catch (NoSuchElementException var13) {
                            var3 = Integer.reverse(Integer.reverse((var2 ^ -1150944205 ^ 2106985856) + 2106985856));
                        }

                        var4 -= 3;
                        continue;
                    }

                    if (var4 == -716983980) {
                        int var80 = Integer.rotateLeft(1009997352 ^ var2, 10) + 1318391315;
                        Cls_834.id_0022();
                        throw null;
                    }
                    break;
                case 5:
                    if (var4 == 164226789) {
                        int var78 = (Integer.rotateRight(1135579350 ^ var2, 11) - 916465957) * 1135579351;
                        var3 = (var2 ^ -1553831210 ^ 2106985856) + 2106985856;
                        var78 = (Integer.rotateRight(-848667977 ^ var2, 12) - -465659036) * -848667977;
                        var3 = (var2 ^ -1150944205 ^ 2106985856) + 2106985856 ^ -881124687 ^ -881124687;
                        var4--;
                        continue;
                    }
                    break;
                case 6:
                    if (var4 == -1646783370) {
                        int var77 = (Integer.rotateRight(-1400963969 ^ var2, 8) - -406965604) * -1400963969;

                        try {
                            if ((2354316660977234153L ^ var2 | 1L) == 0L) {
                                throw new IllegalArgumentException();
                            }

                            var3 = (var2 ^ -1150944205 ^ 2106985856) + 2106985856 + -1575722390 - -1575722390;
                        } catch (IllegalArgumentException var9) {
                            var3 = (var2 ^ -1150944205 ^ 2106985856) + 2106985856 ^ 341394321 ^ 341394321;
                        }

                        var4 -= 2;
                        continue;
                    }

                    if (var4 == -650728730) {
                        int var74 = (Integer.rotateLeft(-1463958735 ^ var2, 8) + 1935163946) * -1463958735;
                        var74 = (int)(7642446991646321487L ^ var2 ^ 2839663713516616143L);
                        var3 = (var2 ^ -1632399863 ^ 2106985856) + 2106985856;
                        var74 = Integer.rotateRight(340705475 ^ var2, 5) + 2045179608;

                        try {
                            var4 += 5;
                            if ((2370882298976795029L ^ var2 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var3 = (var2 ^ -1150944205 ^ 2106985856) + 2106985856 ^ -435526870 ^ -435526870;
                        } catch (ArithmeticException var6) {
                            var3 = Integer.reverse(Integer.reverse((var2 ^ -1150944205 ^ 2106985856) + 2106985856));
                        }

                        var4 += 4;
                        continue;
                    }

                    if (var4 == -171662282) {
                        int var73 = Integer.rotateRight(1110497763 ^ var2, 11) + 138936760;

                        try {
                            var4 -= 2;
                            if ((-6598877140738521203L ^ var2 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var3 = (int)((var2 ^ -1150944205 ^ 2106985856) + 2106985856 ^ 918431446411966118L ^ 918431446411966118L);
                        } catch (IllegalStateException var8) {
                            var3 = (var2 ^ -1150944205 ^ 2106985856) + 2106985856 + 1755264152 - 1755264152;
                        }

                        var4 += 5;
                        continue;
                    }
                    break;
                case 7:
                    if (var4 == 1276311895) {
                        int var71 = (Integer.rotateRight(-2098854185 ^ var2, 3) - -566725820) * -2098854185;
                        if (this.id_7337.id_0343() != this.id_4995) {
                            var71 = (int)(7248968269538099345L ^ var2 ^ -501932036047149854L);
                            var3 = Integer.reverse(Integer.reverse((var2 ^ -1394404438 ^ 2106985856) + 2106985856));
                            var4 -= 3;
                        } else {
                            try {
                                var4 -= 5;
                                var3 = (var2 ^ 1724492699 ^ 2106985856) + 2106985856 + 10576413 - 10576413;
                            } catch (IllegalArgumentException var16) {
                                var3 = (var2 ^ 1724492699 ^ 2106985856) + 2106985856;
                            }
                        }
                        continue;
                    }
                    break;
                case 8:
                    if (var4 == -1115422488) {
                        int var70 = Integer.rotateRight(1731678215 ^ var2, 15) - -2079305708;
                        return;
                    }

                    if (var4 == 692272968) {
                        int var67 = Integer.rotateLeft(-128904147 ^ var2, 18) - 372183214;
                        var67 = (int)(4243439852463647567L ^ var2 ^ -8552191543917029354L);
                        this.id_7358.clear();
                        this.id_7367();
                        var67 = (int)(-5141536695474070654L ^ var2 ^ -3293422221700965222L);
                        var3 = (var2 ^ -1115422488 ^ 2106985856) + 2106985856 + 1967210194 - 1967210194;
                        continue;
                    }

                    int var66 = Integer.rotateRight(903753702 ^ var2, 9) - -1975161835;
                    break;
                case 10:
                    if (var4 == -1204513206) {
                        int var64 = Integer.rotateLeft(-1691030176 ^ var2, 6) + -809083429;
                        var3 = Integer.reverse(Integer.reverse((var2 ^ -858746991 ^ 2106985856) + 2106985856));
                        var64 = Integer.rotateRight(-198590909 ^ var2, 17) + -1788106408;

                        try {
                            var4 += 2;
                            if ((6039442881095798263L ^ var2 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var3 = (var2 ^ -1150944205 ^ 2106985856) + 2106985856 ^ 1651681747 ^ 1651681747;
                        } catch (UnsupportedOperationException var10) {
                            var3 = (var2 ^ -1150944205 ^ 2106985856) + 2106985856;
                        }

                        var4 += 2;
                        continue;
                    }

                    if (var4 == -1091169702) {
                        int var63 = Integer.rotateRight(1598229899 ^ var2, 14) + -1921236208;
                        Cls_834.id_0022();
                        throw null;
                    }

                    if (var4 == -2085502822) {
                        int var60 = (Integer.rotateLeft(1951548828 ^ var2, 17) - 441715999) * 1951548829;
                        var3 = (var2 ^ 2074451114 ^ 2106985856) + 2106985856 + -1630648321 - -1630648321;
                        var60 = Integer.rotateLeft(808315680 ^ var2, 9) + -638773221;
                        var60 = (int)(-6634478612084023834L ^ var2 ^ -3691776111413630454L);
                        var3 = (int)((var2 ^ -1150944205 ^ 2106985856) + 2106985856 ^ 5564600300602772597L ^ 5564600300602772597L);
                        continue;
                    }

                    if (var4 == -1394404438) {
                        int var57 = Integer.rotateLeft(115580357 ^ var2, 3) - -638731754;
                        var57 = (int)(-4300599028248941745L ^ var2 ^ -7313701646390254221L);
                        if (this.id_7358.isEmpty()) {
                            try {
                                var4--;
                                if ((-493236431276652861L ^ var2 | 1L) == 0L) {
                                    throw new ArithmeticException();
                                }

                                var3 = Integer.reverse(Integer.reverse((var2 ^ -1115422488 ^ 2106985856) + 2106985856));
                            } catch (ArithmeticException var14) {
                                var3 = (var2 ^ -1115422488 ^ 2106985856) + 2106985856;
                            }

                            var4 -= 4;
                        } else {
                            var57 = (int)(4876826869229351773L ^ var2 ^ 942706211996641930L);
                            var3 = (var2 ^ 692272968 ^ 2106985856) + 2106985856 + 1641651023 - 1641651023;
                            var4 -= 5;
                        }
                        continue;
                    }

                    if (var4 == 1471847610) {
                        int var53 = (Integer.rotateLeft(-1808721003 ^ var2, 5) - -162531770) * -1808721003;
                        var53 = (int)(6234026043038296911L ^ var2 ^ -7628953620306132778L);
                        var3 = (var2 ^ 1426517337 ^ 2106985856) + 2106985856 ^ -994177849 ^ -994177849;
                        var53 = (Integer.rotateLeft(2008630493 ^ var2, 17) - -2083719682) * 2008630493;
                        var53 = (int)(-5400965079638938801L ^ var2 ^ 2931987505877665734L);

                        try {
                            var4 += 3;
                            if ((8108266859486605509L ^ var2 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var3 = (int)((var2 ^ -1150944205 ^ 2106985856) + 2106985856 ^ 3748148858537124831L ^ 3748148858537124831L);
                        } catch (UnsupportedOperationException var11) {
                            var3 = Integer.reverse(Integer.reverse((var2 ^ -1150944205 ^ 2106985856) + 2106985856));
                        }

                        var4++;
                        continue;
                    }
                    break;
                case 11:
                    if (var4 == 1724492699) {
                        int var52 = Integer.rotateRight(-791028081 ^ var2, 13) - 1321177740;
                        this.id_6928();
                        this.id_7370();

                        try {
                            var3 = (var2 ^ -1115422488 ^ 2106985856) + 2106985856;
                        } catch (IllegalArgumentException var15) {
                            var3 = (var2 ^ -1115422488 ^ 2106985856) + 2106985856;
                        }

                        var4 += 5;
                        continue;
                    }
                    break;
                case 13:
                    if (var4 == 184147997) {
                        int var51 = Integer.rotateRight(2083830927 ^ var2, 18) - 247493772;

                        try {
                            var4 -= 2;
                            var3 = (var2 ^ -1150944205 ^ 2106985856) + 2106985856 + -74781369 - -74781369;
                        } catch (ArithmeticException var7) {
                            var3 = (var2 ^ -1150944205 ^ 2106985856) + 2106985856 ^ 294921653 ^ 294921653;
                        }

                        var4++;
                        continue;
                    }

                    if (var4 == -1838908883) {
                        int var49 = Integer.rotateLeft(182336004 ^ var2, 4) - 1430693303;
                        var3 = Integer.reverse(Integer.reverse((var2 ^ 1997108070 ^ 2106985856) + 2106985856));
                        var49 = Integer.rotateLeft(1292418696 ^ var2, 12) + 1483518387;

                        try {
                            if ((8529523310909123853L ^ var2 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var3 = (int)((var2 ^ -1150944205 ^ 2106985856) + 2106985856 ^ 6608334986096341134L ^ 6608334986096341134L);
                        } catch (IllegalStateException var12) {
                            var3 = (var2 ^ -1150944205 ^ 2106985856) + 2106985856 + -1462205685 - -1462205685;
                        }
                        continue;
                    }

                    int var45 = (Integer.rotateLeft(-736336355 ^ var2, 13) - -1278346050) * -736336355;
                    var45 = (int)(1634463755214842703L ^ var2 ^ 7867932697475776652L);
                    if (var4 == -1262536467) {
                        var45 = (Integer.rotateLeft(1844186548 ^ var2, 16) - 1408452615) * 1844186549;
                        var3 = (int)((var2 ^ -853356051 ^ 2106985856) + 2106985856 ^ -509472303449174668L ^ -509472303449174668L);
                        var45 = (Integer.rotateRight(-1359140841 ^ var2, 8) - 889551364) * -1359140841;
                        var3 = (var2 ^ -1150944205 ^ 2106985856) + 2106985856 + 1767034043 - 1767034043;
                        var4 += 4;
                        continue;
                    }
                    break;
                case 14:
                    if (var4 == -1801779266) {
                        int var10000 = Integer.rotateRight(657545186 ^ var2, 7) + -1017691239;

                        try {
                            var3 = (var2 ^ -1150944205 ^ 2106985856) + 2106985856 + 1464931117 - 1464931117;
                        } catch (NoSuchElementException var5) {
                            var3 = (int)((var2 ^ -1150944205 ^ 2106985856) + 2106985856 ^ 2067286710200989297L ^ 2067286710200989297L);
                        }
                        continue;
                    }
            }

            int var90 = Integer.rotateLeft(-882830943 ^ var2, 12) + -1524710982;
            var90 = (int)(708120243831368527L ^ var2 ^ -9058846501996216714L);
            var3 = (var2 ^ -1150944205 ^ 2106985856) + 2106985856 + -441791628 - -441791628;
        }
    }

    private boolean id_3428() {
        try {
            int var1 = 1625124045;
            var1 = Integer.rotateLeft(var1 * -2031208751, 18) ^ -1825631021;
            var1 = System.identityHashCode(this) ^ var1;
            int var2 = var1 ^ 778221121;
            if ((var2 ^ var1) != 778221121) {
                int var10000 = (1321196172 ^ var1) + -707065121;
            }

            if ((523 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        return this.id_7337.id_0343() != this.id_0770;
    }

    public Cls_214 id_7371() {
        int var1 = -1662786860;
        var1 = Integer.rotateLeft(var1 * -1779044223, 28) ^ -1788204041;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 3);
        int var2 = var1 ^ 874366072;
        if ((var2 ^ var1) != 874366072) {
            int var10000 = (-1459738964 ^ var1) - -1396065689;
        }

        return this.id_5898;
    }

    private void id_1140(Cls_657 var1) {
        int var4 = 0;
        int var2 = -1832435491;
        var2 = Integer.rotateLeft(var2 * -1391878049, 28) ^ 1206884207;
        var2 = Integer.rotateRight(System.identityHashCode(this) ^ var2, 26);
        var2 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 17);
        int var3 = (int)(var2 ^ 197386347 ^ -6258924557651519290L ^ -6258924557651519290L);

        while (true) {
            var4 = var3 ^ var2;
            switch (var4 & 7) {
                case 0:
                case 4:
                case 7:
                default:
                    break;
                case 1:
                    if (var4 == -1360970247) {
                        int var60 = Integer.rotateLeft(2129161792 ^ var2, 18) + 1652750587;
                        var3 = (int)(var2 ^ -528557869 ^ 1673320601518049279L ^ 1673320601518049279L);
                        var60 = Integer.rotateLeft(1532257793 ^ var2, 14) + 328595802;
                        var60 = (int)(-7356972780571268273L ^ var2 ^ 7856673698407292444L);
                        var60 = (int)(4185989463316643443L ^ var2 ^ -4392441494900712962L);
                        var3 = (var2 ^ 197386347) + 1164330002 - 1164330002;
                        continue;
                    }

                    if (var4 == -1050132031) {
                        int var58 = (Integer.rotateRight(628836895 ^ var2, 7) - -1907648260) * 628836895;
                        var3 = var2 ^ 586839102;
                        var58 = Integer.rotateRight(369449130 ^ var2, 5) + -1358734383;

                        try {
                            var4 -= 4;
                            if ((75528730392737537L ^ var2 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var3 = var2 ^ 197386347 ^ -1668213928 ^ -1668213928;
                        } catch (UnsupportedOperationException var6) {
                            var3 = var2 ^ 197386347 ^ 1152363375 ^ 1152363375;
                        }

                        var4 += 4;
                        continue;
                    }

                    if (var4 == 1647783409) {
                        int var57 = (Integer.rotateRight(-96112769 ^ var2, 18) - 1388715932) * -96112769;
                        return;
                    }
                    break;
                case 2:
                    if (var4 == -121127838) {
                        int var54 = (Integer.rotateRight(631136214 ^ var2, 7) - -1836369371) * 631136215;
                        var3 = var2 ^ 1906497271;
                        var54 = (Integer.rotateLeft(454673397 ^ var2, 6) - 1283217894) * 454673397;
                        var54 = (int)(-2761993240032515249L ^ var2 ^ 2801383116683878023L);

                        try {
                            if ((7549332350959910619L ^ var2 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var3 = (var2 ^ 197386347) + -274525682 - -274525682;
                        } catch (NoSuchElementException var11) {
                            var3 = var2 ^ 197386347 ^ 1025360947 ^ 1025360947;
                        }

                        var4 += 4;
                        continue;
                    }

                    if (var4 == 1132378530) {
                        int var53 = (Integer.rotateLeft(100232764 ^ var2, 3) - -1114507137) * 100232765;

                        try {
                            var4 += 2;
                            var3 = (var2 ^ 197386347) + 1803858940 - 1803858940;
                        } catch (NoSuchElementException var9) {
                            var3 = (int)(var2 ^ 197386347 ^ 4002102182415234547L ^ 4002102182415234547L);
                        }

                        var4 -= 3;
                        continue;
                    }

                    int var49 = Integer.rotateRight(1237258211 ^ var2, 12) + -226456648;
                    if (var4 == 1839795674) {
                        var49 = Integer.rotateLeft(2106921121 ^ var2, 18) + 963289786;
                        var49 = (int)(-4672556510481159345L ^ var2 ^ -9202961690072132706L);
                        var3 = (var2 ^ 611886203) + 133688921 - 133688921;
                        var49 = Integer.rotateRight(-162277845 ^ var2, 17) + -662401424;

                        try {
                            var4 -= 5;
                            if ((-2209645213895261175L ^ var2 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var3 = var2 ^ 197386347 ^ -843093310 ^ -843093310;
                        } catch (NoSuchElementException var10) {
                            var3 = (var2 ^ 197386347) + -1078951399 - -1078951399;
                        }

                        var4 -= 4;
                        continue;
                    }
                    break;
                case 3:
                    if (var4 > -1855587605) {
                        if (var4 == 197386347) {
                            int var39 = Integer.rotateRight(-1934660121 ^ var2, 4) - 228322868;
                            if (this.id_7337.id_0343() == this.id_0770) {
                                var3 = (int)(var2 ^ 1617363584 ^ -2884393952279108013L ^ -2884393952279108013L);
                                var39 = Integer.rotateRight(20352618 ^ var2, 3) + 704175633;
                                var3 = var2 ^ 1744807910;
                            } else {
                                var3 = var2 ^ 2120339811 ^ 1031514893 ^ 1031514893;
                                var39 = (Integer.rotateRight(-357858690 ^ var2, 16) - 1864526973) * -357858689;
                                var3 = (int)(var2 ^ 1647783409 ^ 9072600677830738155L ^ 9072600677830738155L);
                            }
                            continue;
                        }

                        if (var4 == 1943792267) {
                            int var37 = Integer.rotateRight(970223554 ^ var2, 10) + 85403577;
                            if (Cls_614.id_7372(var2, -2108329441)) {
                                var37 = (Integer.rotateLeft(-1986620812 ^ var2, 4) - -1382458553) * -1986620811;
                            }

                            var3 = var2 ^ 197386347 ^ 1803415890 ^ 1803415890;
                            continue;
                        }
                    } else {
                        if (var4 == -2138776637) {
                            int var46 = Integer.rotateLeft(-1333114011 ^ var2, 9) - 1696383094;
                            var46 = (int)(8230580485807729487L ^ var2 ^ 4017355016073988512L);
                            var3 = (int)(var2 ^ 1767731373 ^ -187399758671400405L ^ -187399758671400405L);
                            var46 = (Integer.rotateLeft(408577744 ^ var2, 6) + -145747349) * 408577745;
                            var3 = (int)(var2 ^ 197386347 ^ -3898871478821662769L ^ -3898871478821662769L);
                            var4 -= 2;
                            continue;
                        }

                        if (var4 == -1855587605) {
                            int var44 = (Integer.rotateRight(-1544584742 ^ var2, 7) + -564242271) * -1544584741;
                            var3 = (int)(var2 ^ -1557908805 ^ -7374975533604206507L ^ -7374975533604206507L);
                            var44 = (Integer.rotateLeft(-649101708 ^ var2, 14) - 1425928007) * -649101707;

                            try {
                                var4++;
                                var3 = var2 ^ 197386347 ^ -1386150971 ^ -1386150971;
                            } catch (ArithmeticException var7) {
                                var3 = var2 ^ 197386347 ^ -340360277 ^ -340360277;
                            }
                            continue;
                        }

                        int var42 = (Integer.rotateLeft(1836616149 ^ var2, 16) - 1173770246) * 1836616149;
                        var42 = (int)(-5779763293722449073L ^ var2 ^ -5575312190225190331L);
                    }
                    break;
                case 5:
                    if (var4 == -1853198179) {
                        int var36 = Integer.rotateRight(-900196498 ^ var2, 12) - -2063043187;

                        try {
                            var4 -= 3;
                            if ((5599095668938010665L ^ var2 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var3 = (int)(var2 ^ 197386347 ^ -5674370375502321589L ^ -5674370375502321589L);
                        } catch (NoSuchElementException var8) {
                            var3 = (var2 ^ 197386347) + 320538591 - 320538591;
                        }

                        var4++;
                        continue;
                    }
                    break;
                case 6:
                    if (var4 == -1527515162) {
                        int var33 = (Integer.rotateRight(254507774 ^ var2, 4) - -626949123) * 254507775;
                        var33 = (int)(-7105213501040722358L ^ var2 ^ -7593545184706390245L);
                        var3 = var2 ^ 1811429537;
                        var33 = (int)(-7843449787047950575L ^ var2 ^ 1334180920441473949L);
                        var3 = (var2 ^ 197386347) + -66015425 - -66015425;
                        continue;
                    }

                    if (var4 == 1744807910) {
                        int var10000 = Integer.rotateRight(1380109482 ^ var2, 13) + -93034543;
                        us.m0vy.moondlc.m0vyguard.id_1358.id_7368().Cls_343(this, var1.id_0335(), var1.id_0333());

                        try {
                            var4 += 3;
                            if ((-5869551297299262275L ^ var2 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var3 = (int)(var2 ^ 1647783409 ^ -1679755042851181549L ^ -1679755042851181549L);
                        } catch (UnsupportedOperationException var5) {
                            var3 = var2 ^ 1647783409 ^ 1710215075 ^ 1710215075;
                        }

                        var4 -= 5;
                        continue;
                    }
            }

            int var64 = (Integer.rotateRight(1119775775 ^ var2, 11) - 426555132) * 1119775775;
            var3 = (int)(var2 ^ 197386347 ^ 5523880440208059905L ^ 5523880440208059905L);
        }
    }

    private static CallSite mtz4mv141iap2(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ nz1oaww ^ var1.hashCode() ^ var5 + g8uipayb6 + var8 * 443131661) + nz1oaww) ^ g8uipayb6
                );
            }

            String[] var9 = j1i5b3h4xn(new String(var7));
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

    public static OutlinesModule id_7373() {
        int var0 = 731981038;
        var0 = Integer.rotateLeft(var0 * 1302006529, 8) ^ 212086698;
        int var1 = var0 ^ -513960275;
        if ((var1 ^ var0) != -513960275) {
            int var10000 = (-889408957 ^ var0) - -93842197;
        }

        return id_5771;
    }

    public boolean id_7374(class_1297 var1) {
        int var2 = 565595400;
        var2 = Integer.rotateLeft(var2 * -602658707, 12) ^ 501477560;
        int var3 = var2 ^ -1773869476;
        if ((var3 ^ var2) != -1773869476) {
            int var10000 = (-1208833196 ^ var2) - -637542935;
        }

        return id_7375(this) && id_2001(this.id_7337) == this.id_4995 && var1 != null && this.id_7358.contains(var1.method_5628());
    }

    private boolean id_0865() {
        try {
            int var1 = -690230142;
            var1 = Integer.rotateLeft(var1 * 1416851649, 14) ^ 1742994860;
            var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 12);
            int var2 = var1 ^ -2063164951;
            if ((var2 ^ var1) != -2063164951) {
                int var10000 = (1407022443 ^ var1) - -1248693414;
            }

            if ((849 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        return this.id_7337.id_0343() != this.id_4995;
    }

    private static void id_7376(class_279 var0, String var1, float var2) {
        int var3 = -1266807746;
        var3 = Integer.rotateLeft(var3 * 803917115, 17) ^ 1640046088;
        var3 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var3, 7);
        int var4 = var3 ^ 727764002;
        if ((var4 ^ var3) != 727764002) {
            int var10000 = (-1625374692 ^ var3) + 99491498;
        }

        var0.method_57799(var1, var2);
    }

    private boolean id_3611() {
        int var1 = 2116130216;
        var1 = Integer.rotateLeft(var1 * 1313942991, 22) ^ -812052455;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 11);
        int var2 = var1 ^ -1002592486;
        if ((var2 ^ var1) != -1002592486) {
            int var10000 = (-1172557134 ^ var1) - 764674666;
        }

        return this.id_7337.id_0343() != this.id_0770 || this.id_7347.id_0179();
    }

    private boolean id_7336() {
        int var1 = Cls_614.id_7377(798174256);
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 19);
        int var2 = var1 ^ -178638281;
        if ((var2 ^ var1) != -178638281) {
            int var10000 = Integer.rotateRight(-624353785 ^ var1, 14) - -2101853676;
        }

        return this.id_7337.id_0343() != this.id_0770;
    }

    private boolean id_7037() {
        int var1 = -1201324345;
        var1 = Integer.rotateLeft(var1 * -1989234827, 28) ^ 1419822804;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 24);
        int var2 = var1 ^ -323428575;
        if ((var2 ^ var1) != -323428575) {
            int var10000 = (1423827430 ^ var1) - -242821489;
        }

        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return this.id_7337.id_0343() != this.id_4995;
        }
    }

    private static CallSite id_7378(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 1967899891;
            var15 = Integer.rotateLeft(var15 * -1942613019, 5) ^ 737318995;
            var15 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var15;
            var15 = Integer.rotateRight(var4 ^ var15, 11);
            int var16 = var15 ^ -1626200613;
            if ((var16 ^ var15) != -1626200613) {
                int var10000 = (-363208408 ^ var15) + -1051968101;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.reverse((var4 ^ id_0526 ^ var1.hashCode() ^ var5 + id_5700 + var8 * 1462678253) + id_0526) ^ id_5700);
            }

            String[] var9 = id_7379(new String(var7));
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

    private boolean id_7341() {
        int var1 = 1928374389;
        var1 = Integer.rotateLeft(var1 * 1021224631, 24) ^ -71838922;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 15);
        int var2 = var1 ^ -1251417952;
        if ((var2 ^ var1) != -1251417952) {
            int var10000 = (-946321195 ^ var1) + -1484480385;
        }

        int var5 = this.id_7337.id_0343() != this.id_4995 ? 1 : 0;
        if (Cls_834.id_0661() == 0) {
            var5 ^= 54694;
        }

        return var5 != 0;
    }

    private boolean id_7343() {
        int var1 = -989984401;
        var1 = Integer.rotateLeft(var1 * -1691846333, 21) ^ 593514605;
        int var2 = var1 ^ -792736267;
        if ((var2 ^ var1) != -792736267) {
            int var10000 = (339854490 ^ var1) - -279518271;
        }

        int var4 = this.id_7337.id_0343() != this.id_0770 ? 1 : 0;
        if (Cls_834.id_0661() == 0) {
            var4 ^= 19210;
        }

        return var4 != 0;
    }

    private boolean id_3826() {
        try {
            int var1 = 1166840371;
            var1 = Integer.rotateLeft(var1 * -1178101535, 7) ^ 1460308613;
            var1 = System.identityHashCode(this) ^ var1;
            int var2 = var1 ^ 2038270162;
            if ((var2 ^ var1) != 2038270162) {
                int var10000 = (1022434017 ^ var1) + 2106309138;
            }

            if ((846 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        return this.id_7337.id_0343() != this.id_0770;
    }

    private boolean id_7350() {
        int var1 = 1956931233;
        var1 = Integer.rotateLeft(var1 * 584107167, 7) ^ -1607836016;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 27);
        int var2 = var1 ^ -959649520;
        if ((var2 ^ var1) != -959649520) {
            int var10000 = (-1301770319 ^ var1) + -1910825480;
        }

        return this.id_7337.id_0343() != this.id_0770 || this.id_7347.id_0179();
    }

    private boolean id_7349() {
        try {
            int var1 = -132246678;
            var1 = Integer.rotateLeft(var1 * 1603567109, 4) ^ -171173233;
            var1 = System.identityHashCode(this) ^ var1;
            int var2 = var1 ^ 164439017;
            if ((var2 ^ var1) != 164439017) {
                int var10000 = (-237817725 ^ var1) - -43042306;
            }

            if ((850 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        return this.id_7337.id_0343() != this.id_0770;
    }

    private boolean id_6737() {
        int var1 = Cls_614.id_7377(-1504365437);
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 25);
        int var2 = var1 ^ -1747333883;
        if ((var2 ^ var1) != -1747333883) {
            int var10000 = Integer.rotateRight(831322502 ^ var1, 9) - 74438261;
        }

        return this.id_7337.id_0343() != this.id_4995;
    }

    private boolean id_7345() {
        int var1 = -1066879732;
        var1 = Integer.rotateLeft(var1 * -753380859, 20) ^ 671794218;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 6);
        int var2 = var1 ^ -955334023;
        if ((var2 ^ var1) != -955334023) {
            int var10000 = (124155765 ^ var1) - 1866398334;
        }

        int var5 = this.id_7337.id_0343() != this.id_0770 ? 1 : 0;
        if (Cls_834.id_0661() == 0) {
            var5 ^= 33869;
        }

        return var5 != 0;
    }

    private boolean id_7352() {
        int var1 = -693460229;
        var1 = Integer.rotateLeft(var1 * -838459973, 9) ^ -1005635419;
        int var2 = var1 ^ -1797175516;
        if ((var2 ^ var1) != -1797175516) {
            int var10000 = (1112270303 ^ var1) - 1993906433;
        }

        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return this.id_7337.id_0343() != this.id_0770 || this.id_7347.id_0179() || !this.id_5898.id_0179();
        }
    }

    private boolean id_7351() {
        try {
            int var1 = 890054109;
            var1 = Integer.rotateLeft(var1 * 798112501, 11) ^ 1990681346;
            var1 = System.identityHashCode(this) ^ var1;
            int var2 = var1 ^ -559542526;
            if ((var2 ^ var1) != -559542526) {
                int var10000 = (-341103905 ^ var1) - -1222621727;
            }

            if ((498 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        return this.id_7337.id_0343() != this.id_0770 || this.id_7347.id_0179();
    }

    private boolean id_7355() {
        try {
            int var1 = -1443700571;
            var1 = Integer.rotateLeft(var1 * -1181779465, 23) ^ -460546966;
            var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 3);
            int var2 = var1 ^ -1778298977;
            if ((var2 ^ var1) != -1778298977) {
                int var10000 = (1072934714 ^ var1) - 798687754;
            }

            if ((300 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return this.id_7337.id_0343() != this.id_0770 || !this.id_7353.id_0179();
        }
    }

    private boolean id_7357() {
        try {
            int var1 = -1758111142;
            var1 = Integer.rotateLeft(var1 * -241513937, 8) ^ 760793946;
            var1 = System.identityHashCode(this) ^ var1;
            int var2 = var1 ^ 232435170;
            if ((var2 ^ var1) != 232435170) {
                int var10000 = (-1695549512 ^ var1) + 1168688315;
            }

            if ((805 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        int var6 = this.id_7337.id_0343() == this.id_0770 && this.id_7353.id_0179() && !this.id_7347.id_0179() ? 0 : 1;
        if (Cls_834.id_0661() == 0) {
            var6 ^= 36805;
        }

        return var6 != 0;
    }

    private void Cls_064(Cls_166 var1) {
        int var4 = 0;
        int var2 = 1535282801;
        var2 = Integer.rotateLeft(var2 * 1712004749, 17) ^ 27995981;
        var2 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 15);
        int var3 = -1035483423 + var2 ^ -1518722225 ^ -1518722225;

        while (true) {
            switch (var3 - var2) {
                case -1749543917:
                    int var47 = Integer.rotateRight(-1277990997 ^ var2, 9) + -889770768;
                    var3 = 108536034 + var2 + -1623845174 - -1623845174;
                    var47 = Integer.rotateLeft(683146508 ^ var2, 8) - -224050257;
                    var3 = (int)(-1035483423 + var2 ^ 34356996920139845L ^ 34356996920139845L);
                    var4 -= 2;
                    break;
                case -1740575396:
                    int var43 = Integer.rotateRight(434184615 ^ var2, 6) - 648065652;
                    var3 = Integer.reverse(Integer.reverse(2031425809 + var2));
                    var43 = Integer.rotateLeft(-1962514355 ^ var2, 4) - -635158386;
                    var43 = (int)(5311088045583559503L ^ var2 ^ 8183184671391694520L);
                    var3 = -1035483423 + var2;
                    var43 = (Integer.rotateRight(-1498788898 ^ var2, 7) - 855428893) * -1498788897;
                    var4 -= 2;
                    break;
                case -1666471398:
                    int var39 = (Integer.rotateLeft(-1451890411 ^ var2, 8) - -1985685306) * -1451890411;
                    var39 = (int)(7766254320216238927L ^ var2 ^ 8295774662075972191L);
                    var3 = (int)(-1198360055 + var2 ^ 8372091903208377275L ^ 8372091903208377275L);
                    var39 = Integer.rotateLeft(-1735233044 ^ var2, 6) - 2115594959;
                    var3 = -1035483423 + var2;
                    var39 = (Integer.rotateRight(-1767097294 ^ var2, 5) + 1127803209) * -1767097293;
                    var4 -= 2;
                    break;
                case -1138446743:
                    int var38 = (Integer.rotateRight(1910517982 ^ var2, 17) - -830240227) * 1910517983;
                    var3 = -1035483423 + var2;
                    var4++;
                    break;
                case -1136737682:
                    int var36 = (Integer.rotateRight(-308930721 ^ var2, 16) - -913673284) * -308930721;
                    var3 = Integer.reverse(Integer.reverse(-1959605742 + var2));
                    var36 = (Integer.rotateRight(166908955 ^ var2, 4) + 952454784) * 166908955;

                    try {
                        var4 -= 2;
                        var3 = -1035483423 + var2 ^ -590660581 ^ -590660581;
                    } catch (NoSuchElementException var7) {
                        var3 = -1035483423 + var2 + 143735429 - 143735429;
                    }
                    break;
                case -1035483423:
                    int var33 = (Integer.rotateLeft(-1576301680 ^ var2, 7) + -1547467349) * -1576301679;
                    if (this.id_7337.id_0343() != this.id_0770) {
                        var3 = 58804471 + var2;
                        var33 = Integer.rotateRight(1530530407 ^ var2, 14) - 275046836;
                        var3 = -813454819 + var2;
                        var4--;
                    } else {
                        var33 = (int)(-8873545193871690839L ^ var2 ^ 6206740379756438628L);
                        var3 = Integer.reverse(Integer.reverse(-946452182 + var2));
                        var4++;
                    }
                    break;
                case -946452182:
                    int var31 = Integer.rotateLeft(-1550741563 ^ var2, 7) - -755103722;
                    var31 = (int)(6999475595567754063L ^ var2 ^ -4719628261024764009L);
                    us.m0vy.moondlc.m0vyguard.id_1358.id_7368().id_2525(this);
                    var3 = Integer.reverse(Integer.reverse(-813454819 + var2));
                    break;
                case -813454819:
                    int var30 = (Integer.rotateRight(2063234902 ^ var2, 18) - -390983003) * 2063234903;
                    return;
                case -40794580:
                    int var28 = Integer.rotateLeft(-113699571 ^ var2, 18) - 843525070;
                    var28 = (int)(4290728885501619023L ^ var2 ^ -8426090754350654778L);

                    try {
                        var4++;
                        var3 = -1035483423 + var2 + -1219313541 - -1219313541;
                    } catch (UnsupportedOperationException var5) {
                        var3 = -1035483423 + var2 ^ -1291503690 ^ -1291503690;
                    }

                    var4 += 2;
                    break;
                case 140015343:
                    int var25 = (Integer.rotateLeft(951171293 ^ var2, 10) - -505216514) * 951171293;
                    var25 = (int)(-431475987300684977L ^ var2 ^ -3409080769460020777L);
                    var25 = (int)(-7789629770004001522L ^ var2 ^ -6589493552236295654L);
                    var3 = -1035483423 + var2 + -2126676384 - -2126676384;
                    var4 -= 3;
                    break;
                case 393848024:
                    int var22 = (Integer.rotateRight(-1802694378 ^ var2, 5) - 24293605) * -1802694377;
                    var22 = (int)(7059294994394304436L ^ var2 ^ -5495975312899477954L);
                    var3 = -1331132239 + var2;
                    var22 = (int)(5063837238873329968L ^ var2 ^ 5131731184942260573L);
                    var3 = (int)(-1035483423 + var2 ^ 6409719543601417140L ^ 6409719543601417140L);
                    break;
                case 730828229:
                    int var20 = (Integer.rotateLeft(1393455709 ^ var2, 13) - 320698494) * 1393455709;
                    var20 = (int)(-7945233337045161137L ^ var2 ^ 5021657732977561256L);

                    try {
                        if ((-8936275483923527103L ^ var2 | 1L) == 0L) {
                            throw new IllegalStateException();
                        }

                        var3 = -1035483423 + var2 ^ 660365077 ^ 660365077;
                    } catch (IllegalStateException var6) {
                        var3 = -1035483423 + var2;
                    }

                    var4 -= 2;
                    break;
                case 1287705129:
                    int var18 = Integer.rotateRight(-456016158 ^ var2, 15) + -1178354535;
                    var3 = -1926990553 + var2 ^ 34915870 ^ 34915870;
                    var18 = (Integer.rotateRight(-191677505 ^ var2, 17) - -1573790884) * -191677505;

                    try {
                        var4 -= 5;
                        if ((2367579303105903731L ^ var2 | 1L) == 0L) {
                            throw new NoSuchElementException();
                        }

                        var3 = -1035483423 + var2 + 1797735095 - 1797735095;
                    } catch (NoSuchElementException var8) {
                        var3 = -1035483423 + var2 ^ 1679335353 ^ 1679335353;
                    }
                    break;
                default:
                    int var10000 = (Integer.rotateLeft(1827342460 ^ var2, 16) - 886285887) * 1827342461;
                    var3 = (int)(-1035483423 + var2 ^ 8383163758600598952L ^ 8383163758600598952L);
            }
        }
    }

    private boolean Cls_796() {
        int var1 = -1037020435;
        var1 = Integer.rotateLeft(var1 * -175877445, 15) ^ -999265322;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 6);
        int var2 = var1 ^ 616441507;
        if ((var2 ^ var1) != 616441507) {
            int var10000 = (-426871730 ^ var1) - 168294884;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        return this.id_7337.id_0343() != this.id_0770 || this.id_7347.id_0179() || !this.id_5898.id_0179();
    }

    public Cls_349 id_7380() {
        int var1 = 385293198;
        var1 = Integer.rotateLeft(var1 * 1057442579, 7) ^ 1724609201;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 4);
        int var2 = var1 ^ 575591300;
        if ((var2 ^ var1) != 575591300) {
            int var10000 = (884590602 ^ var1) + 2131537024;
        }

        return this.id_7340.id_0337();
    }

    private void id_6928() {
        if (mc.field_1687 != null && mc.field_1724 != null) {
            HashSet var1 = new HashSet();
            boolean var2 = mc.field_1690.method_31044().method_31034();
            double var3 = this.id_7339.id_0175() * this.id_7339.id_0175();

            for (class_1657 var6 : mc.field_1687.method_18456()) {
                if (this.id_7381(var6, var2, var3)) {
                    var1.add(var6.method_5628());
                }
            }

            this.id_7358.clear();
            this.id_7358.addAll(var1);
        } else {
            this.id_7358.clear();
        }
    }

    private void id_7370() {
        if (mc.field_1687 != null && mc.field_1724 != null && !this.id_7359) {
            this.id_7382(2.0F * this.id_0430.id_0175(), this.id_7342.id_0175() / 10.0F, this.Cls_784.id_0175());
        }
    }

    private void id_7382(float var1, float var2, float var3) {
        int var6 = -1528867507;
        var6 = Integer.rotateLeft(var6 * 2024350389, 23) ^ -2050512457;
        int var7 = var6 ^ -999228382;
        if ((var7 ^ var6) != -999228382) {
            int var10000 = (1622124911 ^ var6) - 1630797935;
        }

        if (mc.field_1687 != null && mc.field_1724 != null && mc.method_62887() != null) {
            try {
                class_279 var4 = id_7383(mc.method_62887(), id_7335, class_9960.field_53903);
                if (var4 == null) {
                    return;
                }

                try {
                    id_2726(var4, "uRadius", Math.max(Float.intBitsToFloat(Integer.rotateLeft(-1035697211 ^ -1317556086, 26)), var1));
                } catch (Exception var12) {
                }

                try {
                    id_7376(var4, "uIntensity", Math.max(0.0F, var2));
                } catch (Exception var11) {
                }

                try {
                    var4.method_57799("uSharpness", Math.max(0.0F, var3));
                } catch (Exception var10) {
                }

                try {
                    id_7384(var4, "Glow".concat("Intensity"), Math.max(0.0F, var2 * Float.intBitsToFloat(Integer.rotateLeft(-683414408 ^ -683547272, 13))));
                } catch (Exception var9) {
                }

                try {
                    var4.method_57799("Origina".concat("lIntensity"), id_7385(0.0F, var3));
                } catch (Exception var8) {
                }
            } catch (Exception var13) {
                System.err.println("[Outlines] Failed to load outline post effect: " + id_7386(var13));
                var13.printStackTrace();
                this.id_7359 = true;
            }
        }
    }

    private void id_7367() {
        this.id_7382(2.0F, 0.2F, 1.0F);
    }

    public Cls_743 id_6775() {
        int var1 = 323706672;
        var1 = Integer.rotateLeft(var1 * 234601227, 14) ^ 1297565392;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 20);
        int var2 = var1 ^ -865547956;
        if ((var2 ^ var1) != -865547956) {
            int var10000 = (-551315844 ^ var1) + 1741077393;
        }

        return this.id_0770;
    }

    public Cls_575 id_7387() {
        int var1 = Cls_614.id_7377(-930239479);
        int var2 = var1 ^ -369173581;
        if ((var2 ^ var1) != -369173581) {
            int var10000 = (Integer.rotateRight(561215418 ^ var1, 7) + 291053249) * 561215419;
        }

        return this.id_7337;
    }

    public Cls_743 id_7388() {
        int var1 = -170201534;
        var1 = Integer.rotateLeft(var1 * -712098911, 3) ^ 582212706;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 27);
        int var2 = var1 ^ -349709628;
        if ((var2 ^ var1) != -349709628) {
            int var10000 = (519910534 ^ var1) - 134591418;
        }

        return this.id_4995;
    }

    private boolean id_7381(class_1657 var1, boolean var2, double var3) {
        int var6 = 1204948664;
        var6 = Integer.rotateLeft(var6 * 1004632577, 18) ^ 1399304623;
        var6 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var6, 10);
        var6 = (int)Double.doubleToLongBits(var3) ^ var6;
        int var7 = var6 ^ -1329068761;
        if ((var7 ^ var6) != -1329068761) {
            int var10000 = (-149288033 ^ var6) - 1587192964;
        }

        if (var1 == null || !id_4042(var1)) {
            return false;
        }

        if (var1 == mc.field_1724 && var2) {
            return false;
        }

        boolean var5 = id_7389(id_7390(Moondlc.getInstance()), id_4706(var1).getString());
        return var5 && !this.id_7338.id_0179() ? false : mc.field_1724.method_5858(var1) <= var3;
    }

    private static Cls_769 id_7390(Moondlc var0) {
        int var1 = 1831181826;
        var1 = Integer.rotateLeft(var1 * 1170204235, 16) ^ -1803512223;
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 8);
        int var2 = var1 ^ -689530633;
        if ((var2 ^ var1) != -689530633) {
            int var10000 = (-1144846603 ^ var1) - 1959400854;
        }

        return var0.getFriendManager();
    }

    private static class_2561 id_4706(class_1657 var0) {
        int var1 = -1380580055;
        var1 = Integer.rotateLeft(var1 * -87282139, 27) ^ 1198672802;
        int var2 = var1 ^ -925586169;
        if ((var2 ^ var1) != -925586169) {
            int var10000 = (1700964398 ^ var1) + -1529359595;
        }

        return var0.method_5477();
    }

    private static boolean id_7389(Cls_769 var0, String var1) {
        int var2 = 1616195621;
        var2 = Integer.rotateLeft(var2 * -918892511, 7) ^ 786765660;
        var2 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 10);
        int var3 = var2 ^ -1749511333;
        if ((var3 ^ var2) != -1749511333) {
            int var10000 = (-135421058 ^ var2) + -1770110953;
        }

        return var0.id_0177(var1);
    }

    private static class_279 id_7383(class_10151 var0, class_2960 var1, Set var2) {
        int var3 = -1550462090;
        var3 = Integer.rotateLeft(var3 * -1769729291, 4) ^ -1198081415;
        var3 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var3, 18);
        var3 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var3, 26);
        int var4 = var3 ^ -283524257;
        if ((var4 ^ var3) != -283524257) {
            int var10000 = (1284247593 ^ var3) - -1294395022;
        }

        return var0.method_62941(var1, var2);
    }

    public Cls_366 id_7391() {
        int var1 = 996087947;
        var1 = Integer.rotateLeft(var1 * 1466325045, 23) ^ 1517705281;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -1645135144;
        if ((var2 ^ var1) != -1645135144) {
            int var10000 = (-1498537389 ^ var1) + -521777387;
        }

        return this.id_5512;
    }

    public Cls_214 id_0925() {
        return this.id_7348;
    }

    public Cls_214 id_7392() {
        int var1 = 692742517;
        var1 = Integer.rotateLeft(var1 * 140430369, 22) ^ -416867577;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 18);
        int var2 = var1 ^ 2007483860;
        if ((var2 ^ var1) != 2007483860) {
            int var10000 = (1592634529 ^ var1) + 1488633285;
        }

        return this.id_7347;
    }

    public Cls_208 id_5782() {
        int var1 = 867738613;
        var1 = Integer.rotateLeft(var1 * -882714857, 20) ^ -2106114639;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 1901117425;
        if ((var2 ^ var1) != 1901117425) {
            int var10000 = (1122507780 ^ var1) + 1167380922;
        }

        return this.id_6372;
    }

    public Cls_208 id_7393() {
        int var1 = Cls_614.id_7377(-1012854275);
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 1658013264;
        if ((var2 ^ var1) != 1658013264) {
            int var10000 = Integer.rotateLeft(-1586341971 ^ var1, 7) - -1858716370;
            var10000 = (int)(7188019402822183759L ^ var1 ^ 1031468463127358032L);
        }

        return this.id_6483;
    }

    private static String id_7394(String var0, int var1, int var2, int var3) {
        try {
            int var6 = 569757824;
            var6 = Integer.rotateLeft(var6 * -1983679921, 4) ^ -54577377;
            var6 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var6, 3);
            var6 = var3 ^ var6;
            int var7 = var6 ^ -240515602;
            if ((var7 ^ var6) != -240515602) {
                int var10000 = (-799025810 ^ var6) - 1574957518;
            }

            if ((300 & 0) != 0) {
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
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft(var1 ^ var3 ^ -698817455 ^ var2 ^ var5 * -1743502301 ^ id_7364, 9) ^ id_7365);
        }

        return new String(var4);
    }

    public Cls_214 id_7395() {
        int var1 = 488203884;
        var1 = Integer.rotateLeft(var1 * -295850057, 19) ^ -1097757714;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 26);
        int var2 = var1 ^ -530663368;
        if ((var2 ^ var1) != -530663368) {
            int var10000 = (-45621676 ^ var1) + -857646788;
        }

        return this.id_7353;
    }

    public Cls_366 id_7396() {
        int var1 = -1540805115;
        var1 = Integer.rotateLeft(var1 * 551747839, 10) ^ 1383344853;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -761207946;
        if ((var2 ^ var1) != -761207946) {
            int var10000 = (1988742515 ^ var1) - 1963733356;
        }

        return this.id_7339;
    }

    public Cls_208 id_7397() {
        int var1 = -219168438;
        var1 = Integer.rotateLeft(var1 * 465037229, 20) ^ -454106382;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -1735827242;
        if ((var2 ^ var1) != -1735827242) {
            int var10000 = (1785110940 ^ var1) + -1643310675;
        }

        return this.id_7356;
    }

    private static boolean id_7375(OutlinesModule var0) {
        int var1 = -169794456;
        var1 = Integer.rotateLeft(var1 * -715708515, 9) ^ 1209526227;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 1952724107;
        if ((var2 ^ var1) != 1952724107) {
            int var10000 = (-2121985821 ^ var1) + 2000121455;
        }

        return var0.id_0007();
    }

    private static Cls_743 id_2001(Cls_575 var0) {
        int var1 = Cls_614.id_7377(5588519);
        int var2 = var1 ^ 1127749019;
        if ((var2 ^ var1) != 1127749019) {
            int var10000 = (Integer.rotateLeft(1131238332 ^ var1, 11) - 781894399) * 1131238333;
        }

        return var0.id_0343();
    }

    public Cls_366 id_7398() {
        int var1 = Cls_614.id_7377(-1224562515);
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 6);
        int var2 = var1 ^ 374620633;
        if ((var2 ^ var1) != 374620633) {
            int var10000 = (Integer.rotateLeft(-1588139660 ^ var1, 7) - -1914444729) * -1588139659;
        }

        return this.id_7354;
    }

    public Cls_366 id_7399() {
        int var1 = -1723992668;
        var1 = Integer.rotateLeft(var1 * -1560737979, 10) ^ 904988792;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 3);
        int var2 = var1 ^ 717382817;
        if ((var2 ^ var1) != 717382817) {
            int var10000 = (-1275096827 ^ var1) + -793947722;
        }

        return this.Cls_662;
    }

    private static boolean id_4042(class_1657 var0) {
        int var1 = -80344267;
        var1 = Integer.rotateLeft(var1 * 1396750033, 10) ^ -523706379;
        int var2 = var1 ^ 1760850922;
        if ((var2 ^ var1) != 1760850922) {
            int var10000 = (-1815971617 ^ var1) + 1151971131;
        }

        return var0.method_5805();
    }

    public Cls_366 id_7400() {
        int var1 = 1702225438;
        var1 = Integer.rotateLeft(var1 * -177346417, 19) ^ 714873420;
        int var2 = var1 ^ 1093849139;
        if ((var2 ^ var1) != 1093849139) {
            int var10000 = (608646701 ^ var1) - -575091328;
        }

        return this.id_4609;
    }

    public Cls_366 id_7401() {
        int var1 = -1755767717;
        var1 = Integer.rotateLeft(var1 * -648383305, 26) ^ -145531521;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 8);
        int var2 = var1 ^ 1753815093;
        if ((var2 ^ var1) != 1753815093) {
            int var10000 = (-3144594 ^ var1) - 115049917;
        }

        return this.id_7346;
    }

    public Cls_366 id_3818() {
        int var1 = 612625989;
        var1 = Integer.rotateLeft(var1 * 478991395, 6) ^ 1403959752;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -1452609313;
        if ((var2 ^ var1) != -1452609313) {
            int var10000 = (-1914102118 ^ var1) + 984135095;
        }

        return this.id_7344;
    }

    public Cls_214 id_7402() {
        int var1 = -600125693;
        var1 = Integer.rotateLeft(var1 * 1563285013, 13) ^ 61896497;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 23);
        int var2 = var1 ^ 1294539077;
        if ((var2 ^ var1) != 1294539077) {
            int var10000 = (-1860970938 ^ var1) + 1603739296;
        }

        return this.id_7338;
    }

    private static void id_7366(OutlinesModule var0) {
        int var1 = 767824675;
        var1 = Integer.rotateLeft(var1 * -529372003, 16) ^ -1002780426;
        int var2 = var1 ^ -111614851;
        if ((var2 ^ var1) != -111614851) {
            int var10000 = (-727910562 ^ var1) - -284468464;
        }

        var0.id_7370();
    }

    private static void id_2726(class_279 var0, String var1, float var2) {
        int var3 = Cls_614.id_7377(-1482026131);
        var3 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var3, 4);
        var3 = Integer.rotateRight(Float.floatToIntBits(var2) ^ var3, 22);
        int var4 = var3 ^ 597516593;
        if ((var4 ^ var3) != 597516593) {
            int var10000 = (Integer.rotateLeft(-2076741028 ^ var3, 3) - 118782047) * -2076741027;
        }

        var0.method_57799(var1, var2);
    }

    private static String[] id_7379(String var0) {
        int var5 = Cls_614.id_7377(2082596211);
        int var6 = var5 ^ -1195525162;
        if ((var6 ^ var5) != -1195525162) {
            int var10000 = Integer.rotateLeft(-996385115 ^ var5, 11) - -749923018;
            var10000 = (int)(445557949450218319L ^ var5 ^ 2035771180030992780L);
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

    private static void id_7384(class_279 var0, String var1, float var2) {
        int var3 = Cls_614.id_7377(1199379465);
        var3 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var3;
        int var4 = var3 ^ -490908280;
        if ((var4 ^ var3) != -490908280) {
            int var10000 = Integer.rotateLeft(-1514126975 ^ var3, 7) + 379948506;
            var10000 = (int)(7454283924652747599L ^ var3 ^ 2452354145562747700L);
        }

        var0.method_57799(var1, var2);
    }

    private static String[] j1i5b3h4xn(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static float id_7385(float var0, float var1) {
        int var2 = -1238582627;
        var2 = Integer.rotateLeft(var2 * -1510252795, 4) ^ -1739434470;
        var2 = Integer.rotateRight(Float.floatToIntBits(var0) ^ var2, 19);
        int var3 = var2 ^ -591094781;
        if ((var3 ^ var2) != -591094781) {
            int var10000 = (1793599134 ^ var2) - -2114046158;
        }

        return Math.max(var0, var1);
    }

    private static String id_7386(Exception var0) {
        int var1 = Cls_614.id_7377(-2033881606);
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 12);
        int var2 = var1 ^ -1165891071;
        if ((var2 ^ var1) != -1165891071) {
            int var10000 = (Integer.rotateRight(1011124219 ^ var1, 10) + 1353324192) * 1011124219;
        }

        return var0.getMessage();
    }
}
