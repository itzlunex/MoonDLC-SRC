package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.WeakHashMap;
import net.minecraft.class_1735;
import net.minecraft.class_310;
import net.minecraft.class_5498;
import net.minecraft.class_9779;

@ModuleInfo(name = "Animation", category = ModuleCategory.Cls_213, desc = "Animates selected actions")
public class AnimationModule extends ModuleBase {
    private static AnimationModule id_2229;
    private final Cls_019 id_3880 = new Cls_019(this, "Animate");
    private final Cls_658 id_3881 = new Cls_658(this.id_3880, "Player List").id_0577();
    private final Cls_658 id_3882 = new Cls_658(this.id_3880, "Inventory").id_0577();
    private final Cls_658 Cls_575 = new Cls_658(this.id_3880, "Camera Zoom");
    private final Cls_658 id_3883 = new Cls_658(this.id_3880, "Chunk Update").id_0577();
    private final Cls_658 AutoMessageModule = new Cls_658(this.id_3880, "Perspective Change");
    private final Cls_658 id_3884 = new Cls_658(this.id_3880, "Chat".concat(" Messages")).id_0577();
    private final Cls_658 id_3885 = new Cls_658(this.id_3880, "Items").id_0577();
    private final Cls_575 id_3886 = new Cls_575(this, "Chunk Animation", this::Cls_769);
    private final Cls_743 id_3887 = new Cls_743(this.id_3886, "Quart").id_1416();
    private final Cls_743 id_3888 = new Cls_743(this.id_3886, "Circ");
    private final Cls_743 id_3889 = new Cls_743(this.id_3886, "Sine");
    private final Cls_743 id_3890 = new Cls_743(this.id_3886, "Cubic");
    private final Cls_366 id_3891 = new Cls_366(this, "Speed", this::id_3892)
        .id_0154(2.0F)
        .id_0155(Float.intBitsToFloat(1876003001 + -783386809))
        .id_0156(1.0F)
        .id_0157(Float.intBitsToFloat(Integer.rotateLeft(1728566401 ^ 1795675269, 28)));
    private final Cls_054 id_3893 = new Cls_054();
    private boolean id_3894;
    private class_5498 id_0898;
    private double id_3895;
    private double PositionRenderModule;
    private double Cls_331;
    private long id_0251;
    private static final long id_3896 = 320000000L;
    private final Map<Object, Float> id_2683 = new WeakHashMap<>();
    private static final int id_3897 = -948247072;
    private static final int id_3898 = 844824493;
    private static final int id_3179 = -1704785719;
    private static final int id_3899 = -1699334011;
    private static final int xs6cb2eanse = 283923446;
    private static final int o1zj0mi = -645573453;

    public AnimationModule() {
        id_2229 = this;
    }



    @Override
    public void nt() {
        try {
            int var1 = -499239092;
            var1 = Integer.rotateLeft(var1 * 2017921919, 25) ^ 810171357;
            var1 = System.identityHashCode(this) ^ var1;
            int var2 = var1 ^ 991344334;
            if ((var2 ^ var1) != 991344334) {
                int var10000 = (-651656830 ^ var1) - -1036947387;
            }

            if ((452 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        if (Cls_834.id_0025()) {
            throw null;
        }

        this.id_3894 = false;
        this.id_3893.id_0317(0.0);
        id_3900(this);
    }

    @Override
    public void nc() {
        int var1 = Cls_169.id_3284(-874626168);
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 369440774;
        if ((var2 ^ var1) != 369440774) {
            int var10000 = Integer.rotateRight(-572818546 ^ var1, 14) - -504261267;
        }

        this.id_3894 = false;
        id_3901(this.id_3893, 0.0);
        this.id_3902();
    }

    private static class_9779 id_3903(class_310 var0) {
        int var1 = Cls_169.id_3284(-472818526);
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -365718714;
        if ((var2 ^ var1) != -365718714) {
            int var10000 = Integer.rotateLeft(165859300 ^ var1, 4) - 919915479;
        }

        return var0.method_61966();
    }

    private static double id_3904(double var0, double var2) {
        int var4 = 1422857118;
        var4 = Integer.rotateLeft(var4 * 119789501, 12) ^ -1150735673;
        int var5 = var4 ^ -390236133;
        if ((var5 ^ var4) != -390236133) {
            int var10000 = (-1133352059 ^ var4) - 1495844265;
        }

        return Math.min(var0, var2);
    }

    private static String[] kx02b5c9sgmreo(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private void id_3905() {
        if (this.id_0251 == 0L) {
            this.id_3895 = this.Cls_331;
        } else {
            double var1 = (System.nanoTime() - this.id_0251) / 3.2E8;
            if (var1 >= 1.0) {
                this.id_3895 = this.Cls_331;
                this.id_0251 = 0L;
            } else {
                double var3 = Math.max(0.0, var1);
                double var5 = 1.0 - Math.pow(1.0 - var3, 3.0);
                this.id_3895 = this.PositionRenderModule + (this.Cls_331 - this.PositionRenderModule) * var5;
            }
        }
    }

    public double id_3906(double var1) {
        double var3 = 0.0;
        double var5 = 0.0;
        double var7 = 0.0;
        int var11 = 0;
        int var9 = -494987842;
        var9 = Integer.rotateLeft(var9 * -480184525, 18) ^ -1616181123;
        var9 = System.identityHashCode(this) ^ var9;
        int var10 = Integer.reverse(Integer.reverse(var9 - 1938500559));

        while (true) {
            switch (var9 - var10) {
                case -2125989340:
                    int var87 = (Integer.rotateRight(-957936454 ^ var9, 11) + 441985473) * -957936453;
                    var5 = 1.0 - var3;
                    var7 = 1.0 - var5 * var5 * var5 * var5;

                    try {
                        var11 -= 2;
                        var10 = var9 - -1810191012;
                    } catch (ArithmeticException var18) {
                        var10 = var9 - -1810191012 ^ 579157203 ^ 579157203;
                    }

                    var11 += 3;
                    break;
                case -1959570300:
                    int var85 = Integer.rotateRight(-1617428794 ^ var9, 6) - 1472559413;
                    var10 = var9 - -1828336854;
                    var85 = Integer.rotateRight(-587298806 ^ var9, 14) + -953149327;
                    var10 = var9 - 1938500559 ^ 622195025 ^ 622195025;
                    break;
                case -1810191012:
                    return var7;
                case -1673154282:
                    int var83 = (Integer.rotateLeft(-1595300459 ^ var9, 7) - -2136429498) * -1595300459;
                    var83 = (int)(7087271255448283983L ^ var9 ^ -1576115721120159385L);

                    try {
                        var11 -= 3;
                        if ((-2858327619770194237L ^ var9 | 1L) == 0L) {
                            throw new IllegalStateException();
                        }

                        var10 = (int)(var9 - 1938500559 ^ 5222225463287331837L ^ 5222225463287331837L);
                    } catch (IllegalStateException var13) {
                        var10 = var9 - 1938500559 ^ 2110850471 ^ 2110850471;
                    }

                    var11--;
                    break;
                case -1670076209:
                    int var80 = (Integer.rotateRight(-658722465 ^ var9, 14) - 1127684540) * -658722465;
                    var10 = (int)(var9 - -1437609245 ^ -1268216628546527174L ^ -1268216628546527174L);
                    var80 = (Integer.rotateLeft(1918675964 ^ var9, 17) - -577342785) * 1918675965;
                    var10 = var9 - 1938500559;
                    var80 = (Integer.rotateRight(1599399123 ^ var9, 14) + -1884990264) * 1599399123;
                    var11 += 4;
                    break;
                case -1435138150:
                    int var79 = Integer.rotateRight(-2014337401 ^ var9, 3) - 2053294484;
                    Cls_834.id_0022();
                    throw null;
                case -1395400812:
                    int var76 = Integer.rotateLeft(407803500 ^ var9, 6) - -169748913;
                    var10 = Integer.reverse(Integer.reverse(var9 - 1938500559));
                    var76 = (Integer.rotateLeft(-1334462863 ^ var9, 9) + 1654568682) * -1334462863;
                    var76 = (int)(8270605956054051663L ^ var9 ^ -3609490952877946785L);
                    var11++;
                    break;
                case -1260644466:
                    int var74 = (Integer.rotateRight(-1828731337 ^ var9, 5) - -782852124) * -1828731337;
                    var10 = Integer.reverse(Integer.reverse(var9 - -764082705));
                    var74 = Integer.rotateRight(-1788627162 ^ var9, 5) - 460377301;
                    var10 = (int)(var9 - 1938500559 ^ 8254802484976263012L ^ 8254802484976263012L);
                    var11 += 4;
                    break;
                case -457963328:
                    int var70 = (Integer.rotateLeft(428196120 ^ var9, 6) + 462422307) * 428196121;
                    if (id_3907(this.id_3886) == this.id_3889) {
                        var10 = var9 - -399301195;
                        var70 = Integer.rotateRight(-1698292565 ^ var9, 6) + -1034217488;
                        var11 += 3;
                    } else {
                        var70 = (int)(224880345133256984L ^ var9 ^ 2560241373271272428L);
                        var10 = var9 - -1233539243;
                        var70 = (int)(128617177412069915L ^ var9 ^ 2033564219698425408L);
                        var10 = var9 - -455928947 + -1594541442 - -1594541442;
                        var11 += 5;
                    }
                    break;
                case -455928947:
                    int var69 = (Integer.rotateRight(1907162519 ^ var9, 17) - -934259580) * 1907162519;
                    if (this.id_3886.id_0343() == this.id_3890) {
                        var10 = var9 - 1396608065 + 1129142083 - 1129142083;
                        var11 -= 5;
                    } else {
                        try {
                            var11 -= 3;
                            var10 = (int)(var9 - -2125989340 ^ -4080606344226463235L ^ -4080606344226463235L);
                        } catch (NoSuchElementException var19) {
                            var10 = var9 - -2125989340;
                        }

                        var11 += 4;
                    }
                    break;
                case -399301195:
                    int var68 = (Integer.rotateLeft(1449346288 ^ var9, 13) + 2053306443) * 1449346289;
                    var7 = Math.sin(
                        var3
                            * Double.longBitsToDouble(-3398943896777163734L ^ -8008060447593246414L)
                            / Double.longBitsToDouble(8612972168899311413L ^ 4001286150471923509L)
                    );

                    try {
                        var11 += 3;
                        if ((-5481106856502652671L ^ var9 | 1L) == 0L) {
                            throw new IllegalArgumentException();
                        }

                        var10 = (int)(var9 - -1810191012 ^ -3589084083588223704L ^ -3589084083588223704L);
                    } catch (IllegalArgumentException var17) {
                        var10 = var9 - -1810191012 ^ 187419863 ^ 187419863;
                    }

                    var11 -= 4;
                    break;
                case -210671284:
                    int var66 = (Integer.rotateLeft(-57914188 ^ var9, 18) - -1722095353) * -57914187;
                    var10 = var9 - 1938500559 ^ -1788465814 ^ -1788465814;
                    var66 = (Integer.rotateRight(692575610 ^ var9, 8) + 68251905) * 692575611;
                    var11 += 2;
                    break;
                case 123114191:
                    int var62 = (Integer.rotateLeft(-1128541767 ^ var9, 10) + -551811934) * -1128541767;
                    var62 = (int)(9081930329149991759L ^ var9 ^ 178036333740642755L);
                    var10 = var9 - -1925857987 + 1943068635 - 1943068635;
                    var62 = (Integer.rotateRight(687182619 ^ var9, 8) + -98930816) * 687182619;
                    var10 = var9 - 1952833242 ^ -1049350640 ^ -1049350640;
                    var62 = (Integer.rotateRight(1908770710 ^ var9, 17) - -884405659) * 1908770711;
                    var10 = Integer.reverse(Integer.reverse(var9 - 1938500559));
                    break;
                case 148487756:
                    int var58 = (Integer.rotateRight(575950355 ^ var9, 7) + 747836296) * 575950355;
                    var3 = Math.max(0.0, Math.min(1.0, var1));
                    if (this.id_3886.id_0343() != this.id_3888) {
                        var58 = (int)(7651010433932382476L ^ var9 ^ 5735072451776182666L);
                        var10 = (int)(var9 - 481235992 ^ -4358750087018463603L ^ -4358750087018463603L);
                        var58 = (int)(8750478319243331179L ^ var9 ^ 2172562619036163854L);
                        var10 = var9 - 1506093476;
                    } else {
                        var10 = (int)(var9 - -1218415509 ^ 760940674940942329L ^ 760940674940942329L);
                        var58 = Integer.rotateLeft(-1426582392 ^ var9, 8) + -1201136717;
                        var10 = Integer.reverse(Integer.reverse(var9 - 1860654546));
                        var11 -= 3;
                    }
                    break;
                case 799702236:
                    int var56 = Integer.rotateRight(1796800262 ^ var9, 16) - -60522251;
                    var10 = Integer.reverse(Integer.reverse(var9 - -168139991));
                    var56 = Integer.rotateLeft(-1177613876 ^ var9, 10) - -2073047313;

                    try {
                        var11 += 4;
                        if ((-4633515039948265843L ^ var9 | 1L) == 0L) {
                            throw new IllegalStateException();
                        }

                        var10 = var9 - 1938500559 + -1543946556 - -1543946556;
                    } catch (IllegalStateException var12) {
                        var10 = Integer.reverse(Integer.reverse(var9 - 1938500559));
                    }
                    break;
                case 998474879:
                    int var55 = Integer.rotateRight(-126399093 ^ var9, 18) + 449839888;

                    try {
                        if ((-864564023142891197L ^ var9 | 1L) == 0L) {
                            throw new NoSuchElementException();
                        }

                        var10 = var9 - 1938500559 + 1091507614 - 1091507614;
                    } catch (NoSuchElementException var14) {
                        var10 = var9 - 1938500559 + 2057598362 - 2057598362;
                    }
                    break;
                case 1197774290:
                    int var54 = (Integer.rotateRight(-902571850 ^ var9, 12) - -2136679099) * -902571849;

                    try {
                        var11 += 5;
                        var10 = (int)(var9 - 1938500559 ^ -3773467824960734091L ^ -3773467824960734091L);
                    } catch (IllegalArgumentException var16) {
                        var10 = var9 - 1938500559;
                    }

                    var11 -= 2;
                    break;
                case 1396608065:
                    int var53 = (Integer.rotateRight(258444822 ^ var9, 4) - -504900635) * 258444823;
                    var5 = 1.0 - var3;
                    var7 = 1.0 - var5 * var5 * var5;
                    var10 = var9 - -1810191012 ^ 2044317622 ^ 2044317622;
                    break;
                case 1506093476:
                    int var49 = (Integer.rotateLeft(1859872157 ^ var9, 16) - 1894706494) * 1859872157;
                    var49 = (int)(-6023059137907856561L ^ var9 ^ 7651759915361957122L);
                    if (id_3907(this.id_3886) != this.id_3889) {
                        var49 = (int)(3077919394022060521L ^ var9 ^ 1419745777058969788L);
                        var10 = Integer.reverse(Integer.reverse(var9 - 662572800));
                        var49 = (int)(-2561732101051291898L ^ var9 ^ 3532188307782505780L);
                        var10 = var9 - -455928947 + -499150838 - -499150838;
                    } else {
                        var10 = var9 - -399301195 + -1465680850 - -1465680850;
                    }
                    break;
                case 1779164097:
                    int var45 = (Integer.rotateRight(-434578786 ^ var9, 15) - -513796003) * -434578785;
                    var10 = var9 - 307664090 ^ 1593460607 ^ 1593460607;
                    var45 = (Integer.rotateRight(1135330358 ^ var9, 11) - 908747205) * 1135330359;
                    var45 = (int)(7276350926499674454L ^ var9 ^ 7515270286494360612L);
                    var10 = var9 - 1405258437;
                    var45 = (int)(-1515830879813771377L ^ var9 ^ -6718835249448978372L);
                    var10 = Integer.reverse(Integer.reverse(var9 - 1938500559));
                    var11 += 5;
                    break;
                case 1860654546:
                    int var43 = Integer.rotateRight(-1262459634 ^ var9, 9) - -408298515;
                    var7 = Math.sqrt(1.0 - Math.pow(var3 - 1.0, Double.longBitsToDouble(-9086767557513823960L ^ -4475081539086436056L)));
                    var10 = var9 - 1146938236 ^ 671517366 ^ 671517366;
                    var43 = (Integer.rotateRight(-574055589 ^ var9, 14) + -542609600) * -574055589;
                    var10 = var9 - -1810191012 + -378994804 - -378994804;
                    var11 += 4;
                    break;
                case 1917166416:
                    int var41 = (Integer.rotateRight(1318543155 ^ var9, 12) + -2001590680) * 1318543155;
                    var10 = var9 - -1893475190 + 1194125422 - 1194125422;
                    var41 = Integer.rotateRight(2125122735 ^ var9, 18) - 1527539820;

                    try {
                        if ((-1088980987634890349L ^ var9 | 1L) == 0L) {
                            throw new ArithmeticException();
                        }

                        var10 = Integer.reverse(Integer.reverse(var9 - 1938500559));
                    } catch (ArithmeticException var15) {
                        var10 = var9 - 1938500559 ^ 1119272077 ^ 1119272077;
                    }
                    break;
                case 1938500559:
                    int var40 = (Integer.rotateRight(-116093733 ^ var9, 18) + 769306048) * -116093733;
                    if (!id_3908()) {
                        try {
                            var11 -= 5;
                            if ((1088968047011388409L ^ var9 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var10 = (int)(var9 - -1435138150 ^ -4686947614089444646L ^ -4686947614089444646L);
                        } catch (ArithmeticException var21) {
                            var10 = var9 - -1435138150;
                        }

                        var11 += 2;
                    } else {
                        try {
                            var11 -= 5;
                            if ((5829870465312357579L ^ var9 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var10 = var9 - 148487756 ^ -953242050 ^ -953242050;
                        } catch (ArithmeticException var20) {
                            var10 = var9 - 148487756 + -1317345032 - -1317345032;
                        }

                        var11 += 4;
                    }
                    break;
                default:
                    int var10000 = (Integer.rotateRight(-1953165766 ^ var9, 4) + -345352127) * -1953165765;
                    var10 = Integer.reverse(Integer.reverse(var9 - 1938500559));
            }
        }
    }

    private void id_3902() {
        int var1 = -1881656353;
        var1 = Integer.rotateLeft(var1 * 476028425, 26) ^ -454499639;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -1624116298;
        if ((var2 ^ var1) != -1624116298) {
            int var10000 = (283754601 ^ var1) - 896488738;
        }

        this.id_0898 = null;
        this.id_3895 = 0.0;
        this.PositionRenderModule = 0.0;
        this.Cls_331 = 0.0;
        this.id_0251 = 0L;
    }

    public boolean id_3909() {
        int var1 = 2042487622;
        var1 = Integer.rotateLeft(var1 * 1738683949, 16) ^ 873033933;
        int var2 = var1 ^ 1302606612;
        if ((var2 ^ var1) != 1302606612) {
            int var10000 = (874106962 ^ var1) + 1720004337;
        }

        return this.Cls_575.id_0525();
    }

    public float id_3910(boolean var1) {
        int var6 = Cls_169.id_3284(1521995021);
        var6 = System.identityHashCode(this) ^ var6;
        var6 = Integer.rotateRight((var1 ? 1 : 0) ^ var6, 27);
        int var7 = var6 ^ -1429915207;
        if ((var7 ^ var6) != -1429915207) {
            int var10000 = (Integer.rotateLeft(-260901708 ^ var6, 17) - 575226119) * -260901707;
        }

        double var2 = var1 ? 1.0 : 0.0;
        if (this.id_0007() && id_3911(this) && mc.field_1690 != null) {
            class_5498 var4 = mc.field_1690.method_31044();
            if (this.id_0898 == null) {
                this.id_0898 = var4;
                this.id_3895 = var2;
                this.PositionRenderModule = var2;
                this.Cls_331 = var2;
                return (float)var2;
            }

            this.id_3905();
            if (var4 != this.id_0898 || var2 != this.Cls_331) {
                boolean var5 = var4 != this.id_0898 && !var4.method_31034() && !this.id_0898.method_31034();
                if (var5) {
                    this.id_3895 = 0.0;
                }

                this.id_0898 = var4;
                this.PositionRenderModule = this.id_3895;
                this.Cls_331 = var2;
                this.id_0251 = System.nanoTime();
            }

            id_3912(this);
            return (float)Math.max(0.0, id_3904(1.0, this.id_3895));
        } else {
            this.id_3895 = var2;
            this.Cls_331 = var2;
            this.PositionRenderModule = var2;
            this.id_0251 = 0L;
            this.id_0898 = mc.field_1690 == null ? null : mc.field_1690.method_31044();
            return (float)var2;
        }
    }

    public boolean id_3913() {
        int var1 = 1148682660;
        var1 = Integer.rotateLeft(var1 * -564219067, 22) ^ 1082663600;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 6);
        int var2 = var1 ^ 330370866;
        if ((var2 ^ var1) != 330370866) {
            int var10000 = (1472630422 ^ var1) + -5293697;
        }

        return id_3914(this.AutoMessageModule);
    }

    private static String id_3915(String var0, int var1, int var2, int var3) {
        int var6 = -950448687;
        var6 = Integer.rotateLeft(var6 * -1681171315, 26) ^ 907115821;
        var6 = Integer.rotateLeft(var1 ^ var6, 12);
        var6 = var2 ^ var6;
        int var7 = var6 ^ 543285578;
        if ((var7 ^ var6) != 543285578) {
            int var10000 = (-415716197 ^ var6) + 1238866696;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ -1119898716 ^ var2 - var5) + id_3898, 12) ^ id_3897 + var5 * 1690751555);
        }

        return new String(var4);
    }

    private static boolean id_3916(Cls_658 var0) {
        int var1 = -721031366;
        var1 = Integer.rotateLeft(var1 * -807839915, 14) ^ -171989516;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 5);
        int var2 = var1 ^ -1887435864;
        if ((var2 ^ var1) != -1887435864) {
            int var10000 = (1518726290 ^ var1) - -1469918034;
        }

        return var0.id_0525();
    }

    private static Float id_3917(float var0) {
        int var1 = -1613361642;
        var1 = Integer.rotateLeft(var1 * -342431285, 7) ^ -51401884;
        var1 = Integer.rotateRight(Float.floatToIntBits(var0) ^ var1, 9);
        int var2 = var1 ^ 1498480237;
        if ((var2 ^ var1) != 1498480237) {
            int var10000 = (-964235141 ^ var1) + -1428089913;
        }

        return var0;
    }

    private static double id_3918(double var0) {
        int var2 = 1044463958;
        var2 = Integer.rotateLeft(var2 * -1455773005, 16) ^ -32173110;
        int var3 = var2 ^ -266968330;
        if ((var3 ^ var2) != -266968330) {
            int var10000 = (-833150048 ^ var2) - -617120899;
        }

        return Math.exp(var0);
    }

    private static String[] Cls_305(String var0) {
        int var1 = 848790910;
        var1 = Integer.rotateLeft(var1 * 2000674247, 16) ^ 582005743;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 18);
        int var2 = var1 ^ 1326003434;
        if ((var2 ^ var1) != 1326003434) {
            int var10000 = (2107552148 ^ var1) - 1118594195;
        }

        return var0.split("\u0004\u0015", -1);
    }

    private static float id_3919(int var0) {
        int var1 = 368637771;
        var1 = Integer.rotateLeft(var1 * -1424899361, 5) ^ -2042497109;
        var1 = var0 ^ var1;
        int var2 = var1 ^ 1619010560;
        if ((var2 ^ var1) != 1619010560) {
            int var10000 = (1970852683 ^ var1) + 802700867;
        }

        return Float.intBitsToFloat(var0);
    }

    private static void id_3920() {
        int var0 = Cls_169.id_3284(-1617696645);
        int var1 = var0 ^ 333290236;
        if ((var1 ^ var0) != 333290236) {
            int var10000 = Integer.rotateRight(-1941015929 ^ var0, 4) - 31292820;
        }

        Cls_834.id_0022();
    }

    private static Cls_743 id_3907(Cls_575 var0) {
        int var1 = 422577934;
        var1 = Integer.rotateLeft(var1 * -43710183, 17) ^ 1732110312;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -2033726000;
        if ((var2 ^ var1) != -2033726000) {
            int var10000 = (-1611150626 ^ var1) + 453348312;
        }

        return var0.id_0343();
    }

    private static void id_3900(AnimationModule var0) {
        int var1 = 589220132;
        var1 = Integer.rotateLeft(var1 * -2032065639, 14) ^ -2031145899;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 5);
        int var2 = var1 ^ -515246708;
        if ((var2 ^ var1) != -515246708) {
            int var10000 = (-1034470232 ^ var1) + 1181721087;
        }

        var0.id_3902();
    }

    private static float id_3921(float var0, float var1) {
        int var2 = -23377608;
        var2 = Integer.rotateLeft(var2 * 1049314697, 8) ^ -2044288713;
        var2 = Float.floatToIntBits(var1) ^ var2;
        int var3 = var2 ^ -1962852652;
        if ((var3 ^ var2) != -1962852652) {
            int var10000 = (1973057516 ^ var2) - -2024961030;
        }

        return Math.min(var0, var1);
    }

    private static boolean id_3908() {
        int var0 = -1507266942;
        var0 = Integer.rotateLeft(var0 * 795838837, 7) ^ 1485164903;
        int var1 = var0 ^ -57502127;
        if ((var1 ^ var0) != -57502127) {
            int var10000 = (1522170067 ^ var0) - -788669018;
        }

        return Cls_834.id_0021();
    }

    private static void id_3901(Cls_054 var0, double var1) {
        int var3 = Cls_169.id_3284(-701542326);
        var3 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var3, 25);
        var3 = (int)Double.doubleToLongBits(var1) ^ var3;
        int var4 = var3 ^ 2058639110;
        if ((var4 ^ var3) != 2058639110) {
            int var10000 = Integer.rotateLeft(-1399126196 ^ var3, 8) - -349994641;
        }

        var0.id_0317(var1);
    }

    private static boolean id_3922(Cls_658 var0) {
        int var1 = 1512343501;
        var1 = Integer.rotateLeft(var1 * 195053703, 28) ^ -449310192;
        int var2 = var1 ^ 182478613;
        if ((var2 ^ var1) != 182478613) {
            int var10000 = (1355079896 ^ var1) + 997710233;
        }

        return var0.id_0525();
    }

    private static void id_3912(AnimationModule var0) {
        int var1 = -1613263486;
        var1 = Integer.rotateLeft(var1 * 909981367, 25) ^ -1083601593;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 873675893;
        if ((var2 ^ var1) != 873675893) {
            int var10000 = (-1413172745 ^ var1) + -135829633;
        }

        var0.id_3905();
    }

    private static int id_3923(int var0) {
        int var1 = Cls_169.id_3284(-629156599);
        int var2 = var1 ^ -303486682;
        if ((var2 ^ var1) != -303486682) {
            int var10000 = Integer.rotateRight(932641839 ^ var1, 9) - -1079629588;
        }

        return Integer.reverse(var0);
    }

    private static boolean id_3914(Cls_658 var0) {
        int var1 = -996289698;
        var1 = Integer.rotateLeft(var1 * 1972637277, 5) ^ -104605508;
        int var2 = var1 ^ 1242602451;
        if ((var2 ^ var1) != 1242602451) {
            int var10000 = (-1903343475 ^ var1) + 470852910;
        }

        return var0.id_0525();
    }

    private static int id_3924(int var0, int var1) {
        int var2 = Cls_169.id_3284(1298127115);
        var2 = Integer.rotateRight(var1 ^ var2, 8);
        int var3 = var2 ^ 515178723;
        if ((var3 ^ var2) != 515178723) {
            int var10000 = Integer.rotateLeft(1407900136 ^ var2, 13) + 768475731;
        }

        return Integer.rotateLeft(var0, var1);
    }

    private float id_3925(float var1) {
        try {
            int var5 = -971198787;
            var5 = Integer.rotateLeft(var5 * -892513363, 5) ^ 1542016583;
            var5 = System.identityHashCode(this) ^ var5;
            var5 = Integer.rotateLeft(Float.floatToIntBits(var1) ^ var5, 4);
            int var6 = var5 ^ -1402745789;
            if ((var6 ^ var5) != -1402745789) {
                int var10000 = (1786733310 ^ var5) + 2068455835;
            }

            if ((287 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var7) {
            throw null;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        } else {
            float var2 = Math.max(0.0F, Math.min(1.0F, var1));
            float var3 = Float.intBitsToFloat(Integer.reverse(766977308) ^ 125640916);
            float var4 = var3 + 1.0F;
            return 1.0F
                + var4 * (float)Math.pow(var2 - 1.0F, Double.longBitsToDouble(1537387350714641302L ^ 6151325168955714454L))
                + var3 * (float)Math.pow(var2 - 1.0F, Double.longBitsToDouble(-7975957990590267891L ^ -3364271972162879987L));
        }
    }

    private static int id_3926(int var0, int var1) {
        int var2 = Cls_169.id_3284(-783403202);
        var2 = Integer.rotateRight(var0 ^ var2, 3);
        int var3 = var2 ^ -1963538571;
        if ((var3 ^ var2) != -1963538571) {
            int var10000 = Integer.rotateRight(1538846795 ^ var2, 14) + 532854864;
        }

        return Integer.rotateLeft(var0, var1);
    }

    private static float id_3927(int var0) {
        int var1 = 250350338;
        var1 = Integer.rotateLeft(var1 * 289589309, 18) ^ -188082954;
        int var2 = var1 ^ -1455828775;
        if ((var2 ^ var1) != -1455828775) {
            int var10000 = (-1479156773 ^ var1) + -10125938;
        }

        return Float.intBitsToFloat(var0);
    }

    private static boolean id_3911(AnimationModule var0) {
        int var1 = 569408622;
        var1 = Integer.rotateLeft(var1 * -1102956317, 25) ^ 185567811;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 18);
        int var2 = var1 ^ -529603618;
        if ((var2 ^ var1) != -529603618) {
            int var10000 = (-1046569040 ^ var1) - 1770238026;
        }

        return var0.id_3913();
    }

    public boolean id_2531() {
        int var1 = -100044137;
        var1 = Integer.rotateLeft(var1 * 2063144339, 22) ^ 9823810;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 15);
        int var2 = var1 ^ -1091481954;
        if ((var2 ^ var1) != -1091481954) {
            int var10000 = (1157118985 ^ var1) + 1802042156;
        }

        return id_3916(this.id_3884);
    }

    public boolean id_0308() {
        int var1 = 2083650442;
        var1 = Integer.rotateLeft(var1 * 1170427279, 10) ^ 1143929563;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 9);
        int var2 = var1 ^ -1434672035;
        if ((var2 ^ var1) != -1434672035) {
            int var10000 = (-699572265 ^ var1) + 1135244005;
        }

        return FireFlyModule(this.id_3885);
    }

    public float id_3928(long var1) {
        try {
            int var4 = -1933518784;
            var4 = Integer.rotateLeft(var4 * -885188779, 22) ^ 21550128;
            var4 = (int)var1 ^ var4;
            int var5 = var4 ^ 1256186101;
            if ((var5 ^ var4) != 1256186101) {
                int var10000 = (-971032395 ^ var4) + -1704521166;
            }

            if ((665 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var6) {
            throw null;
        }

        if (!id_3929()) {
            Cls_834.id_0022();
            throw null;
        } else if (this.id_0007() && this.id_3930()) {
            float var3 = id_3921(
                1.0F,
                (float)(System.currentTimeMillis() - var1)
                    / Math.max(Float.intBitsToFloat(id_3924(1187373169 ^ 1187375141, 19)), this.id_3891.id_0175() * Float.intBitsToFloat(id_3926(902164488 ^ 1032089608, 3)))
            );
            return id_3927(1457346238 ^ 1770094152) + Float.intBitsToFloat(816720038 ^ 245462159) * this.id_3925(var3);
        } else {
            return 1.0F;
        }
    }

    public float id_3931(class_1735 var1, boolean var2) {
        try {
            int var8 = 1806031629;
            var8 = Integer.rotateLeft(var8 * -739717033, 16) ^ 893676348;
            var8 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var8, 5);
            var8 = Integer.rotateLeft((var2 ? 1 : 0) ^ var8, 25);
            int var9 = var8 ^ -824568658;
            if ((var9 ^ var8) != -824568658) {
                int var10000 = (-1518350429 ^ var8) - 1534769633;
            }

            if ((831 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var10) {
            throw null;
        }

        if (!Cls_834.id_0021()) {
            id_3920();
        }

        float var3 = this.id_2683.getOrDefault(var1, id_3917(1.0F));
        float var4 = var2 ? Float.intBitsToFloat(id_3923(1039189860) ^ 423825340) : 1.0F;
        float var5 = var2 ? Float.intBitsToFloat(Integer.reverse(-162215596) ^ 1782786671) : Float.intBitsToFloat(-1651404288 ^ -583953920);
        float var6 = mc.method_61966() != null ? id_3903(mc).method_60636() : Float.intBitsToFloat(Integer.rotateLeft(-603248528 ^ 282655932, 12));
        float var7 = var3 + (var4 - var3) * (1.0F - (float)id_3918(-var5 * var6));
        this.id_2683.put(var1, var7);
        return var7;
    }

    public boolean id_3930() {
        int var1 = -379882206;
        var1 = Integer.rotateLeft(var1 * -1547652657, 21) ^ 227961347;
        int var2 = var1 ^ 1468846858;
        if ((var2 ^ var1) != 1468846858) {
            int var10000 = (-1093163480 ^ var1) - 135613970;
        }

        return id_3922(this.id_3882);
    }

    private static boolean FireFlyModule(Cls_658 var0) {
        int var1 = 851232621;
        var1 = Integer.rotateLeft(var1 * 1809867757, 9) ^ -919527750;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 1455253415;
        if ((var2 ^ var1) != 1455253415) {
            int var10000 = (1677828298 ^ var1) + -1466098268;
        }

        return var0.id_0525();
    }

    public boolean id_1370() {
        int var1 = -140857117;
        var1 = Integer.rotateLeft(var1 * 237336857, 23) ^ 1304359777;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -337948992;
        if ((var2 ^ var1) != -337948992) {
            int var10000 = (474086947 ^ var1) + -360440175;
        }

        return this.id_3881.id_0525();
    }

    public float id_3932() {
        int var2 = Cls_169.id_3284(-2066637994);
        var2 = System.identityHashCode(this) ^ var2;
        int var3 = var2 ^ -441965938;
        if ((var3 ^ var2) != -441965938) {
            int var10000 = (Integer.rotateLeft(1635367384 ^ var2, 15) + -769974173) * 1635367385;
        }

        if (this.id_0007() && this.id_1370() && mc.field_1690 != null) {
            boolean var1 = mc.field_1690.field_1907.method_1434();
            if (var1 != this.id_3894) {
                this.id_3894 = var1;
                this.id_3893
                    .Cls_652(
                        var1 ? 1.0 : 0.0,
                        var1 ? 7111963613253708065L ^ 7111963613253708241L : 3926694990475025930L ^ 3926694990475026100L,
                        var1 ? Cls_381.id_3933 : Cls_381.Cls_771
                    );
            }

            this.id_3893.id_1128();
            return (float)Math.max(0.0, Math.min(1.0, this.id_3893.id_1127()));
        } else {
            return 0.0F;
        }
    }

    public static AnimationModule id_3934() {
        int var0 = 383215030;
        var0 = Integer.rotateLeft(var0 * -2041980305, 27) ^ -1306038850;
        int var1 = var0 ^ -1413067697;
        if ((var1 ^ var0) != -1413067697) {
            int var10000 = (-1122948615 ^ var0) + -1966445530;
        }

        return id_2229;
    }

    private static CallSite xkpfqd8g55(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ xs6cb2eanse ^ var1.hashCode()) + var5 + o1zj0mi + var8 ^ xs6cb2eanse, 8) + o1zj0mi);
            }

            String[] var9 = kx02b5c9sgmreo(new String(var7));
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

    private boolean id_3892() {
        int var1 = -1177091562;
        var1 = Integer.rotateLeft(var1 * -48240839, 16) ^ -1631877081;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 13);
        int var2 = var1 ^ 1252156185;
        if ((var2 ^ var1) != 1252156185) {
            int var10000 = (-210411249 ^ var1) - -1761649487;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        return !this.id_3883.id_0525();
    }

    private boolean Cls_769() {
        try {
            int var1 = 42804655;
            var1 = Integer.rotateLeft(var1 * -1093478975, 8) ^ -1891158183;
            var1 = System.identityHashCode(this) ^ var1;
            int var2 = var1 ^ -356508257;
            if ((var2 ^ var1) != -356508257) {
                int var10000 = (-397592528 ^ var1) + -1329615532;
            }

            if ((334 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        return !this.id_3883.id_0525();
    }

    public boolean id_3935() {
        return this.id_3883.id_0525();
    }

    private static CallSite id_3936(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 489265646;
            var15 = Integer.rotateLeft(var15 * 379074761, 16) ^ 649293059;
            var15 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var15, 23);
            var15 = Integer.rotateRight((var2 != null ? System.identityHashCode(var2) : 0) ^ var15, 3);
            int var16 = var15 ^ 1606380981;
            if ((var16 ^ var15) != 1606380981) {
                int var10000 = (1117189211 ^ var15) + -1258451802;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateLeft(var4 ^ id_3179 ^ var1.hashCode() ^ var5 + id_3899 ^ var8 * 1529915061 ^ id_3179, 16) ^ id_3899);
            }

            String[] var9 = Cls_305(new String(var7));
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

    private static boolean id_3929() {
        int var0 = 1283466648;
        var0 = Integer.rotateLeft(var0 * -918630251, 13) ^ 708408038;
        int var1 = var0 ^ -1135921212;
        if ((var1 ^ var0) != -1135921212) {
            int var10000 = (-255126948 ^ var0) + -518322654;
        }

        return Cls_834.id_0021();
    }

    public long id_3937() {
        long var1 = 0L;
        int var5 = 0;
        int var3 = 74395263;
        var3 = Integer.rotateLeft(var3 * -1507098325, 21) ^ -1673851289;
        var3 = Integer.rotateRight(System.identityHashCode(this) ^ var3, 10);
        int var4 = Integer.reverse(Integer.reverse((var3 ^ 1021450485 ^ -583489317) + -583489317));

        while (true) {
            switch (var4 - -583489317 ^ -583489317 ^ var3) {
                case -2118043464:
                    int var58 = Integer.rotateLeft(605413197 ^ var3, 7) - 1661184398;
                    var58 = (int)(-1826366397356905649L ^ var3 ^ 2274461960281546911L);
                    var58 = (int)(-2016342455528882583L ^ var3 ^ -360202341293201960L);
                    var4 = (var3 ^ -1704779600 ^ -583489317) + -583489317;
                    var58 = (int)(-2413456423131578713L ^ var3 ^ -6834238801231474478L);
                    var4 = (var3 ^ 1021450485 ^ -583489317) + -583489317 ^ -539513822 ^ -539513822;
                    var5 -= 5;
                    break;
                case -1850065821:
                    int var55 = (Integer.rotateLeft(-1320766468 ^ var3, 9) - 2079156927) * -1320766467;
                    var55 = (int)(-2812584654743276922L ^ var3 ^ -6980071258567599042L);
                    var4 = (var3 ^ 1664523435 ^ -583489317) + -583489317 + -1729564130 - -1729564130;
                    var55 = (int)(7379501157201470226L ^ var3 ^ 9158141947192500483L);
                    var4 = (var3 ^ 1021450485 ^ -583489317) + -583489317;
                    var5 += 4;
                    break;
                case -1722741688:
                    return var1;
                case -1404756238:
                    int var52 = (Integer.rotateRight(-949895817 ^ var3, 11) - 691245220) * -949895817;
                    var52 = (int)(2094869189962709844L ^ var3 ^ 985006242966509557L);
                    var4 = (var3 ^ -266366345 ^ -583489317) + -583489317 ^ 716881000 ^ 716881000;
                    var52 = (int)(-2009853337726083975L ^ var3 ^ -2349831326534441498L);
                    var4 = Integer.reverse(Integer.reverse((var3 ^ 1021450485 ^ -583489317) + -583489317));
                    break;
                case -1384607355:
                    int var51 = (Integer.rotateRight(1015858487 ^ var3, 10) - 1500086500) * 1015858487;
                    var4 = (int)((var3 ^ 1021450485 ^ -583489317) + -583489317 ^ 4119854278496661675L ^ 4119854278496661675L);
                    break;
                case -714657201:
                    int var50 = Integer.rotateRight(-1027183670 ^ var3, 11) + -1704678223;

                    try {
                        var5 += 4;
                        if ((3939196284938865139L ^ var3 | 1L) == 0L) {
                            throw new UnsupportedOperationException();
                        }

                        var4 = (var3 ^ 1021450485 ^ -583489317) + -583489317;
                    } catch (UnsupportedOperationException var8) {
                        var4 = Integer.reverse(Integer.reverse((var3 ^ 1021450485 ^ -583489317) + -583489317));
                    }

                    var5 -= 4;
                    break;
                case -312429289:
                    int var45 = Integer.rotateLeft(1766799977 ^ var3, 16) + -990531086;
                    var45 = (int)(-6053519234949649585L ^ var3 ^ -3037533800201913814L);
                    var4 = (var3 ^ -1094031823 ^ -583489317) + -583489317;
                    var45 = (Integer.rotateLeft(-1813870855 ^ var3, 5) + -322177182) * -1813870855;
                    var45 = (int)(5859227938155981647L ^ var3 ^ -5982887956502212751L);
                    var45 = (int)(-5915347177384532651L ^ var3 ^ 1394512206804874753L);
                    var4 = Integer.reverse(Integer.reverse((var3 ^ 1021450485 ^ -583489317) + -583489317));
                    var5 += 5;
                    break;
                case 144767032:
                    int var42 = Integer.rotateLeft(740897184 ^ var3, 8) + 1566220699;
                    var4 = Integer.reverse(Integer.reverse((var3 ^ 1926795610 ^ -583489317) + -583489317));
                    var42 = (Integer.rotateLeft(-201710895 ^ var3, 17) + -1884825974) * -201710895;
                    var42 = (int)(3551243252090071887L ^ var3 ^ -1970180688515051712L);

                    try {
                        var5 += 3;
                        var4 = (int)((var3 ^ 1021450485 ^ -583489317) + -583489317 ^ -8505636814406657460L ^ -8505636814406657460L);
                    } catch (IllegalArgumentException var6) {
                        var4 = (var3 ^ 1021450485 ^ -583489317) + -583489317 ^ -482666750 ^ -482666750;
                    }

                    var5 += 3;
                    break;
                case 216449718:
                    int var38 = Integer.rotateRight(-1714848370 ^ var3, 6) - -1547447443;
                    var4 = (int)((var3 ^ -2071637663 ^ -583489317) + -583489317 ^ 9007936476474313763L ^ 9007936476474313763L);
                    var38 = (Integer.rotateRight(-1009420877 ^ var3, 11) + -1154031640) * -1009420877;
                    var38 = (int)(-7817916302769878768L ^ var3 ^ -6888625173729735981L);
                    var4 = Integer.reverse(Integer.reverse((var3 ^ -944458625 ^ -583489317) + -583489317));
                    var38 = (int)(-7789645804283454592L ^ var3 ^ -4493510960515479014L);
                    var4 = (var3 ^ 1021450485 ^ -583489317) + -583489317 ^ 1438084652 ^ 1438084652;
                    var5 += 2;
                    break;
                case 346609538:
                    int var35 = (Integer.rotateRight(1851481207 ^ var3, 16) - 1634587044) * 1851481207;
                    var4 = (var3 ^ 1021450485 ^ -583489317) + -583489317 + 984853824 - 984853824;
                    var35 = Integer.rotateLeft(-2091921655 ^ var3, 3) + -351817390;
                    var35 = (int)(4755063658207570767L ^ var3 ^ 4546527972290014763L);
                    break;
                case 406936870:
                    int var34 = (Integer.rotateRight(1650191518 ^ var3, 15) - -310426019) * 1650191519;
                    var1 = (long)(this.id_3891.id_0175() * id_3919(Integer.reverse(2115345002) ^ 345090174));
                    var4 = Integer.reverse(Integer.reverse((var3 ^ -1722741688 ^ -583489317) + -583489317));
                    break;
                case 681758543:
                    int var31 = (Integer.rotateLeft(1634326161 ^ var3, 15) + -802252086) * 1634326161;
                    var31 = (int)(-6639580544829691057L ^ var3 ^ 876094275983043175L);
                    Cls_834.id_0022();
                    var31 = (int)(-4635196827767194860L ^ var3 ^ 1109729825491178121L);
                    var4 = (int)((var3 ^ 406936870 ^ -583489317) + -583489317 ^ -5542288886586175471L ^ -5542288886586175471L);
                    var5--;
                    break;
                case 1021450485:
                    int var27 = Integer.rotateRight(1958444623 ^ var3, 17) - 655485644;
                    if (Cls_834.id_0021()) {
                        var4 = (var3 ^ -1463729702 ^ -583489317) + -583489317 ^ 128323882 ^ 128323882;
                        var27 = (Integer.rotateRight(-2137472330 ^ var3, 3) - -1763888315) * -2137472329;
                        var4 = (var3 ^ 406936870 ^ -583489317) + -583489317 + -756452071 - -756452071;
                    } else {
                        var27 = (int)(6135699619423021502L ^ var3 ^ 4172476036280944541L);
                        var4 = (var3 ^ 1117147006 ^ -583489317) + -583489317 ^ -429371015 ^ -429371015;
                        var27 = (int)(5732517396040611249L ^ var3 ^ 78509309499355850L);
                        var4 = (var3 ^ 681758543 ^ -583489317) + -583489317 ^ -1773199867 ^ -1773199867;
                        var5 += 5;
                    }
                    break;
                case 1057310196:
                    int var23 = (Integer.rotateRight(480350074 ^ var3, 6) + 2079194881) * 480350075;
                    var4 = (var3 ^ -2000988815 ^ -583489317) + -583489317 ^ 1056358687 ^ 1056358687;
                    var23 = (Integer.rotateLeft(-1877167920 ^ var3, 5) + 2010581099) * -1877167919;
                    var23 = (int)(8422654884064744093L ^ var3 ^ 8253708838362760215L);
                    var4 = (var3 ^ 306887864 ^ -583489317) + -583489317;
                    var23 = (int)(1477003071798098178L ^ var3 ^ 4728509045280048431L);
                    var4 = (int)((var3 ^ 1021450485 ^ -583489317) + -583489317 ^ 1162608983790296867L ^ 1162608983790296867L);
                    break;
                case 1689223847:
                    int var22 = (Integer.rotateRight(1119396634 ^ var3, 11) + 414801761) * 1119396635;

                    try {
                        var5 -= 4;
                        var4 = (var3 ^ 1021450485 ^ -583489317) + -583489317 ^ 1111101150 ^ 1111101150;
                    } catch (IllegalArgumentException var7) {
                        var4 = (var3 ^ 1021450485 ^ -583489317) + -583489317 ^ -1221607558 ^ -1221607558;
                    }

                    var5++;
                    break;
                default:
                    int var10000 = (Integer.rotateRight(-1154546277 ^ var3, 10) + -1357951744) * -1154546277;
                    var4 = (var3 ^ 1021450485 ^ -583489317) + -583489317 + -1956291952 - -1956291952;
            }
        }
    }
}
