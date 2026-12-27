package us.m0vy.moondlc.m0vyguard;

public class Cls_741 extends Cls_175 {
    public Cls_741() {
    }

    public Cls_741(float var1) {
        super(var1);
    }

    @Override
    public float ease(float var1, float var2, float var3, float var4) {
        float var5 = this.id_2668();
        float var6;
        float var7;
        float var8;
        float var9;
        return (var6 = var1 / (var4 / 2.0F)) < 1.0F
            ? var3 / 2.0F * (var6 * var6 * (((var8 = var5 * 1.525F) + 1.0F) * var6 - var8)) + var2
            : var3 / 2.0F * ((var7 = var6 - 2.0F) * var7 * (((var9 = var5 * 1.525F) + 1.0F) * var7 + var9) + 2.0F) + var2;
    }
}
