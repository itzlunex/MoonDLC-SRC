package us.m0vy.moondlc.m0vyguard;

import java.util.List;

public final class Cls_630 {
    public final List id_9605;
    public final float id_9606;

    public Cls_630(List segments, float width) {
        this.id_9605 = segments;
        this.id_9606 = width;
    }

    @Override
    public final boolean equals(Object var1) {
        if (this == var1) return true;
        if (!(var1 instanceof Cls_630 that)) return false;
        return java.util.Objects.equals(this.id_9605, that.id_9605) && java.util.Objects.equals(this.id_9606, that.id_9606);
    }

    @Override
    public final String toString() {
        return "Cls_630[" + "id_9605=" + this.id_9605 + ", " + "id_9606=" + this.id_9606 + "]";
    }

    @Override
    public final int hashCode() {
        return java.util.Objects.hash(this.id_9605, this.id_9606);
    }

    public List segments() {
        return this.id_9605;
    }

    public float width() {
        return this.id_9606;
    }

    private static String[] cpijqbq8(String var0) {
        return var0.split("\u0007\u0013", -1);
    }
}
