package us.m0vy.moondlc.m0vyguard;

import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;

@ModuleInfo(name = "Auto Totem", category = ModuleCategory.id_2772, desc = "Automatically places a totem in your offhand")
public class AutoTotemModule extends ModuleBase {
    public final Cls_366 healthThreshold = new Cls_366(this, "Health")
        .id_0154(1.0F)
        .id_0155(20.0F)
        .id_0156(0.5F)
        .id_0157(10.0F);

    public static AutoTotemModule nbo() {
        return new AutoTotemModule();
    }

    private final Cls_255<Cls_024> onTick = this::handleTick;

    private void handleTick(Cls_024 event) {
        if (mc.player == null || mc.interactionManager == null) {
            return;
        }
        if (mc.player.getHealth() + mc.player.getAbsorptionAmount() > this.healthThreshold.id_1840()) {
            return;
        }
        if (mc.player.getOffHandStack().isOf(Items.TOTEM_OF_UNDYING)) {
            return;
        }

        for (int i = 0; i < 36; i++) {
            ItemStack stack = mc.player.getInventory().getStack(i);
            if (stack.isOf(Items.TOTEM_OF_UNDYING)) {
                int slot = i < 9 ? i + 36 : i;
                mc.interactionManager.clickSlot(mc.player.currentScreenHandler.syncId, slot, 0, SlotActionType.PICKUP, mc.player);
                mc.interactionManager.clickSlot(mc.player.currentScreenHandler.syncId, 45, 0, SlotActionType.PICKUP, mc.player);
                mc.interactionManager.clickSlot(mc.player.currentScreenHandler.syncId, slot, 0, SlotActionType.PICKUP, mc.player);
                break;
            }
        }
    }
}
