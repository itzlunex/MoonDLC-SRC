package us.m0vy.moondlc.m0vyguard;

import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;

public final class PlaceSide {
    public final BlockPos blockPos;
    public final Direction side;

    public PlaceSide(BlockPos pos, Direction dir) {
        this.blockPos = pos;
        this.side = dir;
    }
}
