package us.m0vy.moondlc.m0vyguard;

import net.minecraft.item.ItemStack;

public class Cls_340 extends Event {
    public ItemStack stack;
    public int id_1496;

    public Cls_340(ItemStack stack, int var2) {
        this.stack = stack;
        this.id_1496 = var2;
    }

    public ItemStack getStack() {
        return this.stack;
    }

    public int id_6086() {
        return this.id_1496;
    }
}
