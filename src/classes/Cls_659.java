package us.m0vy.moondlc.m0vyguard;

public class Cls_659 extends Cls_581 {
    public Cls_659() {
    }

    public Cls_659(float var1) {
        super(var1);
    }

    private static String[] ygmj09wveaesqq(String var0) {
        return var0.split("\u0006\u000f", -1);
    }

    @Override
    public float ease(float var1, float var2, float var3, float var4) {
        float var5 = this.id_2664();
        float var6;
        float var7;
        float var8;
        float var9;
        return (var6 = var1 / (var4 / 2.0F)) < 1.0F
            ? var3 / 2.0F * var6 * var6 * (((var8 = var5 * 1.525F) + 1.0F) * var6 - var8) + var2
            : var3 / 2.0F * ((var7 = var6 - 2.0F) * var7 * (((var9 = var5 * 1.525F) + 1.0F) * var7 + var9) + 2.0F) + var2;
    }
}
