package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.NoSuchElementException;
import net.minecraft.class_2596;
import net.minecraft.class_310;
import net.minecraft.class_634;
import net.minecraft.class_7204;
import net.minecraft.class_746;
import us.movy.moondlc.mixin.accessors.ClientPlayerInteractionManagerAccessor;

public class Cls_430 {
    private static boolean id_1359;
    public static boolean id_7290;
    private static final int brw6wjyddmb = -320886918;
    private static final int i19k34j9n = 1544569435;



    private static class_746 id_7291() {
        int var0 = 81841968;
        var0 = Integer.rotateLeft(var0 * -2072230821, 12) ^ -381335592;
        int var1 = var0 ^ 452791398;
        if ((var1 ^ var0) != 452791398) {
            int var10000 = (505267030 ^ var0) - -1190566536;
        }

        return Cls_470.id_6019();
    }

    private static class_310 id_7292() {
        int var0 = id_7200.id_7293(1008803386);
        int var1 = var0 ^ 2103317340;
        if ((var1 ^ var0) != 2103317340) {
            int var10000 = Integer.rotateRight(1098845542 ^ var0, 11) - -222282091;
        }

        return class_310.method_1551();
    }

    private static class_746 id_7294() {
        int var0 = -392810704;
        var0 = Integer.rotateLeft(var0 * -1080966195, 19) ^ -185427812;
        int var1 = var0 ^ 906226766;
        if ((var1 ^ var0) != 906226766) {
            int var10000 = (-560610434 ^ var0) + -181127827;
        }

        return id_7291();
    }

    private static String[] w5b9oqzr(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static class_746 id_7295() {
        int var0 = -1681045314;
        var0 = Integer.rotateLeft(var0 * 808345251, 17) ^ -1562380254;
        int var1 = var0 ^ 1441835926;
        if ((var1 ^ var0) != 1441835926) {
            int var10000 = (-834804952 ^ var0) + -1579766113;
        }

        return id_7294();
    }

    private static class_746 id_7296() {
        int var0 = 706482460;
        var0 = Integer.rotateLeft(var0 * -231717349, 23) ^ 1573644837;
        int var1 = var0 ^ -1095496532;
        if ((var1 ^ var0) != -1095496532) {
            int var10000 = (-1800921680 ^ var0) - 1833803796;
        }

        return id_7294();
    }

    private static class_746 id_1442() {
        int var0 = 1200431641;
        var0 = Integer.rotateLeft(var0 * 66284609, 5) ^ -1946752774;
        int var1 = var0 ^ 467774225;
        if ((var1 ^ var0) != 467774225) {
            int var10000 = (1550616840 ^ var0) + 598677877;
        }

        return id_7294();
    }

    public static boolean id_7297() {
        int var0 = 805461792;
        var0 = Integer.rotateLeft(var0 * 1418405831, 4) ^ -989295302;
        int var1 = var0 ^ -721940831;
        if ((var1 ^ var0) != -721940831) {
            int var10000 = (-453357183 ^ var0) + 1888054824;
        }

        return id_1359;
    }

    // $VF: Could not resugar all assert statements!
    // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
    public static void Cls_187(class_2596 var0) {
        int var3 = 0;
        int var1 = 1974739111;
        var1 = Integer.rotateLeft(var1 * -1859315711, 8) ^ -1100274486;
        int var2 = var1 - 227387765 + -515905919 - -515905919;

        while (true) {
            switch (var1 - var2) {
                case -1923112700:
                    int var46 = (Integer.rotateRight(-854702154 ^ var1, 12) - -652718523) * -854702153;
                    if (id_1442() == null) {
                        try {
                            var3++;
                            if ((1097134332750680069L ^ var1 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var2 = Integer.reverse(Integer.reverse(var1 - -59633228));
                        } catch (NoSuchElementException var9) {
                            var2 = var1 - -59633228 + 2097302253 - 2097302253;
                        }

                        var3 -= 3;
                    } else {
                        var46 = (int)(-1546609153353744006L ^ var1 ^ 5991585502163269827L);
                        var2 = Integer.reverse(Integer.reverse(var1 - -1997164903));
                        var46 = (int)(5141513414204131237L ^ var1 ^ 6565095581779043173L);
                        var2 = Integer.reverse(Integer.reverse(var1 - -488435836));
                        var3 -= 5;
                    }
                    break;
                case -1867028977:
                    int var44 = (Integer.rotateRight(875464758 ^ var1, 9) - 1442848197) * 875464759;
                    var44 = (int)(1921758378095190119L ^ var1 ^ 1680106881959958663L);
                    var2 = (int)(var1 - 227387765 ^ -6240453201442141503L ^ -6240453201442141503L);
                    var3--;
                    break;
                case -505815906:
                    int var42 = Integer.rotateLeft(44961896 ^ var1, 3) + 1467063251;
                    var2 = (int)(var1 - -649173396 ^ -8042040666368060430L ^ -8042040666368060430L);
                    var42 = Integer.rotateRight(-870287605 ^ var1, 12) + -1135867504;

                    try {
                        var3 += 5;
                        if ((-6531443873546958877L ^ var1 | 1L) == 0L) {
                            throw new IllegalStateException();
                        }

                        var2 = (int)(var1 - 227387765 ^ 131513687265833937L ^ 131513687265833937L);
                    } catch (IllegalStateException var5) {
                        var2 = (int)(var1 - 227387765 ^ -5832927539247321245L ^ -5832927539247321245L);
                    }

                    var3 += 2;
                    break;
                case -488435836:
                    int var41 = Integer.rotateLeft(829165096 ^ var1, 9) + 7558675;
                    id_7298(id_7295().field_3944, var0);
                    return;
                case -118998945:
                    int var40 = Integer.rotateRight(502214819 ^ var1, 6) + -1537965320;

                    try {
                        var3 += 2;
                        if ((4211521972699302993L ^ var1 | 1L) == 0L) {
                            throw new NoSuchElementException();
                        }

                        var2 = Integer.reverse(Integer.reverse(var1 - 227387765));
                    } catch (NoSuchElementException var8) {
                        var2 = var1 - 227387765;
                    }

                    var3 -= 4;
                    break;
                case -59633228:
                    int var39 = (Integer.rotateLeft(-1244697356 ^ var1, 9) - 142332103) * -1244697355;
                    throw new AssertionError();
                case -46128786:
                    int var36 = Integer.rotateRight(-394555382 ^ var1, 16) + 726929521;
                    var2 = Integer.reverse(Integer.reverse(var1 - -1958815354));
                    var36 = Integer.rotateLeft(-822594459 ^ var1, 12) - 342620022;
                    var36 = (int)(885689980147788623L ^ var1 ^ -3908980328098056892L);
                    var2 = var1 - 227387765 + -763950698 - -763950698;
                    var3 -= 2;
                    break;
                case 227387765:
                    int var35 = Integer.rotateLeft(-1329460960 ^ var1, 9) + 1809627675;
                    if (id_7290) {
                        try {
                            if ((1169324646700447221L ^ var1 | 1L) == 0L) {
                                throw new IllegalArgumentException();
                            }

                            var2 = (int)(var1 - -488435836 ^ -3709824870892583382L ^ -3709824870892583382L);
                        } catch (IllegalArgumentException var11) {
                            var2 = Integer.reverse(Integer.reverse(var1 - -488435836));
                        }
                    } else {
                        try {
                            var3 -= 4;
                            var2 = var1 - -1923112700 + -1607142340 - -1607142340;
                        } catch (UnsupportedOperationException var10) {
                            var2 = var1 - -1923112700;
                        }

                        var3 += 5;
                    }
                    break;
                case 244722049:
                    int var34 = (Integer.rotateRight(-1284580909 ^ var1, 9) + -1094058040) * -1284580909;

                    try {
                        var3 += 4;
                        if ((-8127161132516115061L ^ var1 | 1L) == 0L) {
                            throw new IllegalStateException();
                        }

                        var2 = Integer.reverse(Integer.reverse(var1 - 227387765));
                    } catch (IllegalStateException var7) {
                        var2 = var1 - 227387765 + 1965936491 - 1965936491;
                    }

                    var3 += 4;
                    break;
                case 815045891:
                    int var30 = (Integer.rotateLeft(-1195547335 ^ var1, 10) + 1665982754) * -1195547335;
                    var30 = (int)(8795471815986441039L ^ var1 ^ 7744083707723078094L);
                    var2 = var1 - -1148054850 ^ 1843618623 ^ 1843618623;
                    var30 = (Integer.rotateLeft(1600622328 ^ var1, 14) + -1847070909) * 1600622329;
                    var2 = var1 - 227387765 + -2048559459 - -2048559459;
                    var30 = Integer.rotateLeft(766880452 ^ var1, 8) - -1923265289;
                    var3 += 3;
                    break;
                case 946955088:
                    int var28 = (Integer.rotateLeft(-1449271563 ^ var1, 8) - -1904501018) * -1449271563;
                    var28 = (int)(7723515890927725391L ^ var1 ^ 2080807176304688015L);

                    try {
                        var3 += 5;
                        if ((7620801365159008681L ^ var1 | 1L) == 0L) {
                            throw new NoSuchElementException();
                        }

                        var2 = var1 - 227387765;
                    } catch (NoSuchElementException var4) {
                        var2 = Integer.reverse(Integer.reverse(var1 - 227387765));
                    }

                    var3 += 3;
                    break;
                case 1375589872:
                    int var25 = Integer.rotateRight(918696067 ^ var1, 9) + -1511948520;
                    var2 = var1 - 697132437;
                    var25 = Integer.rotateLeft(1279260833 ^ var1, 12) + 1075624634;
                    var25 = (int)(-8174782519924430001L ^ var1 ^ 5785017869816869067L);

                    try {
                        var3--;
                        if ((8400320514118520855L ^ var1 | 1L) == 0L) {
                            throw new UnsupportedOperationException();
                        }

                        var2 = (int)(var1 - 227387765 ^ -2065083381304589920L ^ -2065083381304589920L);
                    } catch (UnsupportedOperationException var6) {
                        var2 = var1 - 227387765;
                    }

                    var3--;
                    break;
                case 1503678482:
                    int var23 = Integer.rotateLeft(-736843324 ^ var1, 13) - -1294062089;
                    var2 = Integer.reverse(Integer.reverse(var1 - 1951447703));
                    var23 = Integer.rotateRight(787841802 ^ var1, 8) + -1273463439;
                    var2 = var1 - 227387765;
                    break;
                case 2008873389:
                    int var20 = Integer.rotateRight(314356970 ^ var1, 5) + 1228375953;
                    var20 = (int)(2035511346485584627L ^ var1 ^ -3395393429956356690L);
                    var2 = var1 - 988019506;
                    var20 = (int)(7225594610415075060L ^ var1 ^ 970267587983140189L);
                    var2 = var1 - 227387765 + -759841056 - -759841056;
                    var3--;
                    break;
                default:
                    int var10000 = (Integer.rotateRight(-1693023169 ^ var1, 6) - -870866212) * -1693023169;
                    var2 = var1 - 227387765 ^ 142676353 ^ 142676353;
            }
        }
    }

    public static void id_7299(class_7204 var0) {
        try {
            int var2 = 1032340826;
            var2 = Integer.rotateLeft(var2 * -1588374741, 7) ^ 1506102337;
            int var3 = var2 ^ -78074170;
            if ((var3 ^ var2) != -78074170) {
                int var10000 = (-959386724 ^ var2) + 860623140;
            }

            id_1359 = true;
            id_3510(var0);
        } finally {
            id_1359 = false;
        }
    }

    public static void Cls_598(class_2596 var0) {
        try {
            int var2 = 235873669;
            var2 = Integer.rotateLeft(var2 * 1799190099, 24) ^ 1655251331;
            var2 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 27);
            int var3 = var2 ^ -471163293;
            if ((var3 ^ var2) != -471163293) {
                int var10000 = (-303711258 ^ var2) + -1062885222;
            }

            id_1359 = true;
            id_7300(var0);
        } finally {
            id_1359 = false;
        }
    }

    // $VF: Could not resugar all assert statements!
    // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
    public static void id_3510(class_7204 var0) {
        int var3 = 0;
        int var1 = -471781082;
        var1 = Integer.rotateLeft(var1 * 1605104725, 13) ^ 490402634;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 - 640006201 + -1528823478 - -1528823478;

        while (true) {
            var3 = var1 - var2;
            if (var3 > -331397642) {
                if (var3 > 425043800) {
                    if (var3 > 1043251441) {
                        if (var3 == 1617640385) {
                            int var37 = Integer.rotateLeft(254980292 ^ var1, 4) - -612301065;
                            var37 = (int)(4736831561708642007L ^ var1 ^ -3811727869222506840L);
                            var2 = var1 - 640006201 ^ 2025242753 ^ 2025242753;
                            var3 -= 4;
                            continue;
                        }

                        if (var3 == 2101011116) {
                            int var36 = Integer.rotateRight(1830493003 ^ var1, 16) + 983952720;

                            try {
                                var3 -= 3;
                                var2 = var1 - 640006201 + 918451833 - 918451833;
                            } catch (IllegalArgumentException var8) {
                                var2 = (int)(var1 - 640006201 ^ -1723774247645004102L ^ -1723774247645004102L);
                            }
                            continue;
                        }

                        int var10000 = Integer.rotateRight(-1124348658 ^ var1, 10) - -421825555;
                    } else {
                        if (var3 == 640006201) {
                            int var42 = (Integer.rotateLeft(-1695110832 ^ var1, 6) + -935583765) * -1695110831;
                            if (id_7290) {
                                try {
                                    if ((-3254448235222179785L ^ var1 | 1L) == 0L) {
                                        throw new IllegalStateException();
                                    }

                                    var2 = (int)(var1 - -1580242246 ^ -8561976280674778814L ^ -8561976280674778814L);
                                } catch (IllegalStateException var12) {
                                    var2 = Integer.reverse(Integer.reverse(var1 - -1580242246));
                                }

                                var3 += 2;
                            } else {
                                try {
                                    var3--;
                                    if ((-429243072702438851L ^ var1 | 1L) == 0L) {
                                        throw new UnsupportedOperationException();
                                    }

                                    var2 = var1 - -2063136754 + -88839048 - -88839048;
                                } catch (UnsupportedOperationException var11) {
                                    var2 = var1 - -2063136754;
                                }

                                var3--;
                            }
                            continue;
                        }

                        if (var3 == 1043251441) {
                            int var39 = (Integer.rotateRight(942821466 ^ var1, 10) + -764061151) * 942821467;
                            var2 = var1 - -1838870592 + -1528158837 - -1528158837;
                            var39 = Integer.rotateLeft(1660297921 ^ var1, 15) + 2872474;
                            var39 = (int)(-6898233714596844721L ^ var1 ^ -1979187887769850536L);

                            try {
                                var3++;
                                if ((4321822456489725905L ^ var1 | 1L) == 0L) {
                                    throw new NoSuchElementException();
                                }

                                var2 = Integer.reverse(Integer.reverse(var1 - 640006201));
                            } catch (NoSuchElementException var4) {
                                var2 = var1 - 640006201 + 674918754 - 674918754;
                            }

                            var3 += 4;
                            continue;
                        }
                    }
                } else if (var3 > -37296588) {
                    if (var3 == 345785458) {
                        int var45 = (Integer.rotateRight(-418930530 ^ var1, 15) - -28700067) * -418930529;
                        var2 = Integer.reverse(Integer.reverse(var1 - 640006201));
                        var45 = (Integer.rotateLeft(-1616133196 ^ var1, 6) - 1512722951) * -1616133195;
                        var3 -= 5;
                        continue;
                    }

                    if (var3 == 425043800) {
                        int var44 = Integer.rotateRight(-1054520438 ^ var1, 11) + 1742849265;
                        throw new AssertionError();
                    }

                    int var43 = (Integer.rotateRight(1142715007 ^ var1, 11) - 1137671324) * 1142715007;
                } else {
                    if (var3 == -41268116) {
                        int var49 = Integer.rotateLeft(-1146961940 ^ var1, 10) - -1122837297;
                        var2 = var1 - 1539035501 ^ -480578651 ^ -480578651;
                        var49 = Integer.rotateLeft(-1158032883 ^ var1, 10) - -1466036530;
                        var49 = (int)(8668158454073191247L ^ var1 ^ 364935718276521287L);
                        var2 = Integer.reverse(Integer.reverse(var1 - 1850430514));
                        var49 = Integer.rotateLeft(-1639961951 ^ var1, 6) + 774031546;
                        var49 = (int)(6697561402071378767L ^ var1 ^ -844280781672475596L);
                        var2 = var1 - 640006201 + -1722541793 - -1722541793;
                        var3 += 5;
                        continue;
                    }

                    if (var3 == -37296588) {
                        int var47 = Integer.rotateRight(2078634503 ^ var1, 18) - 86404628;
                        var2 = (int)(var1 - 640006201 ^ 6277778168400121529L ^ 6277778168400121529L);
                        var47 = (Integer.rotateLeft(1203615320 ^ var1, 11) + -1269386269) * 1203615321;
                        var3 -= 3;
                        continue;
                    }
                }
            } else if (var3 > -1580242246) {
                if (var3 > -994023633) {
                    if (var3 == -727308377) {
                        int var56 = Integer.rotateLeft(376230088 ^ var1, 5) + -1148524685;

                        try {
                            var3 -= 3;
                            if ((6993763437695723159L ^ var1 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var2 = var1 - 640006201 ^ -718180636 ^ -718180636;
                        } catch (IllegalStateException var6) {
                            var2 = var1 - 640006201 + -2110089852 - -2110089852;
                        }

                        var3 += 3;
                        continue;
                    }

                    if (var3 == -331397642) {
                        int var55 = Integer.rotateLeft(1400557796 ^ var1, 13) - 540863191;

                        try {
                            var3 -= 4;
                            if ((1946153601044721363L ^ var1 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var2 = (int)(var1 - 640006201 ^ -9036399075899489801L ^ -9036399075899489801L);
                        } catch (IllegalStateException var5) {
                            var2 = Integer.reverse(Integer.reverse(var1 - 640006201));
                        }

                        var3 -= 3;
                        continue;
                    }

                    int var54 = (Integer.rotateRight(-762953965 ^ var1, 13) + -2103491960) * -762953965;
                } else {
                    if (var3 == -1371643836) {
                        int var61 = Integer.rotateLeft(2125675013 ^ var1, 18) - 1544660438;
                        var61 = (int)(-4899471950695044273L ^ var1 ^ -3098332395171424814L);
                        var2 = var1 - -1065742325 ^ -842313699 ^ -842313699;
                        var61 = (Integer.rotateRight(-2020766829 ^ var1, 3) + 1853982216) * -2020766829;

                        try {
                            var3 += 2;
                            if ((3870187988608280519L ^ var1 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var2 = Integer.reverse(Integer.reverse(var1 - 640006201));
                        } catch (IllegalStateException var9) {
                            var2 = var1 - 640006201 + 1764895163 - 1764895163;
                        }

                        var3--;
                        continue;
                    }

                    if (var3 == -994023633) {
                        int var57 = (Integer.rotateLeft(-108963275 ^ var1, 18) - 990350246) * -108963275;
                        var57 = (int)(4266021587915172687L ^ var1 ^ 1540375221020253110L);
                        var2 = (int)(var1 - 1781950972 ^ 3081058708435416473L ^ 3081058708435416473L);
                        var57 = (Integer.rotateRight(2036724730 ^ var1, 18) + -1212798335) * 2036724731;
                        var57 = (int)(-3527720734206119573L ^ var1 ^ -851909264544877625L);
                        var2 = var1 - 640006201 ^ 1626769938 ^ 1626769938;
                        var3++;
                        continue;
                    }
                }
            } else {
                if (var3 == -2078798120) {
                    int var69 = (Integer.rotateLeft(934932377 ^ var1, 9) + -1008622910) * 934932377;
                    var69 = (int)(-789465136374682801L ^ var1 ^ 9095163595934156743L);
                    var2 = var1 - -204577543 + 542435001 - 542435001;
                    var69 = (Integer.rotateLeft(1066439836 ^ var1, 10) - -1226858977) * 1066439837;

                    try {
                        if ((-8881347864972489483L ^ var1 | 1L) == 0L) {
                            throw new UnsupportedOperationException();
                        }

                        var2 = Integer.reverse(Integer.reverse(var1 - 640006201));
                    } catch (UnsupportedOperationException var7) {
                        var2 = Integer.reverse(Integer.reverse(var1 - 640006201));
                    }
                    continue;
                }

                if (var3 == -2063136754) {
                    int var67 = Integer.rotateRight(1609842154 ^ var1, 14) + -1561256303;
                    if (id_7294() == null) {
                        try {
                            var3 += 4;
                            var2 = Integer.reverse(Integer.reverse(var1 - 425043800));
                        } catch (NoSuchElementException var10) {
                            var2 = Integer.reverse(Integer.reverse(var1 - 425043800));
                        }

                        var3 += 2;
                    } else {
                        var2 = (int)(var1 - -653089941 ^ -4628161608833581979L ^ -4628161608833581979L);
                        var67 = Integer.rotateRight(795966443 ^ var1, 8) + -1021599568;
                        var2 = var1 - -1580242246 ^ -1387074533 ^ -1387074533;
                    }
                    continue;
                }

                if (var3 == -1580242246) {
                    int var65 = Integer.rotateLeft(224935657 ^ var1, 4) + -1543684750;
                    var65 = (int)(-3469301322059814065L ^ var1 ^ -2533130641936469404L);
                    ((ClientPlayerInteractionManagerAccessor)id_7292().field_1761).invokeSendSequencedPacket(id_7296().field_17892, var0);
                    return;
                }
            }

            int var64 = Integer.rotateLeft(1398406888 ^ var1, 13) + 474185043;
            var2 = var1 - 640006201;
        }
    }

    private static void id_7298(class_634 var0, class_2596 var1) {
        int var2 = -5761678;
        var2 = Integer.rotateLeft(var2 * 668295743, 13) ^ -676749612;
        var2 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 16);
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ 407311949;
        if ((var3 ^ var2) != 407311949) {
            int var10000 = (-403766465 ^ var2) - -233179079;
        }

        var0.method_52787(var1);
    }

    private static void id_7300(class_2596 var0) {
        int var1 = id_7200.id_7293(-1156268265);
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 1495080326;
        if ((var2 ^ var1) != 1495080326) {
            int var10000 = (Integer.rotateLeft(-502685039 ^ var1, 15) + 1669877450) * -502685039;
            var10000 = (int)(2358492763400760143L ^ var1 ^ -2006209485534008153L);
        }

        Cls_187(var0);
    }

    private static CallSite yyy6telzjg(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ brw6wjyddmb ^ var1.hashCode()) + var5 + i19k34j9n + var8 ^ brw6wjyddmb, 26) + i19k34j9n
                );
            }

            String[] var9 = w5b9oqzr(new String(var7));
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
}
