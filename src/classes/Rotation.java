package us.m0vy.moondlc.m0vyguard;

import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.MathHelper;

public class Rotation {
    private float yaw;
    private float pitch;
    public static final Rotation ZERO = new Rotation(0.0F, 0.0F);

    public Rotation(float yaw, float pitch) {
        this.yaw = yaw;
        this.pitch = pitch;
    }

    public float getYaw() {
        return this.yaw;
    }

    public float getPitch() {
        return this.pitch;
    }

    public Vec3d toVector() {
        float value2 = this.pitch * 0.017453292F;
        float value = -this.yaw * 0.017453292F;
        float var3 = MathHelper.cos(value);
        float var4 = MathHelper.sin(value);
        float var5 = MathHelper.cos(value2);
        float var6 = MathHelper.sin(value2);
        return new Vec3d(var4 * var5, -var6, var3 * var5);
    }

    public void setPitch(float pitch) {
        this.pitch = pitch;
    }

    public void setYaw(float yaw) {
        this.yaw = yaw;
    }

    private float snapToGcd(float angle, float previous, double gcd) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        float var5 = angle - previous;
        return previous + (float)Math.round(var5 / gcd) * (float)gcd;
    }

    public Rotation snappedToGcd() {
        double gcd = MouseSensitivityUtil.getGcd();
        Rotation serverRotation = RotationController.getInstance().getServerRotation();
        float yaw = this.snapToGcd(this.yaw, serverRotation.yaw, gcd);
        float value = this.snapToGcd(this.pitch, serverRotation.pitch, gcd);
        return new Rotation(
            yaw,
            MathHelper.clamp(
                value, -90.0F, 90.0F
            )
        );
    }

    public String describe() {
        return "Rotation(yaw=" + this.yaw + ", pitch=" + this.pitch + ")";
    }

    public Rotation deltaTo(Rotation other) {
        return AimPointUtil.computeRotation(this, other);
    }
}
