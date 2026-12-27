package us.m0vy.moondlc.m0vyguard;

import org.joml.Vector2f;

public final class NametagBounds {
    public final Vector2f top;
    public final Vector2f bottom;
    public final float minX;
    public final float minY;
    public final float maxX;
    public final float maxY;

    public NametagBounds(Vector2f top, Vector2f bottom, float minX, float minY, float maxX, float maxY) {
        this.top = top;
        this.bottom = bottom;
        this.minX = minX;
        this.minY = minY;
        this.maxX = maxX;
        this.maxY = maxY;
    }

    public Vector2f bottom() {
        return this.bottom;
    }

    @Override
    public final boolean equals(Object object) {
        if (this == object) return true;
        if (!(object instanceof NametagBounds that)) return false;
        return java.util.Objects.equals(this.top, that.top) && java.util.Objects.equals(this.bottom, that.bottom) && java.util.Objects.equals(this.minX, that.minX) && java.util.Objects.equals(this.minY, that.minY) && java.util.Objects.equals(this.maxX, that.maxX) && java.util.Objects.equals(this.maxY, that.maxY);
    }

    @Override
    public final String toString() {
        return "NametagBounds[top=" + this.top + ", " + "bottom=" + this.bottom + ", " + "minX=" + this.minX + ", " + "minY=" + this.minY + ", " + "maxX=" + this.maxX + ", " + "maxY=" + this.maxY + "]";
    }

    @Override
    public final int hashCode() {
        return java.util.Objects.hash(this.top, this.bottom, this.minX, this.minY, this.maxX, this.maxY);
    }

    public Vector2f top() {
        return this.top;
    }

    public float maxY() {
        return this.maxY;
    }

    public float maxX() {
        return this.maxX;
    }

    public float minY() {
        return this.minY;
    }

    public float minX() {
        return this.minX;
    }
}
