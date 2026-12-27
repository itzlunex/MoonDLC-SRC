package us.m0vy.moondlc.m0vyguard;

public abstract class GuiBackEasing implements GuiEasing {
    public static final float id_9287 = 1.70158F;
    private float overshoot;

    public GuiBackEasing() {
        this(1.70158F);
    }

    public GuiBackEasing(float overshoot) {
        this.overshoot = overshoot;
    }

    public void setOvershoot(float overshoot) {
        this.overshoot = overshoot;
    }

    public float getOvershoot() {
        return this.overshoot;
    }
}
