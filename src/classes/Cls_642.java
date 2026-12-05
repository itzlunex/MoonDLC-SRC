package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import net.minecraft.class_1297;
import net.minecraft.class_243;

public class Cls_642 {
    private final Cls_210 id_9746;
    private final boolean id_7709;
    private final boolean id_9747;
    private final float id_7721 = 2.0F;
    private int id_1549 = 5;
    private boolean id_0787;
    public static final Cls_642 id_7443 = new Cls_642();
    public static final Cls_642 id_9748 = new Cls_642();
    public static final Cls_642 id_1846 = new Cls_642();
    private static final int uyi2toy8s = 427567647;
    private static final int puu4wkomensoi = -1898721404;

    public Cls_642() {
        this(new Cls_327(), true, true);
    }

    public Cls_642(boolean var1) {
        this(new Cls_327(), var1);
    }

    public Cls_642(Cls_210 var1, boolean var2, boolean var3) {
        this.id_9746 = var1;
        this.id_7709 = var2;
        this.id_9747 = var3;
    }

    public Cls_642(Cls_210 var1, boolean var2) {
        this.id_9746 = var1;
        this.id_7709 = var2;
        this.id_9747 = false;
    }



    public Cls_335 id_9251(Cls_356 var1, Object var2) {
        try {
            int var3 = 2061825609;
            var3 = Integer.rotateLeft(var3 * 1662602425, 16) ^ -133348382;
            var3 = System.identityHashCode(this) ^ var3;
            int var4 = var3 ^ -2053462936;
            if ((var4 ^ var3) != -2053462936) {
                int var10000 = (-8498655 ^ var3) - 2129445089;
            }

            if ((850 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var5) {
            throw null;
        }

        if (!id_9749()) {
            Cls_834.id_0022();
        }

        return new Cls_335(var1, null, null, this.id_9746, this.id_1549, 2.0F, this.id_7709, this.id_9747, var2).id_6028(this.id_0787);
    }

    public Cls_335 id_4612(Cls_356 var1, class_243 var2, class_1297 var3, Object var4) {
        int var5 = 1193202199;
        var5 = Integer.rotateLeft(var5 * -1882389033, 26) ^ 819669069;
        var5 = System.identityHashCode(this) ^ var5;
        var5 = Integer.rotateRight((var2 != null ? System.identityHashCode(var2) : 0) ^ var5, 13);
        int var6 = var5 ^ 14868734;
        if ((var6 ^ var5) != 14868734) {
            int var10000 = (1207710441 ^ var5) + 1802337001;
        }

        return new Cls_335(var1, var2, var3, this.id_9746, this.id_1549, 2.0F, this.id_7709, this.id_9747, var4).id_6028(this.id_0787);
    }

    public Cls_642 id_1337(int var1) {
        this.id_1549 = var1;
        return this;
    }

    private static Cls_335 id_8672(Cls_335 var0, boolean var1) {
        int var2 = -1084256142;
        var2 = Integer.rotateLeft(var2 * 1178605695, 8) ^ -1632547886;
        int var3 = var2 ^ 2092737062;
        if ((var3 ^ var2) != 2092737062) {
            int var10000 = (-1008520620 ^ var2) - -758346237;
        }

        return var0.id_6028(var1);
    }

    private static boolean id_4433() {
        int var0 = id_9750.id_9751(1620632725);
        int var1 = var0 ^ 1878775511;
        if ((var1 ^ var0) != 1878775511) {
            int var10000 = Integer.rotateRight(258159170 ^ var0, 4) + -513755847;
        }

        return Cls_834.id_0025();
    }

    public Cls_642 id_7555(boolean var1) {
        int var2 = id_9750.id_9751(-804107949);
        var2 = (var1 ? 1 : 0) ^ var2;
        int var3 = var2 ^ -1515520718;
        if ((var3 ^ var2) != -1515520718) {
            int var10000 = Integer.rotateLeft(1975039073 ^ var2, 17) + 1169913594;
            var10000 = (int)(-5257360631894054065L ^ var2 ^ -3906728528284433467L);
        }

        this.id_0787 = var1;
        return this;
    }

    public Cls_335 id_9752(Cls_356 var1, class_243 var2, class_1297 var3, boolean var4, boolean var5, Object var6) {
        int var9 = 0;
        int var7 = -216429327;
        var7 = Integer.rotateLeft(var7 * -1045569087, 18) ^ 862098151;
        var7 = Integer.rotateRight(System.identityHashCode(this) ^ var7, 8);
        var7 = (var2 != null ? System.identityHashCode(var2) : 0) ^ var7;
        int var8 = (419225648 * -1380052783 + -1640112419 ^ var7) + -1228251701 - -1228251701;

        while (true) {
            var9 = ((var8 ^ var7) - -1640112419) * 1151617073;
            if (var9 != -1755775245) {
                if (var9 == 2011940145) {
                    int var70 = (Integer.rotateRight(505125051 ^ var7, 6) + -1447748128) * 505125051;
                    throw null;
                }

                int var39 = (Integer.rotateLeft(19573852 ^ var7, 3) - 680033887) * 19573853;
                if (var9 != -2103222249) {
                    switch (var9) {
                        case -1691312828:
                            var39 = Integer.rotateRight(1537902147 ^ var7, 14) + 503570776;
                            var8 = -1245674217 * -1380052783 + -1640112419 ^ var7 ^ -1917178500 ^ -1917178500;
                            var39 = (Integer.rotateRight(396232726 ^ var7, 5) - -528442907) * 396232727;

                            try {
                                var9--;
                                var8 = 419225648 * -1380052783 + -1640112419 ^ var7;
                            } catch (IllegalStateException var12) {
                                var8 = (419225648 * -1380052783 + -1640112419 ^ var7) + 816577471 - 816577471;
                            }

                            var9++;
                            break;
                        case -1255159700:
                            var39 = Integer.rotateLeft(-1178197276 ^ var7, 10) - -2091132713;
                            var39 = (int)(-2569241177451057047L ^ var7 ^ -8289671428560382623L);
                            var8 = (419225648 * -1380052783 + -1640112419 ^ var7) + 161587149 - 161587149;
                            var9 += 3;
                            break;
                        case -1147034286:
                            var39 = (Integer.rotateRight(689750451 ^ var7, 8) + -19328024) * 689750451;
                            return id_8672(new Cls_335(var1, var2, var3, this.id_9746, this.id_1549, 2.0F, var4, var5, var6), this.id_0787);
                        case -677357010:
                            var39 = (Integer.rotateLeft(1118128536 ^ var7, 11) + 375490723) * 1118128537;

                            try {
                                var9 += 2;
                                var8 = 419225648 * -1380052783 + -1640112419 ^ var7;
                            } catch (IllegalArgumentException var10) {
                                var8 = (int)(419225648 * -1380052783 + -1640112419 ^ var7 ^ 251630495397360492L ^ 251630495397360492L);
                            }

                            var9 -= 2;
                            break;
                        case -452252202:
                            var39 = Integer.rotateLeft(-731324283 ^ var7, 13) - -1122971818;
                            var39 = (int)(1646715166606551887L ^ var7 ^ 6917673176100601957L);
                            var8 = (int)(-2021065604 * -1380052783 + -1640112419 ^ var7 ^ -2902027975086519995L ^ -2902027975086519995L);
                            var39 = (Integer.rotateRight(-201374501 ^ var7, 17) + -1874397760) * -201374501;
                            var8 = 419225648 * -1380052783 + -1640112419 ^ var7 ^ -807066404 ^ -807066404;
                            var39 = (Integer.rotateRight(928379414 ^ var7, 9) - -1211764763) * 928379415;
                            var9 += 4;
                            break;
                        case -261715838:
                            var39 = (Integer.rotateRight(1092679450 ^ var7, 11) + -413430943) * 1092679451;
                            var8 = Integer.reverse(Integer.reverse(1218164940 * -1380052783 + -1640112419 ^ var7));
                            var39 = (Integer.rotateLeft(1796824248 ^ var7, 16) + -59778685) * 1796824249;
                            var39 = (int)(-4465388597610631019L ^ var7 ^ 8936692103531735518L);
                            var8 = -786837777 * -1380052783 + -1640112419 ^ var7 ^ -1305971028 ^ -1305971028;
                            var39 = (int)(639374246082880190L ^ var7 ^ -321360685527483282L);
                            var8 = 419225648 * -1380052783 + -1640112419 ^ var7 ^ -1844894517 ^ -1844894517;
                            break;
                        case -110275522:
                            var39 = Integer.rotateLeft(-1070358035 ^ var7, 11) - 1251883758;
                            var39 = (int)(180442846767409999L ^ var7 ^ -2103036877522491181L);
                            var8 = 747952485 * -1380052783 + -1640112419 ^ var7;
                            var39 = Integer.rotateLeft(-1715400788 ^ var7, 6) - -1564572401;

                            try {
                                var8 = (int)(419225648 * -1380052783 + -1640112419 ^ var7 ^ -3502929470072993445L ^ -3502929470072993445L);
                            } catch (ArithmeticException var11) {
                                var8 = 419225648 * -1380052783 + -1640112419 ^ var7;
                            }

                            var9++;
                            break;
                        case 304332850:
                            var39 = (Integer.rotateLeft(-2060676487 ^ var7, 3) + 616782818) * -2060676487;
                            var39 = (int)(5160628486436875087L ^ var7 ^ -8793134123981397267L);
                            var39 = (int)(-9096977075273787674L ^ var7 ^ -1555914034662166957L);
                            var8 = 419225648 * -1380052783 + -1640112419 ^ var7;
                            var9 += 5;
                            break;
                        case 366841799:
                            var39 = (Integer.rotateLeft(-628842607 ^ var7, 14) + 2053960138) * -628842607;
                            var39 = (int)(1744636521125047119L ^ var7 ^ -7050241068188983875L);
                            var8 = Integer.reverse(Integer.reverse(-1207033726 * -1380052783 + -1640112419 ^ var7));
                            var39 = Integer.rotateRight(-1727728081 ^ var7, 6) - -1946718484;
                            var8 = (int)(419225648 * -1380052783 + -1640112419 ^ var7 ^ 5582255549434571858L ^ 5582255549434571858L);
                            var9 += 5;
                            break;
                        case 419225648:
                            var39 = Integer.rotateRight(955417858 ^ var7, 10) + -373572999;
                            if (id_4433()) {
                                var8 = Integer.reverse(Integer.reverse(1901189439 * -1380052783 + -1640112419 ^ var7));
                                var39 = (Integer.rotateRight(120161630 ^ var7, 3) - -496712291) * 120161631;
                                var8 = 2011940145 * -1380052783 + -1640112419 ^ var7;
                            } else {
                                var39 = (int)(9082322536635448413L ^ var7 ^ 3820437797854859716L);
                                var8 = (int)(-1147034286 * -1380052783 + -1640112419 ^ var7 ^ -4341301613531674632L ^ -4341301613531674632L);
                                var9 += 4;
                            }
                            break;
                        default:
                            var39 = Integer.rotateRight(1599236078 ^ var7, 14) - -1890044659;
                            var8 = 419225648 * -1380052783 + -1640112419 ^ var7;
                    }
                } else {
                    var39 = (Integer.rotateRight(74902334 ^ var7, 3) - -1899750467) * 74902335;
                    var8 = -1283532698 * -1380052783 + -1640112419 ^ var7 ^ 886057270 ^ 886057270;
                    var39 = (Integer.rotateLeft(-1854642792 ^ var7, 5) + -1586107229) * -1854642791;
                    var8 = (int)(94639479 * -1380052783 + -1640112419 ^ var7 ^ -2893300088712291541L ^ -2893300088712291541L);
                    var39 = (Integer.rotateRight(872023443 ^ var7, 9) + 1336167432) * 872023443;
                    var8 = 419225648 * -1380052783 + -1640112419 ^ var7 ^ -1366139742 ^ -1366139742;
                    var9++;
                }
            } else {
                int var10000 = Integer.rotateRight(1433475375 ^ var7, 13) - 1561308140;
                var8 = 680452376 * -1380052783 + -1640112419 ^ var7 ^ 1836064899 ^ 1836064899;
                var10000 = Integer.rotateRight(546748962 ^ var7, 7) + -157406887;

                try {
                    if ((-16569553817734837L ^ var7 | 1L) == 0L) {
                        throw new IllegalArgumentException();
                    }

                    var8 = 419225648 * -1380052783 + -1640112419 ^ var7 ^ -1397056747 ^ -1397056747;
                } catch (IllegalArgumentException var13) {
                    var8 = 419225648 * -1380052783 + -1640112419 ^ var7 ^ 461554556 ^ 461554556;
                }

                var9 -= 3;
            }
        }
    }

    private static boolean id_9749() {
        int var0 = id_9750.id_9751(-352723925);
        int var1 = var0 ^ -709287131;
        if ((var1 ^ var0) != -709287131) {
            int var10000 = Integer.rotateRight(1061224206 ^ var0, 10) - -1388543507;
        }

        return Cls_834.id_0021();
    }

    private static String[] xvlmk2xui1z(String var0) {
        return var0.split("\u0002\u0012", -1);
    }

    private static CallSite e9ii27ibn9r(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ uyi2toy8s ^ var1.hashCode()) + var5 + puu4wkomensoi + var8 ^ uyi2toy8s, 8) + puu4wkomensoi
                );
            }

            String[] var9 = xvlmk2xui1z(new String(var7));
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
