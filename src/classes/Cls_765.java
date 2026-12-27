package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import net.minecraft.client.gl.ShaderProgramKeys;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.gl.ShaderProgram;
import net.minecraft.client.render.VertexFormat.DrawMode;
import org.joml.Matrix4f;
import org.joml.Vector4f;

public class Cls_765 implements Cls_595 {
    private static final Cls_603 id_11014 = null;

    public void id_11015(MatrixStack var1, float var2, float var3, float var4, float var5, float var6, Color var7, float var8) {
        this.id_9364(var1, var2, var3, var4, var5, new Vector4f(var6, var6, var6, var6), var7, var7, var7, var7, var8);
    }

    public void id_11016(MatrixStack var1, float var2, float var3, float var4, float var5, Vector4f var6, Color var7) {
        this.id_9364(var1, var2, var3, var4, var5, var6, var7, var7, var7, var7, HUDModule.id_1884() ? 1.0F : HUDModule.id_4120());
    }

    public void id_11017(MatrixStack var1, float var2, float var3, float var4, float var5, Vector4f var6, Color var7, Color var8, Color var9, Color var10) {
        this.id_9364(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, HUDModule.id_1884() ? 1.0F : HUDModule.id_4120());
    }

    public void id_1886(MatrixStack var1, float var2, float var3, float var4, float var5, float var6, Color var7) {
        this.id_11015(var1, var2, var3, var4, var5, var6, var7, HUDModule.id_1884() ? 1.0F : HUDModule.id_4120());
    }

    public void id_9364(
        MatrixStack var1, float var2, float var3, float var4, float var5, Vector4f var6, Color var7, Color var8, Color var9, Color var10, float var11
    ) {
        float var12 = 0.0F;
        float[] var13 = Cls_117.id_2409(var7);
        float var14 = var13[3];
        Matrix4f var15 = var1.peek().getPositionMatrix();
        Framebuffer var16 = MinecraftClient.getInstance().getFramebuffer();
        if ((var11 != 1.0F || HUDModule.id_1884()) && !Cls_817.id_9759.isEmpty()) {
            var16 = (Framebuffer)Cls_817.id_9759.getFirst();
        }

        float var17 = 0.5F;
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableCull();
        RenderSystem.setShaderTexture(0, var16.getColorAttachment());
        ShaderProgram var18 = id_11014 != null ? id_11014.id_2890() : null;
        if (var18 == null || id_11014.id_2891("Size") == null) {
            RenderSystem.enableCull();
            RenderSystem.disableBlend();
        } else {
            id_11014.id_2891("Size").set(var4, var5);
            id_11014.id_2891("Radius").set(var6.x, var6.z, var6.w, var6.y);
            id_11014.id_2891("Smoothness").set(var17);
            id_11014.id_2891("CornerSmoothness").set(2.0F);
            id_11014.id_2891("GlobalAlpha").set(var14 * var11);
            id_11014.id_2891("FresnelPower").set(50.0F * var11);
            id_11014.id_2891("FresnelColor").set(var13[0], var13[1], var13[2]);
            id_11014.id_2891("FresnelAlpha").set(1.0F);
            id_11014.id_2891("BaseAlpha").set(var14);
            id_11014.id_2891("FresnelInvert").set(1);
            id_11014.id_2891("FresnelMix").set(0.0F);
            id_11014.id_2891("DistortStrength").set(0.08F);
            Vector4f var19 = new Vector4f(var2, var3, 0.0F, 1.0F);
            var19.mul(var15);
            Vector4f var20 = new Vector4f(var2 + var4, var3 + var5, 0.0F, 1.0F);
            var20.mul(var15);
            int var21 = MinecraftClient.getInstance().getWindow().getScaledWidth();
            int var22 = MinecraftClient.getInstance().getWindow().getScaledHeight();
            float var23 = var19.x() / var21;
            float var24 = var20.x() / var21;
            float var25 = 1.0F - var19.y() / var22;
            float var26 = 1.0F - var20.y() / var22;
            id_11014.id_2891("TextureBounds").set(Math.min(var23, var24), Math.max(var23, var24), Math.min(var26, var25), Math.max(var26, var25));
            BufferBuilder var27 = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
            var27.vertex(var15, var2, var3, var12).texture(var23, var25).color(var7.getRGB());
            var27.vertex(var15, var2, var3 + var5, var12).texture(var23, var26).color(var9.getRGB());
            var27.vertex(var15, var2 + var4, var3 + var5, var12).texture(var24, var26).color(var10.getRGB());
            var27.vertex(var15, var2 + var4, var3, var12).texture(var24, var25).color(var8.getRGB());
            BufferRenderer.drawWithGlobalProgram(var27.end());
            RenderSystem.setShaderTexture(0, 0);
            RenderSystem.setShader(ShaderProgramKeys.POSITION_TEX_COLOR);
            RenderSystem.enableCull();
            RenderSystem.disableBlend();
        }
    }
}
