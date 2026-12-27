package us.m0vy.moondlc.m0vyguard;

import net.minecraft.util.math.Vec3d;

public final class id_0406 {
    private id_0406() {}

    public static float id_0407(float a, float b) {
        float diff = (b - a) % 360.0F;
        if (diff >= 180.0F) diff -= 360.0F;
        if (diff < -180.0F) diff += 360.0F;
        return diff;
    }

    public static float id_1475(float a, float b) {
        return id_0407(a, b);
    }

    public static float id_11200(float a, float b) {
        return id_0407(a, b);
    }

    public static Cls_772 id_11200(Cls_772 a, Cls_772 b) {
        return b;
    }

    public static Cls_772 id_3326(Vec3d pos) {
        return new Cls_772(0.0F, 0.0F);
    }

    public static float id_2221() {
        return 0.0F;
    }
}
