package us.movy.moondlc.mixin.accessors;

import net.minecraft.class_640;
import org.spongepowered.asm.mixin.gen.Invoker;

public interface AbstractClientPlayerEntityAccessor {
    @Invoker("getPlayerListEntry")
    class_640 invokeGetPlayerListEntry();
}
