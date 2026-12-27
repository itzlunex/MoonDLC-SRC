package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import net.minecraft.client.gl.ShaderProgramKeys;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.util.Identifier;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.gl.ShaderProgram;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.render.VertexFormat.DrawMode;
import org.joml.Matrix4f;
import org.joml.Vector4f;

public class TextureQuadRenderer implements ClientHolder {
    private static final ShaderHandle TEXTURE_SHADER = new ShaderHandle(Identifier.of("moondlc", "core/texture/data"), VertexFormats.POSITION_TEXTURE_COLOR);

    public void render(
        MatrixStack matrices, float x, float y, float var4, float var5, float var6, Color color, float u, float v, float var10, float var11, int glId
    ) {
        this.render(matrices, x, y, var4, var5, new Vector4f(var6, var6, var6, var6), color, u, v, var10, var11, glId);
    }

    public void render(
        MatrixStack matrices, float x, float y, float var4, float var5, Vector4f vector4f, Color color, float u, float v, float var10, float var11, int glId
    ) {
        Matrix4f matrix = matrices.peek().getPositionMatrix();
        float z = 0.0F;
        float var15 = 0.8F;
        float var16 = -var15 / 2.0F + var15 * 2.0F;
        float var17 = var15 / 2.0F + var15;
        float x2 = x - var16 / 2.0F;
        float y2 = y - var17 / 2.0F;
        float var20 = var4 + var16;
        float var21 = var5 + var17;
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableCull();
        RenderSystem.setShaderTexture(0, glId);
        ShaderProgram shaderProgram = TEXTURE_SHADER != null ? TEXTURE_SHADER.getShaderProgram() : null;
        if (shaderProgram == null || TEXTURE_SHADER.getUniform("Size") == null) {
            RenderSystem.setShader(ShaderProgramKeys.POSITION_TEX_COLOR);
            BufferBuilder buffer = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
            buffer.vertex(matrix, x, y, z).texture(u, v).color(color.getRGB());
            buffer.vertex(matrix, x, y + var5, z).texture(u, v + var11).color(color.getRGB());
            buffer.vertex(matrix, x + var4, y + var5, z).texture(u + var10, v + var11).color(color.getRGB());
            buffer.vertex(matrix, x + var4, y, z).texture(u + var10, v).color(color.getRGB());
            BufferRenderer.drawWithGlobalProgram(buffer.end());
            RenderSystem.enableCull();
            RenderSystem.disableBlend();
        } else {
            TEXTURE_SHADER.getUniform("Size").set(var4, var5);
            TEXTURE_SHADER.getUniform("Radius").set(vector4f.x, vector4f.z, vector4f.w, vector4f.y);
            TEXTURE_SHADER.getUniform("Smoothness").set(var15);
            BufferBuilder buffer = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
            buffer.vertex(matrix, x2, y2, z).texture(u, v).color(color.getRGB());
            buffer.vertex(matrix, x2, y2 + var21, z).texture(u, v + var11).color(color.getRGB());
            buffer.vertex(matrix, x2 + var20, y2 + var21, z).texture(u + var10, v + var11).color(color.getRGB());
            buffer.vertex(matrix, x2 + var20, y2, z).texture(u + var10, v).color(color.getRGB());
            BufferRenderer.drawWithGlobalProgram(buffer.end());
            RenderSystem.setShader(ShaderProgramKeys.POSITION_TEX_COLOR);
            RenderSystem.enableCull();
            RenderSystem.disableBlend();
        }
    }

    public void render(
        MatrixStack matrices,
        float x,
        float y,
        float width,
        float width2,
        float var6,
        Color color,
        float u,
        float v,
        float v2,
        float v3,
        Identifier id
    ) {
        this.render(matrices, x, y, width, width2, new Vector4f(var6, var6, var6, var6), color, u, v, v2, v3, id);
    }

    public void render(
        MatrixStack matrices,
        float x,
        float y,
        float width,
        float width2,
        Vector4f vector4f,
        Color color,
        float u,
        float v,
        float v2,
        float v3,
        Identifier id
    ) {
        Matrix4f matrix = matrices.peek().getPositionMatrix();
        float z = 0.0F;
        float var15 = 0.8F;
        float var16 = -var15 / 2.0F + var15 * 2.0F;
        float var17 = var15 / 2.0F + var15;
        float x2 = x - var16 / 2.0F;
        float y2 = y - var17 / 2.0F;
        float var20 = width + var16;
        float var21 = width2 + var17;
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableCull();
        RenderSystem.setShaderTexture(0, id);
        ShaderProgram shaderProgram = TEXTURE_SHADER != null ? TEXTURE_SHADER.getShaderProgram() : null;
        if (shaderProgram == null || TEXTURE_SHADER.getUniform("Size") == null) {
            RenderSystem.setShader(ShaderProgramKeys.POSITION_TEX_COLOR);
            BufferBuilder buffer = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
            buffer.vertex(matrix, x, y, z).texture(u, v).color(color.getRGB());
            buffer.vertex(matrix, x, y + width2, z).texture(u, v + v3).color(color.getRGB());
            buffer.vertex(matrix, x + width, y + width2, z).texture(u + v2, v + v3).color(color.getRGB());
            buffer.vertex(matrix, x + width, y, z).texture(u + v2, v).color(color.getRGB());
            BufferRenderer.drawWithGlobalProgram(buffer.end());
            RenderSystem.enableCull();
            RenderSystem.disableBlend();
        } else {
            TEXTURE_SHADER.getUniform("Size").set(width, width2);
            TEXTURE_SHADER.getUniform("Radius").set(vector4f.x, vector4f.z, vector4f.w, vector4f.y);
            TEXTURE_SHADER.getUniform("Smoothness").set(var15);
            BufferBuilder buffer = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
            buffer.vertex(matrix, x2, y2, z).texture(u, v).color(color.getRGB());
            buffer.vertex(matrix, x2, y2 + var21, z).texture(u, v + v3).color(color.getRGB());
            buffer.vertex(matrix, x2 + var20, y2 + var21, z).texture(u + v2, v + v3).color(color.getRGB());
            buffer.vertex(matrix, x2 + var20, y2, z).texture(u + v2, v).color(color.getRGB());
            BufferRenderer.drawWithGlobalProgram(buffer.end());
            RenderSystem.setShader(ShaderProgramKeys.POSITION_TEX_COLOR);
            RenderSystem.enableCull();
            RenderSystem.disableBlend();
        }
    }

    public void drawPlayer(MatrixStack matrices, PlayerEntity orCreatePreviewPlayer, float x, float y, float width, float width2, float var7, float var8, Color white) {
        Identifier texture = ((AbstractClientPlayerEntity)orCreatePreviewPlayer).getSkinTextures().texture();
        float v = 0.125F;
        float u = 0.625F;
        float var13 = var7 * 2.0F;
        RenderHelpers.textureQuadRenderer.render(matrices, x + var7, y + var7, width - var13, width2 - var13, var8, white, v, v, v, v, texture);
        RenderHelpers.textureQuadRenderer.render(matrices, x, y, width, width2, var8, white, u, v, v, v, texture);
    }
}
