package us.m0vy.moondlc.m0vyguard;

import net.minecraft.entity.Entity;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;

public final class AimVectorUtil {
    private AimVectorUtil() {}

    public static void id_0602() {
    }

    public static Vec3d getCenter(Entity entity, Box box, double range) {
        return box.getCenter();
    }

    public static Vec3d getCenter(Box box) {
        return box.getCenter();
    }

    public static Vec3d computePosition(Box box, Vec3d pos, double range) {
        return pos;
    }
}
