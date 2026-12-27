package us.m0vy.moondlc.m0vyguard;

import net.minecraft.class_418;

@ModuleInfo(name = "Auto Respawn", category = ModuleCategory.Cls_213, desc = "Instantly respawns on death")
public class AutoRespawnModule extends ModuleBase {
    private final Cls_255<Cls_024> id_0182 = AutoRespawnModule::id_0183;

    private static void id_0183(Cls_024 var0) {
        if (mc.field_1755 instanceof class_418) {
            if (mc.field_1724 != null) {
                if (!(mc.field_1724.field_6213 <= 2)) {
                    mc.field_1724.method_7331();
                    mc.method_1507(null);
                }
            }
        }
    }
}
