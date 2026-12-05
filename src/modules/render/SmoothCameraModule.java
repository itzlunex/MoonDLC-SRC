package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

@ModuleInfo(name = "Smooth Camera", category = ModuleCategory.Cls_213, desc = "Makes your camera movement smoother")
public class SmoothCameraModule extends ModuleBase {
    private final Cls_575 id_5253 = new Cls_575(this, "Mode");
    private final Cls_743 id_5254 = new Cls_743(this.id_5253, "Default");
    private final Cls_743 id_1094 = new Cls_743(this.id_5253, "Smooth");
    private final Cls_214 id_5255 = new Cls_214(this, "Enable ".concat("First POV")).id_0305(false);
    private final Cls_214 id_5256 = new Cls_214(this, "Reset On Per".concat("spective")).id_0305(true);
    private final Cls_366 id_5257 = new Cls_366(this, "Horizontal Factor", this::id_2344)
        .id_0154(0.0F)
        .id_0155(1.0F)
        .id_0156(Float.intBitsToFloat(Integer.reverse(-1960666307) ^ -2131061797))
        .id_0157(Float.intBitsToFloat(-1666562088 + -1564729714));
    private final Cls_366 id_5258 = new Cls_366(this, "Vertic".concat("al Factor"), this::id_4305)
        .id_0154(0.0F)
        .id_0155(1.0F)
        .id_0156(Float.intBitsToFloat(Integer.rotateLeft(-975776948 ^ -734177710, 25)))
        .id_0157(Float.intBitsToFloat(Integer.reverse(-1934423636) ^ 184473930));
    private final Cls_366 id_5259 = new Cls_366(this, "Smooth Horizontal Speed", this::id_4298)
        .id_0154(Float.intBitsToFloat(-2135621060 - 1122514287))
        .id_0155(Float.intBitsToFloat(231455935 - -861160257))
        .id_0156(Float.intBitsToFloat(Integer.reverse(488498185) ^ -1377078155))
        .id_0157(Float.intBitsToFloat(1360537791 - 285957106));
    private final Cls_366 id_5260 = new Cls_366(this, "Smooth Vert".concat("ical Speed"), this::id_5261)
        .id_0154(Float.intBitsToFloat(1693187467 - 656355518))
        .id_0155(Float.intBitsToFloat(Integer.reverse(173670743) ^ -1415554480))
        .id_0156(Float.intBitsToFloat(1957763187 + -920931238))
        .id_0157(Float.intBitsToFloat(1935296260 ^ 1290368055));
    private double id_5262;
    private double id_5263;
    private double id_5264;
    private double id_1624;
    private boolean id_5265 = false;
    private long id_1964 = 0L;
    private boolean id_5266;
    private boolean id_0749;
    private static final double id_5267 = 0.05;
    private static SmoothCameraModule id_5268;
    private static final int id_5269 = 1815392170;
    private static final int id_2542 = 618599858;
    private static final int id_5270 = -1384434781;
    private static final int id_5271 = 79533455;
    private static final int ftc2lrk8369a = -1423972200;
    private static final int xtyfxhq = 1673599639;

    public SmoothCameraModule() {
        id_5268 = this;
    }



    @Override
    public void nc() {
        int var1 = 878478553;
        var1 = Integer.rotateLeft(var1 * 1110113967, 28) ^ 2116386165;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 11);
        int var2 = var1 ^ 1816220995;
        if ((var2 ^ var1) != 1816220995) {
            int var10000 = (1478349210 ^ var1) - 1453289188;
        }

        this.id_3885();
        this.id_5266 = false;
    }

    public static SmoothCameraModule id_5272() {
        int var0 = -1500295115;
        var0 = Integer.rotateLeft(var0 * -1018882771, 13) ^ 1147650718;
        int var1 = var0 ^ 17031611;
        if ((var1 ^ var0) != 17031611) {
            int var10000 = (-1483689586 ^ var0) - 1834340573;
        }

        return id_5268;
    }

    private static CallSite zaprbqku5p(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateLeft(var4 ^ ftc2lrk8369a ^ var1.hashCode() ^ var5 + xtyfxhq ^ var8 * -168549159 ^ ftc2lrk8369a, 27) ^ xtyfxhq
                );
            }

            String[] var9 = uaefxn8l(new String(var7));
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

    private static CallSite id_5273(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -1151479080;
            var15 = Integer.rotateLeft(var15 * -1477724051, 25) ^ 1088070283;
            var15 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var15, 23);
            var15 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var15;
            int var16 = var15 ^ 2100819841;
            if ((var16 ^ var15) != 2100819841) {
                int var10000 = (-966122151 ^ var15) + 1458392938;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.reverse((var4 ^ id_5270 ^ var1.hashCode() ^ var5 + id_5271 + var8 * 1115016435) + id_5270) ^ id_5271);
            }

            String[] var9 = id_5274(new String(var7));
            int var10 = Integer.parseInt(var9[1]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[0], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[4], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[4], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var17) {
            throw new BootstrapMethodError(var17);
        }
    }

    private boolean id_2344() {
        try {
            int var1 = -21030955;
            var1 = Integer.rotateLeft(var1 * 223571655, 16) ^ -1944858746;
            int var2 = var1 ^ 56210813;
            if ((var2 ^ var1) != 56210813) {
                int var10000 = (-35216728 ^ var1) + -1636982724;
            }

            if ((436 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        return !this.id_5254.id_0328();
    }

    public void Cls_740(double var1, double var3, double var5, boolean var7) {
        if (!this.id_0007()) {
            this.id_5275(var1, var3, var5);
            this.id_0749 = var7;
            this.id_5266 = true;
        } else if (this.id_5256.id_0179() && this.id_5266 && this.id_0749 != var7) {
            this.id_5275(var1, var3, var5);
            this.id_0749 = var7;
        } else {
            this.id_0749 = var7;
            this.id_5266 = true;
            if (!this.id_5255.id_0179() && !var7) {
                this.id_5275(var1, var3, var5);
            } else if (!this.id_5265) {
                this.id_5275(var1, var3, var5);
            } else {
                if (this.id_1094.id_0328()) {
                    this.id_1491(var1, var3, var5);
                } else {
                    this.id_0211(var1, var3, var5);
                }
            }
        }
    }

    private boolean id_5261() {
        int var1 = 1386925254;
        var1 = Integer.rotateLeft(var1 * -1697465555, 9) ^ 1033227090;
        int var2 = var1 ^ 1634326909;
        if ((var2 ^ var1) != 1634326909) {
            int var10000 = (868423099 ^ var1) - -864226433;
        }

        return !this.id_1094.id_0328();
    }

    public double id_5276() {
        int var1 = Cls_237.id_4867(-1812503532);
        int var2 = var1 ^ 1039574817;
        if ((var2 ^ var1) != 1039574817) {
            int var10000 = (Integer.rotateLeft(-1375616203 ^ var1, 8) - 378815142) * -1375616203;
            var10000 = (int)(7832724058722855759L ^ var1 ^ 2837411913702929591L);
        }

        return this.id_5263;
    }

    public double id_5277() {
        int var1 = 103168934;
        var1 = Integer.rotateLeft(var1 * -714128191, 8) ^ -1630658746;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 21);
        int var2 = var1 ^ 188824733;
        if ((var2 ^ var1) != 188824733) {
            int var10000 = (224855867 ^ var1) - -1979304116;
        }

        return this.id_5262;
    }

    public double id_5278() {
        int var1 = 1890326111;
        var1 = Integer.rotateLeft(var1 * 994540307, 22) ^ -220126713;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 7);
        int var2 = var1 ^ 198097103;
        if ((var2 ^ var1) != 198097103) {
            int var10000 = (2070064784 ^ var1) - -1048841105;
        }

        return this.id_5264;
    }

    private void id_5275(double var1, double var3, double var5) {
        try {
            int var7 = 131384925;
            var7 = Integer.rotateLeft(var7 * -845727511, 15) ^ 80339307;
            var7 = Integer.rotateRight(System.identityHashCode(this) ^ var7, 11);
            var7 = (int)Double.doubleToLongBits(var3) ^ var7;
            int var8 = var7 ^ -2004926103;
            if ((var8 ^ var7) != -2004926103) {
                int var10000 = (-1884584140 ^ var7) - 1307361921;
            }

            if ((282 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var9) {
            throw null;
        }

        this.id_5262 = var1;
        this.id_5263 = var3;
        this.id_5264 = var5;
        this.id_1624 = 0.0;
        this.id_5265 = true;
        this.id_1964 = System.nanoTime();
    }

    private static String id_5279(String var0, int var1, int var2, int var3) {
        int var6 = Cls_237.id_4867(-61675280);
        var6 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var6;
        var6 = var2 ^ var6;
        int var7 = var6 ^ 2013621658;
        if ((var7 ^ var6) != 2013621658) {
            int var10000 = Integer.rotateRight(-2074638998 ^ var6, 3) + 183944977;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ (Integer.reverse((var1 ^ var3 ^ -382493101) + var2 ^ var5 * -1794690149) ^ id_5269) + id_2542);
        }

        return new String(var4);
    }

    private void id_0211(double var1, double var3, double var5) {
        float var7 = this.id_5257.id_0175();
        float var8 = this.id_5258.id_0175();
        this.id_5262 = this.id_5262 * var7 + var1 * (1.0 - var7);
        this.id_5263 = this.id_5263 * var8 + var3 * (1.0 - var8);
        this.id_5264 = this.id_5264 * var7 + var5 * (1.0 - var7);
    }

    private static void id_5280() {
        int var0 = Cls_237.id_4867(-1803951385);
        int var1 = var0 ^ 1751569381;
        if ((var1 ^ var0) != 1751569381) {
            int var10000 = Integer.rotateRight(-65064702 ^ var0, 18) + -1943761287;
        }

        Cls_834.id_0022();
    }

    private void id_1491(double var1, double var3, double var5) {
        double var7 = this.id_5281();
        double var9 = Math.max(0.0, this.id_5259.id_0175()) * var7;
        double var11 = Math.max(0.0, this.id_5260.id_0175()) * var7;
        double var13 = var1 - this.id_5262;
        double var15 = var5 - this.id_5264;
        double var17 = Math.sqrt(var13 * var13 + var15 * var15);
        if (!(var17 <= var9) && !(var17 < 1.0E-5)) {
            double var19 = var9 / var17;
            this.id_5262 += var13 * var19;
            this.id_5264 += var15 * var19;
        } else {
            this.id_5262 = var1;
            this.id_5264 = var5;
        }

        this.id_5282(var3, var11, var7);
    }

    private static String[] uaefxn8l(String var0) {
        return var0.split("\u0002\u0018", -1);
    }

    private void id_5282(double var1, double var3, double var5) {
        if (!(var5 <= 0.0)) {
            double var7 = var1 - this.id_5263;
            if (Math.abs(var7) > 6.0) {
                this.id_5263 = this.id_5283(this.id_5263, var1, var3 * 4.0);
                this.id_1624 = 0.0;
            } else {
                double var9 = Math.max(0.1, this.id_5260.id_0175());
                double var11 = Math.max(0.06, 0.42 / var9);
                double var13 = 2.0 / var11;
                double var15 = var13 * var5;
                double var17 = 1.0 / (1.0 + var15 + 0.48 * var15 * var15 + 0.235 * var15 * var15 * var15);
                double var19 = this.id_5263 - var1;
                double var21 = (this.id_1624 + var13 * var19) * var5;
                this.id_1624 = (this.id_1624 - var13 * var21) * var17;
                double var23 = var1 + (var19 + var21) * var17;
                if (var1 - this.id_5263 > 0.0 == var23 > var1) {
                    var23 = var1;
                    this.id_1624 = 0.0;
                }

                this.id_5263 = var23;
            }
        }
    }

    private double id_5283(double var1, double var3, double var5) {
        int var9 = Cls_237.id_4867(-1911420497);
        var9 = Integer.rotateLeft((int)Double.doubleToLongBits(var3) ^ var9, 3);
        int var10 = var9 ^ -1227376990;
        if ((var10 ^ var9) != -1227376990) {
            int var10000 = Integer.rotateLeft(952483597 ^ var9, 10) - -464535090;
            var10000 = (int)(-398831143474631857L ^ var9 ^ -2373252855164806849L);
        }

        if (!Cls_834.id_0021()) {
            id_5280();
            throw null;
        } else {
            double var7 = var3 - var1;
            return Math.abs(var7) <= var5 ? var3 : var1 + Math.signum(var7) * var5;
        }
    }

    private double id_5281() {
        int var5 = 1329774088;
        var5 = Integer.rotateLeft(var5 * 242592331, 24) ^ 1411158469;
        var5 = System.identityHashCode(this) ^ var5;
        int var6 = var5 ^ -1092594476;
        if ((var6 ^ var5) != -1092594476) {
            int var10000 = (-240981284 ^ var5) + 682253719;
        }

        long var1 = System.nanoTime();
        if (this.id_1964 == 0L) {
            this.id_1964 = var1;
            return 0.0;
        } else {
            double var3 = (var1 - this.id_1964) / Double.longBitsToDouble(-2303429572950226410L ^ -6789917075655882218L);
            this.id_1964 = var1;
            return var3 <= 0.0 ? 0.0 : Math.min(var3, Double.longBitsToDouble(7870237800402742530L ^ 5949582819654300824L));
        }
    }

    private static String[] id_5274(String var0) {
        int var5 = -620029546;
        var5 = Integer.rotateLeft(var5 * -518460981, 14) ^ 491152555;
        var5 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var5;
        int var6 = var5 ^ -893962865;
        if ((var6 ^ var5) != -893962865) {
            int var10000 = (297544729 ^ var5) - 720084650;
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

    private void id_3885() {
        try {
            int var1 = -5677379;
            var1 = Integer.rotateLeft(var1 * -733345457, 16) ^ -1868232317;
            var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 3);
            int var2 = var1 ^ -493261055;
            if ((var2 ^ var1) != -493261055) {
                int var10000 = (489697724 ^ var1) - 727705340;
            }

            if ((488 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        this.id_5262 = 0.0;
        this.id_5263 = 0.0;
        this.id_5264 = 0.0;
        this.id_1624 = 0.0;
        this.id_5265 = false;
        this.id_1964 = 0L;
    }

    private boolean id_4298() {
        int var1 = -1734362863;
        var1 = Integer.rotateLeft(var1 * -673546611, 13) ^ -674295788;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 7);
        int var2 = var1 ^ 1511950206;
        if ((var2 ^ var1) != 1511950206) {
            int var10000 = (-1031717265 ^ var1) - 789388698;
        }

        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return !this.id_1094.id_0328();
        }
    }

    private boolean id_4305() {
        try {
            int var1 = 1331019653;
            var1 = Integer.rotateLeft(var1 * 2138514765, 23) ^ -1462558398;
            int var2 = var1 ^ -574132536;
            if ((var2 ^ var1) != -574132536) {
                int var10000 = (-1835871923 ^ var1) + 829941727;
            }

            if ((149 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        return !this.id_5254.id_0328();
    }
}
