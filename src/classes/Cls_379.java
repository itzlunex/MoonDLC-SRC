package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.Locale;
import java.util.function.Consumer;
import net.minecraft.class_2561;

public final class Cls_379 {
    private final Cls_209 id_6473 = Cls_209.id_4223();
    private static final int id_6474 = -2019545937;
    private static final int id_6475 = 1928054873;
    private static final int id_1705 = 1466543156;
    private static final int id_6476 = 869909824;
    private static final int nwbc2q8otlf = 491807838;
    private static final int v6ho8gk1 = -1572566446;



    private static boolean id_6477() {
        int var0 = 1100393589;
        var0 = Integer.rotateLeft(var0 * 432789717, 11) ^ -978611528;
        int var1 = var0 ^ -852981895;
        if ((var1 ^ var0) != -852981895) {
            int var10000 = (-1933694196 ^ var0) - -587036382;
        }

        return Cls_834.id_0025();
    }

    public Cls_046 id_6478() {
        try {
            int var1 = -302158263;
            var1 = Integer.rotateLeft(var1 * -1703299925, 9) ^ -1987053331;
            var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 25);
            int var2 = var1 ^ 777360621;
            if ((var2 ^ var1) != 777360621) {
                int var10000 = (-1012335964 ^ var1) - -1328513337;
            }

            if ((125 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        if (id_6477()) {
            throw null;
        }

        this.id_6473.id_4192();
        return id_6479(
                id_6480(
                    Cls_104.id_2195("neuro"),
                    id_6481(
                        "쀡\u0ff1畞ꃉ\u0fbd뀔竪⬮햋骸䀇\uf5ff덮泆▢큚誂䅪\uffc9뛶搏ᾌ텨賋㾨\uf45cꪑ捦\ue9d2㋸簭㦏፲壆ꆳ\uec23튋攰⿸\uf657령侍ᔵ\ud8cc湈㠼\uf290荮䗪ቋꠣ",
                        1050539479 + 1990942558,
                        id_6482(-1858288402) ^ 1167254250,
                        Integer.rotateLeft(493710028 ^ 1450451232, 12)
                    )
                ),
                "action",
                p -> id_2758((Cls_142)p)
            )
            .id_0855(this::id_6483)
            .id_0839();
    }

    private void id_6483(Cls_041 var1) {
        try {
            int var6 = 1568782101;
            var6 = Integer.rotateLeft(var6 * -60286843, 25) ^ -782897366;
            var6 = Integer.rotateLeft(System.identityHashCode(this) ^ var6, 24);
            var6 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var6, 20);
            int var7 = var6 ^ -2034596263;
            if ((var7 ^ var6) != -2034596263) {
                int var10000 = (-616877748 ^ var6) + 1593728211;
            }

            if ((405 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var8) {
            throw null;
        }

        if (!id_6484()) {
            id_6485();
            throw null;
        }

        String var2 = ((String)var1.arguments().getFirst()).toLowerCase(Locale.ROOT);
        String var4 = var2;
        byte var5 = -1;
        switch (id_6486(var4)) {
            case -934908847:
                if (var4.equals("record")) {
                    var5 = 0;
                }
                break;
            case -892481550:
                if (id_6487(var4, "status")) {
                    var5 = 3;
                }
                break;
            case 3443508:
                if (var4.equals("play")) {
                    var5 = 4;
                }
                break;
            case 3540994:
                if (var4.equals("stop")) {
                    var5 = 1;
                }
                break;
            case 94746189:
                if (var4.equals("clear")) {
                    var5 = 2;
                }
        }
        String var3 = switch (var5) {
            case 0 -> this.id_6473.id_4215();
            case 1 -> this.id_6473.id_4227();
            case 2 -> this.id_6473.id_4207();
            case 3 -> this.id_6473.id_0005();
            case 4 -> id_6488(this.id_6473);
            default -> throw new IllegalArgumentException("Unsupported Neuro action: " + var2);
        };
        id_6489(id_6311(var3));
    }

    private static int id_6486(String var0) {
        int var1 = -1707588609;
        var1 = Integer.rotateLeft(var1 * -1541754401, 16) ^ -593029037;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -841463805;
        if ((var2 ^ var1) != -841463805) {
            int var10000 = (1474300924 ^ var1) + 1749997672;
        }

        return var0.hashCode();
    }

    private static String id_6481(String var0, int var1, int var2, int var3) {
        try {
            int var6 = -986208684;
            var6 = Integer.rotateLeft(var6 * -1469529863, 6) ^ -1496208726;
            var6 = Integer.rotateRight(var3 ^ var6, 14);
            int var7 = var6 ^ 1388088252;
            if ((var7 ^ var6) != 1388088252) {
                int var10000 = (-1752486424 ^ var6) + -1264112211;
            }

            if ((689 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var8) {
            throw null;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ 1452564583 ^ var2 - var5) + id_6475, 25) ^ id_6474 + var5 * 1925297689);
        }

        return new String(var4);
    }

    private static boolean id_6484() {
        int var0 = 1925112244;
        var0 = Integer.rotateLeft(var0 * 1104310877, 13) ^ 247391898;
        int var1 = var0 ^ 838233245;
        if ((var1 ^ var0) != 838233245) {
            int var10000 = (1128828201 ^ var0) + 1198134513;
        }

        return Cls_834.id_0021();
    }

    private static CallSite g237dv1xe(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateLeft(var4 ^ nwbc2q8otlf ^ var1.hashCode() ^ var5 + v6ho8gk1 ^ var8 * -1710011173 ^ nwbc2q8otlf, 9) ^ v6ho8gk1
                );
            }

            String[] var9 = fqrre435h3ej(new String(var7));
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

    private static int id_6482(int var0) {
        int var1 = -185839224;
        var1 = Integer.rotateLeft(var1 * -799522267, 3) ^ -1514803509;
        var1 = var0 ^ var1;
        int var2 = var1 ^ -898863585;
        if ((var2 ^ var1) != -898863585) {
            int var10000 = (1048592279 ^ var1) - -1305510836;
        }

        return Integer.reverse(var0);
    }

    private static String id_6490(String var0, int var1, int var2, int var3) {
        int var4 = -2110542037;
        var4 = Integer.rotateLeft(var4 * 1021178109, 9) ^ -1936831681;
        int var5 = var4 ^ 1656924972;
        if ((var5 ^ var4) != 1656924972) {
            int var10000 = (-521075705 ^ var4) + 1948932109;
        }

        return id_6481(var0, var1, var2, var3);
    }

    private static void id_6485() {
        int var0 = 1157890557;
        var0 = Integer.rotateLeft(var0 * -1257051267, 19) ^ -2077577618;
        int var1 = var0 ^ -383257213;
        if ((var1 ^ var0) != -383257213) {
            int var10000 = (-1406929794 ^ var0) - 1356235862;
        }

        Cls_834.id_0022();
    }

    private static String id_6488(Cls_209 var0) {
        int var1 = 1187736803;
        var1 = Integer.rotateLeft(var1 * -1124043125, 13) ^ -1799986530;
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 17);
        int var2 = var1 ^ -2093680110;
        if ((var2 ^ var1) != -2093680110) {
            int var10000 = (-973105423 ^ var1) - 1394184396;
        }

        return var0.id_4229();
    }

    private static boolean id_6487(String var0, Object var1) {
        int var2 = -1540835294;
        var2 = Integer.rotateLeft(var2 * 491822935, 24) ^ -1653257053;
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ 987954704;
        if ((var3 ^ var2) != 987954704) {
            int var10000 = (-1630910926 ^ var2) + -1006735354;
        }

        return var0.equals(var1);
    }

    private static void id_6489(class_2561 var0) {
        int var1 = Cls_579.id_6491(1253904577);
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 1154993593;
        if ((var2 ^ var1) != 1154993593) {
            int var10000 = (Integer.rotateLeft(241884536 ^ var1, 4) + -1018269501) * 241884537;
        }

        id_0847.id_0848(var0);
    }

    private static String[] id_6492(String var0) {
        int var5 = 630495228;
        var5 = Integer.rotateLeft(var5 * -1686295447, 3) ^ -107341616;
        var5 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var5;
        int var6 = var5 ^ 1080819436;
        if ((var6 ^ var5) != 1080819436) {
            int var10000 = (1711237392 ^ var5) - 121629691;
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

    private static Cls_104 id_6480(Cls_104 var0, String var1) {
        int var2 = Cls_579.id_6491(-159413421);
        int var3 = var2 ^ -720979139;
        if ((var3 ^ var2) != -720979139) {
            int var10000 = Integer.rotateRight(595144814 ^ var2, 7) - 1342864525;
        }

        return var0.WaypointsModule(var1);
    }

    private static String id_6493(String var0, int var1, int var2, int var3) {
        int var4 = 1721314538;
        var4 = Integer.rotateLeft(var4 * 856383581, 14) ^ 568580123;
        var4 = Integer.rotateLeft(var1 ^ var4, 26);
        var4 = Integer.rotateRight(var2 ^ var4, 3);
        int var5 = var4 ^ 147641207;
        if ((var5 ^ var4) != 147641207) {
            int var10000 = (1851129757 ^ var4) + 2032695713;
        }

        return id_6481(var0, var1, var2, var3);
    }

    private static Cls_104 id_6479(Cls_104 var0, String var1, Consumer var2) {
        int var3 = Cls_579.id_6491(1799837195);
        var3 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var3;
        var3 = Integer.rotateRight((var2 != null ? System.identityHashCode(var2) : 0) ^ var3, 26);
        int var4 = var3 ^ 1612649671;
        if ((var4 ^ var3) != 1612649671) {
            int var10000 = Integer.rotateLeft(190333644 ^ var3, 4) - 1678620143;
        }

        return var0.id_0854(var1, var2);
    }

    private static CallSite id_6494(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 1841955015;
            var15 = Integer.rotateLeft(var15 * -1248139425, 3) ^ 1085193349;
            var15 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var15, 20);
            var15 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var15;
            int var16 = var15 ^ 1462783156;
            if ((var16 ^ var15) != 1462783156) {
                int var10000 = (989482099 ^ var15) + -2017214140;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.reverse((var4 ^ id_1705 ^ var1.hashCode() ^ var5 + id_6476 + var8 * -1610058697) + id_1705) ^ id_6476);
            }

            String[] var9 = id_6492(new String(var7));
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
        } catch (Throwable var17) {
            throw new BootstrapMethodError(var17);
        }
    }

    private static void id_2758(Cls_142 var0) {
        int var3 = 0;
        int var1 = 1618290884;
        var1 = Integer.rotateLeft(var1 * -926171325, 11) ^ -533166613;
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 21);
        int var2 = Integer.reverse(Integer.reverse((var1 ^ 429054454 ^ -1397801834) + -1397801834));

        while (true) {
            switch (var2 - -1397801834 ^ -1397801834 ^ var1) {
                case 429054453:
                    int var43 = Integer.rotateLeft(1693748224 ^ var1, 15) + 1039831867;
                    throw null;
                case 429054454:
                    int var41 = Integer.rotateRight(-1227139354 ^ var1, 9) - 686630165;
                    if (!Cls_834.id_0025()) {
                        try {
                            var3 -= 5;
                            if ((-3951142665816659125L ^ var1 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var2 = (var1 ^ 429054455 ^ -1397801834) + -1397801834;
                        } catch (ArithmeticException var7) {
                            var2 = Integer.reverse(Integer.reverse((var1 ^ 429054455 ^ -1397801834) + -1397801834));
                        }

                        var3 += 4;
                    } else {
                        var2 = (var1 ^ 2107595865 ^ -1397801834) + -1397801834 ^ 1181269199 ^ 1181269199;
                        var41 = Integer.rotateRight(172473827 ^ var1, 4) + 1124965816;
                        var2 = (int)((var1 ^ 429054453 ^ -1397801834) + -1397801834 ^ -5935263219766235696L ^ -5935263219766235696L);
                        var3 -= 5;
                    }
                    break;
                case 429054455:
                    int var40 = (Integer.rotateRight(2061945202 ^ var1, 18) + -430963703) * 2061945203;
                    var0.id_0831("record", "stop", "clear", "status", "play");
                    return;
                case 429054456:
                    int var38 = (Integer.rotateLeft(1601124765 ^ var1, 14) - -1831495362) * 1601124765;
                    var38 = (int)(-7071329125782983857L ^ var1 ^ -3300994378403113366L);

                    try {
                        var2 = (int)((var1 ^ 429054454 ^ -1397801834) + -1397801834 ^ 4064915020694332795L ^ 4064915020694332795L);
                    } catch (ArithmeticException var6) {
                        var2 = (var1 ^ 429054454 ^ -1397801834) + -1397801834 + 1977781489 - 1977781489;
                    }

                    var3 += 2;
                    break;
                case 429054457:
                    int var35 = (Integer.rotateRight(945877758 ^ var1, 10) - -669316099) * 945877759;
                    var2 = Integer.reverse(Integer.reverse((var1 ^ -1579046119 ^ -1397801834) + -1397801834));
                    var35 = (Integer.rotateLeft(363256985 ^ var1, 5) + -1550690878) * 363256985;
                    var35 = (int)(-2948605806652363953L ^ var1 ^ 1745289004065489913L);
                    var2 = (int)((var1 ^ 429054454 ^ -1397801834) + -1397801834 ^ -11731576665947118L ^ -11731576665947118L);
                    var3 -= 4;
                    break;
                case 429054458:
                    int var33 = (Integer.rotateRight(-1663715758 ^ var1, 6) + 37663529) * -1663715757;
                    var2 = (int)((var1 ^ -1603745952 ^ -1397801834) + -1397801834 ^ 3886633252605882397L ^ 3886633252605882397L);
                    var33 = (Integer.rotateRight(-125133797 ^ var1, 18) + 489064064) * -125133797;

                    try {
                        var2 = (var1 ^ 429054454 ^ -1397801834) + -1397801834 ^ -1080539401 ^ -1080539401;
                    } catch (UnsupportedOperationException var5) {
                        var2 = Integer.reverse(Integer.reverse((var1 ^ 429054454 ^ -1397801834) + -1397801834));
                    }

                    var3++;
                    break;
                case 429054459:
                    int var30 = Integer.rotateRight(-614406550 ^ var1, 14) + -1793489391;
                    var30 = (int)(-4048330960440009069L ^ var1 ^ 2130571167474393715L);
                    var2 = (int)((var1 ^ 872759102 ^ -1397801834) + -1397801834 ^ 7513168768739762676L ^ 7513168768739762676L);
                    var30 = (int)(6489678054663779332L ^ var1 ^ 1364002929730591182L);
                    var2 = (int)((var1 ^ 429054454 ^ -1397801834) + -1397801834 ^ -5251871554666838747L ^ -5251871554666838747L);
                    break;
                case 429054460:
                    int var28 = (Integer.rotateLeft(-652218596 ^ var1, 14) - 1329304479) * -652218595;
                    var2 = (var1 ^ 1143832312 ^ -1397801834) + -1397801834 + 144019388 - 144019388;
                    var28 = (Integer.rotateRight(552906163 ^ var1, 7) + 33466344) * 552906163;
                    var2 = (var1 ^ 429054454 ^ -1397801834) + -1397801834 + -325551153 - -325551153;
                    var3 -= 5;
                    break;
                case 429054461:
                    int var26 = Integer.rotateRight(-860150333 ^ var1, 12) + -821612072;
                    var26 = (int)(-839578227483780321L ^ var1 ^ -8257059743204883101L);
                    var2 = Integer.reverse(Integer.reverse((var1 ^ 429054454 ^ -1397801834) + -1397801834));
                    var3++;
                    break;
                case 429054462:
                    int var24 = (Integer.rotateLeft(-1514457616 ^ var1, 7) + 369698635) * -1514457615;
                    var2 = Integer.reverse(Integer.reverse((var1 ^ 429054454 ^ -1397801834) + -1397801834));
                    var24 = Integer.rotateRight(-1973628026 ^ var1, 4) - -979682187;
                    break;
                case 429054463:
                    int var21 = Integer.rotateRight(-306396506 ^ var1, 16) - -835112619;
                    var2 = Integer.reverse(Integer.reverse((var1 ^ 1851635144 ^ -1397801834) + -1397801834));
                    var21 = (Integer.rotateRight(184454235 ^ var1, 4) + 1496358464) * 184454235;
                    var2 = Integer.reverse(Integer.reverse((var1 ^ 429054454 ^ -1397801834) + -1397801834));
                    var21 = Integer.rotateRight(-364436117 ^ var1, 16) + 1660626736;
                    var3 -= 2;
                    break;
                case 429054464:
                    int var19 = Integer.rotateLeft(2114098053 ^ var1, 18) - 1185774678;
                    var19 = (int)(-4850308937526482097L ^ var1 ^ -8790882324167732047L);
                    var2 = (var1 ^ 429054454 ^ -1397801834) + -1397801834 ^ 18015718 ^ 18015718;
                    var3--;
                    break;
                case 429054465:
                    int var17 = (Integer.rotateLeft(1095300029 ^ var1, 11) - -332192994) * 1095300029;
                    var17 = (int)(-8936727705557865649L ^ var1 ^ 5075700928506014245L);

                    try {
                        var3 += 2;
                        if ((3335398597068016013L ^ var1 | 1L) == 0L) {
                            throw new ArithmeticException();
                        }

                        var2 = (int)((var1 ^ 429054454 ^ -1397801834) + -1397801834 ^ 3403428375155915776L ^ 3403428375155915776L);
                    } catch (ArithmeticException var4) {
                        var2 = (var1 ^ 429054454 ^ -1397801834) + -1397801834 ^ 1138950284 ^ 1138950284;
                    }

                    var3 -= 5;
                    break;
                default:
                    int var10000 = (Integer.rotateLeft(-519576619 ^ var1, 15) - 1146238470) * -519576619;
                    var10000 = (int)(2573048421608123215L ^ var1 ^ 7395054736601901755L);
                    var2 = (var1 ^ 429054454 ^ -1397801834) + -1397801834;
            }
        }
    }

    private static class_2561 id_6311(String var0) {
        int var1 = Cls_579.id_6491(1127586672);
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 263872091;
        if ((var2 ^ var1) != 263872091) {
            int var10000 = Integer.rotateRight(1284490539 ^ var1, 12) + 1237745520;
        }

        return class_2561.method_30163(var0);
    }

    private static String[] fqrre435h3ej(String var0) {
        return var0.split("\u0002\u001a", -1);
    }
}
