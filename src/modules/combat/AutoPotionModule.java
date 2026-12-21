package us.m0vy.moondlc.m0vyguard;

import net.minecraft.class_1268;
import net.minecraft.class_1799;
import net.minecraft.class_1802;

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
        if (mc.field_1724 == null || mc.field_1761 == null) {
            return;
        }
        if (this.delay > 0) {
            this.delay--;
            return;
        }
        if (mc.field_1724.method_6032() > this.healthThreshold.id_1840()) {
            return;
        }

        for (int i = 0; i < 9; i++) {
            class_1799 stack = mc.field_1724.method_31548().method_5438(i);
            if (stack.method_31574(class_1802.field_8436)) {
                int prevSlot = mc.field_1724.method_31548().field_7545;
                mc.field_1724.method_31548().field_7545 = i;
                mc.field_1761.method_2919(mc.field_1724, class_1268.field_5808);
                mc.field_1724.method_31548().field_7545 = prevSlot;
                this.delay = 10;
                break;
            }
        }
    }
}
