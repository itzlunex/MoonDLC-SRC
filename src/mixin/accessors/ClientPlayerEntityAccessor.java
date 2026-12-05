package us.movy.moondlc.mixin.accessors;

import org.spongepowered.asm.mixin.gen.Accessor;

public interface ClientPlayerEntityAccessor {
    @Accessor("lastSprinting")
    boolean isLastSprinting();
}
