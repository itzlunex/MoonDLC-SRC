package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import java.util.NoSuchElementException;
import net.minecraft.class_310;
import net.minecraft.class_3532;

public class Cls_655 {
    private final Deque<Float> id_4050 = new ArrayDeque<>();
    private final Deque id_8296 = new ArrayDeque();
    public float id_2068 = 0.0F;
    public float id_1448 = 0.0F;
    public float id_1400 = 0.0F;
    private static final int Cls_651 = -360956533;
    private static final int id_2941 = -1075476423;
    private static final int id_9933 = 1503934064;
    private static final int id_9934 = -1671043799;
    private static final int q5zjkal3c = -144694672;
    private static final int m53vzhqygb = -1778526886;



    private static Float id_9935(float var0) {
        int var1 = 998293690;
        var1 = Integer.rotateLeft(var1 * -451739953, 17) ^ -1842237982;
        int var2 = var1 ^ 1313161852;
        if ((var2 ^ var1) != 1313161852) {
            int var10000 = (1975878342 ^ var1) + 1848512268;
        }

        return var0;
    }

    private static String id_2783(String var0, int var1, int var2, int var3) {
        int var4 = 1879784227;
        var4 = Integer.rotateLeft(var4 * -1628354029, 9) ^ -1695790395;
        int var5 = var4 ^ 1361023025;
        if ((var5 ^ var4) != 1361023025) {
            int var10000 = (555002642 ^ var4) - 142220009;
        }

        return id_9936(var0, var1, var2, var3);
    }

    private static String id_9937(String var0, int var1, int var2, int var3) {
        int var4 = -997832572;
        var4 = Integer.rotateLeft(var4 * -328840503, 10) ^ 859024380;
        var4 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var4, 25);
        var4 = var1 ^ var4;
        int var5 = var4 ^ -354252264;
        if ((var5 ^ var4) != -354252264) {
            int var10000 = (778355356 ^ var4) + 720399102;
        }

        return id_9936(var0, var1, var2, var3);
    }

    public List id_0009(class_310 var1, float var2, float var3, String var4) {
        int var24 = -1828510709;
        var24 = Integer.rotateLeft(var24 * 481441181, 14) ^ -986962717;
        var24 = Float.floatToIntBits(var2) ^ var24;
        var24 = Integer.rotateLeft(Float.floatToIntBits(var3) ^ var24, 6);
        int var25 = var24 ^ -595071672;
        if ((var25 ^ var24) != -595071672) {
            int var10000 = (1334102339 ^ var24) - -1603197296;
        }

        ArrayList var5 = new ArrayList();
        float var6 = Math.abs(var2);
        float var7 = Math.abs(var3);
        if (var6 < id_9938(375063820 - -653379521) && var7 < Float.intBitsToFloat(Integer.rotateLeft(-1118360865 ^ -607548231, 9))) {
            return var5;
        }

        if (var6 >= Float.intBitsToFloat(Integer.rotateLeft(-422847539 ^ -2136854101, 13))) {
            this.id_4050.add(id_9939(var6));
            if (this.id_4050.size() > -510954912 + 510954942) {
                this.id_4050.removeFirst();
            }
        }

        if (var7 >= Float.intBitsToFloat(Integer.reverse(607722855) ^ -604745495)) {
            this.id_8296.add(id_9935(var7));
            if (this.id_8296.size() > Integer.rotateLeft(1578574384 ^ 1578574528, 29)) {
                this.id_8296.removeFirst();
            }
        }

        double var8 = (Double)var1.field_1690.method_42495().method_41753();
        if (var8 <= 0.0) {
            return var5;
        }

        float var10 = (float)var8 * Float.intBitsToFloat(-694856299 ^ -376648689) + Float.intBitsToFloat(Integer.rotateLeft(63980451 ^ 1699702213, 9));
        float var11 = var10 * var10 * var10 * Float.intBitsToFloat(id_7623(-652448424 ^ -365995737, 23)) * id_6147(Integer.reverse(1496296454) ^ 1579969792);
        this.id_1400 = var11;
        float var12 = var6 % var11;
        float var13 = var7 % var11;
        float var14 = Math.min(var12, var11 - var12) / var11;
        float var15 = Math.min(var13, var11 - var13) / var11;
        float var16 = id_5775(
            var6 >= Float.intBitsToFloat(-1841903101 ^ -1350957362) ? var14 : 0.0F, var7 >= Float.intBitsToFloat(747160920 + 281282421) ? var15 : 0.0F
        );
        this.id_2068 = var16;
        String var19 = var4;
        byte var20 = -1;
        switch (var19.hashCode()) {
            case -1808119063:
                if (var19.equals("Strict")) {
                    var20 = 1;
                }
                break;
            case 1727163223:
                if (var19.equals("Lenient")) {
                    var20 = 2;
                }
                break;
            case 1838807491:
                if (id_9940(var19, "Polar Enterprise")) {
                    var20 = 0;
                }
        }
        double var17 = switch (var20) {
            case 0 -> id_9127(2727169308663075646L ^ 1906819624862797190L);
            case 1 -> Double.longBitsToDouble(-4243323291247692217L ^ -385842358680047651L);
            case 2 -> id_9941(7089421507218090561L ^ 6751651535165303361L);
            default -> Double.longBitsToDouble(-7285352365653784780L ^ -6546534372813261817L);
        };
        if (var16 > var17 && (var6 > Float.intBitsToFloat(id_0016(-1871320991) ^ -1197171398) || var7 > Float.intBitsToFloat(-1524098466 - 1718937387))) {
            float var26 = class_3532.method_15363(
                (float)(var16 / (var17 * Double.longBitsToDouble(652184637204159251L ^ 5263870655631547155L))),
                Float.intBitsToFloat(-1820719838 ^ -1402757960),
                Float.intBitsToFloat(Integer.reverse(-972402524) ^ 444014791)
            );
            var5.add(
                new Cls_640(
                    id_1775.Cls_512,
                    "POLAR-AIM-D",
                    "Non-GCD Quantization Residual",
                    var26,
                    String.format(
                        "Angle deltas violate mouse"
                            .concat(
                                id_9231(
                                    "룩駡\ud968褘࢛䧆⥘椊肬쇈ꅪ\ue1fc惗ᆧ光ㄥ\uf0b7綪봹鴫ᲇ巕ൟ䴩곞\uedb9蔇",
                                    id_0651(-641154807) ^ -390578502,
                                    217605418 ^ -628329944,
                                    Integer.rotateLeft(-1927969355 ^ 1296498007, 15)
                                )
                            )
                            .concat(".1f%% > Max: %.1f%%, GCD: %.6f)"),
                        id_9942(var16 * Float.intBitsToFloat(Integer.reverse(1837373272) ^ 1478500790)),
                        var17 * Double.longBitsToDouble(2845930901900160980L ^ 7433128597353721812L),
                        var11
                    ),
                    var16,
                    var17,
                    id_9943(
                        "Quantize rotation deltas to exa"
                            .concat(
                                id_9936(
                                    "\udb87ᰮ䱡್池\uec16걼쓥莧搠⑄哄ᎂ鐞\uf438듲목\ufb0f孍᮫䪍쯪譢\uebe3ꫫ䌡͙揘⊀ꌒ팆鏐\uf2a3㌟㼂",
                                    id_0046(968989985 ^ -1325711247, 26),
                                    1106251539 - -1710954865,
                                    1664360035 - -1497186758
                                )
                            ),
                        "ixer / MouseSensitivityQuantizer."
                    )
                )
            );
        }

        if (this.id_4050.size() >= Integer.rotateLeft(-338007008 ^ -337994720, 20)) {
            int var27 = 0;

            for (float var21 : this.id_4050) {
                float var22 = var21 % var11;
                float var23 = Math.min(var22, var11 - var22) / var11;
                if (var23 > Cls_181(808346978 + 231169325)) {
                    var27++;
                }
            }

            double var30 = (double)var27 / this.id_4050.size();
            if (var30 > Double.longBitsToDouble(7793045356398975398L ^ 6025795340961218620L)
                && var30 < id_9944(983891369997761883L ^ 3637702541799928214L)
                && id_9945(var4, "Polar Enterprise")) {
                var5.add(
                    new Cls_640(
                        id_1775.Cls_512,
                        id_9936("糔玴㒍呻ᐷ鏳\ue4deꑑ쐾ρ", id_9946(288030992) ^ 198853317, -1722261061 ^ 975444455, Integer.rotateLeft(1475579808 ^ 1618846629, 3))
                            .concat("D-BREAK"),
                        "Synthetic GCD Break Noise Pattern",
                        Float.intBitsToFloat(Integer.reverse(1573841167) ^ -809469561),
                        String.format(
                            "Detected periodic GCD disruption noise (Break ratio: %.1f%%)",
                            var30 * Double.longBitsToDouble(8801779996066832632L ^ 4215145250566693112L)
                        ),
                        var30,
                        id_6955(4494573344230043880L ^ 136927943470147954L),
                        "Disable synthetic GCD-break noise injection; Polar flags artificial grid deviations."
                    )
                );
            }
        }

        if (this.id_4050.size() >= -411348902 + 411348914) {
            float var28 = this.id_9947(this.id_4050);
            this.id_1448 = var28;
            if (var28 > Float.intBitsToFloat(-1064309916 - -2017577907) && Math.abs(var28 - var11) > var11 * Float.intBitsToFloat(250610249 + 801321194)) {
                var5.add(
                    new Cls_640(
                        id_1775.Cls_512,
                        id_9936("럖\uf777音횝✱朷ߠ", -425153766 + 1327078429, 486998257 ^ 2063044172, id_9948(-1367526507 ^ -1712119920, 3)).concat("IM-D-DERIV"),
                        "Derived Sensit".concat("ivity Mismatch"),
                        Float.intBitsToFloat(104570950 - -956755734),
                        id_5208(
                            "Empirical GCD"
                                .concat(" (%.6f) does no")
                                .concat(
                                    id_9936("\ue52c蔆װ䒓㔝畗闃퓰鴤\udd79巧id_9949㷬ⵍ\uede4貨촅ꈣ", -1488143568 ^ 972905143, 446611319 + -717728820, id_8892(-1496874235 ^ 1141362813, 23))
                                )
                                .concat("tings GCD (%.6f)"),
                            new Object[]{var28, var11}
                        ),
                        var28,
                        var11,
                        "Synchronize rotation".concat(" step math with Minec").concat("raft client mouse ").concat("sensitivity settings.")
                    )
                );
            }
        }

        return var5;
    }

    public void id_5371() {
        int var3 = 0;
        int var1 = -1216336448;
        var1 = Integer.rotateLeft(var1 * -1650282049, 22) ^ -1736951503;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 13);
        int var2 = -871961139 * 300575783 + -832631927 ^ var1;

        while (true) {
            var3 = ((var2 ^ var1) - -832631927) * 1337213847;
            if (var3 == -871961139) {
                int var10000 = Integer.rotateRight(1031936363 ^ var1, 10) + 1998500656;
                if (!Cls_834.id_0021()) {
                    try {
                        var3 -= 3;
                        if ((8440387540787919341L ^ var1 | 1L) == 0L) {
                            throw new NoSuchElementException();
                        }

                        var2 = (int)(1919916865 * 300575783 + -832631927 ^ var1 ^ -6375982106067804902L ^ -6375982106067804902L);
                    } catch (NoSuchElementException var9) {
                        var2 = (int)(1919916865 * 300575783 + -832631927 ^ var1 ^ -5881414518458136085L ^ -5881414518458136085L);
                    }

                    var3 += 5;
                } else {
                    var10000 = (int)(-8441323845960279601L ^ var1 ^ 3760369015625136229L);
                    var2 = (int)(1270733487 * 300575783 + -832631927 ^ var1 ^ 4441623140468183380L ^ 4441623140468183380L);
                    var10000 = (int)(-8699810748500994280L ^ var1 ^ -2513210619464342695L);
                    var2 = (1825089640 * 300575783 + -832631927 ^ var1) + 1070567941 - 1070567941;
                    var3--;
                }
            } else if (var3 != -310613791) {
                if (var3 != -887262127) {
                    switch (var3) {
                        case -1874197181:
                            int var55 = Integer.rotateLeft(1923789412 ^ var1, 17) - -418825897;

                            try {
                                var2 = -871961139 * 300575783 + -832631927 ^ var1;
                            } catch (IllegalStateException var4) {
                                var2 = Integer.reverse(Integer.reverse(-871961139 * 300575783 + -832631927 ^ var1));
                            }

                            var3 -= 4;
                            break;
                        case -1472092481:
                            int var53 = (Integer.rotateLeft(419094265 ^ var1, 6) + 180264802) * 419094265;
                            var53 = (int)(-2717798387333928113L ^ var1 ^ 2087562575745653057L);
                            var2 = (int)(-871961139 * 300575783 + -832631927 ^ var1 ^ 298283607252054167L ^ 298283607252054167L);
                            var3 -= 2;
                            break;
                        case -1428522514:
                            int var51 = (Integer.rotateLeft(904413016 ^ var1, 9) + -1954723101) * 904413017;
                            var2 = -682884371 * 300575783 + -832631927 ^ var1;
                            var51 = Integer.rotateRight(-890627633 ^ var1, 12) - -1766408372;

                            try {
                                var3 -= 3;
                                if ((1813875979999563183L ^ var1 | 1L) == 0L) {
                                    throw new UnsupportedOperationException();
                                }

                                var2 = Integer.reverse(Integer.reverse(-871961139 * 300575783 + -832631927 ^ var1));
                            } catch (UnsupportedOperationException var8) {
                                var2 = -871961139 * 300575783 + -832631927 ^ var1 ^ 605270977 ^ 605270977;
                            }

                            var3--;
                            break;
                        case -807854378:
                            int var48 = (Integer.rotateRight(-1009656009 ^ var1, 11) - -1161320732) * -1009656009;
                            var2 = Integer.reverse(Integer.reverse(-2028783961 * 300575783 + -832631927 ^ var1));
                            var48 = (Integer.rotateRight(-398344366 ^ var1, 16) + 609471017) * -398344365;
                            var2 = 1902277416 * 300575783 + -832631927 ^ var1;
                            var48 = (Integer.rotateRight(-427605225 ^ var1, 15) - -297615612) * -427605225;
                            var2 = (-871961139 * 300575783 + -832631927 ^ var1) + 99665742 - 99665742;
                            var3 += 3;
                            break;
                        case 310732353:
                            int var46 = (Integer.rotateLeft(70332088 ^ var1, 3) + -2041428093) * 70332089;
                            var2 = 2057254994 * 300575783 + -832631927 ^ var1;
                            var46 = (Integer.rotateRight(-883881614 ^ var1, 12) + -1557281783) * -883881613;
                            var2 = -871961139 * 300575783 + -832631927 ^ var1 ^ -1648975703 ^ -1648975703;
                            var3 -= 3;
                            break;
                        case 511704135:
                            int var44 = Integer.rotateRight(1168606178 ^ var1, 11) + 1940297625;
                            var2 = (-1473639399 * 300575783 + -832631927 ^ var1) + 90960582 - 90960582;
                            var44 = (Integer.rotateRight(1505043250 ^ var1, 14) + -515055031) * 1505043251;

                            try {
                                var3 -= 4;
                                var2 = (int)(-871961139 * 300575783 + -832631927 ^ var1 ^ -2649086191899094725L ^ -2649086191899094725L);
                            } catch (NoSuchElementException var5) {
                                var2 = (-871961139 * 300575783 + -832631927 ^ var1) + 1178115987 - 1178115987;
                            }
                            break;
                        case 912607188:
                            int var42 = Integer.rotateRight(-1876043986 ^ var1, 5) - 2045423053;
                            var2 = Integer.reverse(Integer.reverse(1550672492 * 300575783 + -832631927 ^ var1));
                            var42 = Integer.rotateRight(-956148030 ^ var1, 11) + 497426617;
                            var2 = -871961139 * 300575783 + -832631927 ^ var1 ^ 1221884019 ^ 1221884019;
                            var3++;
                            break;
                        case 1825089640:
                            int var41 = (Integer.rotateRight(-1618845354 ^ var1, 6) - 1428646053) * -1618845353;
                            this.id_4050.clear();
                            this.id_8296.clear();
                            this.id_2068 = 0.0F;
                            this.id_1448 = 0.0F;
                            this.id_1400 = 0.0F;
                            return;
                        case 1919916865:
                            int var38 = (Integer.rotateRight(-2012858890 ^ var1, 4) - 2099128325) * -2012858889;
                            Cls_834.id_0022();
                            var2 = Integer.reverse(Integer.reverse(1927196108 * 300575783 + -832631927 ^ var1));
                            var38 = Integer.rotateLeft(1591196173 ^ var1, 14) - -2139281714;
                            var38 = (int)(-7177308234085766321L ^ var1 ^ -3093828795544070885L);
                            var2 = 1825089640 * 300575783 + -832631927 ^ var1;
                            var3 += 5;
                            break;
                        case 2099598562:
                            int var37 = Integer.rotateLeft(-95549240 ^ var1, 18) + 1406185331;
                            var2 = Integer.reverse(Integer.reverse(-871961139 * 300575783 + -832631927 ^ var1));
                            var3 += 3;
                            break;
                        default:
                            int var36 = Integer.rotateRight(1796073230 ^ var1, 16) - -83060243;
                            var2 = (int)(-871961139 * 300575783 + -832631927 ^ var1 ^ 7215400943702200922L ^ 7215400943702200922L);
                    }
                } else {
                    int var56 = Integer.rotateLeft(-1505931740 ^ var1, 7) - 634000791;

                    try {
                        if ((4482789500836774929L ^ var1 | 1L) == 0L) {
                            throw new ArithmeticException();
                        }

                        var2 = -871961139 * 300575783 + -832631927 ^ var1 ^ -1487198869 ^ -1487198869;
                    } catch (ArithmeticException var7) {
                        var2 = (int)(-871961139 * 300575783 + -832631927 ^ var1 ^ 1064603640465840388L ^ 1064603640465840388L);
                    }

                    var3++;
                }
            } else {
                int var57 = (Integer.rotateLeft(-94569807 ^ var1, 18) + 1436547754) * -94569807;
                var57 = (int)(4102309271521520463L ^ var1 ^ 6082255445223398413L);
                var2 = (int)(573923333 * 300575783 + -832631927 ^ var1 ^ -3516086700967938578L ^ -3516086700967938578L);
                var57 = Integer.rotateLeft(-1776766584 ^ var1, 5) + 828055219;

                try {
                    if ((7377203132408783117L ^ var1 | 1L) == 0L) {
                        throw new NoSuchElementException();
                    }

                    var2 = (int)(-871961139 * 300575783 + -832631927 ^ var1 ^ -3202657239859033668L ^ -3202657239859033668L);
                } catch (NoSuchElementException var6) {
                    var2 = -871961139 * 300575783 + -832631927 ^ var1;
                }
            }
        }
    }

    private static String id_9950(String var0, int var1, int var2, int var3) {
        int var4 = -1036159166;
        var4 = Integer.rotateLeft(var4 * -1674888687, 14) ^ -448206550;
        var4 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var4;
        var4 = var2 ^ var4;
        int var5 = var4 ^ 1536275818;
        if ((var5 ^ var4) != 1536275818) {
            int var10000 = (-1716731352 ^ var4) - 353706046;
        }

        return id_9936(var0, var1, var2, var3);
    }

    private static String[] id_6862(String var0) {
        int var5 = id_4026.id_9951(1350833378);
        var5 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var5, 28);
        int var6 = var5 ^ -177309462;
        if ((var6 ^ var5) != -177309462) {
            int var10000 = Integer.rotateLeft(-1511363576 ^ var5, 7) + 465613875;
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

    private static int id_0651(int var0) {
        int var1 = -837752901;
        var1 = Integer.rotateLeft(var1 * -1586840965, 15) ^ 97726448;
        int var2 = var1 ^ -656738825;
        if ((var2 ^ var1) != -656738825) {
            int var10000 = (382341708 ^ var1) - 778555865;
        }

        return Integer.reverse(var0);
    }

    private static int id_8892(int var0, int var1) {
        int var2 = id_4026.id_9951(1659045949);
        int var3 = var2 ^ -910409237;
        if ((var3 ^ var2) != -910409237) {
            int var10000 = (Integer.rotateRight(-1419818538 ^ var2, 8) - -991457243) * -1419818537;
        }

        return Integer.rotateLeft(var0, var1);
    }

    private static int id_9948(int var0, int var1) {
        int var2 = -127376254;
        var2 = Integer.rotateLeft(var2 * -1846605463, 10) ^ -880129714;
        int var3 = var2 ^ -1495482180;
        if ((var3 ^ var2) != -1495482180) {
            int var10000 = (1588896830 ^ var2) + 224755566;
        }

        return Integer.rotateLeft(var0, var1);
    }

    private static int id_7623(int var0, int var1) {
        int var2 = id_4026.id_9951(-84407585);
        var2 = Integer.rotateLeft(var0 ^ var2, 2);
        var2 = Integer.rotateRight(var1 ^ var2, 6);
        int var3 = var2 ^ -1447547096;
        if ((var3 ^ var2) != -1447547096) {
            int var10000 = (Integer.rotateRight(1396712951 ^ var2, 13) - 421672996) * 1396712951;
        }

        return Integer.rotateLeft(var0, var1);
    }

    private static float id_9938(int var0) {
        int var1 = 610648886;
        var1 = Integer.rotateLeft(var1 * 2048529389, 21) ^ -156521304;
        var1 = Integer.rotateRight(var0 ^ var1, 15);
        int var2 = var1 ^ 881903727;
        if ((var2 ^ var1) != 881903727) {
            int var10000 = (284494681 ^ var1) - -1819249113;
        }

        return Float.intBitsToFloat(var0);
    }

    private static float id_6147(int var0) {
        int var1 = -1581185200;
        var1 = Integer.rotateLeft(var1 * -283477709, 27) ^ 938928258;
        var1 = var0 ^ var1;
        int var2 = var1 ^ 252797646;
        if ((var2 ^ var1) != 252797646) {
            int var10000 = (-1362074210 ^ var1) - 2117772006;
        }

        return Float.intBitsToFloat(var0);
    }

    private static float id_5775(float var0, float var1) {
        int var2 = 2030237498;
        var2 = Integer.rotateLeft(var2 * 1326289189, 22) ^ -1207510391;
        int var3 = var2 ^ -513312718;
        if ((var3 ^ var2) != -513312718) {
            int var10000 = (-1738174712 ^ var2) - -2009513186;
        }

        return Math.max(var0, var1);
    }

    private float id_9947(Deque var1) {
        int var5 = id_4026.id_9951(1009111270);
        var5 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var5;
        int var6 = var5 ^ -110400801;
        if ((var6 ^ var5) != -110400801) {
            int var10000 = (Integer.rotateLeft(-984696263 ^ var5, 11) + -387568606) * -984696263;
            var10000 = (int)(575356860477270863L ^ var5 ^ -3064555397966093783L);
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        ArrayList var2 = new ArrayList(var1);
        if (var2.isEmpty()) {
            return 0.0F;
        }

        float var3 = (Float)var2.get(0);

        for (int var4 = 1; var4 < var2.size(); var4++) {
            var3 = this.id_7951(var3, (Float)var2.get(var4));
            if (var3 < Float.intBitsToFloat(Integer.reverse(-128751850) ^ 1345813768)) {
                break;
            }
        }

        return var3;
    }

    private static boolean id_9940(String var0, Object var1) {
        int var2 = 429615931;
        var2 = Integer.rotateLeft(var2 * -1908869455, 28) ^ 579824334;
        var2 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 25);
        int var3 = var2 ^ 2107670921;
        if ((var3 ^ var2) != 2107670921) {
            int var10000 = (1681648306 ^ var2) + 1551846305;
        }

        return var0.equals(var1);
    }

    private static Float id_9939(float var0) {
        int var1 = -585235966;
        var1 = Integer.rotateLeft(var1 * -1637310011, 14) ^ -882079614;
        var1 = Float.floatToIntBits(var0) ^ var1;
        int var2 = var1 ^ 1963391630;
        if ((var2 ^ var1) != 1963391630) {
            int var10000 = (-1474758516 ^ var1) - -1178337736;
        }

        return var0;
    }

    private static String id_9952(String var0, int var1, int var2, int var3) {
        int var4 = -710048710;
        var4 = Integer.rotateLeft(var4 * -1916578895, 6) ^ -1365348997;
        var4 = Integer.rotateRight(var1 ^ var4, 28);
        var4 = Integer.rotateLeft(var2 ^ var4, 4);
        int var5 = var4 ^ 1758559124;
        if ((var5 ^ var4) != 1758559124) {
            int var10000 = (-1115881554 ^ var4) - -457357038;
        }

        return id_9936(var0, var1, var2, var3);
    }

    private static double id_9127(long var0) {
        int var2 = -1647186477;
        var2 = Integer.rotateLeft(var2 * -230303657, 19) ^ 495528598;
        var2 = (int)var0 ^ var2;
        int var3 = var2 ^ -434347625;
        if ((var3 ^ var2) != -434347625) {
            int var10000 = (2077068356 ^ var2) - -1238829406;
        }

        return Double.longBitsToDouble(var0);
    }

    private static double id_9941(long var0) {
        int var2 = 1495649624;
        var2 = Integer.rotateLeft(var2 * 377006553, 20) ^ -1505355458;
        int var3 = var2 ^ -485758839;
        if ((var3 ^ var2) != -485758839) {
            int var10000 = (-1171380783 ^ var2) - 499043204;
        }

        return Double.longBitsToDouble(var0);
    }

    private static String Cls_093(String var0, int var1, int var2, int var3) {
        int var4 = 829957456;
        var4 = Integer.rotateLeft(var4 * 1916428407, 10) ^ -2001338652;
        var4 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var4;
        var4 = var3 ^ var4;
        int var5 = var4 ^ 1998434705;
        if ((var5 ^ var4) != 1998434705) {
            int var10000 = (1181062337 ^ var4) - 1297178223;
        }

        return id_9936(var0, var1, var2, var3);
    }

    private static String id_9231(String var0, int var1, int var2, int var3) {
        int var4 = -960335053;
        var4 = Integer.rotateLeft(var4 * 1740111013, 5) ^ 628262468;
        var4 = Integer.rotateLeft(var1 ^ var4, 7);
        var4 = var3 ^ var4;
        int var5 = var4 ^ -723454518;
        if ((var5 ^ var4) != -723454518) {
            int var10000 = (304252665 ^ var4) + -1792010991;
        }

        return id_9936(var0, var1, var2, var3);
    }

    private float id_7951(float var1, float var2) {
        int var5 = 1884942605;
        var5 = Integer.rotateLeft(var5 * -589853555, 7) ^ 1574552098;
        var5 = Integer.rotateLeft(System.identityHashCode(this) ^ var5, 8);
        var5 = Float.floatToIntBits(var1) ^ var5;
        int var6 = var5 ^ 1811048227;
        if ((var6 ^ var5) != 1811048227) {
            int var10000 = (464229934 ^ var5) - -577972520;
        }

        if (var1 < var2) {
            float var3 = var1;
            var1 = var2;
            var2 = var3;
        }

        int var7 = 0;

        while (Math.abs(var2) > Float.intBitsToFloat(Integer.reverse(-320196551) ^ -1528963040) && var7++ < (Integer.reverse(-109677228) ^ 716074645)) {
            float var4 = var1 % var2;
            var1 = var2;
            var2 = var4;
        }

        return var1;
    }

    private static String id_9936(String var0, int var1, int var2, int var3) {
        try {
            int var6 = 1676207377;
            var6 = Integer.rotateLeft(var6 * 115578467, 24) ^ -563041734;
            var6 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var6;
            var6 = var3 ^ var6;
            int var7 = var6 ^ 540030959;
            if ((var7 ^ var6) != 540030959) {
                int var10000 = (1138283262 ^ var6) - -1570461564;
            }

            if ((715 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var8) {
            throw null;
        }

        if (Cls_834.id_0025()) {
            throw null;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft((var1 ^ var3 ^ -2033607276) + Cls_651 ^ Integer.reverse(var2 + var5 * 1148718593), 27) - id_2941);
        }

        return new String(var4);
    }

    private static CallSite id_5711(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -1563700448;
            var15 = Integer.rotateLeft(var15 * -1039155679, 11) ^ -1344360871;
            var15 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var15, 29);
            var15 = (var2 != null ? System.identityHashCode(var2) : 0) ^ var15;
            int var16 = var15 ^ -273332864;
            if ((var16 ^ var15) != -273332864) {
                int var10000 = (1300141728 ^ var15) - 839177269;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.reverse((var4 ^ id_9933 ^ var1.hashCode() ^ var5 + id_9934 + var8 * -1739328685) + id_9933) ^ id_9934);
            }

            String[] var9 = id_6862(new String(var7));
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

    private static CallSite ruoc6u1tizn(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ q5zjkal3c ^ var1.hashCode()) + var5 + m53vzhqygb + var8 ^ q5zjkal3c, 22) + m53vzhqygb
                );
            }

            String[] var9 = rcmnpo0d2gn8qf(new String(var7));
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
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }

    private static String[] rcmnpo0d2gn8qf(String var0) {
        return var0.split("\u0006\u0019", -1);
    }

    private static int id_0016(int var0) {
        int var1 = 81303865;
        var1 = Integer.rotateLeft(var1 * 520928669, 16) ^ -686885143;
        int var2 = var1 ^ -211291668;
        if ((var2 ^ var1) != -211291668) {
            int var10000 = (-138450731 ^ var1) - -1541222409;
        }

        return Integer.reverse(var0);
    }

    private static String id_9943(String var0, String var1) {
        int var2 = 1245331698;
        var2 = Integer.rotateLeft(var2 * 1407260593, 11) ^ 586204154;
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ -1093974123;
        if ((var3 ^ var2) != -1093974123) {
            int var10000 = (-185530521 ^ var2) - -1332244828;
        }

        return var0.concat(var1);
    }

    private static String Cls_688(String var0, int var1, int var2, int var3) {
        int var4 = 599324529;
        var4 = Integer.rotateLeft(var4 * -1568327361, 22) ^ -92225994;
        var4 = var1 ^ var4;
        var4 = var2 ^ var4;
        int var5 = var4 ^ 1299517122;
        if ((var5 ^ var4) != 1299517122) {
            int var10000 = (1858992563 ^ var4) - -755254402;
        }

        return id_9936(var0, var1, var2, var3);
    }

    private static boolean id_9945(String var0, Object var1) {
        int var2 = id_4026.id_9951(-689384080);
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        int var3 = var2 ^ -947031404;
        if ((var3 ^ var2) != -947031404) {
            int var10000 = Integer.rotateLeft(291874788 ^ var2, 5) - 531428311;
        }

        return var0.equals(var1);
    }

    private static String id_5208(String var0, Object[] var1) {
        int var2 = 1615055916;
        var2 = Integer.rotateLeft(var2 * 1066662927, 9) ^ 599667070;
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        int var3 = var2 ^ -2004420419;
        if ((var3 ^ var2) != -2004420419) {
            int var10000 = (-389729135 ^ var2) - -1770479054;
        }

        return String.format(var0, var1);
    }

    private static String id_9953(String var0, int var1, int var2, int var3) {
        int var4 = id_4026.id_9951(-1463743922);
        var4 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var4;
        int var5 = var4 ^ -952328925;
        if ((var5 ^ var4) != -952328925) {
            int var10000 = Integer.rotateLeft(1878890349 ^ var4, 16) - -1810696850;
            var10000 = (int)(-5958480765559444657L ^ var4 ^ -8083817182670555313L);
        }

        return id_9936(var0, var1, var2, var3);
    }

    private static int id_9946(int var0) {
        int var1 = 981852103;
        var1 = Integer.rotateLeft(var1 * 1603838339, 8) ^ -1298548713;
        int var2 = var1 ^ -2108876544;
        if ((var2 ^ var1) != -2108876544) {
            int var10000 = (-1194801465 ^ var1) + -464915679;
        }

        return Integer.reverse(var0);
    }

    private static double id_6955(long var0) {
        int var2 = 197392380;
        var2 = Integer.rotateLeft(var2 * 804861293, 15) ^ 1285124441;
        int var3 = var2 ^ -1762921870;
        if ((var3 ^ var2) != -1762921870) {
            int var10000 = (-1658321522 ^ var2) + 1915462994;
        }

        return Double.longBitsToDouble(var0);
    }

    private static double id_9944(long var0) {
        int var2 = -1267148144;
        var2 = Integer.rotateLeft(var2 * -263476553, 5) ^ 1967094189;
        var2 = Integer.rotateRight((int)var0 ^ var2, 12);
        int var3 = var2 ^ -1371528965;
        if ((var3 ^ var2) != -1371528965) {
            int var10000 = (439941739 ^ var2) - -1240660423;
        }

        return Double.longBitsToDouble(var0);
    }

    private static String id_9954(String var0, int var1, int var2, int var3) {
        int var4 = -1018682763;
        var4 = Integer.rotateLeft(var4 * -1384677723, 26) ^ 232247022;
        var4 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var4, 12);
        var4 = var2 ^ var4;
        int var5 = var4 ^ 391863730;
        if ((var5 ^ var4) != 391863730) {
            int var10000 = (-736919609 ^ var4) - 1245550291;
        }

        return id_9936(var0, var1, var2, var3);
    }

    private static float Cls_181(int var0) {
        int var1 = -607855847;
        var1 = Integer.rotateLeft(var1 * -215711091, 16) ^ 226962152;
        int var2 = var1 ^ 1295550007;
        if ((var2 ^ var1) != 1295550007) {
            int var10000 = (-1761845970 ^ var1) - 388020267;
        }

        return Float.intBitsToFloat(var0);
    }

    private static int id_0046(int var0, int var1) {
        int var2 = id_4026.id_9951(-272399474);
        var2 = var0 ^ var2;
        var2 = var1 ^ var2;
        int var3 = var2 ^ -1025038563;
        if ((var3 ^ var2) != -1025038563) {
            int var10000 = (Integer.rotateRight(757376147 ^ var2, 8) + 2077068552) * 757376147;
        }

        return Integer.rotateLeft(var0, var1);
    }

    private static String id_5785(String var0, int var1, int var2, int var3) {
        int var4 = id_4026.id_9951(1523214010);
        var4 = Integer.rotateLeft(var3 ^ var4, 2);
        int var5 = var4 ^ 1016767002;
        if ((var5 ^ var4) != 1016767002) {
            id_4026.id_9955(1716569248, var4);
            int var10000 = (int)(-547260912494805995L ^ var4 ^ -8700336386990121698L);
        }

        return id_9936(var0, var1, var2, var3);
    }

    private static Float id_9942(float var0) {
        int var1 = id_4026.id_9951(1884225767);
        int var2 = var1 ^ -33040239;
        if ((var2 ^ var1) != -33040239) {
            int var10000 = (Integer.rotateRight(-1907828618 ^ var1, 4) - 1060099461) * -1907828617;
        }

        return var0;
    }
}
