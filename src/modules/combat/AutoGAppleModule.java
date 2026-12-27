package us.m0vy.moondlc.m0vyguard;

import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;

@ModuleInfo(name = "Auto GApple", category = ModuleCategory.COMBAT, desc = "Automatically eats golden apples when low on health")
public class AutoGAppleModule extends ModuleBase {
    public final SliderSetting healthThreshold = new SliderSetting(this, "Health")
        .min(1.0F)
        .max(20.0F)
        .step(0.5F)
        .defaultValue(12.0F);

    private boolean eating;
    private final EventListener<TickEvent> onTick = this::handleTick;

    private void handleTick(TickEvent event) {
        if (mc.player == null) {
            return;
        }
        if (mc.player.getHealth() + mc.player.getAbsorptionAmount() <= this.healthThreshold.getCurrentValue()) {
            int gappleSlot = -1;
            for (int i = 0; i < 9; i++) {
                ItemStack stack = mc.player.getInventory().getStack(i);
                if (stack.isOf(Items.GOLDEN_APPLE) || stack.isOf(Items.ENCHANTED_GOLDEN_APPLE)) {
                    gappleSlot = i;
                    break;
                }
            }
            if (gappleSlot != -1) {
                mc.player.getInventory().selectedSlot = gappleSlot;
                mc.options.useKey.setPressed(true);
                this.eating = true;
                return;
            }
        }
        if (this.eating) {
            mc.options.useKey.setPressed(false);
            this.eating = false;
        }
    }
}
