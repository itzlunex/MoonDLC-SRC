package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.NoSuchElementException;

@ModuleInfo(name = "Smooth Tab", category = ModuleCategory.Cls_213, desc = "Animates the player list tab sliding in")
public class SmoothTabModule extends ModuleBase {
    private static SmoothTabModule id_9844;
    public final Cls_366 id_5461 = new Cls_366(this, "Speed (ms)")
        .id_0154(Float.intBitsToFloat(-758365009 + 1870379857))
        .id_0155(Float.intBitsToFloat(Integer.rotateLeft(243111883 ^ 242864235, 12)))
        .id_0156(Float.intBitsToFloat(-923575304 + 2027201544))
        .id_0157(Float.intBitsToFloat(1350612584 - 218543720));
    private final Cls_054 id_6993 = new Cls_054();
    private boolean id_9845 = false;
    private final Cls_255<Cls_024> id_9187 = this::id_9479;
    private static final int id_9846 = -499527825;
    private static final int id_8401 = -704246085;
    private static final int id_9196 = 343923701;
    private static final int id_9337 = -1465130601;
    private static final int od6gdlll2t = -596592611;
    private static final int ss822sy = -1659155371;

    public SmoothTabModule() {
        id_9844 = this;
    }



    private void id_9479(Cls_024 var1) {
        boolean var2 = false;
        int var5 = 0;
        int var3 = -1274257640;
        var3 = Integer.rotateLeft(var3 * -1219126335, 26) ^ 1807998910;
        int var4 = -1486539968 + var3 + -99913893 - -99913893;

        while (true) {
            var5 = var4 - var3;
            if (var5 == 1697671338) {
                int var10000 = (Integer.rotateLeft(-1160902512 ^ var3, 10) + -1554995029) * -1160902511;
                var4 = 631663057 + var3;
                var10000 = Integer.rotateRight(1186287183 ^ var3, 11) - -1806558516;
                var4 = -1486539968 + var3;
                var10000 = (Integer.rotateRight(-1572265486 ^ var3, 7) + -1422345335) * -1572265485;
                var5 += 2;
            } else if (var5 != -1486539968) {
                int var55 = (Integer.rotateLeft(1958726396 ^ var3, 17) - 664220607) * 1958726397;
                if (var5 != -377582147) {
                    switch (var5) {
                        case -2086279509:
                            var55 = (Integer.rotateLeft(749101592 ^ var3, 8) + 1820557347) * 749101593;
                            var4 = (int)(2084201470 + var3 ^ -7175078838923436900L ^ -7175078838923436900L);
                            var55 = (Integer.rotateLeft(1794918225 ^ var3, 16) + -118865398) * 1794918225;
                            var55 = (int)(-6318856576420222129L ^ var3 ^ 3434138864329489740L);
                            var55 = (int)(-1233464427512706578L ^ var3 ^ 5203375828875505682L);
                            var4 = Integer.reverse(Integer.reverse(-1468786049 + var3));
                            var55 = (int)(1229506660191654402L ^ var3 ^ -2961416005246283791L);
                            var4 = -1486539968 + var3 + -1189244707 - -1189244707;
                            var5 += 4;
                            break;
                        case -1713736250:
                            var55 = (Integer.rotateLeft(1371713373 ^ var3, 13) - -353313922) * 1371713373;
                            var55 = (int)(-7822751040245798065L ^ var3 ^ -22373849677395151L);
                            var4 = -1264009523 + var3 + -252426279 - -252426279;
                            var55 = (Integer.rotateRight(581759934 ^ var3, 7) - 927933245) * 581759935;
                            var55 = (int)(5030396582607047872L ^ var3 ^ -2061346874632755634L);
                            var4 = -1699452559 + var3 ^ 174347194 ^ 174347194;
                            var55 = (int)(2847263655299535992L ^ var3 ^ -352471854153735466L);
                            var4 = -1486539968 + var3;
                            var5 -= 4;
                            break;
                        case -1488078974:
                            var55 = (Integer.rotateRight(-1512824553 ^ var3, 7) - 420323588) * -1512824553;
                            var4 = 731950261 + var3;
                            var55 = Integer.rotateRight(528826315 ^ var3, 6) + -713008944;
                            var4 = Integer.reverse(Integer.reverse(-882591163 + var3));
                            var55 = Integer.rotateRight(20021583 ^ var3, 3) - 693913548;
                            var4 = (int)(-1486539968 + var3 ^ 7987393529590819460L ^ 7987393529590819460L);
                            var5 += 2;
                            break;
                        case -1422477447:
                            var55 = (Integer.rotateRight(1404566290 ^ var3, 13) + 665126505) * 1404566291;
                            this.id_9845 = true;
                            this.id_6993.id_0317(0.0);
                            this.id_6993.Cls_652(1.0, (long)this.id_5461.id_1840(), Cls_381.id_2230);
                            var4 = -332680022 + var3 + -1447076378 - -1447076378;
                            var5--;
                            break;
                        case -1352805263:
                            var55 = (Integer.rotateRight(-743839874 ^ var3, 13) - -1510955139) * -743839873;
                            var2 = mc.field_1690.field_1907.method_1434();
                            if (!var2) {
                                var4 = 395889502 + var3 + 1926440355 - 1926440355;
                                var55 = (Integer.rotateRight(-1185635982 ^ var3, 10) + 1973234697) * -1185635981;
                                var5 -= 2;
                            } else {
                                var55 = (int)(-5193497509893409170L ^ var3 ^ 468134019573924360L);
                                var4 = Integer.reverse(Integer.reverse(2095963795 + var3));
                                var5 -= 5;
                            }
                            break;
                        case -1200889471:
                            var55 = (Integer.rotateLeft(1902962524 ^ var3, 17) - -1064459425) * 1902962525;
                            var2 = mc.field_1690.field_1907.method_1434();
                            if (var2) {
                                var55 = (int)(8250154971693955421L ^ var3 ^ 2092018545727457581L);
                                var4 = Integer.reverse(Integer.reverse(2095963795 + var3));
                                var5 += 4;
                            } else {
                                var4 = 395889502 + var3;
                                var55 = Integer.rotateRight(1640914479 ^ var3, 15) - -598014228;
                            }
                            break;
                        case -1097434234:
                            var55 = (Integer.rotateLeft(-389168812 ^ var3, 16) - 893913191) * -389168811;

                            try {
                                var5 += 5;
                                if ((3963499054006128125L ^ var3 | 1L) == 0L) {
                                    throw new UnsupportedOperationException();
                                }

                                var4 = -1486539968 + var3 + 1900967207 - 1900967207;
                            } catch (UnsupportedOperationException var7) {
                                var4 = Integer.reverse(Integer.reverse(-1486539968 + var3));
                            }

                            var5 -= 2;
                            break;
                        case -517547601:
                            var55 = (Integer.rotateRight(-171363982 ^ var3, 17) + -944071671) * -171363981;
                            var55 = (int)(-6932788176901606008L ^ var3 ^ 7977041741225562690L);
                            var4 = Integer.reverse(Integer.reverse(1842631387 + var3));
                            var55 = (int)(1391303915415491671L ^ var3 ^ 3631173801087699788L);
                            var4 = -1486539968 + var3 + 523885102 - 523885102;
                            break;
                        case -463390764:
                            var55 = (Integer.rotateRight(-317270606 ^ var3, 16) + -1172209719) * -317270605;
                            var4 = (int)(1234278963 + var3 ^ -3518427072028162452L ^ -3518427072028162452L);
                            var55 = Integer.rotateLeft(-526894552 ^ var3, 15) + 919382547;

                            try {
                                var5 -= 4;
                                if ((5435309349498715809L ^ var3 | 1L) == 0L) {
                                    throw new IllegalArgumentException();
                                }

                                var4 = Integer.reverse(Integer.reverse(-1486539968 + var3));
                            } catch (IllegalArgumentException var9) {
                                var4 = -1486539968 + var3;
                            }

                            var5 -= 4;
                            break;
                        case -452442705:
                            var55 = Integer.rotateLeft(520924769 ^ var3, 6) + -957956870;
                            var55 = (int)(-2468535149947196593L ^ var3 ^ -159733638312225107L);
                            this.id_9845 = false;
                            this.id_6993.Cls_652(0.0, (long)this.id_5461.id_1840(), Cls_381.Cls_137);
                            var55 = (int)(8852373805839657441L ^ var3 ^ 1970013282880542818L);
                            var4 = -1467699470 + var3;
                            var55 = (int)(2044025130099206538L ^ var3 ^ 5872011813829449066L);
                            var4 = -332680022 + var3 + -755114835 - -755114835;
                            var5 -= 5;
                            break;
                        case -345526164:
                            var55 = Integer.rotateLeft(1967712365 ^ var3, 17) - 942785646;
                            var55 = (int)(-5189758310511482033L ^ var3 ^ 8201199069901144613L);

                            try {
                                var5 += 3;
                                var4 = -1486539968 + var3;
                            } catch (NoSuchElementException var6) {
                                var4 = (int)(-1486539968 + var3 ^ -6167158221680774123L ^ -6167158221680774123L);
                            }
                            break;
                        case -332680022:
                            var55 = Integer.rotateLeft(-103650456 ^ var3, 18) + 1155047635;
                            this.id_6993.id_1128();
                            return;
                        case -270029154:
                            var55 = (Integer.rotateLeft(-2076194563 ^ var3, 3) - 135722462) * -2076194563;
                            var55 = (int)(5083832529859177295L ^ var3 ^ 3526462656690593995L);
                            if (!this.id_9845) {
                                try {
                                    var5 += 2;
                                    var4 = -332680022 + var3 + -2133304841 - -2133304841;
                                } catch (IllegalArgumentException var13) {
                                    var4 = -332680022 + var3 ^ 1720411584 ^ 1720411584;
                                }

                                var5 += 5;
                            } else {
                                var4 = (int)(1409919754 + var3 ^ -8396217176121626753L ^ -8396217176121626753L);
                                var55 = Integer.rotateRight(1178602535 ^ var3, 11) - -2044782604;
                                var4 = -452442705 + var3 + -812801405 - -812801405;
                            }
                            break;
                        case -132567209:
                            var55 = (Integer.rotateRight(-189408109 ^ var3, 17) + -1503439608) * -189408109;
                            var55 = (int)(2625467887835230990L ^ var3 ^ -1210162588412025586L);
                            var4 = Integer.reverse(Integer.reverse(-1486539968 + var3));
                            var5++;
                            break;
                        case 51687974:
                            var55 = (Integer.rotateRight(-453696485 ^ var3, 15) + -1106444672) * -453696485;
                            var4 = (int)(-60027764 + var3 ^ -5615086290255602783L ^ -5615086290255602783L);
                            var55 = (Integer.rotateLeft(-580361963 ^ var3, 14) - -738107194) * -580361963;
                            var55 = (int)(2295374731472595791L ^ var3 ^ 7142853157469131364L);
                            var4 = -1486539968 + var3 + -485102331 - -485102331;
                            var55 = (Integer.rotateRight(-1969001442 ^ var3, 4) - -836258083) * -1969001441;
                            break;
                        case 395889502:
                            var55 = (Integer.rotateRight(-335500741 ^ var3, 16) + -1737343904) * -335500741;
                            if (!var2) {
                                var4 = -270029154 + var3;
                            } else {
                                try {
                                    var5 -= 2;
                                    var4 = (int)(-332680022 + var3 ^ 8562676796933558597L ^ 8562676796933558597L);
                                } catch (IllegalArgumentException var10) {
                                    var4 = -332680022 + var3 ^ -21849444 ^ -21849444;
                                }
                            }
                            break;
                        case 1583433313:
                            var55 = Integer.rotateRight(-133399194 ^ var3, 18) - 232836757;
                            return;
                        case 1614127651:
                            var55 = (Integer.rotateLeft(141173944 ^ var3, 4) + 154669443) * 141173945;
                            var4 = Integer.reverse(Integer.reverse(-1885269638 + var3));
                            var55 = Integer.rotateRight(-172535610 ^ var3, 17) - -980392139;
                            var4 = 774341178 + var3;
                            var55 = Integer.rotateRight(-36365334 ^ var3, 18) + -1054080879;
                            var4 = -1486539968 + var3 + -173030085 - -173030085;
                            var5 -= 4;
                            break;
                        case 1705873118:
                            var55 = (Integer.rotateRight(1973185202 ^ var3, 17) + 1112443593) * 1973185203;
                            var4 = -1486539968 + var3 ^ 648543706 ^ 648543706;
                            var55 = Integer.rotateRight(-250396890 ^ var3, 17) - 900875477;
                            var5 += 2;
                            break;
                        case 2095963795:
                            var55 = Integer.rotateRight(-33220982 ^ var3, 18) + -956605967;
                            if (!this.id_9845) {
                                try {
                                    var4 = -1422477447 + var3 + -1812024499 - -1812024499;
                                } catch (NoSuchElementException var12) {
                                    var4 = (int)(-1422477447 + var3 ^ 967387822085107068L ^ 967387822085107068L);
                                }

                                var5 -= 4;
                            } else {
                                var4 = -1969024062 + var3;
                                var55 = (Integer.rotateRight(924838686 ^ var3, 9) - -1321527331) * 924838687;
                                var4 = 395889502 + var3 + 1188978877 - 1188978877;
                                var5 -= 2;
                            }
                            break;
                        default:
                            var55 = Integer.rotateRight(534810502 ^ var3, 6) - -527499147;
                            var4 = Integer.reverse(Integer.reverse(-1486539968 + var3));
                    }
                } else {
                    var55 = Integer.rotateRight(1636260615 ^ var3, 15) - -742284012;

                    try {
                        var5 += 2;
                        if ((4642660211053106879L ^ var3 | 1L) == 0L) {
                            throw new ArithmeticException();
                        }

                        var4 = -1486539968 + var3 ^ -760372695 ^ -760372695;
                    } catch (ArithmeticException var8) {
                        var4 = -1486539968 + var3 ^ 2098118757 ^ 2098118757;
                    }
                }
            } else {
                int var109 = (Integer.rotateLeft(-1950225251 ^ var3, 4) - -254196162) * -1950225251;
                var109 = (int)(5292647242720930639L ^ var3 ^ 8660566231892967223L);
                if (mc.field_1690 != null) {
                    var109 = (int)(-2952294604098231780L ^ var3 ^ 5915170710063285215L);
                    var4 = -1200889471 + var3 ^ -13928148 ^ -13928148;
                    var5 += 2;
                } else {
                    try {
                        var5 -= 2;
                        if ((1543436997466512893L ^ var3 | 1L) == 0L) {
                            throw new ArithmeticException();
                        }

                        var4 = (int)(1583433313 + var3 ^ 3061192268989970807L ^ 3061192268989970807L);
                    } catch (ArithmeticException var11) {
                        var4 = 1583433313 + var3 ^ -1429768018 ^ -1429768018;
                    }

                    var5 += 2;
                }
            }
        }
    }

    private static CallSite dg744srkvofh(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateLeft(var4 ^ od6gdlll2t ^ var1.hashCode() ^ var5 + ss822sy ^ var8 * 1903150907 ^ od6gdlll2t, 21) ^ ss822sy
                );
            }

            String[] var9 = y1zo7jc0(new String(var7));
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

    private static CallSite id_2826(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 91632139;
            var15 = Integer.rotateLeft(var15 * -1217934293, 17) ^ 1892773754;
            var15 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var15, 15);
            var15 = Integer.rotateRight(var5 ^ var15, 5);
            int var16 = var15 ^ 1765928291;
            if ((var16 ^ var15) != 1765928291) {
                int var10000 = (1815601000 ^ var15) - -437211988;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateLeft(var4 ^ id_9196 ^ var1.hashCode() ^ var5 + id_9337 ^ var8 * 405496091 ^ id_9196, 23) ^ id_9337);
            }

            String[] var9 = id_9847(new String(var7));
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

    private static String[] id_9847(String var0) {
        int var1 = Cls_378.id_6471(-1519663045);
        int var2 = var1 ^ -631299779;
        if ((var2 ^ var1) != -631299779) {
            int var10000 = Integer.rotateRight(2134173958 ^ var1, 18) - 1808127733;
        }

        return var0.split("\u0002\u001c", -1);
    }

    public static SmoothTabModule id_9848() {
        int var0 = 977287557;
        var0 = Integer.rotateLeft(var0 * -2031444149, 17) ^ 32181629;
        int var1 = var0 ^ 1390908746;
        if ((var1 ^ var0) != 1390908746) {
            int var10000 = (1755819215 ^ var0) + 426865814;
        }

        return id_9844;
    }

    private static String id_9849(String var0, int var1, int var2, int var3) {
        int var6 = -900892031;
        var6 = Integer.rotateLeft(var6 * -1706145981, 25) ^ 1429813291;
        var6 = var2 ^ var6;
        var6 = var3 ^ var6;
        int var7 = var6 ^ -1198819019;
        if ((var7 ^ var6) != -1198819019) {
            int var10000 = (1925579700 ^ var6) + 2012131642;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft(var1 ^ var3 ^ 67330855 ^ var2 ^ var5 * -1356717295 ^ id_9846, 14) ^ id_8401);
        }

        return new String(var4);
    }

    private static String[] y1zo7jc0(String var0) {
        return var0.split("\u0001\u001d", -1);
    }

    public Cls_054 id_2044() {
        int var1 = Cls_378.id_6471(1833739760);
        int var2 = var1 ^ 1530768077;
        if ((var2 ^ var1) != 1530768077) {
            int var10000 = (Integer.rotateLeft(913379133 ^ var1, 9) - -1676773474) * 913379133;
            var10000 = (int)(-809626485956220081L ^ var1 ^ -4652074266614283178L);
        }

        return this.id_6993;
    }
}
