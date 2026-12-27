package us.m0vy.moondlc.m0vyguard;

public abstract class MenuBackEasing implements MenuEasing {
    public static final float id_8489 = 1.70158F;
    private float overshoot;

    public MenuBackEasing() {
        this(1.70158F);
    }

    public MenuBackEasing(float overshoot) {
        this.overshoot = overshoot;
    }

    public float getOvershoot() {
        return this.overshoot;
    }

    public void setOvershoot(float overshoot) {
        this.overshoot = overshoot;
    }
}
