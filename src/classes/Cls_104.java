package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.function.Consumer;

public class Cls_104 {
    private final List id_2189 = new ArrayList();
    private String id_2190 = "";
    private final List id_2191 = new ArrayList();
    private final List id_2192 = new ArrayList();
    private boolean id_2193 = true;
    private Cls_719 id_2194;
    private static final int id_0821 = -1425402438;
    private static final int Cls_654 = 621584158;
    private static final int imgok5q7ibvu = -1353762429;
    private static final int l9x1le7vk = 1620109747;

    private Cls_104(String var1) {
        this.id_2189.add(var1);
    }



    public static Cls_104 id_2195(String var0) {
        int var1 = Cls_622.id_2196(-692909339);
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 8);
        int var2 = var1 ^ -1923480952;
        if ((var2 ^ var1) != -1923480952) {
            int var10000 = Integer.rotateLeft(1541998701 ^ var1, 14) - 630563950;
            var10000 = (int)(-7396135099830047921L ^ var1 ^ -5633858985381027994L);
        }

        return new Cls_104(var0);
    }

    public Cls_046 id_0839() {
        if (this.id_2193 && this.id_2194 == null) {
            throw new IllegalStateException("Executable command requires handler");
        } else if (!this.id_2193 && this.id_2194 != null) {
            throw new IllegalStateException("Hub command cannot have handler");
        } else {
            return new Cls_620(this.id_2189, this.id_2190, this.id_2191, this.id_2192, this.id_2193, this.id_2194);
        }
    }

    public Cls_104 WaypointsModule(String var1) {
        int var2 = 1535590993;
        var2 = Integer.rotateLeft(var2 * 1183856613, 27) ^ 322302759;
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ -1283030528;
        if ((var3 ^ var2) != -1283030528) {
            int var10000 = (-402538415 ^ var2) - -1149886015;
        }

        this.id_2190 = var1;
        return this;
    }

    private static CallSite id_2197(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -741682467;
            var15 = Integer.rotateLeft(var15 * -921363063, 19) ^ -1898246532;
            var15 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var15;
            var15 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var15;
            int var16 = var15 ^ 164703034;
            if ((var16 ^ var15) != 164703034) {
                int var10000 = (-635700761 ^ var15) - -2112847087;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateLeft(var4 ^ id_0821 ^ var1.hashCode() ^ var5 + Cls_654 ^ var8 * 237032843 ^ id_0821, 16) ^ Cls_654);
            }

            String[] var9 = id_2198(new String(var7));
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

    public Cls_104 VehicleBoostModule(String... var1) {
        int var2 = -1210410273;
        var2 = Integer.rotateLeft(var2 * -348508149, 3) ^ 823896756;
        int var3 = var2 ^ -1105417928;
        if ((var3 ^ var2) != -1105417928) {
            int var10000 = (163984359 ^ var2) + -996774872;
        }

        this.id_2189.addAll(Arrays.asList(var1));
        return this;
    }

    public Cls_104 id_2199(Cls_046 var1) {
        int var2 = Cls_622.id_2196(-1200824529);
        var2 = Integer.rotateLeft(System.identityHashCode(this) ^ var2, 6);
        var2 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 10);
        int var3 = var2 ^ -1547298824;
        if ((var3 ^ var2) != -1547298824) {
            int var10000 = (Integer.rotateRight(464177367 ^ var2, 6) - 1577840964) * 464177367;
        }

        this.id_2192.add(var1);
        return this;
    }

    public Cls_104 id_2200() {
        Cls_104 var1 = null;
        int var4 = 0;
        int var2 = -932330283;
        var2 = Integer.rotateLeft(var2 * 1768947265, 22) ^ 1124607003;
        var2 = System.identityHashCode(this) ^ var2;
        int var3 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var2 ^ 1428042338, 21)));

        while (true) {
            var4 = Integer.rotateRight(var3, 21) ^ var2;
            switch (var4 & 7) {
                case 1:
                    if (var4 == -513499279) {
                        int var59 = Integer.rotateLeft(-1387810547 ^ var2, 8) - 790478;
                        var59 = (int)(8067388599191268175L ^ var2 ^ -4390865488226717125L);

                        try {
                            var4 -= 5;
                            if ((8492160692922417699L ^ var2 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var3 = Integer.rotateLeft(var2 ^ 1428042338, 21);
                        } catch (NoSuchElementException var6) {
                            var3 = (int)(Integer.rotateLeft(var2 ^ 1428042338, 21) ^ 7280161787472829280L ^ 7280161787472829280L);
                        }

                        var4--;
                        continue;
                    }
                    break;
                case 2:
                    if (var4 == -1042797670) {
                        int var56 = Integer.rotateLeft(-223164696 ^ var2, 17) + 1745073491;

                        try {
                            if ((-361351919335158803L ^ var2 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var3 = Integer.rotateLeft(var2 ^ 1428042338, 21) ^ -1576219126 ^ -1576219126;
                        } catch (IllegalStateException var7) {
                            var3 = Integer.rotateLeft(var2 ^ 1428042338, 21) ^ -1005229779 ^ -1005229779;
                        }

                        var4 -= 3;
                        continue;
                    }

                    if (var4 == 1428042338) {
                        int var54 = (Integer.rotateRight(592313406 ^ var2, 7) - 1255090877) * 592313407;
                        if (!AnchorTapModule()) {
                            try {
                                var4 -= 5;
                                if ((-3346954839107346591L ^ var2 | 1L) == 0L) {
                                    throw new ArithmeticException();
                                }

                                var3 = Integer.rotateLeft(var2 ^ -2017325941, 21) ^ 1363197402 ^ 1363197402;
                            } catch (ArithmeticException var11) {
                                var3 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var2 ^ -2017325941, 21)));
                            }
                        } else {
                            var3 = Integer.rotateLeft(var2 ^ -1718265101, 21);
                            var54 = (Integer.rotateLeft(365737488 ^ var2, 5) + -1473795285) * 365737489;
                            var3 = Integer.rotateLeft(var2 ^ -789123585, 21) ^ 858324443 ^ 858324443;
                            var4 -= 2;
                        }
                        continue;
                    }
                    break;
                case 3:
                    if (var4 == 1676656843) {
                        int var51 = (Integer.rotateLeft(-1771423408 ^ var2, 5) + 993693675) * -1771423407;
                        var3 = Integer.rotateLeft(var2 ^ -1639965406, 21) + -1878787831 - -1878787831;
                        var51 = Integer.rotateRight(-1649677210 ^ var2, 6) - 472858517;
                        var51 = (int)(-4073459336672939919L ^ var2 ^ -6209987200142793951L);
                        var3 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var2 ^ 1428042338, 21)));
                        continue;
                    }

                    if (var4 == 1224051251) {
                        return var1;
                    }

                    int var48 = Integer.rotateRight(846422446 ^ var2, 9) - 542536525;
                    if (var4 == -2017325941) {
                        var48 = Integer.rotateLeft(-495078463 ^ var2, 15) + 1905681306;
                        var48 = (int)(2364141298230029135L ^ var2 ^ -4140915708907623345L);
                        this.id_2193 = false;
                        var1 = this;

                        try {
                            var4 -= 2;
                            if ((2708383181084721745L ^ var2 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var3 = (int)(Integer.rotateLeft(var2 ^ 1224051251, 21) ^ -5601190101989824460L ^ -5601190101989824460L);
                        } catch (IllegalStateException var10) {
                            var3 = (int)(Integer.rotateLeft(var2 ^ 1224051251, 21) ^ 5797340777347333361L ^ 5797340777347333361L);
                        }
                        continue;
                    }
                    break;
                case 4:
                    if (var4 == 2144210604) {
                        int var46 = Integer.rotateRight(944071471 ^ var2, 10) - -725310996;
                        var46 = (int)(-6433072111627454133L ^ var2 ^ -5147637182345715549L);
                        var3 = (int)(Integer.rotateLeft(var2 ^ 1428042338, 21) ^ 5612820521465972817L ^ 5612820521465972817L);
                        var4--;
                        continue;
                    }

                    if (var4 == -1835533556) {
                        int var43 = Integer.rotateRight(180067654 ^ var2, 4) - 1360374453;
                        var3 = Integer.rotateLeft(var2 ^ 486245512, 21) ^ -1835006907 ^ -1835006907;
                        var43 = (Integer.rotateLeft(1182937744 ^ var2, 11) + -1910391125) * 1182937745;
                        var3 = (int)(Integer.rotateLeft(var2 ^ 1428042338, 21) ^ -5118798206435355496L ^ -5118798206435355496L);
                        var43 = Integer.rotateLeft(1550111904 ^ var2, 14) + 882073243;
                        continue;
                    }

                    int var40 = (Integer.rotateRight(617378806 ^ var2, 7) - 2032118277) * 617378807;
                    if (var4 == 1467116684) {
                        var40 = Integer.rotateRight(123329031 ^ var2, 3) - -398522860;
                        var3 = Integer.rotateLeft(var2 ^ -2109227261, 21) + -1775803623 - -1775803623;
                        var40 = (Integer.rotateLeft(602395096 ^ var2, 7) + 1567623267) * 602395097;
                        var3 = Integer.rotateLeft(var2 ^ 1428042338, 21) ^ 1770520651 ^ 1770520651;
                        var4 -= 5;
                        continue;
                    }
                    break;
                case 5:
                    if (var4 == 1605127141) {
                        int var38 = Integer.rotateLeft(1428237869 ^ var2, 13) - 1398945454;
                        var38 = (int)(-7524529745529869489L ^ var2 ^ -193510635517476106L);

                        try {
                            var3 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var2 ^ 1428042338, 21)));
                        } catch (ArithmeticException var9) {
                            var3 = Integer.rotateLeft(var2 ^ 1428042338, 21) ^ 505969726 ^ 505969726;
                        }
                        continue;
                    }

                    if (var4 == 1891149709) {
                        int var36 = Integer.rotateRight(1492545795 ^ var2, 14) + -902476136;
                        var3 = Integer.rotateLeft(var2 ^ 1428042338, 21) + -1022319699 - -1022319699;
                        var36 = Integer.rotateRight(-1479785178 ^ var2, 7) - 1444544213;
                        var4 -= 5;
                        continue;
                    }

                    int var35 = (Integer.rotateLeft(-2139282664 ^ var2, 3) + -1820008669) * -2139282663;
                    break;
                case 6:
                    if (var4 == 1209674654) {
                        int var34 = (Integer.rotateLeft(537345084 ^ var2, 7) - -448927105) * 537345085;

                        try {
                            var4 -= 2;
                            if ((902526873617063921L ^ var2 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var3 = Integer.rotateLeft(var2 ^ 1428042338, 21);
                        } catch (IllegalStateException var8) {
                            var3 = Integer.rotateLeft(var2 ^ 1428042338, 21) + -1647285453 - -1647285453;
                        }
                        continue;
                    }
                    break;
                case 7:
                    if (var4 == -789123585) {
                        int var33 = (Integer.rotateRight(-1452908645 ^ var2, 8) + -2017250560) * -1452908645;
                        throw null;
                    }

                    if (var4 == -2066947217) {
                        int var31 = (Integer.rotateRight(-1486889070 ^ var2, 7) + 1224323561) * -1486889069;
                        var3 = Integer.rotateLeft(var2 ^ -529738004, 21) + 1458041626 - 1458041626;
                        var31 = (Integer.rotateRight(217954239 ^ var2, 4) - -1760108708) * 217954239;
                        var3 = Integer.rotateLeft(var2 ^ 1428042338, 21) ^ -1263184384 ^ -1263184384;
                        var4 -= 3;
                        continue;
                    }

                    if (var4 == -1008250201) {
                        int var10000 = Integer.rotateRight(1907850603 ^ var2, 17) + -912928976;

                        try {
                            var4++;
                            if ((3709554394760282087L ^ var2 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var3 = (int)(Integer.rotateLeft(var2 ^ 1428042338, 21) ^ 2098421563759103181L ^ 2098421563759103181L);
                        } catch (IllegalStateException var5) {
                            var3 = Integer.rotateLeft(var2 ^ 1428042338, 21);
                        }

                        var4 -= 2;
                        continue;
                    }
            }

            int var57 = Integer.rotateLeft(-683029183 ^ var2, 13) + 374176282;
            var57 = (int)(1583969078846221135L ^ var2 ^ 4289822793529919015L);
            var3 = Integer.rotateLeft(var2 ^ 1428042338, 21) ^ -745859376 ^ -745859376;
        }
    }

    private static String[] id_2198(String var0) {
        int var5 = -488115840;
        var5 = Integer.rotateLeft(var5 * 1604607897, 20) ^ -281783992;
        var5 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var5;
        int var6 = var5 ^ -1366168607;
        if ((var6 ^ var5) != -1366168607) {
            int var10000 = (1282808417 ^ var5) - -2112677270;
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

    private static boolean AnchorTapModule() {
        int var0 = -1535506056;
        var0 = Integer.rotateLeft(var0 * 1233604825, 19) ^ 996140873;
        int var1 = var0 ^ -1168640056;
        if ((var1 ^ var0) != -1168640056) {
            int var10000 = (506330800 ^ var0) - 76427549;
        }

        return Cls_834.id_0025();
    }

    private static void id_2201() {
        int var0 = -1753286197;
        var0 = Integer.rotateLeft(var0 * 1608146265, 22) ^ 1680708415;
        int var1 = var0 ^ 1180882171;
        if ((var1 ^ var0) != 1180882171) {
            int var10000 = (-786682576 ^ var0) + 1152248452;
        }

        Cls_834.id_0022();
    }

    private static Cls_142 id_2202(String var0) {
        int var1 = -1066894248;
        var1 = Integer.rotateLeft(var1 * 1172811583, 13) ^ -1444427321;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 145831061;
        if ((var2 ^ var1) != 145831061) {
            int var10000 = (-925284147 ^ var1) - -2084917374;
        }

        return Cls_142.id_2203(var0);
    }

    public Cls_104 id_0854(String var1, Consumer<Cls_142> var2) {
        int var6 = 0;
        int var4 = 1763735926;
        var4 = Integer.rotateLeft(var4 * -418485273, 5) ^ 1131076157;
        var4 = System.identityHashCode(this) ^ var4;
        var4 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var4, 25);
        int var5 = (int)(1005757629 * -944699531 + 1139867768 ^ var4 ^ -5879814835700956232L ^ -5879814835700956232L);

        while (true) {
            switch (((var5 ^ var4) - 1139867768) * 1064849629) {
                case -1682993163:
                    int var53 = (Integer.rotateRight(-1218881289 ^ var4, 9) - 942630180) * -1218881289;
                    Cls_834.id_0022();
                    throw null;
                case -1522809065:
                    int var52 = (Integer.rotateLeft(-702529320 ^ var4, 13) + -230327965) * -702529319;

                    try {
                        var6 -= 3;
                        if ((5517993326108875837L ^ var4 | 1L) == 0L) {
                            throw new NoSuchElementException();
                        }

                        var5 = Integer.reverse(Integer.reverse(1005757629 * -944699531 + 1139867768 ^ var4));
                    } catch (NoSuchElementException var10) {
                        var5 = 1005757629 * -944699531 + 1139867768 ^ var4 ^ 711439500 ^ 711439500;
                    }

                    var6 -= 5;
                    break;
                case -838324807:
                    int var49 = (Integer.rotateRight(1017469271 ^ var4, 10) - 1550020804) * 1017469271;
                    var5 = (-882457639 * -944699531 + 1139867768 ^ var4) + -1774569936 - -1774569936;
                    var49 = Integer.rotateRight(1565600426 ^ var4, 14) + 1362217425;
                    var5 = 917104662 * -944699531 + 1139867768 ^ var4;
                    var49 = (Integer.rotateLeft(916362428 ^ var4, 9) - -1584291329) * 916362429;
                    var5 = (1005757629 * -944699531 + 1139867768 ^ var4) + -1508788474 - -1508788474;
                    var6 -= 4;
                    break;
                case -252747836:
                    int var47 = Integer.rotateLeft(-1938953688 ^ var4, 4) + 95222291;
                    var5 = 750669504 * -944699531 + 1139867768 ^ var4 ^ -1808019798 ^ -1808019798;
                    var47 = (Integer.rotateLeft(-2058965168 ^ var4, 3) + 669833707) * -2058965167;

                    try {
                        var6 += 2;
                        var5 = 1005757629 * -944699531 + 1139867768 ^ var4;
                    } catch (UnsupportedOperationException var7) {
                        var5 = (1005757629 * -944699531 + 1139867768 ^ var4) + 1120926441 - 1120926441;
                    }

                    var6 -= 2;
                    break;
                case -129979820:
                    int var46 = (Integer.rotateLeft(-774058156 ^ var4, 13) - 1847245415) * -774058155;
                    var5 = 1005757629 * -944699531 + 1139867768 ^ var4;
                    var6 -= 5;
                    break;
                case 254147952:
                    int var44 = Integer.rotateRight(-779517206 ^ var4, 13) + 1678014865;
                    var5 = -52168603 * -944699531 + 1139867768 ^ var4;
                    var44 = Integer.rotateRight(-85222905 ^ var4, 18) - 1726301716;

                    try {
                        var6--;
                        if ((-4905580679160361423L ^ var4 | 1L) == 0L) {
                            throw new ArithmeticException();
                        }

                        var5 = 1005757629 * -944699531 + 1139867768 ^ var4;
                    } catch (ArithmeticException var9) {
                        var5 = Integer.reverse(Integer.reverse(1005757629 * -944699531 + 1139867768 ^ var4));
                    }
                    break;
                case 456709047:
                    int var40 = Integer.rotateRight(-1162347261 ^ var4, 10) + -1599782248;
                    var5 = (2063755743 * -944699531 + 1139867768 ^ var4) + 1719775400 - 1719775400;
                    var40 = Integer.rotateRight(1793356579 ^ var4, 16) + -167276424;
                    var5 = (-959565047 * -944699531 + 1139867768 ^ var4) + 210024970 - 210024970;
                    var40 = (Integer.rotateLeft(1539851345 ^ var4, 14) + 563995914) * 1539851345;
                    var40 = (int)(-7387334488502244529L ^ var4 ^ 3001793300101898020L);
                    var5 = 1005757629 * -944699531 + 1139867768 ^ var4 ^ -1785190818 ^ -1785190818;
                    break;
                case 463788967:
                    int var38 = Integer.rotateLeft(-523435252 ^ var4, 15) - 1026620847;
                    var5 = (-260904668 * -944699531 + 1139867768 ^ var4) + -94403639 - -94403639;
                    var38 = Integer.rotateRight(-1798118106 ^ var4, 5) - 166158037;
                    var5 = Integer.reverse(Integer.reverse(1005757629 * -944699531 + 1139867768 ^ var4));
                    break;
                case 938864413:
                    int var36 = Integer.rotateRight(311585359 ^ var4, 5) - 1142456012;
                    var36 = (int)(2918521122965548427L ^ var4 ^ -6084386082702361392L);
                    var5 = 1005757629 * -944699531 + 1139867768 ^ var4 ^ 1110262387 ^ 1110262387;
                    break;
                case 1005757629:
                    int var35 = Integer.rotateRight(-1167509426 ^ var4, 10) - -1759809363;
                    if (!Cls_834.id_0021()) {
                        try {
                            var6 -= 4;
                            var5 = -1682993163 * -944699531 + 1139867768 ^ var4;
                        } catch (IllegalArgumentException var12) {
                            var5 = -1682993163 * -944699531 + 1139867768 ^ var4;
                        }
                    } else {
                        try {
                            var6 += 5;
                            var5 = (1589148425 * -944699531 + 1139867768 ^ var4) + 1457774810 - 1457774810;
                        } catch (IllegalStateException var11) {
                            var5 = (1589148425 * -944699531 + 1139867768 ^ var4) + 426249321 - 426249321;
                        }

                        var6 -= 4;
                    }
                    break;
                case 1121007306:
                    int var32 = (Integer.rotateRight(-1368058693 ^ var4, 8) + 613097952) * -1368058693;
                    var5 = -1298800213 * -944699531 + 1139867768 ^ var4;
                    var32 = (Integer.rotateRight(-1595202502 ^ var4, 7) + -2133392831) * -1595202501;
                    var5 = Integer.reverse(Integer.reverse(-1273405008 * -944699531 + 1139867768 ^ var4));
                    var32 = Integer.rotateLeft(837564684 ^ var4, 9) - 267945903;
                    var5 = (1005757629 * -944699531 + 1139867768 ^ var4) + -1900645901 - -1900645901;
                    var6 -= 5;
                    break;
                case 1589148425:
                    int var31 = (Integer.rotateLeft(-1083995340 ^ var4, 10) - 829127303) * -1083995339;
                    Cls_142 var3 = id_2202(var1);
                    var2.accept(var3);
                    this.id_2191.add(var3.id_2204());
                    return this;
                case 1678731126:
                    int var29 = Integer.rotateLeft(279440996 ^ var4, 5) - 145980759;
                    var5 = -285272754 * -944699531 + 1139867768 ^ var4 ^ 447543416 ^ 447543416;
                    var29 = Integer.rotateRight(537343202 ^ var4, 7) + -448985447;

                    try {
                        var5 = 1005757629 * -944699531 + 1139867768 ^ var4;
                    } catch (IllegalStateException var8) {
                        var5 = Integer.reverse(Integer.reverse(1005757629 * -944699531 + 1139867768 ^ var4));
                    }

                    var6--;
                    break;
                case 1884443167:
                    int var27 = Integer.rotateRight(-1561042194 ^ var4, 7) - -1074423283;
                    var5 = -2025870024 * -944699531 + 1139867768 ^ var4;
                    var27 = (Integer.rotateRight(452697818 ^ var4, 6) + 1221974945) * 452697819;
                    var5 = (int)(1005757629 * -944699531 + 1139867768 ^ var4 ^ -835480996793713683L ^ -835480996793713683L);
                    var6 += 4;
                    break;
                default:
                    int var10000 = (Integer.rotateLeft(-937710732 ^ var4, 12) - 1068982855) * -937710731;
                    var5 = (int)(1005757629 * -944699531 + 1139867768 ^ var4 ^ 5984307622910896539L ^ 5984307622910896539L);
            }
        }
    }

    public Cls_104 id_0855(Cls_719 var1) {
        try {
            int var2 = 1261203789;
            var2 = Integer.rotateLeft(var2 * 368174943, 19) ^ 1262581471;
            var2 = Integer.rotateLeft(System.identityHashCode(this) ^ var2, 11);
            int var3 = var2 ^ -300292589;
            if ((var3 ^ var2) != -300292589) {
                int var10000 = (-1523214498 ^ var2) - 1276978522;
            }

            if ((369 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var4) {
            throw null;
        }

        if (!Cls_834.id_0021()) {
            id_2201();
            throw null;
        } else {
            this.id_2194 = var1;
            return this;
        }
    }

    public static Cls_104 id_0856(String var0, Consumer<Cls_104> var1) {
        try {
            int var3 = 1902960148;
            var3 = Integer.rotateLeft(var3 * -1736738241, 9) ^ -1261529339;
            var3 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var3;
            int var4 = var3 ^ -532897380;
            if ((var4 ^ var3) != -532897380) {
                int var10000 = (-1856995448 ^ var3) - 1059766139;
            }

            if ((512 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var5) {
            throw null;
        }

        if (Cls_834.id_0025()) {
            throw null;
        }

        Cls_104 var2 = new Cls_104(var0);
        var1.accept(var2);
        return var2;
    }

    private static CallSite qzqnksbz0oubhf(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8]
                        ^ Integer.rotateLeft(var4 ^ imgok5q7ibvu ^ var1.hashCode() ^ var5 + l9x1le7vk ^ var8 * 2001594403 ^ imgok5q7ibvu, 12)
                        ^ l9x1le7vk
                );
            }

            String[] var9 = c4g7ov3rez6y7(new String(var7));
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

    private static String[] c4g7ov3rez6y7(String var0) {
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
