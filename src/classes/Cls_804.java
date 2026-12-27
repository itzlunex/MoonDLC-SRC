package us.m0vy.moondlc.m0vyguard;

public final class Cls_804 {
    public final float Cls_648;
    public final float id_11397;
    public final float Cls_426;
    public final float id_6942;
    public final float id_11398;
    public final boolean id_7856;

    public Cls_804(float x, float y, float z, float u, float v, boolean valid) {
        this.Cls_648 = x;
        this.id_11397 = y;
        this.Cls_426 = z;
        this.id_6942 = u;
        this.id_11398 = v;
        this.id_7856 = valid;
    }

    @Override
    public final boolean equals(Object var1) {
        if (this == var1) return true;
        if (!(var1 instanceof Cls_804 that)) return false;
        return java.util.Objects.equals(this.Cls_648, that.Cls_648) && java.util.Objects.equals(this.id_11397, that.id_11397) && java.util.Objects.equals(this.Cls_426, that.Cls_426) && java.util.Objects.equals(this.id_6942, that.id_6942) && java.util.Objects.equals(this.id_11398, that.id_11398) && java.util.Objects.equals(this.id_7856, that.id_7856);
    }

    @Override
    public final String toString() {
        return "Cls_804[" + "Cls_648=" + this.Cls_648 + ", " + "id_11397=" + this.id_11397 + ", " + "Cls_426=" + this.Cls_426 + ", " + "id_6942=" + this.id_6942 + ", " + "id_11398=" + this.id_11398 + ", " + "id_7856=" + this.id_7856 + "]";
    }

    @Override
    public final int hashCode() {
        return java.util.Objects.hash(this.Cls_648, this.id_11397, this.Cls_426, this.id_6942, this.id_11398, this.id_7856);
    }

    public float x() {
        return this.Cls_648;
    }

    public float v() {
        return this.id_11398;
    }

    public float z() {
        return this.Cls_426;
    }

    public float u() {
        return this.id_6942;
    }

    public float y() {
        return this.id_11397;
    }

    public boolean valid() {
        return this.id_7856;
    }
}
