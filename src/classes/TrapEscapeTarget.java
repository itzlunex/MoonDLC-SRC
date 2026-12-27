package us.m0vy.moondlc.m0vyguard;

import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;

public class TrapEscapeTarget {
    public final BlockPos blockPos;
    public final Entity entity;
    public final int id_7014;
    public final double id_0285;

    public TrapEscapeTarget(BlockPos blockPos, int var2, double var3) {
        this.blockPos = blockPos;
        this.entity = null;
        this.id_7014 = var2;
        this.id_0285 = var3;
    }

    public TrapEscapeTarget(Entity entity, int var2, double var3) {
        this.blockPos = null;
        this.entity = entity;
        this.id_7014 = var2;
        this.id_0285 = var3;
    }

    public boolean hasBlockPos() {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        return this.blockPos != null;
    }
}
