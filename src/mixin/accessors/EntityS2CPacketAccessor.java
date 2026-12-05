package us.movy.moondlc.mixin.accessors;

import org.spongepowered.asm.mixin.gen.Accessor;

public interface EntityS2CPacketAccessor {
    @Accessor("id")
    int getId();
}
