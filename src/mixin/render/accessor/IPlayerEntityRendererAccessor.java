package us.movy.moondlc.mixin.render.accessor;

import net.minecraft.util.Identifier;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.render.VertexConsumerProvider;
import org.spongepowered.asm.mixin.gen.Invoker;

public interface IPlayerEntityRendererAccessor {
    @Invoker("renderLeftArm")
    void callRenderLeftArm(MatrixStack matrices, VertexConsumerProvider vertexConsumerProvider, int var3, Identifier identifier, boolean var5);

    @Invoker("renderRightArm")
    void callRenderRightArm(MatrixStack matrices, VertexConsumerProvider vertexConsumerProvider, int var3, Identifier identifier, boolean var5);
}
