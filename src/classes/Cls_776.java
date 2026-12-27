package us.m0vy.moondlc.m0vyguard;

public abstract class Cls_776 implements Cls_195 {
    private float id_11183;
    private float id_10054;

    public Cls_776(float var1, float var2) {
        this.id_11183 = var1;
        this.id_10054 = var2;
    }

    public Cls_776() {
        this(-1.0F, 0.0F);
    }

    public void id_3025(float var1) {
        this.id_10054 = var1;
    }

    private static String[] Cls_159(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    public float id_0905() {
        return this.id_11183;
    }

    public float id_0906() {
        return this.id_10054;
    }

    public void id_11184(float var1) {
        this.id_11183 = var1;
    }
}
