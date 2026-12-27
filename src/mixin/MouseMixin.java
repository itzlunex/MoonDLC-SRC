package us.movy.moondlc.mixin;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.Mouse;
import net.minecraft.client.gui.screen.ChatScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import us.m0vy.moondlc.m0vyguard.Cls_133;
import us.m0vy.moondlc.m0vyguard.Cls_369;
import us.m0vy.moondlc.m0vyguard.Cls_548;
import us.m0vy.moondlc.m0vyguard.HUDModule;
import us.movy.moondlc.Moondlc;

@Mixin(Mouse.class)
public class MouseMixin {
    @Inject(method = "onMouseButton", at = @At("HEAD"))
    private void onMouseButton(long window, int button, int action, int mods, CallbackInfo ci) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc != null && mc.currentScreen instanceof ChatScreen) {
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
