package us.m0vy.moondlc.m0vyguard;

public final class GuiBorderRadius {
    private final float topLeftRadius;
    private final float topRightRadius;
    private final float bottomRightRadius;
    private final float bottomLeftRadius;
    public static GuiBorderRadius borderRadius = new GuiBorderRadius(0.0F, 0.0F, 0.0F, 0.0F);

    public GuiBorderRadius(float topLeftRadius, float topRightRadius, float bottomRightRadius, float bottomLeftRadius) {
        this.topLeftRadius = topLeftRadius;
        this.topRightRadius = topRightRadius;
        this.bottomRightRadius = bottomRightRadius;
        this.bottomLeftRadius = bottomLeftRadius;
    }

    public static GuiBorderRadius bottom(float bottomLeftRadius, float bottomRightRadius) {
        return new GuiBorderRadius(0.0F, 0.0F, bottomRightRadius, bottomLeftRadius);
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

    public static GuiBorderRadius top(float topLeftRadius, float topRightRadius) {
        return new GuiBorderRadius(topLeftRadius, topRightRadius, 0.0F, 0.0F);
    }

    public static GuiBorderRadius left(float topLeftRadius, float bottomLeftRadius) {
        return new GuiBorderRadius(topLeftRadius, 0.0F, 0.0F, bottomLeftRadius);
    }

    public static GuiBorderRadius right(float topRightRadius, float bottomRightRadius) {
        return new GuiBorderRadius(0.0F, topRightRadius, bottomRightRadius, 0.0F);
    }

    public static GuiBorderRadius all(float topLeftRadius) {
        return new GuiBorderRadius(topLeftRadius, topLeftRadius, topLeftRadius, topLeftRadius);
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

    public static GuiBorderRadius topRight(float topRightRadius) {
        return new GuiBorderRadius(0.0F, topRightRadius, 0.0F, 0.0F);
    }

    public static GuiBorderRadius topLeft(float topLeftRadius) {
        return new GuiBorderRadius(topLeftRadius, 0.0F, 0.0F, 0.0F);
    }

    public static GuiBorderRadius bottomLeft(float bottomLeftRadius) {
        return new GuiBorderRadius(0.0F, 0.0F, 0.0F, bottomLeftRadius);
    }

    public static GuiBorderRadius bottomRight(float bottomRightRadius) {
        return new GuiBorderRadius(0.0F, 0.0F, bottomRightRadius, 0.0F);
    }
}
