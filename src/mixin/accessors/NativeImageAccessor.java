package us.movy.moondlc.mixin.accessors;

import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

public interface NativeImageAccessor {
    @Accessor("pointer")
    long getPointer();

    @Invoker("getColor")
    int invokeGetColor(int var1, int var2);

    @Invoker("setColor")
    void invokeSetColor(int var1, int var2, int var3);
}
