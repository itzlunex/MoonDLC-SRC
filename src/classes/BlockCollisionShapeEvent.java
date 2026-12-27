package us.m0vy.moondlc.m0vyguard;

import net.minecraft.util.math.BlockPos;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.block.BlockState;

public class BlockCollisionShapeEvent extends CancellableEvent {
    private final BlockState state;
    private final BlockPos pos;
    private VoxelShape voxelShape;

    public BlockCollisionShapeEvent(BlockState state, BlockPos pos, VoxelShape returnValue) {
        this.state = state;
        this.pos = pos;
        this.voxelShape = returnValue;
    }

    public VoxelShape getVoxelShape() {
        return this.voxelShape;
    }

    public BlockPos getPos() {
        return this.pos;
    }

    public void setVoxelShape(VoxelShape voxelShape) {
        this.voxelShape = voxelShape;
    }

    public BlockState getState() {
        return this.state;
    }
}
