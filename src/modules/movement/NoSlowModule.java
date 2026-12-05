package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.NoSuchElementException;
import net.minecraft.class_1799;
import net.minecraft.class_1839;
import net.minecraft.class_746;

@ModuleInfo(name = "NoSlow", category = ModuleCategory.id_2773, desc = "Controls item-use slowdown without packet spam")
public class NoSlowModule extends ModuleBase {
    private final Cls_575 id_9989 = new Cls_575(this, "Profile");
    private final Cls_743 id_9990 = new Cls_743(this.id_9989, "Grim Pulse").id_1416();
    private final Cls_743 id_9868 = new Cls_743(this.id_9989, "Full Speed");
    private final Cls_743 id_8054 = new Cls_743(this.id_9989, "Vanilla");
    private final Cls_214 id_2603 = new Cls_214(this, "Consumables").id_0305(true);
    private final Cls_214 id_4074 = new Cls_214(this, "Shields").id_0305(true);
    private final Cls_214 id_0738 = new Cls_214(this, "Ranged Items").id_0305(true);
    private int Cls_659;
    private boolean id_0329;
    private static NoSlowModule id_9991;
    private final Cls_255<Cls_024> id_1332 = this::id_7844;
    private final Cls_255<Cls_569> id_9992 = this::id_9993;
    private static final int id_4401 = 1567498674;
    private static final int id_9994 = -1406406044;
    private static final int id_3585 = 926203288;
    private static final int id_9995 = -764710581;
    private static final int o6kb7edv0 = -1393805597;
    private static final int hv944ypm1p = -1783813683;

    public NoSlowModule() {
        id_9991 = this;
    }



    @Override
    public void nt() {
        int var1 = -2090230475;
        var1 = Integer.rotateLeft(var1 * -1682981965, 6) ^ 224291157;
        int var2 = var1 ^ 377737455;
        if ((var2 ^ var1) != 377737455) {
            int var10000 = (-1779806758 ^ var1) + 1760206802;
        }

        this.id_4722();
    }

    @Override
    public void nc() {
        int var1 = 310573583;
        var1 = Integer.rotateLeft(var1 * -1486764139, 23) ^ 1521037369;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 28);
        int var2 = var1 ^ -600616612;
        if ((var2 ^ var1) != -600616612) {
            int var10000 = (-827217069 ^ var1) - -841831140;
        }

        this.id_4722();
    }

    public static NoSlowModule id_6926() {
        int var0 = 1887145556;
        var0 = Integer.rotateLeft(var0 * -1118954533, 16) ^ -839774413;
        int var1 = var0 ^ 2011491844;
        if ((var1 ^ var0) != 2011491844) {
            int var10000 = (127885392 ^ var0) - 1846674518;
        }

        return id_9991;
    }

    public boolean id_9996() {
        try {
            int var1 = -731593851;
            var1 = Integer.rotateLeft(var1 * 1431148993, 18) ^ -515251729;
            int var2 = var1 ^ -46420236;
            if ((var2 ^ var1) != -46420236) {
                int var10000 = (694119793 ^ var1) + -837976187;
            }

            if ((438 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        int var5 = this.id_0007() && !this.id_8054.id_0328() && mc.field_1724 != null && mc.field_1724.method_6115() && this.Cls_650() && this.id_0329 ? 1 : 0;
        if (Cls_834.id_0661() == 0) {
            var5 ^= 56495;
        }

        return var5 != 0;
    }

    public boolean Cls_729() {
        int var1 = 1451292197;
        var1 = Integer.rotateLeft(var1 * -836055849, 9) ^ -859539013;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 809430416;
        if ((var2 ^ var1) != 809430416) {
            int var10000 = (1723734965 ^ var1) + -905483312;
        }

        int var5 = id_9997(this) && !this.id_8054.id_0328() && mc.field_1724 != null && mc.field_1724.method_6115() && !id_9998(mc.field_1724) && this.Cls_650() ? 1 : 0;
        if (Cls_834.id_0661() == 0) {
            var5 ^= 31700;
        }

        return var5 != 0;
    }

    private static CallSite uqnvi4ut(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ o6kb7edv0 ^ var1.hashCode()) + var5 + hv944ypm1p + var8 ^ o6kb7edv0, 5) + hv944ypm1p
                );
            }

            String[] var9 = hhwrwl3c6g(new String(var7));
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

    private void id_7844(Cls_024 var1) {
        try {
            int var2 = 240528270;
            var2 = Integer.rotateLeft(var2 * -759072899, 11) ^ 1940544122;
            int var3 = var2 ^ 217483258;
            if ((var3 ^ var2) != 217483258) {
                int var10000 = (44084340 ^ var2) - 360484138;
            }

            if ((955 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var4) {
            throw null;
        }

        if (mc.field_1724 != null && mc.field_1724.method_6115() && this.Cls_650()) {
            this.Cls_659++;
            this.id_0329 = this.id_9868.id_0328() || this.id_9990.id_0328() && (this.Cls_659 & 1) == 1;
        } else {
            this.id_4722();
        }
    }

    private void id_9993(Cls_569 var1) {
        int var4 = 0;
        int var2 = -1089564956;
        var2 = Integer.rotateLeft(var2 * -95422501, 14) ^ 1579178189;
        int var3 = Integer.rotateLeft(var2 ^ -373076967, 9);

        while (true) {
            var4 = Integer.rotateRight(var3, 9) ^ var2;
            if (var4 == -300810338) {
                int var10000 = Integer.rotateRight(-1767650553 ^ var2, 5) - 1110652180;
                var3 = (int)(Integer.rotateLeft(var2 ^ -373076967, 9) ^ -1000254491087731786L ^ -1000254491087731786L);
                var4 -= 5;
            } else if (var4 != 881785829) {
                int var46 = Integer.rotateRight(-1670699057 ^ var2, 6) - -178818740;
                if (var4 != 260498355) {
                    switch (var4) {
                        case -1712507383:
                            var46 = (Integer.rotateLeft(1968783376 ^ var2, 17) + 975986987) * 1968783377;
                            var1.id_4322();

                            try {
                                if ((-1551745139604968871L ^ var2 | 1L) == 0L) {
                                    throw new ArithmeticException();
                                }

                                var3 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var2 ^ -979446247, 9)));
                            } catch (ArithmeticException var11) {
                                var3 = Integer.rotateLeft(var2 ^ -979446247, 9) ^ -1693088063 ^ -1693088063;
                            }

                            var4 += 2;
                            break;
                        case -1017687649:
                            var46 = (Integer.rotateRight(1429692091 ^ var2, 13) + 1444026336) * 1429692091;
                            var3 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var2 ^ 2095215521, 9)));
                            var46 = (Integer.rotateRight(-1702219078 ^ var2, 6) + -1155939391) * -1702219077;
                            var3 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var2 ^ -373076967, 9)));
                            var4++;
                            break;
                        case -979446247:
                            var46 = Integer.rotateRight(810711663 ^ var2, 9) - -564497748;
                            return;
                        case -967348652:
                            var46 = (Integer.rotateLeft(-843859492 ^ var2, 12) - -316596001) * -843859491;

                            try {
                                if ((-3823118554555050541L ^ var2 | 1L) == 0L) {
                                    throw new ArithmeticException();
                                }

                                var3 = Integer.rotateLeft(var2 ^ -373076967, 9);
                            } catch (ArithmeticException var5) {
                                var3 = Integer.rotateLeft(var2 ^ -373076967, 9) ^ -1346880458 ^ -1346880458;
                            }

                            var4 += 5;
                            break;
                        case -917781967:
                            var46 = (Integer.rotateRight(-2065342177 ^ var2, 3) - 472146428) * -2065342177;
                            var3 = Integer.rotateLeft(var2 ^ 517959261, 9);
                            var46 = Integer.rotateRight(-169732722 ^ var2, 17) - -893502611;
                            var3 = (int)(Integer.rotateLeft(var2 ^ 1590484951, 9) ^ -7625659280355601695L ^ -7625659280355601695L);
                            var46 = Integer.rotateRight(182087338 ^ var2, 4) + 1422984657;
                            var3 = Integer.rotateLeft(var2 ^ -373076967, 9) + 313056800 - 313056800;
                            var4 += 4;
                            break;
                        case -800876210:
                            var46 = Integer.rotateRight(522347595 ^ var2, 6) + -913849264;
                            if (this.id_9996()) {
                                var3 = Integer.rotateLeft(var2 ^ 871178514, 9) + 848188419 - 848188419;
                                var46 = (Integer.rotateLeft(268438201 ^ var2, 5) + -195105886) * 268438201;
                                var46 = (int)(-3264365892379284657L ^ var2 ^ -5442456001217820492L);
                                var3 = Integer.rotateLeft(var2 ^ -1712507383, 9) + 206310101 - 206310101;
                                var4++;
                            } else {
                                var3 = Integer.rotateLeft(var2 ^ -979446247, 9) ^ 1651171846 ^ 1651171846;
                                var4--;
                            }
                            break;
                        case -467727962:
                            var46 = Integer.rotateLeft(-328549495 ^ var2, 16) + -1521855278;
                            var46 = (int)(3375471784220748623L ^ var2 ^ -3019519401692368799L);
                            var3 = (int)(Integer.rotateLeft(var2 ^ -553607640, 9) ^ -4273212275393861228L ^ -4273212275393861228L);
                            var46 = (Integer.rotateRight(-1222842754 ^ var2, 9) - 819824765) * -1222842753;

                            try {
                                var4++;
                                var3 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var2 ^ -373076967, 9)));
                            } catch (UnsupportedOperationException var6) {
                                var3 = Integer.rotateLeft(var2 ^ -373076967, 9);
                            }

                            var4 += 5;
                            break;
                        case -373076967:
                            var46 = (Integer.rotateRight(378274266 ^ var2, 5) + -1085155167) * 378274267;
                            if (Cls_834.id_0021()) {
                                try {
                                    var4 += 3;
                                    if ((3812657928733899915L ^ var2 | 1L) == 0L) {
                                        throw new ArithmeticException();
                                    }

                                    var3 = Integer.rotateLeft(var2 ^ -800876210, 9) ^ -868640204 ^ -868640204;
                                } catch (ArithmeticException var12) {
                                    var3 = Integer.rotateLeft(var2 ^ -800876210, 9) ^ -1592399735 ^ -1592399735;
                                }

                                var4++;
                            } else {
                                var3 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var2 ^ -2086302305, 9)));
                                var46 = Integer.rotateRight(-1109012222 ^ var2, 10) + 53603961;
                                var3 = Integer.rotateLeft(var2 ^ -18493881, 9) ^ 1182043920 ^ 1182043920;
                                var4++;
                            }
                            break;
                        case -18493881:
                            var46 = Integer.rotateRight(-34533206 ^ var2, 18) + -997284911;
                            Cls_834.id_0022();
                            var3 = Integer.rotateLeft(var2 ^ -2071480102, 9);
                            var46 = (Integer.rotateLeft(1236919408 ^ var2, 12) + -236959541) * 1236919409;
                            var3 = Integer.rotateLeft(var2 ^ -800876210, 9);
                            var4 += 3;
                            break;
                        case 11592827:
                            var46 = (Integer.rotateLeft(-1767138571 ^ var2, 5) - 1126523622) * -1767138571;
                            var46 = (int)(6059932807870081871L ^ var2 ^ -7719025612853541405L);
                            var3 = (int)(Integer.rotateLeft(var2 ^ 256771805, 9) ^ -264007714016888019L ^ -264007714016888019L);
                            var46 = Integer.rotateRight(-1647888541 ^ var2, 6) + 528307256;
                            var3 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var2 ^ 149719504, 9)));
                            var46 = Integer.rotateRight(-671308670 ^ var2, 13) + 737512185;
                            var3 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var2 ^ -373076967, 9)));
                            break;
                        case 1063644964:
                            var46 = Integer.rotateRight(-1714420565 ^ var2, 6) + -1534185488;

                            try {
                                var4--;
                                if ((-8240608904115914779L ^ var2 | 1L) == 0L) {
                                    throw new NoSuchElementException();
                                }

                                var3 = Integer.rotateLeft(var2 ^ -373076967, 9) ^ 329142944 ^ 329142944;
                            } catch (NoSuchElementException var7) {
                                var3 = Integer.rotateLeft(var2 ^ -373076967, 9) + 1121531397 - 1121531397;
                            }

                            var4 -= 4;
                            break;
                        case 1141143321:
                            var46 = Integer.rotateRight(-932953465 ^ var2, 12) - 1216458132;
                            var3 = Integer.rotateLeft(var2 ^ -710719709, 9) + -1960359939 - -1960359939;
                            var46 = (Integer.rotateRight(991832282 ^ var2, 10) + 755274145) * 991832283;
                            var3 = Integer.rotateLeft(var2 ^ -373076967, 9) ^ 1701303277 ^ 1701303277;
                            break;
                        case 1187633278:
                            var46 = Integer.rotateRight(-985424254 ^ var2, 11) + -410136327;
                            var3 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var2 ^ 1378426445, 9)));
                            var46 = (Integer.rotateLeft(-832790959 ^ var2, 12) + 26528522) * -832790959;
                            var46 = (int)(931735413995137871L ^ var2 ^ -7086269865207942131L);
                            var3 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var2 ^ 859312438, 9)));
                            var46 = (Integer.rotateRight(1219013075 ^ var2, 12) + -792055864) * 1219013075;
                            var3 = Integer.rotateLeft(var2 ^ -373076967, 9) + 22147896 - 22147896;
                            break;
                        case 1486021024:
                            var46 = (Integer.rotateLeft(-614192715 ^ var2, 14) - -1786860506) * -614192715;
                            var46 = (int)(1861824514817846095L ^ var2 ^ -981640570307240324L);
                            var3 = Integer.rotateLeft(var2 ^ 1644527570, 9);
                            var46 = (Integer.rotateLeft(-930810755 ^ var2, 12) - 1282882142) * -930810755;
                            var46 = (int)(735874820714326863L ^ var2 ^ 5327902507638831549L);

                            try {
                                if ((5270299440269513863L ^ var2 | 1L) == 0L) {
                                    throw new NoSuchElementException();
                                }

                                var3 = Integer.rotateLeft(var2 ^ -373076967, 9) ^ 165097252 ^ 165097252;
                            } catch (NoSuchElementException var8) {
                                var3 = Integer.rotateLeft(var2 ^ -373076967, 9) ^ -1479078256 ^ -1479078256;
                            }

                            var4 += 5;
                            break;
                        case 1548990765:
                            var46 = (Integer.rotateLeft(-936345552 ^ var2, 12) + 1111303435) * -936345551;
                            var3 = Integer.rotateLeft(var2 ^ -689934609, 9);
                            var46 = Integer.rotateRight(-1940262138 ^ var2, 4) - 54660341;

                            try {
                                var4 += 4;
                                if ((-4233537711778884237L ^ var2 | 1L) == 0L) {
                                    throw new ArithmeticException();
                                }

                                var3 = Integer.rotateLeft(var2 ^ -373076967, 9) + -767570978 - -767570978;
                            } catch (ArithmeticException var9) {
                                var3 = Integer.rotateLeft(var2 ^ -373076967, 9);
                            }

                            var4 += 5;
                            break;
                        case 1826190460:
                            var46 = Integer.rotateLeft(-502137023 ^ var2, 15) + 1686865946;
                            var46 = (int)(2351813024103590735L ^ var2 ^ 6883896178895350935L);
                            var46 = (int)(6700525663473254058L ^ var2 ^ -1990912232171301845L);
                            var3 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var2 ^ -373076967, 9)));
                            break;
                        default:
                            var46 = Integer.rotateRight(1445923234 ^ var2, 13) + 1947191769;
                            var3 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var2 ^ -373076967, 9)));
                    }
                } else {
                    var46 = Integer.rotateLeft(682607689 ^ var2, 8) + -240753646;
                    var46 = (int)(-1576987247392789681L ^ var2 ^ 2997289700474517995L);
                    var3 = Integer.rotateLeft(var2 ^ -373076967, 9) + -213828370 - -213828370;
                    var46 = (Integer.rotateLeft(1714106545 ^ var2, 15) + 1670939818) * 1714106545;
                    var46 = (int)(-6586058655251764401L ^ var2 ^ -4582268472389999390L);
                    var4 += 4;
                }
            } else {
                int var90 = Integer.rotateRight(-1684095294 ^ var2, 6) + -594102087;
                var3 = Integer.rotateLeft(var2 ^ -1300006493, 9) ^ -306030841 ^ -306030841;
                var90 = Integer.rotateRight(144299847 ^ var2, 4) - 251572436;

                try {
                    if ((7112799061253037661L ^ var2 | 1L) == 0L) {
                        throw new IllegalStateException();
                    }

                    var3 = Integer.rotateLeft(var2 ^ -373076967, 9) + -825125404 - -825125404;
                } catch (IllegalStateException var10) {
                    var3 = (int)(Integer.rotateLeft(var2 ^ -373076967, 9) ^ 3109020678417778286L ^ 3109020678417778286L);
                }

                var4 += 5;
            }
        }
    }

    private static CallSite Cls_543(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -1634908434;
            var15 = Integer.rotateLeft(var15 * 1128497323, 17) ^ 1747099891;
            var15 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var15;
            var15 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var15;
            int var16 = var15 ^ 1672357627;
            if ((var16 ^ var15) != 1672357627) {
                int var10000 = (-48013291 ^ var15) - -1776734063;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateLeft(var4 ^ id_3585 ^ var1.hashCode() ^ var5 + id_9995 ^ var8 * 808820573 ^ id_3585, 18) ^ id_9995);
            }

            String[] var9 = id_9999(new String(var7));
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

    // $VF: Unable to simplify switch on enum
    // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
    private boolean Cls_650() {
        try {
            int var2 = 1502341828;
            var2 = Integer.rotateLeft(var2 * 1566154535, 24) ^ 895232123;
            var2 = Integer.rotateLeft(System.identityHashCode(this) ^ var2, 18);
            int var3 = var2 ^ 1522879810;
            if ((var3 ^ var2) != 1522879810) {
                int var10000 = (55486342 ^ var2) - -2049429612;
            }

            if ((471 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var4) {
            throw null;
        }

        if (mc.field_1724 != null && Cls_307(mc.field_1724)) {
            class_1839 var1 = id_7440(mc.field_1724).method_7976();

            return switch (var1.ordinal()) {
                case 1, 2 -> this.id_2603.id_0179();
                case 3 -> this.id_4074.id_0179();
                case 4, 5, 6, 7, 8, 9 -> id_3203(this.id_0738);
                default -> false;
            };
        } else {
            return false;
        }
    }

    private static String id_10001(String var0, int var1, int var2, int var3) {
        int var6 = 1735087351;
        var6 = Integer.rotateLeft(var6 * -1930944531, 14) ^ -613993942;
        var6 = var2 ^ var6;
        var6 = var3 ^ var6;
        int var7 = var6 ^ 804876799;
        if ((var7 ^ var6) != 804876799) {
            int var10000 = (1217537288 ^ var6) - 1023695554;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ (Integer.reverse((var1 ^ var3 ^ 1014815644) + var2 ^ var5 * -932144953) ^ id_4401) + id_9994);
        }

        return new String(var4);
    }

    private static boolean id_3203(Cls_214 var0) {
        int var1 = -1298195758;
        var1 = Integer.rotateLeft(var1 * -1598775499, 15) ^ 817566158;
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 15);
        int var2 = var1 ^ -783002272;
        if ((var2 ^ var1) != -783002272) {
            int var10000 = (1674268594 ^ var1) - -1568037134;
        }

        return var0.id_0179();
    }

    private static boolean Cls_307(class_746 var0) {
        int var1 = Cls_486.id_8294(2012924629);
        int var2 = var1 ^ 401551471;
        if ((var2 ^ var1) != 401551471) {
            int var10000 = (Integer.rotateRight(1612053178 ^ var1, 15) + -1492714559) * 1612053179;
        }

        return var0.method_6115();
    }

    private static String[] hhwrwl3c6g(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static class_1799 id_7440(class_746 var0) {
        int var1 = 1482629910;
        var1 = Integer.rotateLeft(var1 * 1627769549, 13) ^ -1278958644;
        int var2 = var1 ^ -227833008;
        if ((var2 ^ var1) != -227833008) {
            int var10000 = (-1439389626 ^ var1) - -333549963;
        }

        return var0.method_6030();
    }

    private void id_4722() {
        int var3 = 0;
        int var1 = 351585717;
        var1 = Integer.rotateLeft(var1 * 1410961335, 17) ^ -1998001135;
        int var2 = var1 - 583511744 + 1642522966 - 1642522966;

        while (true) {
            var3 = var1 - var2;
            switch (var3 & 7) {
                case 0:
                    if (var3 == 583511744) {
                        int var65 = (Integer.rotateRight(-1474363718 ^ var1, 8) + 1612609473) * -1474363717;
                        if (!Cls_834.id_0021()) {
                            var65 = (int)(-2827962172425711045L ^ var1 ^ -2038274559482782637L);
                            var2 = var1 - 1067227415 ^ -628250775 ^ -628250775;
                            var65 = (int)(-2623445191971559687L ^ var1 ^ -5652451720411473154L);
                            var2 = (int)(var1 - -1620360806 ^ 1144926153159004105L ^ 1144926153159004105L);
                            var3 += 2;
                        } else {
                            try {
                                var2 = var1 - 2062432615;
                            } catch (IllegalStateException var6) {
                                var2 = (int)(var1 - 2062432615 ^ 6500989730066592666L ^ 6500989730066592666L);
                            }

                            var3 -= 5;
                        }
                        continue;
                    }

                    if (var3 == -1136206968) {
                        int var60 = Integer.rotateLeft(-2080090299 ^ var1, 3) - 14954646;
                        var60 = (int)(5095534322875951951L ^ var1 ^ 1117036856047378620L);
                        var2 = (int)(var1 - -355851214 ^ 2979717667578040789L ^ 2979717667578040789L);
                        var60 = Integer.rotateLeft(-2084768127 ^ var1, 3) + -130058022;
                        var60 = (int)(4687781827284626255L ^ var1 ^ 5478773095155707853L);
                        var2 = var1 - 583511744 ^ -469189131 ^ -469189131;
                        var60 = Integer.rotateLeft(-1274065020 ^ var1, 9) - -768065481;
                        continue;
                    }
                    break;
                case 2:
                    if (var3 == 360334898) {
                        int var56 = (Integer.rotateRight(1904888063 ^ var1, 17) - -1004767716) * 1904888063;
                        var2 = var1 - 440689888 + 1230870992 - 1230870992;
                        var56 = (Integer.rotateLeft(-2122222403 ^ var1, 3) - -1291140578) * -2122222403;
                        var56 = (int)(4842454268312349519L ^ var1 ^ 5219816116581903286L);
                        var2 = Integer.reverse(Integer.reverse(var1 - 583511744));
                        var3 -= 2;
                        continue;
                    }

                    if (var3 == -1620360806) {
                        int var55 = Integer.rotateRight(-56064090 ^ var1, 18) - -1664742315;
                        Cls_834.id_0022();
                        throw null;
                    }
                    break;
                case 3:
                    if (var3 == 1238375603) {
                        int var51 = (Integer.rotateLeft(-1474083596 ^ var1, 8) - 1621293255) * -1474083595;
                        var2 = var1 - 796493032 ^ -220535065 ^ -220535065;
                        var51 = (Integer.rotateRight(-76369838 ^ var1, 18) + 2000746793) * -76369837;
                        var51 = (int)(7918267918533329231L ^ var1 ^ 5764886429515216407L);
                        var2 = Integer.reverse(Integer.reverse(var1 - 842686588));
                        var51 = (int)(9134413802080507889L ^ var1 ^ 1484266402428047446L);
                        var2 = var1 - 583511744 + 1204906993 - 1204906993;
                        var3 -= 3;
                        continue;
                    }

                    if (var3 == -1306997141) {
                        int var49 = (Integer.rotateLeft(-1973861103 ^ var1, 4) + -986907574) * -1973861103;
                        var49 = (int)(5254551965137169231L ^ var1 ^ 3109879691158830086L);
                        var2 = var1 - 583511744 + -1573708303 - -1573708303;
                        var3 += 5;
                        continue;
                    }
                    break;
                case 4:
                    if (var3 == -1497024604) {
                        int var47 = Integer.rotateRight(173926275 ^ var1, 4) + 1169991704;
                        var2 = var1 - 1338472886;
                        var47 = (Integer.rotateRight(1285925243 ^ var1, 12) + 1282221344) * 1285925243;
                        var2 = Integer.reverse(Integer.reverse(var1 - 583511744));
                        var3 += 4;
                        continue;
                    }
                    break;
                case 5:
                    if (var3 == -1343277211) {
                        int var45 = (Integer.rotateLeft(1003300564 ^ var1, 10) - 1110790887) * 1003300565;
                        var2 = Integer.reverse(Integer.reverse(var1 - -1916953335));
                        var45 = Integer.rotateRight(1329815722 ^ var1, 12) + -1652141103;
                        var2 = var1 - 583511744;
                        var3 += 4;
                        continue;
                    }

                    if (var3 == 856759797) {
                        int var43 = (Integer.rotateLeft(1912986705 ^ var1, 17) + -753709814) * 1912986705;
                        var43 = (int)(-5712971793445885105L ^ var1 ^ 1848871795495062719L);

                        try {
                            var3 += 3;
                            if ((5126296731588378357L ^ var1 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var2 = var1 - 583511744 ^ 1462392320 ^ 1462392320;
                        } catch (IllegalStateException var4) {
                            var2 = var1 - 583511744;
                        }

                        var3--;
                        continue;
                    }

                    if (var3 == 745680141) {
                        int var41 = (Integer.rotateLeft(1814898261 ^ var1, 16) - 500515718) * 1814898261;
                        var41 = (int)(-5863818208886854833L ^ var1 ^ -1323914141987442450L);

                        try {
                            var3 -= 5;
                            var2 = Integer.reverse(Integer.reverse(var1 - 583511744));
                        } catch (NoSuchElementException var5) {
                            var2 = Integer.reverse(Integer.reverse(var1 - 583511744));
                        }

                        var3 += 3;
                        continue;
                    }
                    break;
                case 6:
                    if (var3 == 2089903078) {
                        int var39 = Integer.rotateLeft(1597989856 ^ var1, 14) + -1928677541;
                        var2 = var1 - 179978786 + 1714687241 - 1714687241;
                        var39 = (Integer.rotateRight(-67010882 ^ var1, 18) - -2004092867) * -67010881;
                        var2 = var1 - 583511744 + -1427703441 - -1427703441;
                        var3 += 3;
                        continue;
                    }

                    if (var3 == -653475242) {
                        int var37 = Integer.rotateRight(-1089509718 ^ var1, 10) + 658181585;
                        var2 = var1 - -1202205300;
                        var37 = (Integer.rotateLeft(1538006288 ^ var1, 14) + 506799147) * 1538006289;
                        var2 = var1 - 583511744;
                        var3 -= 3;
                        continue;
                    }

                    int var35 = (Integer.rotateLeft(-103543559 ^ var1, 18) + 1158361442) * -103543559;
                    var35 = (int)(4280287459227790159L ^ var1 ^ -5118196828047025380L);
                    break;
                case 7:
                    if (var3 == 2062432615) {
                        int var34 = Integer.rotateRight(-1329326513 ^ var1, 9) - 1813795532;
                        this.Cls_659 = 0;
                        this.id_0329 = false;
                        return;
                    }

                    if (var3 == -609143009) {
                        int var31 = (Integer.rotateLeft(1554414069 ^ var1, 14) - 1015440358) * 1554414069;
                        var31 = (int)(-7055777461521028273L ^ var1 ^ 5971917254352736760L);
                        var2 = var1 - 1335134010 + -364819391 - -364819391;
                        var31 = (Integer.rotateRight(1065956791 ^ var1, 10) - -1241833372) * 1065956791;
                        var2 = var1 - 583511744 ^ -1953506309 ^ -1953506309;
                        var3 -= 3;
                        continue;
                    }

                    int var10000 = Integer.rotateLeft(1228579236 ^ var1, 12) - -495504873;
            }

            int var59 = (Integer.rotateRight(506675902 ^ var1, 6) - -1399671747) * 506675903;
            var2 = (int)(var1 - 583511744 ^ -703429271085914101L ^ -703429271085914101L);
        }
    }

    private static String[] id_9999(String var0) {
        int var1 = Cls_486.id_8294(1222562878);
        int var2 = var1 ^ 1082369326;
        if ((var2 ^ var1) != 1082369326) {
            int var10000 = (Integer.rotateLeft(140341520 ^ var1, 4) + 128864299) * 140341521;
        }

        return var0.split("\u0007\u0015", -1);
    }

    private static boolean id_9998(class_746 var0) {
        int var1 = 253023890;
        var1 = Integer.rotateLeft(var1 * 1680242671, 21) ^ 136729295;
        int var2 = var1 ^ -633614288;
        if ((var2 ^ var1) != -633614288) {
            int var10000 = (-718338398 ^ var1) + -545202855;
        }

        return var0.method_5799();
    }

    private static boolean id_9997(NoSlowModule var0) {
        int var1 = Cls_486.id_8294(-1554884228);
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 392824214;
        if ((var2 ^ var1) != 392824214) {
            int var10000 = Integer.rotateRight(-1271374614 ^ var1, 9) + -684662895;
        }

        return var0.id_0007();
    }
}
