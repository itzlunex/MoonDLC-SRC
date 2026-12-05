package us.m0vy.moondlc.m0vyguard;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.Arrays;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.stream.Collectors;
import net.minecraft.class_2561;

public enum Cls_163 {
    id_3144("save", "create", "add"),
    id_3145("delete", "remove", "del"),
    id_3146("list"),
    id_2901("load", "use"),
    id_3147("dir", "direction");

    private final List id_3148;
    private static final Cls_163[] Cls_629 = $values();
    private static final int id_2492 = 975622783;
    private static final int id_3149 = -1153990722;
    private static final int id_3150 = 475673199;
    private static final int id_3151 = 1686131027;
    private static final int t3d4wk5a8 = -286845473;
    private static final int p0zz00hsq = 862627249;

    Cls_163(String... var3) {
        this.id_3148 = Arrays.stream(var3).map(String::toLowerCase).collect(Collectors.toList());
    }

    public static Optional from(String var0) {
        int var2 = 40733097;
        var2 = Integer.rotateLeft(var2 * -954073667, 5) ^ -50020997;
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        int var3 = var2 ^ -1652019762;
        if ((var3 ^ var2) != -1652019762) {
            int var10000 = (-1612340121 ^ var2) - 523267617;
        }

        String var1 = var0.toLowerCase();
        return Arrays.stream(values()).filter(x -> Cls_163.deobf_lambda_from_4(var1, x)).findFirst();
    }

    private static Cls_163[] $values() {
        int var0 = -1668133382;
        var0 = Integer.rotateLeft(var0 * 1154920273, 19) ^ 609880207;
        int var1 = var0 ^ -515151845;
        if ((var1 ^ var0) != -515151845) {
            int var10000 = (2111383009 ^ var0) - 1739226387;
        }

        return new Cls_163[]{id_3144, id_3145, id_3146, id_2901, id_3147};
    }

    private void saveConfig(String var1) {
        int var4 = 0;
        int var2 = 2056119942;
        var2 = Integer.rotateLeft(var2 * 1768482253, 26) ^ -1018330386;
        var2 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 27);
        int var3 = (int)(var2 - -1070424398 ^ 1079457398518907857L ^ 1079457398518907857L);

        while (true) {
            var4 = var2 - var3;
            if (var4 > -775757859) {
                if (var4 > 390635219) {
                    if (var4 > 1285124674) {
                        if (var4 == 2031652602) {
                            int var38 = (Integer.rotateRight(-782088558 ^ var2, 13) + 1598302953) * -782088557;
                            var3 = (int)(var2 - -1070424398 ^ 5188830939200472520L ^ 5188830939200472520L);
                            var38 = (Integer.rotateLeft(773567832 ^ var2, 8) + -1715956509) * 773567833;
                            var4 -= 3;
                            continue;
                        }

                        if (var4 == 2054479163) {
                            int var34 = (Integer.rotateRight(286934647 ^ var2, 5) - 378283940) * 286934647;
                            var3 = (int)(var2 - -1676508553 ^ -1588478312481560007L ^ -1588478312481560007L);
                            var34 = (Integer.rotateLeft(-828539567 ^ var2, 12) + 158321674) * -828539567;
                            var34 = (int)(878152913838730063L ^ var2 ^ 6604673001998366094L);
                            var3 = (int)(var2 - -1436100716 ^ 2282398971892759377L ^ 2282398971892759377L);
                            var34 = (Integer.rotateLeft(1307125240 ^ var2, 12) + 1939421251) * 1307125241;
                            var3 = Integer.reverse(Integer.reverse(var2 - -1070424398));
                            var4 += 5;
                            continue;
                        }

                        int var10000 = Integer.rotateRight(-134032305 ^ var2, 18) - 213210316;
                    } else {
                        if (var4 == 699175944) {
                            int var42 = (Integer.rotateRight(528502174 ^ var2, 6) - -723057315) * 528502175;
                            var3 = Integer.reverse(Integer.reverse(var2 - 526867744));
                            var42 = (Integer.rotateLeft(-226144080 ^ var2, 17) + 1652712587) * -226144079;
                            var42 = (int)(-4349671590671458813L ^ var2 ^ 4902014697749883540L);
                            var3 = var2 - 166317991 ^ 365685007 ^ 365685007;
                            var42 = (int)(5866413035789047514L ^ var2 ^ -6748974542190604542L);
                            var3 = (int)(var2 - -1070424398 ^ -8168845424269348652L ^ -8168845424269348652L);
                            var4++;
                            continue;
                        }

                        if (var4 == 1285124674) {
                            int var41 = Integer.rotateRight(-1800351410 ^ var2, 5) - 96925613;

                            try {
                                var4 += 3;
                                var3 = (int)(var2 - -1070424398 ^ 4812700331215212860L ^ 4812700331215212860L);
                            } catch (IllegalArgumentException var5) {
                                var3 = var2 - -1070424398 ^ -1388173083 ^ -1388173083;
                            }
                            continue;
                        }

                        int var40 = (Integer.rotateRight(-1215763841 ^ var2, 9) - 1039271068) * -1215763841;
                    }
                } else {
                    if (var4 == -413595406) {
                        int var51 = (Integer.rotateRight(-209059438 ^ var2, 17) + -2112630807) * -209059437;
                        return;
                    }

                    if (var4 == 128875247) {
                        int var50 = Integer.rotateRight(-349445081 ^ var2, 16) - 2125348852;
                        qsl4fwgc(Cls_067.id_0873(), var1);
                        id_0847.id_0848(
                            class_2561.method_30163(
                                owe27chaxo2t66(
                                    "commands.co"
                                        .concat(
                                            i5zkgpza0yo2u(
                                                "꓂ꕟ\uabefꩴ껖꼶꦳\ua8c9뭡맵", -998749219 + 1507037656, 232003194 ^ 412871413, xtqtn44ba1(-800988070 ^ 1367516916, 28)
                                            )
                                        ),
                                    new Object[]{var1}
                                )
                            )
                        );

                        try {
                            var4 += 3;
                            if ((1408214948391829717L ^ var2 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var3 = var2 - -413595406 + -729860984 - -729860984;
                        } catch (ArithmeticException var8) {
                            var3 = (int)(var2 - -413595406 ^ 7958797633180146158L ^ 7958797633180146158L);
                        }
                        continue;
                    }

                    if (var4 == 390635219) {
                        int var46 = (Integer.rotateLeft(-364974059 ^ var2, 16) - 1643950534) * -364974059;
                        var46 = (int)(2921813784816577359L ^ var2 ^ 4692894960179608777L);
                        var3 = Integer.reverse(Integer.reverse(var2 - -38749537));
                        var46 = (Integer.rotateLeft(-548789379 ^ var2, 14) - 240642910) * -548789379;
                        var46 = (int)(2159631328009841487L ^ var2 ^ -1733741708078115296L);

                        try {
                            var4 += 3;
                            if ((2356960761264973043L ^ var2 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var3 = Integer.reverse(Integer.reverse(var2 - -1070424398));
                        } catch (UnsupportedOperationException var7) {
                            var3 = Integer.reverse(Integer.reverse(var2 - -1070424398));
                        }

                        var4 -= 2;
                        continue;
                    }
                }
            } else if (var4 > -1506756902) {
                if (var4 == -1502338429) {
                    int var59 = (Integer.rotateRight(1793250655 ^ var2, 16) - -170560068) * 1793250655;
                    var59 = (int)(-2241907292137445019L ^ var2 ^ -5254402071554397161L);
                    var3 = var2 - 278984170 ^ 1731859841 ^ 1731859841;
                    var59 = (int)(-5756816921714892481L ^ var2 ^ -6452043357356503578L);
                    var3 = var2 - -1070424398 + -1191342 - -1191342;
                    var4 -= 3;
                    continue;
                }

                if (var4 == -1070424398) {
                    int var56 = (Integer.rotateRight(-701285550 ^ var2, 13) + -191771095) * -701285549;
                    if (var1 == null) {
                        var3 = var2 - -1950073878;
                        var56 = (Integer.rotateLeft(1888891701 ^ var2, 17) - -1500654938) * 1888891701;
                        var56 = (int)(-5610186577443230897L ^ var2 ^ -4080117113938196072L);
                        var3 = (int)(var2 - -413595406 ^ -7840514619702890436L ^ -7840514619702890436L);
                        var4--;
                    } else {
                        try {
                            if ((744308544435537625L ^ var2 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var3 = var2 - 128875247 ^ -564759060 ^ -564759060;
                        } catch (UnsupportedOperationException var9) {
                            var3 = Integer.reverse(Integer.reverse(var2 - 128875247));
                        }
                    }
                    continue;
                }

                if (var4 == -775757859) {
                    int var52 = (Integer.rotateRight(-1376544782 ^ var2, 8) + 350029193) * -1376544781;
                    var3 = var2 - -844967057 ^ -2008023205 ^ -2008023205;
                    var52 = (Integer.rotateLeft(186719129 ^ var2, 4) + 1566570178) * 186719129;
                    var52 = (int)(-3921591133862040753L ^ var2 ^ -7622198220865126666L);
                    var52 = (int)(-1588213289151401255L ^ var2 ^ -1320806394100416966L);
                    var3 = var2 - -1070424398 + 625208980 - 625208980;
                    continue;
                }
            } else {
                if (var4 == -1912929810) {
                    int var69 = Integer.rotateRight(-1560293401 ^ var2, 7) - -1051210700;
                    var3 = Integer.reverse(Integer.reverse(var2 - 518591278));
                    var69 = Integer.rotateLeft(144669829 ^ var2, 4) - 263041878;
                    var69 = (int)(-3878212015712048305L ^ var2 ^ 6341212423797094794L);

                    try {
                        var4 -= 5;
                        if ((3099719741050139831L ^ var2 | 1L) == 0L) {
                            throw new NoSuchElementException();
                        }

                        var3 = (int)(var2 - -1070424398 ^ -1569559771745535329L ^ -1569559771745535329L);
                    } catch (NoSuchElementException var6) {
                        var3 = Integer.reverse(Integer.reverse(var2 - -1070424398));
                    }

                    var4 -= 5;
                    continue;
                }

                if (var4 == -1791669406) {
                    int var67 = Integer.rotateLeft(-919966264 ^ var2, 12) + 1619061363;
                    var3 = Integer.reverse(Integer.reverse(var2 - -1070424398));
                    var67 = Integer.rotateRight(-1995526545 ^ var2, 4) - -1658536276;
                    var4 += 5;
                    continue;
                }

                if (var4 == -1506756902) {
                    int var64 = Integer.rotateLeft(1290882413 ^ var2, 12) - 1435893614;
                    var64 = (int)(-8195456963479016625L ^ var2 ^ 4310088991853031766L);
                    var3 = Integer.reverse(Integer.reverse(var2 - 1685688809));
                    var64 = (Integer.rotateLeft(288897012 ^ var2, 5) - 439117255) * 288897013;
                    var3 = Integer.reverse(Integer.reverse(var2 - -1070424398));
                    var4 += 2;
                    continue;
                }
            }

            int var62 = (Integer.rotateLeft(1438618329 ^ var2, 13) + 1720739714) * 1438618329;
            var62 = (int)(-7562321248666719409L ^ var2 ^ -8883206116528847925L);
            var3 = var2 - -1070424398 ^ 334368654 ^ 334368654;
        }
    }

    private static void deobf_lambda_createHandler_0(String var0) {
        int var3 = 0;
        int var1 = 354408531;
        var1 = Integer.rotateLeft(var1 * -401627723, 9) ^ -1478579897;
        int var2 = (int)(-1836798553 + var1 ^ 2498747063368435388L ^ 2498747063368435388L);

        while (true) {
            var3 = var2 - var1;
            if (var3 > -572280010) {
                if (var3 > 372510783) {
                    if (var3 > 1425127863) {
                        if (var3 == 1456748970) {
                            int var50 = Integer.rotateLeft(-504350240 ^ var1, 15) + 1618256219;

                            try {
                                var3 += 5;
                                if ((-4554719572815575095L ^ var1 | 1L) == 0L) {
                                    throw new IllegalStateException();
                                }

                                var2 = -1836798553 + var1 + -523839003 - -523839003;
                            } catch (IllegalStateException var5) {
                                var2 = (int)(-1836798553 + var1 ^ 266908780363249780L ^ 266908780363249780L);
                            }

                            var3 -= 4;
                            continue;
                        }

                        if (var3 == 2010135154) {
                            int var46 = Integer.rotateRight(845165795 ^ var1, 9) + 503580344;
                            var2 = Integer.reverse(Integer.reverse(1295289232 + var1));
                            var46 = (Integer.rotateRight(950757247 ^ var1, 10) - -518051940) * 950757247;
                            var46 = (int)(-57443275144045078L ^ var1 ^ 3042815039874683830L);
                            var2 = 1490646360 + var1 ^ -434621588 ^ -434621588;
                            var46 = (int)(2751550292414055693L ^ var1 ^ 982784584758190479L);
                            var2 = (int)(-1836798553 + var1 ^ -2928574845705711715L ^ -2928574845705711715L);
                            var3 -= 3;
                            continue;
                        }

                        if (var3 == 2044796126) {
                            int var10000 = (Integer.rotateRight(-1661919277 ^ var1, 6) + 93354440) * -1661919277;
                            var2 = (int)(-1279948673 + var1 ^ -3153003529495274432L ^ -3153003529495274432L);
                            var10000 = Integer.rotateLeft(-1194229212 ^ var1, 10) - 1706844567;
                            var2 = -1836798553 + var1 ^ 1298185949 ^ 1298185949;
                            var10000 = Integer.rotateLeft(-837390008 ^ var1, 12) + -116041997;
                            var3--;
                            continue;
                        }
                    } else {
                        if (var3 == 752176212) {
                            int var52 = (Integer.rotateRight(678789598 ^ var1, 8) - -359114467) * 678789599;
                            var52 = (int)(-8438805971900720131L ^ var1 ^ 5776715760833181719L);
                            var2 = (int)(540080715 + var1 ^ -934546768358452788L ^ -934546768358452788L);
                            var52 = (int)(-6388095210233589499L ^ var1 ^ 2877863924322853728L);
                            var2 = -1836798553 + var1;
                            continue;
                        }

                        if (var3 == 1425127863) {
                            int var51 = Integer.rotateLeft(194433640 ^ var1, 4) + 1805720019;
                            Cls_067.id_0873().id_1227(var0);
                            id_0847.id_0848(class_2561.method_30163("Config " + var0 + " removed."));

                            try {
                                var3--;
                                var2 = (int)(372510783 + var1 ^ 2714420992360850754L ^ 2714420992360850754L);
                            } catch (IllegalArgumentException var11) {
                                var2 = Integer.reverse(Integer.reverse(372510783 + var1));
                            }

                            var3--;
                            continue;
                        }
                    }
                } else if (var3 > 309417047) {
                    if (var3 == 315430810) {
                        int var56 = Integer.rotateLeft(-1308028312 ^ var1, 9) + -1820927533;
                        var2 = 1429824502 + var1;
                        var56 = Integer.rotateRight(-126572638 ^ var1, 18) + 444459993;
                        var2 = -1836798553 + var1 ^ 190491974 ^ 190491974;
                        var3 -= 5;
                        continue;
                    }

                    if (var3 == 372510783) {
                        int var55 = Integer.rotateRight(-674518006 ^ var1, 13) + 638022769;
                        return;
                    }
                } else {
                    if (var3 == 64804219) {
                        int var65 = Integer.rotateLeft(-314523040 ^ var1, 16) + -1087035173;
                        var2 = 934677762 + var1 ^ -1051264810 ^ -1051264810;
                        var65 = Integer.rotateLeft(-2088754776 ^ var1, 3) + -253644141;
                        var2 = 2145542049 + var1 ^ 636402020 ^ 636402020;
                        var65 = (Integer.rotateLeft(-1546532580 ^ var1, 7) - -624625249) * -1546532579;
                        var2 = (int)(-1836798553 + var1 ^ 5007683276682437511L ^ 5007683276682437511L);
                        var3 -= 3;
                        continue;
                    }

                    if (var3 == 309417047) {
                        int var60 = Integer.rotateRight(-1856561054 ^ var1, 5) + -1645573351;
                        var2 = Integer.reverse(Integer.reverse(-1090760905 + var1));
                        var60 = Integer.rotateLeft(266384013 ^ var1, 4) - -258785714;
                        var60 = (int)(-3651824804935963825L ^ var1 ^ -4318807894188869771L);
                        var60 = (int)(2547667107329738938L ^ var1 ^ -4753522881335137433L);
                        var2 = -712700914 + var1;
                        var60 = (int)(-6467121739325921546L ^ var1 ^ -6096329937549336239L);
                        var2 = -1836798553 + var1 ^ -410773019 ^ -410773019;
                        var3 -= 5;
                        continue;
                    }

                    int var58 = Integer.rotateLeft(94674177 ^ var1, 3) + -1286823334;
                    var58 = (int)(-4101034077214938289L ^ var1 ^ -7275421049557605379L);
                }
            } else if (var3 > -1619080230) {
                if (var3 > -1214224391) {
                    if (var3 == -1094535268) {
                        int var70 = Integer.rotateRight(1552278339 ^ var1, 14) + 949232728;

                        try {
                            var3 -= 3;
                            if ((4573666708990431621L ^ var1 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var2 = Integer.reverse(Integer.reverse(-1836798553 + var1));
                        } catch (NoSuchElementException var8) {
                            var2 = -1836798553 + var1 ^ -1463569146 ^ -1463569146;
                        }

                        var3 -= 5;
                        continue;
                    }

                    if (var3 == -572280010) {
                        int var68 = Integer.rotateRight(-1559261402 ^ var1, 7) - -1019218731;
                        var2 = 492273991 + var1 ^ -935648283 ^ -935648283;
                        var68 = (Integer.rotateLeft(9267856 ^ var1, 3) + 360548011) * 9267857;

                        try {
                            var3 -= 5;
                            if ((-6693452305843555327L ^ var1 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var2 = -1836798553 + var1 ^ 1730394458 ^ 1730394458;
                        } catch (ArithmeticException var7) {
                            var2 = -1836798553 + var1 ^ 563977162 ^ 563977162;
                        }

                        var3 += 2;
                        continue;
                    }
                } else {
                    if (var3 == -1495704351) {
                        int var75 = (Integer.rotateLeft(-2128549580 ^ var1, 3) - -1487283065) * -2128549579;

                        try {
                            if ((-4562456057150838975L ^ var1 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var2 = -1836798553 + var1 + 1298419145 - 1298419145;
                        } catch (NoSuchElementException var4) {
                            var2 = -1836798553 + var1 + 1169292987 - 1169292987;
                        }

                        var3 += 2;
                        continue;
                    }

                    if (var3 == -1214224391) {
                        int var71 = (Integer.rotateLeft(-57161251 ^ var1, 18) - -1698754306) * -57161251;
                        var71 = (int)(4478099616928426831L ^ var1 ^ 3652563446257013147L);
                        if (Cls_067.id_0873().id_1375(var0)) {
                            var71 = (int)(-3780341168095547891L ^ var1 ^ -1005992178138465598L);
                            var2 = Integer.reverse(Integer.reverse(-705431490 + var1));
                            var71 = (int)(325176404504999688L ^ var1 ^ 8727926617356608727L);
                            var2 = 1425127863 + var1 + -780161060 - -780161060;
                        } else {
                            try {
                                var3 += 2;
                                var2 = (int)(-1774052539 + var1 ^ -8215763360956816091L ^ -8215763360956816091L);
                            } catch (IllegalArgumentException var10) {
                                var2 = -1774052539 + var1;
                            }

                            var3 += 2;
                        }
                        continue;
                    }
                }
            } else if (var3 > -1774052539) {
                if (var3 == -1634852973) {
                    int var79 = Integer.rotateRight(1378194254 ^ var1, 13) - -152406611;

                    try {
                        var3 -= 4;
                        if ((4528354155576384849L ^ var1 | 1L) == 0L) {
                            throw new UnsupportedOperationException();
                        }

                        var2 = (int)(-1836798553 + var1 ^ -838212648983823710L ^ -838212648983823710L);
                    } catch (UnsupportedOperationException var6) {
                        var2 = (int)(-1836798553 + var1 ^ 4193737164189343875L ^ 4193737164189343875L);
                    }

                    var3 += 4;
                    continue;
                }

                if (var3 == -1619080230) {
                    int var77 = (Integer.rotateRight(-1969584718 ^ var1, 4) + -854339639) * -1969584717;
                    var2 = Integer.reverse(Integer.reverse(-1167645615 + var1));
                    var77 = Integer.rotateLeft(-1259109696 ^ var1, 9) + -304450437;
                    var2 = -1836798553 + var1 + -883684743 - -883684743;
                    var3 -= 4;
                    continue;
                }

                int var76 = (Integer.rotateRight(-611090441 ^ var1, 14) - -1690690012) * -611090441;
            } else {
                if (var3 == -1836798553) {
                    int var86 = Integer.rotateLeft(398365312 ^ var1, 5) + -462332741;
                    if (var0 == null) {
                        var86 = (int)(3683210188570174168L ^ var1 ^ 3836250038772157419L);
                        var2 = (int)(2001634315 + var1 ^ -5471995897254221730L ^ -5471995897254221730L);
                        var86 = (int)(7428250227797926348L ^ var1 ^ 1802365140327162877L);
                        var2 = Integer.reverse(Integer.reverse(372510783 + var1));
                        var3 += 4;
                    } else {
                        try {
                            if ((-6391918876477625159L ^ var1 | 1L) == 0L) {
                                throw new IllegalArgumentException();
                            }

                            var2 = -1214224391 + var1 ^ 686523216 ^ 686523216;
                        } catch (IllegalArgumentException var9) {
                            var2 = Integer.reverse(Integer.reverse(-1214224391 + var1));
                        }

                        var3 += 5;
                    }
                    continue;
                }

                if (var3 == -1774052539) {
                    int var83 = Integer.rotateLeft(649138884 ^ var1, 7) - -1278286601;
                    id_0847.id_0850(class_2561.method_30163("Config not".concat(" found.")));
                    var83 = (int)(261718649942482507L ^ var1 ^ 7062696889781693074L);
                    var2 = Integer.reverse(Integer.reverse(-1808636172 + var1));
                    var83 = (int)(5995142539060181256L ^ var1 ^ -1031155316140078153L);
                    var2 = 372510783 + var1;
                    var3 += 3;
                    continue;
                }

                int var80 = (Integer.rotateLeft(-553204303 ^ var1, 14) + 103780266) * -553204303;
                var80 = (int)(2140453972615686991L ^ var1 ^ 3055836495630407353L);
            }

            int var82 = Integer.rotateRight(-1501992477 ^ var1, 7) + 756117944;
            var2 = Integer.reverse(Integer.reverse(-1836798553 + var1));
        }
    }

    private static void deobf_lambda_createHandler_1(String var0) {
        int var2 = -291206907;
        var2 = Integer.rotateLeft(var2 * -2045581007, 20) ^ -1457181790;
        int var3 = var2 ^ 1374403583;
        if ((var3 ^ var2) != 1374403583) {
            int var10000 = (-1085328646 ^ var2) - -759893705;
        }

        List var1 = Cls_067.id_0873().id_1392();
        if (var1.isEmpty()) {
            id_0847.id_0848(class_2561.method_30163("Config list ".concat("is empty.")));
        } else {
            id_0847.id_0848(class_2561.method_30163("Config list: " + String.join(", ", var1)));
        }
    }

    private static void deobf_lambda_createHandler_2(String var0) {
        int var3 = 0;
        int var1 = 1735727372;
        var1 = Integer.rotateLeft(var1 * 1956616229, 19) ^ 677479510;
        int var2 = Integer.reverse(var1 ^ -583119134 ^ 1924074683) + 1255906754 - 1255906754;

        while (true) {
            var3 = Integer.reverse(var2) ^ var1 ^ 1924074683;
            switch (var3 & 7) {
                case 0:
                    if (var3 == 1097268520) {
                        int var103 = Integer.rotateLeft(178578529 ^ var1, 4) + 1314211578;
                        var103 = (int)(-4028951056970618033L ^ var1 ^ 7622486517784002045L);
                        return;
                    }

                    if (var3 == 2147279856) {
                        int var101 = Integer.rotateRight(-368643321 ^ var1, 16) - 1530203412;
                        var2 = Integer.reverse(var1 ^ -485469006 ^ 1924074683);
                        var101 = Integer.rotateLeft(-1075369472 ^ var1, 10) + 1096529211;

                        try {
                            var3 -= 2;
                            if ((4704593598114487951L ^ var1 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var2 = Integer.reverse(Integer.reverse(Integer.reverse(var1 ^ -583119134 ^ 1924074683)));
                        } catch (NoSuchElementException var7) {
                            var2 = Integer.reverse(Integer.reverse(Integer.reverse(var1 ^ -583119134 ^ 1924074683)));
                        }

                        var3 -= 3;
                        continue;
                    }
                case 1:
                default:
                    break;
                case 2:
                    if (var3 == -583119134) {
                        int var98 = (Integer.rotateLeft(-1337291020 ^ var1, 9) - 1566895815) * -1337291019;
                        if (var0 == null) {
                            var2 = Integer.reverse(var1 ^ 1097268520 ^ 1924074683) ^ -724280289 ^ -724280289;
                            var98 = Integer.rotateRight(-1755729374 ^ var1, 5) + 1480208729;
                        } else {
                            var2 = Integer.reverse(var1 ^ -107643779 ^ 1924074683);
                            var3 += 5;
                        }
                        continue;
                    }

                    if (var3 == -1713160254) {
                        int var97 = Integer.rotateRight(1240896550 ^ var1, 12) - -113668139;

                        try {
                            var3 += 3;
                            if ((2697538212232812261L ^ var1 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var2 = Integer.reverse(var1 ^ -583119134 ^ 1924074683);
                        } catch (NoSuchElementException var5) {
                            var2 = Integer.reverse(var1 ^ -583119134 ^ 1924074683) + 2105571231 - 2105571231;
                        }
                        continue;
                    }

                    if (var3 == 594213378) {
                        int var95 = Integer.rotateRight(-2089276573 ^ var1, 3) + -269819848;
                        var2 = Integer.reverse(var1 ^ -33731851 ^ 1924074683) + -1986098448 - -1986098448;
                        var95 = (Integer.rotateRight(-1003171725 ^ var1, 11) + -960307928) * -1003171725;

                        try {
                            var3 -= 5;
                            var2 = Integer.reverse(var1 ^ -583119134 ^ 1924074683) ^ -1399223761 ^ -1399223761;
                        } catch (NoSuchElementException var10) {
                            var2 = Integer.reverse(Integer.reverse(Integer.reverse(var1 ^ -583119134 ^ 1924074683)));
                        }

                        var3 -= 2;
                        continue;
                    }

                    if (var3 == 79080066) {
                        int var91 = Integer.rotateLeft(-593475639 ^ var1, 14) + -1144631150;
                        var91 = (int)(2167051605568187215L ^ var1 ^ 3357577670664229364L);
                        var2 = Integer.reverse(var1 ^ 956901715 ^ 1924074683);
                        var91 = (Integer.rotateRight(-1511323146 ^ var1, 7) - 466867205) * -1511323145;
                        var2 = Integer.reverse(var1 ^ 624666387 ^ 1924074683);
                        var91 = (Integer.rotateRight(1125570327 ^ var1, 11) - 606186244) * 1125570327;
                        var2 = (int)(Integer.reverse(var1 ^ -583119134 ^ 1924074683) ^ 2972417917465408762L ^ 2972417917465408762L);
                        var3 += 3;
                        continue;
                    }
                    break;
                case 3:
                    if (var3 == 973979755) {
                        int var88 = Integer.rotateRight(812375490 ^ var1, 9) + -512919111;
                        var2 = (int)(Integer.reverse(var1 ^ -1285483247 ^ 1924074683) ^ 1430825115247670236L ^ 1430825115247670236L);
                        var88 = Integer.rotateLeft(-626058611 ^ var1, 14) - 2140264014;
                        var88 = (int)(1737743699910388559L ^ var1 ^ -7777572408009318934L);

                        try {
                            var3--;
                            if ((1007594917337195605L ^ var1 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var2 = Integer.reverse(var1 ^ -583119134 ^ 1924074683);
                        } catch (NoSuchElementException var6) {
                            var2 = Integer.reverse(var1 ^ -583119134 ^ 1924074683);
                        }

                        var3 += 5;
                        continue;
                    }

                    if (var3 == -1578955893) {
                        int var83 = (Integer.rotateLeft(-1984971055 ^ var1, 4) + -1331316086) * -1984971055;
                        var83 = (int)(5412500933635795791L ^ var1 ^ -2546641440818512917L);
                        var2 = Integer.reverse(var1 ^ -505328937 ^ 1924074683);
                        var83 = (Integer.rotateLeft(1274337621 ^ var1, 12) - 923005062) * 1274337621;
                        var83 = (int)(-8555019152915109041L ^ var1 ^ 1414274431453806429L);
                        var2 = Integer.reverse(var1 ^ -543235605 ^ 1924074683) ^ 441744881 ^ 441744881;
                        var83 = (Integer.rotateRight(-1793017865 ^ var1, 5) - 324265508) * -1793017865;
                        var2 = Integer.reverse(var1 ^ -583119134 ^ 1924074683);
                        continue;
                    }

                    int var81 = (Integer.rotateLeft(1157179673 ^ var1, 11) + 1586075970) * 1157179673;
                    var81 = (int)(-8769767260017071281L ^ var1 ^ -920841975337803450L);
                    break;
                case 4:
                    if (var3 == 1471998892) {
                        int var79 = (Integer.rotateLeft(513019541 ^ var1, 6) - -1203018938) * 513019541;
                        var79 = (int)(-2583200692167185585L ^ var1 ^ -4890765046864931428L);

                        try {
                            var3 -= 5;
                            var2 = Integer.reverse(var1 ^ -583119134 ^ 1924074683);
                        } catch (IllegalArgumentException var9) {
                            var2 = Integer.reverse(var1 ^ -583119134 ^ 1924074683) + 1689126182 - 1689126182;
                        }

                        var3 -= 2;
                        continue;
                    }

                    if (var3 == -915039372) {
                        int var77 = Integer.rotateRight(283220807 ^ var1, 5) - 263154900;
                        id_0847.id_0850(class_2561.method_30163("Config ".concat("not found.")));
                        var2 = Integer.reverse(var1 ^ 1097268520 ^ 1924074683);
                        var77 = (Integer.rotateRight(1487173178 ^ var1, 14) + -1069027263) * 1487173179;
                        continue;
                    }

                    int var75 = (Integer.rotateLeft(-1700116011 ^ var1, 6) - -1090744314) * -1700116011;
                    var75 = (int)(6348078659065408335L ^ var1 ^ 3648059846629596640L);
                    break;
                case 5:
                    if (var3 == 1775711365) {
                        int var72 = (Integer.rotateRight(-1219922477 ^ var1, 9) + 910353352) * -1219922477;
                        var2 = Integer.reverse(Integer.reverse(Integer.reverse(var1 ^ 2131607466 ^ 1924074683)));
                        var72 = (Integer.rotateLeft(-2026620171 ^ var1, 3) - 1672528614) * -2026620171;
                        var72 = (int)(5009855222878890831L ^ var1 ^ -3107339594426145060L);

                        try {
                            var3 += 3;
                            if ((3767806151005357755L ^ var1 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var2 = Integer.reverse(var1 ^ -583119134 ^ 1924074683) ^ -1576782485 ^ -1576782485;
                        } catch (NoSuchElementException var4) {
                            var2 = Integer.reverse(var1 ^ -583119134 ^ 1924074683);
                        }

                        var3 += 4;
                        continue;
                    }

                    if (var3 == -107643779) {
                        int var69 = (Integer.rotateLeft(-144771367 ^ var1, 17) + -119700606) * -144771367;
                        var69 = (int)(3885578315457948495L ^ var1 ^ 5528312691056821769L);
                        if (!Cls_067.id_0873().id_1375(var0)) {
                            try {
                                var3 += 4;
                                var2 = (int)(Integer.reverse(var1 ^ -915039372 ^ 1924074683) ^ 8849194690698870073L ^ 8849194690698870073L);
                            } catch (ArithmeticException var12) {
                                var2 = (int)(Integer.reverse(var1 ^ -915039372 ^ 1924074683) ^ -4602933782074619244L ^ -4602933782074619244L);
                            }
                        } else {
                            var2 = Integer.reverse(var1 ^ -1983299056 ^ 1924074683) ^ 338247951 ^ 338247951;
                            var69 = Integer.rotateRight(166774402 ^ var1, 4) + 948283641;
                            var2 = Integer.reverse(var1 ^ 629424277 ^ 1924074683) ^ 994263296 ^ 994263296;
                            var3++;
                        }
                        continue;
                    }

                    if (var3 == 629424277) {
                        int var66 = Integer.rotateLeft(-1006101783 ^ var1, 11) + -1051139726;
                        var66 = (int)(484898733190081359L ^ var1 ^ -7721277412667187036L);
                        Cls_067.id_0873().id_0874(var0);
                        id_0847.id_0848(class_2561.method_30163("Loaded config: " + var0));
                        var2 = Integer.reverse(var1 ^ 395095892 ^ 1924074683) + 1724913747 - 1724913747;
                        var66 = (Integer.rotateRight(-1565888173 ^ var1, 7) + -1224648632) * -1565888173;
                        var2 = Integer.reverse(var1 ^ 1097268520 ^ 1924074683) + 1672615494 - 1672615494;
                        continue;
                    }

                    if (var3 == -878948715) {
                        int var64 = Integer.rotateRight(2041357702 ^ var1, 18) - -1069176203;
                        var2 = (int)(Integer.reverse(var1 ^ -359365949 ^ 1924074683) ^ -7483425011592845463L ^ -7483425011592845463L);
                        var64 = (Integer.rotateRight(-646851878 ^ var1, 14) + 1495672737) * -646851877;
                        var2 = Integer.reverse(Integer.reverse(Integer.reverse(var1 ^ -583119134 ^ 1924074683)));
                        var3 += 2;
                        continue;
                    }
                    break;
                case 6:
                    if (var3 == 2021643486) {
                        int var59 = Integer.rotateLeft(-1959184384 ^ var1, 4) + -531929285;
                        var2 = (int)(Integer.reverse(var1 ^ -902350008 ^ 1924074683) ^ 8689337517383238009L ^ 8689337517383238009L);
                        var59 = Integer.rotateLeft(-1404452827 ^ var1, 8) - -515120202;
                        var59 = (int)(7997106613352983375L ^ var1 ^ 2396059150220619815L);
                        var59 = (int)(-5307132136541188772L ^ var1 ^ 8327629041664180579L);
                        var2 = Integer.reverse(Integer.reverse(Integer.reverse(var1 ^ -640552907 ^ 1924074683)));
                        var59 = (int)(-4199142388792626625L ^ var1 ^ -5688774454648756574L);
                        var2 = (int)(Integer.reverse(var1 ^ -583119134 ^ 1924074683) ^ 664200213344285824L ^ 664200213344285824L);
                        continue;
                    }

                    if (var3 == -358810714) {
                        int var57 = (Integer.rotateLeft(1876390836 ^ var1, 16) - -1888181753) * 1876390837;
                        var2 = Integer.reverse(Integer.reverse(Integer.reverse(var1 ^ 328856144 ^ 1924074683)));
                        var57 = Integer.rotateRight(-1421216925 ^ var1, 8) + -1034807240;

                        try {
                            var2 = Integer.reverse(var1 ^ -583119134 ^ 1924074683) + -1611327617 - -1611327617;
                        } catch (UnsupportedOperationException var8) {
                            var2 = (int)(Integer.reverse(var1 ^ -583119134 ^ 1924074683) ^ 7380165988368652872L ^ 7380165988368652872L);
                        }

                        var3 -= 2;
                        continue;
                    }

                    int var56 = (Integer.rotateRight(-185753550 ^ var1, 17) + -1390148279) * -185753549;
                    break;
                case 7:
                    if (var3 == -1879014281) {
                        int var53 = Integer.rotateLeft(-1484080987 ^ var1, 7) - 1311374134;
                        var53 = (int)(7293604439285623631L ^ var1 ^ -3440605966851545183L);
                        var2 = Integer.reverse(var1 ^ -513658225 ^ 1924074683) + -1340934873 - -1340934873;
                        var53 = Integer.rotateRight(228963203 ^ var1, 4) + -1418830824;

                        try {
                            var3--;
                            if ((8708833862015200491L ^ var1 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var2 = Integer.reverse(var1 ^ -583119134 ^ 1924074683) + 2102077767 - 2102077767;
                        } catch (NoSuchElementException var11) {
                            var2 = Integer.reverse(var1 ^ -583119134 ^ 1924074683) + 283610880 - 283610880;
                        }

                        var3 += 5;
                        continue;
                    }

                    if (var3 == -361972065) {
                        int var50 = (Integer.rotateLeft(-462363248 ^ var1, 15) + -1375114325) * -462363247;
                        var2 = Integer.reverse(var1 ^ -1694494777 ^ 1924074683) + 1575311822 - 1575311822;
                        var50 = (Integer.rotateRight(1483522266 ^ var1, 14) + -1182205535) * 1483522267;
                        var2 = Integer.reverse(Integer.reverse(Integer.reverse(var1 ^ -583119134 ^ 1924074683)));
                        var50 = Integer.rotateRight(237850507 ^ var1, 4) + -1143324400;
                        var3 -= 2;
                        continue;
                    }

                    int var10000 = (Integer.rotateRight(2116422303 ^ var1, 18) - 1257826428) * 2116422303;
                    if (var3 == -79618993) {
                        var10000 = Integer.rotateRight(-467851646 ^ var1, 15) + -1545254663;
                        var2 = Integer.reverse(var1 ^ -1547179316 ^ 1924074683) + -1043841093 - -1043841093;
                        var10000 = Integer.rotateRight(-1348175770 ^ var1, 8) - 1229468565;
                        var10000 = (int)(4306513872758050693L ^ var1 ^ 7091199783589501526L);
                        var2 = Integer.reverse(var1 ^ -583119134 ^ 1924074683) ^ -2135182519 ^ -2135182519;
                        var3 -= 3;
                        continue;
                    }
            }

            int var100 = (Integer.rotateRight(195646354 ^ var1, 4) + 1843314153) * 195646355;
            var2 = (int)(Integer.reverse(var1 ^ -583119134 ^ 1924074683) ^ -7610770466225947659L ^ -7610770466225947659L);
        }
    }

    private static void deobf_lambda_createHandler_3(String var0) {
        int var3 = 0;
        int var1 = 1695683211;
        var1 = Integer.rotateLeft(var1 * -36096053, 17) ^ 778111287;
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 21);
        int var2 = Integer.reverse(Integer.reverse(Integer.reverse(var1 ^ -1238050777 ^ 1448198707)));

        while (true) {
            var3 = Integer.reverse(var2) ^ var1 ^ 1448198707;
            if (var3 > -133944127) {
                if (var3 > 1292743083) {
                    if (var3 > 1703364519) {
                        if (var3 == 2056921755) {
                            int var39 = (Integer.rotateLeft(1338724624 ^ var1, 12) + -1375965141) * 1338724625;
                            var2 = Integer.reverse(Integer.reverse(Integer.reverse(var1 ^ -143202409 ^ 1448198707)));
                            var39 = Integer.rotateRight(123811851 ^ var1, 3) + -383555440;
                            var2 = Integer.reverse(Integer.reverse(Integer.reverse(var1 ^ -1238050777 ^ 1448198707)));
                            var3 -= 2;
                            continue;
                        }

                        if (var3 == 2087824051) {
                            int var35 = Integer.rotateRight(-651230457 ^ var1, 14) - 1359936788;
                            var2 = Integer.reverse(var1 ^ 947000238 ^ 1448198707) + -1406175228 - -1406175228;
                            var35 = (Integer.rotateLeft(-1245449191 ^ var1, 9) + 119025218) * -1245449191;
                            var35 = (int)(8606759474215316303L ^ var1 ^ 5276111111924040499L);
                            var2 = Integer.reverse(var1 ^ -847823115 ^ 1448198707);
                            var35 = (Integer.rotateRight(1998427314 ^ var1, 17) + 1894949065) * 1998427315;
                            var2 = Integer.reverse(var1 ^ -1238050777 ^ 1448198707) + 1340268671 - 1340268671;
                            var3++;
                            continue;
                        }

                        int var10000 = (Integer.rotateRight(-1937874729 ^ var1, 4) - 128670020) * -1937874729;
                    } else {
                        if (var3 == 1575088582) {
                            int var42 = (Integer.rotateRight(597307103 ^ var1, 7) - 1409895484) * 597307103;
                            var2 = Integer.reverse(Integer.reverse(Integer.reverse(var1 ^ -1980381030 ^ 1448198707)));
                            var42 = (Integer.rotateLeft(-290252548 ^ var1, 16) - -334649921) * -290252547;

                            try {
                                var3 -= 2;
                                var2 = (int)(Integer.reverse(var1 ^ -1238050777 ^ 1448198707) ^ 8815415614310007159L ^ 8815415614310007159L);
                            } catch (ArithmeticException var5) {
                                var2 = Integer.reverse(var1 ^ -1238050777 ^ 1448198707);
                            }
                            continue;
                        }

                        if (var3 == 1703364519) {
                            int var41 = (Integer.rotateRight(1748436754 ^ var1, 16) + -1559790999) * 1748436755;
                            id_0847.id_0848(class_2561.method_30163("Opening conf".concat("igs folder...")));
                            var2 = Integer.reverse(var1 ^ 648022991 ^ 1448198707) + 736820622 - 736820622;
                            var3 += 3;
                            continue;
                        }
                    }
                } else {
                    if (var3 == 34390393) {
                        int var49 = Integer.rotateRight(342676834 ^ var1, 5) + 2106291737;

                        try {
                            var3 -= 3;
                            if ((4536857522547077987L ^ var1 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var2 = (int)(Integer.reverse(var1 ^ -1238050777 ^ 1448198707) ^ -714170884236727760L ^ -714170884236727760L);
                        } catch (IllegalStateException var7) {
                            var2 = Integer.reverse(var1 ^ -1238050777 ^ 1448198707);
                        }

                        var3 -= 4;
                        continue;
                    }

                    if (var3 == 648022991) {
                        int var47 = Integer.rotateLeft(219178565 ^ var1, 4) - -1722154602;
                        var47 = (int)(-3485002743241446577L ^ var1 ^ 7890450695612543636L);
                        return;
                    }

                    int var44 = Integer.rotateRight(819866219 ^ var1, 9) + -280706512;
                    if (var3 == 1292743083) {
                        var44 = Integer.rotateRight(1942499138 ^ var1, 17) + 161175609;
                        var2 = Integer.reverse(var1 ^ -1644610811 ^ 1448198707) ^ -1723440338 ^ -1723440338;
                        var44 = Integer.rotateLeft(-182178332 ^ var1, 17) - -1279316521;

                        try {
                            var3--;
                            var2 = Integer.reverse(var1 ^ -1238050777 ^ 1448198707) ^ 2043035147 ^ 2043035147;
                        } catch (UnsupportedOperationException var6) {
                            var2 = Integer.reverse(Integer.reverse(Integer.reverse(var1 ^ -1238050777 ^ 1448198707)));
                        }
                        continue;
                    }
                }
            } else if (var3 > -1238050777) {
                if (var3 > -976916731) {
                    if (var3 == -290093312) {
                        int var53 = (Integer.rotateRight(-1729990722 ^ var1, 6) - -2016860355) * -1729990721;
                        id_0847.id_0850(class_2561.method_30163("Failed to open co".concat("nfigs folder.")));
                        var53 = (int)(-3400295274608482996L ^ var1 ^ -8098035386221196210L);
                        var2 = (int)(Integer.reverse(var1 ^ -1627363945 ^ 1448198707) ^ 1819181296469038567L ^ 1819181296469038567L);
                        var53 = (int)(7927572768534390663L ^ var1 ^ 4011673354269979097L);
                        var2 = Integer.reverse(var1 ^ 648022991 ^ 1448198707) + -1265223174 - -1265223174;
                        continue;
                    }

                    if (var3 == -133944127) {
                        int var51 = (Integer.rotateRight(-1943871589 ^ var1, 4) + -57232640) * -1943871589;
                        var2 = Integer.reverse(var1 ^ -342469253 ^ 1448198707) ^ -1241701937 ^ -1241701937;
                        var51 = (Integer.rotateLeft(-1083720100 ^ var1, 10) - 837659743) * -1083720099;
                        var2 = Integer.reverse(var1 ^ -1238050777 ^ 1448198707) + 1337075137 - 1337075137;
                        var3 += 3;
                        continue;
                    }

                    int var50 = (Integer.rotateLeft(1877049904 ^ var1, 16) + -1867750645) * 1877049905;
                } else {
                    if (var3 == -1042020404) {
                        int var59 = Integer.rotateLeft(1719677836 ^ var1, 15) - 1843649839;
                        var2 = (int)(Integer.reverse(var1 ^ -801036815 ^ 1448198707) ^ -2262134967964114478L ^ -2262134967964114478L);
                        var59 = (Integer.rotateRight(-1513998405 ^ var1, 7) + 383934176) * -1513998405;
                        var2 = Integer.reverse(Integer.reverse(Integer.reverse(var1 ^ -1238050777 ^ 1448198707)));
                        var3 += 5;
                        continue;
                    }

                    if (var3 == -976916731) {
                        int var56 = Integer.rotateRight(-689023094 ^ var1, 13) + 188365041;
                        var2 = Integer.reverse(var1 ^ 1637429689 ^ 1448198707) + -1343994317 - -1343994317;
                        var56 = (Integer.rotateRight(-702775114 ^ var1, 13) - -237947579) * -702775113;
                        var56 = (int)(2332572490364006829L ^ var1 ^ 1284745589761633644L);
                        var2 = Integer.reverse(var1 ^ -1238050777 ^ 1448198707) ^ -1679024526 ^ -1679024526;
                        var3 -= 4;
                        continue;
                    }
                }
            } else {
                if (var3 == -1755599902) {
                    int var67 = Integer.rotateRight(1394087402 ^ var1, 13) + 340280977;
                    var2 = (int)(Integer.reverse(var1 ^ -2023013047 ^ 1448198707) ^ 4187812415234480276L ^ 4187812415234480276L);
                    var67 = (Integer.rotateRight(1512803294 ^ var1, 14) - -274493667) * 1512803295;
                    var2 = Integer.reverse(var1 ^ -1238050777 ^ 1448198707) ^ 1516189631 ^ 1516189631;
                    var67 = (Integer.rotateRight(717520087 ^ var1, 8) - 841530692) * 717520087;
                    var3 += 4;
                    continue;
                }

                if (var3 == -1416821731) {
                    int var65 = (Integer.rotateRight(-746647009 ^ var1, 13) - -1597976324) * -746647009;
                    var2 = (int)(Integer.reverse(var1 ^ -1623996076 ^ 1448198707) ^ -8382138736417467097L ^ -8382138736417467097L);
                    var65 = Integer.rotateLeft(-1784320148 ^ var1, 5) - 593894735;

                    try {
                        var3 += 4;
                        if ((3439447118207573013L ^ var1 | 1L) == 0L) {
                            throw new IllegalArgumentException();
                        }

                        var2 = Integer.reverse(Integer.reverse(Integer.reverse(var1 ^ -1238050777 ^ 1448198707)));
                    } catch (IllegalArgumentException var4) {
                        var2 = (int)(Integer.reverse(var1 ^ -1238050777 ^ 1448198707) ^ 8233927817865813429L ^ 8233927817865813429L);
                    }

                    var3 -= 2;
                    continue;
                }

                int var61 = (Integer.rotateLeft(-1082477488 ^ var1, 10) + 876180715) * -1082477487;
                if (var3 == -1238050777) {
                    var61 = Integer.rotateLeft(414278441 ^ var1, 6) + 30974258;
                    var61 = (int)(-2737118662059824305L ^ var1 ^ 7446846132316543446L);
                    if (Cls_470.id_3152(Cls_096.id_0220)) {
                        var2 = Integer.reverse(var1 ^ 1703364519 ^ 1448198707);
                        var3--;
                    } else {
                        var2 = Integer.reverse(var1 ^ -290093312 ^ 1448198707);
                        var3 -= 4;
                    }
                    continue;
                }
            }

            int var62 = Integer.rotateLeft(-1207581280 ^ var1, 10) + 1292930459;
            var2 = Integer.reverse(Integer.reverse(Integer.reverse(var1 ^ -1238050777 ^ 1448198707)));
        }
    }

    public static List allNames() {
        int var0 = Cls_450.Cls_627(367717816);
        int var1 = var0 ^ 1590879894;
        if ((var1 ^ var0) != 1590879894) {
            int var10000 = Integer.rotateRight(1261964078 ^ var0, 12) - 539425229;
        }

        return Arrays.stream(values()).map(Cls_163::deobf_lambda_allNames_5).collect(Collectors.toList());
    }

    private static CallSite mbxmltgpj(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateLeft(var4 ^ t3d4wk5a8 ^ var1.hashCode() ^ var5 + p0zz00hsq ^ var8 * 1445849275 ^ t3d4wk5a8, 11) ^ p0zz00hsq
                );
            }

            String[] var9 = smcfxmgk(new String(var7));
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
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }

    private static CallSite swusbjze(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 1951434722;
            var15 = Integer.rotateLeft(var15 * -58475721, 16) ^ 896319410;
            var15 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var15;
            var15 = Integer.rotateRight((var3 != null ? System.identityHashCode(var3) : 0) ^ var15, 13);
            int var16 = var15 ^ 194758808;
            if ((var16 ^ var15) != 194758808) {
                int var10000 = (2144030586 ^ var15) + -295853197;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateLeft(var4 ^ id_3150 ^ var1.hashCode() ^ var5 + id_3151 ^ var8 * -1823262583 ^ id_3150, 9) ^ id_3151);
            }

            String[] var9 = ms0aa5h7q0qzbd(new String(var7));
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

    private static int xtqtn44ba1(int var0, int var1) {
        int var2 = Cls_450.Cls_627(1781917196);
        var2 = Integer.rotateRight(var0 ^ var2, 15);
        var2 = var1 ^ var2;
        int var3 = var2 ^ -1109453171;
        if ((var3 ^ var2) != -1109453171) {
            int var10000 = Integer.rotateLeft(-672468863 ^ var2, 13) + 701546202;
            var10000 = (int)(1538083434962152271L ^ var2 ^ 4614081966700595041L);
        }

        return Integer.rotateLeft(var0, var1);
    }

    private static String[] smcfxmgk(String var0) {
        return var0.split("\u0004\u0013", -1);
    }

    private static String s7708ceiw(String var0, int var1, int var2, int var3) {
        int var6 = -533387178;
        var6 = Integer.rotateLeft(var6 * -148313367, 3) ^ -1645760179;
        var6 = var1 ^ var6;
        var6 = var2 ^ var6;
        int var7 = var6 ^ -1964443029;
        if ((var7 ^ var6) != -1964443029) {
            int var10000 = (1792922173 ^ var6) + -503037423;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ -77041496 ^ var2 - var5) + id_3149, 24) ^ id_2492 + var5 * 2130116715);
        }

        return new String(var4);
    }

    private static void qsl4fwgc(Cls_067 var0, String var1) {
        int var2 = -868804790;
        var2 = Integer.rotateLeft(var2 * 1262615301, 4) ^ 1128226765;
        var2 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 12);
        int var3 = var2 ^ 1993700260;
        if ((var3 ^ var2) != 1993700260) {
            int var10000 = (-1159568146 ^ var2) + -225892125;
        }

        var0.id_1240(var1);
    }

    private static String i5zkgpza0yo2u(String var0, int var1, int var2, int var3) {
        int var4 = -689518535;
        var4 = Integer.rotateLeft(var4 * -1471484227, 7) ^ -1206390938;
        int var5 = var4 ^ -640787641;
        if ((var5 ^ var4) != -640787641) {
            int var10000 = (254317438 ^ var4) + 564108465;
        }

        return s7708ceiw(var0, var1, var2, var3);
    }

    private static String[] ms0aa5h7q0qzbd(String var0) {
        int var5 = 716867714;
        var5 = Integer.rotateLeft(var5 * -728968805, 14) ^ -2008721755;
        var5 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var5;
        int var6 = var5 ^ 1776883078;
        if ((var6 ^ var5) != 1776883078) {
            int var10000 = (1129553156 ^ var5) + 822534810;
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

    private static Enum cmnxpb5q7hhe(Class var0, String var1) {
        int var2 = Cls_450.Cls_627(648792055);
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        int var3 = var2 ^ -1428061463;
        if ((var3 ^ var2) != -1428061463) {
            int var10000 = (Integer.rotateRight(-1941289698 ^ var2, 4) - 22805981) * -1941289697;
        }

        return Enum.valueOf(var0, var1);
    }

    private static boolean deobf_lambda_from_4(String var0, Cls_163 var1) {
        int var2 = 1463166687;
        var2 = Integer.rotateLeft(var2 * -1431255499, 10) ^ 1381216397;
        int var3 = var2 ^ -1157879046;
        if ((var3 ^ var2) != -1157879046) {
            int var10000 = (-305525723 ^ var2) - 1216671403;
        }

        return var1.id_3148.contains(var0);
    }

    private static String deobf_lambda_allNames_5(Cls_163 var0) {
        int var1 = 1930926200;
        var1 = Integer.rotateLeft(var1 * -289910717, 3) ^ 1137856873;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 1620698001;
        if ((var2 ^ var1) != 1620698001) {
            int var10000 = (328104937 ^ var1) + -707110641;
        }

        return (String)var0.id_3148.getFirst();
    }

    public Consumer<String> createHandler() {
        int var1 = -350223771;
        var1 = Integer.rotateLeft(var1 * 911108869, 12) ^ -1753460453;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -423970002;
        if ((var2 ^ var1) != -423970002) {
            int var10000 = (228243787 ^ var1) + 371534389;
        }
        return switch (this.ordinal()) {
            case 0 -> this::saveConfig;
            case 1 -> Cls_163::deobf_lambda_createHandler_0;
            case 2 -> Cls_163::deobf_lambda_createHandler_1;
            case 3 -> Cls_163::deobf_lambda_createHandler_2;
            case 4 -> Cls_163::deobf_lambda_createHandler_3;
            default -> throw new MatchException(null, null);
        };
    }

    private static String owe27chaxo2t66(String var0, Object[] var1) {
        int var2 = -44260070;
        var2 = Integer.rotateLeft(var2 * 976646345, 8) ^ 1785774960;
        var2 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 8);
        int var3 = var2 ^ 1078318206;
        if ((var3 ^ var2) != 1078318206) {
            int var10000 = (-1122406044 ^ var2) + 1126130052;
        }

        return Cls_681.id_3153(var0, var1);
    }
}
