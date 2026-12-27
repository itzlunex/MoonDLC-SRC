package us.movy.moondlc.mixin.render.accessor;

import net.minecraft.client.render.entity.state.EntityRenderState;
import net.minecraft.text.Text;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.render.VertexConsumerProvider;
import org.spongepowered.asm.mixin.gen.Invoker;

public interface IEntityRendererAccessor<S extends EntityRenderState> {
    @Invoker("renderLabelIfPresent")
    void callRenderLabelIfPresent(S var1, Text text, MatrixStack matrices, VertexConsumerProvider vertexConsumerProvider, int var5);
}
