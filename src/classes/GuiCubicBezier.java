package us.m0vy.moondlc.m0vyguard;

public class GuiCubicBezier implements GuiEasing {
    public final double id_3161;
    public final double Cls_714;
    public final double id_3060;
    public final double id_3162;

    public GuiCubicBezier(double var1, double var3, double var5, double var7) {
        this.id_3161 = var1;
        this.Cls_714 = var3;
        this.id_3060 = var5;
        this.id_3162 = var7;
    }

    private float bezier(float var1, float var2, float var3) {
        float var4 = 1.0F - var1;
        return 3.0F * var4 * var4 * var1 * var2 + 3.0F * var4 * var1 * var1 * var3 + var1 * var1 * var1;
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
        float var6 = this.id_3164((float)this.id_3161, (float)this.Cls_714, var5);
        return var2 + var3 * this.bezier(var6, (float)this.id_3060, (float)this.id_3162);
    }

    private float id_3165(float var1, float var2, float var3) {
        float var4 = 1.0F - var1;
        return 3.0F * var4 * var4 * var2 + 6.0F * var4 * var1 * (var3 - var2) + 3.0F * var1 * var1 * (1.0F - var3);
    }

    private float id_3164(float var1, float var2, float var3) {
        float var4 = var3;

        for (int i = 0; i < 8; i++) {
            float var6 = this.bezier(var4, var1, var2);
            float var7 = this.id_3165(var4, var1, var2);
            if (Math.abs(var6 - var3) < 1.0E-5F || Math.abs(var7) < 1.0E-6F) {
                break;
            }

            var4 = Math.max(0.0F, Math.min(1.0F, var4 - (var6 - var3) / var7));
        }

        return var4;
    }
}
