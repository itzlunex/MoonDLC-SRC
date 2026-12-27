package us.m0vy.moondlc.m0vyguard;

import net.minecraft.util.math.Vec3d;

public final class HitMarkerGhost {
    public final Vec3d position;
    public final float size;
    public final float alpha;
    public final float bodyYaw;
    public final float spinYaw;

    public HitMarkerGhost(Vec3d position, float size, float alpha, float bodyYaw, float spinYaw) {
        this.position = position;
        this.size = size;
        this.alpha = alpha;
        this.bodyYaw = bodyYaw;
        this.spinYaw = spinYaw;
    }

    public float size() {
        return this.size;
    }

    @Override
    public final boolean equals(Object object) {
        if (this == object) return true;
        if (!(object instanceof HitMarkerGhost that)) return false;
        return java.util.Objects.equals(this.position, that.position) && java.util.Objects.equals(this.size, that.size) && java.util.Objects.equals(this.alpha, that.alpha) && java.util.Objects.equals(this.bodyYaw, that.bodyYaw) && java.util.Objects.equals(this.spinYaw, that.spinYaw);
    }

    @Override
    public final String toString() {
        return "HitMarkerGhost[position=" + this.position + ", " + "size=" + this.size + ", " + "alpha=" + this.alpha + ", " + "bodyYaw=" + this.bodyYaw + ", " + "spinYaw=" + this.spinYaw + "]";
    }

    @Override
    public final int hashCode() {
        return java.util.Objects.hash(this.position, this.size, this.alpha, this.bodyYaw, this.spinYaw);
    }

    public Vec3d position() {
        return this.position;
    }

    public float alpha() {
        return this.alpha;
    }

    public float spinYaw() {
        return this.spinYaw;
    }

    public float bodyYaw() {
        return this.bodyYaw;
    }
}
