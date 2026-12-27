package us.movy.moondlc.mixin;

import net.minecraft.class_310;
import net.minecraft.class_412;
import net.minecraft.class_437;
import net.minecraft.class_639;
import net.minecraft.class_642;
import net.minecraft.class_9112;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import us.m0vy.moondlc.m0vyguard.Cls_063;
import us.movy.moondlc.MoondlcClientHooks;

@Mixin(class_412.class)
public abstract class ConnectScreenMixin {
    @Inject(method = "method_36877", at = @At("HEAD"))
    private static void moondlc$onConnect(
        class_437 parent, class_310 client, class_639 address, class_642 info, boolean quickPlay, class_9112 cookies, CallbackInfo ci
    ) {
        MoondlcClientHooks.post(new Cls_063(address, info, cookies));
    }
}
