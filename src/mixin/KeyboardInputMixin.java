package us.movy.moondlc.mixin;

import net.minecraft.util.PlayerInput;
import net.minecraft.client.input.KeyboardInput;
import net.minecraft.client.input.Input;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import us.m0vy.moondlc.m0vyguard.MoveFixEvent;
import us.m0vy.moondlc.m0vyguard.FreeCamModule;
import us.movy.moondlc.Moondlc;

@Mixin(KeyboardInput.class)
public abstract class KeyboardInputMixin extends Input {
    @Inject(method = "tick", at = @At("TAIL"))
    private void moondlc$onTick(CallbackInfo ci) {
        FreeCamModule fc = FreeCamModule.getInstance();
        if (fc != null && fc.isEnabled()) {
            this.movementSideways = 0.0F;
            this.movementForward = 0.0F;
            this.playerInput = PlayerInput.DEFAULT;
            return;
        }
        if (Moondlc.INSTANCE.getEventManager() != null) {
            MoveFixEvent event = new MoveFixEvent(
                this.movementSideways,
                this.movementForward,
                this.playerInput.jump(),
                this.playerInput.sneak(),
                this.playerInput.sprint()
            );
            Moondlc.INSTANCE.getEventManager().post(event);
            this.movementSideways = event.getForward();
            this.movementForward = event.getStrafe();
            this.playerInput = new PlayerInput(
                this.movementSideways > 0.0F,
                this.movementSideways < 0.0F,
                this.movementForward > 0.0F,
                this.movementForward < 0.0F,
                event.isJump(),
                event.isSneak(),
                event.isSprint()
            );
        }
    }
}
