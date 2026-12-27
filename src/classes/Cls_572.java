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

public class Cls_572 {
    private final ModelPart id_4501 = id_9189();
    private final ModelPart id_9190 = this.id_4501.getChild("santa_hat");

    private static String[] nce34vf73k5d(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    public void id_0176(MatrixStack var1, VertexConsumerProvider var2, int var3, Identifier var4) {
        VertexConsumer var5 = var2.getBuffer(RenderLayer.getEntityCutoutNoCull(var4));
        this.id_4501.render(var1, var5, var3, OverlayTexture.DEFAULT_UV);
    }

    private static ModelPart id_9189() {
        ModelData var0 = new ModelData();
        ModelPartData var1 = var0.getRoot();
        ModelPartData var2 = var1.addChild("santa_hat", ModelPartBuilder.create(), ModelTransform.of(0.0F, 0.0F, 0.0F, 0.0F, -1.5707964F, 0.0F));
        var2.addChild(
            "sant_hat_top2",
            ModelPartBuilder.create().uv(0, 0).cuboid(-0.5F, 2.0F, -1.5F, 3.0F, 3.0F, 3.0F),
            ModelTransform.of(0.53024F, 10.61642F, 0.0F, 0.0F, 0.0F, -1.0471976F)
        );
        var2.addChild(
            "sant_hat_top1",
            ModelPartBuilder.create().uv(0, 0).cuboid(-3.0F, -1.0F, -3.0F, 6.0F, 4.0F, 6.0F),
            ModelTransform.of(1.03024F, 9.75039F, 0.0F, 0.0F, 0.0F, -0.87266463F)
        );
        var2.addChild(
            "santa_hat_top0",
            ModelPartBuilder.create().uv(0, 0).cuboid(-4.0F, -1.0F, -4.0F, 9.0F, 3.0F, 8.0F),
            ModelTransform.of(0.2892F, 8.72718F, 0.0F, 0.0F, 0.0F, -0.34906584F)
        );
        var2.addChild(
            "sant_hat_top3",
            ModelPartBuilder.create().uv(0, 16).cuboid(-0.90192F, -1.83013F, -2.0F, 4.0F, 4.0F, 4.0F),
            ModelTransform.of(5.78024F, 12.11642F, 0.0F, 0.0F, 0.0F, 0.2617994F)
        );
        var2.addChild(
            "santa_hat_base",
            ModelPartBuilder.create().uv(0, 16).cuboid(-4.5F, -3.0F, -4.5F, 10.0F, 4.0F, 9.0F, new Dilation(0.1F)),
            ModelTransform.of(0.2892F, 8.72718F, 0.0F, 0.0F, 0.0F, -0.2617994F)
        );
        return var1.createPart(64, 32);
    }
}
