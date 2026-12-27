package us.m0vy.moondlc.m0vyguard;

import net.minecraft.class_243;

public final class Cls_469 {
    private final Cls_356 id_7979;
    private final class_243 id_7980;

    public Cls_469(Cls_356 rotation, class_243 vec) {
        this.id_7979 = rotation;
        this.id_7980 = vec;
    }

    @Override
    public final boolean equals(Object var1) {
        if (this == var1) return true;
        if (!(var1 instanceof Cls_469 that)) return false;
        return java.util.Objects.equals(this.id_7979, that.id_7979) && java.util.Objects.equals(this.id_7980, that.id_7980);
    }

    @Override
    public String toString() {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        } else {
            return "VecRotation(rotation=" + this.id_7979 + ", vec=" + this.id_7980 + ")";
        }
    }

    @Override
    public final int hashCode() {
        return java.util.Objects.hash(this.id_7979, this.id_7980);
    }

    public class_243 vec() {
        return this.id_7980;
    }

    public Cls_356 rotation() {
        return this.id_7979;
    }

    private static String[] cr5957a2n(String var0) {
        return var0.split("\u0005\u0010", -1);
    }

    private static String[] vclz38dyfhct(String var0) {
        return var0.split("\u0005\u0016", -1);
    }
}
