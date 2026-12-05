package us.movy.moondlc.mixin.render.accessor;

import net.minecraft.class_10017;
import net.minecraft.class_2561;
import net.minecraft.class_4587;
import net.minecraft.class_4597;
import org.spongepowered.asm.mixin.gen.Invoker;

public interface IEntityRendererAccessor<S extends class_10017> {
    @Invoker("renderLabelIfPresent")
    void callRenderLabelIfPresent(S var1, class_2561 var2, class_4587 var3, class_4597 var4, int var5);
}
