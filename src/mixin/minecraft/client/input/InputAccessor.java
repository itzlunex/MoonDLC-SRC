package us.movy.moondlc.mixin.minecraft.client.input;

import net.minecraft.util.PlayerInput;
import org.spongepowered.asm.mixin.gen.Accessor;

public interface InputAccessor {
    @Accessor("playerInput")
    void setInput(PlayerInput var1);

    @Accessor("playerInput")
    PlayerInput getInput();

    @Accessor("movementSideways")
    void setMovementSideways(float var1);

    @Accessor("movementSideways")
    float getMovementSideways();

    @Accessor("movementForward")
    void setMovementForward(float var1);

    @Accessor("movementForward")
    float getMovementForward();
}
