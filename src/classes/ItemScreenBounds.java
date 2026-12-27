package us.m0vy.moondlc.m0vyguard;

public final class ItemScreenBounds {
    public final float minX;
    public final float minY;
    public final float maxX;
    public final float maxY;

    public ItemScreenBounds(float minX, float minY, float maxX, float maxY) {
        this.minX = minX;
        this.minY = minY;
        this.maxX = maxX;
        this.maxY = maxY;
    }

    @Override
    public final boolean equals(Object object) {
        if (this == object) return true;
        if (!(object instanceof ItemScreenBounds that)) return false;
        return java.util.Objects.equals(this.minX, that.minX) && java.util.Objects.equals(this.minY, that.minY) && java.util.Objects.equals(this.maxX, that.maxX) && java.util.Objects.equals(this.maxY, that.maxY);
    }

    @Override
    public final String toString() {
        return "ItemScreenBounds[minX=" + this.minX + ", " + "minY=" + this.minY + ", " + "maxX=" + this.maxX + ", " + "maxY=" + this.maxY + "]";
    }

    @Override
    public final int hashCode() {
        return java.util.Objects.hash(this.minX, this.minY, this.maxX, this.maxY);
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
