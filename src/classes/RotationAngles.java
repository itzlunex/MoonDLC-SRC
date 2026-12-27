package us.m0vy.moondlc.m0vyguard;

import net.minecraft.util.math.Vec3d;
import net.minecraft.client.network.ClientPlayerEntity;

public class RotationAngles implements ClientAccess {
    public static final RotationAngles ZERO = new RotationAngles(0.0F, 0.0F);
    private float yaw;
    private float pitch;

    public RotationAngles(float yaw, float pitch) {
        this.yaw = yaw;
        this.pitch = pitch;
    }

    public void setYaw(float yaw) {
        this.yaw = yaw;
    }

    public void setPitch(float pitch) {
        this.pitch = pitch;
    }

    public float getYaw() {
        return this.yaw;
    }

    public Vec3d toVector() {
        if (LauncherSession.isVerified()) {
            return mc.player.getRotationVector(this.pitch, this.yaw);
        }

        LauncherSession.markUnverified();
        throw null;
    }

    public float getPitch() {
        return this.pitch;
    }

    public int id_5679() {
        int var1 = 59;
        int var2 = 1;
        var2 = var2 * 59 + Float.floatToIntBits(this.getYaw());
        return var2 * 59 + Float.floatToIntBits(this.getPitch());
    }

    public void add(float yaw, float pitch) {
        this.yaw += yaw;
        this.pitch += pitch;
    }

    public RotationAngles deltaTo(RotationAngles other) {
        float yaw = MathUtil.angleDifference(this.yaw, other.yaw);
        float pitch = MathUtil.angleDifference(this.pitch, other.pitch);
        return new RotationAngles(yaw, pitch);
    }

    public float distanceTo(RotationAngles other) {
        float var2 = 0.0F;
        float var3 = 0.0F;

        if (LauncherSession.isVerified()) {
            var2 = MathUtil.angleDifference(this.yaw, other.yaw);
            var3 = MathUtil.angleDifference(this.pitch, other.pitch);
            return Math.abs(var2) + Math.abs(var3);
        }

        LauncherSession.markUnverified();
        throw null;
    }

    public boolean isSameAs(Object other) {
        if (other == this) {
            return true;
        }

        if (other instanceof RotationAngles rotation) {
            if (!rotation.id_6738(this)) {
                return false;
            } else {
                return Float.compare(this.getYaw(), rotation.getYaw()) != 0 ? false : Float.compare(this.getPitch(), rotation.getPitch()) == 0;
            }
        } else {
            return false;
        }
    }

    protected boolean id_6738(Object object) {
        return object instanceof RotationAngles;
    }

    public String describe() {
        return "Rotation(yaw=" + this.getYaw() + ", pitch=" + this.getPitch() + ")";
    }
}
