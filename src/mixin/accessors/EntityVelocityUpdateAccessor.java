package us.movy.moondlc.mixin.accessors;

import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

public interface EntityVelocityUpdateAccessor {
    @Mutable
    @Accessor("velocityZ")
    void setVelocityZ(int var1);

    @Mutable
    @Accessor("velocityY")
    void setVelocityY(int var1);

    @Mutable
    @Accessor("velocityX")
    void setVelocityX(int var1);
}
