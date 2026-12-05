package us.movy.moondlc.mixin.accessors;

import org.spongepowered.asm.mixin.gen.Accessor;

public interface HandledScreenAccessor {
    @Accessor("y")
    int getY();

    @Accessor("backgroundHeight")
    int getBackgroundHeight();

    @Accessor("x")
    int getX();
}
