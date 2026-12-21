package us.m0vy.moondlc.m0vyguard;

import net.minecraft.class_1268;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_3966;

@ModuleInfo(name = "Trigger Bot", category = ModuleCategory.id_2772, desc = "Automatically attacks targets under your crosshair")
public class TriggerBotModule extends ModuleBase {
    public final Cls_366 cooldownThreshold = new Cls_366(this, "Cooldown")
        .id_0154(0.5F)
        .id_0155(1.0F)
        .id_0156(0.05F)
        .id_0157(0.95F);

    private final Cls_255<Cls_024> onTick = this::handleTick;

    private void handleTick(Cls_024 event) {
        if (mc.field_1724 == null || mc.field_1687 == null || mc.field_1761 == null) {
            return;
        }
        if (mc.field_1724.method_7261(0.5F) < this.cooldownThreshold.id_1840()) {
            return;
        }
        if (mc.field_1765 instanceof class_3966 entityHit) {
            class_1297 target = entityHit.method_17782();
            if (target instanceof class_1309 living && living.method_5805() && living != mc.field_1724) {
                mc.field_1761.method_2918(mc.field_1724, living);
                mc.field_1724.method_6104(class_1268.field_5808);
            }
        }
    }
}
