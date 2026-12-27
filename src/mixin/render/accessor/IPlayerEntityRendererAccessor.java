package us.movy.moondlc.mixin.render.accessor;

import net.minecraft.util.Identifier;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.render.VertexConsumerProvider;
import org.spongepowered.asm.mixin.gen.Invoker;

public interface IPlayerEntityRendererAccessor {
    @Invoker("renderLeftArm")
    void callRenderLeftArm(MatrixStack var1, VertexConsumerProvider var2, int var3, Identifier var4, boolean var5);

    @Invoker("renderRightArm")
    void callRenderRightArm(MatrixStack var1, VertexConsumerProvider var2, int var3, Identifier var4, boolean var5);
}
