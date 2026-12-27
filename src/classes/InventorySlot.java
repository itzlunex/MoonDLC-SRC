package us.m0vy.moondlc.m0vyguard;

import java.util.function.Predicate;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

public abstract class InventorySlot implements ClientAccess {
    public boolean matches(Predicate filter) {
        return filter.test(this.getStack());
    }

    public Item getItem() {
        return this.getStack().getItem();
    }

    public boolean id_3381() {
        return this.getStack().isEmpty();
    }

    public abstract int getScreenSlot();

    public abstract ItemStack getStack();

    public int id_8402() {
        return mc.player != null && mc.player.currentScreenHandler != null ? mc.player.currentScreenHandler.syncId : 0;
    }

    public void id_6967() {
    }

    public boolean holds(Item item) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        return this.getStack().getItem() == item;
    }

    public void clickSlot() {
        if (mc.interactionManager != null) {
            mc.interactionManager.clickSlot(this.id_8402(), this.getScreenSlot(), 0, SlotActionType.PICKUP, mc.player);
        }
    }

    public void id_8408(InventorySlot inventorySlot) {
    }
}
