package us.m0vy.moondlc.m0vyguard;

import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.RaycastContext;
import net.minecraft.util.hit.BlockHitResult;

public final class id_3612 {
    private id_3612() {}

    public static BlockHitResult id_3613(RaycastContext ctx, BlockPos pos) {
        return BlockHitResult.createMissed(pos.toCenterPos(), Direction.UP, pos);
    }
}
