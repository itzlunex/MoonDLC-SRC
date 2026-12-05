package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.NoSuchElementException;
import net.minecraft.class_1268;

public class Cls_004 implements Cls_412 {
    private int id_0008;
    private int id_0009 = 1951196012 ^ 1951195972;
    private int id_0010 = Integer.reverse(-2016317954) ^ 2142669762;
    private boolean id_0011;
    private long id_0012;
    private long id_0013 = 7619256917754360038L ^ 7619256917754360248L;
    private int id_0014;
    private float id_0015;
    private float id_0016;
    private static final int id_0017 = -1863330791;
    private static final int id_0018 = -627485778;
    private static final int h4gcb6tg2n = 1665237081;
    private static final int ki77v6x4ehqt4 = 1064066610;



    private static double id_0019(long var0) {
        int var2 = -5876954;
        var2 = Integer.rotateLeft(var2 * -21728655, 16) ^ -567774464;
        int var3 = var2 ^ 798881199;
        if ((var3 ^ var2) != 798881199) {
            int var10000 = (-801397111 ^ var2) - -33786899;
        }

        return Double.longBitsToDouble(var0);
    }

    public void id_0020() {
        try {
            int var1 = 1594970409;
            var1 = Integer.rotateLeft(var1 * -983595651, 14) ^ 1408848420;
            var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 20);
            int var2 = var1 ^ 610370328;
            if ((var2 ^ var1) != 610370328) {
                int var10000 = (2070991409 ^ var1) - 2051598774;
            }

            if ((325 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        this.id_0008 = 0;
        this.id_0011 = false;
        this.id_0014 = 0;
        this.id_0015 = 0.0F;
        this.id_0016 = 0.0F;
        this.id_0023();
    }

    public Cls_772 id_0024(Cls_772 var1) {
        try {
            int var8 = -1365671945;
            var8 = Integer.rotateLeft(var8 * 964484859, 18) ^ -1604062150;
            var8 = System.identityHashCode(this) ^ var8;
            var8 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var8, 11);
            int var9 = var8 ^ 1381103117;
            if ((var9 ^ var8) != 1381103117) {
                int var10000 = (-53966342 ^ var8) + 28530639;
            }

            if ((435 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var10) {
            throw null;
        }

        if (Cls_834.id_0025()) {
            throw null;
        }

        if (!this.id_0011) {
            return var1;
        }

        long var2 = System.currentTimeMillis() - this.id_0012;
        float var4 = Math.min(1.0F, (float)var2 / (float)this.id_0013);
        float var5 = (float)id_0026(var4 * id_0019(-382400334271322767L ^ -4992151026145408919L));
        float var6 = id_0027(var1) + this.id_0015 * var5;
        float var7 = Math.max(
            Float.intBitsToFloat(1932082586 + 1334493798), Math.min(Float.intBitsToFloat(id_0028(-661555356 ^ -591775900, 4)), var1.id_0029() + this.id_0016 * var5)
        );
        return new Cls_772(var6, var7);
    }

    public void id_0030(int var1) {
        try {
            int var2 = -1629394615;
            var2 = Integer.rotateLeft(var2 * 389915979, 19) ^ -1735539747;
            var2 = Integer.rotateLeft(System.identityHashCode(this) ^ var2, 5);
            var2 = var1 ^ var2;
            int var3 = var2 ^ -866705278;
            if ((var3 ^ var2) != -866705278) {
                int var10000 = (1387678155 ^ var2) + -543961177;
            }

            if ((342 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var4) {
            throw null;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        this.id_0009 = id_0031(-2057577127 ^ -2057577133, var1);
        if (this.id_0010 == (228484970 ^ 228484937) || this.id_0010 < (959174682 ^ 959174672)) {
            id_0032(this);
        }
    }

    public void id_0033() {
        try {
            int var1 = 286929125;
            var1 = Integer.rotateLeft(var1 * -126466025, 18) ^ -1797287435;
            int var2 = var1 ^ 1327413150;
            if ((var2 ^ var1) != 1327413150) {
                int var10000 = (1577355131 ^ var1) + -143239363;
            }

            if ((167 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        if (Cls_834.id_0025()) {
            throw null;
        }

        this.id_0008++;
    }

    public boolean id_0034() {
        int var1 = Cls_368.id_0035(1897843814);
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 1614973412;
        if ((var2 ^ var1) != 1614973412) {
            int var10000 = Integer.rotateRight(291259778 ^ var1, 5) + 512363001;
        }

        return this.id_0011;
    }

    public void Cls_263() {
        if (!this.id_0011 && this.id_0008 >= this.id_0010) {
            this.id_0011 = true;
            this.id_0012 = System.currentTimeMillis();
            this.id_0008 = 0;
            this.id_0014 = 0;
            this.id_0023();
            float var1 = Math.random() < 0.5 ? -1.0F : 1.0F;
            float var2 = Math.random() < 0.5 ? -1.0F : 1.0F;
            this.id_0015 = var1 * (2.2F + (float)(Math.random() * 2.3));
            this.id_0016 = var2 * (1.2F + (float)(Math.random() * 1.8));
        }

        if (this.id_0011) {
            long var3 = System.currentTimeMillis() - this.id_0012;
            if (mc.field_1724 != null && this.id_0014 == 0 && var3 >= 60L) {
                mc.field_1724.method_6104(class_1268.field_5808);
                this.id_0014++;
            }

            if (var3 >= this.id_0013) {
                this.id_0011 = false;
                this.id_0015 = 0.0F;
                this.id_0016 = 0.0F;
            }
        }
    }

    private static float id_0027(Cls_772 var0) {
        int var1 = -703881989;
        var1 = Integer.rotateLeft(var1 * 444714017, 13) ^ -1211757000;
        int var2 = var1 ^ 2036210408;
        if ((var2 ^ var1) != 2036210408) {
            int var10000 = (-1353349613 ^ var1) - -351893410;
        }

        return var0.id_0036();
    }

    private static double id_0037(long var0) {
        int var2 = 1854983205;
        var2 = Integer.rotateLeft(var2 * -1098367095, 20) ^ -1441189572;
        int var3 = var2 ^ 387614641;
        if ((var3 ^ var2) != 387614641) {
            int var10000 = (2039106452 ^ var2) - -605524636;
        }

        return Double.longBitsToDouble(var0);
    }

    private static void id_0038() {
        int var0 = -444850230;
        var0 = Integer.rotateLeft(var0 * 1665524555, 9) ^ -1768705699;
        int var1 = var0 ^ -444926583;
        if ((var1 ^ var0) != -444926583) {
            int var10000 = (453187 ^ var0) + -1984384485;
        }

        Cls_834.id_0022();
    }

    private static CallSite ys2argvw3w6(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ h4gcb6tg2n ^ var1.hashCode()) + var5 + ki77v6x4ehqt4 + var8 ^ h4gcb6tg2n, 5) + ki77v6x4ehqt4
                );
            }

            String[] var9 = ptohplye(new String(var7));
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

    private static CallSite id_0039(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -1418232322;
            var15 = Integer.rotateLeft(var15 * -1490028859, 8) ^ -1139698978;
            var15 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var15, 15);
            var15 = (var2 != null ? System.identityHashCode(var2) : 0) ^ var15;
            int var16 = var15 ^ 1654556702;
            if ((var16 ^ var15) != 1654556702) {
                int var10000 = (-907414048 ^ var15) - -1458493675;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateLeft(var4 ^ id_0017 ^ var1.hashCode() ^ var5 + id_0018 ^ var8 * -981921147 ^ id_0017, 24) ^ id_0018);
            }

            String[] var9 = id_0040(new String(var7));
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
        } catch (Throwable var17) {
            throw new BootstrapMethodError(var17);
        }
    }

    public void id_0041(long var1) {
        int var5 = 0;
        int var3 = 1472027015;
        var3 = Integer.rotateLeft(var3 * 1747816257, 21) ^ -240915750;
        var3 = System.identityHashCode(this) ^ var3;
        var3 = Integer.rotateLeft((int)var1 ^ var3, 26);
        int var4 = -838016282 * 855865895 + -218224468 ^ var3 ^ 1985704262 ^ 1985704262;

        while (true) {
            switch (((var4 ^ var3) - -218224468) * 1174164887) {
                case -1480708443:
                    int var44 = (Integer.rotateLeft(-119532335 ^ var3, 18) + 662709386) * -119532335;
                    var44 = (int)(4202626925733407567L ^ var3 ^ -8599479340004419212L);
                    var4 = -862693550 * 855865895 + -218224468 ^ var3 ^ 1368246381 ^ 1368246381;
                    var44 = Integer.rotateLeft(-682317119 ^ var3, 13) + 396250266;
                    var44 = (int)(1577954200486472527L ^ var3 ^ -826266383162964451L);

                    try {
                        var5 += 2;
                        if ((6409885704715190111L ^ var3 | 1L) == 0L) {
                            throw new NoSuchElementException();
                        }

                        var4 = -838016282 * 855865895 + -218224468 ^ var3;
                    } catch (NoSuchElementException var8) {
                        var4 = -838016282 * 855865895 + -218224468 ^ var3;
                    }

                    var5 += 5;
                    break;
                case -1264745421:
                    int var43 = (Integer.rotateLeft(-2113848940 ^ var3, 3) - -1031563225) * -2113848939;

                    try {
                        var4 = Integer.reverse(Integer.reverse(-838016282 * 855865895 + -218224468 ^ var3));
                    } catch (IllegalStateException var7) {
                        var4 = -838016282 * 855865895 + -218224468 ^ var3;
                    }

                    var5 += 3;
                    break;
                case -920931167:
                    int var41 = Integer.rotateRight(-390401694 ^ var3, 16) + 855693849;
                    var4 = 1806866783 * 855865895 + -218224468 ^ var3;
                    var41 = Integer.rotateRight(-1983648350 ^ var3, 4) + -1290312231;

                    try {
                        var5 += 5;
                        if ((5822368028863351051L ^ var3 | 1L) == 0L) {
                            throw new IllegalArgumentException();
                        }

                        var4 = (int)(-838016282 * 855865895 + -218224468 ^ var3 ^ -1137563977639982904L ^ -1137563977639982904L);
                    } catch (IllegalArgumentException var9) {
                        var4 = Integer.reverse(Integer.reverse(-838016282 * 855865895 + -218224468 ^ var3));
                    }

                    var5 -= 4;
                    break;
                case -838016282:
                    int var40 = (Integer.rotateLeft(-1571289672 ^ var3, 7) + -1392095101) * -1571289671;
                    if (Cls_834.id_0021()) {
                        try {
                            var5 += 4;
                            var4 = Integer.reverse(Integer.reverse(-157038813 * 855865895 + -218224468 ^ var3));
                        } catch (NoSuchElementException var14) {
                            var4 = Integer.reverse(Integer.reverse(-157038813 * 855865895 + -218224468 ^ var3));
                        }
                    } else {
                        try {
                            var5 += 4;
                            if ((-812997551377455203L ^ var3 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var4 = 2034179797 * 855865895 + -218224468 ^ var3 ^ -160021240 ^ -160021240;
                        } catch (ArithmeticException var13) {
                            var4 = (int)(2034179797 * 855865895 + -218224468 ^ var3 ^ -8112505281193846984L ^ -8112505281193846984L);
                        }

                        var5 += 3;
                    }
                    break;
                case -791152828:
                    int var39 = (Integer.rotateRight(-585511406 ^ var3, 14) + -897739927) * -585511405;

                    try {
                        var4 = (int)(-838016282 * 855865895 + -218224468 ^ var3 ^ -2434236948861717584L ^ -2434236948861717584L);
                    } catch (UnsupportedOperationException var12) {
                        var4 = -838016282 * 855865895 + -218224468 ^ var3 ^ -1787179572 ^ -1787179572;
                    }

                    var5 -= 3;
                    break;
                case -157038813:
                    int var38 = Integer.rotateRight(1389465095 ^ var3, 13) - 196989460;
                    this.id_0013 = Math.max(-3041349949501681238L ^ -3041349949501681202L, var1);
                    return;
                case 450678252:
                    int var37 = (Integer.rotateRight(-1712220845 ^ var3, 6) + -1465994168) * -1712220845;

                    try {
                        var5 += 4;
                        if ((-7044891340341798905L ^ var3 | 1L) == 0L) {
                            throw new IllegalStateException();
                        }

                        var4 = -838016282 * 855865895 + -218224468 ^ var3;
                    } catch (IllegalStateException var10) {
                        var4 = (int)(-838016282 * 855865895 + -218224468 ^ var3 ^ 2245506925391907686L ^ 2245506925391907686L);
                    }

                    var5 += 4;
                    break;
                case 498480398:
                    int var35 = Integer.rotateRight(-1202265150 ^ var3, 10) + 1457730489;
                    var4 = Integer.reverse(Integer.reverse(-524922584 * 855865895 + -218224468 ^ var3));
                    var35 = (Integer.rotateRight(-1433964330 ^ var3, 8) - -1429976795) * -1433964329;
                    var4 = -838016282 * 855865895 + -218224468 ^ var3;
                    var5 += 2;
                    break;
                case 639308971:
                    int var34 = (Integer.rotateRight(424664343 ^ var3, 6) - 352937220) * 424664343;
                    var4 = (-838016282 * 855865895 + -218224468 ^ var3) + 1593714135 - 1593714135;
                    var5--;
                    break;
                case 1029437582:
                    int var30 = (Integer.rotateLeft(486653905 ^ var3, 6) + -2020353654) * 486653905;
                    var30 = (int)(-2327496876442195121L ^ var3 ^ -2402526252742733129L);
                    var4 = (1977611425 * 855865895 + -218224468 ^ var3) + 110587430 - 110587430;
                    var30 = (Integer.rotateLeft(1195946737 ^ var3, 11) + -1507112342) * 1195946737;
                    var30 = (int)(-8792683659320300721L ^ var3 ^ -4258009299219339739L);

                    try {
                        var5 += 5;
                        var4 = -838016282 * 855865895 + -218224468 ^ var3 ^ -1141783114 ^ -1141783114;
                    } catch (NoSuchElementException var11) {
                        var4 = -838016282 * 855865895 + -218224468 ^ var3 ^ -1419409748 ^ -1419409748;
                    }

                    var5++;
                    break;
                case 1044416370:
                    int var29 = Integer.rotateLeft(-716542556 ^ var3, 13) - -664738281;

                    try {
                        var5++;
                        if ((4571312442365243257L ^ var3 | 1L) == 0L) {
                            throw new IllegalArgumentException();
                        }

                        var4 = (-838016282 * 855865895 + -218224468 ^ var3) + 749646680 - 749646680;
                    } catch (IllegalArgumentException var6) {
                        var4 = (int)(-838016282 * 855865895 + -218224468 ^ var3 ^ 7605324229716265164L ^ 7605324229716265164L);
                    }
                    break;
                case 1797714488:
                    int var25 = Integer.rotateRight(875097899 ^ var3, 9) + 1431475568;
                    var4 = Integer.reverse(Integer.reverse(-1682422095 * 855865895 + -218224468 ^ var3));
                    var25 = (Integer.rotateRight(-1478384906 ^ var3, 7) - 1487952645) * -1478384905;
                    var4 = (894769957 * 855865895 + -218224468 ^ var3) + -819993307 - -819993307;
                    var25 = (Integer.rotateLeft(1972000753 ^ var3, 17) + 1075725674) * 1972000753;
                    var25 = (int)(-5244167110836032689L ^ var3 ^ 1074252659587335072L);
                    var4 = Integer.reverse(Integer.reverse(-838016282 * 855865895 + -218224468 ^ var3));
                    var5--;
                    break;
                case 2034179797:
                    int var24 = Integer.rotateRight(650390126 ^ var3, 7) - -1239498099;
                    id_0038();
                    var4 = -157038813 * 855865895 + -218224468 ^ var3 ^ -825465570 ^ -825465570;
                    var5 -= 3;
                    break;
                default:
                    int var10000 = (Integer.rotateRight(-496084322 ^ var3, 15) - 1874499677) * -496084321;
                    var4 = (int)(-838016282 * 855865895 + -218224468 ^ var3 ^ -5163182368071281450L ^ -5163182368071281450L);
            }
        }
    }

    private void id_0023() {
        int var2 = 1774004088;
        var2 = Integer.rotateLeft(var2 * -322349189, 21) ^ -1829878917;
        var2 = System.identityHashCode(this) ^ var2;
        int var3 = var2 ^ -1631949896;
        if ((var3 ^ var2) != -1631949896) {
            int var10000 = (-150516544 ^ var2) - -1308796695;
        }

        int var1 = id_0042(2, this.id_0009 / 5);
        this.id_0010 = this.id_0009
            + (int)((id_0043() - id_0037(-8692741328542930559L ^ -5134897622920238719L)) * Double.longBitsToDouble(1261097218053567486L ^ 5872783236480955390L) * var1);
    }

    private static int id_0042(int var0, int var1) {
        int var2 = 795261118;
        var2 = Integer.rotateLeft(var2 * 2054603129, 12) ^ -1469969594;
        var2 = var0 ^ var2;
        int var3 = var2 ^ 1935570370;
        if ((var3 ^ var2) != 1935570370) {
            int var10000 = (1547226492 ^ var2) - 1453966593;
        }

        return Math.max(var0, var1);
    }

    private static double id_0026(double var0) {
        int var2 = Cls_368.id_0035(-155961969);
        var2 = (int)Double.doubleToLongBits(var0) ^ var2;
        int var3 = var2 ^ 1020091231;
        if ((var3 ^ var2) != 1020091231) {
            int var10000 = (Integer.rotateLeft(-898011440 ^ var2, 12) + -1995306389) * -898011439;
        }

        return Math.sin(var0);
    }

    private static int id_0028(int var0, int var1) {
        int var2 = Cls_368.id_0035(791863174);
        int var3 = var2 ^ 394675430;
        if ((var3 ^ var2) != 394675430) {
            int var10000 = Integer.rotateLeft(951360352 ^ var2, 10) + -499355685;
        }

        return Integer.rotateLeft(var0, var1);
    }

    private static void id_0032(Cls_004 var0) {
        int var1 = 381227171;
        var1 = Integer.rotateLeft(var1 * 1929512711, 11) ^ 1453621347;
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 9);
        int var2 = var1 ^ 979486835;
        if ((var2 ^ var1) != 979486835) {
            int var10000 = (752408784 ^ var1) + 1496775099;
        }

        var0.id_0023();
    }

    private static String[] id_0040(String var0) {
        int var5 = Cls_368.id_0035(-489806207);
        var5 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var5, 8);
        int var6 = var5 ^ 38437549;
        if ((var6 ^ var5) != 38437549) {
            int var10000 = Integer.rotateLeft(-528178132 ^ var5, 15) - 879591567;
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

    private static int id_0031(int var0, int var1) {
        int var2 = -1490530252;
        var2 = Integer.rotateLeft(var2 * 55253643, 20) ^ -866384406;
        var2 = var0 ^ var2;
        var2 = var1 ^ var2;
        int var3 = var2 ^ -698907059;
        if ((var3 ^ var2) != -698907059) {
            int var10000 = (1904203385 ^ var2) + -1473610512;
        }

        return Math.max(var0, var1);
    }

    private static String[] ptohplye(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static double id_0043() {
        int var0 = -209530943;
        var0 = Integer.rotateLeft(var0 * 1110168725, 21) ^ 813246327;
        int var1 = var0 ^ 1429995003;
        if ((var1 ^ var0) != 1429995003) {
            int var10000 = (-1497812422 ^ var0) + -1543265058;
        }

        return Math.random();
    }
}
