package us.movy.moondlc.mixin.accessors;

import net.minecraft.class_4184;
import net.minecraft.class_4599;
import net.minecraft.class_765;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

public interface GameRendererAccessor {
    @Accessor("buffers")
    class_4599 buffers();

    @Accessor("lightmapTextureManager")
    class_765 lightmapTextureManager();

    @Invoker("getFov")
    float callGetFov(class_4184 var1, float var2, boolean var3);
}
