package us.m0vy.moondlc.m0vyguard;

import net.minecraft.class_3532;

public class Cls_517 extends Cls_395 implements Cls_412 {
    private float id_5954;
    private float id_8511;
    private boolean id_0520;
    private boolean id_8512;
    private boolean id_7371;
    private double id_7057;

    public Cls_517(float var1, float var2, boolean var3, boolean var4, boolean var5) {
        this.id_5954 = var1;
        this.id_8511 = var2;
        this.id_0520 = var3;
        this.id_8512 = var4;
        this.id_7371 = var5;
        this.id_7057 = 0.3;
    }

    public void id_8516(float var1, float var2) {
        float var3 = 0.0F;
        float var4 = 0.0F;
        double var5 = 0.0;
        float var7 = 0.0F;
        float var8 = 0.0F;
        float var9 = 0.0F;
        float var10 = 0.0F;
        float var11 = 0.0F;
        double var12 = 0.0;
        double var14 = 0.0;

        block1: {
            var3 = this.id_0506();
            var4 = this.id_0507();
            var5 = id_8518(id_8519(Cls_557.id_2209(var2, var3, var4)));
            if (var3 == 0.0F) {
                if (var4 == 0.0F) {
                    break block1;
                }
            }

            var7 = 0.0F;
            var8 = 0.0F;
            var9 = 3.4028235E38F;
            var10 = -1.0F;
            while (var10 <= 1.0F) {
                var11 = Float.intBitsToFloat(id_8517(2119000931) ^ 2034676350);
                loop3:
                while (var11 <= 1.0F) {
                    block2: {
                        if (var11 == 0.0F) {
                            if (var10 == 0.0F) {
                                break block2;
                            }
                        }

                        var12 = class_3532.method_15338(Math.toDegrees(Cls_557.id_2209(var1, var10, var11)));
                        var14 = Math.abs(var5 - var12);
                        if (var14 < var9) {
                            var9 = (float)var14;
                            var7 = var10;
                            var8 = var11;
                            var11++;
                            continue loop3;
                        }
                    }

                    var11++;
                }
                var10++;
            }
            this.id_0511(var7);
            this.id_0512(var8);
        }
    }

    public void id_4860(float var1) {
        if (mc.field_1724 != null) {
            id_8214(this, var1, mc.field_1724.method_36454());
        }
    }

    public void id_0494(boolean var1) {
        this.id_7371 = var1;
    }

    public void id_0511(float var1) {
        this.id_5954 = var1;
    }

    public void id_0512(float var1) {
        this.id_8511 = var1;
    }

    public void id_2188(boolean var1) {
        this.id_0520 = var1;
    }

    public void id_1547(boolean var1) {
        this.id_8512 = var1;
    }

    public void id_6993(double var1) {
        this.id_7057 = var1;
    }

    public float id_0506() {
        return this.id_5954;
    }

    public float id_0507() {
        return this.id_8511;
    }

    private static double id_8519(double var0) {
        return Math.toDegrees(var0);
    }

    private static double id_8518(double var0) {
        return class_3532.method_15338(var0);
    }

    public double id_6997() {
        return this.id_7057;
    }

    private static int id_8517(int var0) {
        return Integer.reverse(var0);
    }

    public boolean id_8520() {
        return this.id_0520;
    }

    public boolean id_5386() {
        return this.id_8512;
    }

    public boolean id_3370() {
        return this.id_7371;
    }

    private static void id_8214(Cls_517 var0, float var1, float var2) {
        var0.id_8516(var1, var2);
    }
}
