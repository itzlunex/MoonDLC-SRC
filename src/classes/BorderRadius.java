package us.m0vy.moondlc.m0vyguard;

public final class BorderRadius {
    private final float topLeftRadius;
    private final float topRightRadius;
    private final float bottomRightRadius;
    private final float bottomLeftRadius;
    public static final BorderRadius BORDER_RADIUS = new BorderRadius(0.0F, 0.0F, 0.0F, 0.0F);

    public BorderRadius(float topLeftRadius, float topRightRadius, float bottomRightRadius, float bottomLeftRadius) {
        this.topLeftRadius = topLeftRadius;
        this.topRightRadius = topRightRadius;
        this.bottomRightRadius = bottomRightRadius;
        this.bottomLeftRadius = bottomLeftRadius;
    }

    public static BorderRadius bottom(float bottomLeftRadius, float bottomRightRadius) {
        return new BorderRadius(0.0F, 0.0F, bottomRightRadius, bottomLeftRadius);
    }

    @Override
    public final boolean equals(Object object) {
        if (this == object) return true;
        if (!(object instanceof BorderRadius that)) return false;
        return java.util.Objects.equals(this.topLeftRadius, that.topLeftRadius) && java.util.Objects.equals(this.topRightRadius, that.topRightRadius) && java.util.Objects.equals(this.bottomRightRadius, that.bottomRightRadius) && java.util.Objects.equals(this.bottomLeftRadius, that.bottomLeftRadius);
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

    @Override
    public final int hashCode() {
        return java.util.Objects.hash(this.topLeftRadius, this.topRightRadius, this.bottomRightRadius, this.bottomLeftRadius);
    }

    public static BorderRadius top(float topLeftRadius, float topRightRadius) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        }

        return new BorderRadius(topLeftRadius, topRightRadius, 0.0F, 0.0F);
    }

    public static BorderRadius left(float topLeftRadius, float bottomLeftRadius) {
        return new BorderRadius(topLeftRadius, 0.0F, 0.0F, bottomLeftRadius);
    }

    public static BorderRadius right(float topRightRadius, float bottomRightRadius) {
        return new BorderRadius(0.0F, topRightRadius, bottomRightRadius, 0.0F);
    }

    public static BorderRadius all(float topLeftRadius) {
        return new BorderRadius(topLeftRadius, topLeftRadius, topLeftRadius, topLeftRadius);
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

    public static BorderRadius topRight(float topRightRadius) {
        BorderRadius borderRadius = null;

        if (!LauncherSession.isTampered()) {
            borderRadius = new BorderRadius(0.0F, topRightRadius, 0.0F, 0.0F);
            return borderRadius;
        }

        throw null;
    }

    public static BorderRadius topLeft(float topLeftRadius) {
        return new BorderRadius(topLeftRadius, 0.0F, 0.0F, 0.0F);
    }

    public static BorderRadius bottomLeft(float bottomLeftRadius) {
        return new BorderRadius(0.0F, 0.0F, 0.0F, bottomLeftRadius);
    }

    public static BorderRadius bottomRight(float bottomRightRadius) {
        return new BorderRadius(0.0F, 0.0F, bottomRightRadius, 0.0F);
    }
}
