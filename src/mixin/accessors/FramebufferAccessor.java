package us.movy.moondlc.mixin.accessors;

import org.spongepowered.asm.mixin.gen.Accessor;

public interface FramebufferAccessor {
    @Accessor("depthAttachment")
    int getDepthAttachment();

    @Accessor("depthAttachment")
    void setDepthAttachment(int var1);
}
