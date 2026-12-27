package us.m0vy.moondlc.m0vyguard;

public final class MenuBorderRadius {
    private final float topLeftRadius;
    private final float topRightRadius;
    private final float bottomRightRadius;
    private final float bottomLeftRadius;
    public static MenuBorderRadius borderRadius = new MenuBorderRadius(0.0F, 0.0F, 0.0F, 0.0F);

    public MenuBorderRadius(float topLeftRadius, float topRightRadius, float bottomRightRadius, float bottomLeftRadius) {
        this.topLeftRadius = topLeftRadius;
        this.topRightRadius = topRightRadius;
        this.bottomRightRadius = bottomRightRadius;
        this.bottomLeftRadius = bottomLeftRadius;
    }

    public static MenuBorderRadius bottom(float bottomLeftRadius, float bottomRightRadius) {
        return new MenuBorderRadius(0.0F, 0.0F, bottomRightRadius, bottomLeftRadius);
    }

    @Override
    public String toString() {
        return "BorderRadius{topLeftRadius="
            + this.topLeftRadius
            + ", topRightRadius="
            + this.topRightRadius
            + ", bottomRightRadius="
            + this.bottomRightRadius
            + ", bottomLeftRadius="
            + this.bottomLeftRadius
            + "}";
    }

    public static MenuBorderRadius top(float topLeftRadius, float topRightRadius) {
        return new MenuBorderRadius(topLeftRadius, topRightRadius, 0.0F, 0.0F);
    }

    public static MenuBorderRadius left(float topLeftRadius, float bottomLeftRadius) {
        return new MenuBorderRadius(topLeftRadius, 0.0F, 0.0F, bottomLeftRadius);
    }

    public static MenuBorderRadius right(float topRightRadius, float bottomRightRadius) {
        return new MenuBorderRadius(0.0F, topRightRadius, bottomRightRadius, 0.0F);
    }

    public static MenuBorderRadius all(float topLeftRadius) {
        return new MenuBorderRadius(topLeftRadius, topLeftRadius, topLeftRadius, topLeftRadius);
    }

    public float topRightRadius() {
        return this.topRightRadius;
    }

    public float bottomLeftRadius() {
        return this.bottomLeftRadius;
    }

    public float topLeftRadius() {
        return this.topLeftRadius;
    }

    public float bottomRightRadius() {
        return this.bottomRightRadius;
    }

    public static MenuBorderRadius topRight(float topRightRadius) {
        return new MenuBorderRadius(0.0F, topRightRadius, 0.0F, 0.0F);
    }

    public static MenuBorderRadius topLeft(float topLeftRadius) {
        return new MenuBorderRadius(topLeftRadius, 0.0F, 0.0F, 0.0F);
    }

    public static MenuBorderRadius bottomLeft(float bottomLeftRadius) {
        return new MenuBorderRadius(0.0F, 0.0F, 0.0F, bottomLeftRadius);
    }

    public static MenuBorderRadius bottomRight(float bottomRightRadius) {
        return new MenuBorderRadius(0.0F, 0.0F, bottomRightRadius, 0.0F);
    }
}
