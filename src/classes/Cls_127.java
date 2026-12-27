package us.m0vy.moondlc.m0vyguard;

public class Cls_127 extends Cls_581 {
    public Cls_127() {
    }

    public Cls_127(float var1) {
        super(var1);
    }

    private static String[] es778bm8qb(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    @Override
    public float ease(float var1, float var2, float var3, float var4) {
        float var5 = this.id_2664();
        float var6;
        return var3 * ((var6 = var1 / var4 - 1.0F) * var6 * ((var5 + 1.0F) * var6 + var5) + 1.0F) + var2;
    }
}
