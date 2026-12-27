package us.m0vy.moondlc.m0vyguard;

import java.security.SecureRandom;
import net.minecraft.class_1309;
import net.minecraft.class_3532;

public class Cls_200 implements Cls_288 {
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

    public Cls_200() {
        this.id_3999();
        this.id_3985 = System.nanoTime();
    }

    @Override
    public void Cls_787(class_1309 var1) {
        this.id_1227 = false;
        this.id_3983 = 0.0F;
        this.id_3984 = 0.0F;
    }

    @Override
    public void id_0401() {
        if (!Cls_834.id_0025()) {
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

        throw null;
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
        return var0.id_4006(var1, var2);
    }

    private static double id_4007(double var0) {
        return Math.cos(var0);
    }

    private static float id_2533(Cls_200 var0, float var1, float var2) {
        return var0.id_4006(var1, var2);
    }

    private float id_4006(float var1, float var2) {
        return var1 + this.Cls_670.nextFloat() * (var2 - var1);
    }

    private static float id_2755(Cls_200 var0, float var1, float var2) {
        return var0.id_4006(var1, var2);
    }

    private static double id_4010(double var0) {
        return Math.sin(var0);
    }

    private static String[] id_2052(String var0) {
        return var0.split("\u0001\u0013", -1);
    }

    private float[] id_4004() {
        double var1 = Math.max(1.0E-10, this.Cls_670.nextDouble());
        double var3 = id_4012(this.Cls_670);
        double var5 = Math.sqrt(-2.0 * Math.log(var1));
        return new float[]{
            (float)(var5 * id_4007(6.283185307179586 * var3)),
            (float)(var5 * id_4010(6.283185307179586 * var3))
        };
    }

    private float id_3356(float var1, float var2) {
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
        float var4 = this.id_3986 ? 7.0F : 2.5F;
        this.id_0663 = this.id_0663 + (var3 - this.id_0663) * (1.0F - (float)id_4018(-var4 * var2));
        float var5 = this.id_0663;
        this.id_3989 = class_3532.method_15363(this.id_3989 + var2 * this.id_3994 * 0.233F, 0.0F, this.id_3995);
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
        this.id_3218 = this.id_4006(0.1F, 0.3F);
        this.id_3990 = this.id_4006(0.5F, 1.25F);
        this.id_3991 = this.id_4006(0.5F, 1.0F);
        this.Cls_738 = this.id_4006(3.0F, 3.25F);
        this.id_3992 = this.id_4006(0.5F, 1.2F);
        this.id_3993 = id_2533(this, 0.08F, 0.2F);
        this.id_3994 = this.id_4006(0.018F, 0.023F);
        this.id_3995 = id_4019(this, 0.15F, 0.35F);
        this.id_3996 = this.id_4006(2.0F, 2.5F);
        this.id_1175 = id_2755(this, 6.0F, 9.0F);
        this.id_2770 = this.id_4006(
            0.15F, 0.2F
        );
        this.id_3986 = false;
        this.id_3987 = 0.0F;
        this.id_3988 = id_4005(this, this.id_3991, this.Cls_738);
        this.id_0663 = this.id_3993;
        this.id_3989 = 0.0F;
    }

    private void id_4003(float var1) {
        float var2 = (float)Math.exp(-8.0 * var1);
        this.id_3979 *= var2;
        this.id_3980 *= var2;
        this.id_3981 *= var2;
        this.id_3982 *= var2;
    }

    private static double id_4018(double var0) {
        return Math.exp(var0);
    }

    private static void id_4014() {
        Cls_834.id_0022();
    }

    private static float id_4015(Cls_200 var0, float var1, float var2) {
        return var0.id_4006(var1, var2);
    }

    private static float id_4016(Cls_200 var0, float var1, float var2) {
        return var0.id_4006(var1, var2);
    }

    private static float id_4019(Cls_200 var0, float var1, float var2) {
        return var0.id_4006(var1, var2);
    }

    private static double id_4012(SecureRandom var0) {
        return var0.nextDouble();
    }

    private static void id_4002(Cls_200 var0) {
        var0.id_3999();
    }
}
