package us.m0vy.moondlc.m0vyguard;

import net.minecraft.util.math.BlockPos;

public class Cls_072 extends CancellableEvent {
    private final BlockPos pos;

    public Cls_072(BlockPos pos) {
        this.pos = pos;
    }

    public BlockPos getPos() {
        return this.pos;
    }
}
