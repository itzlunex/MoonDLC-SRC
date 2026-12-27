package us.m0vy.moondlc.m0vyguard;

import net.minecraft.entity.Entity;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.client.network.ClientPlayerEntity;

public final class AuraRaycastUtil {
    private AuraRaycastUtil() {}

    public static double getDistanceToBox(ClientPlayerEntity p, Entity e) {
        return 0.0;
    }

    public static double getDistanceToBox(ClientPlayerEntity p, Box box) {
        return 0.0;
    }

    public static boolean raycastHitsBox(ClientPlayerEntity p, Vec3d pos, float yaw, float pitch, double range, boolean b) {
        return false;
    }

    public static boolean raycastHitsBox(ClientPlayerEntity p, Box box, float yaw, float pitch, double range, boolean b) {
        return false;
    }

    public static boolean canCritical(ClientPlayerEntity p) {
        return false;
    }

    public static boolean id_4484(ClientPlayerEntity p) {
        return false;
    }

    public static EntityHitResult computeEntityHitResult(ClientPlayerEntity p, float yaw, float pitch, double range, boolean b) {
        return null;
    }
}
