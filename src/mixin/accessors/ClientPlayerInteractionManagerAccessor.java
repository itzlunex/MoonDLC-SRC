package us.movy.moondlc.mixin.accessors;

import net.minecraft.class_638;
import net.minecraft.class_7204;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

public interface ClientPlayerInteractionManagerAccessor {
    @Mutable
    @Accessor("blockBreakingCooldown")
    void setBlockBreakingCooldown(int var1);

    @Invoker("sendSequencedPacket")
    void invokeSendSequencedPacket(class_638 var1, class_7204 var2);
}
