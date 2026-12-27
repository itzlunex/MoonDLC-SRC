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

public class GradientOutlineRenderer implements ClientHolder {
    private static final ShaderHandle SHADER_HANDLE = null;

    public void addQuad(MatrixStack matrices, float x, float y, float w, float h, Vector4f vector4f, Color color, Color color2, Color color22, Color color3) {
        Matrix4f matrix = matrices.peek().getPositionMatrix();
        float z = 0.0F;
        float var13 = 1.0F;
        float var14 = -var13 / 2.0F + var13 * 2.0F;
        float var15 = var13 / 2.0F + var13;
        float x2 = x - var14 / 2.0F;
        float y2 = y - var15 / 2.0F;
        float var18 = w + var14;
        float var19 = h + var15;
        float[] values = ColorUtil.toFloatArray(color);
        float[] values2 = ColorUtil.toFloatArray(color22);
        float[] values3 = ColorUtil.toFloatArray(color3);
        float[] values4 = ColorUtil.toFloatArray(color2);
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableCull();
        ShaderProgram shaderProgram = SHADER_HANDLE != null ? SHADER_HANDLE.getShaderProgram() : null;
        if (shaderProgram == null || SHADER_HANDLE.getUniform("uSize") == null) {
            RenderSystem.enableCull();
            RenderSystem.disableBlend();
            us.movy.moondlc.RenderFallback.fillRoundedRect(matrix, x, y, w, h, vector4f.x, vector4f.y, vector4f.w, vector4f.z, color.getRGB(), color22.getRGB(), color3.getRGB(), color2.getRGB());
        } else {
            SHADER_HANDLE.getUniform("uSize").set(w, h);
            SHADER_HANDLE.getUniform("uRadius").set(vector4f.x, vector4f.z, vector4f.w, vector4f.y);
            SHADER_HANDLE.getUniform("uSmoothness").set(var13);
            SHADER_HANDLE.getUniform("uTopLeftColor").set(values[0], values[1], values[2], values[3]);
            SHADER_HANDLE.getUniform("uBottomLeftColor").set(values2[0], values2[1], values2[2], values2[3]);
            SHADER_HANDLE.getUniform("uBottomRightColor").set(values3[0], values3[1], values3[2], values3[3]);
            SHADER_HANDLE.getUniform("uTopRightColor").set(values4[0], values4[1], values4[2], values4[3]);
            BufferBuilder buffer = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_COLOR);
            buffer.vertex(matrix, x2, y2, z).color(color.getRGB());
            buffer.vertex(matrix, x2, y2 + var19, z).color(color22.getRGB());
            buffer.vertex(matrix, x2 + var18, y2 + var19, z).color(color3.getRGB());
            buffer.vertex(matrix, x2 + var18, y2, z).color(color2.getRGB());
            BufferRenderer.drawWithGlobalProgram(buffer.end());
            RenderSystem.setShader(ShaderProgramKeys.POSITION_TEX_COLOR);
            RenderSystem.enableCull();
            RenderSystem.disableBlend();
        }
    }

    public void addQuad(MatrixStack matrices, float x, float y, float w, float h, float radius, Color color, Color color2, Color color22, Color color3) {
        this.addQuad(matrices, x, y, w, h, new Vector4f(radius), color, color2, color22, color3);
    }
}
