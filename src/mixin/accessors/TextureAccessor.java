package us.movy.moondlc.mixin.accessors;

import java.util.Optional;
import net.minecraft.class_2960;
import net.minecraft.class_4668.class_4683;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(class_4683.class)
public interface TextureAccessor {
    @Accessor("field_21397")
    Optional<class_2960> getId();
}
