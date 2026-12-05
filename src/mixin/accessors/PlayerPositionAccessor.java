package us.movy.moondlc.mixin.accessors;

import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

public interface PlayerPositionAccessor {
    @Mutable
    @Accessor("pitch")
    void setPitch(float var1);

    @Mutable
    @Accessor("yaw")
    void setYaw(float var1);
}
