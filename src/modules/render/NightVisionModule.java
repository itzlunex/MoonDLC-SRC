package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.NoSuchElementException;
import net.minecraft.class_1293;
import net.minecraft.class_1294;

@ModuleInfo(name = "Night Vision", category = ModuleCategory.Cls_213, desc = "Fullbright using Night Vision effect")
public class NightVisionModule extends ModuleBase {
    private final Cls_255<Cls_024> id_3166 = NightVisionModule::id_3167;
    private static final int svtlkxi = -2036301159;
    private static final int nfudomvr4e = 488580512;



    @Override
    public void nc() {
        try {
            int var1 = 742388109;
            var1 = Integer.rotateLeft(var1 * -1271082075, 12) ^ 764005131;
            var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 23);
            int var2 = var1 ^ -1381435659;
            if ((var2 ^ var1) != -1381435659) {
                int var10000 = (-2120808584 ^ var1) + 1707090213;
            }

            if ((988 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        if (mc.field_1724 != null) {
            mc.field_1724.method_6016(class_1294.field_5925);
        }
    }

    private static String[] rpa07hc8r4qz(String var0) {
        return var0.split("\u0004\u0015", -1);
    }

    private static CallSite b0flntkjsjwk(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateLeft(var4 ^ svtlkxi ^ var1.hashCode() ^ var5 + nfudomvr4e ^ var8 * -712007919 ^ svtlkxi, 18) ^ nfudomvr4e
                );
            }

            String[] var9 = rpa07hc8r4qz(new String(var7));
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

    private static void id_3167(Cls_024 var0) {
        int var3 = 0;
        int var1 = -431754526;
        var1 = Integer.rotateLeft(var1 * -582138587, 10) ^ 160642329;
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 16);
        int var2 = (var1 ^ -1818830980) + 1963930440 - 1963930440;

        while (true) {
            switch (var2 ^ var1) {
                case -1818830980:
                    int var68 = (Integer.rotateRight(931474363 ^ var1, 9) + -1115821344) * 931474363;
                    if (!Cls_834.id_0021()) {
                        var2 = Integer.reverse(Integer.reverse(var1 ^ -1889194587));
                        var68 = Integer.rotateRight(-1377966966 ^ var1, 8) + 305941489;
                        var2 = Integer.reverse(Integer.reverse(var1 ^ -87691724));
                        var3++;
                    } else {
                        var2 = (var1 ^ -1270531934) + -1983972991 - -1983972991;
                        var68 = (Integer.rotateRight(1454804830 ^ var1, 13) - -2072446051) * 1454804831;
                        var3--;
                    }
                    break;
                case -1695938691:
                    int var66 = (Integer.rotateLeft(-329385488 ^ var1, 16) + -1547771061) * -329385487;
                    var2 = (var1 ^ -1409533389) + 1844287622 - 1844287622;
                    var66 = Integer.rotateRight(-1978089777 ^ var1, 4) - -1117996468;
                    var2 = Integer.reverse(Integer.reverse(var1 ^ -1818830980));
                    var3 += 2;
                    break;
                case -1270531934:
                    int var62 = (Integer.rotateLeft(-139759463 ^ var1, 17) + 35668418) * -139759463;
                    var62 = (int)(3826334155052215119L ^ var1 ^ 4627592765582723042L);
                    if (mc.field_1724 == null) {
                        try {
                            if ((7956113978752255965L ^ var1 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var2 = var1 ^ -1044593783;
                        } catch (IllegalStateException var11) {
                            var2 = (var1 ^ -1044593783) + 1705452085 - 1705452085;
                        }

                        var3 -= 3;
                    } else {
                        var2 = var1 ^ 1353286414 ^ -1846297168 ^ -1846297168;
                        var62 = Integer.rotateLeft(165434465 ^ var1, 4) + 906745594;
                        var62 = (int)(-3787814962859807921L ^ var1 ^ 704957490142919436L);
                        var3 -= 4;
                    }
                    break;
                case -1044593783:
                    int var61 = (Integer.rotateLeft(1585308980 ^ var1, 14) - 1973182599) * 1585308981;
                    return;
                case -504420452:
                    int var57 = (Integer.rotateLeft(-1200465004 ^ var1, 10) - 1513535015) * -1200465003;
                    var2 = Integer.reverse(Integer.reverse(var1 ^ 1181004755));
                    var57 = (Integer.rotateRight(-975094729 ^ var1, 11) - -89921052) * -975094729;
                    var2 = var1 ^ 2136071313 ^ 441712509 ^ 441712509;
                    var57 = (Integer.rotateLeft(2103412369 ^ var1, 18) + 854518474) * 2103412369;
                    var57 = (int)(-4616989323117139121L ^ var1 ^ -6041434751658044917L);
                    var2 = var1 ^ -1818830980 ^ -1551241011 ^ -1551241011;
                    break;
                case -392932079:
                    int var55 = (Integer.rotateLeft(346029240 ^ var1, 5) + -2084750973) * 346029241;
                    var2 = (int)(var1 ^ -1818830980 ^ 5030725569976303880L ^ 5030725569976303880L);
                    var55 = (Integer.rotateRight(-805558958 ^ var1, 12) + 870720553) * -805558957;
                    break;
                case -230020035:
                    int var54 = Integer.rotateRight(-2008330557 ^ var1, 4) + -2055460648;

                    try {
                        var3++;
                        if ((4961352529389195017L ^ var1 | 1L) == 0L) {
                            throw new IllegalStateException();
                        }

                        var2 = var1 ^ -1818830980;
                    } catch (IllegalStateException var5) {
                        var2 = var1 ^ -1818830980 ^ -1431668692 ^ -1431668692;
                    }
                    break;
                case -226048225:
                    int var52 = (Integer.rotateRight(-971766693 ^ var1, 11) + 13248064) * -971766693;
                    var2 = var1 ^ 650801914 ^ -1378466311 ^ -1378466311;
                    var52 = Integer.rotateRight(-271765977 ^ var1, 16) - 238433780;

                    try {
                        var3 += 3;
                        if ((-2513494458231519885L ^ var1 | 1L) == 0L) {
                            throw new ArithmeticException();
                        }

                        var2 = (int)(var1 ^ -1818830980 ^ 5822495592589387249L ^ 5822495592589387249L);
                    } catch (ArithmeticException var4) {
                        var2 = Integer.reverse(Integer.reverse(var1 ^ -1818830980));
                    }

                    var3 -= 5;
                    break;
                case -87691724:
                    int var51 = (Integer.rotateLeft(1604242544 ^ var1, 14) + -1734844213) * 1604242545;
                    Cls_834.id_0022();
                    throw null;
                case -62671495:
                    int var50 = (Integer.rotateRight(-1121070085 ^ var1, 10) + -320189792) * -1121070085;

                    try {
                        if ((91669471228806221L ^ var1 | 1L) == 0L) {
                            throw new ArithmeticException();
                        }

                        var2 = var1 ^ -1818830980 ^ -1620875185 ^ -1620875185;
                    } catch (ArithmeticException var9) {
                        var2 = Integer.reverse(Integer.reverse(var1 ^ -1818830980));
                    }

                    var3 += 3;
                    break;
                case 428972614:
                    int var47 = Integer.rotateLeft(236755873 ^ var1, 4) + -1177258054;
                    var47 = (int)(-3697959299225162929L ^ var1 ^ -7617694621237758835L);
                    var2 = (var1 ^ -1744847702) + -576088681 - -576088681;
                    id_3168.id_3169(-865059264, var1);
                    var47 = (int)(5928786571364563989L ^ var1 ^ 8251212610432469343L);
                    var2 = var1 ^ -1818830980 ^ -1972272821 ^ -1972272821;
                    var3 -= 4;
                    break;
                case 932472139:
                    int var43 = (Integer.rotateLeft(-479660847 ^ var1, 15) + -1911339894) * -479660847;
                    var43 = (int)(2439362118501591887L ^ var1 ^ 5235578715277749861L);
                    var2 = (var1 ^ 1317571944) + -693859609 - -693859609;
                    var43 = (Integer.rotateLeft(-1766406859 ^ var1, 5) - 1149206694) * -1766406859;
                    var43 = (int)(6054081481864964943L ^ var1 ^ 3125642289854612953L);
                    var2 = (int)(var1 ^ -1818830980 ^ -979357851920532869L ^ -979357851920532869L);
                    break;
                case 935156189:
                    int var39 = Integer.rotateLeft(-420598751 ^ var1, 15) + -80414918;
                    var39 = (int)(2620112140661746511L ^ var1 ^ -483992811482782360L);
                    var2 = Integer.reverse(Integer.reverse(var1 ^ -1636195922));
                    var39 = Integer.rotateLeft(-1151120895 ^ var1, 10) + -1251764902;
                    var39 = (int)(8778048095739243343L ^ var1 ^ 3821448432283377266L);

                    try {
                        if ((-1918564073165094615L ^ var1 | 1L) == 0L) {
                            throw new UnsupportedOperationException();
                        }

                        var2 = Integer.reverse(Integer.reverse(var1 ^ -1818830980));
                    } catch (UnsupportedOperationException var8) {
                        var2 = var1 ^ -1818830980 ^ -329793880 ^ -329793880;
                    }

                    var3 += 5;
                    break;
                case 1000905376:
                    int var37 = Integer.rotateLeft(1419262881 ^ var1, 13) + 1120720826;
                    var37 = (int)(-7626118521082811569L ^ var1 ^ -3006008602810351228L);

                    try {
                        if ((5466755981954179589L ^ var1 | 1L) == 0L) {
                            throw new UnsupportedOperationException();
                        }

                        var2 = (int)(var1 ^ -1818830980 ^ 7122983716196021459L ^ 7122983716196021459L);
                    } catch (UnsupportedOperationException var6) {
                        var2 = Integer.reverse(Integer.reverse(var1 ^ -1818830980));
                    }

                    var3 += 5;
                    break;
                case 1072244197:
                    int var35 = Integer.rotateRight(-803641905 ^ var1, 13) - 930149196;
                    var2 = var1 ^ -1818830980;
                    var35 = Integer.rotateLeft(-511090196 ^ var1, 15) - 1409317583;
                    var3 -= 4;
                    break;
                case 1353286414:
                    int var34 = (Integer.rotateRight(811169878 ^ var1, 9) - -550293083) * 811169879;
                    mc.field_1724.method_6092(new class_1293(class_1294.field_5925, -1, 0, false, false, false));

                    try {
                        var3--;
                        if ((144224168985290803L ^ var1 | 1L) == 0L) {
                            throw new NoSuchElementException();
                        }

                        var2 = var1 ^ -1044593783 ^ -2063984690 ^ -2063984690;
                    } catch (NoSuchElementException var10) {
                        var2 = var1 ^ -1044593783 ^ 165752291 ^ 165752291;
                    }

                    var3 += 2;
                    break;
                case 1549168596:
                    int var30 = (Integer.rotateLeft(-1193910696 ^ var1, 10) + 1716718563) * -1193910695;
                    var2 = var1 ^ -282442961;
                    var30 = (Integer.rotateLeft(75663316 ^ var1, 3) - -1876160025) * 75663317;
                    var2 = (var1 ^ -305106674) + 2136525943 - 2136525943;
                    var30 = (Integer.rotateLeft(-2103332111 ^ var1, 3) + -705541526) * -2103332111;
                    var30 = (int)(4617065706152061775L ^ var1 ^ -4258009299219304969L);
                    var2 = (var1 ^ -1818830980) + 971945275 - 971945275;
                    var3 -= 3;
                    break;
                case 1624470601:
                    int var27 = (Integer.rotateLeft(-1543665512 ^ var1, 7) + -535746141) * -1543665511;
                    var2 = (int)(var1 ^ 732413716 ^ -3992917810338993154L ^ -3992917810338993154L);
                    var27 = (Integer.rotateLeft(-694865539 ^ var1, 13) - 7249246) * -694865539;
                    var27 = (int)(1452304502745262927L ^ var1 ^ -4327815093443525218L);
                    var2 = var1 ^ -1818830980;
                    var3++;
                    break;
                case 1948592426:
                    int var26 = Integer.rotateRight(-26730166 ^ var1, 18) + -755390671;

                    try {
                        var3 -= 2;
                        var2 = (int)(var1 ^ -1818830980 ^ -1038088339642328683L ^ -1038088339642328683L);
                    } catch (NoSuchElementException var7) {
                        var2 = (int)(var1 ^ -1818830980 ^ 1255324648810401873L ^ 1255324648810401873L);
                    }

                    var3 -= 5;
                    break;
                default:
                    int var10000 = (Integer.rotateLeft(1829411741 ^ var1, 16) - 950433598) * 1829411741;
                    var10000 = (int)(-5784814759378097329L ^ var1 ^ -7624450020678765919L);
                    var2 = var1 ^ -1818830980 ^ -1452142780 ^ -1452142780;
            }
        }
    }
}
