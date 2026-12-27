package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import net.minecraft.client.gl.ShaderProgramKeys;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.render.VertexFormat.DrawMode;
import org.joml.Matrix4f;

public class LineRenderer {
    public void addVertex(MatrixStack matrices, float var2, float var3, float var4, float width, int argb) {
        Matrix4f positionMatrix = matrices.peek().getPositionMatrix();
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableCull();
        RenderSystem.setShader(ShaderProgramKeys.POSITION_COLOR);
        RenderSystem.lineWidth(width);
        BufferBuilder buffer = Tessellator.getInstance().begin(DrawMode.DEBUG_LINE_STRIP, VertexFormats.POSITION_COLOR);
        int var9 = Math.max(16, (int)(var4 * 2.0F));

        for (int i = 0; i <= var9; i++) {
            float var11 = (float)(i * 3.141592653589793 * 2.0 / var9);
            float x = var2 + (float)Math.cos(var11) * var4;
            float y = var3 + (float)Math.sin(var11) * var4;
            buffer.vertex(positionMatrix, x, y, 0.0F).color(argb);
        }

        BufferRenderer.drawWithGlobalProgram(buffer.end());
        RenderSystem.enableCull();
        RenderSystem.disableBlend();
    }

    public void id_3304(MatrixStack matrices) {
        matrices.pop();
    }

    public void id_3724(MatrixStack matrices, float x, float y, double x2) {
        matrices.push();
        matrices.translate(x, y, 0.0F);
        matrices.scale((float)x2, (float)x2, 1.0F);
        matrices.translate(-x, -y, 0.0F);
    }

    public void drawRoundedRect(MatrixStack matrices, float var2, float var3, float radius, int var5) {
        RenderHelpers.ARC_RENDERER.drawRoundedRect(matrices, var2 - radius, var3 - radius, radius * 2.0F, radius * 2.0F, radius, new Color(var5, true));
    }

    public void id_3726(MatrixStack matrices, float x, float y, double y2) {
        matrices.push();
        matrices.translate(x, y, 0.0F);
        matrices.scale(1.0F, (float)y2, 1.0F);
        matrices.translate(-x, -y, 0.0F);
    }
}
