package us.m0vy.moondlc.m0vyguard;

public class Bounds {
    public static final Bounds EMPTY = new Bounds();
    protected float x;
    protected float y;
    protected float width;
    protected float height;

    public Bounds(float x, float y, float width, float height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    public Bounds() {
    }

    public float getX() {
        return this.x;
    }

    public boolean isInside(Bounds other) {
        return this.isInside(other.getX(), other.getY(), other.getWidth(), other.getHeight());
    }

    public void set(float x, float y, float width, float height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    public boolean isInside(float x, float y, float width, float height) {
        return this.x > x && this.x + this.width < x + width && this.y > y && this.y + this.height < y + height;
    }

    public Bounds inset(float amount) {
        return new Bounds(this.x + amount, this.y + amount, this.width - amount * 2.0F, this.height - amount * 2.0F);
    }

    public float getY() {
        return this.y;
    }

    public boolean intersects(float x, float y, float width, float height) {
        return this.x + this.width > x && this.x < x + width && this.y + this.height > y && this.y < y + height;
    }

    public void setY(float y) {
        this.y = y;
    }

    public float getWidth() {
        return this.width;
    }

    public float getHeight() {
        return this.height;
    }

    public void setHeight(float height) {
        this.height = height;
    }

    public void setX(float x) {
        this.x = x;
    }

    public Bounds withHeight(float height) {
        return new Bounds(this.x, this.y, this.width, height);
    }

    public Bounds withX(float x) {
        return new Bounds(x, this.y, this.width, this.height);
    }

    public boolean contains(double pointX, double pointY) {
        return MouseHoverUtil.isHovered(this.x, this.y, this.width, this.height, pointX, pointY);
    }

    public void setWidth(float width) {
        this.width = width;
    }

    public static Bounds interpolate(Bounds from, Bounds to, double progress) {
        float x = (float)(from.x + (to.x - from.x) * progress);
        float y = (float)(from.y + (to.y - from.y) * progress);
        float width = (float)(from.width + (to.width - from.width) * progress);
        float height = (float)(from.height + (to.height - from.height) * progress);
        return new Bounds(x, y, width, height);
    }

    public Bounds withWidth(float width) {
        return new Bounds(this.x, this.y, width, this.height);
    }

    public Bounds withY(float y) {
        return new Bounds(this.x, y, this.width, this.height);
    }

    public boolean intersects(Bounds other) {
        return this.intersects(other.getX(), other.getY(), other.getWidth(), other.getHeight());
    }
}
