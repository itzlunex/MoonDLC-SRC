package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.Comparator;
import java.util.NoSuchElementException;
import java.util.PriorityQueue;
import java.util.function.Predicate;

public class Cls_389 {
    private int id_6718 = 0;
    private final PriorityQueue<Cls_007> id_1028 = new PriorityQueue<>(Comparator.comparingInt(Cls_389::id_6719).reversed());
    private static final int id_5715 = -762735023;
    private static final int id_6720 = 1236750197;
    private static final int ip4ipg3crj5u5 = -1045929353;
    private static final int j8pooei = 635764117;



    private static boolean id_3449(Cls_005 var0) {
        int var1 = 1764380520;
        var1 = Integer.rotateLeft(var1 * 1897558593, 24) ^ -1185160147;
        int var2 = var1 ^ -761860861;
        if ((var2 ^ var1) != -761860861) {
            int var10000 = (-1145265557 ^ var1) - -1031594574;
        }

        return var0.id_0100();
    }

    private static boolean id_6721(Object var0, Cls_007 var1) {
        int var2 = 129834775;
        var2 = Integer.rotateLeft(var2 * -1442019671, 16) ^ 929076207;
        var2 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 22);
        int var3 = var2 ^ -299817143;
        if ((var3 ^ var2) != -299817143) {
            int var10000 = (-375637922 ^ var2) - 839747766;
        }

        return var1.id_0186 == var0;
    }

    private static boolean id_6722(Object var0) {
        boolean var2 = false;
        int var5 = 0;
        int var3 = -60699017;
        var3 = Integer.rotateLeft(var3 * -1436974949, 25) ^ -537344978;
        var3 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var3, 4);
        int var4 = (int)(Integer.rotateLeft(var3 ^ -1558729507, 25) ^ 2022261605664693169L ^ 2022261605664693169L);

        while (true) {
            var5 = Integer.rotateRight(var4, 25) ^ var3;
            if (var5 == 864193585) {
                int var10000 = (Integer.rotateRight(375649854 ^ var3, 5) - -1166511939) * 375649855;
                var2 = false;

                try {
                    var5 -= 2;
                    if ((-7404431795596903117L ^ var3 | 1L) == 0L) {
                        throw new ArithmeticException();
                    }

                    var4 = Integer.rotateLeft(var3 ^ -1754449505, 25);
                } catch (ArithmeticException var13) {
                    var4 = (int)(Integer.rotateLeft(var3 ^ -1754449505, 25) ^ -6857137622893572874L ^ -6857137622893572874L);
                }
            } else if (var5 != -1668570095) {
                if (var5 != -1558729507) {
                    if (var5 == -1754449505) {
                        return var2;
                    }

                    if (var5 != 1900734572) {
                        if (var5 != -1910787482) {
                            if (var5 != -1521916794) {
                                if (var5 != 553433415) {
                                    if (var5 != -846900574) {
                                        if (var5 != -1609828113) {
                                            if (var5 != -2038040568) {
                                                if (var5 != -629727243) {
                                                    if (var5 != 1310920447) {
                                                        if (var5 != -2102096831) {
                                                            if (var5 != 1035802548) {
                                                                if (var5 != 272946407) {
                                                                    if (var5 != 847268562) {
                                                                        if (var5 != 487594099) {
                                                                            if (var5 != -465111170) {
                                                                                if (var5 != 598043308) {
                                                                                    int var50 = Integer.rotateRight(-515806706 ^ var3, 15) - 1263105773;
                                                                                    var4 = Integer.rotateLeft(var3 ^ -1558729507, 25) ^ 461562648 ^ 461562648;
                                                                                } else {
                                                                                    int var51 = (Integer.rotateLeft(-1713336815 ^ var3, 6) + -1500589238)
                                                                                        * -1713336815;
                                                                                    var51 = (int)(6580357379560631119L ^ var3 ^ -4816455653013251211L);
                                                                                    if (var0 instanceof IModule) {
                                                                                        try {
                                                                                            var5 -= 5;
                                                                                            var4 = Integer.rotateLeft(var3 ^ -1521916794, 25);
                                                                                        } catch (ArithmeticException var12) {
                                                                                            var4 = Integer.reverse(
                                                                                                Integer.reverse(Integer.rotateLeft(var3 ^ -1521916794, 25))
                                                                                            );
                                                                                        }
                                                                                    } else {
                                                                                        var51 = (int)(9069732852509263662L ^ var3 ^ -5871726681190082963L);
                                                                                        var4 = Integer.reverse(
                                                                                            Integer.reverse(Integer.rotateLeft(var3 ^ 522432425, 25))
                                                                                        );
                                                                                        var51 = (int)(-7105112000154354519L ^ var3 ^ -2738392612263913702L);
                                                                                        var4 = Integer.rotateLeft(var3 ^ 864193585, 25)
                                                                                            ^ -187416285
                                                                                            ^ -187416285;
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                int var55 = Integer.rotateRight(924205762 ^ var3, 9) + -1341147975;
                                                                                var4 = Integer.rotateLeft(var3 ^ 661456399, 25) ^ -1009099204 ^ -1009099204;
                                                                                var55 = (Integer.rotateLeft(683310516 ^ var3, 8) - -218966009) * 683310517;
                                                                                var55 = (int)(-4964419055668267350L ^ var3 ^ 5991759886905695204L);
                                                                                var4 = Integer.rotateLeft(var3 ^ 2049181019, 25) ^ 1967820788 ^ 1967820788;
                                                                                var55 = (int)(529022883072453107L ^ var3 ^ 1329814919549395839L);
                                                                                var4 = Integer.rotateLeft(var3 ^ -1558729507, 25) ^ -1577567172 ^ -1577567172;
                                                                                var5 -= 3;
                                                                            }
                                                                        } else {
                                                                            int var59 = Integer.rotateLeft(917674885 ^ var3, 9) - -1543605162;
                                                                            var59 = (int)(-864632063396615345L ^ var3 ^ -7637960819560921647L);
                                                                            var4 = Integer.rotateLeft(var3 ^ -1983983609, 25);
                                                                            var59 = Integer.rotateLeft(1006948993 ^ var3, 10) + 1223892186;
                                                                            var59 = (int)(-92749594750555313L ^ var3 ^ 290626324424839357L);
                                                                            var4 = (int)(
                                                                                Integer.rotateLeft(var3 ^ -1558729507, 25)
                                                                                    ^ 3795882975133573101L
                                                                                    ^ 3795882975133573101L
                                                                            );
                                                                        }
                                                                    } else {
                                                                        int var63 = (Integer.rotateRight(1727113566 ^ var3, 15) - 2074157469) * 1727113567;
                                                                        var4 = Integer.rotateLeft(var3 ^ -1610277829, 25) + -1091207345 - -1091207345;
                                                                        var63 = Integer.rotateLeft(682867393 ^ var3, 8) + -232702822;
                                                                        var63 = (int)(-1584962520625124529L ^ var3 ^ -3132109392376727085L);
                                                                        var63 = (int)(-6307489752415650130L ^ var3 ^ 7749279893790850367L);
                                                                        var4 = Integer.rotateLeft(var3 ^ 1768607937, 25) ^ -1798650052 ^ -1798650052;
                                                                        var63 = (int)(-3640748369016476618L ^ var3 ^ 1169656976264279843L);
                                                                        var4 = Integer.rotateLeft(var3 ^ -1558729507, 25);
                                                                        var5 -= 2;
                                                                    }
                                                                } else {
                                                                    int var68 = (Integer.rotateRight(2072596990 ^ var3, 18) - -100758275) * 2072596991;
                                                                    var4 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var3 ^ 915067936, 25)));
                                                                    var68 = Integer.rotateRight(446010190 ^ var3, 6) - 1014658477;
                                                                    var4 = Integer.rotateLeft(var3 ^ -1558729507, 25) ^ -1675905459 ^ -1675905459;
                                                                }
                                                            } else {
                                                                int var70 = Integer.rotateRight(1947314055 ^ var3, 17) - 310438036;
                                                                var4 = Integer.rotateLeft(var3 ^ -1558729507, 25) ^ -290456906 ^ -290456906;
                                                                var5 += 2;
                                                            }
                                                        } else {
                                                            int var71 = (Integer.rotateLeft(68961585 ^ var3, 3) + -2083913686) * 68961585;
                                                            var71 = (int)(-4130105370811765937L ^ var3 ^ 3127894089668239500L);

                                                            try {
                                                                var5--;
                                                                var4 = (int)(
                                                                    Integer.rotateLeft(var3 ^ -1558729507, 25) ^ 139896110083453725L ^ 139896110083453725L
                                                                );
                                                            } catch (IllegalStateException var6) {
                                                                var4 = (int)(
                                                                    Integer.rotateLeft(var3 ^ -1558729507, 25) ^ 2371315348537191759L ^ 2371315348537191759L
                                                                );
                                                            }
                                                        }
                                                    } else {
                                                        int var73 = Integer.rotateRight(-246890486 ^ var3, 17) + 1009574001;
                                                        var4 = (int)(Integer.rotateLeft(var3 ^ -1732769005, 25) ^ 3682660388045817770L ^ 3682660388045817770L);
                                                        var73 = Integer.rotateLeft(950679877 ^ var3, 10) - -520450410;
                                                        var73 = (int)(-425423622466376881L ^ var3 ^ -3206418786228348448L);
                                                        var4 = (int)(Integer.rotateLeft(var3 ^ -992909084, 25) ^ 756833961086669026L ^ 756833961086669026L);
                                                        var73 = Integer.rotateRight(1611931627 ^ var3, 15) + -1496482640;
                                                        var4 = Integer.rotateLeft(var3 ^ -1558729507, 25);
                                                    }
                                                } else {
                                                    int var77 = (Integer.rotateLeft(-1161182863 ^ var3, 10) + -1563685910) * -1161182863;
                                                    var77 = (int)(8681655079563225935L ^ var3 ^ 2587462134383861031L);
                                                    var4 = Integer.rotateLeft(var3 ^ -785527733, 25) + -340636958 - -340636958;
                                                    var77 = (Integer.rotateLeft(1269863888 ^ var3, 12) + 784319339) * 1269863889;
                                                    var77 = (int)(3318267637606010723L ^ var3 ^ 5249806211999723976L);
                                                    var4 = (int)(Integer.rotateLeft(var3 ^ -1947429568, 25) ^ 8081423999328924061L ^ 8081423999328924061L);
                                                    var77 = (int)(9165452866945932497L ^ var3 ^ -8587225978348678219L);
                                                    var4 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var3 ^ -1558729507, 25)));
                                                    var5 -= 2;
                                                }
                                            } else {
                                                int var82 = Integer.rotateLeft(-1013697843 ^ var3, 11) - -1286617586;
                                                var82 = (int)(82926198427282255L ^ var3 ^ -4282779097169809508L);
                                                var4 = (int)(Integer.rotateLeft(var3 ^ -1864177593, 25) ^ 440060181557893110L ^ 440060181557893110L);
                                                var82 = Integer.rotateRight(-808555665 ^ var3, 12) - 777822636;
                                                var4 = Integer.rotateLeft(var3 ^ -1558729507, 25) + -1111787226 - -1111787226;
                                                var5 -= 5;
                                            }
                                        } else {
                                            int var85 = Integer.rotateRight(1634384839 ^ var3, 15) - -800433068;
                                            var4 = Integer.rotateLeft(var3 ^ -1399030759, 25);
                                            var85 = Integer.rotateLeft(224997793 ^ var3, 4) + -1541758534;
                                            var85 = (int)(-3469003594926855345L ^ var3 ^ -4447160483568930202L);

                                            try {
                                                var5++;
                                                var4 = Integer.rotateLeft(var3 ^ -1558729507, 25) ^ 1664273801 ^ 1664273801;
                                            } catch (IllegalStateException var11) {
                                                var4 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var3 ^ -1558729507, 25)));
                                            }
                                        }
                                    } else {
                                        int var88 = (Integer.rotateRight(1473430427 ^ var3, 13) + -1495052544) * 1473430427;
                                        var4 = Integer.rotateLeft(var3 ^ 103589249, 25) ^ 701948862 ^ 701948862;
                                        var88 = (Integer.rotateRight(745682711 ^ var3, 8) - 1714572036) * 745682711;

                                        try {
                                            var5 -= 3;
                                            var4 = Integer.rotateLeft(var3 ^ -1558729507, 25) + 1481645547 - 1481645547;
                                        } catch (IllegalArgumentException var7) {
                                            var4 = (int)(Integer.rotateLeft(var3 ^ -1558729507, 25) ^ 4411855029436074008L ^ 4411855029436074008L);
                                        }
                                    }
                                } else {
                                    int var90 = Integer.rotateRight(253022886 ^ var3, 4) - -672980651;
                                    Cls_005 var1 = (Cls_005)var0;
                                    var2 = id_3449(var1);

                                    try {
                                        var4 = Integer.rotateLeft(var3 ^ -1754449505, 25) ^ -1749176242 ^ -1749176242;
                                    } catch (ArithmeticException var14) {
                                        var4 = Integer.rotateLeft(var3 ^ -1754449505, 25);
                                    }
                                }
                            } else {
                                int var91 = (Integer.rotateLeft(-1808843052 ^ var3, 5) - -166315289) * -1808843051;
                                IModule var16 = (IModule)var0;
                                var2 = var16.id_0007();
                                var91 = (int)(-8834919358177052903L ^ var3 ^ -2144093891952597223L);
                                var4 = (int)(Integer.rotateLeft(var3 ^ -302001044, 25) ^ 7709549423522124162L ^ 7709549423522124162L);
                                var91 = (int)(-8931793220325139679L ^ var3 ^ 4014891163518805446L);
                                var4 = Integer.rotateLeft(var3 ^ -1754449505, 25) + 666593354 - 666593354;
                                var5++;
                            }
                        } else {
                            int var94 = (Integer.rotateRight(255310871 ^ var3, 4) - -602053116) * 255310871;

                            try {
                                var5 -= 2;
                                if ((-5412788442283531675L ^ var3 | 1L) == 0L) {
                                    throw new IllegalArgumentException();
                                }

                                var4 = Integer.rotateLeft(var3 ^ -1558729507, 25) ^ -735127093 ^ -735127093;
                            } catch (IllegalArgumentException var8) {
                                var4 = Integer.rotateLeft(var3 ^ -1558729507, 25) ^ 720410821 ^ 720410821;
                            }

                            var5 -= 3;
                        }
                    } else {
                        int var95 = Integer.rotateRight(1213281482 ^ var3, 12) + -969735247;

                        try {
                            var4 = Integer.rotateLeft(var3 ^ -1558729507, 25) ^ 479605104 ^ 479605104;
                        } catch (ArithmeticException var10) {
                            var4 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var3 ^ -1558729507, 25)));
                        }
                    }
                } else {
                    int var96 = Integer.rotateLeft(1292403328 ^ var3, 12) + 1483041979;
                    if (var0 instanceof Cls_005) {
                        try {
                            var4 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var3 ^ 553433415, 25)));
                        } catch (NoSuchElementException var15) {
                            var4 = Integer.rotateLeft(var3 ^ 553433415, 25);
                        }

                        var5 -= 2;
                    } else {
                        var4 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var3 ^ 598043308, 25)));
                        var96 = (Integer.rotateLeft(860778193 ^ var3, 9) + 987564682) * 860778193;
                        var96 = (int)(-1009720095924753585L ^ var3 ^ 8982573605249895976L);
                        var5 -= 3;
                    }
                }
            } else {
                int var99 = Integer.rotateRight(-228991222 ^ var3, 17) + 1564451185;

                try {
                    if ((-4300882740338477419L ^ var3 | 1L) == 0L) {
                        throw new NoSuchElementException();
                    }

                    var4 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var3 ^ -1558729507, 25)));
                } catch (NoSuchElementException var9) {
                    var4 = Integer.rotateLeft(var3 ^ -1558729507, 25);
                }

                var5 += 5;
            }
        }
    }

    private static Object id_6723(PriorityQueue var0) {
        int var1 = 1176848821;
        var1 = Integer.rotateLeft(var1 * 2146009933, 23) ^ -176001520;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 11);
        int var2 = var1 ^ 1823362275;
        if ((var2 ^ var1) != 1823362275) {
            int var10000 = (713753942 ^ var1) - -1482510689;
        }

        return var0.peek();
    }

    public Object id_4105() {
        Object var1 = null;
        int var4 = 0;
        int var2 = 1909424849;
        var2 = Integer.rotateLeft(var2 * 1489984325, 18) ^ -1309145225;
        var2 = System.identityHashCode(this) ^ var2;
        int var3 = (var2 ^ -1580223672 ^ -1821457604) + -1821457604 ^ 1239015393 ^ 1239015393;

        while (true) {
            var4 = var3 - -1821457604 ^ -1821457604 ^ var2;
            if (var4 > -14571716) {
                if (var4 > 906884635) {
                    if (var4 > 1401114367) {
                        if (var4 == 1517352897) {
                            int var60 = Integer.rotateRight(2061545391 ^ var2, 18) - -443357844;
                            var3 = (int)((var2 ^ 1228990729 ^ -1821457604) + -1821457604 ^ -7326622795834201156L ^ -7326622795834201156L);
                            var60 = (Integer.rotateLeft(1059458936 ^ var2, 10) + -1443266877) * 1059458937;
                            var3 = (var2 ^ -1580223672 ^ -1821457604) + -1821457604;
                            var4 -= 3;
                            continue;
                        }

                        if (var4 == 1687205862) {
                            int var59 = Integer.rotateRight(778970694 ^ var2, 8) - -1548467787;
                            var1 = null;

                            try {
                                if ((7531296370776712401L ^ var2 | 1L) == 0L) {
                                    throw new UnsupportedOperationException();
                                }

                                var3 = (var2 ^ -740849058 ^ -1821457604) + -1821457604;
                            } catch (UnsupportedOperationException var10) {
                                var3 = (var2 ^ -740849058 ^ -1821457604) + -1821457604;
                            }

                            var4 -= 2;
                            continue;
                        }

                        int var10000 = Integer.rotateLeft(-1381723412 ^ var2, 8) - 189491663;
                        if (var4 == 2074295779) {
                            var10000 = Integer.rotateLeft(-1192343092 ^ var2, 10) - 1765314287;
                            var3 = (var2 ^ 1233355449 ^ -1821457604) + -1821457604;
                            var10000 = (Integer.rotateLeft(1920493564 ^ var2, 17) - -520997185) * 1920493565;

                            try {
                                if ((4631024105611618923L ^ var2 | 1L) == 0L) {
                                    throw new IllegalArgumentException();
                                }

                                var3 = (var2 ^ -1580223672 ^ -1821457604) + -1821457604 ^ -64208917 ^ -64208917;
                            } catch (IllegalArgumentException var5) {
                                var3 = (var2 ^ -1580223672 ^ -1821457604) + -1821457604 + -1006736096 - -1006736096;
                            }

                            var4 += 5;
                            continue;
                        }
                    } else {
                        if (var4 == 1177938046) {
                            int var69 = Integer.rotateRight(-1356724754 ^ var2, 8) - 964450061;
                            var3 = (var2 ^ -38223238 ^ -1821457604) + -1821457604 ^ -675403657 ^ -675403657;
                            var69 = (Integer.rotateLeft(-970689380 ^ var2, 11) - 46644767) * -970689379;
                            var3 = (var2 ^ -1004045466 ^ -1821457604) + -1821457604;
                            var69 = (Integer.rotateLeft(1402333720 ^ var2, 13) + 595916835) * 1402333721;
                            var3 = Integer.reverse(Integer.reverse((var2 ^ -1580223672 ^ -1821457604) + -1821457604));
                            var4 -= 2;
                            continue;
                        }

                        if (var4 == 1237952317) {
                            int var64 = (Integer.rotateRight(797302203 ^ var2, 8) + -980191008) * 797302203;
                            if (!id_6722(((Cls_007)this.id_1028.peek()).id_0186)) {
                                var64 = (int)(-5334836580257784927L ^ var2 ^ 5312762398395123260L);
                                var3 = (var2 ^ 402513118 ^ -1821457604) + -1821457604 + 371674145 - 371674145;
                                var64 = (int)(1700414421485164349L ^ var2 ^ -2981176701115071773L);
                                var3 = (var2 ^ -1847685321 ^ -1821457604) + -1821457604;
                                var4 += 2;
                            } else {
                                var64 = (int)(-5938291556382598918L ^ var2 ^ 2010222307713414908L);
                                var3 = (var2 ^ 1800611508 ^ -1821457604) + -1821457604;
                                var64 = (int)(248341913492629830L ^ var2 ^ 7944329473282517813L);
                                var3 = (var2 ^ -1787287170 ^ -1821457604) + -1821457604;
                                var4 -= 4;
                            }
                            continue;
                        }

                        if (var4 == 1401114367) {
                            int var62 = Integer.rotateRight(-1525605590 ^ var2, 7) + 24111441;
                            var3 = Integer.reverse(Integer.reverse((var2 ^ -2025122864 ^ -1821457604) + -1821457604));
                            var62 = Integer.rotateLeft(-1294731132 ^ var2, 9) - -1408714953;

                            try {
                                var4--;
                                if ((-3633285930899090253L ^ var2 | 1L) == 0L) {
                                    throw new ArithmeticException();
                                }

                                var3 = (var2 ^ -1580223672 ^ -1821457604) + -1821457604 + 817382688 - 817382688;
                            } catch (ArithmeticException var6) {
                                var3 = (int)((var2 ^ -1580223672 ^ -1821457604) + -1821457604 ^ -7494868458541222949L ^ -7494868458541222949L);
                            }

                            var4++;
                            continue;
                        }
                    }
                } else if (var4 > 303609817) {
                    if (var4 == 419792275) {
                        int var76 = Integer.rotateRight(1025834698 ^ var2, 10) + 1809349041;
                        var3 = (int)((var2 ^ 933722313 ^ -1821457604) + -1821457604 ^ 5041153504468553027L ^ 5041153504468553027L);
                        var76 = (Integer.rotateRight(184835126 ^ var2, 4) - 1508166085) * 184835127;
                        var3 = (int)((var2 ^ -1580223672 ^ -1821457604) + -1821457604 ^ -4711580518702137527L ^ -4711580518702137527L);
                        var76 = (Integer.rotateRight(1920472762 ^ var2, 17) + -521642047) * 1920472763;
                        var4++;
                        continue;
                    }

                    if (var4 == 692127600) {
                        int var75 = (Integer.rotateLeft(-1383275652 ^ var2, 8) - 141372223) * -1383275651;
                        if (id_6722(((Cls_007)this.id_1028.peek()).id_0186)) {
                            var3 = (int)((var2 ^ -1787287170 ^ -1821457604) + -1821457604 ^ -284061088485432143L ^ -284061088485432143L);
                            var4 -= 5;
                        } else {
                            try {
                                if ((-6624175912238023209L ^ var2 | 1L) == 0L) {
                                    throw new IllegalArgumentException();
                                }

                                var3 = Integer.reverse(Integer.reverse((var2 ^ -1847685321 ^ -1821457604) + -1821457604));
                            } catch (IllegalArgumentException var8) {
                                var3 = (int)((var2 ^ -1847685321 ^ -1821457604) + -1821457604 ^ -7405608018369737293L ^ -7405608018369737293L);
                            }

                            var4 -= 4;
                        }
                        continue;
                    }

                    if (var4 == 906884635) {
                        int var72 = Integer.rotateRight(1361674506 ^ var2, 13) + -664518799;
                        var3 = (int)((var2 ^ -761275007 ^ -1821457604) + -1821457604 ^ -3134715961499094397L ^ -3134715961499094397L);
                        var72 = (Integer.rotateLeft(749384689 ^ var2, 8) + 1829333354) * 749384689;
                        var72 = (int)(-1290248530562847921L ^ var2 ^ -4113894111143497247L);
                        var3 = (var2 ^ -1580223672 ^ -1821457604) + -1821457604;
                        var4 += 4;
                        continue;
                    }
                } else {
                    if (var4 == 7800621) {
                        int var80 = Integer.rotateLeft(-22100440 ^ var2, 18) + -611869165;
                        var3 = Integer.reverse(Integer.reverse((var2 ^ -1781069040 ^ -1821457604) + -1821457604));
                        var80 = Integer.rotateRight(-867682226 ^ var2, 12) - -1055100755;
                        var3 = (int)((var2 ^ -1168556105 ^ -1821457604) + -1821457604 ^ 4609441475867425100L ^ 4609441475867425100L);
                        var80 = Integer.rotateRight(-1675062873 ^ var2, 6) - -314097036;
                        var3 = (var2 ^ -1580223672 ^ -1821457604) + -1821457604;
                        var4--;
                        continue;
                    }

                    if (var4 == 303609817) {
                        int var79 = Integer.rotateRight(995719183 ^ var2, 10) - 875768076;
                        var3 = (var2 ^ -1580223672 ^ -1821457604) + -1821457604 ^ -1511883633 ^ -1511883633;
                        var4 += 2;
                        continue;
                    }
                }
            } else if (var4 > -1011398048) {
                if (var4 > -696174485) {
                    if (var4 == -582675354) {
                        int var90 = (Integer.rotateLeft(-809769188 ^ var2, 12) - 740203423) * -809769187;
                        var3 = (int)((var2 ^ -2020920971 ^ -1821457604) + -1821457604 ^ 2009197090319297171L ^ 2009197090319297171L);
                        var90 = (Integer.rotateLeft(-1270721955 ^ var2, 9) - -664430466) * -1270721955;
                        var90 = (int)(8570627580801379151L ^ var2 ^ 409971714550218800L);
                        var3 = Integer.reverse(Integer.reverse((var2 ^ -1580223672 ^ -1821457604) + -1821457604));
                        var4 += 2;
                        continue;
                    }

                    if (var4 == -206681356) {
                        int var87 = (Integer.rotateLeft(105161596 ^ var2, 3) - -961713345) * 105161597;
                        var3 = (var2 ^ 1547644141 ^ -1821457604) + -1821457604 + -882632932 - -882632932;
                        var87 = Integer.rotateRight(-1514265690 ^ var2, 7) - 375648341;
                        var3 = (var2 ^ -1580223672 ^ -1821457604) + -1821457604 + -140099340 - -140099340;
                        var87 = Integer.rotateRight(1186564230 ^ var2, 11) - -1797970059;
                        continue;
                    }

                    if (var4 == -14571716) {
                        int var83 = Integer.rotateLeft(-980800312 ^ var2, 11) + -266794125;
                        var3 = (var2 ^ 1240075131 ^ -1821457604) + -1821457604;
                        var83 = (Integer.rotateLeft(-1091150543 ^ var2, 10) + 607316010) * -1091150543;
                        var83 = (int)(8954549192652811087L ^ var2 ^ 1974972585061471576L);
                        var3 = (int)((var2 ^ -441551816 ^ -1821457604) + -1821457604 ^ -3144138424886989039L ^ -3144138424886989039L);
                        var83 = (Integer.rotateLeft(-1568518192 ^ var2, 7) + -1306179221) * -1568518191;
                        var3 = (var2 ^ -1580223672 ^ -1821457604) + -1821457604;
                        continue;
                    }
                } else {
                    if (var4 == -920135278) {
                        int var98 = (Integer.rotateRight(1613577654 ^ var2, 15) - -1445455803) * 1613577655;

                        try {
                            if ((-3540724315849769047L ^ var2 | 1L) == 0L) {
                                throw new IllegalArgumentException();
                            }

                            var3 = (var2 ^ -1580223672 ^ -1821457604) + -1821457604;
                        } catch (IllegalArgumentException var7) {
                            var3 = (var2 ^ -1580223672 ^ -1821457604) + -1821457604 ^ -1384303813 ^ -1384303813;
                        }
                        continue;
                    }

                    if (var4 == -740849058) {
                        return var1;
                    }

                    if (var4 == -696174485) {
                        int var93 = Integer.rotateLeft(-1670879287 ^ var2, 6) + -184405870;
                        var93 = (int)(6834997434965617487L ^ var2 ^ 7969263689091584100L);
                        var3 = (int)((var2 ^ 1449182964 ^ -1821457604) + -1821457604 ^ 6151259192608322588L ^ 6151259192608322588L);
                        var93 = Integer.rotateRight(-1485727961 ^ var2, 7) - 1260317940;
                        var3 = Integer.reverse(Integer.reverse((var2 ^ -1580223672 ^ -1821457604) + -1821457604));
                        var93 = (Integer.rotateLeft(-284573391 ^ var2, 16) + -158596054) * -284573391;
                        var93 = (int)(3295349650350205775L ^ var2 ^ 2551433337364936359L);
                        var4 += 3;
                        continue;
                    }
                }
            } else if (var4 > -1787287170) {
                if (var4 == -1608063319) {
                    int var104 = Integer.rotateRight(-1484169370 ^ var2, 7) - 1308634261;
                    var1 = ((Cls_007)this.id_1028.peek()).FallingStarsModule;

                    try {
                        if ((1801381276609030347L ^ var2 | 1L) == 0L) {
                            throw new NoSuchElementException();
                        }

                        var3 = Integer.reverse(Integer.reverse((var2 ^ -740849058 ^ -1821457604) + -1821457604));
                    } catch (NoSuchElementException var11) {
                        var3 = Integer.reverse(Integer.reverse((var2 ^ -740849058 ^ -1821457604) + -1821457604));
                    }

                    var4 -= 4;
                    continue;
                }

                if (var4 == -1580223672) {
                    int var103 = Integer.rotateRight(1361146831 ^ var2, 13) - -680876724;
                    if (!this.id_1028.isEmpty()) {
                        try {
                            var4 -= 5;
                            if ((2553126222611283403L ^ var2 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var3 = (var2 ^ -1011398048 ^ -1821457604) + -1821457604;
                        } catch (NoSuchElementException var14) {
                            var3 = (int)((var2 ^ -1011398048 ^ -1821457604) + -1821457604 ^ 3106276154672804329L ^ 3106276154672804329L);
                        }

                        var4 += 5;
                    } else {
                        try {
                            var4 -= 2;
                            var3 = Integer.reverse(Integer.reverse((var2 ^ -1787287170 ^ -1821457604) + -1821457604));
                        } catch (UnsupportedOperationException var13) {
                            var3 = Integer.reverse(Integer.reverse((var2 ^ -1787287170 ^ -1821457604) + -1821457604));
                        }

                        var4 += 3;
                    }
                    continue;
                }

                int var99 = Integer.rotateLeft(-856711899 ^ var2, 12) - -715020618;
                var99 = (int)(1035039668205579087L ^ var2 ^ -7259658450861706901L);
                if (var4 == -1011398048) {
                    var99 = Integer.rotateRight(-815579837 ^ var2, 12) + 560073304;
                    if (((Cls_007)id_6723(this.id_1028)).id_0184 > this.id_6718) {
                        var3 = Integer.reverse(Integer.reverse((var2 ^ 608393915 ^ -1821457604) + -1821457604));
                        var99 = (Integer.rotateRight(-220967841 ^ var2, 17) - 1813175996) * -220967841;
                        var3 = Integer.reverse(Integer.reverse((var2 ^ 1237952317 ^ -1821457604) + -1821457604));
                    } else {
                        try {
                            var4 += 4;
                            if ((5779800474247957409L ^ var2 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var3 = (var2 ^ -1847685321 ^ -1821457604) + -1821457604;
                        } catch (ArithmeticException var9) {
                            var3 = (var2 ^ -1847685321 ^ -1821457604) + -1821457604 + -618983422 - -618983422;
                        }
                    }
                    continue;
                }
            } else {
                if (var4 == -1847685321) {
                    int var109 = (Integer.rotateLeft(-729713827 ^ var2, 13) - -1073047682) * -729713827;
                    var109 = (int)(1599865697701522255L ^ var2 ^ 5165772921053479350L);
                    this.id_1028.poll();
                    var109 = (int)(-7157277848427124912L ^ var2 ^ -8782098684272274295L);
                    var3 = (var2 ^ -1580223672 ^ -1821457604) + -1821457604 ^ 413991757 ^ 413991757;
                    var4--;
                    continue;
                }

                if (var4 == -1787287170) {
                    int var107 = (Integer.rotateLeft(1710175156 ^ var2, 15) - 1549066759) * 1710175157;
                    if (this.id_1028.isEmpty()) {
                        try {
                            var4 += 3;
                            if ((-6979496608225528637L ^ var2 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var3 = (int)((var2 ^ 1687205862 ^ -1821457604) + -1821457604 ^ -3126247384885047051L ^ -3126247384885047051L);
                        } catch (UnsupportedOperationException var12) {
                            var3 = (int)((var2 ^ 1687205862 ^ -1821457604) + -1821457604 ^ -5624348586035403309L ^ -5624348586035403309L);
                        }

                        var4 += 5;
                    } else {
                        var3 = (var2 ^ -1608063319 ^ -1821457604) + -1821457604 ^ -1729585210 ^ -1729585210;
                        var107 = Integer.rotateRight(-1690700082 ^ var2, 6) - -798850515;
                        var4--;
                    }
                    continue;
                }
            }

            int var105 = Integer.rotateLeft(-1258267699 ^ var2, 9) - -278348530;
            var105 = (int)(8625226648177142607L ^ var2 ^ 1625943613940253364L);
            var3 = (var2 ^ -1580223672 ^ -1821457604) + -1821457604;
        }
    }

    public void id_6724(Object var1) {
        int var2 = -324601470;
        var2 = Integer.rotateLeft(var2 * 1988754219, 6) ^ 782545397;
        var2 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 8);
        int var3 = var2 ^ 665128341;
        if ((var3 ^ var2) != 665128341) {
            int var10000 = (-888933353 ^ var2) - -1584468269;
        }

        this.id_1028.removeIf(o -> id_6721(var1, o));
    }

    private static CallSite id_6725(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -1575649721;
            var15 = Integer.rotateLeft(var15 * -628241123, 11) ^ -579572875;
            var15 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var15, 19);
            var15 = Integer.rotateRight((var2 != null ? System.identityHashCode(var2) : 0) ^ var15, 28);
            int var16 = var15 ^ -876673873;
            if ((var16 ^ var15) != -876673873) {
                int var10000 = (1772780264 ^ var15) - 1323829045;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.reverse((var4 ^ id_5715 ^ var1.hashCode() ^ var5 + id_6720 + var8 * -1973558479) + id_5715) ^ id_6720);
            }

            String[] var9 = id_6726(new String(var7));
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

    private static boolean id_6727(Cls_007 var0, Cls_007 var1) {
        int var2 = 841831648;
        var2 = Integer.rotateLeft(var2 * -1502760981, 14) ^ -679571104;
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ 1693046160;
        if ((var3 ^ var2) != 1693046160) {
            int var10000 = (1455718768 ^ var2) + 1007189621;
        }

        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return var1.id_0186 == var0.id_0186;
        }
    }

    public void id_6728(int var1) {
        this.id_6718 += var1;

        while (!this.id_1028.isEmpty() && ((Cls_007)this.id_1028.peek()).id_0184 <= this.id_6718) {
            Cls_007 var2 = (Cls_007)this.id_1028.poll();
            var2.id_0191();
        }
    }

    public void id_6729(Cls_007 var1) {
        int var2 = id_6730.id_6731(-1839099228);
        int var3 = var2 ^ -1372193672;
        if ((var3 ^ var2) != -1372193672) {
            int var10000 = (Integer.rotateLeft(1012166364 ^ var2, 10) - 1385630687) * 1012166365;
        }

        id_6732(this.id_1028, o -> id_6727(var1, o));
        var1.id_0184 = var1.id_0184 + this.id_6718;
        this.id_1028.add(var1);
    }

    private static int id_6719(Cls_007 var0) {
        int var1 = 210938054;
        var1 = Integer.rotateLeft(var1 * 356304675, 14) ^ 505072125;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -945429686;
        if ((var2 ^ var1) != -945429686) {
            int var10000 = (-885568628 ^ var1) + 1407985219;
        }

        return var0.id_0185;
    }

    private static String[] id_6726(String var0) {
        int var5 = 1428014527;
        var5 = Integer.rotateLeft(var5 * -316769465, 10) ^ -486856472;
        int var6 = var5 ^ -283827937;
        if ((var6 ^ var5) != -283827937) {
            int var10000 = (-1173822304 ^ var5) + -999951278;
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

    private static boolean id_6732(PriorityQueue<Cls_007> var0, Predicate<Cls_007> var1) {
        int var2 = id_6730.id_6731(1071684994);
        var2 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 12);
        int var3 = var2 ^ 85399621;
        if ((var3 ^ var2) != 85399621) {
            int var10000 = Integer.rotateRight(989300167 ^ var2, 10) - 676778580;
        }

        return var0.removeIf(var1);
    }

    private static CallSite o20blq817w45(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateLeft(var4 ^ ip4ipg3crj5u5 ^ var1.hashCode() ^ var5 + j8pooei ^ var8 * -666828007 ^ ip4ipg3crj5u5, 25) ^ j8pooei
                );
            }

            String[] var9 = fui9zyh48dml(new String(var7));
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

    private static String[] fui9zyh48dml(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }
}
