package us.movy.moondlc.mixin.accessors;

import java.util.List;
import net.minecraft.class_283;
import org.spongepowered.asm.mixin.gen.Accessor;

public interface PostEffectProcessorAccessor {
    @Accessor("passes")
    List<class_283> getPasses();
}
