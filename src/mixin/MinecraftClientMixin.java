package us.movy.moondlc.mixin;

import net.minecraft.entity.Entity;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.TitleScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import us.m0vy.moondlc.m0vyguard.Cls_760;
import us.m0vy.moondlc.m0vyguard.OutlinesModule;

@Mixin(MinecraftClient.class)
public abstract class MinecraftClientMixin {
    @Shadow
    public abstract void setScreen(Screen screen);

    @Inject(method = "setScreen", at = @At("HEAD"), cancellable = true)
    private void moondlc$onSetScreen(Screen screen, CallbackInfo ci) {
        if (screen instanceof TitleScreen) {
            ci.cancel();
            this.setScreen(new Cls_760());
        }
    }

    @Inject(method = "hasOutline", at = @At("HEAD"), cancellable = true)
    private void moondlc$onHasOutline(Entity entity, CallbackInfoReturnable<Boolean> cir) {
        OutlinesModule outlines = OutlinesModule.id_7373();
        if (outlines != null && outlines.id_0007() && outlines.id_7374(entity)) {
            cir.setReturnValue(true);
        }
    }
}
