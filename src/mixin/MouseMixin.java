package us.movy.moondlc.mixin;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.Mouse;
import net.minecraft.client.gui.screen.ChatScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import us.m0vy.moondlc.m0vyguard.DraggableManager;
import us.m0vy.moondlc.m0vyguard.DraggableElement;
import us.m0vy.moondlc.m0vyguard.MouseButtonEvent;
import us.m0vy.moondlc.m0vyguard.HUDModule;
import us.movy.moondlc.Moondlc;

@Mixin(Mouse.class)
public class MouseMixin {
    @Inject(method = "onMouseButton", at = @At("HEAD"))
    private void onMouseButton(long window, int button, int action, int mods, CallbackInfo ci) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc != null && mc.currentScreen instanceof ChatScreen) {
            HUDModule hud = HUDModule.getInstance();
            if (hud != null && hud.isEnabled()) {
                for (Object obj : DraggableManager.getInstance().getDraggables().values()) {
                    if (obj instanceof DraggableElement widget && widget.getModule().isEnabled()) {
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
            Moondlc.INSTANCE.getEventManager().post(new MouseButtonEvent(button, action));
        }
    }
}
