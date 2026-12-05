package us.movy.moondlc.mixin.client.accessor;

import net.minecraft.class_1799;
import org.spongepowered.asm.mixin.gen.Invoker;

public interface IDrawContextAccessor {
    @Invoker("drawCooldownProgress")
    void callDrawCooldownProgress(class_1799 var1, int var2, int var3);

    @Invoker("drawItemBar")
    void callDrawItemBar(class_1799 var1, int var2, int var3);
}
