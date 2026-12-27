package us.m0vy.moondlc.m0vyguard;

import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;

public final class AimPoint {
    private final Vec3d point;
    private final Box box;

    public AimPoint(Vec3d point, Box box) {
        this.point = point;
        this.box = box;
    }

    @Override
    public final boolean equals(Object object) {
        if (this == object) return true;
        if (!(object instanceof AimPoint that)) return false;
        return java.util.Objects.equals(this.point, that.point) && java.util.Objects.equals(this.box, that.box);
    }

    @Override
    public final String toString() {
        return "AimPoint[point=" + this.point + ", " + "box=" + this.box + "]";
    }

    @Override
    public final int hashCode() {
        return java.util.Objects.hash(this.point, this.box);
    }

    public Box box() {
        return this.box;
    }

    public Vec3d point() {
        return this.point;
    }
}
