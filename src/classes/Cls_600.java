package us.m0vy.moondlc.m0vyguard;

public final class Cls_600 {
    public final float id_4612;
    public final float id_4613;
    public final float id_2136;
    public final float id_4614;

    public Cls_600(float minX, float minY, float maxX, float maxY) {
        this.id_4612 = minX;
        this.id_4613 = minY;
        this.id_2136 = maxX;
        this.id_4614 = maxY;
    }

    @Override
    public final boolean equals(Object var1) {
        if (this == var1) return true;
        if (!(var1 instanceof Cls_600 that)) return false;
        return java.util.Objects.equals(this.id_4612, that.id_4612) && java.util.Objects.equals(this.id_4613, that.id_4613) && java.util.Objects.equals(this.id_2136, that.id_2136) && java.util.Objects.equals(this.id_4614, that.id_4614);
    }

    @Override
    public final String toString() {
        return "Cls_600[" + "id_4612=" + this.id_4612 + ", " + "id_4613=" + this.id_4613 + ", " + "id_2136=" + this.id_2136 + ", " + "id_4614=" + this.id_4614 + "]";
    }

    @Override
    public final int hashCode() {
        return java.util.Objects.hash(this.id_4612, this.id_4613, this.id_2136, this.id_4614);
    }

    public float centerX() {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        return (this.id_4612 + this.id_2136) * 0.5F;
    }

    public float maxY() {
        return this.id_4614;
    }

    public float maxX() {
        return this.id_2136;
    }

    public float minY() {
        return this.id_4613;
    }

    public float minX() {
        return this.id_4612;
    }

    private static String[] q4omdcox0(String var0) {
        return var0.split("\b\u0017", -1);
    }
}
