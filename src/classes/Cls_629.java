package us.m0vy.moondlc.m0vyguard;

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
        this.Cls_819 = (var17 / 6.2831855F + 1.0F) % 1.0F;
        this.id_3692 = var18;
        this.id_6242 = var4;
    }

    private static double id_9602(double var0, double var2, double var4) {
        return Math.max(var2, Math.min(var4, var0));
    }

    private static int id_9604(int var0, int var1) {
        return Math.min(var0, var1);
    }

    public float id_7250() {
        float var1 = Math.min(1.0F, (float)this.id_7252 / Math.min(8, this.id_3692));
        float var2 = Math.min(1.0F, (float)(this.id_3692 - this.id_7252) / id_9604(18, this.id_3692));
        float var3 = 0.84F
            + 0.16F
                * class_3532.method_15374(this.id_7252 * 0.18F + this.Cls_358);
        return Math.max(0.0F, var1 * var2 * var3);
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
