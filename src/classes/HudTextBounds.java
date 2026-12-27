package us.m0vy.moondlc.m0vyguard;

public final class HudTextBounds {
    public final float x;
    public final float y;
    public final float width;
    public final float height;

    public HudTextBounds(float x, float y, float width, float height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    public float x() {
        return this.x;
    }

    public float y() {
        return this.y;
    }

    public float width() {
        return this.width;
    }

    public float height() {
        return this.height;
    }

    public float centerX() {
        return this.x + this.width / 2.0F;
    }
}
