package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.platform.GlStateManager.DstFactor;
import com.mojang.blaze3d.platform.GlStateManager.SrcFactor;
import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import net.minecraft.client.gl.ShaderProgramKeys;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.render.VertexFormat.DrawMode;
import org.joml.Matrix4f;
import org.joml.Quaternionf;

public class Cls_073 extends Cls_493 {
    private float Cls_789 = 0.0F;
    private float Cls_287 = 0.0F;

    private void Cls_626(BufferBuilder var1, MatrixStack var2, float var3, float var4, float var5, float var6, int var7, float var8, float var9, float var10) {
        var2.push();
        var2.translate(var3, var4, var5);
        var2.multiply(new Quaternionf().rotationY((float)Math.toRadians(var9)));
        var2.multiply(new Quaternionf().rotationX((float)Math.toRadians(var10)));
        Matrix4f var11 = var2.peek().getPositionMatrix();
        int var12 = var7 >> 16 & 0xFF;
        int var13 = var7 >> 8 & 0xFF;
        int var14 = var7 & 0xFF;
        int var15 = (int)((var7 >> 24 & 0xFF) * var8);
        float var16 = var6 / 2.0F;
        this.id_1492(var1, var11, -var16, -var16, var16, var16, -var16, var16, var16, var16, var16, -var16, var16, var16, var12, var13, var14, var15);
        this.id_1492(
            var1,
            var11,
            -var16,
            -var16,
            -var16,
            -var16,
            var16,
            -var16,
            var16,
            var16,
            -var16,
            var16,
            -var16,
            -var16,
            (int)(var12 * 0.9),
            (int)(var13 * 0.9),
            (int)(var14 * 0.9),
            var15
        );
        this.id_1492(
            var1,
            var11,
            -var16,
            -var16,
            -var16,
            -var16,
            -var16,
            var16,
            -var16,
            var16,
            var16,
            -var16,
            var16,
            -var16,
            (int)(var12 * 0.8),
            (int)(var13 * 0.8),
            (int)(var14 * 0.8),
            var15
        );
        this.id_1492(
            var1,
            var11,
            var16,
            -var16,
            -var16,
            var16,
            var16,
            -var16,
            var16,
            var16,
            var16,
            var16,
            -var16,
            var16,
            (int)(var12 * 0.8),
            (int)(var13 * 0.8),
            (int)(var14 * 0.8),
            var15
        );
        this.id_1492(
            var1,
            var11,
            -var16,
            var16,
            -var16,
            -var16,
            var16,
            var16,
            var16,
            var16,
            var16,
            var16,
            var16,
            -var16,
            (int)Math.min(255.0, var12 * 1.1),
            (int)Math.min(255.0, var13 * 1.1),
            (int)Math.min(255.0, var14 * 1.1),
            var15
        );
        this.id_1492(
            var1,
            var11,
            -var16,
            -var16,
            -var16,
            var16,
            -var16,
            -var16,
            var16,
            -var16,
            var16,
            -var16,
            -var16,
            var16,
            (int)(var12 * 0.7),
            (int)(var13 * 0.7),
            (int)(var14 * 0.7),
            var15
        );
        var2.pop();
    }

    @Override
    public void id_0448() {
    }

    @Override
    public void Cls_562(Cls_657 var1) {
        if (this.id_1493() != null && !(this.id_1494() <= 0.0F)) {
            LivingEntity var2 = this.id_1493();
            TargetEspModule var3 = TargetEspModule.Cls_479();
            float var4 = var3.id_1495().id_0175();
            float var5 = var3.id_1496().id_0175();
            float var6 = var3.id_1497().id_0175();
            float var7 = var3.id_1498().id_0175();
            float var8 = var3.id_1499().id_0175();
            this.Cls_789 += var6;
            this.Cls_287 += var6 * 0.375F;
            MatrixStack var9 = var1.id_0335();
            float var10 = var1.id_0333();
            Vec3d var11 = this.id_1500(var2);
            Vec3d var12 = mc.gameRenderer.getCamera().getPos();
            Vec3d var13 = var11.subtract(var12);
            var9.push();
            var9.translate(var13.x, var13.y, var13.z);
            RenderSystem.enableBlend();
            RenderSystem.blendFuncSeparate(SrcFactor.SRC_ALPHA, DstFactor.ONE, SrcFactor.ONE, DstFactor.ZERO);
            RenderSystem.disableCull();
            RenderSystem.disableDepthTest();
            RenderSystem.depthMask(false);
            RenderSystem.setShader(ShaderProgramKeys.POSITION_COLOR);
            int var14 = (int)var4;
            float var15 = this.id_1501(var10);
            float var16 = var5 * var15;
            float var17 = (mc.player.age + var10) * 0.15F;
            float var18 = var2.getHeight();
            float var19 = var2.getWidth();
            float var20 = var19 * 0.5F;
            int var21 = this.id_1502(var2).getRGB();
            float var22 = this.id_1494();
            Tessellator var23 = Tessellator.getInstance();
            BufferBuilder var24 = var23.begin(DrawMode.TRIANGLES, VertexFormats.POSITION_COLOR);

            for (int var25 = 0; var25 < var14; var25++) {
                float var26 = (float)Math.sin(var25 * 1.7F + 0.3F) * 0.5F + 0.5F;
                float var27 = (float)Math.cos(var25 * 2.3F + 0.7F) * 0.5F + 0.5F;
                float var28 = (float)Math.sin(var25 * 3.1F + 1.1F) * 0.5F + 0.5F;
                float var29 = var25 * (360.0F / var14) + var26 * 12.0F;
                float var30 = (var17 + mc.player.age) * var7 + var29;
                float var31 = (var20 + 0.25F + var28 * 0.15F) * var8 * var15;
                float var32 = var31 * (float)Math.cos(Math.toRadians(var30));
                float var33 = var31 * (float)Math.sin(Math.toRadians(var30));
                float var34 = (float)Math.sin(var17 * 0.05F + var25 * 0.3F) * 0.1F;
                float var35 = var27 * var18 * 1.05F + var34;
                this.Cls_626(var24, var9, var32, var35, var33, var16, var21, var22 * 0.5F, this.Cls_789, this.Cls_287);
            }

            BufferRenderer.drawWithGlobalProgram(var24.end());
            RenderSystem.defaultBlendFunc();
            RenderSystem.depthMask(true);
            RenderSystem.enableDepthTest();
            RenderSystem.enableCull();
            var9.pop();
        }
    }

    private void id_1492(
        BufferBuilder var1,
        Matrix4f var2,
        float var3,
        float var4,
        float var5,
        float var6,
        float var7,
        float var8,
        float var9,
        float var10,
        float var11,
        float var12,
        float var13,
        float var14,
        int var15,
        int var16,
        int var17,
        int var18
    ) {
        var1.vertex(var2, var3, var4, var5).color(var15, var16, var17, var18);
        var1.vertex(var2, var6, var7, var8).color(var15, var16, var17, var18);
        var1.vertex(var2, var9, var10, var11).color(var15, var16, var17, var18);
        var1.vertex(var2, var3, var4, var5).color(var15, var16, var17, var18);
        var1.vertex(var2, var9, var10, var11).color(var15, var16, var17, var18);
        var1.vertex(var2, var12, var13, var14).color(var15, var16, var17, var18);
    }

    private static String[] j7rzlx02d5c34y(String var0) {
        return var0.split("\u0004\u0018", -1);
    }

    private Color id_1502(LivingEntity var1) {
        Color var2 = id_1504().id_1505();
        if (var1.hurtTime > 0) {
            Color var3 = new Color(
                id_1506(-528880116) ^ 813145848, 50, 50, 255
            );
            float var4 = var1.hurtTime / 10.0F;
            int var5 = (int)(var3.getRed() * var4 + var2.getRed() * (1.0F - var4));
            int var6 = (int)(var3.getGreen() * var4 + var2.getGreen() * (1.0F - var4));
            int var7 = (int)(id_1507(var3) * var4 + var2.getBlue() * (1.0F - var4));
            return new Color(var5, var6, var7, 255);
        } else {
            return var2;
        }
    }

    private static TargetEspModule id_1504() {
        return TargetEspModule.Cls_479();
    }

    private static int id_1507(Color var0) {
        return var0.getBlue();
    }

    private static String[] id_1509(String var0) {
        return var0.split("\u0001\u0015", -1);
    }

    private static int id_1506(int var0) {
        return Integer.reverse(var0);
    }
}
