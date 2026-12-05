package us.movy.moondlc.mixin.accessors;

import net.minecraft.class_1799;
import net.minecraft.class_2371;
import org.spongepowered.asm.mixin.gen.Accessor;

public interface ScreenHandlerAccessor {
    @Accessor("trackedStacks")
    class_2371<class_1799> getTrackedStacks();
}
