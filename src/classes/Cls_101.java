package us.m0vy.moondlc.m0vyguard;

public class Cls_101 implements Cls_546 {
    public final double id_2012;
    public final double id_0230;
    public final double id_2013;
    public final double id_2014;

    public Cls_101(double var1, double var3, double var5, double var7) {
        this.id_2012 = var1;
        this.id_0230 = var3;
        this.id_2013 = var5;
        this.id_2014 = var7;
    }

    private float id_2015(float var1, float var2, float var3) {
        return 3.0F * (1.0F - var1) * (1.0F - var1) * var1 * var2 + 3.0F * (1.0F - var1) * var1 * var1 * var3 + var1 * var1 * var1;
    }

    @Override
    public float ease(float var1, float var2, float var3, float var4) {
        if (var4 <= 0.0F || var1 <= 0.0F) {
            return var2;
        }

        if (var1 >= var4) {
            return var2 + var3;
        }

        float var5 = var1 / var4;
        float var6 = this.id_2016((float)this.id_2012, (float)this.id_0230, var5);
        float var7 = this.id_2017(var6, (float)this.id_2013, (float)this.id_2014);
        return var2 + var3 * var7;
    }

    private static String[] ebdjzjhq(String var0) {
        return var0.split("\u0006\u001d", -1);
    }

    private float id_2017(float var1, float var2, float var3) {
        return 3.0F * (1.0F - var1) * (1.0F - var1) * var1 * var2 + 3.0F * (1.0F - var1) * var1 * var1 * var3 + var1 * var1 * var1;
    }

    private float id_2018(float var1, float var2, float var3) {
        return 3.0F * ((1.0F - var1) * (1.0F - 3.0F * var1) * var2 + (2.0F * var1 - 3.0F * var1 * var1) * var3) + 3.0F * var1 * var1;
    }

    private float id_2016(float var1, float var2, float var3) {
        float var4 = var3;

        for (int var7 = 0; var7 < 8; var7++) {
            float var8 = this.id_2015(var4, var1, var2);
            float var9 = this.id_2018(var4, var1, var2);
            if (Math.abs(var8 - var3) < 1.0E-5F || Math.abs(var9) < 1.0E-6F) {
                break;
            }

            var4 -= (var8 - var3) / var9;
            var4 = Math.max(0.0F, Math.min(1.0F, var4));
        }

        return var4;
    }
}
