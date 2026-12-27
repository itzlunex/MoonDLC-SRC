package us.m0vy.moondlc.m0vyguard;

public final class Cls_243 {
    private final float id_4971;
    private final float id_4972;
    private final float id_4973;
    private final float id_3704;
    private final float id_4974;
    private final boolean id_4975;

    public Cls_243(float x, float y, float z, float u, float v, boolean valid) {
        this.id_4971 = x;
        this.id_4972 = y;
        this.id_4973 = z;
        this.id_3704 = u;
        this.id_4974 = v;
        this.id_4975 = valid;
    }

    @Override
    public final boolean equals(Object var1) {
        if (this == var1) return true;
        if (!(var1 instanceof Cls_243 that)) return false;
        return java.util.Objects.equals(this.id_4971, that.id_4971) && java.util.Objects.equals(this.id_4972, that.id_4972) && java.util.Objects.equals(this.id_4973, that.id_4973) && java.util.Objects.equals(this.id_3704, that.id_3704) && java.util.Objects.equals(this.id_4974, that.id_4974) && java.util.Objects.equals(this.id_4975, that.id_4975);
    }

    @Override
    public final String toString() {
        return "Cls_243[" + "id_4971=" + this.id_4971 + ", " + "id_4972=" + this.id_4972 + ", " + "id_4973=" + this.id_4973 + ", " + "id_3704=" + this.id_3704 + ", " + "id_4974=" + this.id_4974 + ", " + "id_4975=" + this.id_4975 + "]";
    }

    @Override
    public final int hashCode() {
        return java.util.Objects.hash(this.id_4971, this.id_4972, this.id_4973, this.id_3704, this.id_4974, this.id_4975);
    }

    public float x() {
        return this.id_4971;
    }

    public float v() {
        return this.id_4974;
    }

    public float z() {
        return this.id_4973;
    }

    public float u() {
        return this.id_3704;
    }

    public float y() {
        return this.id_4972;
    }

    public boolean valid() {
        return this.id_4975;
    }

    private static String[] rdpynlnc2(String var0) {
        return var0.split("\u0004\u0017", -1);
    }
}
