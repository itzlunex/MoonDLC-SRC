package us.movy.moondlc.mixin.accessors;

import net.minecraft.client.texture.NativeImage;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(NativeImage.class)
public interface NativeImageAccessor {
    @Accessor("pointer")
    long getPointer();

    @Invoker("getColor")
    int invokeGetColor(int j, int k);

    @Invoker("setColor")
    void invokeSetColor(int i, int j, int var3);
}
