package us.movy.moondlc.mixin.accessors;

import net.minecraft.class_1921.class_4687;
import net.minecraft.class_1921.class_4688;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(class_4687.class)
public interface MultiPhaseAccessor {
    @Accessor("field_21403")
    class_4688 getPhases();
}
