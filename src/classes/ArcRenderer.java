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

public class ArcRenderer {
    private static final ShaderHandle SHADER_HANDLE = null;

    public void addQuad(MatrixStack matrices, float scaledWidth2, float scaledHeight2, float scaledWidth, float scaledHeight, Color color, float var7) {
        Matrix4f matrix = matrices.peek().getPositionMatrix();
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableCull();
        float var9 = (float)Math.atan2(scaledHeight - scaledHeight2, scaledWidth - scaledWidth2);
        float var10 = var7 / 2.0F;
        float var11 = (float)Math.sin(var9) * var10;
        float var12 = (float)Math.cos(var9) * var10;
        int argb = color.getRGB();
        RenderSystem.setShader(ShaderProgramKeys.POSITION_COLOR);
        BufferBuilder buffer = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_COLOR);
        buffer.vertex(matrix, scaledWidth2 - var11, scaledHeight2 + var12, 0.0F).color(argb);
        buffer.vertex(matrix, scaledWidth2 + var11, scaledHeight2 - var12, 0.0F).color(argb);
        buffer.vertex(matrix, scaledWidth + var11, scaledHeight - var12, 0.0F).color(argb);
        buffer.vertex(matrix, scaledWidth - var11, scaledHeight + var12, 0.0F).color(argb);
        BufferRenderer.drawWithGlobalProgram(buffer.end());
        RenderSystem.enableCull();
        RenderSystem.disableBlend();
    }

    public void drawRoundedRect(MatrixStack matrices, float x, float y, float width, float height, float radius, Color color) {
        this.drawRoundedRect(matrices, x, y, width, height, new Vector4f(radius, radius, radius, radius), color);
    }

    public void drawRoundedRect(MatrixStack matrices, float x, float y, float width, float height, Vector4f radii, Color color) {
        Matrix4f matrix = matrices.peek().getPositionMatrix();
        float var9 = 0.8F;
        float var10 = -var9 / 2.0F + var9 * 2.0F;
        float var11 = var9 / 2.0F + var9;
        float x2 = x - var10 / 2.0F;
        float y2 = y - var11 / 2.0F;
        float var14 = width + var10;
        float var15 = height + var11;
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableCull();
        ShaderProgram shaderProgram = SHADER_HANDLE != null ? SHADER_HANDLE.getShaderProgram() : null;
        if (shaderProgram == null || SHADER_HANDLE.getUniform("uSize") == null) {
            RenderSystem.enableCull();
            RenderSystem.disableBlend();
            us.movy.moondlc.RenderFallback.fillRoundedRect(matrix, x, y, width, height, radii.x, radii.y, radii.w, radii.z, color.getRGB());
        } else {
            SHADER_HANDLE.getUniform("uSize").set(width, height);
            SHADER_HANDLE.getUniform("uRadius").set(radii.x, radii.z, radii.w, radii.y);
            SHADER_HANDLE.getUniform("uSmoothness").set(var9);
            float z = 0.0F;
            int argb = color.getRGB();
            BufferBuilder buffer = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_COLOR);
            buffer.vertex(matrix, x2, y2, z).color(argb);
            buffer.vertex(matrix, x2, y2 + var15, z).color(argb);
            buffer.vertex(matrix, x2 + var14, y2 + var15, z).color(argb);
            buffer.vertex(matrix, x2 + var14, y2, z).color(argb);
            BufferRenderer.drawWithGlobalProgram(buffer.end());
            RenderSystem.setShader(ShaderProgramKeys.POSITION_TEX_COLOR);
            RenderSystem.enableCull();
            RenderSystem.disableBlend();
        }
    }
}
