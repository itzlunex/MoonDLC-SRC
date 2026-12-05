package us.movy.moondlc.mixin;

import net.minecraft.class_310;
import net.minecraft.class_312;
import net.minecraft.class_408;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import us.m0vy.moondlc.m0vyguard.Cls_133;
import us.m0vy.moondlc.m0vyguard.Cls_369;
import us.m0vy.moondlc.m0vyguard.Cls_548;
import us.m0vy.moondlc.m0vyguard.HUDModule;
import us.movy.moondlc.Moondlc;

@Mixin(class_312.class)
public class MouseMixin {
    @Inject(method = "method_1601", at = @At("HEAD"))
    private void onMouseButton(long window, int button, int action, int mods, CallbackInfo ci) {
        class_310 mc = class_310.method_1551();
        if (mc != null && mc.field_1755 instanceof class_408) {
            HUDModule hud = HUDModule.id_1874();
            if (hud != null && hud.id_0007()) {
                for (Object obj : Cls_133.id_1797().id_2692().values()) {
                    if (obj instanceof Cls_369 widget && widget.getModule().id_0007()) {
                        if (action == 1) {
                            widget.onClick(button);
                            if (widget.isActive()) {
                                break;
                            }
                        } else if (action == 0) {
                            widget.onRelease(button);
                        }
                    }
                }
            }
        }
        if (Moondlc.INSTANCE.getEventManager() != null) {
            Moondlc.INSTANCE.getEventManager().id_9397(new Cls_548(button, action));
        }
    }
}
