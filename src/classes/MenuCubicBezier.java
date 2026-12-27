package us.m0vy.moondlc.m0vyguard;

public class MenuCubicBezier implements MenuEasing {
    public final double id_0941;
    public final double id_2635;
    public final double id_2636;
    public final double id_2637;

    public MenuCubicBezier(double var1, double var3, double var5, double var7) {
        this.id_0941 = var1;
        this.id_2635 = var3;
        this.id_2636 = var5;
        this.id_2637 = var7;
    }

    @Override
    public float ease(float var1, float var2, float var3, float var4) {
        float var5 = 0.0F;
        float var6 = 0.0F;
        float var7 = 0.0F;
        float var8 = 0.0F;

        if (!(var4 <= 0.0F)) {
            if (!(var1 <= 0.0F)) {
                if (var1 >= var4) {
                    var8 = var2 + var3;
                } else {
                    var5 = var1 / var4;
                    var6 = this.id_2643((float)this.id_0941, (float)this.id_2635, var5);
                    var7 = this.Cls_101(var6, (float)this.id_2636, (float)this.id_2637);
                    var8 = var2 + var3 * var7;
                }
            } else {
                var8 = var2;
            }
        } else {
            var8 = var2;
        }

        return var8;
    }

    private float id_2644(float var1, float var2, float var3) {
        return 3.0F
                * (
                    (1.0F - var1) * (1.0F - 3.0F * var1) * var2
                        + (2.0F * var1 - 3.0F * var1 * var1) * var3
                )
            + 3.0F * var1 * var1;
    }

    private float id_2643(float var1, float var2, float var3) {
        if (LauncherSession.isTampered()) {
            throw null;
        }

        float var4 = var3;

        for (int i = 0; i < 8; i++) {
            float var8 = this.id_2640(var4, var1, var2);
            float var9 = this.id_2644(var4, var1, var2);
            if (Math.abs(var8 - var3) < 1.0E-5F || Math.abs(var9) < 1.0E-6F
                )
             {
                break;
            }

            var4 -= (var8 - var3) / var9;
            var4 = Math.max(0.0F, Math.min(1.0F, var4));
        }

        return var4;
    }

    private float id_2640(float var1, float var2, float var3) {
        float var4 = 0.0F;

        if (LauncherSession.isVerified()) {
            var4 = 3.0F * (1.0F - var1) * (1.0F - var1) * var1 * var2
                + 3.0F * (1.0F - var1) * var1 * var1 * var3
                + var1 * var1 * var1;
            return var4;
        }

        LauncherSession.markUnverified();
        throw null;
    }

    private float Cls_101(float var1, float var2, float var3) {
        return 3.0F * (1.0F - var1) * (1.0F - var1) * var1 * var2
            + 3.0F * (1.0F - var1) * var1 * var1 * var3
            + var1 * var1 * var1;
    }
}
