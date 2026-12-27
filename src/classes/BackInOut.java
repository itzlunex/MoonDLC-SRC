package us.m0vy.moondlc.m0vyguard;

public class BackInOut extends BackEasing {
    public BackInOut() {
    }

    public BackInOut(float overshoot) {
        super(overshoot);
    }

    @Override
    public float ease(float time, float start, float change, float duration) {
        float overshoot = this.getOvershoot();
        float var6;
        float var7;
        float var8;
        float var9;
        return (var6 = time / (duration / 2.0F)) < 1.0F
            ? change / 2.0F * (var6 * var6 * (((var8 = overshoot * 1.525F) + 1.0F) * var6 - var8)) + start
            : change / 2.0F * ((var7 = var6 - 2.0F) * var7 * (((var9 = overshoot * 1.525F) + 1.0F) * var7 + var9) + 2.0F) + start;
    }
}
