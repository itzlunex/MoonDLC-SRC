package us.m0vy.moondlc.m0vyguard;

import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;

@ModuleInfo(name = "Auto Totem", category = ModuleCategory.COMBAT, desc = "Automatically places a totem in your offhand")
public class AutoTotemModule extends ModuleBase {
    public final SliderSetting healthThreshold = new SliderSetting(this, "Health")
        .min(1.0F)
        .max(20.0F)
        .step(0.5F)
        .defaultValue(10.0F);

    public static AutoTotemModule nbo() {
        return new AutoTotemModule();
    }

    private final EventListener<TickEvent> onTick = this::handleTick;

    private void handleTick(TickEvent event) {
        if (mc.player == null || mc.interactionManager == null) {
            return;
        }
        if (mc.player.getHealth() + mc.player.getAbsorptionAmount() > this.healthThreshold.getCurrentValue()) {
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
