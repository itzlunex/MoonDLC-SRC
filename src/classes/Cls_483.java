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

public class Cls_483 {
    private static final Cls_603 id_8292 = null;

    public void id_1888(MatrixStack var1, float var2, float var3, float var4, float var5, float var6, float var7, Color var8) {
        this.id_8293(var1, var2, var3, var4, var5, new Vector4f(var6, var6, var6, var6), var7, var8);
    }

    public void id_8293(MatrixStack var1, float var2, float var3, float var4, float var5, Vector4f var6, float var7, Color var8) {
        Matrix4f var9 = var1.peek().getPositionMatrix();
        float var10 = 0.8F;
        float var11 = -var10 / 2.0F + var10 * 2.0F;
        float var12 = var10 / 2.0F + var10;
        float var13 = var2 - var11 / 2.0F;
        float var14 = var3 - var12 / 2.0F;
        float var15 = var4 + var11;
        float var16 = var5 + var12;
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableCull();
        ShaderProgram var17 = id_8292 != null ? id_8292.id_2890() : null;
        if (var17 == null || id_8292.id_2891("uSize") == null) {
            RenderSystem.enableCull();
            RenderSystem.disableBlend();
            us.movy.moondlc.RenderFallback.drawRoundedBorder(var9, var2, var3, var4, var5, var7, var6.x, var6.y, var6.w, var6.z, var8.getRGB());
        } else {
            id_8292.id_2891("uSize").set(var4, var5);
            id_8292.id_2891("uRadius").set(var6.x, var6.z, var6.w, var6.y);
            id_8292.id_2891("uSmoothness").set(var10);
            id_8292.id_2891("uThickness").set(var7);
            int var18 = var8.getRGB();
            BufferBuilder var19 = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_COLOR);
            var19.vertex(var9, var13, var14, 0.0F).color(var18);
            var19.vertex(var9, var13, var14 + var16, 0.0F).color(var18);
            var19.vertex(var9, var13 + var15, var14 + var16, 0.0F).color(var18);
            var19.vertex(var9, var13 + var15, var14, 0.0F).color(var18);
            BufferRenderer.drawWithGlobalProgram(var19.end());
            RenderSystem.setShader(ShaderProgramKeys.POSITION_TEX_COLOR);
            RenderSystem.enableCull();
            RenderSystem.disableBlend();
        }
    }
}
