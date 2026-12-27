package us.m0vy.moondlc.m0vyguard;

public abstract class BackEasing implements Easing {
    public static final float id_3344 = 1.70158F;
    private float overshoot;

    public BackEasing() {
        this(1.70158F);
    }

    public BackEasing(float overshoot) {
        this.overshoot = overshoot;
    }

    public float getOvershoot() {
        return this.overshoot;
    }

    public void setOvershoot(float overshoot) {
        this.overshoot = overshoot;
    }
}
