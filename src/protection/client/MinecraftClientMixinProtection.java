package us.movy.moondlc.protection.client;

import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import us.m0vy.moondlc.m0vyguard.Cls_799;
import us.m0vy.moondlc.m0vyguard.Cls_808;
import us.movy.moondlc.Moondlc;

public class MinecraftClientMixinProtection {
    public static void shutdown() {
        uj7w77lg4zs2(Moondlc.INSTANCE);
    }

    public static void init() {
        Cls_808.id_5260();
        Moondlc.INSTANCE.initialize();
    }

    public static void updateTitle(CallbackInfoReturnable var0) {
        if (!Moondlc.INSTANCE.isPanic()) {
            var0.setReturnValue(Cls_799.id_11347());
        }
    }

    private static void uj7w77lg4zs2(Moondlc var0) {
        var0.shutdown();
    }
}
