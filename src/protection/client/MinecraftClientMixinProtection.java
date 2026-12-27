package us.movy.moondlc.protection.client;

import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import us.m0vy.moondlc.m0vyguard.WindowTitleAnimator;
import us.m0vy.moondlc.m0vyguard.LauncherGuard;
import us.movy.moondlc.Moondlc;

public class MinecraftClientMixinProtection {
    public static void shutdown() {
        Moondlc.INSTANCE.shutdown();
    }

    public static void init() {
        LauncherGuard.id_5260();
        Moondlc.INSTANCE.initialize();
    }

    public static void updateTitle(CallbackInfoReturnable cir) {
        if (!Moondlc.INSTANCE.isPanic()) {
            cir.setReturnValue(WindowTitleAnimator.getAnimatedTitle());
        }
    }
}
