package us.movy.moondlc.mixin.render.accessor;

import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import net.minecraft.client.render.entity.feature.FeatureRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.render.entity.model.EntityModel;
import org.spongepowered.asm.mixin.gen.Invoker;

public interface ILivingEntityRendererAccessor<S extends LivingEntityRenderState, M extends EntityModel<? super S>> {
    @Invoker("addFeature")
    boolean callAddFeature(FeatureRenderer<S, M> var1);

    @Invoker("setupTransforms")
    void callSetupTransforms(LivingEntityRenderState var1, MatrixStack var2, float var3, float var4);

    @Invoker("scale")
    void callScale(LivingEntityRenderState var1, MatrixStack var2);
}
