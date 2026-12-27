package us.m0vy.moondlc.m0vyguard;

import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.client.util.math.MatrixStack.Entry;

public final class Cls_150 {
    private static ThreadLocal id_2898 = ThreadLocal.withInitial(Cls_042::new);

    private Cls_150() {
    }

    private static String[] kyds7tv2wlgjr(String var0) {
        return var0.split("\u0005\u0019", -1);
    }

    private static int id_2899(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    public static boolean id_2900(CapesModule var0, MatrixStack var1, VertexConsumerProvider var2, int var3, PlayerEntityRenderState var4) {
        Cls_568 var5 = var0.id_2518(var4.id);
        Identifier var6 = var4.skinTextures.capeTexture();
        if (var5 != null && var6 != null) {
            Cls_042 var7 = (Cls_042)id_2898.get();
            Cls_151(var5, var7);
            var1.push();
            var1.translate(0.0F, 0.0F, 0.125F);
            var1.multiply(RotationAxis.POSITIVE_X.rotationDegrees(6.0F));
            var1.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(var4.field_53538 * 0.5F));
            var1.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(180.0F - var4.field_53538 * 0.5F));
            VertexConsumer var8 = var2.getBuffer(RenderLayer.getEntityCutoutNoCull(var6));
            Entry var9 = var1.peek();

            for (int var10 = 0; var10 < 16; var10++) {
                id_2901(var8, var9, var3, var7, var10);
            }

            var1.pop();
            return true;
        } else {
            return false;
        }
    }

    private static void id_2901(VertexConsumer var0, Entry var1, int var2, Cls_042 var3, int var4) {
        int var5 = var4;
        int var6 = var4 + 1;
        float var7 = var3.Cls_615[var5];
        float var8 = var3.Cls_615[var6];
        float var9 = var3.id_0997[var5];
        float var10 = var3.id_0997[var6];
        float var11 = var9 - 0.0625F;
        float var12 = var10 - 0.0625F;
        float var13 = 0.03125F * (var4 + 1);
        float var14 = var13 + 0.03125F;
        id_2902(var0, var1, 0.3125F, var7, var11, 0.171875F, var13, var2, 0.0F, var3.id_0998[var5], var3.id_0697[var5]);
        id_2902(var0, var1, -0.3125F, var7, var11, 0.015625F, var13, var2, 0.0F, var3.id_0998[var5], var3.id_0697[var5]);
        id_2902(var0, var1, -0.3125F, var8, var12, 0.015625F, var14, var2, 0.0F, var3.id_0998[var6], var3.id_0697[var6]);
        id_2902(var0, var1, 0.3125F, var8, var12, 0.171875F, var14, var2, 0.0F, var3.id_0998[var6], var3.id_0697[var6]);
        id_2902(var0, var1, 0.3125F, var7, var9, 0.1875F, var13, var2, 0.0F, -var3.id_0998[var5], -var3.id_0697[var5]);
        id_2902(var0, var1, 0.3125F, var8, var10, 0.1875F, var14, var2, 0.0F, -var3.id_0998[var6], -var3.id_0697[var6]);
        id_2902(var0, var1, -0.3125F, var8, var10, 0.34375F, var14, var2, 0.0F, -var3.id_0998[var6], -var3.id_0697[var6]);
        id_2902(var0, var1, -0.3125F, var7, var9, 0.34375F, var13, var2, 0.0F, -var3.id_0998[var5], -var3.id_0697[var5]);
        id_2902(var0, var1, -0.3125F, var8, var10, 0.0F, var14, var2, -1.0F, 0.0F, 0.0F);
        id_2902(var0, var1, -0.3125F, var8, var12, 0.015625F, var14, var2, -1.0F, 0.0F, 0.0F);
        id_2902(var0, var1, -0.3125F, var7, var11, 0.015625F, var13, var2, -1.0F, 0.0F, 0.0F);
        id_2902(var0, var1, -0.3125F, var7, var9, 0.0F, var13, var2, -1.0F, 0.0F, 0.0F);
        id_2902(var0, var1, 0.3125F, var8, var12, 0.171875F, var14, var2, 1.0F, 0.0F, 0.0F);
        id_2902(var0, var1, 0.3125F, var8, var10, 0.1875F, var14, var2, 1.0F, 0.0F, 0.0F);
        id_2902(var0, var1, 0.3125F, var7, var9, 0.1875F, var13, var2, 1.0F, 0.0F, 0.0F);
        id_2902(var0, var1, 0.3125F, var7, var11, 0.171875F, var13, var2, 1.0F, 0.0F, 0.0F);
        if (var4 == 0) {
            id_2902(var0, var1, 0.3125F, var7, var9, 0.171875F, 0.03125F, var2, 0.0F, -1.0F, 0.0F);
            id_2902(var0, var1, -0.3125F, var7, var9, 0.015625F, 0.03125F, var2, 0.0F, -1.0F, 0.0F);
            id_2902(var0, var1, -0.3125F, var7, var11, 0.015625F, 0.0F, var2, 0.0F, -1.0F, 0.0F);
            id_2902(var0, var1, 0.3125F, var7, var11, 0.171875F, 0.0F, var2, 0.0F, -1.0F, 0.0F);
        }

        if (var4 == 15) {
            id_2902(var0, var1, 0.3125F, var8, var12, 0.328125F, 0.0F, var2, 0.0F, 1.0F, 0.0F);
            id_2902(var0, var1, -0.3125F, var8, var12, 0.171875F, 0.0F, var2, 0.0F, 1.0F, 0.0F);
            id_2902(var0, var1, -0.3125F, var8, var10, 0.171875F, 0.03125F, var2, 0.0F, 1.0F, 0.0F);
            id_2902(var0, var1, 0.3125F, var8, var10, 0.328125F, 0.03125F, var2, 0.0F, 1.0F, 0.0F);
        }
    }

    private static void id_2902(
        VertexConsumer var0, Entry var1, float var2, float var3, float var4, float var5, float var6, int var7, float var8, float var9, float var10
    ) {
        var0.vertex(var1, var2, var3, var4)
            .color(255, id_2899(16711680, 16), 255, 255)
            .texture(var5, var6)
            .overlay(OverlayTexture.DEFAULT_UV)
            .light(var7)
            .normal(var1, var8, var9, var10);
    }

    private static void Cls_151(Cls_568 var0, Cls_042 var1) {
        for (int var2 = 0; var2 <= 16; var2++) {
            var1.Cls_615[var2] = var0.id_2904(var2);
            var1.id_0997[var2] = var0.id_1939(var2);
        }

        for (int var8 = 0; var8 <= 16; var8++) {
            int var3 = Math.max(0, var8 - 1);
            int var4 = Math.min(16, var8 + 1);
            float var5 = var1.Cls_615[var4] - var1.Cls_615[var3];
            float var6 = var1.id_0997[var4] - var1.id_0997[var3];
            float var7 = MathHelper.sqrt(var5 * var5 + var6 * var6);
            if (var7 < 1.0E-5F) {
                var1.id_0998[var8] = 0.0F;
                var1.id_0697[var8] = -1.0F;
            } else {
                var1.id_0998[var8] = var6 / var7;
                var1.id_0697[var8] = -var5 / var7;
            }
        }
    }
}
