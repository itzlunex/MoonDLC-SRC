package us.m0vy.moondlc.m0vyguard;

import java.util.function.Predicate;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

public abstract class Cls_500 implements Cls_412 {
    public boolean id_3379(Predicate var1) {
        return var1.test(this.Cls_184());
    }

    public Item id_8401() {
        return this.Cls_184().getItem();
    }

    public boolean id_3381() {
        return this.Cls_184().isEmpty();
    }

    public abstract int Cls_649();

    public abstract ItemStack Cls_184();

    public int id_8402() {
        return mc.player != null && mc.player.currentScreenHandler != null ? mc.player.currentScreenHandler.syncId : 0;
    }

    public void id_6967() {
    }

    public boolean Cls_539(Item var1) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        return this.Cls_184().getItem() == var1;
    }

    public void id_8406() {
        if (mc.interactionManager != null) {
            mc.interactionManager.clickSlot(this.id_8402(), this.Cls_649(), 0, SlotActionType.PICKUP, mc.player);
        }
    }

    public void id_8408(Cls_500 var1) {
    }
}
