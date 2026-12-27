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

public final class CapeRenderer {
    private static ThreadLocal threadLocal = ThreadLocal.withInitial(CapeSegmentBuffers::new);

    private CapeRenderer() {
    }

    public static boolean id_2900(CapesModule capesModule, MatrixStack matrices, VertexConsumerProvider vertexConsumers, int light, PlayerEntityRenderState state) {
        CapePhysics capePhysics = capesModule.computeCapePhysics(state.id);
        Identifier capeTexture = state.skinTextures.capeTexture();
        if (capePhysics != null && capeTexture != null) {
            CapeSegmentBuffers threadLocal2 = (CapeSegmentBuffers)threadLocal.get();
            Cls_151(capePhysics, threadLocal2);
            matrices.push();
            matrices.translate(0.0F, 0.0F, 0.125F);
            matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(6.0F));
            matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(state.field_53538 * 0.5F));
            matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(180.0F - state.field_53538 * 0.5F));
            VertexConsumer buffer = vertexConsumers.getBuffer(RenderLayer.getEntityCutoutNoCull(capeTexture));
            Entry entry = matrices.peek();

            for (int i = 0; i < 16; i++) {
                drawCapeSegmentBuffers(buffer, entry, light, threadLocal2, i);
            }

            matrices.pop();
            return true;
        } else {
            return false;
        }
    }

    private static void drawCapeSegmentBuffers(VertexConsumer consumer, Entry entry, int light, CapeSegmentBuffers threadLocal2, int i) {
        int i2 = i;
        int var6 = i + 1;
        float y = threadLocal2.Cls_615[i2];
        float y2 = threadLocal2.Cls_615[var6];
        float z3 = threadLocal2.id_0997[i2];
        float z4 = threadLocal2.id_0997[var6];
        float z = z3 - 0.0625F;
        float z2 = z4 - 0.0625F;
        float v = 0.03125F * (i + 1);
        float v2 = v + 0.03125F;
        vertex(consumer, entry, 0.3125F, y, z, 0.171875F, v, light, 0.0F, threadLocal2.id_0998[i2], threadLocal2.id_0697[i2]);
        vertex(consumer, entry, -0.3125F, y, z, 0.015625F, v, light, 0.0F, threadLocal2.id_0998[i2], threadLocal2.id_0697[i2]);
        vertex(consumer, entry, -0.3125F, y2, z2, 0.015625F, v2, light, 0.0F, threadLocal2.id_0998[var6], threadLocal2.id_0697[var6]);
        vertex(consumer, entry, 0.3125F, y2, z2, 0.171875F, v2, light, 0.0F, threadLocal2.id_0998[var6], threadLocal2.id_0697[var6]);
        vertex(consumer, entry, 0.3125F, y, z3, 0.1875F, v, light, 0.0F, -threadLocal2.id_0998[i2], -threadLocal2.id_0697[i2]);
        vertex(consumer, entry, 0.3125F, y2, z4, 0.1875F, v2, light, 0.0F, -threadLocal2.id_0998[var6], -threadLocal2.id_0697[var6]);
        vertex(consumer, entry, -0.3125F, y2, z4, 0.34375F, v2, light, 0.0F, -threadLocal2.id_0998[var6], -threadLocal2.id_0697[var6]);
        vertex(consumer, entry, -0.3125F, y, z3, 0.34375F, v, light, 0.0F, -threadLocal2.id_0998[i2], -threadLocal2.id_0697[i2]);
        vertex(consumer, entry, -0.3125F, y2, z4, 0.0F, v2, light, -1.0F, 0.0F, 0.0F);
        vertex(consumer, entry, -0.3125F, y2, z2, 0.015625F, v2, light, -1.0F, 0.0F, 0.0F);
        vertex(consumer, entry, -0.3125F, y, z, 0.015625F, v, light, -1.0F, 0.0F, 0.0F);
        vertex(consumer, entry, -0.3125F, y, z3, 0.0F, v, light, -1.0F, 0.0F, 0.0F);
        vertex(consumer, entry, 0.3125F, y2, z2, 0.171875F, v2, light, 1.0F, 0.0F, 0.0F);
        vertex(consumer, entry, 0.3125F, y2, z4, 0.1875F, v2, light, 1.0F, 0.0F, 0.0F);
        vertex(consumer, entry, 0.3125F, y, z3, 0.1875F, v, light, 1.0F, 0.0F, 0.0F);
        vertex(consumer, entry, 0.3125F, y, z, 0.171875F, v, light, 1.0F, 0.0F, 0.0F);
        if (i == 0) {
            vertex(consumer, entry, 0.3125F, y, z3, 0.171875F, 0.03125F, light, 0.0F, -1.0F, 0.0F);
            vertex(consumer, entry, -0.3125F, y, z3, 0.015625F, 0.03125F, light, 0.0F, -1.0F, 0.0F);
            vertex(consumer, entry, -0.3125F, y, z, 0.015625F, 0.0F, light, 0.0F, -1.0F, 0.0F);
            vertex(consumer, entry, 0.3125F, y, z, 0.171875F, 0.0F, light, 0.0F, -1.0F, 0.0F);
        }

        if (i == 15) {
            vertex(consumer, entry, 0.3125F, y2, z2, 0.328125F, 0.0F, light, 0.0F, 1.0F, 0.0F);
            vertex(consumer, entry, -0.3125F, y2, z2, 0.171875F, 0.0F, light, 0.0F, 1.0F, 0.0F);
            vertex(consumer, entry, -0.3125F, y2, z4, 0.171875F, 0.03125F, light, 0.0F, 1.0F, 0.0F);
            vertex(consumer, entry, 0.3125F, y2, z4, 0.328125F, 0.03125F, light, 0.0F, 1.0F, 0.0F);
        }
    }

    private static void vertex(
        VertexConsumer consumer, Entry entry, float x, float y, float z, float u, float v, int light, float normalX, float normalY, float normalZ
    ) {
        consumer.vertex(entry, x, y, z)
            .color(255, 255, 255, 255)
            .texture(u, v)
            .overlay(OverlayTexture.DEFAULT_UV)
            .light(light)
            .normal(entry, normalX, normalY, normalZ);
    }

    private static void Cls_151(CapePhysics capePhysics, CapeSegmentBuffers threadLocal2) {
        for (int i = 0; i <= 16; i++) {
            threadLocal2.Cls_615[i] = capePhysics.id_2904(i);
            threadLocal2.id_0997[i] = capePhysics.id_1939(i);
        }

        for (int i = 0; i <= 16; i++) {
            int var3 = Math.max(0, i - 1);
            int var4 = Math.min(16, i + 1);
            float var5 = threadLocal2.Cls_615[var4] - threadLocal2.Cls_615[var3];
            float var6 = threadLocal2.id_0997[var4] - threadLocal2.id_0997[var3];
            float var7 = MathHelper.sqrt(var5 * var5 + var6 * var6);
            if (var7 < 1.0E-5F) {
                threadLocal2.id_0998[i] = 0.0F;
                threadLocal2.id_0697[i] = -1.0F;
            } else {
                threadLocal2.id_0998[i] = var6 / var7;
                threadLocal2.id_0697[i] = -var5 / var7;
            }
        }
    }
}
