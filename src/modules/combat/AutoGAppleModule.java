package us.m0vy.moondlc.m0vyguard;

import net.minecraft.class_1799;
import net.minecraft.class_1802;

@ModuleInfo(name = "Auto GApple", category = ModuleCategory.id_2772, desc = "Automatically eats golden apples when low on health")
public class AutoGAppleModule extends ModuleBase {
    public final Cls_366 healthThreshold = new Cls_366(this, "Health")
        .id_0154(1.0F)
        .id_0155(20.0F)
        .id_0156(0.5F)
        .id_0157(12.0F);

    private boolean eating;
    private final Cls_255<Cls_024> onTick = this::handleTick;

    private void handleTick(Cls_024 event) {
        if (mc.field_1724 == null) {
            return;
        }
        if (mc.field_1724.method_6032() + mc.field_1724.method_6067() <= this.healthThreshold.id_1840()) {
            int gappleSlot = -1;
            for (int i = 0; i < 9; i++) {
                class_1799 stack = mc.field_1724.method_31548().method_5438(i);
                if (stack.method_31574(class_1802.field_8463) || stack.method_31574(class_1802.field_8367)) {
                    gappleSlot = i;
                    break;
                }
            }
            if (gappleSlot != -1) {
                mc.field_1724.method_31548().field_7545 = gappleSlot;
                mc.field_1690.field_1904.method_23481(true);
                this.eating = true;
                return;
            }
        }
        if (this.eating) {
            mc.field_1690.field_1904.method_23481(false);
            this.eating = false;
        }
    }
}
