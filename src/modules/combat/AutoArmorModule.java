package us.m0vy.moondlc.m0vyguard;

import net.minecraft.class_1304;
import net.minecraft.class_1713;
import net.minecraft.class_1738;
import net.minecraft.class_1799;

@ModuleInfo(name = "Auto Armor", category = ModuleCategory.id_2772, desc = "Automatically equips the best armor in your inventory")
public class AutoArmorModule extends ModuleBase {
    private int delay;
    private final Cls_255<Cls_024> onTick = this::handleTick;

    private void handleTick(Cls_024 event) {
        if (mc.field_1724 == null || mc.field_1761 == null || mc.field_1755 != null) {
            return;
        }
        if (this.delay > 0) {
            this.delay--;
            return;
        }

        for (int type = 0; type < 4; type++) {
            class_1304 slotType = switch (type) {
                case 0 -> class_1304.field_6166;
                case 1 -> class_1304.field_6172;
                case 2 -> class_1304.field_6174;
                default -> class_1304.field_6169;
            };
            class_1799 equipped = mc.field_1724.method_31548().method_7372(type);
            if (!equipped.method_7960()) {
                continue;
            }
            int bestSlot = -1;

            for (int i = 0; i < 36; i++) {
                class_1799 stack = mc.field_1724.method_31548().method_5438(i);
                if (stack.method_7909() instanceof class_1738) {
                    bestSlot = i;
                    break;
                }
            }

            if (bestSlot != -1) {
                int invSlot = bestSlot < 9 ? bestSlot + 36 : bestSlot;
                mc.field_1761.method_2906(mc.field_1724.field_7512.field_7763, invSlot, 0, class_1713.field_7794, mc.field_1724);
                this.delay = 2;
                return;
            }
        }
    }
}
