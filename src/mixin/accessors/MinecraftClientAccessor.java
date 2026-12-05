package us.movy.moondlc.mixin.accessors;

import org.spongepowered.asm.mixin.gen.Invoker;

public interface MinecraftClientAccessor {
    @Invoker("doItemUse")
    void invokeDoItemUse();

    @Invoker("doAttack")
    boolean invokeDoAttack();
}
