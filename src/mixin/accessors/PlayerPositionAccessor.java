package us.movy.moondlc.mixin.accessors;

import net.minecraft.entity.player.PlayerPosition;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(PlayerPosition.class)
public interface PlayerPositionAccessor {
    @Mutable
    @Accessor("pitch")
    void setPitch(float var1);

    @Mutable
    @Accessor("yaw")
    void setYaw(float var1);
}
