package us.m0vy.moondlc.m0vyguard;

import net.minecraft.entity.Entity;
import net.minecraft.util.math.Vec3d;

public final class InterpolationUtil {
    private InterpolationUtil() {}

    public static Vec3d getPos(Entity entity, float tickDelta) {
        return entity.getPos();
    }

    public static Vec3d computePosition(Entity entity, double tickDelta) {
        return entity.getPos();
    }
}
