package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.Arrays;
import java.util.NoSuchElementException;
import net.minecraft.class_243;

public final class Cls_690 {
    public double[] StreamSpoofModule;
    public double[] id_10297;
    public double[] id_9928;
    public int id_6037;
    private static final int id_10298 = -1821222703;
    private static final int id_10299 = -1154898684;
    private static final int a2w6ktptqd = -865040160;
    private static final int nvnw62wdyqb = 276420081;

    public Cls_690(int var1) {
        this.StreamSpoofModule = new double[var1];
        this.id_10297 = new double[var1];
        this.id_9928 = new double[var1];
    }



    public int id_2073() {
        int var1 = 797290158;
        var1 = Integer.rotateLeft(var1 * -933561679, 25) ^ 873186942;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 16);
        int var2 = var1 ^ -1670810508;
        if ((var2 ^ var1) != -1670810508) {
            int var10000 = (-1276323110 ^ var1) - -18755569;
        }

        return this.id_6037;
    }

    private static void id_6539(Cls_690 var0, int var1) {
        int var2 = 1692066354;
        var2 = Integer.rotateLeft(var2 * 1485875637, 17) ^ -1097504476;
        var2 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 16);
        var2 = var1 ^ var2;
        int var3 = var2 ^ 866500467;
        if ((var3 ^ var2) != 866500467) {
            int var10000 = (1467964737 ^ var2) + 1984051260;
        }

        var0.id_10300(var1);
    }

    public double id_2082(int var1) {
        int var2 = id_8241.id_9460(-1826600834);
        var2 = Integer.rotateLeft(var1 ^ var2, 26);
        int var3 = var2 ^ -1794305705;
        if ((var3 ^ var2) != -1794305705) {
            int var10000 = Integer.rotateLeft(103635241 ^ var2, 3) + -1009030350;
            var10000 = (int)(-4278429455039009969L ^ var2 ^ 1394008233130599662L);
        }

        return this.id_10297[var1];
    }

    public void id_1765() {
        int var1 = 1361998756;
        var1 = Integer.rotateLeft(var1 * -1747754997, 20) ^ -1515135115;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 20);
        int var2 = var1 ^ -1376990588;
        if ((var2 ^ var1) != -1376990588) {
            int var10000 = (-54347488 ^ var1) + -697736971;
        }

        this.id_6037 = 0;
    }

    public double id_2083(int var1) {
        int var2 = id_8241.id_9460(-1231018833);
        var2 = System.identityHashCode(this) ^ var2;
        var2 = Integer.rotateRight(var1 ^ var2, 4);
        int var3 = var2 ^ -832886504;
        if ((var3 ^ var2) != -832886504) {
            int var10000 = (Integer.rotateRight(2029718967 ^ var2, 18) - -1429976988) * 2029718967;
        }

        return this.id_9928[var1];
    }

    private static String[] id_10301(String var0) {
        int var5 = -1147941176;
        var5 = Integer.rotateLeft(var5 * -1911165799, 18) ^ 142966477;
        var5 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var5, 11);
        int var6 = var5 ^ -565796265;
        if ((var6 ^ var5) != -565796265) {
            int var10000 = (1708485791 ^ var5) + -2049454355;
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

    public void id_10300(int var1) {
        int var2 = 0;
        int var5 = 0;
        int var3 = -252418282;
        var3 = Integer.rotateLeft(var3 * -689808301, 22) ^ -1461606842;
        var3 = System.identityHashCode(this) ^ var3;
        var3 = Integer.rotateLeft(var1 ^ var3, 29);
        int var4 = var3 - 1546172957;

        while (true) {
            switch (var3 - var4) {
                case -1245371600:
                    int var56 = (Integer.rotateRight(2133854975 ^ var3, 18) - 1798239260) * 2133854975;

                    try {
                        var5 += 5;
                        var4 = Integer.reverse(Integer.reverse(var3 - 1546172957));
                    } catch (ArithmeticException var8) {
                        var4 = Integer.reverse(Integer.reverse(var3 - 1546172957));
                    }

                    var5 -= 4;
                    break;
                case -833196726:
                    int var54 = Integer.rotateRight(1778125199 ^ var3, 16) - -639449204;
                    var4 = (int)(var3 - 539324928 ^ 8695914939155244457L ^ 8695914939155244457L);
                    var54 = (Integer.rotateLeft(1440824856 ^ var3, 13) + 1789142051) * 1440824857;
                    var4 = (int)(var3 - 1546172957 ^ -2677255372342639351L ^ -2677255372342639351L);
                    var5++;
                    break;
                case -784491426:
                    int var51 = Integer.rotateLeft(223284365 ^ var3, 4) - -1594874802;
                    var51 = (int)(-3459430061284463793L ^ var3 ^ -5183499022644006358L);
                    var4 = var3 - 1546172957 ^ 589558481 ^ 589558481;
                    var51 = Integer.rotateRight(-1656196254 ^ var3, 6) + 270768153;
                    break;
                case -694650191:
                    int var49 = (Integer.rotateLeft(811563600 ^ var3, 9) + -538087701) * 811563601;
                    var4 = var3 - 2070523393;
                    var49 = Integer.rotateRight(-414367733 ^ var3, 15) + 112746640;

                    try {
                        var5 -= 5;
                        if ((-4178427889560884637L ^ var3 | 1L) == 0L) {
                            throw new NoSuchElementException();
                        }

                        var4 = (int)(var3 - 1546172957 ^ 8988984823036404491L ^ 8988984823036404491L);
                    } catch (NoSuchElementException var6) {
                        var4 = Integer.reverse(Integer.reverse(var3 - 1546172957));
                    }

                    var5 -= 4;
                    break;
                case -543449819:
                    int var45 = Integer.rotateLeft(-2113800540 ^ var3, 3) - -1030062825;
                    var4 = var3 - 650873904 ^ -58230545 ^ -58230545;
                    var45 = (Integer.rotateLeft(-489414980 ^ var3, 15) - 2081249279) * -489414979;
                    var45 = (int)(2608886248302187447L ^ var3 ^ -4827825420654484040L);
                    var4 = var3 - -1381284312;
                    var45 = (int)(-7781120684278040355L ^ var3 ^ 3647276746800924118L);
                    var4 = var3 - 1546172957;
                    var5 -= 5;
                    break;
                case 76125179:
                    int var44 = (Integer.rotateLeft(1043370480 ^ var3, 10) + -1942009013) * 1043370481;
                    var2 = Math.max(var1, this.StreamSpoofModule.length * 2);
                    this.StreamSpoofModule = Cls_176(this.StreamSpoofModule, var2);
                    this.id_10297 = Arrays.copyOf(this.id_10297, var2);
                    this.id_9928 = Arrays.copyOf(this.id_9928, var2);
                    return;
                case 195554000:
                    int var43 = (Integer.rotateRight(-583053354 ^ var3, 14) - -821540315) * -583053353;
                    var4 = var3 - 1546172957 + -1350996474 - -1350996474;
                    var5 -= 4;
                    break;
                case 622807180:
                    int var41 = Integer.rotateRight(1213797318 ^ var3, 12) - -953744331;
                    var41 = (int)(-1246008272106700478L ^ var3 ^ 7591045253916946619L);
                    var4 = (int)(var3 - 1546172957 ^ 1541389177175136116L ^ 1541389177175136116L);
                    var5 += 5;
                    break;
                case 1107967185:
                    int var38 = (Integer.rotateLeft(179990941 ^ var3, 4) - 1357996350) * 179990941;
                    var38 = (int)(-4032727587354252465L ^ var3 ^ 4769456153844792768L);
                    var4 = var3 - -655405644 ^ 1943556021 ^ 1943556021;
                    var38 = (Integer.rotateRight(-246227526 ^ var3, 17) + 1030125761) * -246227525;

                    try {
                        var5--;
                        if ((1362209257732514409L ^ var3 | 1L) == 0L) {
                            throw new UnsupportedOperationException();
                        }

                        var4 = var3 - 1546172957 + 495476579 - 495476579;
                    } catch (UnsupportedOperationException var7) {
                        var4 = var3 - 1546172957;
                    }

                    var5 += 4;
                    break;
                case 1300958143:
                    int var34 = (Integer.rotateLeft(-1512719908 ^ var3, 7) - 423567583) * -1512719907;
                    var4 = var3 - -1212799910 + 1622686380 - 1622686380;
                    var34 = (Integer.rotateRight(104998586 ^ var3, 3) + -966766655) * 104998587;
                    var34 = (int)(-4797257845983018504L ^ var3 ^ -7800471190243977464L);
                    var4 = var3 - -1565830388 + 198502614 - 198502614;
                    var34 = (int)(5421630359185935048L ^ var3 ^ -190117434169541718L);
                    var4 = Integer.reverse(Integer.reverse(var3 - 1546172957));
                    break;
                case 1546172957:
                    int var32 = (Integer.rotateRight(-1655549410 ^ var3, 6) - 290820317) * -1655549409;
                    if (var1 > this.StreamSpoofModule.length) {
                        try {
                            var5 += 4;
                            if ((-7577666375108792175L ^ var3 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var4 = var3 - 76125179;
                        } catch (NoSuchElementException var10) {
                            var4 = var3 - 76125179 ^ -811098075 ^ -811098075;
                        }

                        var5 += 5;
                    } else {
                        var32 = (int)(-2750246246615590549L ^ var3 ^ -5888263053334536581L);
                        var4 = Integer.reverse(Integer.reverse(var3 - 1728339120));
                        var5 += 5;
                    }
                    break;
                case 1654813514:
                    int var28 = Integer.rotateRight(-1759338037 ^ var3, 5) + 1368340176;
                    var4 = Integer.reverse(Integer.reverse(var3 - 2059272268));
                    var28 = Integer.rotateLeft(-919214880 ^ var3, 12) + 1642354267;
                    var4 = (int)(var3 - 1384177797 ^ 1180369881996341208L ^ 1180369881996341208L);
                    var28 = Integer.rotateLeft(-868638299 ^ var3, 12) - -1084739018;
                    var28 = (int)(1047948484471483215L ^ var3 ^ -2143569274168823609L);
                    var4 = (int)(var3 - 1546172957 ^ -7632374734030143673L ^ -7632374734030143673L);
                    var5 += 5;
                    break;
                case 1728339120:
                    int var27 = (Integer.rotateRight(-837927745 ^ var3, 12) - -132711844) * -837927745;
                    return;
                case 2028659671:
                    int var25 = (Integer.rotateLeft(-1820335716 ^ var3, 5) - -522587873) * -1820335715;
                    var4 = var3 - 190214060 ^ -2108591323 ^ -2108591323;
                    var25 = (Integer.rotateRight(-533702914 ^ var3, 15) - 708323325) * -533702913;

                    try {
                        var5 += 3;
                        if ((5578865669598102227L ^ var3 | 1L) == 0L) {
                            throw new IllegalStateException();
                        }

                        var4 = var3 - 1546172957;
                    } catch (IllegalStateException var9) {
                        var4 = var3 - 1546172957 ^ -1119388183 ^ -1119388183;
                    }

                    var5 += 3;
                    break;
                default:
                    int var10000 = Integer.rotateRight(-1842147133 ^ var3, 5) + -1198741800;
                    var4 = Integer.reverse(Integer.reverse(var3 - 1546172957));
            }
        }
    }

    private static CallSite id_6141(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -633009795;
            var15 = Integer.rotateLeft(var15 * 156025589, 28) ^ 1909602185;
            var15 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var15, 11);
            var15 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var15;
            int var16 = var15 ^ 775682281;
            if ((var16 ^ var15) != 775682281) {
                int var10000 = (-193007212 ^ var15) - 1523254198;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.reverse((var4 ^ id_10298 ^ var1.hashCode() ^ var5 + id_10299 + var8 * -1401606131) + id_10298) ^ id_10299);
            }

            String[] var9 = id_10301(new String(var7));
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

    public void id_2072(class_243 var1) {
        int var2 = 2035021290;
        var2 = Integer.rotateLeft(var2 * -307272269, 22) ^ -186446969;
        var2 = Integer.rotateLeft(System.identityHashCode(this) ^ var2, 23);
        var2 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 21);
        int var3 = var2 ^ -238636818;
        if ((var3 ^ var2) != -238636818) {
            int var10000 = (-2004007676 ^ var2) - 1226404702;
        }

        id_6539(this, this.id_6037 + 1);
        this.StreamSpoofModule[this.id_6037] = var1.field_1352;
        this.id_10297[this.id_6037] = var1.field_1351;
        this.id_9928[this.id_6037] = var1.field_1350;
        this.id_6037++;
    }

    public double id_2081(int var1) {
        int var2 = -284982517;
        var2 = Integer.rotateLeft(var2 * 1633680611, 8) ^ -650384864;
        int var3 = var2 ^ -1384024169;
        if ((var3 ^ var2) != -1384024169) {
            int var10000 = (1115878556 ^ var2) + 1496694531;
        }

        return this.StreamSpoofModule[var1];
    }

    private static double[] Cls_176(double[] var0, int var1) {
        int var2 = 2135341781;
        var2 = Integer.rotateLeft(var2 * -277988847, 4) ^ -1102970960;
        var2 = var1 ^ var2;
        int var3 = var2 ^ 438899610;
        if ((var3 ^ var2) != 438899610) {
            int var10000 = (1701816655 ^ var2) + -1741783522;
        }

        return Arrays.copyOf(var0, var1);
    }

    private static String[] yjk422dxf640nn(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static CallSite gpezou9waejv12(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ a2w6ktptqd ^ var1.hashCode()) + var5 + nvnw62wdyqb + var8 ^ a2w6ktptqd, 3) + nvnw62wdyqb
                );
            }

            String[] var9 = yjk422dxf640nn(new String(var7));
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
