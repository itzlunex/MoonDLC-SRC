package us.movy.moondlc.mixin.render.accessor;

import net.minecraft.class_10042;
import net.minecraft.class_3887;
import net.minecraft.class_4587;
import net.minecraft.class_583;
import org.spongepowered.asm.mixin.gen.Invoker;

public interface ILivingEntityRendererAccessor<S extends class_10042, M extends class_583<? super S>> {
    @Invoker("addFeature")
    boolean callAddFeature(class_3887<S, M> var1);

    @Invoker("setupTransforms")
    void callSetupTransforms(class_10042 var1, class_4587 var2, float var3, float var4);

    @Invoker("scale")
    void callScale(class_10042 var1, class_4587 var2);
}
