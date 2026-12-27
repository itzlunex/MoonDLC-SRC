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

public class BlurRectRenderer implements ClientHolder {
    private static final ShaderHandle SHADER_HANDLE = null;

    public void addQuad(MatrixStack matrices, float x, float y, float width, float height, float radius, Color color) {
        this.addQuad(matrices, x, y, width, height, radius, color, HUDModule.isLiquidGlassEnabled() ? 0.0F : HUDModule.getGlassOpacity());
    }

    public void addQuad(MatrixStack matrices, float x, float y, float width, float height, float radius, Color color, float var8) {
        this.addQuad(matrices, x, y, width, height, new Vector4f(radius, radius, radius, radius), color, color, color, color, var8);
    }

    public void addQuad(MatrixStack matrices, float x, float y, float width, float height, Vector4f vector4f, Color color) {
        this.addQuad(matrices, x, y, width, height, vector4f, color, color, color, color, HUDModule.isLiquidGlassEnabled() ? 0.0F : HUDModule.getGlassOpacity());
    }

    public void addQuad(MatrixStack matrices, float x, float y, float width, float height, Vector4f vector4f, Color color, Color color2, Color color3, Color color4) {
        this.addQuad(matrices, x, y, width, height, vector4f, color, color2, color3, color4, HUDModule.isLiquidGlassEnabled() ? 0.0F : HUDModule.getGlassOpacity());
    }

    public void addQuad(
        MatrixStack matrices, float x2, float y2, float width, float height, Vector4f vector4f3, Color color, Color color2, Color color3, Color color4, float var11
    ) {
        float z = 0.0F;
        float[] values = ColorUtil.toFloatArray(color);
        float[] values2 = ColorUtil.toFloatArray(color3);
        float[] values3 = ColorUtil.toFloatArray(color4);
        float[] values4 = ColorUtil.toFloatArray(color2);
        float var17 = (values[3] + values2[3] + values3[3] + values4[3]) / 4.0F;
        Matrix4f matrix = matrices.peek().getPositionMatrix();
        Framebuffer framebuffer = MinecraftClient.getInstance().getFramebuffer();
        if ((var11 != 1.0F || HUDModule.isLiquidGlassEnabled()) && !BlurFramebuffers.framebuffers.isEmpty()) {
            framebuffer = (Framebuffer)BlurFramebuffers.framebuffers.getFirst();
        }

        float var20 = 0.8F;
        float var21 = -var20 / 2.0F + var20 * 2.0F;
        float var22 = var20 / 2.0F + var20;
        float x = x2 - var21 / 2.0F;
        float y = y2 - var22 / 2.0F;
        float var25 = width + var21;
        float var26 = height + var22;
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableCull();
        RenderSystem.setShaderTexture(0, framebuffer.getColorAttachment());
        ShaderProgram shaderProgram = SHADER_HANDLE != null ? SHADER_HANDLE.getShaderProgram() : null;
        if (shaderProgram == null || SHADER_HANDLE.getUniform("uSize") == null) {
            RenderSystem.enableCull();
            RenderSystem.disableBlend();
        } else {
            SHADER_HANDLE.getUniform("uSize").set(width, height);
            SHADER_HANDLE.getUniform("uRadius").set(vector4f3.x, vector4f3.z, vector4f3.w, vector4f3.y);
            SHADER_HANDLE.getUniform("uMix").set(var11);
            SHADER_HANDLE.getUniform("uSmoothness").set(var20);
            SHADER_HANDLE.getUniform("uAlpha").set(var17);
            SHADER_HANDLE.getUniform("uTopLeftColor").set(values[0], values[1], values[2], values[3]);
            SHADER_HANDLE.getUniform("uBottomLeftColor").set(values2[0], values2[1], values2[2], values2[3]);
            SHADER_HANDLE.getUniform("uBottomRightColor").set(values3[0], values3[1], values3[2], values3[3]);
            SHADER_HANDLE.getUniform("uTopRightColor").set(values4[0], values4[1], values4[2], values4[3]);
            float u;
            float u2;
            float v;
            float v2;
            if (var11 != 1.0F) {
                Vector4f vector4f = new Vector4f(x2, y2, 0.0F, 1.0F);
                vector4f.mul(matrix);
                Vector4f vector4f2 = new Vector4f(x2 + width, y2 + height, 0.0F, 1.0F);
                vector4f2.mul(matrix);
                int scaledWidth = MinecraftClient.getInstance().getWindow().getScaledWidth();
                int scaledHeight = MinecraftClient.getInstance().getWindow().getScaledHeight();
                u = vector4f.x() / scaledWidth;
                u2 = vector4f2.x() / scaledWidth;
                v = 1.0F - vector4f.y() / scaledHeight;
                v2 = 1.0F - vector4f2.y() / scaledHeight;
            } else {
                v2 = 0.0F;
                v = 0.0F;
                u2 = 0.0F;
                u = 0.0F;
            }

            BufferBuilder buffer = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
            buffer.vertex(matrix, x, y, z).texture(u, v).color(color.getRGB());
            buffer.vertex(matrix, x, y + var26, z).texture(u, v2).color(color3.getRGB());
            buffer.vertex(matrix, x + var25, y + var26, z).texture(u2, v2).color(color4.getRGB());
            buffer.vertex(matrix, x + var25, y, z).texture(u2, v).color(color2.getRGB());
            BufferRenderer.drawWithGlobalProgram(buffer.end());
            RenderSystem.setShaderTexture(0, 0);
            RenderSystem.setShader(ShaderProgramKeys.POSITION_TEX_COLOR);
            RenderSystem.enableCull();
            RenderSystem.disableBlend();
        }
    }
}
