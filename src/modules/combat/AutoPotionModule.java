package us.m0vy.moondlc.m0vyguard;

import net.minecraft.util.Hand;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;

@ModuleInfo(name = "Auto Potion", category = ModuleCategory.id_2772, desc = "Automatically throws splash potions when needed")
public class AutoPotionModule extends ModuleBase {
    public final Cls_366 healthThreshold = new Cls_366(this, "Health")
        .id_0154(1.0F)
        .id_0155(20.0F)
        .id_0156(0.5F)
        .id_0157(10.0F);

    private int delay;
    private final Cls_255<Cls_024> onTick = this::handleTick;

    private void handleTick(Cls_024 event) {
        if (mc.player == null || mc.interactionManager == null) {
            return;
        }
        if (this.delay > 0) {
            this.delay--;
            return;
        }
        if (mc.player.getHealth() > this.healthThreshold.id_1840()) {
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
