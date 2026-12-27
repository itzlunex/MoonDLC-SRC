package us.m0vy.moondlc.m0vyguard;

import us.movy.moondlc.mixin.accessors.ClientPlayerInteractionManagerAccessor;

@ModuleInfo(name = "Fast Break", category = ModuleCategory.MISC, desc = "Faster breaking of blocks")
public class FastBreakModule extends ModuleBase {
    private final EventListener<TickEvent> tickListener = FastBreakModule::onTick;

    private static void onTick(TickEvent event) {
        if (mc.interactionManager == null) {
            return;
        }

        ((ClientPlayerInteractionManagerAccessor)mc.interactionManager).setBlockBreakingCooldown(0);
    }
}
