package us.m0vy.moondlc.m0vyguard;

import net.minecraft.item.ItemStack;

public class FireworkEntry {
    public final double x;
    public final double y;
    public final double z;
    public final long lastTime;
    public final ItemStack stack;

    public FireworkEntry(double x, double y, double z, long now, ItemStack stack) {
        this.x = x;
        this.y = y;
        this.z = z;
        this.lastTime = now;
        this.stack = stack;
    }
}
