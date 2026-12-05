package us.movy.moondlc.mixin.client.accessor;

import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

public interface IClientPlayerInteractionManager {
    @Accessor("lastSelectedSlot")
    int getLastSelectedSlot();

    @Invoker("syncSelectedSlot")
    void invokeSyncSelectedSlot();

    @Accessor("lastSelectedSlot")
    void setLastSelectedSlot(int var1);
}
