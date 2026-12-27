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

public class LiquidGlassRenderer implements ClientHolder {
    private static final ShaderHandle SHADER_HANDLE = null;

    public void addQuad(MatrixStack matrices, float x, float y, float width, float height, float radius, Color color, float var8) {
        this.addQuad(matrices, x, y, width, height, new Vector4f(radius, radius, radius, radius), color, color, color, color, var8);
    }

    public void addQuad(MatrixStack matrices, float x, float y, float width, float height, Vector4f vector4f, Color color) {
        this.addQuad(matrices, x, y, width, height, vector4f, color, color, color, color, HUDModule.isLiquidGlassEnabled() ? 1.0F : HUDModule.getGlassOpacity());
    }

    public void addQuad(MatrixStack matrices, float x, float y, float width, float height, Vector4f vector4f, Color color, Color color2, Color color3, Color color4) {
        this.addQuad(matrices, x, y, width, height, vector4f, color, color2, color3, color4, HUDModule.isLiquidGlassEnabled() ? 1.0F : HUDModule.getGlassOpacity());
    }

    public void addQuad(MatrixStack matrices, float x, float y, float width, float height, float radius, Color color) {
        this.addQuad(matrices, x, y, width, height, radius, color, HUDModule.isLiquidGlassEnabled() ? 1.0F : HUDModule.getGlassOpacity());
    }

    public void addQuad(
        MatrixStack matrices, float x, float y, float width, float height, Vector4f vector4f3, Color color, Color color2, Color color3, Color color4, float var11
    ) {
        float z = 0.0F;
        float[] values = ColorUtil.toFloatArray(color);
        float value = values[3];
        Matrix4f matrix = matrices.peek().getPositionMatrix();
        Framebuffer framebuffer = MinecraftClient.getInstance().getFramebuffer();
        if ((var11 != 1.0F || HUDModule.isLiquidGlassEnabled()) && !BlurFramebuffers.framebuffers.isEmpty()) {
            framebuffer = (Framebuffer)BlurFramebuffers.framebuffers.getFirst();
        }

        float var17 = 0.5F;
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableCull();
        RenderSystem.setShaderTexture(0, framebuffer.getColorAttachment());
        ShaderProgram shaderProgram = SHADER_HANDLE != null ? SHADER_HANDLE.getShaderProgram() : null;
        if (shaderProgram == null || SHADER_HANDLE.getUniform("Size") == null) {
            RenderSystem.enableCull();
            RenderSystem.disableBlend();
        } else {
            SHADER_HANDLE.getUniform("Size").set(width, height);
            SHADER_HANDLE.getUniform("Radius").set(vector4f3.x, vector4f3.z, vector4f3.w, vector4f3.y);
            SHADER_HANDLE.getUniform("Smoothness").set(var17);
            SHADER_HANDLE.getUniform("CornerSmoothness").set(2.0F);
            SHADER_HANDLE.getUniform("GlobalAlpha").set(value * var11);
            SHADER_HANDLE.getUniform("FresnelPower").set(50.0F * var11);
            SHADER_HANDLE.getUniform("FresnelColor").set(values[0], values[1], values[2]);
            SHADER_HANDLE.getUniform("FresnelAlpha").set(1.0F);
            SHADER_HANDLE.getUniform("BaseAlpha").set(value);
            SHADER_HANDLE.getUniform("FresnelInvert").set(1);
            SHADER_HANDLE.getUniform("FresnelMix").set(0.0F);
            SHADER_HANDLE.getUniform("DistortStrength").set(0.08F);
            Vector4f vector4f = new Vector4f(x, y, 0.0F, 1.0F);
            vector4f.mul(matrix);
            Vector4f vector4f2 = new Vector4f(x + width, y + height, 0.0F, 1.0F);
            vector4f2.mul(matrix);
            int scaledWidth = MinecraftClient.getInstance().getWindow().getScaledWidth();
            int scaledHeight = MinecraftClient.getInstance().getWindow().getScaledHeight();
            float u = vector4f.x() / scaledWidth;
            float u2 = vector4f2.x() / scaledWidth;
            float v = 1.0F - vector4f.y() / scaledHeight;
            float v2 = 1.0F - vector4f2.y() / scaledHeight;
            SHADER_HANDLE.getUniform("TextureBounds").set(Math.min(u, u2), Math.max(u, u2), Math.min(v2, v), Math.max(v2, v));
            BufferBuilder buffer = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
            buffer.vertex(matrix, x, y, z).texture(u, v).color(color.getRGB());
            buffer.vertex(matrix, x, y + height, z).texture(u, v2).color(color3.getRGB());
            buffer.vertex(matrix, x + width, y + height, z).texture(u2, v2).color(color4.getRGB());
            buffer.vertex(matrix, x + width, y, z).texture(u2, v).color(color2.getRGB());
            BufferRenderer.drawWithGlobalProgram(buffer.end());
            RenderSystem.setShaderTexture(0, 0);
            RenderSystem.setShader(ShaderProgramKeys.POSITION_TEX_COLOR);
            RenderSystem.enableCull();
            RenderSystem.disableBlend();
        }
    }
}
