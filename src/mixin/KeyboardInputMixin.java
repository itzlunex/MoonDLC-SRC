package us.movy.moondlc.mixin;

import net.minecraft.util.PlayerInput;
import net.minecraft.client.input.KeyboardInput;
import net.minecraft.client.input.Input;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import us.m0vy.moondlc.m0vyguard.Cls_517;
import us.m0vy.moondlc.m0vyguard.FreeCamModule;
import us.movy.moondlc.Moondlc;

@Mixin(KeyboardInput.class)
public abstract class KeyboardInputMixin extends Input {
    @Inject(method = "tick", at = @At("TAIL"))
    private void moondlc$onTick(CallbackInfo ci) {
        FreeCamModule fc = FreeCamModule.id_1990();
        if (fc != null && fc.id_0007()) {
            this.movementSideways = 0.0F;
            this.movementForward = 0.0F;
            this.playerInput = PlayerInput.DEFAULT;
            return;
        }
        if (Moondlc.INSTANCE.getEventManager() != null) {
            Cls_517 event = new Cls_517(
                this.movementSideways,
                this.movementForward,
                this.playerInput.jump(),
                this.playerInput.sneak(),
                this.playerInput.sprint()
            );
            Moondlc.INSTANCE.getEventManager().id_9397(event);
            this.movementSideways = event.id_0506();
            this.movementForward = event.id_0507();
            this.playerInput = new PlayerInput(
                this.movementSideways > 0.0F,
                this.movementSideways < 0.0F,
                this.movementForward > 0.0F,
                this.movementForward < 0.0F,
                event.id_8520(),
                event.id_5386(),
                event.id_3370()
            );
        }
    }
}
