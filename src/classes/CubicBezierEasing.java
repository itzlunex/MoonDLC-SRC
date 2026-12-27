package us.m0vy.moondlc.m0vyguard;

public class CubicBezierEasing implements Easing {
    public final double id_2012;
    public final double id_0230;
    public final double id_2013;
    public final double id_2014;

    public CubicBezierEasing(double var1, double var3, double var5, double var7) {
        this.id_2012 = var1;
        this.id_0230 = var3;
        this.id_2013 = var5;
        this.id_2014 = var7;
    }

    private float id_2015(float var1, float var2, float var3) {
        return 3.0F * (1.0F - var1) * (1.0F - var1) * var1 * var2 + 3.0F * (1.0F - var1) * var1 * var1 * var3 + var1 * var1 * var1;
    }

    @Override
    public float ease(float time, float start, float change, float duration) {
        if (duration <= 0.0F || time <= 0.0F) {
            return start;
        }

        if (time >= duration) {
            return start + change;
        }

        float var5 = time / duration;
        float var6 = this.id_2016((float)this.id_2012, (float)this.id_0230, var5);
        float var7 = this.id_2017(var6, (float)this.id_2013, (float)this.id_2014);
        return start + change * var7;
    }

    private float id_2017(float var1, float var2, float var3) {
        return 3.0F * (1.0F - var1) * (1.0F - var1) * var1 * var2 + 3.0F * (1.0F - var1) * var1 * var1 * var3 + var1 * var1 * var1;
    }

    private float id_2018(float var1, float var2, float var3) {
        return 3.0F * ((1.0F - var1) * (1.0F - 3.0F * var1) * var2 + (2.0F * var1 - 3.0F * var1 * var1) * var3) + 3.0F * var1 * var1;
    }

    private float id_2016(float var1, float var2, float var3) {
        float var4 = var3;

        for (int i = 0; i < 8; i++) {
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
