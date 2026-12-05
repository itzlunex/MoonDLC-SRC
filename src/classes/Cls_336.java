package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.NoSuchElementException;
import java.util.Random;

public class Cls_336 {
    private final int[] id_4400 = new int[1300522293 ^ 1300522805];
    private static final int id_2807 = -1826759165;
    private static final int id_6034 = -1306943128;
    private static final int n4408iib7qs9 = -1445773198;
    private static final int xyn39xism4 = 394523463;

    public Cls_336() {
        this(System.currentTimeMillis());
    }

    public Cls_336(long var1) {
        Random var3 = new Random(var1);
        int[] var4 = new int[-1050309076 ^ -1050308820];
        int var5 = 0;

        while (var5 < 2037800099 + -2037799843) {
            var4[var5] = var5++;
        }

        for (int var6 = 0; var6 < (Integer.reverse(-1830290171) ^ -1598036407); var6++) {
            int var7 = var3.nextInt(-1414458066 + 1414458322 - var6) + var6;
            int var8 = var4[var6];
            var4[var6] = var4[var7];
            var4[var7] = var8;
        }

        for (int var9 = 0; var9 < (-1237463324 ^ -1237463068); var9++) {
            this.id_4400[var9] = this.id_4400[var9 + (Integer.reverse(743463429) ^ -1604711628)] = var4[var9];
        }
    }



    public double id_6035(double var1, double var3, double var5) {
        try {
            int var22 = 1017341980;
            var22 = Integer.rotateLeft(var22 * 660186937, 12) ^ 359354148;
            var22 = Integer.rotateRight(System.identityHashCode(this) ^ var22, 19);
            var22 = Integer.rotateRight((int)Double.doubleToLongBits(var3) ^ var22, 10);
            int var23 = var22 ^ -1580401294;
            if ((var23 ^ var22) != -1580401294) {
                int var10000 = (-1653631634 ^ var22) - -1714725575;
            }

            if ((208 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var24) {
            throw null;
        }

        if (!Cls_834.id_0021()) {
            id_6036();
        }

        int var7 = (int)id_6037(var1) & (id_6038(-977226727) ^ -1741880484);
        int var8 = (int)Math.floor(var3) & (-1000705098 ^ -1000705207);
        int var9 = (int)Math.floor(var5) & -1525722073 + 1525722328;
        var1 -= Math.floor(var1);
        var3 -= Math.floor(var3);
        var5 -= id_6039(var5);
        double var10 = id_1766(var1);
        double var12 = id_6040(var3);
        double var14 = id_1766(var5);
        int var16 = this.id_4400[var7] + var8;
        int var17 = this.id_4400[var16] + var9;
        int var18 = this.id_4400[var16 + 1] + var9;
        int var19 = this.id_4400[var7 + 1] + var8;
        int var20 = this.id_4400[var19] + var9;
        int var21 = this.id_4400[var19 + 1] + var9;
        return id_6041(
            var14,
            id_6041(
                var12,
                id_6041(var10, id_6042(this.id_4400[var17], var1, var3, var5), id_6042(this.id_4400[var20], var1 - 1.0, var3, var5)),
                id_6041(var10, id_6042(this.id_4400[var18], var1, var3 - 1.0, var5), id_6043(this.id_4400[var21], var1 - 1.0, var3 - 1.0, var5))
            ),
            id_6041(
                var12,
                id_6041(var10, id_6042(this.id_4400[var17 + 1], var1, var3, var5 - 1.0), id_6042(this.id_4400[var20 + 1], var1 - 1.0, var3, var5 - 1.0)),
                id_6041(var10, id_6044(this.id_4400[var18 + 1], var1, var3 - 1.0, var5 - 1.0), id_6042(this.id_4400[var21 + 1], var1 - 1.0, var3 - 1.0, var5 - 1.0))
            )
        );
    }

    private static CallSite id_3073(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -1912424089;
            var15 = Integer.rotateLeft(var15 * 1194855011, 10) ^ 1949252797;
            var15 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var15, 19);
            var15 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var15, 12);
            int var16 = var15 ^ -47261233;
            if ((var16 ^ var15) != -47261233) {
                int var10000 = (1932288168 ^ var15) - -1113823021;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.reverse((var4 ^ id_2807 ^ var1.hashCode() ^ var5 + id_6034 + var8 * -349575951) + id_2807) ^ id_6034);
            }

            String[] var9 = id_0196(new String(var7));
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

    private static double id_6041(double var0, double var2, double var4) {
        double var6 = 0.0;
        int var10 = 0;
        int var8 = -165596506;
        var8 = Integer.rotateLeft(var8 * 239404339, 16) ^ 868416197;
        var8 = Integer.rotateRight((int)Double.doubleToLongBits(var0) ^ var8, 24);
        var8 = (int)Double.doubleToLongBits(var4) ^ var8;
        int var9 = var8 ^ -1525986943;

        while (true) {
            switch (var9 ^ var8) {
                case -1643043078:
                    int var60 = (Integer.rotateRight(825504791 ^ var8, 9) - -105910780) * 825504791;
                    var9 = var8 ^ 224771262;
                    var60 = (Integer.rotateLeft(2093170012 ^ var8, 18) - 537005407) * 2093170013;
                    var9 = var8 ^ 999357973 ^ 1181347102 ^ 1181347102;
                    var60 = Integer.rotateRight(188820615 ^ var8, 4) - 1631716244;
                    var9 = (var8 ^ -1525986943) + -1251693213 - -1251693213;
                    break;
                case -1640852781:
                    int var58 = (Integer.rotateLeft(-1670716936 ^ var8, 6) + -179372989) * -1670716935;
                    var6 = var2 + var0 * (var4 - var2);
                    var9 = var8 ^ -908081762;
                    var58 = (Integer.rotateRight(-1885713993 ^ var8, 4) - 1745652836) * -1885713993;
                    var9 = var8 ^ -449280786 ^ -1847843603 ^ -1847843603;
                    var10 -= 2;
                    break;
                case -1525986943:
                    int var56 = (Integer.rotateLeft(-224893027 ^ var8, 17) - 1691495230) * -224893027;
                    var56 = (int)(3470808152542604111L ^ var8 ^ 7939990291513724292L);
                    if (Cls_834.id_0021()) {
                        try {
                            var10--;
                            if ((6477686874361679315L ^ var8 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var9 = var8 ^ -1640852781;
                        } catch (ArithmeticException var14) {
                            var9 = (int)(var8 ^ -1640852781 ^ -7808941065564406321L ^ -7808941065564406321L);
                        }
                    } else {
                        try {
                            var10 -= 5;
                            var9 = Integer.reverse(Integer.reverse(var8 ^ 966505075));
                        } catch (NoSuchElementException var13) {
                            var9 = var8 ^ 966505075;
                        }

                        var10 += 4;
                    }
                    break;
                case -525071894:
                    int var55 = (Integer.rotateRight(27664570 ^ var8, 3) + 930846145) * 27664571;

                    try {
                        var10 -= 4;
                        var9 = var8 ^ -1525986943;
                    } catch (ArithmeticException var12) {
                        var9 = Integer.reverse(Integer.reverse(var8 ^ -1525986943));
                    }
                    break;
                case -449280786:
                    return var6;
                case -98686927:
                    int var53 = Integer.rotateRight(-1503455741 ^ var8, 7) + 710756760;
                    var9 = (var8 ^ -1525986943) + -1418558260 - -1418558260;
                    var53 = Integer.rotateLeft(-59499168 ^ var8, 18) + -1771229733;
                    var10 += 3;
                    break;
                case 117144209:
                    int var51 = (Integer.rotateLeft(-1122474159 ^ var8, 10) + -363716086) * -1122474159;
                    var51 = (int)(9199386655219575631L ^ var8 ^ 8045824882756899460L);

                    try {
                        var9 = (int)(var8 ^ -1525986943 ^ 8847130689743161366L ^ 8847130689743161366L);
                    } catch (NoSuchElementException var11) {
                        var9 = var8 ^ -1525986943;
                    }

                    var10 += 5;
                    break;
                case 220270030:
                    int var46 = Integer.rotateLeft(1356486217 ^ var8, 13) + -825355758;
                    var46 = (int)(-7896788768826004657L ^ var8 ^ 979677067412539648L);
                    var9 = var8 ^ 894281783;
                    var46 = Integer.rotateRight(2066391522 ^ var8, 18) + -293127783;
                    var46 = (int)(6674341112692211466L ^ var8 ^ -670267613964462959L);
                    var9 = (int)(var8 ^ 1118605068 ^ 7869935667154463690L ^ 7869935667154463690L);
                    var46 = (int)(-6406924253266964436L ^ var8 ^ -1307091916109716483L);
                    var9 = (var8 ^ -1525986943) + 1183632904 - 1183632904;
                    var10 += 5;
                    break;
                case 497086723:
                    int var41 = (Integer.rotateLeft(-1873560912 ^ var8, 5) + 2122398347) * -1873560911;
                    var9 = var8 ^ -2115360377 ^ -156218946 ^ -156218946;
                    var41 = Integer.rotateLeft(57951969 ^ var8, 3) + 1869755514;
                    var41 = (int)(-4483640346742035633L ^ var8 ^ 3226973281470393948L);
                    var41 = (int)(2619341088469584090L ^ var8 ^ 8421708294683616610L);
                    var9 = var8 ^ 941048502 ^ 795813317 ^ 795813317;
                    var41 = (int)(1253507673637733889L ^ var8 ^ 5214104580109209371L);
                    var9 = (int)(var8 ^ -1525986943 ^ 6724102833799833387L ^ 6724102833799833387L);
                    var10 += 4;
                    break;
                case 966505075:
                    int var40 = (Integer.rotateRight(836504886 ^ var8, 9) - 235092165) * 836504887;
                    Cls_834.id_0022();
                    throw null;
                case 1529222114:
                    int var36 = Integer.rotateRight(1884421926 ^ var8, 17) - -1639217963;
                    var9 = (var8 ^ 1241010450) + -1883678914 - -1883678914;
                    var36 = (Integer.rotateLeft(1850892445 ^ var8, 16) - 1616335422) * 1850892445;
                    var36 = (int)(-5989560317144405169L ^ var8 ^ 6931183974982677520L);
                    var36 = (int)(6814217671268326836L ^ var8 ^ 1210343453201731824L);
                    var9 = var8 ^ -1525986943 ^ -2056886582 ^ -2056886582;
                    var10++;
                    break;
                case 1684741805:
                    int var34 = Integer.rotateRight(1256886798 ^ var8, 12) - 382029549;
                    var9 = var8 ^ -1525986943 ^ -477116969 ^ -477116969;
                    var34 = Integer.rotateLeft(-1274226204 ^ var8, 9) - -773062185;
                    var10++;
                    break;
                case 1908039863:
                    int var30 = Integer.rotateLeft(1195105028 ^ var8, 11) - -1533205321;
                    var9 = (int)(var8 ^ 1572045581 ^ -415738208230907461L ^ -415738208230907461L);
                    var30 = (Integer.rotateLeft(-1172439011 ^ var8, 10) - -1912626498) * -1172439011;
                    var30 = (int)(8695516433676036943L ^ var8 ^ -6831816486261531512L);
                    var30 = (int)(-4857731767955531140L ^ var8 ^ 4617110395958514938L);
                    var9 = var8 ^ -1525986943 ^ 250621490 ^ 250621490;
                    var10 -= 2;
                    break;
                case 2090629082:
                    int var28 = Integer.rotateRight(215145326 ^ var8, 4) - -1847185011;
                    var9 = Integer.reverse(Integer.reverse(var8 ^ -1473311125));
                    var28 = Integer.rotateRight(993786254 ^ var8, 10) - 815847277;
                    var9 = var8 ^ -1525986943 ^ 1070886158 ^ 1070886158;
                    break;
                default:
                    int var10000 = Integer.rotateLeft(-2092076308 ^ var8, 3) - -356611633;
                    var9 = (int)(var8 ^ -1525986943 ^ -1132473728653236868L ^ -1132473728653236868L);
            }
        }
    }

    private static double id_1830(long var0) {
        int var2 = -2081545019;
        var2 = Integer.rotateLeft(var2 * 238967193, 24) ^ -1356182333;
        int var3 = var2 ^ -549398642;
        if ((var3 ^ var2) != -549398642) {
            int var10000 = (1554969419 ^ var2) - 509364868;
        }

        return Double.longBitsToDouble(var0);
    }

    public double id_6045(double var1) {
        int var3 = -1731896650;
        var3 = Integer.rotateLeft(var3 * -849198815, 26) ^ -1434261040;
        var3 = Integer.rotateRight((int)Double.doubleToLongBits(var1) ^ var3, 29);
        int var4 = var3 ^ -1868534746;
        if ((var4 ^ var3) != -1868534746) {
            int var10000 = (140850832 ^ var3) - -1146387638;
        }

        return this.id_6035(var1, 0.0, 0.0);
    }

    private static CallSite vychgr087(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ n4408iib7qs9 ^ var1.hashCode() ^ var5 + xyn39xism4 + var8 * -802040777) + n4408iib7qs9) ^ xyn39xism4
                );
            }

            String[] var9 = tvevpmxx5(new String(var7));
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

    public double id_2957(double var1, double var3) {
        int var5 = 763405215;
        var5 = Integer.rotateLeft(var5 * 629320949, 20) ^ -1358246186;
        var5 = System.identityHashCode(this) ^ var5;
        var5 = Integer.rotateLeft((int)Double.doubleToLongBits(var1) ^ var5, 19);
        int var6 = var5 ^ 1164950810;
        if ((var6 ^ var5) != 1164950810) {
            int var10000 = (1760501381 ^ var5) - 371748982;
        }

        return id_6046(this, var1, var3, 0.0);
    }

    private static double id_1766(double var0) {
        int var2 = -1932221699;
        var2 = Integer.rotateLeft(var2 * -486070347, 20) ^ -847710018;
        int var3 = var2 ^ 1807028464;
        if ((var3 ^ var2) != 1807028464) {
            int var10000 = (-413027827 ^ var2) + 800107067;
        }

        return var0
            * var0
            * var0
            * (
                var0 * (var0 * Double.longBitsToDouble(-2726516114918390432L ^ -7335950333532093088L) - id_6047(4351456397085405776L ^ 8956949966025159248L))
                    + id_1830(-3306879610594107355L ^ -7908432529859911643L)
            );
    }

    private static double id_6043(int var0, double var1, double var3, double var5) {
        int var7 = -1654108534;
        var7 = Integer.rotateLeft(var7 * -1742152541, 7) ^ 920547855;
        var7 = (int)Double.doubleToLongBits(var3) ^ var7;
        int var8 = var7 ^ -1120732613;
        if ((var8 ^ var7) != -1120732613) {
            int var10000 = (542815409 ^ var7) - 167906659;
        }

        return id_6042(var0, var1, var3, var5);
    }

    private static double id_6044(int var0, double var1, double var3, double var5) {
        int var7 = -2047016089;
        var7 = Integer.rotateLeft(var7 * -735432799, 17) ^ -916309791;
        var7 = Integer.rotateRight((int)Double.doubleToLongBits(var1) ^ var7, 28);
        var7 = (int)Double.doubleToLongBits(var3) ^ var7;
        int var8 = var7 ^ -1502093819;
        if ((var8 ^ var7) != -1502093819) {
            int var10000 = (596303202 ^ var7) - -1145652125;
        }

        return id_6042(var0, var1, var3, var5);
    }

    private static String[] tvevpmxx5(String var0) {
        return var0.split("\u0007\u0012", -1);
    }

    private static void id_6036() {
        int var0 = -2019600760;
        var0 = Integer.rotateLeft(var0 * 817913399, 25) ^ 1151691340;
        int var1 = var0 ^ 1626071168;
        if ((var1 ^ var0) != 1626071168) {
            int var10000 = (-411781624 ^ var0) + -910004590;
        }

        Cls_834.id_0022();
    }

    private static double id_6047(long var0) {
        int var2 = -1381418418;
        var2 = Integer.rotateLeft(var2 * -1996876327, 14) ^ -1322336449;
        var2 = Integer.rotateLeft((int)var0 ^ var2, 4);
        int var3 = var2 ^ 640120511;
        if ((var3 ^ var2) != 640120511) {
            int var10000 = (-1953608463 ^ var2) - 912030970;
        }

        return Double.longBitsToDouble(var0);
    }

    private static double id_6040(double var0) {
        int var2 = 1985315631;
        var2 = Integer.rotateLeft(var2 * 50571421, 20) ^ -1858900115;
        var2 = (int)Double.doubleToLongBits(var0) ^ var2;
        int var3 = var2 ^ -1064040158;
        if ((var3 ^ var2) != -1064040158) {
            int var10000 = (-1228830195 ^ var2) - 1980417771;
        }

        return id_1766(var0);
    }

    private static double id_6042(int var0, double var1, double var3, double var5) {
        int var12 = id_2883.id_6048(-1755289765);
        var12 = Integer.rotateRight(var0 ^ var12, 25);
        var12 = (int)Double.doubleToLongBits(var1) ^ var12;
        int var13 = var12 ^ 650439744;
        if ((var13 ^ var12) != 650439744) {
            int var10000 = (Integer.rotateRight(-1314616549 ^ var12, 9) + -2025162880) * -1314616549;
        }

        if (Cls_834.id_0025()) {
            throw null;
        }

        int var7 = var0 & (Integer.reverse(1489086022) ^ 1650819861);
        double var8 = var7 < Integer.rotateLeft(453065892 ^ 419511460, 10) ? var1 : var3;
        double var10 = var7 < 4
            ? var3
            : (var7 != Integer.rotateLeft(-856429751 ^ -856626359, 18) && var7 != Integer.rotateLeft(2108409652 ^ 2108016436, 16) ? var5 : var1);
        return ((var7 & 1) == 0 ? var8 : -var8) + ((var7 & 2) == 0 ? var10 : -var10);
    }

    private static double id_6037(double var0) {
        int var2 = 2098750105;
        var2 = Integer.rotateLeft(var2 * 1826877041, 15) ^ -2140279139;
        var2 = Integer.rotateRight((int)Double.doubleToLongBits(var0) ^ var2, 15);
        int var3 = var2 ^ -1259104128;
        if ((var3 ^ var2) != -1259104128) {
            int var10000 = (-907281895 ^ var2) - 1130967330;
        }

        return Math.floor(var0);
    }

    private static int id_6038(int var0) {
        int var1 = id_2883.id_6048(43220250);
        var1 = var0 ^ var1;
        int var2 = var1 ^ 933199636;
        if ((var2 ^ var1) != 933199636) {
            int var10000 = Integer.rotateRight(889979406 ^ var1, 9) - 1892802285;
        }

        return Integer.reverse(var0);
    }

    private static double id_6046(Cls_336 var0, double var1, double var3, double var5) {
        int var7 = id_2883.id_6048(-1969304192);
        var7 = (int)Double.doubleToLongBits(var1) ^ var7;
        var7 = (int)Double.doubleToLongBits(var5) ^ var7;
        int var8 = var7 ^ 287130892;
        if ((var8 ^ var7) != 287130892) {
            int var10000 = Integer.rotateLeft(-1685878644 ^ var7, 6) - -649385937;
        }

        return var0.id_6035(var1, var3, var5);
    }

    private static double id_6039(double var0) {
        int var2 = id_2883.id_6048(202946898);
        int var3 = var2 ^ -1879102420;
        if ((var3 ^ var2) != -1879102420) {
            int var10000 = (Integer.rotateRight(-2081974914 ^ var2, 3) - -43468419) * -2081974913;
        }

        return Math.floor(var0);
    }

    private static String[] id_0196(String var0) {
        int var5 = 1481771352;
        var5 = Integer.rotateLeft(var5 * 1455923859, 25) ^ -2119965965;
        int var6 = var5 ^ -1559536599;
        if ((var6 ^ var5) != -1559536599) {
            int var10000 = (-78031503 ^ var5) - -626353218;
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
}
