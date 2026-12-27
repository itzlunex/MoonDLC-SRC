package us.m0vy.moondlc.m0vyguard;

import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.client.network.ClientPlayerEntity;

public class HotbarSlot extends InventorySlot {
    private final int index;
    private static final int id_6751 = 857117643;
    private static final int id_6752 = -1264801838;

    public HotbarSlot(int index) {
        if (index >= 0 && index <= 8) {
            this.index = index;
        } else {
            throw new IllegalArgumentException("Hotbar Slot ID must be between 0 and 8");
        }
    }

    @Override
    public int getScreenSlot() {
        return 36 + this.index;
    }

    @Override
    public ItemStack getStack() {
        if (LauncherSession.isTampered()) {
            throw null;
        } else {
            return mc.player != null && mc.player.getInventory() != null ? mc.player.getInventory().getStack(this.index) : ItemStack.EMPTY;
        }
    }

    public int getIndex() {
        return this.index;
    }
}
