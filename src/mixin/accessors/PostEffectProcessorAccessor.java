package us.movy.moondlc.mixin.accessors;

import java.util.List;
import net.minecraft.class_283;
import net.minecraft.class_279;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(class_279.class)
public interface PostEffectProcessorAccessor {
    @Accessor("field_1497")
    List<class_283> getPasses();
}
