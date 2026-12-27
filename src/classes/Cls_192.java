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

public class Cls_192 {
    public void id_3723(MatrixStack var1, float var2, float var3, float var4, float var5, int var6) {
        Matrix4f var7 = var1.peek().getPositionMatrix();
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableCull();
        RenderSystem.setShader(ShaderProgramKeys.POSITION_COLOR);
        RenderSystem.lineWidth(var5);
        BufferBuilder var8 = Tessellator.getInstance().begin(DrawMode.DEBUG_LINE_STRIP, VertexFormats.POSITION_COLOR);
        int var9 = Math.max(16, (int)(var4 * 2.0F));

        for (int var10 = 0; var10 <= var9; var10++) {
            float var11 = (float)(var10 * 3.141592653589793 * 2.0 / var9);
            float var12 = var2 + (float)Math.cos(var11) * var4;
            float var13 = var3 + (float)Math.sin(var11) * var4;
            var8.vertex(var7, var12, var13, 0.0F).color(var6);
        }

        BufferRenderer.drawWithGlobalProgram(var8.end());
        RenderSystem.enableCull();
        RenderSystem.disableBlend();
    }

    public void id_3304(MatrixStack var1) {
        var1.pop();
    }

    public void id_3724(MatrixStack var1, float var2, float var3, double var4) {
        var1.push();
        var1.translate(var2, var3, 0.0F);
        var1.scale((float)var4, (float)var4, 1.0F);
        var1.translate(-var2, -var3, 0.0F);
    }

    public void id_3725(MatrixStack var1, float var2, float var3, float var4, int var5) {
        Cls_058.id_1192.id_1790(var1, var2 - var4, var3 - var4, var4 * 2.0F, var4 * 2.0F, var4, new Color(var5, true));
    }

    public void id_3726(MatrixStack var1, float var2, float var3, double var4) {
        var1.push();
        var1.translate(var2, var3, 0.0F);
        var1.scale(1.0F, (float)var4, 1.0F);
        var1.translate(-var2, -var3, 0.0F);
    }
}
