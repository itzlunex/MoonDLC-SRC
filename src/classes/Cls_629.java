package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import net.minecraft.class_1297;
import net.minecraft.class_1937;
import net.minecraft.class_2382;
import net.minecraft.class_243;
import net.minecraft.class_3532;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;

public final class Cls_629 {
    public final Cls_137 id_7249;
    public final float id_7253;
    public final float id_9598;
    public final float Cls_358;
    public final float Cls_819;
    public final int id_3692;
    public final double id_6242;
    public double id_5695;
    public double id_4241;
    public double Cls_750;
    public double id_4410;
    public double id_1885;
    public double Cls_277;
    public double id_9599;
    public double id_9600;
    public double id_4770;
    public float id_7254;
    public int id_7252;
    private static final int id_9601 = -567982692;
    private static final int id_7320 = 141107145;
    private static final int nyr3nw3 = 1089961780;
    private static final int u1ezl15i1xayd = 760321318;

    public Cls_629(
        Cls_137 var1, double var2, double var4, double var6, double var8, double var10, double var12, float var14, float var15, float var16, float var17, int var18
    ) {
        this.id_7249 = var1;
        this.id_5695 = var2;
        this.id_4241 = var4;
        this.Cls_750 = var6;
        this.id_4410 = var2;
        this.id_1885 = var4;
        this.Cls_277 = var6;
        this.id_9599 = var8;
        this.id_9600 = var10;
        this.id_4770 = var12;
        this.id_7253 = var14;
        this.id_7254 = var15;
        this.id_9598 = var16;
        this.Cls_358 = var17;
        this.Cls_819 = (var17 / Float.intBitsToFloat(Integer.rotateLeft(-1742200568 ^ 1665153065, 11)) + 1.0F) % 1.0F;
        this.id_3692 = var18;
        this.id_6242 = var4;
    }



    private static double id_9602(double var0, double var2, double var4) {
        int var6 = 1323543;
        var6 = Integer.rotateLeft(var6 * 228246775, 22) ^ 1044038186;
        var6 = (int)Double.doubleToLongBits(var0) ^ var6;
        int var7 = var6 ^ -252549577;
        if ((var7 ^ var6) != -252549577) {
            int var10000 = (-253340640 ^ var6) + -2050483846;
        }

        return Math.max(var2, Math.min(var4, var0));
    }

    private static CallSite id_8569(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 1784610182;
            var15 = Integer.rotateLeft(var15 * 103758015, 5) ^ -1656223940;
            var15 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var15;
            var15 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var15, 7);
            int var16 = var15 ^ 1515935374;
            if ((var16 ^ var15) != 1515935374) {
                int var10000 = (805677832 ^ var15) + 834526686;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ id_9601 ^ var1.hashCode()) + var5 + id_7320 + var8 ^ id_9601, 19) + id_7320);
            }

            String[] var9 = id_9603(new String(var7));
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
        } catch (Throwable var17) {
            throw new BootstrapMethodError(var17);
        }
    }

    private static CallSite kgxuwpslxx(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ nyr3nw3 ^ var1.hashCode()) + var5 + u1ezl15i1xayd + var8 ^ nyr3nw3, 26) + u1ezl15i1xayd
                );
            }

            String[] var9 = dtcz4vyamlh9(new String(var7));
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

    private static int id_9604(int var0, int var1) {
        int var2 = id_0434.id_6730(-492920966);
        var2 = var0 ^ var2;
        int var3 = var2 ^ -518893877;
        if ((var3 ^ var2) != -518893877) {
            int var10000 = (Integer.rotateLeft(59560369 ^ var2, 3) + 1919615914) * 59560369;
            var10000 = (int)(-4522036735892985009L ^ var2 ^ 173532734113197997L);
        }

        return Math.min(var0, var1);
    }

    public float id_7250() {
        int var4 = 1893140230;
        var4 = Integer.rotateLeft(var4 * -231704967, 24) ^ -1953230459;
        int var5 = var4 ^ 341799871;
        if ((var5 ^ var4) != 341799871) {
            int var10000 = (1686664377 ^ var4) + 1520154537;
        }

        float var1 = Math.min(1.0F, (float)this.id_7252 / Math.min(Integer.reverse(949088338) ^ 1242532116, this.id_3692));
        float var2 = Math.min(1.0F, (float)(this.id_3692 - this.id_7252) / id_9604(1402471051 + -1402471033, this.id_3692));
        float var3 = Float.intBitsToFloat(Integer.reverse(-1533785211) ^ -1635441896)
            + Float.intBitsToFloat(Integer.rotateLeft(-332112333 ^ -1111146357, 5))
                * class_3532.method_15374(this.id_7252 * Float.intBitsToFloat(Integer.rotateLeft(48259426 ^ -2061014177, 3)) + this.Cls_358);
        return Math.max(0.0F, var1 * var2 * var3);
    }

    private static String[] id_9603(String var0) {
        int var5 = 2031148890;
        var5 = Integer.rotateLeft(var5 * 1454039479, 6) ^ -1736770788;
        var5 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var5, 25);
        int var6 = var5 ^ -1254912143;
        if ((var6 ^ var5) != -1254912143) {
            int var10000 = (-870100949 ^ var5) - -262535224;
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

    public boolean id_7240(
        class_1937 var1,
        class_1297 var2,
        double var3,
        double var5,
        double var7,
        double var9,
        double var11,
        double var13,
        double var15,
        double var17,
        double var19,
        boolean var21,
        double var22,
        double var24
    ) {
        this.id_4410 = this.id_5695;
        this.id_1885 = this.id_4241;
        this.Cls_277 = this.Cls_750;
        this.id_7252++;
        double var26 = var11 * 0.035;
        this.id_9599 = this.id_9599 + Math.sin(this.id_7252 * 0.11 + this.Cls_358) * var26;
        this.id_4770 = this.id_4770 + Math.cos(this.id_7252 * 0.09 + this.Cls_358 * 1.31) * var26;
        double var28 = this.id_6242 + Math.sin(this.id_7252 * 0.035 + this.Cls_358) * 1.25;
        this.id_9600 = this.id_9600 + (var28 - this.id_4241) * 0.014;
        this.id_9600 = this.id_9600 + Math.sin(this.id_7252 * 0.07 + this.Cls_358 * 0.67) * var26 * 0.22;
        this.id_9600 -= var15;
        this.id_9599 = id_9602(this.id_9599, -var13, var13);
        this.id_9600 = id_9602(this.id_9600, -var13, var13);
        this.id_4770 = id_9602(this.id_4770, -var13, var13);
        double var30 = this.id_5695 + this.id_9599;
        double var32 = this.id_4241 + this.id_9600;
        double var34 = this.Cls_750 + this.id_4770;
        if (var21) {
            class_3965 var36 = var1.method_17742(
                new class_3959(
                    new class_243(this.id_5695, this.id_4241, this.Cls_750), new class_243(var30, var32, var34), class_3960.field_17558, class_242.field_1348, var2
                )
            );
            if (var36.method_17783() == class_240.field_1332) {
                class_243 var37 = var36.method_17784();
                class_2382 var38 = var36.method_17780().method_62675();
                double var39 = var38.method_10263();
                double var41 = var38.method_10264();
                double var43 = var38.method_10260();
                double var45 = this.id_9599 * var39 + this.id_9600 * var41 + this.id_4770 * var43;
                if (var45 < 0.0) {
                    double var47 = this.id_9599 - var45 * var39;
                    double var49 = this.id_9600 - var45 * var41;
                    double var51 = this.id_4770 - var45 * var43;
                    this.id_5695 = var37.field_1352 + var39 * 0.012;
                    this.id_4241 = var37.field_1351 + var41 * 0.012;
                    this.Cls_750 = var37.field_1350 + var43 * 0.012;
                    this.id_9599 = var47 * var24 - var45 * var22 * var39;
                    this.id_9600 = var49 * var24 - var45 * var22 * var41;
                    this.id_4770 = var51 * var24 - var45 * var22 * var43;
                } else {
                    this.id_5695 = var30;
                    this.id_4241 = var32;
                    this.Cls_750 = var34;
                }
            } else {
                this.id_5695 = var30;
                this.id_4241 = var32;
                this.Cls_750 = var34;
            }
        } else {
            this.id_5695 = var30;
            this.id_4241 = var32;
            this.Cls_750 = var34;
        }

        this.id_9599 *= var17;
        this.id_9600 *= var17;
        this.id_4770 *= var17;
        this.id_7254 = (float)(this.id_7254 + this.id_9598 * var19 * 0.02500000037252903);
        double var53 = this.id_5695 - var3;
        double var54 = this.id_4241 - var5;
        double var40 = this.Cls_750 - var7;
        double var42 = var53 * var53 + var54 * var54 + var40 * var40;
        return this.id_7252 >= this.id_3692 || var42 > var9 || this.id_4241 < var1.method_31607() - 2.0;
    }

    private static String[] dtcz4vyamlh9(String var0) {
        return var0.split("\u0006\u0017", -1);
    }
}
