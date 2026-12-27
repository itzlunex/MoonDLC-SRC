package us.m0vy.moondlc.m0vyguard;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.network.ClientPlayerEntity;

public final class id_1508 {
    private id_1508() {}

    public static Vec3d id_6502(PlayerEntity entity, float ticks) {
        return entity != null ? entity.getPos() : Vec3d.ZERO;
    }

    public static double[] id_5530(ClientPlayerEntity player, float scale) {
        return new double[]{0.0, 0.0};
    }
}
