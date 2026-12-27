package us.m0vy.moondlc.m0vyguard;

public final class Cls_164 {
    public final String id_3154;
    public final int id_3155;

    public Cls_164(String name, int confidence) {
        this.id_3154 = name;
        this.id_3155 = confidence;
    }

    public String name() {
        return this.id_3154;
    }

    @Override
    public final boolean equals(Object var1) {
        if (this == var1) return true;
        if (!(var1 instanceof Cls_164 that)) return false;
        return java.util.Objects.equals(this.id_3154, that.id_3154) && java.util.Objects.equals(this.id_3155, that.id_3155);
    }

    @Override
    public final String toString() {
        return "Cls_164[" + "id_3154=" + this.id_3154 + ", " + "id_3155=" + this.id_3155 + "]";
    }

    @Override
    public final int hashCode() {
        return java.util.Objects.hash(this.id_3154, this.id_3155);
    }

    public int confidence() {
        return this.id_3155;
    }
}
