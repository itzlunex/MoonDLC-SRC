package us.m0vy.moondlc.m0vyguard;

public final class TotemChamsVertexKey {
    private final float x;
    private final float y;
    private final float z;
    private final float u;
    private final float v;
    private final boolean valid;

    public TotemChamsVertexKey(float x, float y, float z, float u, float v, boolean valid) {
        this.x = x;
        this.y = y;
        this.z = z;
        this.u = u;
        this.v = v;
        this.valid = valid;
    }

    @Override
    public final boolean equals(Object object) {
        if (this == object) return true;
        if (!(object instanceof TotemChamsVertexKey that)) return false;
        return java.util.Objects.equals(this.x, that.x) && java.util.Objects.equals(this.y, that.y) && java.util.Objects.equals(this.z, that.z) && java.util.Objects.equals(this.u, that.u) && java.util.Objects.equals(this.v, that.v) && java.util.Objects.equals(this.valid, that.valid);
    }

    @Override
    public final String toString() {
        return "TotemChamsVertexKey[x=" + this.x + ", " + "y=" + this.y + ", " + "z=" + this.z + ", " + "u=" + this.u + ", " + "v=" + this.v + ", " + "valid=" + this.valid + "]";
    }

    @Override
    public final int hashCode() {
        return java.util.Objects.hash(this.x, this.y, this.z, this.u, this.v, this.valid);
    }

    public float x() {
        return this.x;
    }

    public float v() {
        return this.v;
    }

    public float z() {
        return this.z;
    }

    public float u() {
        return this.u;
    }

    public float y() {
        return this.y;
    }

    public boolean valid() {
        return this.valid;
    }
}
