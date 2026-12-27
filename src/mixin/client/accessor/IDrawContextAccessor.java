package us.movy.moondlc.mixin.client.accessor;

import net.minecraft.class_1799;
import net.minecraft.class_332;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(class_332.class)
public interface IDrawContextAccessor {
    @Invoker("method_64861")
    void callDrawCooldownProgress(class_1799 var1, int var2, int var3);

    @Invoker("method_64860")
    void callDrawItemBar(class_1799 var1, int var2, int var3);
}
