package us.m0vy.moondlc.m0vyguard;

import net.minecraft.util.math.BlockPos;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.block.BlockState;

public class Cls_301 extends Cls_384 {
    private final BlockState id_5577;
    private final BlockPos id_3096;
    private VoxelShape id_5578;

    public Cls_301(BlockState var1, BlockPos var2, VoxelShape var3) {
        this.id_5577 = var1;
        this.id_3096 = var2;
        this.id_5578 = var3;
    }

    public VoxelShape id_2914() {
        return this.id_5578;
    }

    public BlockPos id_5580() {
        return this.id_3096;
    }

    public void id_5581(VoxelShape var1) {
        this.id_5578 = var1;
    }

    public BlockState id_5582() {
        return this.id_5577;
    }
}
