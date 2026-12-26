package us.movy.moondlc.mixin.accessors;

import net.minecraft.class_4184;
import net.minecraft.class_4599;
import net.minecraft.class_757;
import net.minecraft.class_765;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(class_757.class)
public interface GameRendererAccessor {
    @Accessor("field_20948")
    class_4599 buffers();

    @Accessor("field_4028")
    class_765 lightmapTextureManager();

    @Invoker("method_3196")
    float callGetFov(class_4184 var1, float var2, boolean var3);
}
