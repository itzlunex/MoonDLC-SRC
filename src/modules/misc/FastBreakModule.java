package us.m0vy.moondlc.m0vyguard;

import us.movy.moondlc.mixin.accessors.ClientPlayerInteractionManagerAccessor;

@ModuleInfo(name = "Fast Break", category = ModuleCategory.id_2775, desc = "Faster breaking of blocks")
public class FastBreakModule extends ModuleBase {
    private final Cls_255<Cls_024> id_1067 = FastBreakModule::id_1068;

    private static void id_1068(Cls_024 var0) {
        if (mc.interactionManager == null) {
            return;
        }

        ((ClientPlayerInteractionManagerAccessor)mc.interactionManager).setBlockBreakingCooldown(0);
    }
}
