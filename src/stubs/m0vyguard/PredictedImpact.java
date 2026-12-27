package us.m0vy.moondlc.m0vyguard;

import net.minecraft.item.ItemStack;
import net.minecraft.util.math.Vec3d;

public class PredictedImpact {
    public final Vec3d pos;
    public final int ticks;
    public final ItemStack stack;
    public final String thrower;
    public final boolean isFriend;

    public PredictedImpact(Vec3d pos, int ticks, boolean isFriend, ItemStack stack, String thrower) {
        this.pos = pos;
        this.ticks = ticks;
        this.isFriend = isFriend;
        this.stack = stack;
        this.thrower = thrower;
    }
}
