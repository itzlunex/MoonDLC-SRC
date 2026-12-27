package us.m0vy.moondlc.m0vyguard;

import net.minecraft.class_1268;
import net.minecraft.class_3965;
import net.minecraft.class_3966;

@ModuleInfo(name = "MultiTask", category = ModuleCategory.id_2772, desc = "Allows mining and attacking while using items")
public class MultiTaskModule extends ModuleBase {
    private final Cls_255<Cls_024> id_5144 = MultiTaskModule::id_10295;

    private static void id_10295(Cls_024 var0) {
        if (mc.field_1724 != null && mc.field_1687 != null && mc.field_1761 != null) {
            if (mc.field_1765 instanceof class_3965 var1
                && var1.method_17777() != null
                && mc.field_1690.field_1886.method_1434()
                && !mc.field_1687.method_8320(var1.method_17777()).method_26215()) {
                mc.field_1761.method_2910(var1.method_17777(), var1.method_17780());
                mc.field_1724.method_6104(class_1268.field_5808);
            }

            if (mc.field_1765 instanceof class_3966 var5
                && var5.method_17782() != null
                && mc.field_1690.field_1886.method_1434()
                && mc.field_1724.method_7261(0.5F) > 0.9F) {
                mc.field_1761.method_2918(mc.field_1724, var5.method_17782());
                mc.field_1724.method_6104(class_1268.field_5808);
            }
        }
    }
}
