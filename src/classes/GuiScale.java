package us.m0vy.moondlc.m0vyguard;

public class GuiScale {
    private static GuiScale INSTANCE = new GuiScale();
    private float scale = 1.0F;

    public float scaled(float var1) {
        return var1 * this.scale;
    }

    public static GuiScale getInstance() {
        return INSTANCE;
    }

    public float getScale() {
        return this.scale;
    }

    public void setScale(float scale) {
        this.scale = scale;
    }
}
