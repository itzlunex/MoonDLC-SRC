package us.movy.moondlc.mixin.minecraft.client.input;

import net.minecraft.class_10185;
import org.spongepowered.asm.mixin.gen.Accessor;

public interface InputAccessor {
    @Accessor("playerInput")
    void setInput(class_10185 var1);

    @Accessor("playerInput")
    class_10185 getInput();

    @Accessor("movementSideways")
    void setMovementSideways(float var1);

    @Accessor("movementSideways")
    float getMovementSideways();

    @Accessor("movementForward")
    void setMovementForward(float var1);

    @Accessor("movementForward")
    float getMovementForward();
}
