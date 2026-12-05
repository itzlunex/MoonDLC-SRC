package us.m0vy.moondlc.m0vyguard;

import com.google.gson.JsonObject;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.NoSuchElementException;

public final class Cls_825 extends Cls_519 {
    private final Cls_095 id_11613;
    private static final int id_8237 = -1335040542;
    private static final int id_11614 = 1193873948;
    private static final int ffspjvms9 = -1415169259;
    private static final int z9f6tp88ip5q = 1142876189;

    public Cls_825(Cls_095 var1, Cls_015 var2) {
        super(var1.getName(), Cls_730.id_10698(var1.id_1934()), var2::visible);
        this.id_11613 = var1;
    }



    private static CallSite h4n5ouord6(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ ffspjvms9 ^ var1.hashCode() ^ var5 + z9f6tp88ip5q + var8 * -406028675) + ffspjvms9) ^ z9f6tp88ip5q
                );
            }

            String[] var9 = l2se8hlfmw(new String(var7));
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

    public void id_10704() {
        int var3 = 0;
        int var1 = 597107160;
        var1 = Integer.rotateLeft(var1 * 1792201461, 11) ^ 261445701;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 5);
        int var2 = (int)((var1 ^ 115654025 ^ -1932916409) + -1932916409 ^ -6898460496813108699L ^ -6898460496813108699L);

        while (true) {
            var3 = var2 - -1932916409 ^ -1932916409 ^ var1;
            if (var3 == 1998872896) {
                int var10000 = (Integer.rotateLeft(1671335256 ^ var1, 15) + 345029859) * 1671335257;

                try {
                    var3 += 3;
                    var2 = Integer.reverse(Integer.reverse((var1 ^ 115654025 ^ -1932916409) + -1932916409));
                } catch (NoSuchElementException var5) {
                    var2 = (var1 ^ 115654025 ^ -1932916409) + -1932916409;
                }

                var3++;
            } else if (var3 != -2018949983) {
                int var34 = Integer.rotateLeft(1295084941 ^ var1, 12) - 1566171982;
                var34 = (int)(-8105419742986835121L ^ var1 ^ 8795674220714046166L);
                if (var3 != 115654025) {
                    switch (var3) {
                        case -2071266505:
                            var34 = Integer.rotateRight(-1548581201 ^ var1, 7) - -688132500;
                            var2 = Integer.reverse(Integer.reverse((var1 ^ 1476845795 ^ -1932916409) + -1932916409));
                            var34 = Integer.rotateLeft(2035882764 ^ var1, 18) - -1238899281;
                            var34 = (int)(-9135321747421024741L ^ var1 ^ 6916381758779862944L);
                            var2 = (var1 ^ 115654025 ^ -1932916409) + -1932916409 ^ 1545498496 ^ 1545498496;
                            break;
                        case -2027418705:
                            var34 = (Integer.rotateLeft(-1875011215 ^ var1, 5) + 2077438954) * -1875011215;
                            var34 = (int)(5949034433005022031L ^ var1 ^ -7788831407077783345L);

                            try {
                                if ((-5188436107304204135L ^ var1 | 1L) == 0L) {
                                    throw new IllegalArgumentException();
                                }

                                var2 = (int)((var1 ^ 115654025 ^ -1932916409) + -1932916409 ^ 4822240600566974042L ^ 4822240600566974042L);
                            } catch (IllegalArgumentException var4) {
                                var2 = (var1 ^ 115654025 ^ -1932916409) + -1932916409 ^ 417501681 ^ 417501681;
                            }

                            var3 += 3;
                            break;
                        case -1761349781:
                            var34 = (Integer.rotateRight(589076127 ^ var1, 7) - 1154735228) * 589076127;
                            var2 = Integer.reverse(Integer.reverse((var1 ^ -698248451 ^ -1932916409) + -1932916409));
                            var34 = Integer.rotateLeft(-473573535 ^ var1, 15) + -1722633222;
                            var34 = (int)(2411529562192407375L ^ var1 ^ 1137303054370598719L);

                            try {
                                var2 = (var1 ^ 115654025 ^ -1932916409) + -1932916409;
                            } catch (IllegalArgumentException var6) {
                                var2 = (int)((var1 ^ 115654025 ^ -1932916409) + -1932916409 ^ 2317429389622258711L ^ 2317429389622258711L);
                            }

                            var3 += 2;
                            break;
                        case -325587555:
                            var34 = (Integer.rotateLeft(-859029640 ^ var1, 12) + -786870589) * -859029639;

                            try {
                                var3 -= 3;
                                if ((-8662760586321426665L ^ var1 | 1L) == 0L) {
                                    throw new IllegalArgumentException();
                                }

                                var2 = (var1 ^ 115654025 ^ -1932916409) + -1932916409;
                            } catch (IllegalArgumentException var7) {
                                var2 = Integer.reverse(Integer.reverse((var1 ^ 115654025 ^ -1932916409) + -1932916409));
                            }
                            break;
                        case -302234882:
                            var34 = Integer.rotateLeft(-29728992 ^ var1, 18) + -848354277;
                            super.id_8524(Cls_730.id_10698(this.id_11613.id_1934()));
                            return;
                        case 985726171:
                            var34 = (Integer.rotateLeft(-988896079 ^ var1, 11) + -517762902) * -988896079;
                            var34 = (int)(557332050967063375L ^ var1 ^ -1699964710872833367L);
                            Cls_834.id_0022();
                            throw null;
                        case 1147095676:
                            var34 = (Integer.rotateLeft(216408564 ^ var1, 4) - -1808024633) * 216408565;
                            var2 = (var1 ^ 1922052133 ^ -1932916409) + -1932916409 ^ -1212098097 ^ -1212098097;
                            var34 = Integer.rotateRight(1878306310 ^ var1, 16) - -1828802059;
                            var2 = (int)((var1 ^ 115654025 ^ -1932916409) + -1932916409 ^ 147143839909043156L ^ 147143839909043156L);
                            var34 = Integer.rotateRight(-336385854 ^ var1, 16) + -1764782407;
                            break;
                        case 1403881680:
                            var34 = (Integer.rotateRight(1642194590 ^ var1, 15) - -558330787) * 1642194591;
                            var2 = (int)((var1 ^ -804748810 ^ -1932916409) + -1932916409 ^ 9015556372775948880L ^ 9015556372775948880L);
                            var34 = (Integer.rotateRight(1317986775 ^ var1, 12) - -2018838460) * 1317986775;

                            try {
                                var3 += 4;
                                var2 = (int)((var1 ^ 115654025 ^ -1932916409) + -1932916409 ^ -557916169663790439L ^ -557916169663790439L);
                            } catch (IllegalStateException var8) {
                                var2 = Integer.reverse(Integer.reverse((var1 ^ 115654025 ^ -1932916409) + -1932916409));
                            }

                            var3--;
                            break;
                        case 1478604976:
                            var34 = (Integer.rotateRight(-2018302541 ^ var1, 3) + 1930375144) * -2018302541;
                            var2 = (var1 ^ -2050222033 ^ -1932916409) + -1932916409;
                            var34 = (Integer.rotateRight(-1434373581 ^ var1, 8) + -1442663576) * -1434373581;
                            var2 = Integer.reverse(Integer.reverse((var1 ^ -632520987 ^ -1932916409) + -1932916409));
                            var34 = Integer.rotateRight(-1455670229 ^ var1, 8) + -2102859664;
                            var2 = (var1 ^ 115654025 ^ -1932916409) + -1932916409;
                            var3 -= 3;
                            break;
                        case 2084525636:
                            var34 = Integer.rotateLeft(660678945 ^ var1, 7) + -920544710;
                            var34 = (int)(-1886015263941006513L ^ var1 ^ -916338375710448010L);
                            var2 = (var1 ^ -330796180 ^ -1932916409) + -1932916409 + -747967266 - -747967266;
                            var34 = (Integer.rotateRight(21598463 ^ var1, 3) - 742796828) * 21598463;
                            var2 = (var1 ^ -46735243 ^ -1932916409) + -1932916409 ^ 1898804317 ^ 1898804317;
                            var34 = (Integer.rotateRight(-1896415269 ^ var1, 4) + 1413913280) * -1896415269;
                            var2 = (var1 ^ 115654025 ^ -1932916409) + -1932916409;
                            var3 += 3;
                            break;
                        default:
                            var34 = Integer.rotateLeft(1765792588 ^ var1, 16) - -1021760145;
                            var2 = (var1 ^ 115654025 ^ -1932916409) + -1932916409 ^ 415258756 ^ 415258756;
                    }
                } else {
                    var34 = (Integer.rotateLeft(-2056239175 ^ var1, 3) + 754339490) * -2056239175;
                    var34 = (int)(5170952075987970895L ^ var1 ^ 3348570471409459796L);
                    if (Cls_834.id_0021()) {
                        var2 = (int)((var1 ^ -2037632435 ^ -1932916409) + -1932916409 ^ 7182485565368180305L ^ 7182485565368180305L);
                        var34 = Integer.rotateLeft(745345096 ^ var1, 8) + 1704105971;
                        var2 = (var1 ^ -302234882 ^ -1932916409) + -1932916409;
                        var3 -= 4;
                    } else {
                        try {
                            if ((-7310142058989312803L ^ var1 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var2 = (var1 ^ 985726171 ^ -1932916409) + -1932916409 ^ 1677835246 ^ 1677835246;
                        } catch (IllegalStateException var9) {
                            var2 = (var1 ^ 985726171 ^ -1932916409) + -1932916409 + 1224969099 - 1224969099;
                        }

                        var3--;
                    }
                }
            } else {
                int var64 = Integer.rotateRight(653258502 ^ var1, 7) - -1150578443;
                var2 = (var1 ^ -1641197122 ^ -1932916409) + -1932916409 + -1766389346 - -1766389346;
                var64 = Integer.rotateLeft(-1627669984 ^ var1, 6) + 1155082523;
                var2 = (int)((var1 ^ -504688733 ^ -1932916409) + -1932916409 ^ 1498210807083980309L ^ 1498210807083980309L);
                var64 = Integer.rotateRight(1774831494 ^ var1, 16) - -741554059;
                var2 = (var1 ^ 115654025 ^ -1932916409) + -1932916409;
                var3 += 4;
            }
        }
    }

    private static String[] id_11615(String var0) {
        int var5 = -1374456963;
        var5 = Integer.rotateLeft(var5 * 212361241, 9) ^ 1746757203;
        int var6 = var5 ^ -390827835;
        if ((var6 ^ var5) != -390827835) {
            int var10000 = (1185350584 ^ var5) - 944205653;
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

    private static String[] l2se8hlfmw(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static int id_5534(Integer var0) {
        int var1 = 1855509517;
        var1 = Integer.rotateLeft(var1 * 1871366019, 13) ^ 212744968;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 1087571832;
        if ((var2 ^ var1) != 1087571832) {
            int var10000 = (776721269 ^ var1) + 1161175669;
        }

        return Cls_730.id_10698(var0);
    }

    @Override
    public String id_6886() {
        int var1 = 1766516952;
        var1 = Integer.rotateLeft(var1 * 855268959, 9) ^ 2103802923;
        int var2 = var1 ^ 797184516;
        if ((var2 ^ var1) != 797184516) {
            int var10000 = (1187969756 ^ var1) - 754168103;
        }

        return id_4971(this.id_6958());
    }

    @Override
    public void id_1210(JsonObject var1) {
        int var2 = id_3041.id_11616(-865812891);
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ -772297581;
        if ((var3 ^ var2) != -772297581) {
            int var10000 = (Integer.rotateRight(496177910 ^ var2, 6) - -1725109499) * 496177911;
        }
    }

    @Override
    public void id_1218(JsonObject var1) {
        int var2 = -195790563;
        var2 = Integer.rotateLeft(var2 * -1870082113, 8) ^ -1206358318;
        var2 = Integer.rotateLeft(System.identityHashCode(this) ^ var2, 19);
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ 708371826;
        if ((var3 ^ var2) != 708371826) {
            int var10000 = (-563307409 ^ var2) + 2129860503;
        }
    }

    @Override
    public void id_8524(int var1) {
        int var2 = 1030230417;
        var2 = Integer.rotateLeft(var2 * -924019457, 27) ^ -2099734302;
        var2 = System.identityHashCode(this) ^ var2;
        var2 = Integer.rotateLeft(var1 ^ var2, 20);
        int var3 = var2 ^ 862898243;
        if ((var3 ^ var2) != 862898243) {
            int var10000 = (235330002 ^ var2) + 1504484815;
        }

        id_5132(this.id_11613, Cls_730.id_2341(var1));
        super.id_8524(var1);
    }

    private static CallSite id_11478(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -526178736;
            var15 = Integer.rotateLeft(var15 * -1116666869, 9) ^ 510861999;
            var15 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var15, 13);
            var15 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var15, 22);
            int var16 = var15 ^ -1935461456;
            if ((var16 ^ var15) != -1935461456) {
                int var10000 = (1811944928 ^ var15) - 1776939022;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateLeft(var4 ^ id_8237 ^ var1.hashCode() ^ var5 + id_11614 ^ var8 * 1321289191 ^ id_8237, 21) ^ id_11614);
            }

            String[] var9 = id_11615(new String(var7));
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

    @Override
    public int id_6958() {
        int var1 = 391710819;
        var1 = Integer.rotateLeft(var1 * -1240940869, 25) ^ 953258813;
        int var2 = var1 ^ -1700288775;
        if ((var2 ^ var1) != -1700288775) {
            int var10000 = (-1912688998 ^ var1) + 1094532419;
        }

        return id_5534(this.id_11613.id_1934());
    }

    private static String id_4971(int var0) {
        int var1 = id_3041.id_11616(-2106761490);
        var1 = Integer.rotateRight(var0 ^ var1, 22);
        int var2 = var1 ^ 2031376934;
        if ((var2 ^ var1) != 2031376934) {
            int var10000 = Integer.rotateLeft(-75955000 ^ var1, 18) + 2013606771;
        }

        return Cls_322.getKeyName(var0);
    }

    private static void id_5132(Cls_095 var0, int var1) {
        int var2 = 664179169;
        var2 = Integer.rotateLeft(var2 * 1974392539, 13) ^ -317105002;
        var2 = Integer.rotateLeft(var1 ^ var2, 2);
        int var3 = var2 ^ 58295715;
        if ((var3 ^ var2) != 58295715) {
            int var10000 = (619648066 ^ var2) - -1599907634;
        }

        var0.id_0887(var1);
    }
}
