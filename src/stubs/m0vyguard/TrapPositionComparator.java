package us.m0vy.moondlc.m0vyguard;

import java.util.Comparator;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;

public class TrapPositionComparator implements Comparator<BlockPos> {
    public TrapPositionComparator(Vec3d pos, Vec3d dir) {}

    @Override
    public int compare(BlockPos a, BlockPos b) {
        return 0;
    }
}
