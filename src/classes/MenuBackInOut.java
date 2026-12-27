package us.m0vy.moondlc.m0vyguard;

public class MenuBackInOut extends MenuBackEasing {
    public MenuBackInOut() {
    }

    public MenuBackInOut(float overshoot) {
        super(overshoot);
    }

    @Override
    public float ease(float var1, float var2, float var3, float var4) {
        float overshoot = this.getOvershoot();
        float var6;
        float var7;
        float var8;
        float var9;
        return (var6 = var1 / (var4 / 2.0F)) < 1.0F
            ? var3 / 2.0F * (var6 * var6 * (((var8 = overshoot * 1.525F) + 1.0F) * var6 - var8)) + var2
            : var3 / 2.0F * ((var7 = var6 - 2.0F) * var7 * (((var9 = overshoot * 1.525F) + 1.0F) * var7 + var9) + 2.0F) + var2;
    }
}
