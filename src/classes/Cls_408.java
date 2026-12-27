package us.m0vy.moondlc.m0vyguard;

import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;

public class Cls_408 {
    public final BlockPos id_7013;
    public final Entity id_0505;
    public final int id_7014;
    public final double id_0285;

    public Cls_408(BlockPos var1, int var2, double var3) {
        this.id_7013 = var1;
        this.id_0505 = null;
        this.id_7014 = var2;
        this.id_0285 = var3;
    }

    public Cls_408(Entity var1, int var2, double var3) {
        this.id_7013 = null;
        this.id_0505 = var1;
        this.id_7014 = var2;
        this.id_0285 = var3;
    }

    public boolean id_7015() {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        return this.id_7013 != null;
    }
}
