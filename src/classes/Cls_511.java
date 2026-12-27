package us.m0vy.moondlc.m0vyguard;

import net.minecraft.util.math.BlockPos;

public class Cls_511 extends CancellableEvent {
    private final BlockPos pos;

    public Cls_511(BlockPos pos) {
        this.pos = pos;
    }

    public BlockPos getPos() {
        return this.pos;
    }
}
