package us.movy.moondlc.mixin.accessors;

import org.spongepowered.asm.mixin.gen.Accessor;

public interface LivingEntityAccessor {
    @Accessor("jumpingCooldown")
    void setJumpingCooldown(int var1);

    @Accessor("lastAttackedTicks")
    int getLastAttackedTicks();
}
