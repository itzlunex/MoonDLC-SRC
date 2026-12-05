package us.movy.moondlc.mixin;

import net.minecraft.class_1297;
import net.minecraft.class_310;
import net.minecraft.class_437;
import net.minecraft.class_442;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import us.m0vy.moondlc.m0vyguard.Cls_760;
import us.m0vy.moondlc.m0vyguard.OutlinesModule;

@Mixin(class_310.class)
public abstract class MinecraftClientMixin {
    @Shadow
    public abstract void method_1507(class_437 screen);

    @Inject(method = "method_1507", at = @At("HEAD"), cancellable = true)
    private void moondlc$onSetScreen(class_437 screen, CallbackInfo ci) {
        if (screen instanceof class_442) {
            ci.cancel();
            this.method_1507(new Cls_760());
        }
    }

    @Inject(method = "method_27022", at = @At("HEAD"), cancellable = true)
    private void moondlc$onHasOutline(class_1297 entity, CallbackInfoReturnable<Boolean> cir) {
        OutlinesModule outlines = OutlinesModule.id_7373();
        if (outlines != null && outlines.id_0007() && outlines.id_7374(entity)) {
            cir.setReturnValue(true);
        }
    }
}
