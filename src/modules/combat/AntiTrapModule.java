package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.NoSuchElementException;
import net.minecraft.class_10255;
import net.minecraft.class_1297;
import net.minecraft.class_1496;
import net.minecraft.class_1531;
import net.minecraft.class_1533;
import net.minecraft.class_1534;
import net.minecraft.class_1540;
import net.minecraft.class_1646;
import net.minecraft.class_1688;
import net.minecraft.class_2185;
import net.minecraft.class_2248;
import net.minecraft.class_2478;
import net.minecraft.class_2680;

@ModuleInfo(name = "AntiTrap", category = ModuleCategory.id_2772, desc = "Makes selected entities and thin blocks non-interactive")
public class AntiTrapModule extends ModuleBase {
    private static AntiTrapModule id_2410;
    private final Cls_214 id_2411 = new Cls_214(this, "Paintings").id_0305(true);
    private final Cls_214 id_2412 = new Cls_214(this, "Item Frames").id_0305(true);
    private final Cls_214 Cls_122 = new Cls_214(this, "Minecarts").id_0305(true);
    private final Cls_214 id_2413 = new Cls_214(this, "Falling B".concat("locks")).id_0305(false);
    private final Cls_214 id_2414 = new Cls_214(this, "Armor Stands").id_0305(false);
    private final Cls_214 id_2415 = new Cls_214(this, "Banners").id_0305(false);
    private final Cls_214 id_2416 = new Cls_214(this, "Villagers").id_0305(false);
    private final Cls_214 Cls_022 = new Cls_214(this, "Horses").id_0305(false);
    private final Cls_214 id_0433 = new Cls_214(this, "Signs").id_0305(false);
    private final Cls_214 id_2417 = new Cls_214(this, "Boats").id_0305(false);
    private static final int id_2418 = 758526367;
    private static final int Cls_730 = -358377085;
    private static final int id_2419 = -120273177;
    private static final int id_2420 = 1350225590;
    private static final int az71hd7pw25 = 1561571999;
    private static final int b5w10vm = 1146219597;

    public AntiTrapModule() {
        id_2410 = this;
    }



    @Override
    public void nt() {
        int var1 = Cls_758.id_2421(-910141657);
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -1297120701;
        if ((var2 ^ var1) != -1297120701) {
            int var10000 = Integer.rotateLeft(2070926692 ^ var1, 18) - -152537513;
        }

        this.id_2422();
    }

    @Override
    public void nc() {
        int var1 = 1711620902;
        var1 = Integer.rotateLeft(var1 * 2055457891, 4) ^ -2129749986;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -1733976586;
        if ((var2 ^ var1) != -1733976586) {
            int var10000 = (-23011632 ^ var1) + -2007610745;
        }

        id_2423(this);
    }

    public static AntiTrapModule id_2424() {
        int var0 = -810058089;
        var0 = Integer.rotateLeft(var0 * -9820049, 9) ^ 28759575;
        int var1 = var0 ^ 66339480;
        if ((var1 ^ var0) != 66339480) {
            int var10000 = (-868008945 ^ var0) - 1204964418;
        }

        return id_2410;
    }

    public boolean id_2425(class_1297 var1) {
        boolean var2 = false;
        int var5 = 0;
        int var3 = 1332926059;
        var3 = Integer.rotateLeft(var3 * 251562043, 22) ^ 486756458;
        var3 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var3;
        int var4 = 1179697739 + var3;

        while (true) {
            var5 = var4 - var3;
            if (var5 > -292768779) {
                if (var5 > 1411458373) {
                    if (var5 > 1809707175) {
                        if (var5 > 1938981940) {
                            if (var5 == 1969295768) {
                                int var95 = (Integer.rotateRight(-2009559137 ^ var3, 4) - -2093546628) * -2009559137;
                                var2 = this.id_2417.id_0179();

                                try {
                                    var5 += 3;
                                    if ((-1578890738634715983L ^ var3 | 1L) == 0L) {
                                        throw new IllegalArgumentException();
                                    }

                                    var4 = -733071490 + var3 ^ -1774351813 ^ -1774351813;
                                } catch (IllegalArgumentException var20) {
                                    var4 = -733071490 + var3 + 1203450719 - 1203450719;
                                }

                                var5 += 2;
                                continue;
                            }

                            if (var5 == 2056216158) {
                                int var94 = Integer.rotateRight(-181366810 ^ var3, 17) - -1254159339;
                                var2 = this.Cls_022.id_0179();

                                try {
                                    var5 += 5;
                                    var4 = -733071490 + var3 ^ -1803776293 ^ -1803776293;
                                } catch (UnsupportedOperationException var15) {
                                    var4 = Integer.reverse(Integer.reverse(-733071490 + var3));
                                }

                                var5--;
                                continue;
                            }

                            int var10000 = Integer.rotateRight(339132938 ^ var3, 5) + 1996430961;
                            if (var5 == 2108767803) {
                                var10000 = Integer.rotateLeft(2067895844 ^ var3, 18) - -246493801;
                                var4 = -1781261387 + var3 ^ -694858854 ^ -694858854;
                                var10000 = (Integer.rotateLeft(-1613685603 ^ var3, 6) - 1588598334) * -1613685603;
                                var10000 = (int)(6729418669154429775L ^ var3 ^ -7480334832602900714L);

                                try {
                                    if ((5278273075024216067L ^ var3 | 1L) == 0L) {
                                        throw new UnsupportedOperationException();
                                    }

                                    var4 = Integer.reverse(Integer.reverse(1179697739 + var3));
                                } catch (UnsupportedOperationException var6) {
                                    var4 = 1179697739 + var3 + 1607161766 - 1607161766;
                                }
                                continue;
                            }
                        } else {
                            if (var5 == 1918245451) {
                                int var102 = (Integer.rotateRight(-841002090 ^ var3, 12) - -228016539) * -841002089;
                                var4 = -512223072 + var3 + 438743069 - 438743069;
                                var102 = (Integer.rotateRight(1771450942 ^ var3, 16) - -846351171) * 1771450943;

                                try {
                                    var5 -= 3;
                                    if ((-4862187921082091259L ^ var3 | 1L) == 0L) {
                                        throw new UnsupportedOperationException();
                                    }

                                    var4 = 1179697739 + var3 ^ 1189529967 ^ 1189529967;
                                } catch (UnsupportedOperationException var13) {
                                    var4 = 1179697739 + var3;
                                }

                                var5 -= 5;
                                continue;
                            }

                            if (var5 == 1938981940) {
                                int var97 = Integer.rotateRight(-1299686386 ^ var3, 9) - -1562327827;
                                if (var1 instanceof class_1533) {
                                    var97 = (int)(8624589588288197698L ^ var3 ^ -7466156376123555152L);
                                    var4 = 1894762103 + var3;
                                    var97 = (int)(-7711428329129344838L ^ var3 ^ -223620826730953690L);
                                    var4 = -937417969 + var3 + 554213300 - 554213300;
                                } else {
                                    var4 = -61366629 + var3;
                                    var97 = (Integer.rotateLeft(-1975319047 ^ var3, 4) + -1032103838) * -1975319047;
                                    var97 = (int)(5256171099088284495L ^ var3 ^ -6127003144578057166L);
                                    var4 = -394181665 + var3;
                                    var5 += 2;
                                }
                                continue;
                            }

                            int var96 = (Integer.rotateRight(33414463 ^ var3, 3) - 1109092828) * 33414463;
                        }
                    } else if (var5 > 1684347489) {
                        if (var5 == 1797405582) {
                            int var110 = (Integer.rotateRight(194341567 ^ var3, 4) - 1802865756) * 194341567;

                            try {
                                var5 -= 2;
                                if ((-1434973345475847049L ^ var3 | 1L) == 0L) {
                                    throw new NoSuchElementException();
                                }

                                var4 = 1179697739 + var3;
                            } catch (NoSuchElementException var8) {
                                var4 = (int)(1179697739 + var3 ^ 8293158630105499442L ^ 8293158630105499442L);
                            }

                            var5 -= 3;
                            continue;
                        }

                        if (var5 == 1800988897) {
                            int var108 = Integer.rotateLeft(1579520805 ^ var3, 14) - 1793749174;
                            var108 = (int)(-7163189508352709809L ^ var3 ^ -8700810331620338433L);
                            var2 = this.id_2417.id_0179();

                            try {
                                var4 = -733071490 + var3 + 33509875 - 33509875;
                            } catch (NoSuchElementException var21) {
                                var4 = -733071490 + var3 + -171571284 - -171571284;
                            }

                            var5 += 4;
                            continue;
                        }

                        int var104 = (Integer.rotateLeft(1935730877 ^ var3, 17) - -48640482) * 1935730877;
                        var104 = (int)(-5633362667649045681L ^ var3 ^ 8102119878098996853L);
                        if (var5 == 1809707175) {
                            var104 = Integer.rotateRight(-1978922677 ^ var3, 4) + -1143816368;
                            var4 = 664254373 + var3;
                            var104 = (Integer.rotateRight(1317577851 ^ var3, 12) + -2031515104) * 1317577851;

                            try {
                                if ((-8314564605622407929L ^ var3 | 1L) == 0L) {
                                    throw new NoSuchElementException();
                                }

                                var4 = (int)(1179697739 + var3 ^ 9120906523877828229L ^ 9120906523877828229L);
                            } catch (NoSuchElementException var12) {
                                var4 = 1179697739 + var3;
                            }

                            var5 -= 2;
                            continue;
                        }
                    } else {
                        if (var5 == 1471419886) {
                            int var113 = Integer.rotateLeft(1698791841 ^ var3, 15) + 1196183994;
                            var113 = (int)(-6344675102305227953L ^ var3 ^ -6753003492782579145L);
                            var4 = 1179697739 + var3 + 1111035443 - 1111035443;
                            var113 = (Integer.rotateRight(1223782587 ^ var3, 12) + -644200992) * 1223782587;
                            var5--;
                            continue;
                        }

                        if (var5 == 1684347489) {
                            int var111 = Integer.rotateRight(235753998 ^ var3, 4) - -1208316179;
                            if (var1 instanceof class_1531) {
                                var4 = (int)(250242264 + var3 ^ -1337500449502298860L ^ -1337500449502298860L);
                                var111 = (Integer.rotateLeft(1368763248 ^ var3, 13) + -444767797) * 1368763249;
                                var4 = 598951337 + var3 + 1800262135 - 1800262135;
                            } else {
                                try {
                                    var4 = (int)(-1967704380 + var3 ^ -897063737571015983L ^ -897063737571015983L);
                                } catch (IllegalStateException var23) {
                                    var4 = -1967704380 + var3 ^ -1098245485 ^ -1098245485;
                                }

                                var5 += 4;
                            }
                            continue;
                        }
                    }
                } else if (var5 > 598951337) {
                    if (var5 > 746374507) {
                        if (var5 == 1059405104) {
                            int var122 = (Integer.rotateRight(1007508307 ^ var3, 10) + 1241230920) * 1007508307;
                            var2 = this.id_2411.id_0179();
                            var122 = (int)(-1997320283977605601L ^ var3 ^ -3251131527805246143L);
                            var4 = 1138125191 + var3;
                            var122 = (int)(-2805467760316456879L ^ var3 ^ 1058336833869717488L);
                            var4 = (int)(-733071490 + var3 ^ 3461087843363659876L ^ 3461087843363659876L);
                            continue;
                        }

                        if (var5 == 1179697739) {
                            int var119 = Integer.rotateRight(917746947 ^ var3, 9) + -1541371240;
                            if (this.id_0007()) {
                                var119 = (int)(5903305787796225914L ^ var3 ^ 9213318652383923720L);
                                var4 = (int)(565699034 + var3 ^ 6936378695558595699L ^ 6936378695558595699L);
                                var119 = (int)(3214579867669037247L ^ var3 ^ 848815975751611625L);
                                var4 = -840665496 + var3 ^ -486857984 ^ -486857984;
                                var5 -= 5;
                            } else {
                                try {
                                    var4 = (int)(-1485510749 + var3 ^ -5976811757875507716L ^ -5976811757875507716L);
                                } catch (ArithmeticException var18) {
                                    var4 = -1485510749 + var3 ^ -1131088889 ^ -1131088889;
                                }

                                var5++;
                            }
                            continue;
                        }

                        int var116 = (Integer.rotateRight(265877375 ^ var3, 4) - -274491492) * 265877375;
                        if (var5 == 1411458373) {
                            var116 = (Integer.rotateRight(-827853901 ^ var3, 12) + 179577320) * -827853901;
                            var4 = 1179697739 + var3 ^ 390120541 ^ 390120541;
                            var116 = Integer.rotateRight(-476223134 ^ var3, 15) + -1804770791;
                            var5 += 4;
                            continue;
                        }
                    } else {
                        if (var5 == 651473864) {
                            int var128 = Integer.rotateRight(-1727020797 ^ var3, 6) + -1924792680;
                            var4 = -308337190 + var3;
                            var128 = Integer.rotateRight(573953575 ^ var3, 7) - 685936116;
                            var4 = Integer.reverse(Integer.reverse(1179697739 + var3));
                            var5++;
                            continue;
                        }

                        if (var5 == 746374507) {
                            int var126 = (Integer.rotateRight(1801006847 ^ var3, 16) - 69881884) * 1801006847;
                            var4 = 1137669816 + var3;
                            var126 = (Integer.rotateRight(1016988791 ^ var3, 10) - 1535125924) * 1016988791;

                            try {
                                var4 = 1179697739 + var3 ^ 1877063127 ^ 1877063127;
                            } catch (IllegalStateException var10) {
                                var4 = 1179697739 + var3 ^ -350922746 ^ -350922746;
                            }

                            var5 += 4;
                            continue;
                        }

                        int var125 = (Integer.rotateRight(1902634651 ^ var3, 17) + -1074623488) * 1902634651;
                    }
                } else if (var5 > -48693710) {
                    if (var5 == 188757759) {
                        int var135 = (Integer.rotateLeft(1036901980 ^ var3, 10) - -2142532513) * 1036901981;
                        var4 = 1737297249 + var3;
                        var135 = Integer.rotateLeft(-1738678463 ^ var3, 6) + 2008786970;
                        var135 = (int)(6552580760905509711L ^ var3 ^ 2272210160467908623L);

                        try {
                            var5--;
                            if ((-5122154229441387849L ^ var3 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var4 = 1179697739 + var3;
                        } catch (ArithmeticException var7) {
                            var4 = Integer.reverse(Integer.reverse(1179697739 + var3));
                        }
                        continue;
                    }

                    if (var5 == 536866488) {
                        int var133 = Integer.rotateLeft(1863459629 ^ var3, 16) - 2005918126;
                        var133 = (int)(-5935589208347055281L ^ var3 ^ -1778777704351861104L);
                        var2 = false;
                        var4 = -733071490 + var3 + -1311889733 - -1311889733;
                        var5 -= 4;
                        continue;
                    }

                    int var130 = Integer.rotateLeft(-74829107 ^ var3, 18) - 2048509454;
                    var130 = (int)(4123218014132038479L ^ var3 ^ -4282779097169797216L);
                    if (var5 == 598951337) {
                        var130 = (Integer.rotateRight(1479208982 ^ var3, 14) - -1315917339) * 1479208983;
                        var2 = this.id_2414.id_0179();

                        try {
                            var4 = Integer.reverse(Integer.reverse(-733071490 + var3));
                        } catch (IllegalStateException var22) {
                            var4 = -733071490 + var3 + 320253620 - 320253620;
                        }

                        var5 -= 4;
                        continue;
                    }
                } else {
                    if (var5 == -218816879) {
                        int var146 = (Integer.rotateLeft(-2124147083 ^ var3, 3) - -1350805658) * -2124147083;
                        var146 = (int)(4888297065602673487L ^ var3 ^ -8223428771119027588L);
                        if (!(var1 instanceof class_1540)) {
                            var4 = Integer.reverse(Integer.reverse(1684347489 + var3));
                            var146 = Integer.rotateLeft(1678430656 ^ var3, 15) + 564987259;
                            var5 -= 3;
                        } else {
                            var4 = -320031403 + var3 + -471275766 - -471275766;
                            var5 -= 3;
                        }
                        continue;
                    }

                    if (var5 == -48693710) {
                        int var140 = (Integer.rotateLeft(-253184839 ^ var3, 17) + 814449058) * -253184839;
                        var140 = (int)(3628241604706626383L ^ var3 ^ -4001304120459146907L);
                        var4 = (int)(-669905986 + var3 ^ -3714210808342692947L ^ -3714210808342692947L);
                        var140 = Integer.rotateLeft(470200429 ^ var3, 6) - 1764555886;
                        var140 = (int)(-2399259371867149489L ^ var3 ^ -4480937480774217543L);
                        var140 = (int)(-3201193553612294600L ^ var3 ^ -2618794918229439753L);
                        var4 = 1191523551 + var3;
                        var140 = (int)(-2145331014986657086L ^ var3 ^ 9001869496119617957L);
                        var4 = (int)(1179697739 + var3 ^ 5426111384037824184L ^ 5426111384037824184L);
                        var5 += 4;
                        continue;
                    }

                    int var138 = Integer.rotateLeft(-1482765239 ^ var3, 7) + 1352162322;
                    var138 = (int)(7290310147829984079L ^ var3 ^ 4150211205081425801L);
                }
            } else if (var5 > -937417969) {
                if (var5 > -603171983) {
                    if (var5 > -394181665) {
                        if (var5 == -354325135) {
                            int var153 = (Integer.rotateLeft(767002932 ^ var3, 8) - -1919468409) * 767002933;
                            var4 = -1423714876 + var3 ^ -297339147 ^ -297339147;
                            var153 = Integer.rotateRight(-1663186130 ^ var3, 6) - 54081997;
                            var153 = (int)(8458754906664600629L ^ var3 ^ -1370757710587541738L);
                            var4 = 960288719 + var3;
                            var153 = (int)(-7401600847380581546L ^ var3 ^ -8426927598935040191L);
                            var4 = (int)(1179697739 + var3 ^ 7570246321693848485L ^ 7570246321693848485L);
                            continue;
                        }

                        if (var5 == -320031403) {
                            int var151 = (Integer.rotateLeft(157531229 ^ var3, 4) - 661745278) * 157531229;
                            var151 = (int)(-3760204009683227825L ^ var3 ^ -2760562423118677389L);
                            var2 = this.id_2413.id_0179();

                            try {
                                var5 += 5;
                                if ((630446328959905067L ^ var3 | 1L) == 0L) {
                                    throw new UnsupportedOperationException();
                                }

                                var4 = -733071490 + var3 ^ 2047915420 ^ 2047915420;
                            } catch (UnsupportedOperationException var17) {
                                var4 = -733071490 + var3 ^ 919725412 ^ 919725412;
                            }

                            var5 -= 4;
                            continue;
                        }

                        int var149 = (Integer.rotateLeft(1725794492 ^ var3, 15) - 2033266175) * 1725794493;
                        if (var5 == -292768779) {
                            var149 = Integer.rotateRight(-41906641 ^ var3, 18) - -1225861396;
                            var2 = this.id_2416.id_0179();

                            try {
                                var4 = -733071490 + var3 ^ 1298113665 ^ 1298113665;
                            } catch (ArithmeticException var14) {
                                var4 = -733071490 + var3 + -136429745 - -136429745;
                            }
                            continue;
                        }
                    } else {
                        if (var5 == -552391713) {
                            int var158 = (Integer.rotateLeft(1954671733 ^ var3, 17) - 538526054) * 1954671733;
                            var158 = (int)(-5317833857321079985L ^ var3 ^ 8782163421831938487L);
                            var4 = (int)(1179697739 + var3 ^ 1944724108708564653L ^ 1944724108708564653L);
                            var5 -= 2;
                            continue;
                        }

                        if (var5 == -394181665) {
                            int var157 = (Integer.rotateRight(1234166427 ^ var3, 12) + -322301952) * 1234166427;
                            if (!(var1 instanceof class_1688)) {
                                try {
                                    var5 -= 4;
                                    if ((4520085163581781551L ^ var3 | 1L) == 0L) {
                                        throw new ArithmeticException();
                                    }

                                    var4 = -218816879 + var3;
                                } catch (ArithmeticException var25) {
                                    var4 = -218816879 + var3 + -60090462 - -60090462;
                                }

                                var5 -= 5;
                            } else {
                                var4 = -1096142377 + var3 + -25723598 - -25723598;
                                var5--;
                            }
                            continue;
                        }
                    }
                } else if (var5 > -797517280) {
                    if (var5 == -783017372) {
                        int var162 = Integer.rotateRight(-715739857 ^ var3, 13) - -639854612;

                        try {
                            var5 -= 5;
                            if ((-8488675833855245193L ^ var3 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var4 = 1179697739 + var3;
                        } catch (NoSuchElementException var9) {
                            var4 = 1179697739 + var3 + 1727629243 - 1727629243;
                        }

                        var5 -= 4;
                        continue;
                    }

                    if (var5 == -733071490) {
                        return var2;
                    }

                    int var160 = Integer.rotateLeft(1700025416 ^ var3, 15) + 1234424819;
                    if (var5 == -603171983) {
                        var160 = Integer.rotateLeft(1248992928 ^ var3, 12) + 137319579;

                        try {
                            var5 += 3;
                            if ((-7766141450082656857L ^ var3 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var4 = 1179697739 + var3;
                        } catch (ArithmeticException var11) {
                            var4 = 1179697739 + var3 ^ -263273758 ^ -263273758;
                        }

                        var5++;
                        continue;
                    }
                } else {
                    if (var5 == -840665496) {
                        int var165 = Integer.rotateRight(-584824377 ^ var3, 14) - -876442028;
                        if (var1 != null) {
                            var4 = -1443223834 + var3 + 1150474594 - 1150474594;
                            var5 -= 3;
                        } else {
                            var165 = (int)(1266433515652189855L ^ var3 ^ 8094653540109750007L);
                            var4 = -1007556287 + var3 ^ -1319246415 ^ -1319246415;
                            var165 = (int)(2127178881393569771L ^ var3 ^ 9126811730174908123L);
                            var4 = Integer.reverse(Integer.reverse(-1485510749 + var3));
                            var5 += 4;
                        }
                        continue;
                    }

                    if (var5 == -797517280) {
                        int var163 = (Integer.rotateRight(1662554011 ^ var3, 15) + 72811264) * 1662554011;
                        var4 = (int)(1179697739 + var3 ^ -5450999875861601090L ^ -5450999875861601090L);
                        var163 = (Integer.rotateLeft(-1596033512 ^ var3, 7) + 2135813155) * -1596033511;
                        var5 -= 2;
                        continue;
                    }
                }
            } else if (var5 > -1644514304) {
                if (var5 > -1443223834) {
                    if (var5 == -1224721936) {
                        int var171 = Integer.rotateRight(1147256875 ^ var3, 11) + 1278469232;
                        var4 = (int)(-1821724882 + var3 ^ 3929196017077532727L ^ 3929196017077532727L);
                        var171 = (Integer.rotateLeft(597728697 ^ var3, 7) + 1422964898) * 597728697;
                        var171 = (int)(-2228662222898009265L ^ var3 ^ -7315953446203920395L);
                        var4 = Integer.reverse(Integer.reverse(1645237532 + var3));
                        var171 = (Integer.rotateRight(2083746170 ^ var3, 18) + 244866305) * 2083746171;
                        var4 = 1179697739 + var3 ^ -1469944284 ^ -1469944284;
                        var5 -= 3;
                        continue;
                    }

                    if (var5 == -1096142377) {
                        int var170 = Integer.rotateRight(-1091943673 ^ var3, 10) - 582728980;
                        var2 = this.Cls_122.id_0179();

                        try {
                            var5 -= 5;
                            if ((-8737141531962525853L ^ var3 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var4 = -733071490 + var3;
                        } catch (NoSuchElementException var19) {
                            var4 = -733071490 + var3 + 637243891 - 637243891;
                        }

                        var5 -= 4;
                        continue;
                    }

                    int var168 = (Integer.rotateRight(1599208027 ^ var3, 14) + -1890914240) * 1599208027;
                    if (var5 == -937417969) {
                        var168 = Integer.rotateRight(1660198055 ^ var3, 15) - -223372;
                        var2 = this.id_2412.id_0179();

                        try {
                            var4 = (int)(-733071490 + var3 ^ -6683569832786419898L ^ -6683569832786419898L);
                        } catch (IllegalArgumentException var16) {
                            var4 = (int)(-733071490 + var3 ^ 6312564326514993712L ^ 6312564326514993712L);
                        }
                        continue;
                    }
                } else {
                    if (var5 == -1485510749) {
                        int var180 = Integer.rotateLeft(1648556781 ^ var3, 15) - -361102866;
                        var180 = (int)(-6849881780232328369L ^ var3 ^ 6111528842801245233L);
                        var2 = false;
                        var180 = (int)(-94219823898204969L ^ var3 ^ 8814476638428876979L);
                        var4 = -733071490 + var3 + -1958549258 - -1958549258;
                        var5 -= 2;
                        continue;
                    }

                    if (var5 == -1443223834) {
                        int var177 = (Integer.rotateRight(1940603994 ^ var3, 17) + 102426145) * 1940603995;
                        if (var1 instanceof class_1534) {
                            var177 = (int)(2501325086801905704L ^ var3 ^ 478271616966977725L);
                            var4 = 1059405104 + var3;
                            var5 -= 5;
                        } else {
                            var4 = 158343038 + var3;
                            var177 = (Integer.rotateRight(567775195 ^ var3, 7) + 494406336) * 567775195;
                            var4 = (int)(1938981940 + var3 ^ -4289816508811962652L ^ -4289816508811962652L);
                            var5 += 2;
                        }
                        continue;
                    }

                    int var175 = (Integer.rotateLeft(-1926460451 ^ var3, 4) - 482512638) * -1926460451;
                    var175 = (int)(5737064619987757903L ^ var3 ^ -5282578214446091539L);
                }
            } else if (var5 > -1967704380) {
                if (var5 == -1754380830) {
                    int var189 = Integer.rotateRight(437709026 ^ var3, 6) + 757322393;
                    if (var1 instanceof class_10255) {
                        var4 = 1169156925 + var3;
                        var189 = Integer.rotateLeft(433434925 ^ var3, 6) - 624825262;
                        var189 = (int)(-2637104902553932977L ^ var3 ^ -4372851089717322977L);
                        var4 = 1969295768 + var3;
                        var5 -= 5;
                    } else {
                        var4 = 586343727 + var3 ^ -1131759984 ^ -1131759984;
                        var189 = (Integer.rotateLeft(-584101956 ^ var3, 14) - -854046977) * -584101955;
                        var4 = Integer.reverse(Integer.reverse(536866488 + var3));
                    }
                    continue;
                }

                if (var5 == -1644514304) {
                    int var184 = (Integer.rotateLeft(-499795951 ^ var3, 15) + 1759439178) * -499795951;
                    var184 = (int)(2343866509972269903L ^ var3 ^ -3375303772254638881L);
                    if (var1 instanceof class_1496) {
                        var4 = Integer.reverse(Integer.reverse(-1860917189 + var3));
                        var184 = Integer.rotateRight(1277925670 ^ var3, 12) - 1034234581;
                        var4 = 2056216158 + var3 + -1604292365 - -1604292365;
                        var5 += 5;
                    } else {
                        var184 = (int)(6976587225732565402L ^ var3 ^ 6866933975337888882L);
                        var4 = (int)(-1158293095 + var3 ^ -3597873922877359653L ^ -3597873922877359653L);
                        var184 = (int)(-1946875923263262912L ^ var3 ^ 6927544410970678311L);
                        var4 = -1754380830 + var3 + -255940384 - -255940384;
                        var5--;
                    }
                    continue;
                }

                int var183 = (Integer.rotateLeft(-5421864 ^ var3, 18) + -94833309) * -5421863;
            } else {
                if (var5 == -2124914516) {
                    int var199 = (Integer.rotateRight(-1138826634 ^ var3, 10) - -870642811) * -1138826633;
                    var199 = (int)(6687714270355825318L ^ var3 ^ -1435369485783854002L);
                    var4 = 1179697739 + var3 ^ 656366467 ^ 656366467;
                    continue;
                }

                if (var5 == -1967704380) {
                    int var196 = Integer.rotateLeft(32878337 ^ var3, 3) + 1092472922;
                    var196 = (int)(-4375527155089216689L ^ var3 ^ -69661645764809889L);
                    if (var1 instanceof class_1646) {
                        try {
                            var5++;
                            if ((5842481961770856721L ^ var3 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var4 = -292768779 + var3 + 918314485 - 918314485;
                        } catch (NoSuchElementException var24) {
                            var4 = (int)(-292768779 + var3 ^ 7820322326554232964L ^ 7820322326554232964L);
                        }

                        var5 += 2;
                    } else {
                        var196 = (int)(2195268909049381546L ^ var3 ^ -5795323471303831233L);
                        var4 = -1644514304 + var3 + -1389196884 - -1389196884;
                        var5 += 5;
                    }
                    continue;
                }

                int var193 = Integer.rotateLeft(-1346581527 ^ var3, 8) + 1278890098;
                var193 = (int)(7858330361683831631L ^ var3 ^ 3952052821477128141L);
            }

            int var195 = Integer.rotateRight(-1702940950 ^ var3, 6) + -1178317423;
            var4 = Integer.reverse(Integer.reverse(1179697739 + var3));
        }
    }

    public boolean id_2426(class_2680 var1) {
        int var3 = 501102373;
        var3 = Integer.rotateLeft(var3 * -136099965, 20) ^ -1087202379;
        var3 = Integer.rotateLeft(System.identityHashCode(this) ^ var3, 29);
        var3 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var3;
        int var4 = var3 ^ 1417038688;
        if ((var4 ^ var3) != 1417038688) {
            int var10000 = (1235778629 ^ var3) + 1784699576;
        }

        if (id_2427(this) && var1 != null) {
            class_2248 var2 = var1.method_26204();
            return var2 instanceof class_2185 && this.id_2415.id_0179() || var2 instanceof class_2478 && this.id_0433.id_0179();
        } else {
            return false;
        }
    }

    private static void id_2423(AntiTrapModule var0) {
        int var1 = 185171665;
        var1 = Integer.rotateLeft(var1 * 1574419271, 13) ^ 1394799201;
        int var2 = var1 ^ 1154964362;
        if ((var2 ^ var1) != 1154964362) {
            int var10000 = (1339958619 ^ var1) - -1688683704;
        }

        var0.id_2422();
    }

    private static String[] mtdqjf2ndov(String var0) {
        return var0.split("\u0004\u0017", -1);
    }

    private void id_2422() {
        if (mc != null && mc.field_1769 != null) {
            mc.field_1769.method_3279();
        }
    }

    private static String[] id_2428(String var0) {
        int var5 = 1873481397;
        var5 = Integer.rotateLeft(var5 * 1275068075, 23) ^ 819037940;
        int var6 = var5 ^ -448511616;
        if ((var6 ^ var5) != -448511616) {
            int var10000 = (-1964028107 ^ var5) - -833388088;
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

    private static String id_2429(String var0, int var1, int var2, int var3) {
        int var6 = Cls_758.id_2421(789110544);
        var6 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var6, 19);
        var6 = Integer.rotateLeft(var1 ^ var6, 22);
        int var7 = var6 ^ -1275378764;
        if ((var7 ^ var6) != -1275378764) {
            int var10000 = Integer.rotateLeft(-1661756252 ^ var6, 6) - 98408215;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft(var1 ^ var3 ^ 1290472836 ^ var2 ^ var5 * 1338195353 ^ id_2418, 23) ^ Cls_730);
        }

        return new String(var4);
    }

    private static boolean id_2427(AntiTrapModule var0) {
        int var1 = Cls_758.id_2421(481603954);
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 16);
        int var2 = var1 ^ -1616145417;
        if ((var2 ^ var1) != -1616145417) {
            int var10000 = Integer.rotateLeft(-2095111547 ^ var1, 3) - -450704042;
            var10000 = (int)(4732593506006395727L ^ var1 ^ -2017468484602483062L);
        }

        return var0.id_0007();
    }

    public boolean id_2430(class_2680 var1) {
        int var2 = Cls_758.id_2421(978758672);
        var2 = Integer.rotateRight(System.identityHashCode(this) ^ var2, 17);
        var2 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 5);
        int var3 = var2 ^ -1581634054;
        if ((var3 ^ var2) != -1581634054) {
            int var10000 = Integer.rotateRight(-1678999062 ^ var2, 6) + -436118895;
        }

        return this.id_2426(var1);
    }

    private static CallSite id_2431(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 1907093837;
            var15 = Integer.rotateLeft(var15 * -1635877663, 8) ^ -1583898243;
            var15 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var15, 3);
            var15 = (var3 != null ? System.identityHashCode(var3) : 0) ^ var15;
            int var16 = var15 ^ -1838248404;
            if ((var16 ^ var15) != -1838248404) {
                int var10000 = (-473596063 ^ var15) - 756817747;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ id_2419 ^ var1.hashCode()) + var5 + id_2420 + var8 ^ id_2419, 21) + id_2420);
            }

            String[] var9 = id_2428(new String(var7));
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

    private static CallSite x2arh7ug7z(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ az71hd7pw25 ^ var1.hashCode()) + var5 + b5w10vm + var8 ^ az71hd7pw25, 24) + b5w10vm
                );
            }

            String[] var9 = mtdqjf2ndov(new String(var7));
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
}
