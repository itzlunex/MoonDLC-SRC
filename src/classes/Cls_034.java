package us.m0vy.moondlc.m0vyguard;

public final class Cls_034 implements Cls_714 {
    private final Object id_0925;

    public Cls_034(Object value) {
        this.id_0925 = value;
    }

    public Object value() {
        return this.id_0925;
    }

    @Override
    public final boolean equals(Object var1) {
        if (this == var1) return true;
        if (!(var1 instanceof Cls_034 that)) return false;
        return java.util.Objects.equals(this.id_0925, that.id_0925);
    }

    @Override
    public final String toString() {
        return "Cls_034[" + "id_0925=" + this.id_0925 + "]";
    }

    @Override
    public final int hashCode() {
        return java.util.Objects.hash(this.id_0925);
    }

    private static String[] spydxa1mhuc(String var0) {
        return var0.split("\u0002\u0018", -1);
    }
}
