package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.function.Predicate;
import net.minecraft.class_1792;

public class Cls_177 {
    protected final List<Cls_500> id_3366;
    private static final int Cls_697 = 2145068246;
    private static final int id_3367 = 46363159;
    private static final int j1sj33l7m = 2021421494;
    private static final int vb5k9udu1vl = 2016388171;

    public Cls_177(List<Cls_500> var1) {
        this.id_3366 = var1;
    }



    public Cls_500 Cls_378(class_1792 var1) {
        Cls_500 var2 = null;
        int var5 = 0;
        int var3 = 1437917778;
        var3 = Integer.rotateLeft(var3 * -793874261, 15) ^ -976794029;
        var3 = System.identityHashCode(this) ^ var3;
        var3 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var3, 21);
        int var4 = (int)(517141571 + var3 ^ 2805004834959557158L ^ 2805004834959557158L);

        while (true) {
            switch (var4 - var3) {
                case 517141569:
                    int var51 = (Integer.rotateLeft(378158584 ^ var3, 5) + -1088741309) * 378158585;
                    Cls_834.id_0022();
                    var4 = 517141570 + var3 ^ -1189749472 ^ -1189749472;
                    var51 = (Integer.rotateRight(-1160885102 ^ var3, 10) + -1554455319) * -1160885101;
                    var5 -= 2;
                    break;
                case 517141570:
                    int var49 = (Integer.rotateRight(-234929193 ^ var3, 17) - 1380374084) * -234929193;
                    var2 = this.id_3366.stream().filter(x -> Cls_177.id_3368(var1, x)).findFirst().orElse(null);
                    var49 = (int)(-5020210801276604145L ^ var3 ^ -4841523412516415112L);
                    var4 = 517141572 + var3 ^ -350143514 ^ -350143514;
                    var5 -= 2;
                    break;
                case 517141571:
                    int var47 = (Integer.rotateRight(-1692327370 ^ var3, 6) - -849296443) * -1692327369;
                    if (Cls_834.id_0021()) {
                        var4 = 1027088446 + var3 + -1155545068 - -1155545068;
                        var47 = (Integer.rotateLeft(284353360 ^ var3, 5) + 298264043) * 284353361;
                        var4 = 517141570 + var3;
                        var5 += 3;
                    } else {
                        var4 = (int)(517141569 + var3 ^ -6754424685426170682L ^ -6754424685426170682L);
                        var5 += 2;
                    }
                    break;
                case 517141572:
                    return var2;
                case 517141573:
                    int var46 = Integer.rotateRight(2042152039 ^ var3, 18) - -1044551756;

                    try {
                        var5 += 3;
                        var4 = 517141571 + var3 + -889302982 - -889302982;
                    } catch (ArithmeticException var9) {
                        var4 = Integer.reverse(Integer.reverse(517141571 + var3));
                    }

                    var5 -= 3;
                    break;
                case 517141574:
                    int var43 = Integer.rotateLeft(1446681473 ^ var3, 13) + 1970697178;
                    var43 = (int)(-7743880477025178801L ^ var3 ^ -7635709019747220287L);
                    var4 = (int)(517141571 + var3 ^ -5047660587864203971L ^ -5047660587864203971L);
                    var43 = (Integer.rotateRight(-1296726797 ^ var3, 9) + -1470580568) * -1296726797;
                    break;
                case 517141575:
                    int var42 = Integer.rotateRight(8358223 ^ var3, 3) - 332349388;
                    var4 = 517141571 + var3 ^ -1846878 ^ -1846878;
                    break;
                case 517141576:
                    int var39 = (Integer.rotateRight(1022709847 ^ var3, 10) - 1712478660) * 1022709847;
                    var4 = 1884897576 + var3 ^ -329760333 ^ -329760333;
                    var39 = (Integer.rotateRight(-1664187490 ^ var3, 6) - 23039837) * -1664187489;
                    var39 = (int)(4341704679536351175L ^ var3 ^ 6322739860304680272L);
                    var4 = Integer.reverse(Integer.reverse(517141571 + var3));
                    var5 += 3;
                    break;
                case 517141577:
                    int var36 = (Integer.rotateLeft(534669820 ^ var3, 6) - -531860289) * 534669821;
                    var4 = 1941237025 + var3;
                    var36 = (Integer.rotateLeft(-682893736 ^ var3, 13) + 378375139) * -682893735;
                    var4 = 517141571 + var3 ^ -146910256 ^ -146910256;
                    var36 = Integer.rotateLeft(-267112128 ^ var3, 17) + 382703099;
                    break;
                case 517141578:
                    int var34 = Integer.rotateLeft(-1355150304 ^ var3, 8) + 1013258011;
                    var4 = Integer.reverse(Integer.reverse(517141571 + var3));
                    var34 = Integer.rotateRight(-1712303673 ^ var3, 6) - -1468561836;
                    var5--;
                    break;
                case 517141579:
                    int var32 = Integer.rotateLeft(661960292 ^ var3, 7) - -880822953;
                    var4 = 984824959 + var3;
                    var32 = Integer.rotateLeft(-421041144 ^ var3, 15) + -94129101;

                    try {
                        var5++;
                        var4 = 517141571 + var3 ^ -1579819593 ^ -1579819593;
                    } catch (NoSuchElementException var8) {
                        var4 = (int)(517141571 + var3 ^ 4155620442615278605L ^ 4155620442615278605L);
                    }

                    var5 -= 4;
                    break;
                case 517141580:
                    int var28 = (Integer.rotateLeft(-1996255147 ^ var3, 4) - -1681122938) * -1996255147;
                    var28 = (int)(5454209240788167503L ^ var3 ^ -9106134298083640653L);
                    var4 = 517141571 + var3 ^ 1654533447 ^ 1654533447;
                    var28 = (Integer.rotateLeft(-526722723 ^ var3, 15) - 924709246) * -526722723;
                    var28 = (int)(2461348451226807119L ^ var3 ^ 1418778031081253249L);
                    break;
                case 517141581:
                    int var23 = Integer.rotateLeft(-361035291 ^ var3, 16) - 1766052342;
                    var23 = (int)(2939064778658999119L ^ var3 ^ -5566304990970381246L);
                    var4 = 1010479455 + var3 ^ -63504542 ^ -63504542;
                    var23 = Integer.rotateRight(1850680866 ^ var3, 16) + 1609776473;
                    var4 = -17400337 + var3 + 1684832583 - 1684832583;
                    var23 = Integer.rotateLeft(1696658337 ^ var3, 15) + 1130045370;
                    var23 = (int)(-6371927597511283889L ^ var3 ^ 5064441929437602549L);
                    var4 = Integer.reverse(Integer.reverse(517141571 + var3));
                    var5 -= 4;
                    break;
                case 517141582:
                    int var22 = (Integer.rotateRight(-1434182729 ^ var3, 8) - -1436747164) * -1434182729;

                    try {
                        var4 = Integer.reverse(Integer.reverse(517141571 + var3));
                    } catch (IllegalStateException var7) {
                        var4 = 517141571 + var3;
                    }

                    var5 += 5;
                    break;
                case 517141583:
                    int var20 = (Integer.rotateLeft(-2126461992 ^ var3, 3) + -1422567837) * -2126461991;
                    var4 = -1344667487 + var3 ^ -987649517 ^ -987649517;
                    var20 = Integer.rotateRight(1266763886 ^ var3, 12) - 688219277;

                    try {
                        var5 -= 5;
                        if ((-5664923384508539121L ^ var3 | 1L) == 0L) {
                            throw new IllegalArgumentException();
                        }

                        var4 = 517141571 + var3;
                    } catch (IllegalArgumentException var6) {
                        var4 = 517141571 + var3 + -2047227238 - -2047227238;
                    }

                    var5 += 2;
                    break;
                default:
                    int var10000 = (Integer.rotateLeft(1889572312 ^ var3, 17) + -1479555997) * 1889572313;
                    var4 = 517141571 + var3;
            }
        }
    }

    private static int id_3369(Cls_500 var0) {
        int var1 = id_3370.id_3371(203827368);
        int var2 = var1 ^ -1873574361;
        if ((var2 ^ var1) != -1873574361) {
            int var10000 = Integer.rotateRight(-1670009201 ^ var1, 6) - -157433204;
        }

        return var0.Cls_184().method_7947();
    }

    private static boolean id_3372(class_1792 var0, Cls_500 var1) {
        int var2 = 895771720;
        var2 = Integer.rotateLeft(var2 * 894053941, 7) ^ 16184546;
        var2 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 14);
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ -892220098;
        if ((var3 ^ var2) != -892220098) {
            int var10000 = (-4871818 ^ var2) - 667034023;
        }

        return var1.Cls_539(var0);
    }

    public List id_3373(class_1792 var1) {
        try {
            int var2 = 966330027;
            var2 = Integer.rotateLeft(var2 * 425785187, 26) ^ 1000254349;
            var2 = Integer.rotateLeft(System.identityHashCode(this) ^ var2, 24);
            int var3 = var2 ^ 257484820;
            if ((var3 ^ var2) != 257484820) {
                int var10000 = (918679231 ^ var2) + -1878868679;
            }

            if ((901 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var4) {
            throw null;
        }

        if (id_3374()) {
            throw null;
        } else {
            return this.id_3366.stream().filter(x -> Cls_177.id_3375(var1, x)).toList();
        }
    }

    public List id_3376() {
        int var1 = 1406362301;
        var1 = Integer.rotateLeft(var1 * -1669552199, 9) ^ 712477925;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 21);
        int var2 = var1 ^ -2036658249;
        if ((var2 ^ var1) != -2036658249) {
            int var10000 = (-716673782 ^ var1) - -120616236;
        }

        return this.id_3366;
    }

    public Cls_177 id_3377(Cls_177 var1) {
        int var3 = -244263302;
        var3 = Integer.rotateLeft(var3 * 54752907, 26) ^ -590425544;
        var3 = Integer.rotateLeft(System.identityHashCode(this) ^ var3, 23);
        int var4 = var3 ^ -1512182773;
        if ((var4 ^ var3) != -1512182773) {
            int var10000 = (1420638833 ^ var3) + 167372881;
        }

        ArrayList var2 = new ArrayList(this.id_3366.size() + var1.id_3366.size());
        var2.addAll(this.id_3366);
        var2.addAll(var1.id_3366);
        return new Cls_177(var2);
    }

    private static boolean id_3378(Predicate var0, Cls_500 var1) {
        int var2 = -699096079;
        var2 = Integer.rotateLeft(var2 * 1004936747, 6) ^ 1861002692;
        int var3 = var2 ^ -1314437188;
        if ((var3 ^ var2) != -1314437188) {
            int var10000 = (1744036941 ^ var2) + -627611374;
        }

        return var1.id_3379(var0);
    }

    private static String[] id_0392(String var0) {
        int var5 = -1393612193;
        var5 = Integer.rotateLeft(var5 * 925827181, 19) ^ 1721383741;
        var5 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var5;
        int var6 = var5 ^ -150455241;
        if ((var6 ^ var5) != -150455241) {
            int var10000 = (1541871208 ^ var5) - 271112926;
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

    private static boolean id_3368(class_1792 var0, Cls_500 var1) {
        int var2 = 788331641;
        var2 = Integer.rotateLeft(var2 * -1815120151, 19) ^ -222721744;
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        var2 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 28);
        int var3 = var2 ^ -581105569;
        if ((var3 ^ var2) != -581105569) {
            int var10000 = (-207490010 ^ var2) - -2103329053;
        }

        return var1.Cls_539(var0);
    }

    public Cls_500 id_3380() {
        int var1 = 1195167231;
        var1 = Integer.rotateLeft(var1 * -1195032895, 21) ^ 1888356420;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -1591539519;
        if ((var2 ^ var1) != -1591539519) {
            int var10000 = (-434125506 ^ var1) + -1542185668;
        }

        return (Cls_500)id_0959(this.id_3366.stream().filter(Cls_500::id_3381).findFirst(), null);
    }

    private static boolean CometsModule(Predicate var0, Cls_500 var1) {
        int var2 = id_3370.id_3371(-1847163096);
        var2 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 14);
        int var3 = var2 ^ 1058991287;
        if ((var3 ^ var2) != 1058991287) {
            int var10000 = (Integer.rotateRight(-1359451233 ^ var2, 8) - 879929212) * -1359451233;
        }

        return var1.id_3379(var0);
    }

    private static CallSite id_3382(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 762969536;
            var15 = Integer.rotateLeft(var15 * -2137063821, 23) ^ 1515284824;
            var15 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var15;
            var15 = (var3 != null ? System.identityHashCode(var3) : 0) ^ var15;
            int var16 = var15 ^ -922449952;
            if ((var16 ^ var15) != -922449952) {
                int var10000 = (-461538784 ^ var15) + 991790459;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ Cls_697 ^ var1.hashCode()) + var5 + id_3367 + var8 ^ Cls_697, 13) + id_3367);
            }

            String[] var9 = id_0392(new String(var7));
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

    public Cls_500 id_3383(Predicate var1) {
        int var2 = 1824761891;
        var2 = Integer.rotateLeft(var2 * -1058900893, 19) ^ 869833338;
        int var3 = var2 ^ -524747529;
        if ((var3 ^ var2) != -524747529) {
            int var10000 = (-1938074412 ^ var2) - -2059361361;
        }

        return (Cls_500)id_3384(this.id_3366.stream().filter(x -> Cls_177.CometsModule(var1, x)).findFirst(), null);
    }

    private static boolean id_3375(class_1792 var0, Cls_500 var1) {
        int var2 = 1500067021;
        var2 = Integer.rotateLeft(var2 * -2031925571, 6) ^ 2112650896;
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        var2 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 25);
        int var3 = var2 ^ 1312700945;
        if ((var3 ^ var2) != 1312700945) {
            int var10000 = (391581404 ^ var2) + -19951139;
        }

        return var1.Cls_539(var0);
    }

    public List id_3385(Predicate var1) {
        int var2 = -108978233;
        var2 = Integer.rotateLeft(var2 * -395997713, 13) ^ -1331388797;
        var2 = Integer.rotateRight(System.identityHashCode(this) ^ var2, 4);
        var2 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 3);
        int var3 = var2 ^ -1347450693;
        if ((var3 ^ var2) != -1347450693) {
            int var10000 = (1445894012 ^ var2) - -874583720;
        }

        return this.id_3366.stream().filter(x -> Cls_177.id_3378(var1, x)).toList();
    }

    private static Object id_3384(Optional var0, Object var1) {
        int var2 = -1657667180;
        var2 = Integer.rotateLeft(var2 * -364698955, 9) ^ -1003081665;
        var2 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 14);
        int var3 = var2 ^ -1059660685;
        if ((var3 ^ var2) != -1059660685) {
            int var10000 = (1575280103 ^ var2) + 372615276;
        }

        return var0.orElse(var1);
    }

    private static String[] tk2o1xjt4(String var0) {
        return var0.split("\u0007\u001d", -1);
    }

    private static boolean id_3386(class_1792 var0, Cls_500 var1) {
        int var2 = id_3370.id_3371(-1918685804);
        var2 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 20);
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ 892502066;
        if ((var3 ^ var2) != 892502066) {
            int var10000 = Integer.rotateRight(-1198412378 ^ var2, 10) - 1577166421;
        }

        return var1.Cls_539(var0);
    }

    private static Object id_0959(Optional var0, Object var1) {
        int var2 = -596489697;
        var2 = Integer.rotateLeft(var2 * -10906957, 24) ^ 1562264073;
        var2 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 11);
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ 1144975656;
        if ((var3 ^ var2) != 1144975656) {
            int var10000 = (-1739801801 ^ var2) - -1461974354;
        }

        return var0.orElse(var1);
    }

    public int id_3387(class_1792 var1) {
        int var2 = -1849922393;
        var2 = Integer.rotateLeft(var2 * -986740693, 12) ^ -1845531396;
        int var3 = var2 ^ 10125355;
        if ((var3 ^ var2) != 10125355) {
            int var10000 = (-1859720052 ^ var2) + 1980014206;
        }

        return this.id_3366.stream().filter(x -> Cls_177.id_3386(var1, x)).mapToInt(Cls_177::id_3369).sum();
    }

    public boolean id_3388(class_1792 var1) {
        int var2 = -219626428;
        var2 = Integer.rotateLeft(var2 * 1117120677, 15) ^ -305593510;
        var2 = System.identityHashCode(this) ^ var2;
        int var3 = var2 ^ -613082063;
        if ((var3 ^ var2) != -613082063) {
            int var10000 = (698210421 ^ var2) - 1001222865;
        }

        return this.id_3366.stream().anyMatch(x -> Cls_177.id_3372(var1, x));
    }

    private static boolean id_3374() {
        int var0 = id_3370.id_3371(736792791);
        int var1 = var0 ^ -592148162;
        if ((var1 ^ var0) != -592148162) {
            int var10000 = Integer.rotateLeft(-144827927 ^ var0, 17) + -121453966;
            var10000 = (int)(3885682700343110479L ^ var0 ^ -7865392600743033336L);
        }

        return Cls_834.id_0025();
    }

    public Cls_177 id_3389(Cls_500 var1) {
        try {
            int var3 = 2061453825;
            var3 = Integer.rotateLeft(var3 * -1706266737, 9) ^ -1472699697;
            var3 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var3, 21);
            int var4 = var3 ^ 1991077811;
            if ((var4 ^ var3) != 1991077811) {
                int var10000 = (208807346 ^ var3) + -1156085926;
            }

            if ((131 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var5) {
            throw null;
        }

        if (Cls_834.id_0025()) {
            throw null;
        }

        ArrayList var2 = new ArrayList(this.id_3366);
        var2.add(var1);
        return new Cls_177(var2);
    }

    private static CallSite vz2s6lw0qyvy0(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ j1sj33l7m ^ var1.hashCode()) + var5 + vb5k9udu1vl + var8 ^ j1sj33l7m, 10) + vb5k9udu1vl
                );
            }

            String[] var9 = tk2o1xjt4(new String(var7));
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
