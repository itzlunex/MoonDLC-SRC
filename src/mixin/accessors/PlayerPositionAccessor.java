package us.movy.moondlc.mixin.accessors;

import net.minecraft.class_10182;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(class_10182.class)
public interface PlayerPositionAccessor {
    @Mutable
    @Accessor("comp_3151")
    void setPitch(float var1);

    @Mutable
    @Accessor("comp_3150")
    void setYaw(float var1);
}
