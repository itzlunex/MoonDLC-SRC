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

public class OutlineRenderer {
    private static final ShaderHandle SHADER_HANDLE = null;

    public void drawRoundedBorder(MatrixStack matrices, float x, float y, float w, float h, float radius, float thickness, Color themeColor) {
        this.drawRoundedBorder(matrices, x, y, w, h, new Vector4f(radius, radius, radius, radius), thickness, themeColor);
    }

    public void drawRoundedBorder(MatrixStack matrices, float x, float y, float w, float h, Vector4f vector4f, float thickness, Color themeColor) {
        Matrix4f matrix = matrices.peek().getPositionMatrix();
        float var10 = 0.8F;
        float var11 = -var10 / 2.0F + var10 * 2.0F;
        float var12 = var10 / 2.0F + var10;
        float x2 = x - var11 / 2.0F;
        float y2 = y - var12 / 2.0F;
        float var15 = w + var11;
        float var16 = h + var12;
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableCull();
        ShaderProgram shaderProgram = SHADER_HANDLE != null ? SHADER_HANDLE.getShaderProgram() : null;
        if (shaderProgram == null || SHADER_HANDLE.getUniform("uSize") == null) {
            RenderSystem.enableCull();
            RenderSystem.disableBlend();
            us.movy.moondlc.RenderFallback.drawRoundedBorder(matrix, x, y, w, h, thickness, vector4f.x, vector4f.y, vector4f.w, vector4f.z, themeColor.getRGB());
        } else {
            SHADER_HANDLE.getUniform("uSize").set(w, h);
            SHADER_HANDLE.getUniform("uRadius").set(vector4f.x, vector4f.z, vector4f.w, vector4f.y);
            SHADER_HANDLE.getUniform("uSmoothness").set(var10);
            SHADER_HANDLE.getUniform("uThickness").set(thickness);
            int argb = themeColor.getRGB();
            BufferBuilder buffer = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_COLOR);
            buffer.vertex(matrix, x2, y2, 0.0F).color(argb);
            buffer.vertex(matrix, x2, y2 + var16, 0.0F).color(argb);
            buffer.vertex(matrix, x2 + var15, y2 + var16, 0.0F).color(argb);
            buffer.vertex(matrix, x2 + var15, y2, 0.0F).color(argb);
            BufferRenderer.drawWithGlobalProgram(buffer.end());
            RenderSystem.setShader(ShaderProgramKeys.POSITION_TEX_COLOR);
            RenderSystem.enableCull();
            RenderSystem.disableBlend();
        }
    }
}
