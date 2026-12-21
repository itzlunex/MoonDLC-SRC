package us.m0vy.moondlc.m0vyguard;

import net.minecraft.class_1713;
import net.minecraft.class_1799;
import net.minecraft.class_1802;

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
        if (mc.field_1724 == null || mc.field_1761 == null) {
            return;
        }
        if (mc.field_1724.method_6032() + mc.field_1724.method_6067() > this.healthThreshold.id_1840()) {
            return;
        }
        if (mc.field_1724.method_6079().method_31574(class_1802.field_8288)) {
            return;
        }

        for (int i = 0; i < 36; i++) {
            class_1799 stack = mc.field_1724.method_31548().method_5438(i);
            if (stack.method_31574(class_1802.field_8288)) {
                int slot = i < 9 ? i + 36 : i;
                mc.field_1761.method_2906(mc.field_1724.field_7512.field_7763, slot, 0, class_1713.field_7790, mc.field_1724);
                mc.field_1761.method_2906(mc.field_1724.field_7512.field_7763, 45, 0, class_1713.field_7790, mc.field_1724);
                mc.field_1761.method_2906(mc.field_1724.field_7512.field_7763, slot, 0, class_1713.field_7790, mc.field_1724);
                break;
            }
        }
    }
}
