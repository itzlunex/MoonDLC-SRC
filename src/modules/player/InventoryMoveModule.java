package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.NoSuchElementException;
import net.minecraft.class_2596;
import net.minecraft.class_2813;
import net.minecraft.class_304;
import net.minecraft.class_3675;
import net.minecraft.class_408;
import net.minecraft.class_465;
import net.minecraft.class_471;
import net.minecraft.class_481;
import net.minecraft.class_498;
import net.minecraft.class_3675.class_306;
import us.movy.moondlc.Moondlc;

@ModuleInfo(name = "InventoryMove", category = ModuleCategory.id_2774, desc = "Lets you move while inventory screens are open")
public class InventoryMoveModule extends ModuleBase {
    private final Cls_214 id_3803 = new Cls_214(this, "Move In".concat(" Inventory")).id_0305(true);
    private final Cls_214 id_1872 = new Cls_214(this, "Move In".concat(" Click GUI")).id_0305(true);
    private final Deque Cls_778 = new ArrayDeque();
    private Cls_064 id_8976 = Cls_064.id_1316;
    private class_304[] id_1377;
    private static InventoryMoveModule id_8977;
    private final Cls_255<Cls_024> id_8978 = this::id_8979;
    private final Cls_255<Cls_729> id_6172 = this::id_8980;
    private static final int id_0999 = -1368039688;
    private static final int id_7103 = 1343052403;
    private static final int id_8981 = -1776562533;
    private static final int id_8982 = 972564822;
    private static final int bcfc30vnop = -1262811665;
    private static final int b182z93knlmqc = -1111555346;

    public InventoryMoveModule() {
        id_8977 = this;
    }



    @Override
    public void nt() {
        int var3 = 0;
        int var1 = 1912319538;
        var1 = Integer.rotateLeft(var1 * -1672384153, 20) ^ -1189458490;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = (int)(var1 ^ -881654498 ^ -1662196960275187349L ^ -1662196960275187349L);

        while (true) {
            var3 = var2 ^ var1;
            if (var3 > -881654498) {
                if (var3 > 467260085) {
                    if (var3 > 1304225829) {
                        if (var3 == 1410089682) {
                            int var35 = Integer.rotateRight(845233415 ^ var1, 9) - 505676564;
                            var2 = (int)(var1 ^ -87454010 ^ -4119231201450792711L ^ -4119231201450792711L);
                            var35 = Integer.rotateRight(-1545331382 ^ var1, 7) + -587388111;

                            try {
                                var3 -= 2;
                                if ((-8458837260997781421L ^ var1 | 1L) == 0L) {
                                    throw new IllegalStateException();
                                }

                                var2 = var1 ^ -881654498 ^ -1526911814 ^ -1526911814;
                            } catch (IllegalStateException var6) {
                                var2 = (var1 ^ -881654498) + -1634107436 - -1634107436;
                            }
                            continue;
                        }

                        if (var3 == 1530648668) {
                            int var32 = Integer.rotateLeft(-1900292372 ^ var1, 4) - 1293723087;
                            var2 = (int)(var1 ^ 916754226 ^ 487091564991404852L ^ 487091564991404852L);
                            var32 = Integer.rotateRight(1629971138 ^ var1, 15) + -937257799;
                            var2 = var1 ^ 961044511;
                            var32 = (Integer.rotateRight(1343620126 ^ var1, 13) - -1224204579) * 1343620127;
                            var2 = Integer.reverse(Integer.reverse(var1 ^ -881654498));
                            var3 -= 5;
                            continue;
                        }

                        int var10000 = Integer.rotateLeft(775299817 ^ var1, 8) + -1662264974;
                        var10000 = (int)(-1403842341003531441L ^ var1 ^ -1956669889633028904L);
                    } else {
                        if (var3 == 1200963298) {
                            int var39 = (Integer.rotateLeft(1336943057 ^ var1, 12) + -1431193718) * 1336943057;
                            var39 = (int)(-8285902119964972209L ^ var1 ^ -2114295876590979116L);
                            throw null;
                        }

                        if (var3 == 1304225829) {
                            int var37 = Integer.rotateRight(413970535 ^ var1, 6) - 21429172;
                            var2 = (int)(var1 ^ -881654498 ^ 2107974225543384362L ^ 2107974225543384362L);
                            var37 = (Integer.rotateRight(1821546106 ^ var1, 16) + 706598913) * 1821546107;
                            continue;
                        }
                    }
                } else {
                    if (var3 == -271049076) {
                        int var45 = Integer.rotateRight(-1083944498 ^ var1, 10) - 830703405;
                        var2 = (int)(var1 ^ -1868005419 ^ -3339458946832645506L ^ -3339458946832645506L);
                        var45 = Integer.rotateRight(559258510 ^ var1, 7) - 230389101;

                        try {
                            if ((-6925805881207665229L ^ var1 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var2 = (int)(var1 ^ -881654498 ^ 6732263612825818658L ^ 6732263612825818658L);
                        } catch (NoSuchElementException var7) {
                            var2 = var1 ^ -881654498 ^ -1675595598 ^ -1675595598;
                        }

                        var3 += 5;
                        continue;
                    }

                    if (var3 == -116974793) {
                        int var43 = Integer.rotateRight(-2059440217 ^ var1, 3) - 655107188;
                        var2 = (var1 ^ -872840010) + -1848898540 - -1848898540;
                        var43 = (Integer.rotateRight(-1308152033 ^ var1, 9) - -1824762884) * -1308152033;

                        try {
                            var3 -= 3;
                            var2 = var1 ^ -881654498 ^ 1759616008 ^ 1759616008;
                        } catch (ArithmeticException var4) {
                            var2 = var1 ^ -881654498;
                        }
                        continue;
                    }

                    if (var3 == 467260085) {
                        int var41 = Integer.rotateLeft(879552868 ^ var1, 9) - 1569579607;
                        var2 = Integer.reverse(Integer.reverse(var1 ^ -881654498));
                        var41 = (Integer.rotateRight(-954416650 ^ var1, 11) - 551099397) * -954416649;
                        var3 -= 4;
                        continue;
                    }
                }
            } else if (var3 > -1550121858) {
                if (var3 == -1374162562) {
                    int var53 = (Integer.rotateLeft(2135754684 ^ var1, 18) - 1857130239) * 2135754685;
                    var2 = var1 ^ -881654498 ^ -1855762511 ^ -1855762511;
                    var53 = (Integer.rotateLeft(1805569661 ^ var1, 16) - 211329118) * 1805569661;
                    var53 = (int)(-6256519953662022833L ^ var1 ^ 4463211379183648649L);
                    continue;
                }

                if (var3 == -968509046) {
                    int var51 = Integer.rotateRight(590222510 ^ var1, 7) - 1190273101;
                    var2 = (var1 ^ 234796266) + -713591401 - -713591401;
                    var51 = (Integer.rotateRight(751506579 ^ var1, 8) + 1895111944) * 751506579;
                    var2 = (int)(var1 ^ -881654498 ^ 4341127192355594037L ^ 4341127192355594037L);
                    var3++;
                    continue;
                }

                int var47 = Integer.rotateLeft(-1898999676 ^ var1, 4) - 1333796663;
                if (var3 == -881654498) {
                    var47 = (Integer.rotateRight(2045627710 ^ var1, 18) - -936805955) * 2045627711;
                    if (!Cls_834.id_0025()) {
                        try {
                            var3 -= 2;
                            if ((-1751610283137474259L ^ var1 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var2 = var1 ^ -1550121858 ^ 122089367 ^ 122089367;
                        } catch (ArithmeticException var8) {
                            var2 = var1 ^ -1550121858 ^ 1006339947 ^ 1006339947;
                        }

                        var3 -= 4;
                    } else {
                        var47 = (int)(1087819830769856932L ^ var1 ^ -7940393834726312992L);
                        var2 = (int)(var1 ^ 436000410 ^ 6181839481349680240L ^ 6181839481349680240L);
                        var47 = (int)(4133970781860406199L ^ var1 ^ 6663979411756932972L);
                        var2 = var1 ^ 1200963298 ^ -856227467 ^ -856227467;
                        var3--;
                    }
                    continue;
                }
            } else {
                if (var3 == -1656155502) {
                    int var61 = Integer.rotateLeft(-9386707 ^ var1, 18) - -217743442;
                    var61 = (int)(4450237098927385423L ^ var1 ^ 3121138690227295829L);
                    var2 = var1 ^ -1677201696 ^ -2045091886 ^ -2045091886;
                    var61 = (Integer.rotateRight(-29828678 ^ var1, 18) + -851444543) * -29828677;
                    var2 = (int)(var1 ^ -881654498 ^ -6468514402346126453L ^ -6468514402346126453L);
                    var3--;
                    continue;
                }

                if (var3 == -1606067860) {
                    int var59 = Integer.rotateLeft(1118613164 ^ var1, 11) - 390514191;
                    var2 = Integer.reverse(Integer.reverse(var1 ^ 1758430086));
                    var59 = (Integer.rotateRight(-1433635746 ^ var1, 8) - -1419790691) * -1433635745;

                    try {
                        var3--;
                        if ((-8077470413147995333L ^ var1 | 1L) == 0L) {
                            throw new ArithmeticException();
                        }

                        var2 = (int)(var1 ^ -881654498 ^ -4547998949326378729L ^ -4547998949326378729L);
                    } catch (ArithmeticException var5) {
                        var2 = var1 ^ -881654498;
                    }

                    var3 -= 5;
                    continue;
                }

                int var56 = Integer.rotateLeft(-228532028 ^ var1, 17) - 1578686199;
                if (var3 == -1550121858) {
                    var56 = Integer.rotateRight(-400531609 ^ var1, 16) - 541666484;
                    this.Cls_778.clear();
                    this.id_8976 = Cls_064.id_1316;
                    this.id_8983();
                    return;
                }
            }

            int var57 = Integer.rotateRight(-1934659994 ^ var1, 4) - 228326805;
            var2 = Integer.reverse(Integer.reverse(var1 ^ -881654498));
        }
    }

    @Override
    public void nc() {
        int var3 = 0;
        int var1 = 96742984;
        var1 = Integer.rotateLeft(var1 * 2010602377, 14) ^ 1293087283;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 3);
        int var2 = var1 - -1998472432 + 952875852 - 952875852;

        while (true) {
            var3 = var1 - var2;
            switch (var3 & 7) {
                case 0:
                    if (var3 == -1998472432) {
                        int var67 = Integer.rotateLeft(1752259008 ^ var1, 16) + -1441301125;
                        if (!Cls_834.id_0021()) {
                            var2 = (int)(var1 - 801444488 ^ 7457710626615020154L ^ 7457710626615020154L);
                        } else {
                            try {
                                if ((8823893801387344909L ^ var1 | 1L) == 0L) {
                                    throw new IllegalArgumentException();
                                }

                                var2 = var1 - -1724687908 ^ 221953642 ^ 221953642;
                            } catch (IllegalArgumentException var5) {
                                var2 = var1 - -1724687908;
                            }

                            var3 += 4;
                        }
                        continue;
                    }

                    if (var3 == -254413144) {
                        int var64 = (Integer.rotateLeft(179169785 ^ var1, 4) + 1332540514) * 179169785;
                        var64 = (int)(-4026420634038506673L ^ var1 ^ 8284515663007464943L);
                        var2 = var1 - 884392095 + -380030548 - -380030548;
                        var64 = (Integer.rotateLeft(-1211856048 ^ var1, 9) + 1160412651) * -1211856047;
                        var2 = var1 - -1998472432;
                        var3--;
                        continue;
                    }

                    if (var3 == 801444488) {
                        int var62 = Integer.rotateRight(428288298 ^ var1, 6) + 465279825;
                        Cls_834.id_0022();
                        var2 = Integer.reverse(Integer.reverse(var1 - -1699594705));
                        var62 = (Integer.rotateRight(-1568108873 ^ var1, 7) - -1293490332) * -1568108873;
                        var2 = var1 - -1724687908;
                        var3 += 2;
                        continue;
                    }
                case 1:
                case 3:
                case 6:
                default:
                    break;
                case 2:
                    if (var3 == -1853279822) {
                        int var58 = (Integer.rotateRight(1030021234 ^ var1, 10) + 1939131657) * 1030021235;
                        var2 = Integer.reverse(Integer.reverse(var1 - -1998472432));
                        var58 = (Integer.rotateLeft(-328313860 ^ var1, 16) - -1514550593) * -328313859;
                        continue;
                    }

                    if (var3 == -1700798814) {
                        int var54 = (Integer.rotateLeft(316214769 ^ var1, 5) + 1285967722) * 316214769;
                        var54 = (int)(-3428466594075579569L ^ var1 ^ -4978585239598658298L);
                        var2 = var1 - 126097869 + -1672191482 - -1672191482;
                        var54 = Integer.rotateRight(299975950 ^ var1, 5) - 782564333;
                        var2 = (int)(var1 - 441828156 ^ 6001492975777038387L ^ 6001492975777038387L);
                        var54 = (Integer.rotateRight(358872314 ^ var1, 5) + -1686615679) * 358872315;
                        var2 = (int)(var1 - -1998472432 ^ 5998335665560381815L ^ 5998335665560381815L);
                        var3 += 2;
                        continue;
                    }

                    int var52 = (Integer.rotateLeft(-1755867075 ^ var1, 5) - 1475939998) * -1755867075;
                    var52 = (int)(6189412637186779983L ^ var1 ^ -7966723592358918629L);
                    break;
                case 4:
                    if (var3 > 191775260) {
                        if (var3 == 1177406652) {
                            int var48 = (Integer.rotateRight(-128698894 ^ var1, 18) + 378546057) * -128698893;
                            var2 = var1 - -388484707 + -1942717063 - -1942717063;
                            var48 = Integer.rotateLeft(-1848846776 ^ var1, 5) + -1406430733;
                            var2 = (int)(var1 - -1998472432 ^ -9215854412379109908L ^ -9215854412379109908L);
                            continue;
                        }

                        if (var3 == 2022106764) {
                            int var44 = Integer.rotateLeft(-1273773751 ^ var1, 9) + -759036142;
                            var44 = (int)(8548236112401066831L ^ var1 ^ 2564944136247001235L);
                            var2 = (int)(var1 - 1341802356 ^ 6450520830951933376L ^ 6450520830951933376L);
                            var44 = (Integer.rotateLeft(-535499011 ^ var1, 15) - 652644318) * -535499011;
                            var44 = (int)(2496754237469682511L ^ var1 ^ 9002839803573168285L);
                            var2 = var1 - -1998472432;
                            var3 -= 3;
                            continue;
                        }
                    } else {
                        if (var3 == -1724687908) {
                            int var51 = (Integer.rotateLeft(-270545104 ^ var1, 16) + 276280843) * -270545103;
                            this.id_8984();
                            this.id_8976 = Cls_064.id_1316;
                            id_8562(this);
                            return;
                        }

                        if (var3 == 191775260) {
                            int var50 = Integer.rotateLeft(-2123966880 ^ var1, 3) + -1345219365;
                            var2 = var1 - -1998472432 + 1681145440 - 1681145440;
                            var3 += 2;
                            continue;
                        }
                    }
                    break;
                case 5:
                    if (var3 == -344046771) {
                        int var41 = (Integer.rotateLeft(-1133966255 ^ var1, 10) + -719971062) * -1133966255;
                        var41 = (int)(9141078454086986575L ^ var1 ^ -5068657232145985434L);
                        var2 = Integer.reverse(Integer.reverse(var1 - -1998472432));
                        var41 = (Integer.rotateLeft(2147336152 ^ var1, 18) + -2078811549) * 2147336153;
                        var3 -= 4;
                        continue;
                    }

                    if (var3 == 1637495509) {
                        int var38 = Integer.rotateRight(-1404882870 ^ var1, 8) + -528451535;
                        var2 = Integer.reverse(Integer.reverse(var1 - 969826896));
                        var38 = Integer.rotateLeft(1298183137 ^ var1, 12) + 1662216058;
                        var38 = (int)(-8083365549778343089L ^ var1 ^ -4122901310398221707L);
                        var2 = (int)(var1 - -1998472432 ^ 6328168314216419231L ^ 6328168314216419231L);
                        var3 += 3;
                        continue;
                    }

                    if (var3 == 422050141) {
                        int var36 = Integer.rotateLeft(-893987800 ^ var1, 12) + -1870573549;
                        var2 = (int)(var1 - -1761313989 ^ 5955561322919229129L ^ 5955561322919229129L);
                        var36 = (Integer.rotateRight(1153595351 ^ var1, 11) - 1474961988) * 1153595351;
                        var2 = var1 - -1998472432 + 1277290823 - 1277290823;
                        var3 += 5;
                        continue;
                    }
                    break;
                case 7:
                    if (var3 == 827361975) {
                        int var32 = Integer.rotateLeft(223904293 ^ var1, 4) - -1575657034;
                        var32 = (int)(-3464908481049072817L ^ var1 ^ -6539082510482525691L);
                        var2 = var1 - -1998472432 + -1544130860 - -1544130860;
                        var32 = (Integer.rotateLeft(-1807998563 ^ var1, 5) - -140136130) * -1807998563;
                        var32 = (int)(6237080451980520271L ^ var1 ^ -2148072873796239156L);
                        var3 -= 3;
                        continue;
                    }

                    if (var3 == 734792023) {
                        int var29 = (Integer.rotateRight(-699564578 ^ var1, 13) - -138420963) * -699564577;
                        var2 = (int)(var1 - -1124582756 ^ 3911204358457485568L ^ 3911204358457485568L);
                        var29 = Integer.rotateLeft(-727920543 ^ var1, 13) + -1017455878;
                        var29 = (int)(1598353852033461071L ^ var1 ^ 128496737839579533L);

                        try {
                            var3 -= 4;
                            if ((-1003404960282931233L ^ var1 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var2 = (int)(var1 - -1998472432 ^ 2331037346999803655L ^ 2331037346999803655L);
                        } catch (UnsupportedOperationException var4) {
                            var2 = var1 - -1998472432 + 1007658242 - 1007658242;
                        }
                        continue;
                    }

                    int var10000 = (Integer.rotateLeft(-1975102152 ^ var1, 4) + -1025380093) * -1975102151;
            }

            int var60 = Integer.rotateLeft(100413089 ^ var1, 3) + -1108917062;
            var60 = (int)(-4085186403806942385L ^ var1 ^ -267820029369113780L);
            var2 = var1 - -1998472432;
        }
    }

    private static boolean id_8985(Cls_214 var0) {
        int var1 = id_8217.id_0733(-1519144486);
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -1856702952;
        if ((var2 ^ var1) != -1856702952) {
            int var10000 = Integer.rotateRight(874989506 ^ var1, 9) + 1428115385;
        }

        return var0.id_0179();
    }

    public boolean id_1277() {
        int var1 = id_8217.id_0733(948503011);
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 739075310;
        if ((var2 ^ var1) != 739075310) {
            int var10000 = Integer.rotateLeft(344220941 ^ var1, 5) - -2140808242;
            var10000 = (int)(-3010995893163463857L ^ var1 ^ 7714810310145081788L);
        }

        return false;
    }

    private void id_8980(Cls_729 var1) {
        int var4 = id_8217.id_0733(1242843260);
        var4 = Integer.rotateLeft(System.identityHashCode(this) ^ var4, 3);
        int var5 = var4 ^ 443037820;
        if ((var5 ^ var4) != 443037820) {
            id_8217.id_4097(1350332416, var4);
            int var10000 = (int)(-3581758386333909995L ^ var4 ^ -1296418599593037497L);
        }

        if (mc.field_1724 != null && var1.id_2280() instanceof class_2813 var2) {
            if (this.id_8986() && (this.id_7321() || this.id_8976 != Cls_064.id_1316)) {
                this.Cls_778.addLast(var2);
                var1.id_4322();
                this.id_8976 = Cls_064.Cls_102;
                this.id_8983();
            }
        }
    }

    private static CallSite id_8987(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -334719154;
            var15 = Integer.rotateLeft(var15 * -2051630759, 10) ^ 918422562;
            var15 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var15;
            var15 = Integer.rotateRight((var3 != null ? System.identityHashCode(var3) : 0) ^ var15, 12);
            int var16 = var15 ^ 2014388256;
            if ((var16 ^ var15) != 2014388256) {
                int var10000 = (-1809991826 ^ var15) - -35225272;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.reverse((var4 ^ id_8981 ^ var1.hashCode() ^ var5 + id_8982 + var8 * -126394935) + id_8981) ^ id_8982);
            }

            String[] var9 = id_8988(new String(var7));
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
        } catch (Throwable var17) {
            throw new BootstrapMethodError(var17);
        }
    }

    private void id_8979(Cls_024 var1) {
        int var4 = 0;
        int var2 = 413798869;
        var2 = Integer.rotateLeft(var2 * 839396125, 3) ^ 1730795159;
        var2 = System.identityHashCode(this) ^ var2;
        int var3 = Integer.reverse(Integer.reverse(var2 - 1743994192));

        while (true) {
            switch (var2 - var3) {
                case -2147381669:
                    int var116 = Integer.rotateRight(1596456042 ^ var2, 14) + -1976225775;
                    var3 = (int)(var2 - 1743994192 ^ -7463218450435376813L ^ -7463218450435376813L);
                    var116 = Integer.rotateRight(5330850 ^ var2, 3) + 238500825;
                    break;
                case -2037057957:
                    int var113 = (Integer.rotateRight(127609727 ^ var2, 3) - -265821284) * 127609727;
                    var3 = (int)(var2 - -1235978286 ^ -78255757541742416L ^ -78255757541742416L);
                    var113 = (Integer.rotateRight(146174610 ^ var2, 4) + 309690089) * 146174611;
                    var3 = var2 - 1743994192 ^ 281328257 ^ 281328257;
                    var113 = Integer.rotateRight(-1154653850 ^ var2, 10) - -1361286507;
                    var4 += 3;
                    break;
                case -1947103569:
                    int var111 = (Integer.rotateLeft(230251165 ^ var2, 4) - -1378904002) * 230251165;
                    var111 = (int)(-3527456914414441649L ^ var2 ^ 1454806828100105158L);
                    this.id_8983();
                    this.id_8976 = Cls_064.Cls_168;
                    return;
                case -1646721316:
                    int var108 = Integer.rotateRight(1712432131 ^ var2, 15) + 1619032984;
                    var108 = (int)(4785327059177365605L ^ var2 ^ 3910914594162157824L);
                    var3 = var2 - 1277506063 ^ 520341468 ^ 520341468;
                    var108 = (int)(6359467487000852038L ^ var2 ^ 5082411247600344403L);
                    var3 = var2 - 1743994192 + 1621241331 - 1621241331;
                    var4 -= 2;
                    break;
                case -1564861618:
                    int var105 = (Integer.rotateLeft(492792432 ^ var2, 6) + -1830059317) * 492792433;
                    if (this.id_8976 == Cls_064.Cls_102) {
                        try {
                            var4 -= 4;
                            if ((-8685950687009364771L ^ var2 | 1L) == 0L) {
                                throw new IllegalArgumentException();
                            }

                            var3 = var2 - -1947103569;
                        } catch (IllegalArgumentException var16) {
                            var3 = var2 - -1947103569;
                        }
                    } else {
                        var105 = (int)(-5477638896436888695L ^ var2 ^ -750736937841276378L);
                        var3 = var2 - 1498749376 ^ 1710110105 ^ 1710110105;
                        var105 = (int)(-2950155479060156737L ^ var2 ^ 2234084856643978188L);
                        var3 = var2 - 1736837235 ^ -432588731 ^ -432588731;
                        var4 += 3;
                    }
                    break;
                case -1495542721:
                    int var102 = (Integer.rotateRight(-1729660386 ^ var2, 6) - -2006619939) * -1729660385;
                    this.id_8984();
                    this.id_8976 = Cls_064.id_1316;
                    var3 = (int)(var2 - -1564861618 ^ -8819692270262718293L ^ -8819692270262718293L);
                    var102 = Integer.rotateLeft(-1014310591 ^ var2, 11) + -1305612774;
                    var102 = (int)(87951567861640015L ^ var2 ^ 1407519032012812193L);
                    var4 -= 3;
                    break;
                case -1125737635:
                    int var98 = Integer.rotateRight(-371511061 ^ var2, 16) + 1441303472;
                    if (!this.id_8986()) {
                        var98 = (int)(6108871940531506556L ^ var2 ^ -2872417204721220513L);
                        var3 = (int)(var2 - 273500824 ^ 3063085657048644781L ^ 3063085657048644781L);
                        var4--;
                    } else {
                        var98 = (int)(8655776327670112177L ^ var2 ^ 7785323006615023L);
                        var3 = var2 - 1681433641 ^ 1679343294 ^ 1679343294;
                        var98 = (int)(-7420766392284515279L ^ var2 ^ -5341205656646672423L);
                        var3 = Integer.reverse(Integer.reverse(var2 - -1564861618));
                        var4 += 4;
                    }
                    break;
                case -1000596401:
                    int var96 = (Integer.rotateLeft(-329833544 ^ var2, 16) + -1561660797) * -329833543;
                    if (mc.field_1687 == null) {
                        var96 = (int)(1516616538006068602L ^ var2 ^ -4027981577189095479L);
                        var3 = var2 - -424660675;
                        var4 -= 2;
                    } else {
                        var3 = var2 - -1125737635;
                        var4 += 5;
                    }
                    break;
                case -948209635:
                    int var94 = (Integer.rotateLeft(-1651100776 ^ var2, 6) + 428727971) * -1651100775;
                    if (!this.id_6405()) {
                        var3 = (int)(var2 - 1213116588 ^ 3458780186821190294L ^ 3458780186821190294L);
                        var94 = (Integer.rotateLeft(-19828428 ^ var2, 18) - -541436793) * -19828427;
                        var4 += 4;
                    } else {
                        var3 = var2 - -451440096;
                        var4 -= 4;
                    }
                    break;
                case -730422825:
                    int var90 = Integer.rotateRight(-1770899441 ^ var2, 5) - 1009936652;
                    var3 = var2 - -4163147 + 838547669 - 838547669;
                    var90 = Integer.rotateRight(527826599 ^ var2, 6) - -744000140;
                    var90 = (int)(-2292023932924435119L ^ var2 ^ -3625373497061773901L);
                    var3 = var2 - -405986066 ^ -593375462 ^ -593375462;
                    var90 = (int)(7613019748394270101L ^ var2 ^ 4553309192308227740L);
                    var3 = (int)(var2 - 1743994192 ^ -5931855703152380802L ^ -5931855703152380802L);
                    var4--;
                    break;
                case -680975153:
                    int var88 = (Integer.rotateLeft(-1828562224 ^ var2, 5) + -777609621) * -1828562223;
                    this.id_8983();
                    var3 = var2 - 1568023626 ^ 1047688168 ^ 1047688168;
                    var88 = Integer.rotateLeft(1808701092 ^ var2, 16) - 308403479;
                    var4 -= 2;
                    break;
                case -516607605:
                    int var84 = Integer.rotateRight(2086722275 ^ var2, 18) + 337125560;
                    var3 = Integer.reverse(Integer.reverse(var2 - -1183384020));
                    var84 = (Integer.rotateRight(-1318296301 ^ var2, 9) + -2139235192) * -1318296301;
                    var84 = (int)(-3472748885941213620L ^ var2 ^ 6909518113557852749L);
                    var3 = Integer.reverse(Integer.reverse(var2 - -143796812));
                    var84 = (int)(-9001449823089539997L ^ var2 ^ 2834860721485949945L);
                    var3 = var2 - 1743994192 ^ -1934843044 ^ -1934843044;
                    var4 += 4;
                    break;
                case -451440096:
                    int var82 = Integer.rotateLeft(-1578821759 ^ var2, 7) + -1625589798;
                    var82 = (int)(7158394350501948239L ^ var2 ^ -8212169772050584706L);
                    this.id_8989();

                    try {
                        var4 -= 2;
                        if ((-7578881465133925641L ^ var2 | 1L) == 0L) {
                            throw new IllegalArgumentException();
                        }

                        var3 = var2 - 1568023626 + 154902471 - 154902471;
                    } catch (IllegalArgumentException var13) {
                        var3 = Integer.reverse(Integer.reverse(var2 - 1568023626));
                    }
                    break;
                case -424660675:
                    int var81 = (Integer.rotateLeft(837321564 ^ var2, 9) - 260409183) * 837321565;
                    this.Cls_778.clear();
                    this.id_8976 = Cls_064.id_1316;
                    this.id_8983();
                    return;
                case -276494595:
                    int var80 = (Integer.rotateRight(-262805698 ^ var2, 17) - 516202429) * -262805697;

                    try {
                        var3 = Integer.reverse(Integer.reverse(var2 - 1743994192));
                    } catch (IllegalStateException var6) {
                        var3 = Integer.reverse(Integer.reverse(var2 - 1743994192));
                    }

                    var4 += 3;
                    break;
                case -180726697:
                    int var77 = (Integer.rotateRight(-1186017474 ^ var2, 10) - 1961408445) * -1186017473;
                    var3 = Integer.reverse(Integer.reverse(var2 - 1348966584));
                    var77 = (Integer.rotateLeft(1260054333 ^ var2, 12) - 480223134) * 1260054333;
                    var77 = (int)(-8527485629408941233L ^ var2 ^ 8030062284061064833L);

                    try {
                        var4 -= 3;
                        var3 = var2 - 1743994192 + -1955348102 - -1955348102;
                    } catch (NoSuchElementException var5) {
                        var3 = (int)(var2 - 1743994192 ^ -2122032477083022831L ^ -2122032477083022831L);
                    }

                    var4 -= 5;
                    break;
                case -38877260:
                    int var72 = Integer.rotateLeft(-647869948 ^ var2, 14) - 1464112567;
                    var3 = Integer.reverse(Integer.reverse(var2 - -281664796));
                    var72 = Integer.rotateLeft(-23414875 ^ var2, 18) - -652616650;
                    var72 = (int)(4334742782638091087L ^ var2 ^ -3584721154927372927L);
                    var72 = (int)(-2856476301718513398L ^ var2 ^ 9120037519385304422L);
                    var3 = (int)(var2 - 195288624 ^ 2230581304165832596L ^ 2230581304165832596L);
                    var72 = (int)(7227099658063175020L ^ var2 ^ 6684057441216193862L);
                    var3 = var2 - 1743994192 ^ -1637228886 ^ -1637228886;
                    break;
                case 47348267:
                    int var71 = Integer.rotateRight(1789584746 ^ var2, 16) + -284203247;
                    this.id_8984();
                    this.id_8976 = Cls_064.id_1316;
                    var3 = (int)(var2 - -948209635 ^ 5333798811677276067L ^ 5333798811677276067L);
                    var4++;
                    break;
                case 273500824:
                    int var68 = Integer.rotateRight(-640354997 ^ var2, 14) + 1697076048;
                    if (this.Cls_778.isEmpty()) {
                        var3 = Integer.reverse(Integer.reverse(var2 - -611408494));
                        var68 = Integer.rotateLeft(1792761453 ^ var2, 16) - -185725330;
                        var68 = (int)(-6311249175726724273L ^ var2 ^ 2148361170715213058L);
                        var3 = var2 - -1564861618 + -57837931 - -57837931;
                        var4--;
                    } else {
                        try {
                            var3 = (int)(var2 - 1082573001 ^ -8707417296293408878L ^ -8707417296293408878L);
                        } catch (IllegalStateException var17) {
                            var3 = var2 - 1082573001 + 1234358991 - 1234358991;
                        }
                    }
                    break;
                case 639765666:
                    int var65 = Integer.rotateRight(1851809890 ^ var2, 16) + 1644776217;
                    var3 = Integer.reverse(Integer.reverse(var2 - 1743994192));
                    var65 = Integer.rotateLeft(-1967882011 ^ var2, 4) - -801555722;
                    var65 = (int)(5189887126507154255L ^ var2 ^ -6863341683653132835L);
                    break;
                case 684154361:
                    int var64 = Integer.rotateRight(1684091654 ^ var2, 15) - 740478197;
                    var3 = var2 - 1743994192 ^ 1532776416 ^ 1532776416;
                    var4--;
                    break;
                case 809957780:
                    int var63 = (Integer.rotateLeft(979315380 ^ var2, 10) - 367250183) * 979315381;

                    try {
                        if ((-4831062667557071161L ^ var2 | 1L) == 0L) {
                            throw new IllegalStateException();
                        }

                        var3 = var2 - 1743994192 + 788963456 - 788963456;
                    } catch (IllegalStateException var9) {
                        var3 = var2 - 1743994192 ^ -39307734 ^ -39307734;
                    }
                    break;
                case 937256666:
                    int var60 = (Integer.rotateLeft(-1756830287 ^ var2, 5) + 1446080426) * -1756830287;
                    var60 = (int)(6195347302737308495L ^ var2 ^ 7667522514057758245L);
                    var3 = Integer.reverse(Integer.reverse(var2 - 1176474448));
                    var60 = (Integer.rotateLeft(1618659388 ^ var2, 15) - -1287922049) * 1618659389;

                    try {
                        var4 -= 3;
                        if ((2551713605708859443L ^ var2 | 1L) == 0L) {
                            throw new IllegalArgumentException();
                        }

                        var3 = var2 - 1743994192;
                    } catch (IllegalArgumentException var8) {
                        var3 = Integer.reverse(Integer.reverse(var2 - 1743994192));
                    }

                    var4 += 3;
                    break;
                case 1082573001:
                    int var58 = Integer.rotateRight(1580225103 ^ var2, 14) - 1815582412;
                    this.id_8984();
                    this.id_8976 = Cls_064.id_1316;
                    var3 = (int)(var2 - -797936442 ^ -347782997120743340L ^ -347782997120743340L);
                    var58 = (Integer.rotateRight(1405446642 ^ var2, 13) + 692417417) * 1405446643;
                    var3 = (int)(var2 - -1564861618 ^ 6198313779996016216L ^ 6198313779996016216L);
                    var4 -= 3;
                    break;
                case 1213116588:
                    int var55 = Integer.rotateLeft(-1054149344 ^ var2, 11) + 1754353179;
                    if (mc.field_1755 == null) {
                        var55 = (int)(2387282112447247301L ^ var2 ^ 6173707951642898323L);
                        var3 = var2 - -1794264304 + -1337253421 - -1337253421;
                        var55 = (int)(-4967759298624342909L ^ var2 ^ 1083462089061751756L);
                        var3 = (int)(var2 - 1568023626 ^ -5077802558886696327L ^ -5077802558886696327L);
                        var4 -= 3;
                    } else {
                        try {
                            var4 -= 2;
                            if ((-3485269744908376621L ^ var2 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var3 = Integer.reverse(Integer.reverse(var2 - -680975153));
                        } catch (IllegalStateException var12) {
                            var3 = var2 - -680975153;
                        }

                        var4 += 3;
                    }
                    break;
                case 1494025307:
                    int var53 = Integer.rotateRight(-173081841 ^ var2, 17) - -997325300;
                    var3 = var2 - -1049083137;
                    var53 = Integer.rotateRight(-1941512350 ^ var2, 4) + 15903769;

                    try {
                        var4 -= 2;
                        if ((-7403362706964316781L ^ var2 | 1L) == 0L) {
                            throw new UnsupportedOperationException();
                        }

                        var3 = Integer.reverse(Integer.reverse(var2 - 1743994192));
                    } catch (UnsupportedOperationException var7) {
                        var3 = (int)(var2 - 1743994192 ^ -6436188234926092356L ^ -6436188234926092356L);
                    }

                    var4 += 4;
                    break;
                case 1529647530:
                    int var51 = (Integer.rotateLeft(313080085 ^ var2, 5) - 1188792518) * 313080085;
                    var51 = (int)(-3450998490726601905L ^ var2 ^ -3233440383992590874L);

                    try {
                        var4 += 5;
                        if ((2314401588174338533L ^ var2 | 1L) == 0L) {
                            throw new NoSuchElementException();
                        }

                        var3 = (int)(var2 - 1743994192 ^ 6222356755754314987L ^ 6222356755754314987L);
                    } catch (NoSuchElementException var10) {
                        var3 = (int)(var2 - 1743994192 ^ 9118487578106952093L ^ 9118487578106952093L);
                    }
                    break;
                case 1542285630:
                    int var48 = (Integer.rotateLeft(-395481616 ^ var2, 16) + 698216267) * -395481615;
                    var48 = (int)(-1323125695844621478L ^ var2 ^ 6706422010162083479L);
                    var3 = (int)(var2 - -1367740206 ^ -249123441282391778L ^ -249123441282391778L);
                    var48 = (int)(2706104287137465694L ^ var2 ^ -399374195754277171L);
                    var3 = var2 - 1743994192 ^ -675366769 ^ -675366769;
                    var4 += 3;
                    break;
                case 1568023626:
                    int var47 = (Integer.rotateRight(-2089450918 ^ var2, 3) + -275224543) * -2089450917;
                    return;
                case 1620249742:
                    int var44 = (Integer.rotateLeft(1607935732 ^ var2, 14) - -1620355385) * 1607935733;
                    var3 = var2 - -151792165 + 2130770267 - 2130770267;
                    var44 = Integer.rotateLeft(1179573985 ^ var2, 11) + -2014667654;
                    var44 = (int)(-8864085875708597425L ^ var2 ^ 2074051776863577129L);

                    try {
                        var4++;
                        var3 = (int)(var2 - 1743994192 ^ 8925841171087286556L ^ 8925841171087286556L);
                    } catch (ArithmeticException var11) {
                        var3 = Integer.reverse(Integer.reverse(var2 - 1743994192));
                    }
                    break;
                case 1736837235:
                    int var40 = Integer.rotateLeft(-975965235 ^ var2, 11) - -116906738;
                    var40 = (int)(531809517048228687L ^ var2 ^ 5084708127760818963L);
                    if (this.id_8976 != Cls_064.Cls_168) {
                        try {
                            var3 = var2 - -948209635;
                        } catch (NoSuchElementException var14) {
                            var3 = var2 - -948209635;
                        }

                        var4 -= 2;
                    } else {
                        var40 = (int)(6778449300691391383L ^ var2 ^ 4180329855147643378L);
                        var3 = var2 - -260110352 ^ -1583969042 ^ -1583969042;
                        var40 = (int)(5409658120732429343L ^ var2 ^ 1422198032830118900L);
                        var3 = Integer.reverse(Integer.reverse(var2 - 47348267));
                        var4 += 5;
                    }
                    break;
                case 1743994192:
                    int var39 = Integer.rotateRight(273651342 ^ var2, 5) - -33498515;
                    if (mc.field_1724 == null) {
                        try {
                            var4 += 2;
                            if ((5420273240173926745L ^ var2 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var3 = Integer.reverse(Integer.reverse(var2 - -424660675));
                        } catch (NoSuchElementException var15) {
                            var3 = var2 - -424660675 ^ -1154179715 ^ -1154179715;
                        }

                        var4 -= 2;
                    } else {
                        var3 = var2 - -1000596401;
                        var4 -= 4;
                    }
                    break;
                default:
                    int var10000 = Integer.rotateRight(-171046042 ^ var2, 17) - -934215531;
                    var3 = var2 - 1743994192;
            }
        }
    }

    public static InventoryMoveModule id_3545() {
        int var0 = id_8217.id_0733(523226001);
        int var1 = var0 ^ -1892830396;
        if ((var1 ^ var0) != -1892830396) {
            int var10000 = (Integer.rotateLeft(-1878886187 ^ var0, 5) - 1957314822) * -1878886187;
            var10000 = (int)(5958498599600188239L ^ var0 ^ 5809787667767429296L);
        }

        return id_8977;
    }

    private boolean id_7321() {
        int var1 = 1507654079;
        var1 = Integer.rotateLeft(var1 * 1043897371, 28) ^ 115388289;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -85910588;
        if ((var2 ^ var1) != -85910588) {
            int var10000 = (-1556225413 ^ var1) + -1907912569;
        }

        if (!id_8079()) {
            Cls_834.id_0022();
        }

        return mc.field_1724 != null
            && mc.field_1724.field_3913 != null
            && (mc.field_1724.field_3913.field_3905 != 0.0F || mc.field_1724.field_3913.field_3907 != 0.0F);
    }

    private boolean id_8986() {
        int var1 = 405275896;
        var1 = Integer.rotateLeft(var1 * -1373348859, 18) ^ -62951385;
        int var2 = var1 ^ 1830602458;
        if ((var2 ^ var1) != 1830602458) {
            int var10000 = (1966391842 ^ var1) + 1587312098;
        }

        return mc.field_1755 instanceof class_465 && !(mc.field_1755 instanceof class_481) && !(mc.field_1755 instanceof class_471);
    }

    private void id_8983() {
        int var5 = id_8217.id_0733(-1696847707);
        var5 = Integer.rotateRight(System.identityHashCode(this) ^ var5, 5);
        int var6 = var5 ^ -1814409347;
        if ((var6 ^ var5) != -1814409347) {
            int var10000 = (Integer.rotateLeft(151414744 ^ var5, 4) + 472134243) * 151414745;
        }

        this.id_8990();
        if (this.id_1377 != null) {
            for (class_304 var4 : this.id_1377) {
                var4.method_23481(false);
            }
        }
    }

    private void id_8990() {
        int var3 = 0;
        int var1 = -2096077105;
        var1 = Integer.rotateLeft(var1 * 1299733087, 16) ^ -326193709;
        int var2 = (int)(var1 ^ -1841220874 ^ 3438214999146501749L ^ 3438214999146501749L);

        while (true) {
            var3 = var2 ^ var1;
            if (var3 > -317454403) {
                if (var3 > 623705147) {
                    if (var3 > 1341352857) {
                        if (var3 == 1425638311) {
                            int var37 = Integer.rotateRight(-1054253757 ^ var1, 11) + 1751116376;
                            var37 = (int)(-3706900246894117510L ^ var1 ^ 2219096562629489869L);
                            var2 = (int)(var1 ^ -1841220874 ^ 7409849832787980194L ^ 7409849832787980194L);
                            var3 += 5;
                            continue;
                        }

                        if (var3 == 2092898208) {
                            int var35 = Integer.rotateRight(-530174706 ^ var1, 15) - 817697773;
                            var2 = (var1 ^ -501397627) + -1187708039 - -1187708039;
                            var35 = Integer.rotateLeft(-1644933748 ^ var1, 6) - 619905839;
                            var2 = var1 ^ -1841220874 ^ 1832934246 ^ 1832934246;
                            var3 -= 5;
                            continue;
                        }

                        int var10000 = (Integer.rotateLeft(-691371176 ^ var1, 13) + 115574499) * -691371175;
                    } else {
                        if (var3 == 681347004) {
                            int var40 = (Integer.rotateLeft(-44286736 ^ var1, 18) + -1299644341) * -44286735;
                            var2 = var1 ^ 1800819249;
                            var40 = (Integer.rotateRight(612240915 ^ var1, 7) + 1872843656) * 612240915;
                            var2 = (int)(var1 ^ -1841220874 ^ 6771649398978849809L ^ 6771649398978849809L);
                            var3 -= 4;
                            continue;
                        }

                        if (var3 == 1341352857) {
                            int var39 = (Integer.rotateRight(358746970 ^ var1, 5) + -1690501343) * 358746971;

                            try {
                                var2 = (int)(var1 ^ -1841220874 ^ -2767213802788129326L ^ -2767213802788129326L);
                            } catch (IllegalStateException var6) {
                                var2 = var1 ^ -1841220874;
                            }

                            var3 -= 3;
                            continue;
                        }
                    }
                } else {
                    if (var3 == -63422175) {
                        int var48 = Integer.rotateLeft(-390360568 ^ var1, 16) + 856968755;
                        if (mc.field_1690 == null) {
                            var2 = (var1 ^ 270117019) + 129497517 - 129497517;
                            var48 = Integer.rotateLeft(-1164404019 ^ var1, 10) - -1663541746;
                            var48 = (int)(8658791439638260559L ^ var1 ^ -7741543610990371451L);
                            var2 = var1 ^ -317454403;
                            var3 -= 2;
                        } else {
                            var2 = var1 ^ -1182752144;
                            var48 = (Integer.rotateLeft(-1968387811 ^ var1, 4) - -817235522) * -1968387811;
                            var48 = (int)(5196704407837010767L ^ var1 ^ 3688592243275939309L);
                            var3 += 2;
                        }
                        continue;
                    }

                    if (var3 == 88834267) {
                        int var44 = (Integer.rotateLeft(-953576263 ^ var1, 11) + 577151394) * -953576263;
                        var44 = (int)(403980930858150735L ^ var1 ^ -8612990138886543641L);
                        var2 = var1 ^ 1737376487;
                        var44 = (Integer.rotateLeft(778237909 ^ var1, 8) - -1571184122) * 778237909;
                        var44 = (int)(-1382506231967192241L ^ var1 ^ 5665672479691535473L);

                        try {
                            if ((-3926440439262331173L ^ var1 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var2 = var1 ^ -1841220874 ^ -217022055 ^ -217022055;
                        } catch (IllegalStateException var7) {
                            var2 = var1 ^ -1841220874 ^ 577571502 ^ 577571502;
                        }

                        var3 += 3;
                        continue;
                    }

                    int var42 = (Integer.rotateRight(1211293082 ^ var1, 12) + -1031375647) * 1211293083;
                    if (var3 == 623705147) {
                        var42 = (Integer.rotateLeft(1502435900 ^ var1, 14) - -595882881) * 1502435901;

                        try {
                            var3++;
                            if ((-2384337387644162375L ^ var1 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var2 = Integer.reverse(Integer.reverse(var1 ^ -1841220874));
                        } catch (IllegalStateException var8) {
                            var2 = Integer.reverse(Integer.reverse(var1 ^ -1841220874));
                        }
                        continue;
                    }
                }
            } else if (var3 > -1287059487) {
                if (var3 > -1182752144) {
                    if (var3 == -991991487) {
                        int var54 = (Integer.rotateLeft(-1980341000 ^ var1, 4) + -1187784381) * -1980340999;
                        var2 = var1 ^ 1279983868 ^ 1207517183 ^ 1207517183;
                        var54 = Integer.rotateLeft(-1600764448 ^ var1, 7) + 1989154139;

                        try {
                            if ((5543854584230838891L ^ var1 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var2 = (int)(var1 ^ -1841220874 ^ -8550324613687425506L ^ -8550324613687425506L);
                        } catch (NoSuchElementException var5) {
                            var2 = Integer.reverse(Integer.reverse(var1 ^ -1841220874));
                        }

                        var3 -= 5;
                        continue;
                    }

                    if (var3 == -317454403) {
                        int var53 = Integer.rotateRight(1379672750 ^ var1, 13) - -106573235;
                        return;
                    }
                } else {
                    if (var3 == -1227102448) {
                        int var59 = (Integer.rotateRight(-941747238 ^ var1, 11) + 943851169) * -941747237;
                        var2 = var1 ^ -1549661157 ^ 362269037 ^ 362269037;
                        var59 = Integer.rotateRight(-1433024090 ^ var1, 8) - -1400829355;
                        var2 = var1 ^ -1795614218;
                        var59 = (Integer.rotateLeft(-1328223820 ^ var1, 9) - 1847979015) * -1328223819;
                        var2 = (int)(var1 ^ -1841220874 ^ 8587097526904745709L ^ 8587097526904745709L);
                        continue;
                    }

                    if (var3 == -1182752144) {
                        int var57 = Integer.rotateRight(1407063951 ^ var1, 13) - 742553996;
                        class_304[] var10001 = new class_304[970429201 ^ 970429207];
                        var10001[0] = mc.field_1690.field_1894;
                        var10001[1] = mc.field_1690.field_1881;
                        var10001[2] = mc.field_1690.field_1913;
                        var10001[3] = mc.field_1690.field_1849;
                        var10001[4] = mc.field_1690.field_1903;
                        var10001[5] = mc.field_1690.field_1867;
                        this.id_1377 = var10001;
                        var2 = Integer.reverse(Integer.reverse(var1 ^ -940347082));
                        var57 = Integer.rotateLeft(-188096984 ^ var1, 17) + -1462794733;
                        var2 = Integer.reverse(Integer.reverse(var1 ^ -317454403));
                        var3 -= 3;
                        continue;
                    }

                    int var56 = Integer.rotateRight(1751769130 ^ var1, 16) + -1456487343;
                }
            } else {
                if (var3 == -1841220874) {
                    int var70 = Integer.rotateLeft(-1872568604 ^ var1, 5) - -2141807401;
                    if (this.id_1377 == null) {
                        try {
                            var3 += 3;
                            if ((-8662806258519620589L ^ var1 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var2 = (int)(var1 ^ -63422175 ^ -6867697382344570555L ^ -6867697382344570555L);
                        } catch (UnsupportedOperationException var10) {
                            var2 = (int)(var1 ^ -63422175 ^ 2818618613426611264L ^ 2818618613426611264L);
                        }

                        var3 += 5;
                    } else {
                        try {
                            var3 += 2;
                            if ((8210350992812529319L ^ var1 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var2 = Integer.reverse(Integer.reverse(var1 ^ -317454403));
                        } catch (NoSuchElementException var9) {
                            var2 = (var1 ^ -317454403) + 2146540517 - 2146540517;
                        }

                        var3 -= 5;
                    }
                    continue;
                }

                if (var3 == -1456454756) {
                    int var65 = Integer.rotateLeft(-137152595 ^ var1, 17) - 116481326;
                    var65 = (int)(3846524401173719887L ^ var1 ^ -3580217555300006126L);
                    var2 = Integer.reverse(Integer.reverse(var1 ^ 1326871280));
                    var65 = (Integer.rotateLeft(882900245 ^ var1, 9) - 1673348294) * 882900245;
                    var65 = (int)(-707818134495237297L ^ var1 ^ 6566392405165621643L);
                    var2 = (var1 ^ -1841220874) + -1999761039 - -1999761039;
                    var65 = Integer.rotateLeft(950984268 ^ var1, 10) - -511014289;
                    continue;
                }

                int var62 = (Integer.rotateRight(-219999693 ^ var1, 17) + 1843188584) * -219999693;
                if (var3 == -1287059487) {
                    var62 = Integer.rotateLeft(-686092060 ^ var1, 13) - 279227095;

                    try {
                        if ((-505582115355201101L ^ var1 | 1L) == 0L) {
                            throw new NoSuchElementException();
                        }

                        var2 = var1 ^ -1841220874;
                    } catch (NoSuchElementException var4) {
                        var2 = var1 ^ -1841220874;
                    }

                    var3 += 4;
                    continue;
                }
            }

            int var63 = (Integer.rotateRight(877271707 ^ var1, 9) + 1498863616) * 877271707;
            var2 = (int)(var1 ^ -1841220874 ^ -9181302815231181522L ^ -9181302815231181522L);
        }
    }

    private void id_8989() {
        try {
            int var7 = -1704552397;
            var7 = Integer.rotateLeft(var7 * 1980052287, 25) ^ 2074022284;
            var7 = Integer.rotateLeft(System.identityHashCode(this) ^ var7, 13);
            int var8 = var7 ^ 1048736694;
            if ((var8 ^ var7) != 1048736694) {
                int var10000 = (-1528501371 ^ var7) + 1797512181;
            }

            if ((487 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var9) {
            throw null;
        }

        this.id_8990();
        if (this.id_1377 != null) {
            long var1 = mc.method_22683().method_4490();

            for (class_304 var6 : this.id_1377) {
                var6.method_23481(class_3675.method_15987(var1, id_8991(var6).method_1444()));
            }
        }
    }

    private void id_8984() {
        int var2 = id_8217.id_0733(33464836);
        int var3 = var2 ^ -242649524;
        if ((var3 ^ var2) != -242649524) {
            int var10000 = Integer.rotateLeft(-260582328 ^ var2, 17) + 585126899;
        }

        if (!this.Cls_778.isEmpty()) {
            if (mc.method_1562() == null) {
                this.Cls_778.clear();
                Moondlc.id_0872
                    .warn(
                        id_7566(
                            "ç³½æ˜¹à¬˜â±¡í…¼ï©†é¾«è‚ƒê—¥äº¸ç—á”¯ã¸‰âŒì‘®\ue94béŠ­ëŸ€å¢’ç·¼æ››à ¡â´±í˜‚id_8992é±šè†º\uaafaä¾…çƒ­á—„ã»•â€¼ì”„\uee78éŒ‚ë‘Ÿå¦±äŠŒæŸ§id_8993â·‹íœ¶\uf84aéµ±è™´ê­’ä³®ç†‡á«¥ã¿¯\u20c5ì¨¢\uef16é€”ë”¶å¹™äŽ©æ’à¦žã‹¹\ud7c9ï¤µ\ue27eèœê¡£ä´‹çš·á®³ã²•â‡¹ì«‡\uec28é„´ë¨’å½¨ä‰æ•™",
                            -1151703882 ^ -1902767437,
                            451057556 + 387929212,
                            id_8719(1626251204 ^ 40290851, 28)
                        )
                    );
            } else {
                class_2813 var1;
                while ((var1 = (class_2813)this.Cls_778.pollFirst()) != null) {
                    id_8666(this, var1);
                }
            }
        }
    }

    private void id_8994(class_2596 var1) {
        int var5 = -411972325;
        var5 = Integer.rotateLeft(var5 * -342146669, 28) ^ 49845900;
        int var6 = var5 ^ -122210573;
        if ((var6 ^ var5) != -122210573) {
            int var10000 = (533134312 ^ var5) + -111769470;
        }

        if (mc.method_1562() != null) {
            boolean var2 = Cls_768.id_4385;
            Cls_768.id_4385 = true;

            try {
                mc.method_1562().method_52787(var1);
            } catch (RuntimeException var9) {
                Moondlc.id_0872.error("Failed to send a delayed inventory packet", var9);
            } finally {
                Cls_768.id_4385 = var2;
            }
        }
    }

    private static boolean id_8079() {
        int var0 = -966027482;
        var0 = Integer.rotateLeft(var0 * 1673235167, 18) ^ 431560441;
        int var1 = var0 ^ 1042942571;
        if ((var1 ^ var0) != 1042942571) {
            int var10000 = (-129917619 ^ var0) + -897134770;
        }

        return Cls_834.id_0021();
    }

    private static void id_8562(InventoryMoveModule var0) {
        int var1 = 449783974;
        var1 = Integer.rotateLeft(var1 * 1392790809, 20) ^ -1395375933;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 17);
        int var2 = var1 ^ 240568875;
        if ((var2 ^ var1) != 240568875) {
            int var10000 = (345629325 ^ var1) + -1891362509;
        }

        var0.id_8983();
    }

    private static String id_7566(String var0, int var1, int var2, int var3) {
        int var4 = 1012246984;
        var4 = Integer.rotateLeft(var4 * 447988911, 5) ^ 652372887;
        var4 = Integer.rotateRight(var1 ^ var4, 12);
        var4 = var2 ^ var4;
        int var5 = var4 ^ 915655486;
        if ((var5 ^ var4) != 915655486) {
            int var10000 = (180773622 ^ var4) - -1179902346;
        }

        return id_8995(var0, var1, var2, var3);
    }

    private static String id_7249(String var0, int var1, int var2, int var3) {
        int var4 = id_8217.id_0733(-1674863987);
        var4 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var4, 3);
        int var5 = var4 ^ 1181349912;
        if ((var5 ^ var4) != 1181349912) {
            int var10000 = (Integer.rotateLeft(-633183595 ^ var4, 14) - 1919389510) * -633183595;
            var10000 = (int)(1797161273915665231L ^ var4 ^ 7214910751507061808L);
        }

        return id_8995(var0, var1, var2, var3);
    }

    private static class_306 id_8991(class_304 var0) {
        int var1 = 893052272;
        var1 = Integer.rotateLeft(var1 * 1932050169, 22) ^ -1803733017;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 1288420047;
        if ((var2 ^ var1) != 1288420047) {
            int var10000 = (2045861823 ^ var1) + 194630821;
        }

        return var0.method_1429();
    }

    private static boolean id_5006(Cls_214 var0) {
        int var1 = -889373317;
        var1 = Integer.rotateLeft(var1 * -718839797, 6) ^ 641882310;
        int var2 = var1 ^ -2010534308;
        if ((var2 ^ var1) != -2010534308) {
            int var10000 = (1121227559 ^ var1) - -300723699;
        }

        return var0.id_0179();
    }

    private static int id_8719(int var0, int var1) {
        int var2 = id_8217.id_0733(417917993);
        var2 = var1 ^ var2;
        int var3 = var2 ^ 1396093181;
        if ((var3 ^ var2) != 1396093181) {
            int var10000 = (Integer.rotateLeft(1272863956 ^ var2, 12) - 877321447) * 1272863957;
        }

        return Integer.rotateLeft(var0, var1);
    }

    private static String[] id_8988(String var0) {
        int var5 = 2145661259;
        var5 = Integer.rotateLeft(var5 * 1408566661, 19) ^ 688609609;
        int var6 = var5 ^ -1635990670;
        if ((var6 ^ var5) != -1635990670) {
            int var10000 = (-510070215 ^ var5) + 1069645783;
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

    private static void id_8666(InventoryMoveModule var0, class_2596 var1) {
        int var2 = -629960875;
        var2 = Integer.rotateLeft(var2 * -1052795501, 20) ^ -712371451;
        int var3 = var2 ^ 524771391;
        if ((var3 ^ var2) != 524771391) {
            int var10000 = (-986386582 ^ var2) - -132758755;
        }

        var0.id_8994(var1);
    }

    private static String id_8995(String var0, int var1, int var2, int var3) {
        int var6 = -605937485;
        var6 = Integer.rotateLeft(var6 * 1850112545, 15) ^ 1893056936;
        var6 = var2 ^ var6;
        var6 = Integer.rotateRight(var3 ^ var6, 11);
        int var7 = var6 ^ 813171323;
        if ((var7 ^ var6) != 813171323) {
            int var10000 = (-342220088 ^ var6) - -206130603;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ -656298541 ^ var2 - var5) + id_7103, 11) ^ id_0999 + var5 * -1749228263);
        }

        return new String(var4);
    }

    private boolean id_6405() {
        try {
            int var3 = -826735436;
            var3 = Integer.rotateLeft(var3 * -47885483, 8) ^ -827824737;
            var3 = Integer.rotateLeft(System.identityHashCode(this) ^ var3, 8);
            int var4 = var3 ^ 547775969;
            if ((var4 ^ var3) != 547775969) {
                int var10000 = (-299933355 ^ var3) + -695624710;
            }

            if ((396 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var5) {
            throw null;
        }

        if (mc.field_1755 != null && !(mc.field_1755 instanceof class_408) && !(mc.field_1755 instanceof class_498) && !(mc.field_1755 instanceof class_471)) {
            boolean var1 = this.id_8986() && id_8985(this.id_3803);
            boolean var2 = mc.field_1755 instanceof Cls_716 && id_5006(this.id_1872);
            return var1 || var2;
        } else {
            return false;
        }
    }

    private static CallSite t6l3pcwe6o1sxu(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ bcfc30vnop ^ var1.hashCode()) + var5 + b182z93knlmqc + var8 ^ bcfc30vnop, 25) + b182z93knlmqc
                );
            }

            String[] var9 = bvpmxikjiqn7d(new String(var7));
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

    private static String[] bvpmxikjiqn7d(String var0) {
        return var0.split("\u0006\u0014", -1);
    }
}
