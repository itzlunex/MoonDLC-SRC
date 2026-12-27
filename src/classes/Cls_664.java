package us.m0vy.moondlc.m0vyguard;

public final class Cls_664 {
    public final float id_2075;
    public final float id_2077;
    public final float id_2076;
    public final float id_10002;

    public Cls_664(float minX, float minY, float maxX, float maxY) {
        this.id_2075 = minX;
        this.id_2077 = minY;
        this.id_2076 = maxX;
        this.id_10002 = maxY;
    }

    @Override
    public final boolean equals(Object var1) {
        if (this == var1) return true;
        if (!(var1 instanceof Cls_664 that)) return false;
        return java.util.Objects.equals(this.id_2075, that.id_2075) && java.util.Objects.equals(this.id_2077, that.id_2077) && java.util.Objects.equals(this.id_2076, that.id_2076) && java.util.Objects.equals(this.id_10002, that.id_10002);
    }

    @Override
    public final String toString() {
        return "Cls_664[" + "id_2075=" + this.id_2075 + ", " + "id_2077=" + this.id_2077 + ", " + "id_2076=" + this.id_2076 + ", " + "id_10002=" + this.id_10002 + "]";
    }

    @Override
    public final int hashCode() {
        return java.util.Objects.hash(this.id_2075, this.id_2077, this.id_2076, this.id_10002);
    }

    public float maxY() {
        return this.id_10002;
    }

    public float maxX() {
        return this.id_2076;
    }

    public float minY() {
        return this.id_2077;
    }

    public float minX() {
        return this.id_2075;
    }

    private static String[] yetggms8imy(String var0) {
        return var0.split("\u0001\u0010", -1);
    }
}
