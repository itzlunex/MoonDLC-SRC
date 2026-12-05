package us.m0vy.moondlc.m0vyguard;

import com.google.gson.JsonObject;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.List;
import java.util.NoSuchElementException;

public class Cls_513 implements Cls_525, Comparable<Cls_513> {
    private final IModule id_0103;
    public final String id_4529;
    public final Cls_750 id_4532;
    public final String id_3836;
    private final List id_8494;
    private final Cls_323 id_8459 = new Cls_323(5345398504764319353L ^ 5345398504764319363L, Cls_086.id_1740);
    private final Cls_323 id_1623 = new Cls_323(7164313551819111912L ^ 7164313551819111698L, Cls_086.id_1740);
    private final Cls_715 id_1703;
    private static final int id_8495 = 627504670;
    private static final int id_8496 = 1708177310;
    private static final int fbhha29z = 1245279117;
    private static final int sbzycjyl = -1280298713;

    public String getName() {
        int var1 = -2011558658;
        var1 = Integer.rotateLeft(var1 * 1169729519, 8) ^ -1359564750;
        int var2 = var1 ^ 1427292428;
        if ((var2 ^ var1) != 1427292428) {
            int var10000 = (-586625550 ^ var1) - -544431950;
        }

        return this.id_4529;
    }

    public Cls_513(IModule var1) {
        this.id_0103 = var1;
        this.id_4529 = var1.getName();
        this.id_4532 = convertCategory(var1.id_2796());
        this.id_3836 = var1.id_0624();
        this.id_8494 = Cls_730.id_8497(var1.id_1382());
        this.id_1703 = new Cls_218(this);
    }



    public int compareTo(Cls_513 var1) {
        int var2 = -1126010291;
        var2 = Integer.rotateLeft(var2 * -1115994065, 21) ^ -1618452088;
        var2 = System.identityHashCode(this) ^ var2;
        int var3 = var2 ^ -938651040;
        if ((var3 ^ var2) != -938651040) {
            int var10000 = (1961828397 ^ var2) + -382309465;
        }

        return em38xyic237(var1).compareToIgnoreCase(this.id_4529);
    }

    public void load(JsonObject var1) {
        int var2 = id_4670.id_8498(1873535589);
        int var3 = var2 ^ 81723163;
        if ((var3 ^ var2) != 81723163) {
            int var10000 = (Integer.rotateRight(1802837374 ^ var2, 16) - 126628221) * 1802837375;
        }
    }

    public boolean isEnabled() {
        int var1 = -716031203;
        var1 = Integer.rotateLeft(var1 * -1965707513, 8) ^ -156888413;
        int var2 = var1 ^ 104696609;
        if ((var2 ^ var1) != 104696609) {
            int var10000 = (-747655108 ^ var1) + 510754003;
        }

        return this.id_0103.id_0007();
    }

    public JsonObject save() {
        int var1 = id_4670.id_8498(-1591022953);
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 121690627;
        if ((var2 ^ var1) != 121690627) {
            int var10000 = (Integer.rotateLeft(-1502990188 ^ var1, 7) - 725188903) * -1502990187;
        }

        return new JsonObject();
    }

    public IModule getSource() {
        int var1 = -1914077308;
        var1 = Integer.rotateLeft(var1 * 780610037, 24) ^ 1748412316;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -137405000;
        if ((var2 ^ var1) != -137405000) {
            int var10000 = (2049319484 ^ var1) - 935445354;
        }

        return this.id_0103;
    }

    public Cls_715 getInfo() {
        int var1 = -1219265829;
        var1 = Integer.rotateLeft(var1 * 1247663609, 6) ^ 176941240;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 17);
        int var2 = var1 ^ -1717364369;
        if ((var2 ^ var1) != -1717364369) {
            int var10000 = (787506100 ^ var1) + -1690554564;
        }

        return this.id_1703;
    }

    public Cls_750 getCategory() {
        int var1 = id_4670.id_8498(-830516217);
        int var2 = var1 ^ 1058225137;
        if ((var2 ^ var1) != 1058225137) {
            int var10000 = (Integer.rotateRight(-244551690 ^ var1, 17) - 1082076677) * -244551689;
        }

        return this.id_4532;
    }

    public void setToggled(boolean var1) {
        try {
            int var2 = -1995848615;
            var2 = Integer.rotateLeft(var2 * 1937511595, 15) ^ 2116217063;
            int var3 = var2 ^ 1109882413;
            if ((var3 ^ var2) != 1109882413) {
                int var10000 = (-886132108 ^ var2) - -382520102;
            }

            if ((311 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var4) {
            throw null;
        }

        if (Cls_834.id_0025()) {
            throw null;
        }

        this.id_0103.id_1384(var1, true);
    }

    public void onDisable() {
        int var3 = 0;
        int var1 = -1447161279;
        var1 = Integer.rotateLeft(var1 * 861073373, 24) ^ 1316423399;
        int var2 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var1 ^ -1712379120, 6)));

        while (true) {
            var3 = Integer.rotateRight(var2, 6) ^ var1;
            if (var3 == 1744906149) {
                int var65 = (Integer.rotateRight(2037391350 ^ var1, 18) - -1192133115) * 2037391351;
                Cls_834.id_0022();
                throw null;
            }

            if (var3 != -225892693) {
                if (var3 == -2072531083) {
                    int var61 = (Integer.rotateRight(-1743375333 ^ var1, 6) + 1863184000) * -1743375333;
                    this.id_0103.id_1384(false, true);
                    return;
                }

                if (var3 != 1602985260) {
                    if (var3 != 1321944133) {
                        if (var3 != -1712379120) {
                            if (var3 != 1396684317) {
                                if (var3 != 1461192106) {
                                    if (var3 != 1238927995) {
                                        if (var3 != -1875077243) {
                                            if (var3 != -2047623720) {
                                                if (var3 != -1474511560) {
                                                    if (var3 != 380990171) {
                                                        int var10000 = (Integer.rotateLeft(-433679376 ^ var1, 15) + -485914293) * -433679375;
                                                        var2 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var1 ^ -1712379120, 6)));
                                                    } else {
                                                        int var31 = Integer.rotateRight(101731106 ^ var1, 3) + -1068058535;

                                                        try {
                                                            var3 -= 4;
                                                            var2 = Integer.rotateLeft(var1 ^ -1712379120, 6) + 2063913597 - 2063913597;
                                                        } catch (NoSuchElementException var4) {
                                                            var2 = Integer.rotateLeft(var1 ^ -1712379120, 6) ^ 1569589157 ^ 1569589157;
                                                        }

                                                        var3 += 3;
                                                    }
                                                } else {
                                                    int var32 = Integer.rotateRight(135422826 ^ var1, 4) + -23615215;
                                                    var2 = (int)(Integer.rotateLeft(var1 ^ -618057307, 6) ^ 2543753733244637443L ^ 2543753733244637443L);
                                                    var32 = (Integer.rotateRight(2134015895 ^ var1, 18) - 1803227780) * 2134015895;
                                                    var2 = Integer.rotateLeft(var1 ^ 1928723584, 6) + -1241874323 - -1241874323;
                                                    var32 = Integer.rotateRight(-597293525 ^ var1, 14) + -1262985616;
                                                    var2 = Integer.rotateLeft(var1 ^ -1712379120, 6) ^ -1089474074 ^ -1089474074;
                                                    var3 += 2;
                                                }
                                            } else {
                                                int var35 = (Integer.rotateRight(-91522498 ^ var1, 18) - 1531014333) * -91522497;
                                                var2 = Integer.rotateLeft(var1 ^ -379433190, 6);
                                                var35 = (Integer.rotateRight(247711227 ^ var1, 4) + -837642080) * 247711227;
                                                var2 = Integer.rotateLeft(var1 ^ -1712379120, 6);
                                                var35 = Integer.rotateRight(-903242617 ^ var1, 12) - 2137494420;
                                                var3 -= 2;
                                            }
                                        } else {
                                            int var38 = Integer.rotateLeft(-1249646144 ^ var1, 9) + -11080325;
                                            var2 = Integer.rotateLeft(var1 ^ 709323842, 6);
                                            var38 = Integer.rotateRight(2097007887 ^ var1, 18) - 655979532;
                                            var2 = Integer.rotateLeft(var1 ^ -1814297622, 6) ^ 1566375139 ^ 1566375139;
                                            var38 = (Integer.rotateLeft(-1217787143 ^ var1, 9) + 976548706) * -1217787143;
                                            var38 = (int)(8491718259795880783L ^ var1 ^ -5406427204198775200L);
                                            var2 = Integer.rotateLeft(var1 ^ -1712379120, 6);
                                            var3++;
                                        }
                                    } else {
                                        int var42 = Integer.rotateLeft(-900554176 ^ var1, 12) + -2074131205;
                                        var2 = Integer.rotateLeft(var1 ^ 462418502, 6);
                                        var42 = Integer.rotateLeft(409014413 ^ var1, 6) - -132210610;
                                        var42 = (int)(-2678587689563526321L ^ var1 ^ -9218724288767977354L);
                                        var2 = Integer.rotateLeft(var1 ^ -1712379120, 6);
                                        var42 = (Integer.rotateLeft(-894727723 ^ var1, 12) - -1893511162) * -894727723;
                                        var42 = (int)(583541504775351119L ^ var1 ^ -5575312190225138205L);
                                        var3 += 4;
                                    }
                                } else {
                                    int var47 = Integer.rotateLeft(-2008656191 ^ var1, 4) + -2065555302;
                                    var47 = (int)(5401215615007779663L ^ var1 ^ 903115873747286072L);
                                    var2 = (int)(Integer.rotateLeft(var1 ^ 935283144, 6) ^ -4804301125902560890L ^ -4804301125902560890L);
                                    var47 = (Integer.rotateRight(-1964724006 ^ var1, 4) + -703657567) * -1964724005;
                                    var2 = Integer.rotateLeft(var1 ^ -1712379120, 6);
                                    var47 = (Integer.rotateRight(-471912002 ^ var1, 15) - -1671125699) * -471912001;
                                }
                            } else {
                                int var51 = (Integer.rotateLeft(-1286156459 ^ var1, 9) - -1142900090) * -1286156459;
                                var51 = (int)(8206791520948644687L ^ var1 ^ 4584808569122672153L);

                                try {
                                    var3 += 3;
                                    var2 = Integer.rotateLeft(var1 ^ -1712379120, 6);
                                } catch (UnsupportedOperationException var5) {
                                    var2 = Integer.rotateLeft(var1 ^ -1712379120, 6) + 833093304 - 833093304;
                                }

                                var3 -= 3;
                            }
                        } else {
                            int var53 = (Integer.rotateLeft(-508434347 ^ var1, 15) - 1491648902) * -508434347;
                            var53 = (int)(2522937629416418127L ^ var1 ^ 8187688271019109335L);
                            if (Cls_834.id_0021()) {
                                try {
                                    var3 -= 5;
                                    if ((5219910561130739257L ^ var1 | 1L) == 0L) {
                                        throw new ArithmeticException();
                                    }

                                    var2 = Integer.rotateLeft(var1 ^ -2072531083, 6) ^ -415381657 ^ -415381657;
                                } catch (ArithmeticException var7) {
                                    var2 = (int)(Integer.rotateLeft(var1 ^ -2072531083, 6) ^ -8884210448177218017L ^ -8884210448177218017L);
                                }

                                var3++;
                            } else {
                                try {
                                    var3 += 2;
                                    if ((2267142735984334479L ^ var1 | 1L) == 0L) {
                                        throw new IllegalStateException();
                                    }

                                    var2 = (int)(Integer.rotateLeft(var1 ^ 1744906149, 6) ^ -5805994222370224601L ^ -5805994222370224601L);
                                } catch (IllegalStateException var6) {
                                    var2 = Integer.rotateLeft(var1 ^ 1744906149, 6);
                                }

                                var3 -= 4;
                            }
                        }
                    } else {
                        int var55 = Integer.rotateLeft(1437203628 ^ var1, 13) - 1676883983;
                        var2 = Integer.rotateLeft(var1 ^ -1741689483, 6) + -2021307600 - -2021307600;
                        var55 = Integer.rotateLeft(179040296 ^ var1, 4) + 1328526355;
                        var55 = (int)(-8286423023941245294L ^ var1 ^ -7988345559247046704L);
                        var2 = Integer.rotateLeft(var1 ^ -1712379120, 6) + -2132288962 - -2132288962;
                    }
                } else {
                    int var58 = Integer.rotateLeft(1143482369 ^ var1, 11) + 1161459546;
                    var58 = (int)(-8747531733289342129L ^ var1 ^ -1078467962295770908L);
                    var2 = Integer.rotateLeft(var1 ^ 1975491519, 6) ^ 1322498534 ^ 1322498534;
                    var58 = Integer.rotateLeft(2056238060 ^ var1, 18) - -607885105;
                    var2 = Integer.rotateLeft(var1 ^ -1712379120, 6);
                    var3 += 4;
                }
            } else {
                int var62 = Integer.rotateLeft(539835012 ^ var1, 7) - -371739337;
                var2 = Integer.rotateLeft(var1 ^ -1313079015, 6);
                var62 = (Integer.rotateRight(-219742990 ^ var1, 17) + 1851146377) * -219742989;
                var2 = Integer.rotateLeft(var1 ^ -168306476, 6) + -1162109893 - -1162109893;
                var62 = (Integer.rotateRight(-1176057954 ^ var1, 10) - -2024813731) * -1176057953;
                var2 = Integer.rotateLeft(var1 ^ -1712379120, 6) + 914167844 - 914167844;
                var3 -= 2;
            }
        }
    }

    public void onEnable() {
        int var1 = -704008475;
        var1 = Integer.rotateLeft(var1 * -214217967, 16) ^ -1003360646;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 3);
        int var2 = var1 ^ -1132419787;
        if ((var2 ^ var1) != -1132419787) {
            int var10000 = (1787366352 ^ var1) + -721775799;
        }

        this.id_0103.id_1384(true, true);
    }

    public void setKeyCode(int var1) {
        int var4 = 0;
        int var2 = -1802735124;
        var2 = Integer.rotateLeft(var2 * 1255520847, 5) ^ -1013093846;
        var2 = System.identityHashCode(this) ^ var2;
        var2 = Integer.rotateLeft(var1 ^ var2, 28);
        int var3 = (var2 ^ 1036693475 ^ 1410311114) + 1410311114 + -516540763 - -516540763;

        while (true) {
            var4 = var3 - 1410311114 ^ 1410311114 ^ var2;
            if (var4 > -456124626) {
                if (var4 > 226976692) {
                    if (var4 > 1036693475) {
                        if (var4 == 1251535019) {
                            int var35 = Integer.rotateRight(1294749294 ^ var2, 12) - 1555766925;
                            var35 = (int)(-4865928795290030559L ^ var2 ^ -9050563466546064096L);
                            var3 = (var2 ^ 105428218 ^ 1410311114) + 1410311114 + 139343788 - 139343788;
                            var35 = (int)(364062445538887653L ^ var2 ^ 3227885198711302091L);
                            var3 = (var2 ^ 1036693475 ^ 1410311114) + 1410311114;
                            var4 -= 5;
                            continue;
                        }

                        if (var4 == 1841508304) {
                            int var10000 = (Integer.rotateLeft(-803319876 ^ var2, 13) - 940132095) * -803319875;
                            var3 = (var2 ^ -1044914406 ^ 1410311114) + 1410311114;
                            var10000 = Integer.rotateRight(-2033942289 ^ var2, 3) - 1445542956;
                            var3 = Integer.reverse(Integer.reverse((var2 ^ 2889161 ^ 1410311114) + 1410311114));
                            var10000 = (Integer.rotateRight(213825751 ^ var2, 4) - -1888091836) * 213825751;
                            var3 = (var2 ^ 1036693475 ^ 1410311114) + 1410311114 ^ -20262364 ^ -20262364;
                            continue;
                        }
                    } else {
                        if (var4 == 856511219) {
                            int var42 = (Integer.rotateLeft(427455317 ^ var2, 6) - 439457414) * 427455317;
                            var42 = (int)(-2609592544646599857L ^ var2 ^ 5161269321426016832L);
                            var3 = (var2 ^ 1575557781 ^ 1410311114) + 1410311114 ^ -305006396 ^ -305006396;
                            var42 = (Integer.rotateRight(-1655304962 ^ var2, 6) - 298398205) * -1655304961;
                            var42 = (int)(827969598299461356L ^ var2 ^ -1253071211252958422L);
                            var3 = Integer.reverse(Integer.reverse((var2 ^ 1036693475 ^ 1410311114) + 1410311114));
                            var4 -= 5;
                            continue;
                        }

                        if (var4 == 1036693475) {
                            int var38 = (Integer.rotateLeft(-1507489223 ^ var2, 7) + 585718818) * -1507489223;
                            var38 = (int)(7248301725542837071L ^ var2 ^ -5370398407179803393L);
                            if (!Cls_834.id_0021()) {
                                var3 = (int)((var2 ^ -334782874 ^ 1410311114) + 1410311114 ^ 6468369388106922362L ^ 6468369388106922362L);
                                var38 = Integer.rotateLeft(1331184872 ^ var2, 12) + -1609697453;
                                var3 = (var2 ^ -1367569695 ^ 1410311114) + 1410311114;
                                var4 -= 2;
                            } else {
                                var3 = (var2 ^ 36533696 ^ 1410311114) + 1410311114 + -1225806237 - -1225806237;
                                var38 = (Integer.rotateLeft(956266448 ^ var2, 10) + -347266709) * 956266449;
                                var3 = (int)((var2 ^ 218359830 ^ 1410311114) + 1410311114 ^ 7616044857794257790L ^ 7616044857794257790L);
                            }
                            continue;
                        }
                    }
                } else {
                    if (var4 == -320250543) {
                        int var48 = (Integer.rotateRight(-451322249 ^ var2, 15) - -1032843356) * -451322249;
                        var3 = (var2 ^ 1474420256 ^ 1410311114) + 1410311114 ^ -885558236 ^ -885558236;
                        var48 = Integer.rotateLeft(-1294755323 ^ var2, 9) - -1409464874;
                        var48 = (int)(8097811020779940687L ^ var2 ^ -7710018413598782189L);
                        var3 = (var2 ^ -2084346849 ^ 1410311114) + 1410311114 + -27585394 - -27585394;
                        var48 = (Integer.rotateLeft(-273699919 ^ var2, 16) + 178481578) * -273699919;
                        var48 = (int)(3250760605553191759L ^ var2 ^ -691158394341820437L);
                        var3 = Integer.reverse(Integer.reverse((var2 ^ 1036693475 ^ 1410311114) + 1410311114));
                        var4 -= 2;
                        continue;
                    }

                    if (var4 == 218359830) {
                        int var47 = (Integer.rotateRight(205077343 ^ var2, 4) - 2135674812) * 205077343;
                        this.id_0103.id_0942(toMoonBind(var1));
                        return;
                    }

                    if (var4 == 226976692) {
                        int var46 = (Integer.rotateRight(-1592044033 ^ var2, 7) - -2035480292) * -1592044033;

                        try {
                            var4 -= 3;
                            var3 = (var2 ^ 1036693475 ^ 1410311114) + 1410311114 + 1144354858 - 1144354858;
                        } catch (IllegalStateException var7) {
                            var3 = (var2 ^ 1036693475 ^ 1410311114) + 1410311114 ^ 1436664225 ^ 1436664225;
                        }
                        continue;
                    }
                }
            } else if (var4 > -1309336928) {
                if (var4 == -763455391) {
                    int var61 = (Integer.rotateLeft(1282597877 ^ var2, 12) - 1179072998) * 1282597877;
                    var61 = (int)(-8160437002738275505L ^ var2 ^ 7413069135111303249L);

                    try {
                        var4++;
                        if ((485937905313795473L ^ var2 | 1L) == 0L) {
                            throw new UnsupportedOperationException();
                        }

                        var3 = (var2 ^ 1036693475 ^ 1410311114) + 1410311114;
                    } catch (UnsupportedOperationException var6) {
                        var3 = (var2 ^ 1036693475 ^ 1410311114) + 1410311114 ^ 992102130 ^ 992102130;
                    }

                    var4 -= 2;
                    continue;
                }

                if (var4 == -601955590) {
                    int var58 = (Integer.rotateRight(611596506 ^ var2, 7) + 1852866977) * 611596507;
                    var3 = Integer.reverse(Integer.reverse((var2 ^ -247671622 ^ 1410311114) + 1410311114));
                    var58 = (Integer.rotateRight(-579896201 ^ var2, 14) - -723668572) * -579896201;
                    var3 = (var2 ^ 1036693475 ^ 1410311114) + 1410311114;
                    var58 = Integer.rotateRight(-900600605 ^ var2, 12) + -2075570504;
                    continue;
                }

                int var53 = Integer.rotateLeft(-1037096351 ^ var2, 11) + -2011971334;
                var53 = (int)(44337102683695951L ^ var2 ^ -736194390615544598L);
                if (var4 == -456124626) {
                    var53 = Integer.rotateRight(-1821494778 ^ var2, 5) - -558518795;
                    var3 = (int)((var2 ^ 525557648 ^ 1410311114) + 1410311114 ^ -1216163017446243101L ^ -1216163017446243101L);
                    var53 = (Integer.rotateLeft(256533565 ^ var2, 4) - -564149602) * 256533565;
                    var53 = (int)(-3604909399693006001L ^ var2 ^ 7597716719833462304L);

                    try {
                        if ((5576728227614280905L ^ var2 | 1L) == 0L) {
                            throw new IllegalArgumentException();
                        }

                        var3 = (var2 ^ 1036693475 ^ 1410311114) + 1410311114 + -1949714578 - -1949714578;
                    } catch (IllegalArgumentException var8) {
                        var3 = (int)((var2 ^ 1036693475 ^ 1410311114) + 1410311114 ^ 7333638513986960089L ^ 7333638513986960089L);
                    }
                    continue;
                }
            } else {
                if (var4 == -2022807431) {
                    int var69 = Integer.rotateLeft(339629541 ^ var2, 5) - 2011825654;
                    var69 = (int)(-2986735547053708465L ^ var2 ^ 774763284367147208L);
                    var3 = (var2 ^ -2100367986 ^ 1410311114) + 1410311114 + -991409232 - -991409232;
                    var69 = Integer.rotateLeft(-1234818740 ^ var2, 9) - 448569199;
                    var69 = (int)(7831922228787148535L ^ var2 ^ -2667280947924601680L);
                    var3 = Integer.reverse(Integer.reverse((var2 ^ 1036693475 ^ 1410311114) + 1410311114));
                    var4 -= 3;
                    continue;
                }

                if (var4 == -1367569695) {
                    int var68 = (Integer.rotateRight(-75418437 ^ var2, 18) + 2030240224) * -75418437;
                    Cls_834.id_0022();
                    throw null;
                }

                int var63 = (Integer.rotateLeft(371525777 ^ var2, 5) + -1294358326) * 371525777;
                var63 = (int)(-3127848157852669105L ^ var2 ^ -5753204375506385666L);
                if (var4 == -1309336928) {
                    var63 = Integer.rotateLeft(-680344000 ^ var2, 13) + 457416955;
                    var3 = (var2 ^ -436023721 ^ 1410311114) + 1410311114;
                    var63 = Integer.rotateRight(-1928827250 ^ var2, 4) - 409141869;

                    try {
                        var4++;
                        if ((-2222983810533114631L ^ var2 | 1L) == 0L) {
                            throw new IllegalArgumentException();
                        }

                        var3 = Integer.reverse(Integer.reverse((var2 ^ 1036693475 ^ 1410311114) + 1410311114));
                    } catch (IllegalArgumentException var5) {
                        var3 = (var2 ^ 1036693475 ^ 1410311114) + 1410311114 + 1203501958 - 1203501958;
                    }

                    var4 -= 3;
                    continue;
                }
            }

            int var65 = (Integer.rotateRight(-707763078 ^ var2, 13) + -392574463) * -707763077;
            var3 = Integer.reverse(Integer.reverse((var2 ^ 1036693475 ^ 1410311114) + 1410311114));
        }
    }

    public int getKeyCode() {
        int var1 = id_4670.id_8498(1082615854);
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -1888286102;
        if ((var2 ^ var1) != -1888286102) {
            int var10000 = Integer.rotateLeft(-806067644 ^ var1, 12) - 854951287;
        }

        return qj5yh7q2(this.id_0103.id_2791());
    }

    private static int toMoonBind(int var0) {
        try {
            int var1 = 964062224;
            var1 = Integer.rotateLeft(var1 * -1584821381, 26) ^ 1255962077;
            var1 = var0 ^ var1;
            int var2 = var1 ^ -1653885061;
            if ((var2 ^ var1) != -1653885061) {
                int var10000 = (-1541547157 ^ var1) - -861125803;
            }

            if ((928 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        if (var0 == -1) {
            return -662798489 ^ 662799230;
        } else {
            return var0 >= 0 && var0 <= 4 ? var0 - (1815113948 + -1815113848) : var0;
        }
    }

    private static int qj5yh7q2(int var0) {
        int var1 = 1817045685;
        var1 = Integer.rotateLeft(var1 * 1487304909, 9) ^ -1743682194;
        var1 = Integer.rotateLeft(var0 ^ var1, 10);
        int var2 = var1 ^ -1995479562;
        if ((var2 ^ var1) != -1995479562) {
            int var10000 = (-448622781 ^ var1) - 2073019260;
        }

        return toJavelinBind(var0);
    }

    private static void dcw5b2do(Cls_323 var0, boolean var1) {
        int var2 = 644348042;
        var2 = Integer.rotateLeft(var2 * 942955573, 16) ^ -297502478;
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        int var3 = var2 ^ -294677671;
        if ((var3 ^ var2) != -294677671) {
            int var10000 = (-938972205 ^ var2) - -1052587463;
        }

        var0.id_1625(var1);
    }

    public void setEnabled(boolean var1) {
        int var2 = 591373068;
        var2 = Integer.rotateLeft(var2 * -437601207, 12) ^ -1584393852;
        int var3 = var2 ^ 1822887401;
        if ((var3 ^ var2) != 1822887401) {
            int var10000 = (1335406309 ^ var2) - 135832582;
        }

        this.id_0103.id_1384(var1, true);
    }

    public void refreshAnimations() {
        int var1 = 473579473;
        var1 = Integer.rotateLeft(var1 * -845727425, 25) ^ -867422350;
        int var2 = var1 ^ -1859444401;
        if ((var2 ^ var1) != -1859444401) {
            int var10000 = (-1928257890 ^ var1) - 641944844;
        }

        dcw5b2do(this.id_8459, this.isEnabled());
        Cls_730.id_6666(this.id_8494);
    }

    private static Cls_750 convertCategory(ModuleCategory var0) {
        int var1 = -642882581;
        var1 = Integer.rotateLeft(var1 * -1528707973, 18) ^ -802096497;
        int var2 = var1 ^ 1772082706;
        if ((var2 ^ var1) != 1772082706) {
            int var10000 = (-1338919431 ^ var1) + 50913439;
        }

        if (var0 == null) {
            return Cls_750.id_8499;
        }

        return switch (Cls_219.id_1416[var0.ordinal()]) {
            case 1 -> Cls_750.id_4796;
            case 2 -> Cls_750.id_8500;
            case 3 -> Cls_750.id_8501;
            case 4 -> Cls_750.id_2421;
            case 5 -> Cls_750.id_8499;
            default -> throw new MatchException(null, null);
        };
    }

    private static int toJavelinBind(int var0) {
        try {
            int var1 = -387383206;
            var1 = Integer.rotateLeft(var1 * 1690465225, 16) ^ -217580590;
            int var2 = var1 ^ -520203213;
            if ((var2 ^ var1) != -520203213) {
                int var10000 = (135746665 ^ var1) + 978881296;
            }

            if ((381 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        if (var0 == Integer.rotateLeft(2118546042 ^ -2118552571, 26)) {
            return -1;
        } else {
            return var0 >= (Integer.reverse(974708683) ^ 738518976) && var0 <= 1779468684 - 1779468780
                ? var0 + (Integer.reverse(-1652186422) ^ 1397072349)
                : var0;
        }
    }

    private static CallSite i6g0ww0u05j(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 1366325325;
            var15 = Integer.rotateLeft(var15 * -1485432329, 18) ^ 586919764;
            var15 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var15;
            var15 = Integer.rotateLeft((var2 != null ? System.identityHashCode(var2) : 0) ^ var15, 17);
            int var16 = var15 ^ 738476334;
            if ((var16 ^ var15) != 738476334) {
                int var10000 = (2104768867 ^ var15) - -1396069994;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateLeft(var4 ^ id_8495 ^ var1.hashCode() ^ var5 + id_8496 ^ var8 * 453806491 ^ id_8495, 18) ^ id_8496);
            }

            String[] var9 = sn7rxtkwt66v0(new String(var7));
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

    public Cls_323 getDescAnimation() {
        int var1 = -1872859290;
        var1 = Integer.rotateLeft(var1 * -644774453, 19) ^ -166497869;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 5);
        int var2 = var1 ^ -981406357;
        if ((var2 ^ var1) != -981406357) {
            int var10000 = (1440645645 ^ var1) + 616441506;
        }

        return this.id_1623;
    }

    public Cls_323 getAnimation() {
        int var1 = -166689790;
        var1 = Integer.rotateLeft(var1 * -272771673, 9) ^ -1560125171;
        int var2 = var1 ^ -1548825991;
        if ((var2 ^ var1) != -1548825991) {
            int var10000 = (1438535291 ^ var1) + 294637269;
        }

        return this.id_8459;
    }

    private static CallSite ilg2vqjampni(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ fbhha29z ^ var1.hashCode() ^ var5 + sbzycjyl + var8 * 295391183) + fbhha29z) ^ sbzycjyl
                );
            }

            String[] var9 = bncmzkr6ctkg(new String(var7));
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

    private static String em38xyic237(Cls_513 var0) {
        int var1 = id_4670.id_8498(1406768023);
        int var2 = var1 ^ -438852406;
        if ((var2 ^ var1) != -438852406) {
            int var10000 = (Integer.rotateLeft(-1240582307 ^ var1, 9) - 269898622) * -1240582307;
            var10000 = (int)(8411766842285419343L ^ var1 ^ -3481138363497888600L);
        }

        return var0.getName();
    }

    private static String[] sn7rxtkwt66v0(String var0) {
        int var5 = -1574123998;
        var5 = Integer.rotateLeft(var5 * 1256994841, 27) ^ -1154541339;
        var5 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var5;
        int var6 = var5 ^ 1306168256;
        if ((var6 ^ var5) != 1306168256) {
            int var10000 = (-269070878 ^ var5) + 1447520339;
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

    private static String[] bncmzkr6ctkg(String var0) {
        return var0.split("\u0005\u001e", -1);
    }

    public List<Cls_211> getSettings() {
        int var1 = 646956001;
        var1 = Integer.rotateLeft(var1 * -965589743, 12) ^ -1036297680;
        int var2 = var1 ^ -301213154;
        if ((var2 ^ var1) != -301213154) {
            int var10000 = (-930866689 ^ var1) + -1643799105;
        }

        return this.id_8494;
    }

    public void toggle() {
        int var1 = -2020228842;
        var1 = Integer.rotateLeft(var1 * -309385287, 26) ^ -828077587;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 1347169778;
        if ((var2 ^ var1) != 1347169778) {
            int var10000 = (-673583900 ^ var1) - 312178683;
        }

        this.id_0103.id_3000();
    }
}
