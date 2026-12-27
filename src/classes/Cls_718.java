package us.m0vy.moondlc.m0vyguard;

import net.minecraft.class_1309;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_3532;

public final class Cls_718 implements Cls_288 {
    private final Cls_209 id_10613 = Cls_209.id_4223();
    private final float[] Cls_398 = new float[22];
    private final float[] id_2030 = new float[24];
    private final float[] id_10372 = new float[2];
    private float id_9417;
    private float id_2158;
    private float id_8483;
    private float id_4702;
    private float id_1992;
    private float id_10614;
    private boolean id_0342;

    @Override
    public void Cls_787(class_1309 var1) {
        id_10615(this);
    }

    @Override
    public void id_0401() {
        this.id_9417 = 0.0F;
        this.id_2158 = 0.0F;
        this.id_8483 = 0.0F;
        this.id_4702 = 0.0F;
        this.id_1992 = 0.0F;
        this.id_10614 = 0.0F;
        this.id_0342 = false;
    }

    @Override
    public Cls_772 Cls_830(Cls_772 var1, Cls_772 var2, class_1309 var3, boolean var4, boolean var5) {
        if (var1 != null && var2 != null && var3 != null && mc.field_1724 != null) {
            Cls_772 var6 = id_0406.id_3326(var3.method_5829().method_1005());
            Cls_772 var7 = var4 ? this.id_10616(var3, var6) : var6;
            this.id_3768(var6);
            float var8 = id_0406.id_1475(var1.id_0036(), var7.id_0036());
            float var9 = var7.id_0029() - var1.id_0029();
            float var10 = id_10617(var8, var4 ? 86.0F : 42.0F, 0.72F, var4 ? this.id_1992 * 0.6F : 0.0F);
            float var11 = id_10617(var9, var4 ? 58.0F : 28.0F, 0.68F, var4 ? this.id_10614 * 0.6F : 0.0F);
            id_4241.id_1822(this.Cls_398, mc.field_1724, var3, var1, var6, this.id_9417, this.id_2158, this.id_10613.id_0926(), var4);
            float var12 = var10;
            float var13 = var11;
            if (this.id_10613.id_4233(this.Cls_398, this.id_2030, this.id_10372)) {
                float var14 = Cls_450(this.id_10372[0] * 90.0F, var8, 90.0F);
                float var15 = Cls_450(this.id_10372[1] * 45.0F, var9, 60.0F);
                float var16 = this.id_10613.id_2612();
                float var17 = var4 ? (var5 ? 0.68F : 0.25F) : 0.92F;
                float var18 = Math.min(var17, var16);
                var12 = class_3532.method_16439(var18, var10, var14);
                var13 = class_3532.method_16439(var18, var11, var15);
            }

            if (var5 && !var4) {
                float var21 = class_3532.method_15363(3.5F + Math.abs(this.id_1992) * 1.1F, 3.5F, 18.0F);
                float var22 = class_3532.method_15363(2.5F + Math.abs(this.id_10614), 2.5F, 12.0F);
                var12 = class_3532.method_15363(var12, -var21, var21);
                var13 = class_3532.method_15363(var13, -var22, var22);
            }

            var12 = id_10618(var12, var8);
            var13 = id_10618(var13, var9);
            this.id_9417 = var12;
            this.id_2158 = var13;
            return new Cls_772(var1.id_0036() + var12, class_3532.method_15363(var1.id_0029() + var13, -90.0F, 90.0F));
        } else {
            return var1 != null ? var1 : var2;
        }
    }

    private static int Cls_771(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    @Override
    public float id_0417() {
        return id_10621(
            id_10622(this.id_10613) * 0.55F,
            Float.intBitsToFloat(id_9633(-1701007102) ^ 866649),
            12.0F
        );
    }

    private void id_3768(Cls_772 var1) {
        if (!this.id_0342) {
            this.id_8483 = var1.id_0036();
            this.id_4702 = var1.id_0029();
            this.id_1992 = 0.0F;
            this.id_10614 = 0.0F;
            this.id_0342 = true;
        } else {
            float var2 = id_0406.id_1475(this.id_8483, var1.id_0036());
            float var3 = var1.id_0029() - this.id_4702;
            this.id_1992 = class_3532.method_16439(0.65F, this.id_1992, class_3532.method_15363(var2, -30.0F, 30.0F));
            this.id_10614 = class_3532.method_16439(0.65F, this.id_10614, class_3532.method_15363(var3, -18.0F, 18.0F));
            this.id_8483 = var1.id_0036();
            this.id_4702 = var1.id_0029();
        }
    }

    @Override
    public float id_0418() {
        return class_3532.method_15363(
            this.id_10613.id_4234() * 0.55F,
            6.0F,
            18.0F
        );
    }

    private static double id_5710(double var0, double var2) {
        double var4 = 0.0;

        block1: {
            if (Double.isFinite(var0)) {
                if (Double.isFinite(var2)) {
                    var4 = var0 * 0.75
                        + var2 * 0.25;
                    break block1;
                }
            }

            var4 = 0.0;
        }

        return var4;
    }

    private Cls_772 id_10616(class_1309 var1, Cls_772 var2) {
        class_243 var3 = var1.method_18798();
        class_243 var4 = mc.field_1724.method_18798();
        double var5 = var1.method_23317() - var1.field_6014;
        double var7 = var1.method_23318() - var1.field_6036;
        double var9 = var1.method_23321() - var1.field_5969;
        double var11 = id_5710(var5, var3.field_1352);
        double var13 = id_5710(var7, var3.field_1351);
        double var15 = id_5710(var9, var3.field_1350);
        double var17 = (var11 - var4.field_1352) * 1.0;
        double var19 = (var13 - var4.field_1351) * 1.0;
        double var21 = (var15 - var4.field_1350) * 1.0;
        double var23 = Math.hypot(var17, var21);
        if (var23 > 1.25) {
            double var25 = 1.25 / var23;
            var17 *= var25;
            var21 *= var25;
        }

        var19 = class_3532.method_15350(var19, -0.8, 0.8);
        if (Double.isFinite(var17) && Double.isFinite(var19) && Double.isFinite(var21)) {
            class_238 var28 = var1.method_5829();
            class_243 var26 = new class_243(
                (var28.field_1323 + var28.field_1320) * 0.5 + var17,
                (var28.field_1322 + var28.field_1325) * 0.5 + var19,
                (var28.field_1321 + var28.field_1324) * 0.5 + var21
            );
            return id_0406.id_3326(var26);
        } else {
            return var2;
        }
    }

    private static float Cls_450(float var0, float var1, float var2) {
        float var3 = 0.0F;
        float var4 = 0.0F;
        float var5 = 0.0F;

        if (Float.isFinite(var0)) {
            var3 = Math.min(var2, Math.abs(var1) * 1.35F + 1.25F);
            var4 = class_3532.method_15363(var0, -var3, var3);
            if (id_3154(var1) > 2.0F) {
                if (Math.signum(var4) != Math.signum(var1)) {
                    var4 *= 0.15F;
                }
            }

            var5 = var4;
        } else {
            var5 = 0.0F;
        }

        return var5;
    }

    private static float id_10617(float var0, float var1, float var2, float var3) {
        float var4 = Math.min(var1, 4.0F + Math.abs(var0) * 0.82F);
        float var5 = class_3532.method_15363(var0 * var2, -var4, var4);
        return class_3532.method_15363(var3 + var5, -var1, var1);
    }

    private static float id_10618(float var0, float var1) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        if (Math.abs(var1) < 0.05F) {
            return class_3532.method_15363(var0, -0.35F, Float.intBitsToFloat(Cls_771(-1288490178, 24)));
        }

        float var2 = var1 - var0;
        return Math.abs(var2) > Math.abs(var1) + 1.0F ? id_10623(var0, -Math.abs(var1), Math.abs(var1)) : var0;
    }

    private static float id_3154(float var0) {
        return Math.abs(var0);
    }

    private static String[] id_10620(String var0) {
        return var0.split("\u0005\u0014", -1);
    }

    private static float id_10622(Cls_209 var0) {
        return var0.id_4197();
    }

    private static float id_10621(float var0, float var1, float var2) {
        return class_3532.method_15363(var0, var1, var2);
    }

    private static int id_9633(int var0) {
        return Integer.reverse(var0);
    }

    private static void id_10615(Cls_718 var0) {
        var0.id_0401();
    }

    private static float id_10623(float var0, float var1, float var2) {
        return class_3532.method_15363(var0, var1, var2);
    }
}
