package us.m0vy.moondlc.m0vyguard;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.network.ClientPlayerEntity;

public final class PredictionUtil {
    private PredictionUtil() {}

    public static Vec3d computePosition(PlayerEntity entity, float ticks) {
        return entity != null ? entity.getPos() : Vec3d.ZERO;
    }

    public static double[] id_5530(ClientPlayerEntity player, float scale) {
        return new double[]{0.0, 0.0};
    }
}
