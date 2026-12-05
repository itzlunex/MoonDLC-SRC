package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import net.minecraft.class_1294;

@ModuleInfo(name = "Sprint", category = ModuleCategory.id_2773, desc = "Automatically enables sprint when moving")
public class SprintModule extends ModuleBase {
    private final Cls_575 id_5376 = new Cls_575(this, "Mode");
    public final Cls_743 id_5377 = new Cls_743(this.id_5376, "Legit").id_1416();
    public final Cls_743 id_5378 = new Cls_743(this.id_5376, "Packet");
    public final Cls_743 id_4689 = new Cls_743(this.id_5376, "None");
    private static SprintModule id_5379;
    private final Cls_255<Cls_024> id_4461 = this::id_4989;
    private final Cls_255<Cls_517> id_5380 = this::id_5381;
    private static final int id_5382 = -1555978915;
    private static final int id_5383 = 1582753409;
    private static final int id_5384 = 179017910;
    private static final int id_0522 = -10960500;
    private static final int m4gb7vfjs = -451197382;
    private static final int ksbtfqcl93y = 328131239;

    public SprintModule() {
        id_5379 = this;
        this.id_1384(true, true);
    }



    private static CallSite Cls_098(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -1470184393;
            var15 = Integer.rotateLeft(var15 * 365159223, 21) ^ -1465764262;
            var15 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var15, 4);
            var15 = (var2 != null ? System.identityHashCode(var2) : 0) ^ var15;
            int var16 = var15 ^ 356443011;
            if ((var16 ^ var15) != 356443011) {
                int var10000 = (-1117771852 ^ var15) - -1539688238;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.reverse((var4 ^ id_5384 ^ var1.hashCode() ^ var5 + id_0522 + var8 * -71579903) + id_5384) ^ id_0522);
            }

            String[] var9 = id_5385(new String(var7));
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

    private void id_4989(Cls_024 var1) {
        int var3 = -846681711;
        var3 = Integer.rotateLeft(var3 * 1315630065, 11) ^ 45695823;
        var3 = Integer.rotateLeft(System.identityHashCode(this) ^ var3, 11);
        var3 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var3, 23);
        int var4 = var3 ^ 1297639388;
        if ((var4 ^ var3) != 1297639388) {
            int var10000 = (-2133799347 ^ var3) - -315812198;
        }

        if (mc.field_1724 != null && mc.field_1687 != null) {
            if (!this.id_4689.id_0328()) {
                boolean var2 = mc.field_1724.field_3913 != null
                    && mc.field_1724.field_3913.field_3905 > 0.0F
                    && !mc.field_1724.method_5715()
                    && !mc.field_1724.method_6059(class_1294.field_5919)
                    && (mc.field_1724.method_31549().field_7480 || mc.field_1724.method_7344().method_7586() > (Integer.reverse(443754986) ^ 1469369950));
                if (this.id_5377.id_0328()) {
                    var2 = var2 && !mc.field_1724.field_5976 && !mc.field_1724.method_6115();
                }

                if (var2 && !AuraModule.id_4446) {
                    mc.field_1724.method_5728(true);
                }
            }
        }
    }

    private void id_5381(Cls_517 var1) {
        try {
            int var4 = 1710333132;
            var4 = Integer.rotateLeft(var4 * -632944309, 14) ^ 454030575;
            var4 = Integer.rotateRight(System.identityHashCode(this) ^ var4, 13);
            int var5 = var4 ^ 1705504340;
            if ((var5 ^ var4) != 1705504340) {
                int var10000 = (5665432 ^ var4) + -1064118833;
            }

            if ((543 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var6) {
            throw null;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        if (mc.field_1724 != null && mc.field_1687 != null) {
            if (!this.id_4689.id_0328()) {
                if (var1.id_0506() > 0.0F && !var1.id_5386() && !AuraModule.id_4446) {
                    boolean var2 = mc.field_1724.method_31549().field_7480
                        || mc.field_1724.method_7344().method_7586() > Integer.rotateLeft(1614029489 ^ 1614029490, 1);
                    boolean var3 = !mc.field_1724.method_6059(class_1294.field_5919);
                    if (var2 && var3 && (!this.id_5377.id_0328() || !mc.field_1724.field_5976 && !mc.field_1724.method_6115())) {
                        var1.id_0494(true);
                    }
                }
            }
        }
    }

    public void id_5387(boolean var1) {
        int var4 = 0;
        int var2 = 392189;
        var2 = Integer.rotateLeft(var2 * -1928668399, 14) ^ -581894046;
        var2 = System.identityHashCode(this) ^ var2;
        var2 = (var1 ? 1 : 0) ^ var2;
        int var3 = var2 ^ 1811820256;

        while (true) {
            var4 = var3 ^ var2;
            if (var4 > -346711199) {
                if (var4 > 1443576056) {
                    if (var4 > 1811820256) {
                        if (var4 == 1935081434) {
                            int var35 = Integer.rotateRight(-648070553 ^ var2, 14) - 1457893812;
                            var3 = var2 ^ -320981971 ^ 567982731 ^ 567982731;
                            var35 = (Integer.rotateLeft(-1192852675 ^ var2, 10) - 1749517214) * -1192852675;
                            var35 = (int)(8814719849362418511L ^ var2 ^ -6381456523524482695L);
                            var3 = (var2 ^ 1811820256) + -626887935 - -626887935;
                            var4--;
                            continue;
                        }

                        if (var4 == 2027622728) {
                            int var32 = (Integer.rotateLeft(-1353871656 ^ var2, 8) + 1052896099) * -1353871655;
                            var3 = (var2 ^ -2109828115) + 1163437906 - 1163437906;
                            var32 = Integer.rotateLeft(-160692383 ^ var2, 17) + -613252102;
                            var32 = (int)(3809668548072368975L ^ var2 ^ -5780225973270494100L);
                            var3 = var2 ^ 1811820256;
                            continue;
                        }

                        int var10000 = (Integer.rotateRight(-2057266282 ^ var2, 3) - 722499173) * -2057266281;
                    } else {
                        if (var4 == 1725068141) {
                            int var45 = Integer.rotateLeft(-672418587 ^ var2, 13) - 703104758;
                            var45 = (int)(1538290263407258447L ^ var2 ^ -3981037922135996573L);
                            var3 = Integer.reverse(Integer.reverse(var2 ^ -651876414));
                            var45 = (Integer.rotateLeft(-2001087920 ^ var2, 4) + -1830938901) * -2001087919;

                            try {
                                var4 += 5;
                                var3 = (int)(var2 ^ 1811820256 ^ 6716055863883773136L ^ 6716055863883773136L);
                            } catch (ArithmeticException var6) {
                                var3 = var2 ^ 1811820256 ^ -957733587 ^ -957733587;
                            }

                            var4 += 4;
                            continue;
                        }

                        if (var4 == 1811820256) {
                            int var40 = Integer.rotateLeft(1896518753 ^ var2, 17) + -1264216326;
                            var40 = (int)(-5496579177726022833L ^ var2 ^ -8518414546711819615L);
                            if (mc.field_1724 != null) {
                                var3 = (int)(var2 ^ -1748211528 ^ 4199282856914436258L ^ 4199282856914436258L);
                                var40 = Integer.rotateLeft(-1917207923 ^ var2, 4) - 769341006;
                                var40 = (int)(5695668900555189071L ^ var2 ^ -3165886389581958201L);
                                var3 = (int)(var2 ^ -1373166207 ^ 6786238738497724084L ^ 6786238738497724084L);
                                var4 -= 5;
                            } else {
                                var3 = var2 ^ -346711199;
                                var40 = (Integer.rotateLeft(1298558940 ^ var2, 12) - 1673865951) * 1298558941;
                                var4++;
                            }
                            continue;
                        }

                        int var38 = Integer.rotateLeft(403439173 ^ var2, 6) - -305043050;
                        var38 = (int)(-2686027225755227313L ^ var2 ^ 6737529191005690019L);
                    }
                } else {
                    if (var4 == 9207136) {
                        int var53 = (Integer.rotateRight(815507034 ^ var2, 9) + -415841247) * 815507035;

                        try {
                            var3 = Integer.reverse(Integer.reverse(var2 ^ 1811820256));
                        } catch (IllegalStateException var7) {
                            var3 = (var2 ^ 1811820256) + -2042710424 - -2042710424;
                        }

                        var4--;
                        continue;
                    }

                    if (var4 == 981071542) {
                        int var52 = (Integer.rotateRight(-797606285 ^ var2, 13) + 1117253416) * -797606285;

                        try {
                            var3 = var2 ^ 1811820256;
                        } catch (IllegalArgumentException var5) {
                            var3 = Integer.reverse(Integer.reverse(var2 ^ 1811820256));
                        }
                        continue;
                    }

                    if (var4 == 1443576056) {
                        int var48 = Integer.rotateLeft(705636108 ^ var2, 8) - 473127343;
                        var3 = (int)(var2 ^ -231747034 ^ 8042520877312861199L ^ 8042520877312861199L);
                        var48 = Integer.rotateRight(-748310901 ^ var2, 13) + -1649556976;
                        var3 = (var2 ^ 1811820256) + -435922432 - -435922432;
                        var48 = Integer.rotateLeft(930370945 ^ var2, 9) + -1150027302;
                        var48 = (int)(-736624703487808689L ^ var2 ^ 722971888652404316L);
                        continue;
                    }
                }
            } else if (var4 > -1373166207) {
                if (var4 == -1204233510) {
                    int var58 = (Integer.rotateRight(1286318422 ^ var2, 12) - 1294409893) * 1286318423;
                    var58 = (int)(2082223143144088164L ^ var2 ^ -1682797232363957222L);
                    var3 = (int)(var2 ^ 296795535 ^ -5390431204816888610L ^ -5390431204816888610L);
                    var58 = (int)(2923276348264118366L ^ var2 ^ -2466932899986014990L);
                    var3 = var2 ^ 1811820256;
                    var4 += 5;
                    continue;
                }

                if (var4 == -947656448) {
                    int var55 = (Integer.rotateRight(578339966 ^ var2, 7) - 821914237) * 578339967;
                    var3 = var2 ^ 232136156 ^ -1551868641 ^ -1551868641;
                    var55 = (Integer.rotateRight(-2698570 ^ var2, 18) - -10411195) * -2698569;
                    var55 = (int)(-6872382862959690673L ^ var2 ^ 3825215450757262481L);
                    var3 = Integer.reverse(Integer.reverse(var2 ^ 1811820256));
                    var4 -= 3;
                    continue;
                }

                if (var4 == -346711199) {
                    int var54 = Integer.rotateLeft(811484352 ^ var2, 9) + -540544389;
                    return;
                }
            } else {
                if (var4 == -1918151197) {
                    int var68 = Integer.rotateLeft(1152643820 ^ var2, 11) - 1445464527;
                    var3 = (var2 ^ -424133926) + 1398018542 - 1398018542;
                    var68 = (Integer.rotateRight(-1439773986 ^ var2, 8) - -1610076131) * -1439773985;
                    var3 = var2 ^ 847849597;
                    var68 = (Integer.rotateLeft(-282263908 ^ var2, 16) - -87002081) * -282263907;
                    var3 = var2 ^ 1811820256;
                    var4 += 2;
                    continue;
                }

                if (var4 == -1551904839) {
                    int var64 = (Integer.rotateLeft(1823409340 ^ var2, 16) - 764359167) * 1823409341;
                    var3 = var2 ^ 1269744682 ^ 1450718179 ^ 1450718179;
                    var64 = (Integer.rotateLeft(1884690193 ^ var2, 17) + -1630901686) * 1884690193;
                    var64 = (int)(-5556112440970384561L ^ var2 ^ -8131104978757957608L);
                    var3 = var2 ^ -434142258 ^ -1971962202 ^ -1971962202;
                    var64 = Integer.rotateLeft(375998240 ^ var2, 5) + -1155711973;
                    var3 = Integer.reverse(Integer.reverse(var2 ^ 1811820256));
                    var4++;
                    continue;
                }

                if (var4 == -1373166207) {
                    int var63 = Integer.rotateLeft(-1863137408 ^ var2, 5) + -1849440325;
                    mc.field_1690.field_1867.method_23481((boolean)var1);
                    mc.field_1724.method_5728((boolean)var1);
                    return;
                }
            }

            int var61 = (Integer.rotateLeft(934107665 ^ var2, 9) + -1034188982) * 934107665;
            var61 = (int)(-783639339655173297L ^ var2 ^ 1524612622324353006L);
            var3 = Integer.reverse(Integer.reverse(var2 ^ 1811820256));
        }
    }

    public static SprintModule id_5388() {
        int var0 = 76847833;
        var0 = Integer.rotateLeft(var0 * 322419537, 26) ^ 877691088;
        int var1 = var0 ^ 500945504;
        if ((var1 ^ var0) != 500945504) {
            int var10000 = (424626361 ^ var0) - 883315511;
        }

        return id_5379;
    }

    private static String[] id_5385(String var0) {
        int var5 = 1030811057;
        var5 = Integer.rotateLeft(var5 * 379088713, 25) ^ 1640567339;
        var5 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var5;
        int var6 = var5 ^ 1517179913;
        if ((var6 ^ var5) != 1517179913) {
            int var10000 = (1730066872 ^ var5) + 534296441;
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

    private static String id_5389(String var0, int var1, int var2, int var3) {
        int var6 = 703153308;
        var6 = Integer.rotateLeft(var6 * 1170492949, 11) ^ 925547056;
        var6 = Integer.rotateLeft(var1 ^ var6, 10);
        int var7 = var6 ^ 2078188882;
        if ((var7 ^ var6) != 2078188882) {
            int var10000 = (1379393998 ^ var6) - -261645274;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft(var1 ^ var3 ^ 1159805524 ^ var2 ^ var5 * 1114066085 ^ id_5382, 19) ^ id_5383);
        }

        return new String(var4);
    }

    private static String[] opbpaiys9e(String var0) {
        return var0.split("\u0001\u0013", -1);
    }

    public Cls_575 id_5390() {
        int var1 = id_5391.id_5392(289147448);
        int var2 = var1 ^ 1959514843;
        if ((var2 ^ var1) != 1959514843) {
            int var10000 = Integer.rotateRight(1710741731 ^ var1, 15) + 1566630584;
        }

        return this.id_5376;
    }

    private static CallSite d4jx8mjr2m1skw(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ m4gb7vfjs ^ var1.hashCode() ^ var5 + ksbtfqcl93y + var8 * 2031361941) + m4gb7vfjs) ^ ksbtfqcl93y
                );
            }

            String[] var9 = opbpaiys9e(new String(var7));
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
}
