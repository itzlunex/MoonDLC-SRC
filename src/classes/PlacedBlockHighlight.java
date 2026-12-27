package us.m0vy.moondlc.m0vyguard;

import net.minecraft.util.math.BlockPos;

public class PlacedBlockHighlight {
    public final BlockPos pos;
    public final ClientColor color;
    public final ClientColor color2;
    public final long lastTime;
    public final boolean id_3478;

    public PlacedBlockHighlight(BlockPos pos, ClientColor color, ClientColor color2, boolean var4) {
        this.pos = pos;
        this.color = color;
        this.color2 = color2;
        this.lastTime = System.currentTimeMillis();
        this.id_3478 = var4;
    }
}
