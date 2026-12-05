package us.movy.moondlc.mixin.accessors;

import net.minecraft.class_1921.class_4688;
import net.minecraft.class_4668.class_5939;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(class_4688.class)
public interface MultiPhaseParametersAccessor {
    @Accessor("field_21406")
    class_5939 getTexture();
}
