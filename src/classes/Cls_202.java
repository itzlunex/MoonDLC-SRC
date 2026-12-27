package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.platform.GlStateManager.DstFactor;
import com.mojang.blaze3d.platform.GlStateManager.SrcFactor;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.gl.ShaderProgramKeys;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.render.Camera;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.render.VertexFormat.DrawMode;
import org.joml.Matrix4f;

public class Cls_202 extends Cls_493 {
    @Override
    public void id_0448() {
    }

    @Override
    public void Cls_562(Cls_657 var1) {
        if (this.id_4034() && id_4035 != null) {
            TargetEspModule var2 = TargetEspModule.Cls_479();
            Camera var3 = mc.gameRenderer.getCamera();
            double var4 = Cls_493.id_4036() - var3.getPos().x;
            double var6 = Cls_493.id_4037() - var3.getPos().z;
            float var8 = var2.id_4038().id_0175();
            float var9 = var2.id_4039().id_0175();
            float var10 = id_4035.getHeight() * var9;
            double var11 = Math.sin(System.currentTimeMillis() / (400.0 / Math.max(var8, 0.1F)));
            double var13 = Cls_493.id_4040() - var3.getPos().y + Math.min(var11 + 0.95, var10);
            RenderSystem.disableDepthTest();
            RenderSystem.disableCull();
            RenderSystem.enableBlend();
            RenderSystem.blendFunc(SrcFactor.SRC_ALPHA, DstFactor.ONE);
            RenderSystem.setShader(ShaderProgramKeys.POSITION_COLOR);
            MatrixStack var15 = var1.id_0335();
            Matrix4f var16 = var15.peek().getPositionMatrix();
            BufferBuilder var17 = Tessellator.getInstance().begin(DrawMode.TRIANGLE_STRIP, VertexFormats.POSITION_COLOR);
            int var18 = var2.id_4041(255).getRGB();
            float var19 = (var18 >> 16 & 0xFF) / 255.0F;
            float var20 = (var18 >> 8 & 0xFF) / 255.0F;
            float var21 = (var18 & 0xFF) / 255.0F;
            float var22 = (float)id_4042.id_1127() * var2.id_4043().id_0175();
            float var23 = this.id_1501(var1.id_0333());
            float var24 = id_4035.getWidth() * var2.id_4044().id_0175() * var23;
            float var25 = var2.Cls_399().id_0175() * var23;

            for (float var26 = 0.0F; var26 <= 6.440264939859076; var26 = (float)(var26 + 0.15707963267948966)) {
                double var27 = var4 + var24 * Math.cos(var26);
                double var29 = var6 + var24 * Math.sin(var26);
                var17.vertex(var16, (float)var27, (float)(var13 - Math.cos(System.currentTimeMillis() / 400.0) / (2.0 / var25)), (float)var29)
                    .color(var19, var20, var21, 0.01F * var22);
                var17.vertex(var16, (float)var27, (float)var13, (float)var29).color(var19, var20, var21, var22);
            }

            BufferRenderer.drawWithGlobalProgram(var17.end());
            RenderSystem.enableDepthTest();
            RenderSystem.blendFunc(SrcFactor.SRC_ALPHA, DstFactor.ONE_MINUS_SRC_ALPHA);
            RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
        }
    }

    private static String[] oa0lz20z(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }
}
