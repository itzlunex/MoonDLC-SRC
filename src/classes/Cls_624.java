package us.m0vy.moondlc.m0vyguard;

public class Cls_624 extends Cls_581 {
    public Cls_624() {
    }

    public Cls_624(float var1) {
        super(var1);
    }

    private static String[] yuj9txiqrg2q2(String var0) {
        return var0.split("\u0005\u000f", -1);
    }

    @Override
    public float ease(float var1, float var2, float var3, float var4) {
        float var5 = this.id_2664();
        float var6;
        return var3 * (var6 = var1 / var4) * var6 * ((var5 + 1.0F) * var6 - var5) + var2;
    }
}
