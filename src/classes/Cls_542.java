package us.m0vy.moondlc.m0vyguard;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;

public class Cls_542 extends Event {
    private final PlayerEntity player;
    private final ItemStack stack;

    public Cls_542(PlayerEntity player, ItemStack stack) {
        this.player = player;
        this.stack = stack;
    }

    public PlayerEntity getPlayer() {
        return this.player;
    }

    public ItemStack getStack() {
        return this.stack;
    }
}
