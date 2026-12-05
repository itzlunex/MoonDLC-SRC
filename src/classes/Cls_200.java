package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.security.SecureRandom;
import net.minecraft.class_1309;
import net.minecraft.class_3532;

public class Cls_200 implements Cls_288 {
    private static final float id_2495 = 0.23F;
    private static final float id_3977 = 0.13F;
    private static final float id_1919 = 1.0E-4F;
    private static final float Cls_622 = -1.75F;
    private final SecureRandom Cls_670 = new SecureRandom();
    private final Cls_336 id_3978 = new Cls_336();
    private float id_3979;
    private float id_3980;
    private float id_3981;
    private float id_3982;
    private float id_3983;
    private float id_3984;
    private long id_3985;
    private boolean id_3986;
    private float id_3987;
    private float id_3988;
    private float id_0663;
    private float id_3989;
    private float id_3218;
    private float id_3990;
    private float id_3991;
    private float Cls_738;
    private float id_3992;
    private float id_3993;
    private float id_3994;
    private float id_3995;
    private float id_3996;
    private float id_1175;
    private float id_2770;
    private double id_3997;
    private double id_3998;
    private double id_2884;
    private boolean id_1227;
    private static final int id_0192 = 1833261559;
    private static final int Cls_142 = 2038332103;
    private static final int j5ym9cmix8 = -268102714;
    private static final int ese1n2r = -337715964;

    public Cls_200() {
        this.id_3999();
        this.id_3985 = System.nanoTime();
    }



    private static float id_4000(int var0) {
        int var1 = Cls_779.id_4001(1502747102);
        var1 = var0 ^ var1;
        int var2 = var1 ^ 1294788141;
        if ((var2 ^ var1) != 1294788141) {
            int var10000 = (Integer.rotateRight(348061683 ^ var1, 5) + -2021745240) * 348061683;
        }

        return Float.intBitsToFloat(var0);
    }

    @Override
    public void Cls_787(class_1309 var1) {
        int var2 = Cls_779.id_4001(1353824197);
        var2 = Integer.rotateRight(System.identityHashCode(this) ^ var2, 11);
        int var3 = var2 ^ 404952755;
        if ((var3 ^ var2) != 404952755) {
            int var10000 = (Integer.rotateRight(1217569142 ^ var2, 12) - -836817787) * 1217569143;
        }

        this.id_1227 = false;
        this.id_3983 = 0.0F;
        this.id_3984 = 0.0F;
    }

    @Override
    public void id_0401() {
        int var3 = 0;
        int var1 = 1173634463;
        var1 = Integer.rotateLeft(var1 * 1689752545, 28) ^ 1501517463;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 22);
        int var2 = (var1 ^ -36491593 ^ -1638309273) + -1638309273 ^ 473295667 ^ 473295667;

        while (true) {
            var3 = var2 - -1638309273 ^ -1638309273 ^ var1;
            if (var3 != 2022957507) {
                if (var3 == 266153099) {
                    int var59 = Integer.rotateLeft(-1362136020 ^ var1, 8) - 796700815;
                    this.id_3979 = 0.0F;
                    this.id_3980 = 0.0F;
                    this.id_3981 = 0.0F;
                    this.id_3982 = 0.0F;
                    this.id_3983 = 0.0F;
                    this.id_3984 = 0.0F;
                    this.id_1227 = false;
                    id_4002(this);
                    this.id_3985 = System.nanoTime();
                    return;
                }

                int var29 = (Integer.rotateLeft(2023417364 ^ var1, 18) - -1625326681) * 2023417365;
                if (var3 != 1617154731) {
                    switch (var3) {
                        case -1647280486:
                            var29 = (Integer.rotateLeft(503158709 ^ var1, 6) - -1508704730) * 503158709;
                            var29 = (int)(-2355600823144879281L ^ var1 ^ -8187399974100135089L);
                            var2 = (var1 ^ -1607421413 ^ -1638309273) + -1638309273 ^ -1307376023 ^ -1307376023;
                            var29 = (Integer.rotateLeft(1775987448 ^ var1, 16) + -705719485) * 1775987449;
                            var2 = (int)((var1 ^ -36491593 ^ -1638309273) + -1638309273 ^ -8567560306902953526L ^ -8567560306902953526L);
                            var29 = (Integer.rotateLeft(-1390767748 ^ var1, 8) - -90882753) * -1390767747;
                            var3 -= 3;
                            break;
                        case -1513684574:
                            var29 = Integer.rotateLeft(-543515415 ^ var1, 14) + 404135794;
                            var29 = (int)(2100985112951057231L ^ var1 ^ -7433047036515477631L);
                            throw null;
                        case -527769674:
                            var29 = (Integer.rotateRight(-505722274 ^ var1, 15) - 1575723165) * -505722273;

                            try {
                                var3--;
                                var2 = (int)((var1 ^ -36491593 ^ -1638309273) + -1638309273 ^ -4537590347540862149L ^ -4537590347540862149L);
                            } catch (UnsupportedOperationException var4) {
                                var2 = Integer.reverse(Integer.reverse((var1 ^ -36491593 ^ -1638309273) + -1638309273));
                            }
                            break;
                        case -36491593:
                            var29 = Integer.rotateRight(-610327921 ^ var1, 14) - -1667051892;
                            if (!Cls_834.id_0025()) {
                                var2 = (var1 ^ -901259166 ^ -1638309273) + -1638309273 + -1959957813 - -1959957813;
                                var29 = Integer.rotateRight(-669130866 ^ var1, 14) - 805024109;
                                var2 = (var1 ^ 266153099 ^ -1638309273) + -1638309273;
                            } else {
                                try {
                                    var3 -= 5;
                                    var2 = (var1 ^ -1513684574 ^ -1638309273) + -1638309273 + 767332551 - 767332551;
                                } catch (UnsupportedOperationException var7) {
                                    var2 = Integer.reverse(Integer.reverse((var1 ^ -1513684574 ^ -1638309273) + -1638309273));
                                }

                                var3 -= 4;
                            }
                            break;
                        case 75850757:
                            var29 = (Integer.rotateRight(766055743 ^ var1, 8) - -1948831268) * 766055743;
                            var2 = Integer.reverse(Integer.reverse((var1 ^ -1578609903 ^ -1638309273) + -1638309273));
                            var29 = (Integer.rotateLeft(1132763544 ^ var1, 11) + 829175971) * 1132763545;

                            try {
                                var3 += 4;
                                var2 = Integer.reverse(Integer.reverse((var1 ^ -36491593 ^ -1638309273) + -1638309273));
                            } catch (IllegalArgumentException var5) {
                                var2 = (var1 ^ -36491593 ^ -1638309273) + -1638309273 + 1620248744 - 1620248744;
                            }

                            var3 += 2;
                            break;
                        case 198426598:
                            var29 = (Integer.rotateLeft(808573681 ^ var1, 9) + -630775190) * 808573681;
                            var29 = (int)(-971804674391479473L ^ var1 ^ 1506598223814871255L);
                            var2 = (var1 ^ -36491593 ^ -1638309273) + -1638309273 + 1696186764 - 1696186764;
                            var29 = (Integer.rotateRight(1038669815 ^ var1, 10) - -2087729628) * 1038669815;
                            var3 -= 3;
                            break;
                        case 293410853:
                            var29 = (Integer.rotateLeft(-1432847184 ^ var1, 8) + -1395345269) * -1432847183;
                            var2 = Integer.reverse(Integer.reverse((var1 ^ -1821499563 ^ -1638309273) + -1638309273));
                            var29 = Integer.rotateRight(1597068454 ^ var1, 14) - -1957241003;

                            try {
                                var3 += 5;
                                var2 = Integer.reverse(Integer.reverse((var1 ^ -36491593 ^ -1638309273) + -1638309273));
                            } catch (ArithmeticException var6) {
                                var2 = Integer.reverse(Integer.reverse((var1 ^ -36491593 ^ -1638309273) + -1638309273));
                            }
                            break;
                        case 773437339:
                            var29 = (Integer.rotateLeft(-1401303847 ^ var1, 8) + -417501822) * -1401303847;
                            var29 = (int)(7983583496504666959L ^ var1 ^ 4087160810298241095L);
                            var29 = (int)(-8081849412053829570L ^ var1 ^ -216674047556406658L);
                            var2 = (var1 ^ -36491593 ^ -1638309273) + -1638309273 ^ 479039287 ^ 479039287;
                            break;
                        case 1129794504:
                            var29 = Integer.rotateLeft(-772231859 ^ var1, 13) - 1903860622;
                            var29 = (int)(1389927215236705103L ^ var1 ^ -319611425083782331L);
                            var2 = (var1 ^ -1205210039 ^ -1638309273) + -1638309273 + 1805006335 - 1805006335;
                            var29 = (Integer.rotateRight(252125918 ^ var1, 4) - -700786659) * 252125919;
                            var2 = (var1 ^ 498500859 ^ -1638309273) + -1638309273;
                            var29 = Integer.rotateRight(1728981767 ^ var1, 15) - 2132071700;
                            var2 = (var1 ^ -36491593 ^ -1638309273) + -1638309273 ^ -2116751720 ^ -2116751720;
                            var3 -= 2;
                            break;
                        case 1934708367:
                            var29 = Integer.rotateLeft(1349660552 ^ var1, 13) + -1036951373;
                            var29 = (int)(7481298595934494453L ^ var1 ^ 3435725520158679668L);
                            var2 = (var1 ^ 85063367 ^ -1638309273) + -1638309273;
                            var29 = (int)(-2230551254783112082L ^ var1 ^ 547053215984283591L);
                            var2 = (var1 ^ -36491593 ^ -1638309273) + -1638309273 + -673203213 - -673203213;
                            var3 -= 5;
                            break;
                        default:
                            var29 = (Integer.rotateLeft(-394791152 ^ var1, 16) + 719620651) * -394791151;
                            var2 = Integer.reverse(Integer.reverse((var1 ^ -36491593 ^ -1638309273) + -1638309273));
                    }
                } else {
                    var29 = Integer.rotateLeft(15506377 ^ var1, 3) + 553942162;
                    var29 = (int)(-4441052859784172721L ^ var1 ^ -7595176623100909203L);
                    var2 = (var1 ^ -36491593 ^ -1638309273) + -1638309273;
                }
            } else {
                int var10000 = Integer.rotateLeft(1643619809 ^ var1, 15) + -514148998;
                var10000 = (int)(-6681921431945286833L ^ var1 ^ -1528827925032801445L);
                var2 = (var1 ^ 1882625771 ^ -1638309273) + -1638309273 ^ 1086439817 ^ 1086439817;
                var10000 = (Integer.rotateRight(-679297477 ^ var1, 13) + 489859168) * -679297477;
                var2 = (var1 ^ -36491593 ^ -1638309273) + -1638309273 + -1167223969 - -1167223969;
            }
        }
    }

    @Override
    public Cls_772 Cls_830(Cls_772 var1, Cls_772 var2, class_1309 var3, boolean var4, boolean var5) {
        long var6 = System.nanoTime();
        float var8 = Math.max(1.0E-4F, Math.min(0.1F, (float)(var6 - this.id_3985) / 1.0E9F));
        this.id_3985 = var6;
        if (var3 == null) {
            this.id_4003(var8);
            return var1;
        }

        this.id_3496(var3, var8);
        float var9 = id_0406.id_1475(var1.id_0036(), var2.id_0036());
        float var10 = var2.id_0029() + -1.75F - var1.id_0029();
        float var11 = (float)Math.sqrt(var9 * var9 + var10 * var10);
        if (var11 < 0.1F) {
            this.id_4003(var8);
            return var1;
        }

        float var12 = var11 > 1.0E-4F ? var9 / var11 : 0.0F;
        float var13 = var11 > 1.0E-4F ? var10 / var11 : 0.0F;
        float var14 = Math.min(var11 / 10.0F, 1.0F);
        float var15 = var12 * 1000.0F * var14;
        float var16 = var13 * 1000.0F * var14 * 0.23F;
        float var17 = this.id_3356(var11, var8);
        float var18 = 0.13F * var17;
        if (var18 > 1.0E-4F) {
            float[] var19 = this.id_4004();
            float var20 = (float)Math.exp(-var8 / 0.04);
            this.id_3981 = this.id_3981 * var20 + var19[0] * var18 * Math.abs(var15) * (1.0F - var20);
            this.id_3982 = this.id_3982 * var20 + var19[1] * var18 * Math.abs(var16) * 2.0F * (1.0F - var20);
            var15 += this.id_3981;
            var16 += this.id_3982;
        }

        float var27 = class_3532.method_15363(1.0F - (float)Math.exp(-35.0 * var8), 0.05F, 0.95F);
        this.id_3979 = class_3532.method_16439(var27, this.id_3979, var15);
        this.id_3980 = class_3532.method_16439(var27 * 0.75F, this.id_3980, var16);
        float var28 = Math.max(Math.abs(var9) / var8 * 1.5F, 1.0F);
        float var21 = Math.max(Math.abs(var10) / var8 * 1.5F, 1.0F);
        this.id_3979 = class_3532.method_15363(this.id_3979, -var28, var28);
        this.id_3980 = class_3532.method_15363(this.id_3980, -var21, var21);
        float var22 = this.id_3979 * var8;
        float var23 = this.id_3980 * var8;
        float var24 = id_0406.id_2221();
        if (var24 > 1.0E-4F) {
            this.id_3983 += var22;
            this.id_3984 += var23;
            float var25 = Math.round(this.id_3983 / var24) * var24;
            float var26 = Math.round(this.id_3984 / var24) * var24;
            this.id_3983 = class_3532.method_15363(this.id_3983 - var25, -var24 * 2.0F, var24 * 2.0F);
            this.id_3984 = class_3532.method_15363(this.id_3984 - var26, -var24 * 2.0F, var24 * 2.0F);
            var22 = var25;
            var23 = var26;
        }

        float var29 = var1.id_0036() + var22;
        float var30 = class_3532.method_15363(var1.id_0029() + var23, -90.0F, 90.0F);
        return new Cls_772(var29, var30);
    }

    private void id_3496(class_1309 var1, float var2) {
        float var3 = mc.method_61966().method_60637(true);
        double var4 = class_3532.method_16436(var3, var1.field_6014, var1.method_23317());
        double var6 = class_3532.method_16436(var3, var1.field_6036, var1.method_23318()) + var1.method_17682() * 0.5;
        double var8 = class_3532.method_16436(var3, var1.field_5969, var1.method_23321());
        if (!this.id_1227) {
            this.id_3997 = var4;
            this.id_3998 = var6;
            this.id_2884 = var8;
            this.id_1227 = true;
        } else {
            double var10 = class_3532.method_15350(1.0 - Math.exp(-25.0 * var2), 0.05, 0.95);
            this.id_3997 = this.id_3997 + (var4 - this.id_3997) * var10;
            this.id_3998 = this.id_3998 + (var6 - this.id_3998) * var10;
            this.id_2884 = this.id_2884 + (var8 - this.id_2884) * var10;
        }
    }

    private static float id_4005(Cls_200 var0, float var1, float var2) {
        int var3 = 44208352;
        var3 = Integer.rotateLeft(var3 * -1972145637, 9) ^ 27058263;
        var3 = Float.floatToIntBits(var2) ^ var3;
        int var4 = var3 ^ 1003083476;
        if ((var4 ^ var3) != 1003083476) {
            int var10000 = (963331636 ^ var3) - 232751328;
        }

        return var0.id_4006(var1, var2);
    }

    private static double id_4007(double var0) {
        int var2 = -473376597;
        var2 = Integer.rotateLeft(var2 * 1734038215, 28) ^ -1098384241;
        int var3 = var2 ^ 1009985839;
        if ((var3 ^ var2) != 1009985839) {
            int var10000 = (-537136764 ^ var2) + 2052102734;
        }

        return Math.cos(var0);
    }

    private static float id_2533(Cls_200 var0, float var1, float var2) {
        int var3 = Cls_779.id_4001(-954532838);
        int var4 = var3 ^ -157996614;
        if ((var4 ^ var3) != -157996614) {
            Cls_779.id_4008(831509920, var3);
            int var10000 = (int)(-5784684495847654379L ^ var3 ^ -6538608565852245344L);
        }

        return var0.id_4006(var1, var2);
    }

    private float id_4006(float var1, float var2) {
        int var3 = 1362979541;
        var3 = Integer.rotateLeft(var3 * -370725577, 11) ^ -971922168;
        var3 = Integer.rotateRight(System.identityHashCode(this) ^ var3, 6);
        var3 = Integer.rotateLeft(Float.floatToIntBits(var2) ^ var3, 18);
        int var4 = var3 ^ -1712826338;
        if ((var4 ^ var3) != -1712826338) {
            int var10000 = (-925551925 ^ var3) + 591802692;
        }

        return var1 + this.Cls_670.nextFloat() * (var2 - var1);
    }

    private static CallSite pqref7c17vh(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ j5ym9cmix8 ^ var1.hashCode() ^ var5 + ese1n2r + var8 * 1193770591) + j5ym9cmix8) ^ ese1n2r
                );
            }

            String[] var9 = hrdbubap26pzjp(new String(var7));
            int var10 = Integer.parseInt(var9[2]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[3], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[0], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[0], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }

    private static String[] hrdbubap26pzjp(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static float id_4009(int var0) {
        int var1 = -758847282;
        var1 = Integer.rotateLeft(var1 * 866547221, 14) ^ -724509455;
        int var2 = var1 ^ -70618126;
        if ((var2 ^ var1) != -70618126) {
            int var10000 = (688823100 ^ var1) - -7337524;
        }

        return Float.intBitsToFloat(var0);
    }

    private static float id_2755(Cls_200 var0, float var1, float var2) {
        int var3 = -1153528322;
        var3 = Integer.rotateLeft(var3 * 2056205415, 10) ^ 1839986355;
        var3 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var3;
        int var4 = var3 ^ -1024588324;
        if ((var4 ^ var3) != -1024588324) {
            int var10000 = (2043709474 ^ var3) + 726922759;
        }

        return var0.id_4006(var1, var2);
    }

    private static double id_4010(double var0) {
        int var2 = Cls_779.id_4001(1329201288);
        var2 = Integer.rotateRight((int)Double.doubleToLongBits(var0) ^ var2, 7);
        int var3 = var2 ^ -268067839;
        if ((var3 ^ var2) != -268067839) {
            int var10000 = Integer.rotateLeft(-1086350199 ^ var2, 10) + 756126674;
            var10000 = (int)(9046942975800961871L ^ var2 ^ -7487090232043940149L);
        }

        return Math.sin(var0);
    }

    private static String[] id_2052(String var0) {
        int var1 = 338224556;
        var1 = Integer.rotateLeft(var1 * 580484445, 12) ^ 1582771048;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 982054843;
        if ((var2 ^ var1) != 982054843) {
            int var10000 = (782242327 ^ var1) - -1479808678;
        }

        return var0.split("\u0001\u0013", -1);
    }

    private static CallSite id_4011(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -1456167372;
            var15 = Integer.rotateLeft(var15 * -607415323, 6) ^ -1751845282;
            var15 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var15;
            var15 = Integer.rotateRight((var2 != null ? System.identityHashCode(var2) : 0) ^ var15, 12);
            int var16 = var15 ^ -742971361;
            if ((var16 ^ var15) != -742971361) {
                int var10000 = (2055441963 ^ var15) - 1341762091;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.reverse((var4 ^ id_0192 ^ var1.hashCode() ^ var5 + Cls_142 + var8 * 1267176167) + id_0192) ^ Cls_142);
            }

            String[] var9 = id_2052(new String(var7));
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

    private float[] id_4004() {
        int var7 = -31132583;
        var7 = Integer.rotateLeft(var7 * -39588267, 22) ^ 1053984570;
        var7 = System.identityHashCode(this) ^ var7;
        int var8 = var7 ^ 1454965225;
        if ((var8 ^ var7) != 1454965225) {
            int var10000 = (-1466042960 ^ var7) - -1453421185;
        }

        double var1 = Math.max(Double.longBitsToDouble(-1337894265163100439L ^ -3407636541298937006L), this.Cls_670.nextDouble());
        double var3 = id_4012(this.Cls_670);
        double var5 = Math.sqrt(Double.longBitsToDouble(-2644252148120395913L ^ 1967433870306991991L) * Math.log(var1));
        return new float[]{
            (float)(var5 * id_4007(Double.longBitsToDouble(-3030480913298255219L ^ -7644666504649785451L) * var3)),
            (float)(var5 * id_4010(id_4013(-6049949036443996819L ^ -1435695431600455563L) * var3))
        };
    }

    private float id_3356(float var1, float var2) {
        try {
            int var7 = 515250312;
            var7 = Integer.rotateLeft(var7 * 18541007, 4) ^ -1674164785;
            var7 = Integer.rotateLeft(System.identityHashCode(this) ^ var7, 9);
            var7 = Float.floatToIntBits(var1) ^ var7;
            int var8 = var7 ^ 1182058095;
            if ((var8 ^ var7) != 1182058095) {
                int var10000 = (1489166055 ^ var7) + 953600287;
            }

            if ((943 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var9) {
            throw null;
        }

        if (!Cls_834.id_0021()) {
            id_4014();
            throw null;
        }

        this.id_3987 += var2;
        if (this.id_3987 >= this.id_3988) {
            this.id_3986 = !this.id_3986;
            this.id_3988 = this.id_3986 ? id_4015(this, this.id_3218, this.id_3990) : id_4016(this, this.id_3991, this.Cls_738);
            this.id_3987 = 0.0F;
        }

        float var3 = this.id_3986 ? this.id_3992 : this.id_3993;
        float var4 = this.id_3986 ? id_4017(Integer.reverse(1322919055) ^ -1312531598) : Float.intBitsToFloat(-1964433943 ^ -892789271);
        this.id_0663 = this.id_0663 + (var3 - this.id_0663) * (1.0F - (float)id_4018(-var4 * var2));
        float var5 = this.id_0663;
        this.id_3989 = class_3532.method_15363(this.id_3989 + var2 * this.id_3994 * Float.intBitsToFloat(-909845363 + 1957280512), 0.0F, this.id_3995);
        var5 += this.id_3989;
        if (var1 < this.id_3996) {
            var5 *= this.id_2770;
        } else if (var1 < this.id_1175) {
            float var6 = (var1 - this.id_3996) / (this.id_1175 - this.id_3996);
            var5 *= class_3532.method_16439(var6, this.id_2770, 1.0F);
        }

        return var5;
    }

    private void id_3999() {
        int var1 = -1204271763;
        var1 = Integer.rotateLeft(var1 * 1502405789, 21) ^ 926527133;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 1171210771;
        if ((var2 ^ var1) != 1171210771) {
            int var10000 = (-34142338 ^ var1) + -1971310625;
        }

        this.id_3218 = this.id_4006(Float.intBitsToFloat(1785991565 ^ 1471733056), Float.intBitsToFloat(Integer.reverse(-1447017787) ^ -1646552561));
        this.id_3990 = this.id_4006(Float.intBitsToFloat(-1644451611 ^ -1560565531), Float.intBitsToFloat(Integer.reverse(265527537) ^ -1331311632));
        this.id_3991 = this.id_4006(Float.intBitsToFloat(-599803339 - -1656767947), 1.0F);
        this.Cls_738 = this.id_4006(Float.intBitsToFloat(112731009 + 965205119), Float.intBitsToFloat(Integer.reverse(1785402213) ^ -426191274));
        this.id_3992 = this.id_4006(id_4000(-1534613034 + -1703389654), Float.intBitsToFloat(764825838 - -302205100));
        this.id_3993 = id_2533(this, id_4009(Integer.reverse(1655413770) ^ 1838809676), Float.intBitsToFloat(-836796535 + 1882017092));
        this.id_3994 = this.id_4006(Float.intBitsToFloat(-1583559111 + -1695111549), Float.intBitsToFloat(Integer.reverse(-1454118602) ^ 1345036522));
        this.id_3995 = id_4019(this, Float.intBitsToFloat(-736436564 + 1778301678), Float.intBitsToFloat(Integer.rotateLeft(747824881 ^ 530699546, 20)));
        this.id_3996 = this.id_4006(2.0F, Float.intBitsToFloat(Integer.rotateLeft(-1520101173 ^ -1486612277, 5)));
        this.id_1175 = id_2755(this, Float.intBitsToFloat(Integer.rotateLeft(-1265009623 ^ -1264879063, 13)), Float.intBitsToFloat(-1556897583 ^ -500981551));
        this.id_2770 = this.id_4006(
            Float.intBitsToFloat(Integer.reverse(-1661145576) ^ 644785827), Float.intBitsToFloat(Integer.rotateLeft(-875703509 ^ 119420903, 12))
        );
        this.id_3986 = false;
        this.id_3987 = 0.0F;
        this.id_3988 = id_4005(this, this.id_3991, this.Cls_738);
        this.id_0663 = this.id_3993;
        this.id_3989 = 0.0F;
    }

    private void id_4003(float var1) {
        int var3 = 358000673;
        var3 = Integer.rotateLeft(var3 * -831082423, 18) ^ 428104340;
        var3 = Integer.rotateRight(Float.floatToIntBits(var1) ^ var3, 25);
        int var4 = var3 ^ 643835136;
        if ((var4 ^ var3) != 643835136) {
            int var10000 = (859213089 ^ var3) - 1059030591;
        }

        float var2 = (float)Math.exp(Double.longBitsToDouble(-5057217808654722486L ^ 8786847445882182218L) * var1);
        this.id_3979 *= var2;
        this.id_3980 *= var2;
        this.id_3981 *= var2;
        this.id_3982 *= var2;
    }

    private static double id_4018(double var0) {
        int var2 = -1268920939;
        var2 = Integer.rotateLeft(var2 * 1484290629, 16) ^ -1772786679;
        var2 = Integer.rotateRight((int)Double.doubleToLongBits(var0) ^ var2, 29);
        int var3 = var2 ^ -1959585584;
        if ((var3 ^ var2) != -1959585584) {
            int var10000 = (1064228165 ^ var2) + 11199717;
        }

        return Math.exp(var0);
    }

    private static void id_4014() {
        int var0 = 702974443;
        var0 = Integer.rotateLeft(var0 * -1425663671, 11) ^ -1114954682;
        int var1 = var0 ^ -1413534537;
        if ((var1 ^ var0) != -1413534537) {
            int var10000 = (-2108054180 ^ var0) - -1551018817;
        }

        Cls_834.id_0022();
    }

    private static float id_4015(Cls_200 var0, float var1, float var2) {
        int var3 = 1220774090;
        var3 = Integer.rotateLeft(var3 * -1461780707, 12) ^ 950105940;
        var3 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var3, 19);
        var3 = Float.floatToIntBits(var1) ^ var3;
        int var4 = var3 ^ -483045073;
        if ((var4 ^ var3) != -483045073) {
            int var10000 = (-1409885723 ^ var3) - 1699877172;
        }

        return var0.id_4006(var1, var2);
    }

    private static float id_4016(Cls_200 var0, float var1, float var2) {
        int var3 = 4300131;
        var3 = Integer.rotateLeft(var3 * -753116819, 27) ^ -1055075661;
        var3 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var3, 23);
        int var4 = var3 ^ 1549804683;
        if ((var4 ^ var3) != 1549804683) {
            int var10000 = (1545714152 ^ var3) + -375385518;
        }

        return var0.id_4006(var1, var2);
    }

    private static float id_4017(int var0) {
        int var1 = Cls_779.id_4001(203124165);
        int var2 = var1 ^ -1712619111;
        if ((var2 ^ var1) != -1712619111) {
            int var10000 = (Integer.rotateLeft(-1779372964 ^ var1, 5) - 747257439) * -1779372963;
        }

        return Float.intBitsToFloat(var0);
    }

    private static double id_4013(long var0) {
        int var2 = Cls_779.id_4001(1192766797);
        var2 = (int)var0 ^ var2;
        int var3 = var2 ^ -637296096;
        if ((var3 ^ var2) != -637296096) {
            int var10000 = Integer.rotateLeft(-1659138195 ^ var2, 6) - 179567982;
            var10000 = (int)(6893077332816620367L ^ var2 ^ -4625052668850007421L);
        }

        return Double.longBitsToDouble(var0);
    }

    private static float id_4019(Cls_200 var0, float var1, float var2) {
        int var3 = Cls_779.id_4001(-1265445192);
        var3 = Float.floatToIntBits(var1) ^ var3;
        int var4 = var3 ^ -1240729114;
        if ((var4 ^ var3) != -1240729114) {
            int var10000 = (Integer.rotateRight(43593566 ^ var3, 3) - 1424645021) * 43593567;
        }

        return var0.id_4006(var1, var2);
    }

    private static double id_4012(SecureRandom var0) {
        int var1 = 1045072848;
        var1 = Integer.rotateLeft(var1 * 445112599, 18) ^ 2095424667;
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 27);
        int var2 = var1 ^ -1937070779;
        if ((var2 ^ var1) != -1937070779) {
            int var10000 = (-1296028011 ^ var1) - 1570891719;
        }

        return var0.nextDouble();
    }

    private static void id_4002(Cls_200 var0) {
        int var1 = -1361731407;
        var1 = Integer.rotateLeft(var1 * 1005866891, 19) ^ -1198384624;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -731266865;
        if ((var2 ^ var1) != -731266865) {
            int var10000 = (2059165822 ^ var1) + -1692430792;
        }

        var0.id_3999();
    }
}
