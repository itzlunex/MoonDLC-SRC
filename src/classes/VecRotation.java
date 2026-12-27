package us.m0vy.moondlc.m0vyguard;

import net.minecraft.util.math.Vec3d;

public final class VecRotation {
    private final Rotation rotation;
    private final Vec3d vec;

    public VecRotation(Rotation rotation, Vec3d vec) {
        this.rotation = rotation;
        this.vec = vec;
    }

    @Override
    public final boolean equals(Object object) {
        if (this == object) return true;
        if (!(object instanceof VecRotation that)) return false;
        return java.util.Objects.equals(this.rotation, that.rotation) && java.util.Objects.equals(this.vec, that.vec);
    }

    @Override
    public String toString() {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        } else {
            return "VecRotation(rotation=" + this.rotation + ", vec=" + this.vec + ")";
        }
    }

    @Override
    public final int hashCode() {
        return java.util.Objects.hash(this.rotation, this.vec);
    }

    public Vec3d vec() {
        return this.vec;
    }

    public Rotation rotation() {
        return this.rotation;
    }
}
