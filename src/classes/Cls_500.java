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
        return id_7539(this.Cls_184());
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

    private static boolean id_1490() {
        return Cls_834.id_0021();
    }

    private static String[] id_8404(String var0) {
        return var0.split("\u0006\u0016", -1);
    }

    private static Item id_7539(ItemStack var0) {
        return var0.getItem();
    }

    public boolean Cls_539(Item var1) {
        if (!id_1490()) {
            Cls_834.id_0022();
        }

        return id_8405(this).getItem() == var1;
    }

    public void id_8406() {
        if (mc.interactionManager != null) {
            mc.interactionManager.clickSlot(id_8407(this), this.Cls_649(), 0, SlotActionType.PICKUP, mc.player);
        }
    }

    public void id_8408(Cls_500 var1) {
    }

    private static int id_8407(Cls_500 var0) {
        return var0.id_8402();
    }

    private static ItemStack id_8405(Cls_500 var0) {
        return var0.Cls_184();
    }

    private static String[] fm7pxewxtuf0y(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }
}
