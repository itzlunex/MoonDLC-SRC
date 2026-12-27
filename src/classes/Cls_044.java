package us.m0vy.moondlc.m0vyguard;

public class Cls_044 extends Cls_512 {
    public Cls_044() {
    }

    public Cls_044(float var1) {
        super(var1);
    }

    @Override
    public float ease(float var1, float var2, float var3, float var4) {
        float var5 = this.id_1007();
        float var6;
        return var3 * ((var6 = var1 / var4 - 1.0F) * var6 * ((var5 + 1.0F) * var6 + var5) + 1.0F) + var2;
    }

    private static String[] y4hy2jxwgayt(String var0) {
        return var0.split("\u0005\u000e", -1);
    }
}
