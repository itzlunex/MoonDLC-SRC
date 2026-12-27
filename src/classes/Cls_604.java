package us.m0vy.moondlc.m0vyguard;

public class Cls_604 extends Cls_723 {
    public Cls_604(float var1, float var2) {
        super(var1, var2);
    }

    public Cls_604() {
    }

    private static String[] edws9jlrf0az2d(String var0) {
        return var0.split("\u0007\u0017", -1);
    }

    @Override
    public float ease(float var1, float var2, float var3, float var4) {
        float var5 = this.id_4724();
        float var6 = this.id_1002();
        if (var1 == 0.0F) {
            return var2;
        }

        if ((var1 = var1 / var4) == 1.0F) {
            return var2 + var3;
        }

        if (var6 == 0.0F) {
            var6 = var4 * 0.3F;
        }

        float var7 = 0.0F;
        if (var5 < Math.abs(var3)) {
            var5 = var3;
            var7 = var6 / 4.0F;
        } else {
            var7 = var6 / 6.2831855F * (float)Math.asin(var3 / var5);
        }

        return -(var5 * (float)Math.pow(2.0, 10.0F * --var1) * (float)id_1757.Cls_026((var1 * var4 - var7) * 6.283185307179586 / var6)) + var2;
    }
}
