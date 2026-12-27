package us.m0vy.moondlc.m0vyguard;

public final class Cls_401 {
    private final float id_6988;
    private final float id_6989;
    private final float id_4004;
    private final float id_6990;
    private final float id_6991;
    private final boolean id_6992;

    public Cls_401(float x, float y, float z, float u, float v, boolean valid) {
        this.id_6988 = x;
        this.id_6989 = y;
        this.id_4004 = z;
        this.id_6990 = u;
        this.id_6991 = v;
        this.id_6992 = valid;
    }

    @Override
    public final boolean equals(Object var1) {
        if (this == var1) return true;
        if (!(var1 instanceof Cls_401 that)) return false;
        return java.util.Objects.equals(this.id_6988, that.id_6988) && java.util.Objects.equals(this.id_6989, that.id_6989) && java.util.Objects.equals(this.id_4004, that.id_4004) && java.util.Objects.equals(this.id_6990, that.id_6990) && java.util.Objects.equals(this.id_6991, that.id_6991) && java.util.Objects.equals(this.id_6992, that.id_6992);
    }

    @Override
    public final String toString() {
        return "Cls_401[" + "id_6988=" + this.id_6988 + ", " + "id_6989=" + this.id_6989 + ", " + "id_4004=" + this.id_4004 + ", " + "id_6990=" + this.id_6990 + ", " + "id_6991=" + this.id_6991 + ", " + "id_6992=" + this.id_6992 + "]";
    }

    @Override
    public final int hashCode() {
        return java.util.Objects.hash(this.id_6988, this.id_6989, this.id_4004, this.id_6990, this.id_6991, this.id_6992);
    }

    public float x() {
        return this.id_6988;
    }

    public float v() {
        return this.id_6991;
    }

    public float z() {
        return this.id_4004;
    }

    public float u() {
        return this.id_6990;
    }

    public float y() {
        return this.id_6989;
    }

    public boolean valid() {
        return this.id_6992;
    }
}
