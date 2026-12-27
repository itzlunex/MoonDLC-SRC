package us.m0vy.moondlc.m0vyguard;

import net.minecraft.client.render.RenderLayer;
import net.minecraft.util.Identifier;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.model.ModelTransform;
import net.minecraft.client.model.Dilation;
import net.minecraft.client.model.ModelPartBuilder;
import net.minecraft.client.model.ModelData;
import net.minecraft.client.model.ModelPartData;
import net.minecraft.client.model.ModelPart;

public class SantaHatModel {
    private final ModelPart modelPart = getModelPart();
    private final ModelPart santaHatPart = this.modelPart.getChild("santa_hat");

    public void drawVertexConsumerProvider(MatrixStack matrices, VertexConsumerProvider vertexConsumerProvider, int light, Identifier texture) {
        VertexConsumer buffer = vertexConsumerProvider.getBuffer(RenderLayer.getEntityCutoutNoCull(texture));
        this.modelPart.render(matrices, buffer, light, OverlayTexture.DEFAULT_UV);
    }

    private static ModelPart getModelPart() {
        ModelData modelData = new ModelData();
        ModelPartData root = modelData.getRoot();
        ModelPartData santaHatData = root.addChild("santa_hat", ModelPartBuilder.create(), ModelTransform.of(0.0F, 0.0F, 0.0F, 0.0F, -1.5707964F, 0.0F));
        santaHatData.addChild(
            "sant_hat_top2",
            ModelPartBuilder.create().uv(0, 0).cuboid(-0.5F, 2.0F, -1.5F, 3.0F, 3.0F, 3.0F),
            ModelTransform.of(0.53024F, 10.61642F, 0.0F, 0.0F, 0.0F, -1.0471976F)
        );
        santaHatData.addChild(
            "sant_hat_top1",
            ModelPartBuilder.create().uv(0, 0).cuboid(-3.0F, -1.0F, -3.0F, 6.0F, 4.0F, 6.0F),
            ModelTransform.of(1.03024F, 9.75039F, 0.0F, 0.0F, 0.0F, -0.87266463F)
        );
        santaHatData.addChild(
            "santa_hat_top0",
            ModelPartBuilder.create().uv(0, 0).cuboid(-4.0F, -1.0F, -4.0F, 9.0F, 3.0F, 8.0F),
            ModelTransform.of(0.2892F, 8.72718F, 0.0F, 0.0F, 0.0F, -0.34906584F)
        );
        santaHatData.addChild(
            "sant_hat_top3",
            ModelPartBuilder.create().uv(0, 16).cuboid(-0.90192F, -1.83013F, -2.0F, 4.0F, 4.0F, 4.0F),
            ModelTransform.of(5.78024F, 12.11642F, 0.0F, 0.0F, 0.0F, 0.2617994F)
        );
        santaHatData.addChild(
            "santa_hat_base",
            ModelPartBuilder.create().uv(0, 16).cuboid(-4.5F, -3.0F, -4.5F, 10.0F, 4.0F, 9.0F, new Dilation(0.1F)),
            ModelTransform.of(0.2892F, 8.72718F, 0.0F, 0.0F, 0.0F, -0.2617994F)
        );
        return root.createPart(64, 32);
    }
}
