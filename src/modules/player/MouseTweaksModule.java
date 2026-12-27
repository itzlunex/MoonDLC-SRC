package us.m0vy.moondlc.m0vyguard;

import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.screen.slot.Slot;
import net.minecraft.item.Item;

@ModuleInfo(name = "Mouse Tweaks", category = ModuleCategory.PLAYER, desc = "Enhances inventory management")
public class MouseTweaksModule extends ModuleBase {
    private static MouseTweaksModule instance;
    public final SliderSetting delay = new SliderSetting(this, "Delay")
        .min(0.0F)
        .max(200.0F)
        .step(5.0F)
        .defaultValue(0.0F);
    private boolean Cls_701 = false;
    private final EventListener<SlotClickEvent> slotClickListener = this::onSlotClick;
    private static final int id_0160 = -1347482378;
    private static final int id_0161 = -1300347165;

    public MouseTweaksModule() {
        instance = this;
    }

    public static MouseTweaksModule getInstance() {
        return instance;
    }

    private void onSlotClick(SlotClickEvent event) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        if ((KeyNameUtil.isPressed(340) || KeyNameUtil.isPressed(344))
            && (KeyNameUtil.isPressed(341) || KeyNameUtil.isPressed(345))
            && event.getSlotActionType() == SlotActionType.THROW
            && !this.Cls_701) {
            if (mc.player == null || mc.player.currentScreenHandler == null || mc.interactionManager == null) {
                return;
            }

            Item item = ((Slot)mc.player.currentScreenHandler.slots.get(event.getSlot())).getStack().getItem();
            this.Cls_701 = true;

            for (int index = 0; index < mc.player.currentScreenHandler.slots.size(); index++) {
                if (((Slot)mc.player.currentScreenHandler.slots.get(index)).getStack().getItem() == item) {
                    mc.interactionManager.clickSlot(mc.player.currentScreenHandler.syncId, index, 1, SlotActionType.THROW, mc.player);
                }
            }

            this.Cls_701 = false;
        }
    }
}
