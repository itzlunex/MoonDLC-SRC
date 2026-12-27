package us.m0vy.moondlc.m0vyguard;

public class Cls_032 extends Cls_776 {
    public Cls_032(float var1, float var2) {
        super(var1, var2);
    }

    public Cls_032() {
    }

    @Override
    public float ease(float var1, float var2, float var3, float var4) {
        float var5 = 0.0F;
        float var6 = 0.0F;
        float var7 = 0.0F;
        float var8 = 0.0F;

        var5 = this.id_0905();
        var6 = this.id_0906();
        if (var1 == 0.0F) {
            var8 = var2;
        } else if ((var1 /= var4) == 1.0F) {
            var8 = var2 + var3;
        } else {
            if (var6 == 0.0F) {
                var6 = var4 * 0.3F;
            }

            var7 = 0.0F;
            if (!(var5 < Math.abs(var3))) {
                var7 = var6 / 6.2831855F * (float)Math.asin(var3 / var5);
            } else {
                var5 = var3;
                var7 = var6 / 4.0F;
            }

            var8 = -(
                    var5
                        * (float)Math.pow(
                            2.0,
                            10.0F * --var1
                        )
                        * (float)Cls_728.id_0904((var1 * var4 - var7) * 6.283185307179586 / var6)
                )
                + var2;
        }

        return var8;
    }

    private static String[] q3knu4sb59von(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }
}
