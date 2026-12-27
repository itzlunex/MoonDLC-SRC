package us.m0vy.moondlc.m0vyguard;

import java.util.SplittableRandom;
import net.minecraft.class_1309;
import net.minecraft.class_3532;

public final class Cls_398 implements Cls_288 {
    private final SplittableRandom id_5146 = new SplittableRandom();
    private final Cls_638 id_6963 = new Cls_638(Cls_440.id_6964);
    private final Cls_770 id_2875 = new Cls_770();
    private boolean id_6965;
    private float id_6966;
    private float id_6967;
    private float id_6968;
    private float id_3469;

    private static float id_3465(float var0, float var1, float var2) {
        return class_3532.method_15363(var0, var1, var2);
    }

    @Override
    public void Cls_787(class_1309 var1) {
        id_6973(this);
    }

    @Override
    public void id_0401() {
        this.id_6965 = false;
        this.id_6966 = 0.0F;
        this.id_6967 = 0.0F;
        this.id_6968 = 0.0F;
        this.id_3469 = 0.0F;
        this.id_6963.id_0426();
        Cls_785(this.id_2875);
    }

    @Override
    public Cls_772 Cls_830(Cls_772 var1, Cls_772 var2, class_1309 var3, boolean var4, boolean var5) {
        if (var1 != null && var2 != null) {
            this.Cls_270(var2);
            boolean var6 = !var5 || !var4;
            this.id_6963.id_0404();
            float var7 = var6 ? 0.5F : 0.22F;
            float var8 = id_0406.id_0407(var1.id_0036(), var2.id_0036() + this.id_6968 * var7);
            float var9 = class_3532.method_15363(var2.id_0029() + this.id_3469 * var7, -90.0F, 90.0F);
            float var10 = var8 - var1.id_0036();
            float var11 = var9 - var1.id_0029();
            float var12 = (float)Math.hypot(var10, var11);
            float var13 = this.id_6963.id_0411(var12, var4);
            float var14 = this.id_6963.id_0412(Cls_325.id_0413) * 0.04F;
            float var15 = this.id_6963.id_0412(Cls_325.id_0414) * 0.03F;
            float var16 = this.id_6963.id_0415(Cls_325.id_0413, var4);
            float var17 = this.id_6963.id_0415(Cls_325.id_0414, var4);
            double var18 = var6 ? 1.02 : 1.03 + this.id_5146.nextDouble() * 0.08;
            double var20 = var6 ? 1.05 : 1.05 + this.id_5146.nextDouble() * 0.1;
            float var22 = var6 ? 120.0F : 85.0F;
            float var23 = var6 ? 60.0F : 40.0F;
            float var24 = this.Cls_321(var10, var22, 45.0F, var18, var14, var16, var13, var4, var5);
            float var25 = this.Cls_321(var11, var23, 35.0F, var20, var15, var17, var13, var4, var5);
            if (!var4 && !var5) {
                var25 += this.id_6963.Cls_461(var24);
            }

            return new Cls_772(var1.id_0036() + var24, class_3532.method_15363(var1.id_0029() + var25, -90.0F, 90.0F));
        } else {
            return var1 != null ? var1 : var2;
        }
    }

    public Cls_772 id_6974(Cls_772 var1, Cls_772 var2) {
        return this.id_2875.id_0400(var1, var2);
    }

    private float Cls_321(float var1, float var2, float var3, double var4, float var6, float var7, float var8, boolean var9, boolean var10) {
        if (Float.isFinite(var1) && !(Math.abs(var1) <= 1.0E-5F)) {
            float var11 = Math.abs(var1);
            float var12 = class_3532.method_15363(var11 / var3, 0.0F, 1.0F);
            float var13 = (float)Math.pow(var12, var4);
            float var14;
            if (!var10) {
                var14 = class_3532.method_15363(
                    var7 + var6 * 0.16F + 0.25F,
                    1.1F,
                    1.45F
                );
            } else if (var9) {
                var14 = id_3465(
                    var7 + var6 * 0.1F + 0.14F,
                    1.08F,
                    1.28F
                );
            } else {
                float var15 = 0.85F
                    + (float)this.id_5146.nextDouble() * 0.14999998F;
                var14 = class_3532.method_15363(
                    var15 * var7 * var8 + var6, 0.9F, 1.25F
                );
            }

            float var20 = !var10
                ? Math.max(var13, 0.82F)
                : (var9 ? Math.max(var13, Float.intBitsToFloat(id_6976(-918175492) ^ 3928959)) : Math.max(var13, 0.6F));
            float var16 = var2 * var20 * var14;
            float var17 = Math.min(var11, Math.min(var2, var16));
            return Math.copySign(var17, var1);
        } else {
            return 0.0F;
        }
    }

    private static String[] ds0uzc6hsl0k30(String var0) {
        return var0.split("\b\u0018", -1);
    }

    @Override
    public float id_0417() {
        return 45.0F;
    }

    @Override
    public float id_0418() {
        return 90.0F;
    }

    private void Cls_270(Cls_772 var1) {
        if (!this.id_6965) {
            this.id_6966 = var1.id_0036();
            this.id_6967 = var1.id_0029();
            this.id_6968 = 0.0F;
            this.id_3469 = 0.0F;
            this.id_6965 = true;
        } else {
            float var2 = class_3532.method_15363(id_0406.id_1475(this.id_6966, var1.id_0036()), -45.0F, 45.0F);
            float var3 = class_3532.method_15363(var1.id_0029() - this.id_6967, -25.0F, 25.0F);
            this.id_6968 = class_3532.method_16439(0.55F, this.id_6968, var2);
            this.id_3469 = class_3532.method_16439(0.55F, this.id_3469, var3);
            this.id_6966 = var1.id_0036();
            this.id_6967 = var1.id_0029();
        }
    }

    private static void Cls_785(Cls_770 var0) {
        var0.id_0403();
    }

    private static String[] id_6978(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static int id_6976(int var0) {
        return Integer.reverse(var0);
    }

    private static void id_6973(Cls_398 var0) {
        var0.id_0401();
    }
}
