package us.movy.moondlc.mixin.accessors;

import net.minecraft.class_1011;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(class_1011.class)
public interface NativeImageAccessor {
    @Accessor("field_4988")
    long getPointer();

    @Invoker("method_4315")
    int invokeGetColor(int var1, int var2);

    @Invoker("method_4305")
    void invokeSetColor(int var1, int var2, int var3);
}
