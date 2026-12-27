package us.movy.moondlc.mixin.accessors;

import net.minecraft.class_638;
import net.minecraft.class_7204;
import net.minecraft.class_636;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(class_636.class)
public interface ClientPlayerInteractionManagerAccessor {
    @Mutable
    @Accessor("field_3716")
    void setBlockBreakingCooldown(int var1);

    @Invoker("method_41931")
    void invokeSendSequencedPacket(class_638 var1, class_7204 var2);
}
