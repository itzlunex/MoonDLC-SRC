package us.m0vy.moondlc.m0vyguard;

public class Cls_697 extends Cls_512 {
    public Cls_697() {
    }

    public Cls_697(float var1) {
        super(var1);
    }

    @Override
    public float ease(float var1, float var2, float var3, float var4) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        float var5 = this.id_1007();
        float var6;
        return var3 * (var6 = var1 / var4) * var6 * ((var5 + 1.0F) * var6 - var5) + var2;
    }
}
