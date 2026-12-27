package us.m0vy.moondlc.m0vyguard;

import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;

public final class Cls_173 {
    private final Vec3d id_2264;
    private final Box id_3294;

    public Cls_173(Vec3d point, Box box) {
        this.id_2264 = point;
        this.id_3294 = box;
    }

    @Override
    public final boolean equals(Object var1) {
        if (this == var1) return true;
        if (!(var1 instanceof Cls_173 that)) return false;
        return java.util.Objects.equals(this.id_2264, that.id_2264) && java.util.Objects.equals(this.id_3294, that.id_3294);
    }

    @Override
    public final String toString() {
        return "Cls_173[" + "id_2264=" + this.id_2264 + ", " + "id_3294=" + this.id_3294 + "]";
    }

    @Override
    public final int hashCode() {
        return java.util.Objects.hash(this.id_2264, this.id_3294);
    }

    public Box box() {
        return this.id_3294;
    }

    public Vec3d point() {
        return this.id_2264;
    }
}
