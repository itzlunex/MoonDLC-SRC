package us.movy.moondlc.mixin.accessors;

import net.minecraft.class_276;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(class_276.class)
public interface FramebufferAccessor {
    @Accessor("field_1474")
    int getDepthAttachment();

    @Accessor("field_1474")
    void setDepthAttachment(int var1);
}
