package us.movy.moondlc.mixin.render.accessor;

import net.minecraft.class_2960;
import net.minecraft.class_4587;
import net.minecraft.class_4597;
import org.spongepowered.asm.mixin.gen.Invoker;

public interface IPlayerEntityRendererAccessor {
    @Invoker("renderLeftArm")
    void callRenderLeftArm(class_4587 var1, class_4597 var2, int var3, class_2960 var4, boolean var5);

    @Invoker("renderRightArm")
    void callRenderRightArm(class_4587 var1, class_4597 var2, int var3, class_2960 var4, boolean var5);
}
