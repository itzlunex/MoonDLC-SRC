package us.m0vy.moondlc.m0vyguard;

import net.minecraft.item.ItemStack;
import net.minecraft.util.math.Vec3d;

public class id_11693 {
    public final Vec3d id_1297;
    public final int id_7160;
    public final ItemStack id_5052;
    public final String id_10953;
    public final boolean id_8994;

    public id_11693(Vec3d pos, int ticks, boolean isFriend, ItemStack stack, String thrower) {
        this.id_1297 = pos;
        this.id_7160 = ticks;
        this.id_8994 = isFriend;
        this.id_5052 = stack;
        this.id_10953 = thrower;
    }
}
