package us.m0vy.moondlc.m0vyguard;

public class Cls_656 extends Cls_175 {
    public Cls_656() {
    }

    public Cls_656(float var1) {
        super(var1);
    }

    private static String[] ygmj09wveaesqq(String var0) {
        return var0.split("\u0006\u000f", -1);
    }

    @Override
    public float ease(float var1, float var2, float var3, float var4) {
        float var5 = this.id_2668();
        float var6;
        return var3 * ((var6 = var1 / var4 - 1.0F) * var6 * ((var5 + 1.0F) * var6 + var5) + 1.0F) + var2;
    }
}
