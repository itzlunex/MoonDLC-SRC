package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import net.minecraft.client.gl.ShaderProgramKeys;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.gl.ShaderProgram;
import net.minecraft.client.render.VertexFormat.DrawMode;
import org.joml.Matrix4f;
import org.joml.Vector4f;

public class Cls_205 {
    private static final Cls_603 id_4073 = null;

    public void id_4074(MatrixStack var1, float var2, float var3, float var4, float var5, Color var6, float var7) {
        Matrix4f var8 = var1.peek().getPositionMatrix();
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableCull();
        float var9 = (float)Math.atan2(var5 - var3, var4 - var2);
        float var10 = var7 / 2.0F;
        float var11 = (float)Math.sin(var9) * var10;
        float var12 = (float)Math.cos(var9) * var10;
        int var13 = var6.getRGB();
        RenderSystem.setShader(ShaderProgramKeys.POSITION_COLOR);
        BufferBuilder var14 = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_COLOR);
        var14.vertex(var8, var2 - var11, var3 + var12, 0.0F).color(var13);
        var14.vertex(var8, var2 + var11, var3 - var12, 0.0F).color(var13);
        var14.vertex(var8, var4 + var11, var5 - var12, 0.0F).color(var13);
        var14.vertex(var8, var4 - var11, var5 + var12, 0.0F).color(var13);
        BufferRenderer.drawWithGlobalProgram(var14.end());
        RenderSystem.enableCull();
        RenderSystem.disableBlend();
    }

    public void id_1790(MatrixStack var1, float var2, float var3, float var4, float var5, float var6, Color var7) {
        this.Cls_207(var1, var2, var3, var4, var5, new Vector4f(var6, var6, var6, var6), var7);
    }

    public void Cls_207(MatrixStack var1, float var2, float var3, float var4, float var5, Vector4f var6, Color var7) {
        Matrix4f var8 = var1.peek().getPositionMatrix();
        float var9 = 0.8F;
        float var10 = -var9 / 2.0F + var9 * 2.0F;
        float var11 = var9 / 2.0F + var9;
        float var12 = var2 - var10 / 2.0F;
        float var13 = var3 - var11 / 2.0F;
        float var14 = var4 + var10;
        float var15 = var5 + var11;
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableCull();
        ShaderProgram var16 = id_4073 != null ? id_4073.id_2890() : null;
        if (var16 == null || id_4073.id_2891("uSize") == null) {
            RenderSystem.enableCull();
            RenderSystem.disableBlend();
            us.movy.moondlc.RenderFallback.fillRoundedRect(var8, var2, var3, var4, var5, var6.x, var6.y, var6.w, var6.z, var7.getRGB());
        } else {
            id_4073.id_2891("uSize").set(var4, var5);
            id_4073.id_2891("uRadius").set(var6.x, var6.z, var6.w, var6.y);
            id_4073.id_2891("uSmoothness").set(var9);
            float var17 = 0.0F;
            int var18 = var7.getRGB();
            BufferBuilder var19 = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_COLOR);
            var19.vertex(var8, var12, var13, var17).color(var18);
            var19.vertex(var8, var12, var13 + var15, var17).color(var18);
            var19.vertex(var8, var12 + var14, var13 + var15, var17).color(var18);
            var19.vertex(var8, var12 + var14, var13, var17).color(var18);
            BufferRenderer.drawWithGlobalProgram(var19.end());
            RenderSystem.setShader(ShaderProgramKeys.POSITION_TEX_COLOR);
            RenderSystem.enableCull();
            RenderSystem.disableBlend();
        }
    }
}
