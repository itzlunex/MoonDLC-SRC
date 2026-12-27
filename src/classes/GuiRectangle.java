package us.m0vy.moondlc.m0vyguard;

public final class GuiRectangle {
    private final float x;
    private final float y;
    private final float size;

    public GuiRectangle(float x, float y, float size) {
        this.x = x;
        this.y = y;
        this.size = size;
    }

    public float size() {
        return this.size;
    }

    public float x() {
        return this.x;
    }

    public float y() {
        return this.y;
    }
}
