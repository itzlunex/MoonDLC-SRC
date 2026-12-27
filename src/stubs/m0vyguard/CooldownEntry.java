package us.m0vy.moondlc.m0vyguard;

import net.minecraft.item.ItemStack;

public final class CooldownEntry {
    private final String name;
    private final ItemStack stack;
    private final float time;

    public CooldownEntry(String name, ItemStack stack, float time) {
        this.name = name;
        this.stack = stack;
        this.time = time;
    }

    public String name() {
        return this.name;
    }

    public ItemStack stack() {
        return this.stack;
    }

    public float time() {
        return this.time;
    }

    public float remainingSeconds() {
        return this.time;
    }
}
