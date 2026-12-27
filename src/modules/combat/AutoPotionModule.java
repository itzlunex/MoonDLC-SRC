package us.m0vy.moondlc.m0vyguard;

import net.minecraft.util.Hand;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;

@ModuleInfo(name = "Auto Potion", category = ModuleCategory.COMBAT, desc = "Automatically throws splash potions when needed")
public class AutoPotionModule extends ModuleBase {
    public final SliderSetting healthThreshold = new SliderSetting(this, "Health")
        .min(1.0F)
        .max(20.0F)
        .step(0.5F)
        .defaultValue(10.0F);

    private int delay;
    private final EventListener<TickEvent> onTick = this::handleTick;

    private void handleTick(TickEvent event) {
        if (mc.player == null || mc.interactionManager == null) {
            return;
        }
        if (this.delay > 0) {
            this.delay--;
            return;
        }
        if (mc.player.getHealth() > this.healthThreshold.getCurrentValue()) {
            return;
        }

        for (int i = 0; i < 9; i++) {
            ItemStack stack = mc.player.getInventory().getStack(i);
            if (stack.isOf(Items.SPLASH_POTION)) {
                int prevSlot = mc.player.getInventory().selectedSlot;
                mc.player.getInventory().selectedSlot = i;
                mc.interactionManager.interactItem(mc.player, Hand.MAIN_HAND);
                mc.player.getInventory().selectedSlot = prevSlot;
                this.delay = 10;
                break;
            }
        }
    }
}
