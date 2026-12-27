package us.movy.moondlc.mixin.accessors;

import net.minecraft.item.ItemStack;
import net.minecraft.util.collection.DefaultedList;
import org.spongepowered.asm.mixin.gen.Accessor;

public interface ScreenHandlerAccessor {
    @Accessor("trackedStacks")
    DefaultedList<ItemStack> getTrackedStacks();
}
