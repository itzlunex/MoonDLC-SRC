package us.m0vy.moondlc.m0vyguard;

import net.minecraft.util.math.Vec3d;

public final class AngleUtil {
    private AngleUtil() {}

    public static float computeDiff(float a, float b) {
        float diff = (b - a) % 360.0F;
        if (diff >= 180.0F) diff -= 360.0F;
        if (diff < -180.0F) diff += 360.0F;
        return diff;
    }

    public static float angleDifference(float a, float b) {
        return computeDiff(a, b);
    }

    public static float id_11200(float a, float b) {
        return computeDiff(a, b);
    }

    public static RotationAngles angleDifference(RotationAngles a, RotationAngles b) {
        return b;
    }

    public static RotationAngles rotationTo(Vec3d pos) {
        return new RotationAngles(0.0F, 0.0F);
    }

    public static float id_2221() {
        return 0.0F;
    }
}
