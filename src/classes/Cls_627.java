package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.NoSuchElementException;

public class Cls_627 extends Cls_110 {
    private boolean id_9029 = false;
    private static final int lyz690r = -571336387;
    private static final int xbm6ph9mx4gwv = 1178735302;



    private static String[] k6ujflektwqmg0(String var0) {
        return var0.split("\u0001\u0016", -1);
    }

    private static CallSite xfa9vzechf(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateLeft(var4 ^ lyz690r ^ var1.hashCode() ^ var5 + xbm6ph9mx4gwv ^ var8 * 2128059925 ^ lyz690r, 9) ^ xbm6ph9mx4gwv
                );
            }

            String[] var9 = k6ujflektwqmg0(new String(var7));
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

    protected Object id_9121() {
        int var1 = 1839833848;
        var1 = Integer.rotateLeft(var1 * 1475386865, 7) ^ -494372417;
        int var2 = var1 ^ -895571882;
        if ((var2 ^ var1) != -895571882) {
            int var10000 = (-1489565010 ^ var1) - 1601165607;
        }

        return this;
    }

    private static void id_9593(Cls_627 var0, Object var1) {
        int var2 = Cls_494.id_6429(-1176525959);
        var2 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 23);
        var2 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 22);
        int var3 = var2 ^ -1326021801;
        if ((var3 ^ var2) != -1326021801) {
            int var10000 = Integer.rotateRight(153690158 ^ var2, 4) - 542672077;
        }

        var0.id_2262(var1);
    }

    public void id_9594(boolean var1) {
        int var2 = 477204495;
        var2 = Integer.rotateLeft(var2 * -41743887, 19) ^ -1604254554;
        var2 = System.identityHashCode(this) ^ var2;
        var2 = (var1 ? 1 : 0) ^ var2;
        int var3 = var2 ^ -1245503462;
        if ((var3 ^ var2) != -1245503462) {
            int var10000 = (-1447907307 ^ var2) - -2115028882;
        }

        this.id_9029 = var1;
    }

    public boolean id_9595() {
        int var1 = 1198557043;
        var1 = Integer.rotateLeft(var1 * 1247592627, 5) ^ -1008361110;
        int var2 = var1 ^ -729036424;
        if ((var2 ^ var1) != -729036424) {
            int var10000 = (-1812247029 ^ var1) - -1316903344;
        }

        return this.id_9029;
    }

    public boolean id_3018(Object var1) {
        int var4 = 0;
        int var2 = -1523927013;
        var2 = Integer.rotateLeft(var2 * 757738049, 6) ^ 1020667127;
        var2 = Integer.rotateLeft(System.identityHashCode(this) ^ var2, 7);
        int var3 = Integer.rotateLeft(var2 ^ -1131816686, 12) + -979045864 - -979045864;

        while (true) {
            var4 = Integer.rotateRight(var3, 12) ^ var2;
            if (var4 > -148710682) {
                if (var4 > 652208031) {
                    if (var4 > 1102810629) {
                        if (var4 == 1717809188) {
                            int var35 = Integer.rotateRight(393546091 ^ var2, 5) + -611728592;

                            try {
                                var4++;
                                var3 = (int)(Integer.rotateLeft(var2 ^ -1131816686, 12) ^ -5669663858643479514L ^ -5669663858643479514L);
                            } catch (IllegalArgumentException var11) {
                                var3 = (int)(Integer.rotateLeft(var2 ^ -1131816686, 12) ^ -1128535865203503362L ^ -1128535865203503362L);
                            }

                            var4 -= 2;
                            continue;
                        }

                        if (var4 == 2027543643) {
                            int var32 = (Integer.rotateLeft(108751157 ^ var2, 3) - -850436954) * 108751157;
                            var32 = (int)(-4266660334114903217L ^ var2 ^ 8313789060585366594L);
                            var3 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var2 ^ 1713862867, 12)));
                            var32 = (Integer.rotateRight(1795830578 ^ var2, 16) + -90582455) * 1795830579;

                            try {
                                var3 = (int)(Integer.rotateLeft(var2 ^ -1131816686, 12) ^ -4126339797568484084L ^ -4126339797568484084L);
                            } catch (ArithmeticException var6) {
                                var3 = Integer.rotateLeft(var2 ^ -1131816686, 12) + -110918689 - -110918689;
                            }

                            var4 -= 5;
                            continue;
                        }

                        int var10000 = (Integer.rotateRight(-1097966401 ^ var2, 10) - 396024412) * -1097966401;
                    } else {
                        if (var4 == 978534895) {
                            int var39 = Integer.rotateLeft(965758989 ^ var2, 10) - -52997938;
                            var39 = (int)(-350438338201326769L ^ var2 ^ 76705342124743572L);
                            var39 = (int)(-3163173812527452435L ^ var2 ^ -5680527573998893595L);
                            var3 = (int)(Integer.rotateLeft(var2 ^ -1131816686, 12) ^ 7500245500155830096L ^ 7500245500155830096L);
                            var4 -= 4;
                            continue;
                        }

                        if (var4 == 1102810629) {
                            int var36 = (Integer.rotateRight(-1952299718 ^ var2, 4) + -318504639) * -1952299717;
                            var36 = (int)(-84150085113857426L ^ var2 ^ -1255442977137209221L);
                            var3 = Integer.rotateLeft(var2 ^ 2032281793, 12) + 1785503567 - 1785503567;
                            var36 = (int)(-7724351113673925401L ^ var2 ^ -3288746383302425526L);
                            var3 = Integer.rotateLeft(var2 ^ -1131816686, 12) + 1152370780 - 1152370780;
                            var4 += 4;
                            continue;
                        }
                    }
                } else {
                    if (var4 == 123688846) {
                        int var48 = (Integer.rotateRight(-319359717 ^ var2, 16) + -1236972160) * -319359717;

                        try {
                            if ((-1009633248948759407L ^ var2 | 1L) == 0L) {
                                throw new IllegalArgumentException();
                            }

                            var3 = (int)(Integer.rotateLeft(var2 ^ -1131816686, 12) ^ -7897340122604147982L ^ -7897340122604147982L);
                        } catch (IllegalArgumentException var5) {
                            var3 = (int)(Integer.rotateLeft(var2 ^ -1131816686, 12) ^ 4274225187187909297L ^ 4274225187187909297L);
                        }
                        continue;
                    }

                    if (var4 == 243600433) {
                        int var45 = Integer.rotateLeft(-358256567 ^ var2, 16) + 1852192786;
                        var45 = (int)(2889022276447300431L ^ var2 ^ 4726671957384887806L);
                        var3 = Integer.rotateLeft(var2 ^ -1366302762, 12) ^ 988175624 ^ 988175624;
                        var45 = Integer.rotateLeft(286030700 ^ var2, 5) - 350261583;

                        try {
                            var4 += 2;
                            if ((7399006631734210743L ^ var2 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var3 = (int)(Integer.rotateLeft(var2 ^ -1131816686, 12) ^ 6845542295608007667L ^ 6845542295608007667L);
                        } catch (NoSuchElementException var9) {
                            var3 = (int)(Integer.rotateLeft(var2 ^ -1131816686, 12) ^ 4799931950460162697L ^ 4799931950460162697L);
                        }
                        continue;
                    }

                    int var42 = (Integer.rotateLeft(-1132775848 ^ var2, 10) + -683068445) * -1132775847;
                    if (var4 == 652208031) {
                        var42 = Integer.rotateRight(-1442553973 ^ var2, 8) + -1696255728;
                        var3 = Integer.rotateLeft(var2 ^ 1188869407, 12) + 1238035928 - 1238035928;
                        var42 = Integer.rotateRight(1509442283 ^ var2, 14) + -378685008;

                        try {
                            var3 = (int)(Integer.rotateLeft(var2 ^ -1131816686, 12) ^ 8738401083390665729L ^ 8738401083390665729L);
                        } catch (IllegalArgumentException var10) {
                            var3 = Integer.rotateLeft(var2 ^ -1131816686, 12);
                        }

                        var4 -= 3;
                        continue;
                    }
                }
            } else if (var4 > -1131816686) {
                if (var4 == -271961909) {
                    int var53 = (Integer.rotateLeft(-1231690571 ^ var2, 9) - 545542438) * -1231690571;
                    var53 = (int)(8369740381135629135L ^ var2 ^ 7521155526168233375L);

                    try {
                        var4 += 4;
                        if ((840689487042085401L ^ var2 | 1L) == 0L) {
                            throw new ArithmeticException();
                        }

                        var3 = (int)(Integer.rotateLeft(var2 ^ -1131816686, 12) ^ 822790915437387732L ^ 822790915437387732L);
                    } catch (ArithmeticException var8) {
                        var3 = Integer.rotateLeft(var2 ^ -1131816686, 12) ^ -1542881681 ^ -1542881681;
                    }

                    var4 -= 4;
                    continue;
                }

                if (var4 == -221623392) {
                    int var51 = Integer.rotateRight(2016776362 ^ var2, 18) + -1831197743;
                    var51 = (int)(-2424619463915381460L ^ var2 ^ -606861058006707867L);
                    var3 = Integer.rotateLeft(var2 ^ -1131816686, 12) ^ -1302223919 ^ -1302223919;
                    var4 += 3;
                    continue;
                }

                int var49 = (Integer.rotateRight(1826156311 ^ var2, 16) - 849515268) * 1826156311;
                if (var4 == -148710682) {
                    var49 = Integer.rotateLeft(1632183820 ^ var2, 15) - -868664657;

                    try {
                        var4++;
                        if ((-6468318730366316453L ^ var2 | 1L) == 0L) {
                            throw new NoSuchElementException();
                        }

                        var3 = Integer.rotateLeft(var2 ^ -1131816686, 12);
                    } catch (NoSuchElementException var7) {
                        var3 = Integer.rotateLeft(var2 ^ -1131816686, 12) ^ -933708295 ^ -933708295;
                    }

                    var4 -= 4;
                    continue;
                }
            } else {
                if (var4 == -2065711425) {
                    int var63 = Integer.rotateLeft(1637851201 ^ var2, 15) + -692975846;
                    var63 = (int)(-6688673945168319665L ^ var2 ^ -2195360669883634805L);
                    Cls_834.id_0022();
                    var3 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var2 ^ -1437143740, 12)));
                    var4--;
                    continue;
                }

                if (var4 == -1437143740) {
                    int var62 = Integer.rotateRight(1107795875 ^ var2, 11) + 55178232;
                    this.id_9029 = false;
                    id_9593(this, var1);
                    return this.id_9029;
                }

                int var55 = Integer.rotateLeft(-785477524 ^ var2, 13) - 1493245007;
                if (var4 == -1131816686) {
                    var55 = Integer.rotateLeft(936444361 ^ var2, 9) + -961751406;
                    var55 = (int)(-764574048547706033L ^ var2 ^ -6730485494645766378L);
                    if (Cls_834.id_0021()) {
                        var3 = Integer.rotateLeft(var2 ^ -1698735802, 12) + 398238994 - 398238994;
                        var55 = (Integer.rotateLeft(-24582627 ^ var2, 18) - -688816962) * -24582627;
                        var55 = (int)(4339860493869312847L ^ var2 ^ 7867932697475798437L);
                        var3 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var2 ^ -1437143740, 12)));
                        var4 -= 2;
                    } else {
                        var3 = Integer.rotateLeft(var2 ^ -2122247628, 12) + -1515130128 - -1515130128;
                        var55 = (Integer.rotateLeft(1429955252 ^ var2, 13) - 1452184327) * 1429955253;
                        var3 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var2 ^ -2065711425, 12)));
                    }
                    continue;
                }
            }

            int var56 = (Integer.rotateLeft(1138646032 ^ var2, 11) + 1011533099) * 1138646033;
            var3 = Integer.rotateLeft(var2 ^ -1131816686, 12) + 1200808716 - 1200808716;
        }
    }

    public boolean id_9596() {
        int var1 = Cls_494.id_6429(-2060098474);
        int var2 = var1 ^ -1992581149;
        if ((var2 ^ var1) != -1992581149) {
            int var10000 = (Integer.rotateLeft(202308533 ^ var1, 4) - 2049841702) * 202308533;
            var10000 = (int)(-3549868363002614961L ^ var1 ^ 6224118833485459625L);
        }

        this.id_9029 = false;
        this.id_2262(this.id_9121());
        boolean var4 = this.id_9029;
        if (Cls_834.id_0661() == 0) {
            var4 = !var4;
        }

        return var4;
    }
}
