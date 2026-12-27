package us.m0vy.moondlc.m0vyguard;

import java.util.SplittableRandom;
import net.minecraft.class_1309;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_3532;

public final class Cls_010 implements Cls_288 {
    private final SplittableRandom id_0382 = new SplittableRandom();
    private final Cls_638 Cls_723 = new Cls_638(Cls_440.id_0383);
    private boolean id_0384;
    private float id_0385;
    private float id_0386;
    private float id_0387;
    private float id_0388;
    private float id_0389;
    private float id_0390;
    private float id_0391;
    private float id_0392;
    private int id_0393;
    private final Cls_770 Cls_484 = new Cls_770();

    @Override
    public void Cls_787(class_1309 var1) {
        id_0398(this);
    }

    public Cls_772 id_0399(Cls_772 var1, Cls_772 var2) {
        return this.Cls_484.id_0400(var1, var2);
    }

    @Override
    public void id_0401() {
        this.id_0384 = false;
        this.id_0385 = 0.0F;
        this.id_0386 = 0.0F;
        this.id_0387 = 0.0F;
        this.id_0388 = 0.0F;
        this.id_0389 = 0.0F;
        this.id_0390 = 0.0F;
        this.id_0391 = 0.0F;
        this.id_0392 = 0.0F;
        this.id_0393 = 0;
        id_0402(this.Cls_723);
        this.Cls_484.id_0403();
    }

    @Override
    public Cls_772 Cls_830(Cls_772 var1, Cls_772 var2, class_1309 var3, boolean var4, boolean var5) {
        if (var1 != null && var2 != null && var3 != null && mc.field_1724 != null) {
            boolean var6 = var4 || !var5;
            this.Cls_723.id_0404();
            double var7 = var3.method_23317() - mc.field_1724.method_23317();
            double var9 = var3.method_23321() - mc.field_1724.method_23321();
            double var11 = var7 * var7 + var9 * var9;
            float var13 = this.id_0405(var1, var2, var11, var6);
            var13 = id_0406.id_0407(var1.id_0036(), var13);
            float var14 = class_3532.method_15363(var2.id_0029(), -90.0F, 90.0F);
            float var15 = var13 - var1.id_0036();
            float var16 = var14 - var1.id_0029();
            float var17 = (float)Math.hypot(var15, var16);
            if (var6) {
                this.id_0392 = 0.0F;
                this.id_0393 = 0;
            } else if (var17 > 25.0F && this.id_0393 <= 0 && this.id_0382.nextDouble() < 0.18) {
                this.id_0392 = (float)(this.id_0382.nextDouble() * 2.5 - 1.25);
                this.id_0393 = this.id_0382.nextInt(4, 10);
            } else if (this.id_0393 > 0) {
                this.id_0393--;
                this.id_0392 *= 0.65F;
            } else {
                this.id_0392 = 0.0F;
            }

            float var18 = var6 ? 0.0F : this.id_0408(var17, var11, var4, var5);
            this.id_0409(var18);
            this.id_0410(var3, var13 + this.id_0392, var14, var18);
            float var19 = this.Cls_723.id_0411(var17, var6);
            float var20 = this.Cls_723.id_0412(Cls_325.id_0413) * 0.07F;
            float var21 = this.Cls_723.id_0412(Cls_325.id_0414) * 0.055F;
            float var22 = this.Cls_723.id_0415(Cls_325.id_0413, var6);
            float var23 = this.Cls_723.id_0415(Cls_325.id_0414, var6);
            float var24 = this.id_0416(this.id_0390 - var1.id_0036(), 20.0F, 54.0F, 42.0F, var19, var20, var22, var6, var5);
            float var25 = this.id_0416(this.id_0391 - var1.id_0029(), 14.0F, 42.0F, 28.0F, var19, var21, var23, var6, var5);
            if (!var6) {
                var25 += this.Cls_723.Cls_461(var24);
            }

            float var26 = var1.id_0036() + var24;
            float var27 = class_3532.method_15363(var1.id_0029() + var25, -90.0F, 90.0F);
            return new Cls_772(var26, var27);
        } else {
            return var1 != null ? var1 : var2;
        }
    }

    private float id_0408(float var1, double var2, boolean var4, boolean var5) {
        if (!(var2 < 0.1599999964237213) && (var4 || var5)) {
            float var6 = 1.0F - class_3532.method_15363(var1 / 14.0F, 0.0F, 1.0F);
            return var6 * var6 * (var4 ? 0.35F : 0.65F);
        } else {
            return 0.0F;
        }
    }

    @Override
    public float id_0417() {
        return 14.0F;
    }

    @Override
    public float id_0418() {
        return 22.0F;
    }

    private void id_0410(class_1309 var1, float var2, float var3, float var4) {
        if (!id_0419()) {
            Cls_834.id_0022();
        }

        if (var4 <= 1.0E-5F) {
            this.id_0390 = var2;
            this.id_0391 = var3;
        } else {
            float var5 = var2 + this.id_0386 * var4;
            float var6 = class_3532.method_15363(
                var3 + this.id_0387 * var4,
                -90.0F,
                90.0F
            );
            if (id_0421(this, var1, var5, var6)) {
                this.id_0390 = var5;
                this.id_0391 = var6;
            } else {
                this.id_0386 = this.id_0386 * 0.5F;
                this.id_0387 = this.id_0387 * 0.5F;
                var5 = var2 + this.id_0386 * var4;
                var6 = class_3532.method_15363(
                    var3 + this.id_0387 * var4, -90.0F, 90.0F
                );
                if (this.id_0423(var1, var5, var6)) {
                    this.id_0390 = var5;
                    this.id_0391 = var6;
                } else {
                    this.id_0386 = 0.0F;
                    this.id_0387 = 0.0F;
                    this.id_0388 = 0.0F;
                    this.id_0389 = 0.0F;
                    this.id_0390 = var2;
                    this.id_0391 = var3;
                }
            }
        }
    }

    private float id_0405(Cls_772 var1, Cls_772 var2, double var3, boolean var5) {
        if (var5) {
            this.id_0385 = var2.id_0036();
            this.id_0384 = true;
            return this.id_0385;
        } else if (var3 >= 0.1599999964237213) {
            this.id_0385 = var2.id_0036();
            this.id_0384 = true;
            return this.id_0385;
        } else {
            return this.id_0384 ? this.id_0385 : var1.id_0036();
        }
    }

    private float Cls_174() {
        return (float)(this.id_0382.nextDouble() * 2.0 - 1.0);
    }

    private float id_0416(float var1, float var2, float var3, float var4, float var5, float var6, float var7, boolean var8, boolean var9) {
        float var10 = Math.abs(var1);
        if (var10 <= 1.0E-5F) {
            return 0.0F;
        }

        float var11 = class_3532.method_15363(var10 / var4, 0.0F, 1.0F);
        float var12 = var11 * var11 * (3.0F - 2.0F * var11);
        float var13 = Math.min(var10, var2 + (var3 - var2) * var12);
        float var14;
        if (!var8 && var9) {
            float var15 = 0.78F + (float)this.id_0382.nextDouble() * 0.22000003F;
            var14 = class_3532.method_15363(var15 * var5 * var7 + var6, 0.65F, 1.08F);
        } else {
            var14 = class_3532.method_15363(var7 + var6 * 0.18F, 0.92F, 1.15F);
        }

        float var17;
        if (!var8 && var9) {
            var17 = Math.min(var10, Math.min(var3, var13 * var14));
        } else {
            float var16 = Math.max(var13 * var14, var10 * 0.93F);
            var17 = Math.min(var10, Math.min(var3, var16));
        }

        return Math.copySign(var17, var1);
    }

    private void id_0409(float var1) {
        if (var1 <= 1.0E-5F) {
            this.id_0386 *= 0.5F;
            this.id_0387 *= 0.5F;
            this.id_0388 = 0.0F;
            this.id_0389 = 0.0F;
        } else {
            float var2 = this.Cls_174() * (0.22F + var1 * 0.22F);
            float var3 = this.Cls_174() * (0.15F + var1 * 0.15F);
            this.id_0388 = class_3532.method_15363(this.id_0388 * 0.68F + var2, -0.65F, 0.65F);
            this.id_0389 = class_3532.method_15363(this.id_0389 * 0.68F + var3, -0.45F, 0.45F);
            this.id_0386 = class_3532.method_15363(this.id_0386 + this.id_0388, -4.1F, 4.1F);
            this.id_0387 = class_3532.method_15363(this.id_0387 + this.id_0389, -2.85F, 2.85F);
        }
    }

    private static void id_0402(Cls_638 var0) {
        var0.id_0426();
    }

    private static boolean id_0419() {
        return Cls_834.id_0021();
    }

    private static boolean id_0421(Cls_010 var0, class_1309 var1, float var2, float var3) {
        return var0.id_0423(var1, var2, var3);
    }

    private static String[] cqhj5nd8u(String var0) {
        return var0.split("\b\u0019", -1);
    }

    private static void id_0398(Cls_010 var0) {
        var0.id_0401();
    }

    private boolean id_0423(class_1309 var1, float var2, float var3) {
        class_238 var4 = var1.method_5829();
        double var5 = Math.min(0.0125, Math.max(0.0, var4.method_17939() * 0.25));
        double var7 = Math.min(0.0125, Math.max(0.0, var4.method_17940() * 0.25));
        double var9 = Math.min(0.0125, Math.max(0.0, var4.method_17941() * 0.25));
        class_238 var11 = new class_238(
            var4.field_1323 + var5, var4.field_1322 + var7, var4.field_1321 + var9, var4.field_1320 - var5, var4.field_1325 - var7, var4.field_1324 - var9
        );
        class_243 var12 = mc.field_1724.method_33571();
        if (var11.method_1006(var12)) {
            return true;
        }

        float var13 = var3 * 0.017453292F;
        float var14 = -var2 * 0.017453292F;
        float var15 = class_3532.method_15362(var13);
        class_243 var16 = new class_243(class_3532.method_15374(var14) * var15, -class_3532.method_15374(var13), class_3532.method_15362(var14) * var15);
        double var17 = var12.method_1022(var11.method_1005()) + Math.max(var11.method_17939(), Math.max(var11.method_17940(), var11.method_17941())) + 1.0;
        return var11.method_992(var12, var12.method_1019(var16.method_1021(var17))).isPresent();
    }
}
