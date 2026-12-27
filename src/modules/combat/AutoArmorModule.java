package us.m0vy.moondlc.m0vyguard;

import net.minecraft.entity.EquipmentSlot;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.item.ArmorItem;
import net.minecraft.item.ItemStack;

@ModuleInfo(name = "Auto Armor", category = ModuleCategory.COMBAT, desc = "Automatically equips the best armor in your inventory")
public class AutoArmorModule extends ModuleBase {
    private int delay;
    private final EventListener<TickEvent> onTick = this::handleTick;

    private void handleTick(TickEvent event) {
        if (mc.player == null || mc.interactionManager == null || mc.currentScreen != null) {
            return;
        }
        if (this.delay > 0) {
            this.delay--;
            return;
        }

        for (int type = 0; type < 4; type++) {
            EquipmentSlot slotType = switch (type) {
                case 0 -> EquipmentSlot.FEET;
                case 1 -> EquipmentSlot.LEGS;
                case 2 -> EquipmentSlot.CHEST;
                default -> EquipmentSlot.HEAD;
            };
            ItemStack equipped = mc.player.getInventory().getArmorStack(type);
            if (!equipped.isEmpty()) {
                continue;
            }
            int bestSlot = -1;

            for (int i = 0; i < 36; i++) {
                ItemStack stack = mc.player.getInventory().getStack(i);
                if (stack.getItem() instanceof ArmorItem) {
                    bestSlot = i;
                    break;
                }
            }

            if (bestSlot != -1) {
                int invSlot = bestSlot < 9 ? bestSlot + 36 : bestSlot;
                mc.interactionManager.clickSlot(mc.player.currentScreenHandler.syncId, invSlot, 0, SlotActionType.QUICK_MOVE, mc.player);
                this.delay = 2;
                return;
            }
        }
    }
}
