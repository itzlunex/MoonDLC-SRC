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

public class Cls_365 implements Cls_595 {
    private static final Cls_603 id_6394 = new Cls_603(Identifier.of("moondlc", "core/texture/data"), VertexFormats.POSITION_TEXTURE_COLOR);

    public void id_3068(
        MatrixStack var1, float var2, float var3, float var4, float var5, float var6, Color var7, float var8, float var9, float var10, float var11, int var12
    ) {
        this.id_6395(var1, var2, var3, var4, var5, new Vector4f(var6, var6, var6, var6), var7, var8, var9, var10, var11, var12);
    }

    public void id_6395(
        MatrixStack var1, float var2, float var3, float var4, float var5, Vector4f var6, Color var7, float var8, float var9, float var10, float var11, int var12
    ) {
        Matrix4f var13 = var1.peek().getPositionMatrix();
        float var14 = 0.0F;
        float var15 = 0.8F;
        float var16 = -var15 / 2.0F + var15 * 2.0F;
        float var17 = var15 / 2.0F + var15;
        float var18 = var2 - var16 / 2.0F;
        float var19 = var3 - var17 / 2.0F;
        float var20 = var4 + var16;
        float var21 = var5 + var17;
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableCull();
        RenderSystem.setShaderTexture(0, var12);
        ShaderProgram var22 = id_6394 != null ? id_6394.id_2890() : null;
        if (var22 == null || id_6394.id_2891("Size") == null) {
            RenderSystem.setShader(ShaderProgramKeys.POSITION_TEX_COLOR);
            BufferBuilder var23 = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
            var23.vertex(var13, var2, var3, var14).texture(var8, var9).color(var7.getRGB());
            var23.vertex(var13, var2, var3 + var5, var14).texture(var8, var9 + var11).color(var7.getRGB());
            var23.vertex(var13, var2 + var4, var3 + var5, var14).texture(var8 + var10, var9 + var11).color(var7.getRGB());
            var23.vertex(var13, var2 + var4, var3, var14).texture(var8 + var10, var9).color(var7.getRGB());
            BufferRenderer.drawWithGlobalProgram(var23.end());
            RenderSystem.enableCull();
            RenderSystem.disableBlend();
        } else {
            id_6394.id_2891("Size").set(var4, var5);
            id_6394.id_2891("Radius").set(var6.x, var6.z, var6.w, var6.y);
            id_6394.id_2891("Smoothness").set(var15);
            BufferBuilder var23 = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
            var23.vertex(var13, var18, var19, var14).texture(var8, var9).color(var7.getRGB());
            var23.vertex(var13, var18, var19 + var21, var14).texture(var8, var9 + var11).color(var7.getRGB());
            var23.vertex(var13, var18 + var20, var19 + var21, var14).texture(var8 + var10, var9 + var11).color(var7.getRGB());
            var23.vertex(var13, var18 + var20, var19, var14).texture(var8 + var10, var9).color(var7.getRGB());
            BufferRenderer.drawWithGlobalProgram(var23.end());
            RenderSystem.setShader(ShaderProgramKeys.POSITION_TEX_COLOR);
            RenderSystem.enableCull();
            RenderSystem.disableBlend();
        }
    }

    public void id_6396(
        MatrixStack var1,
        float var2,
        float var3,
        float var4,
        float var5,
        float var6,
        Color var7,
        float var8,
        float var9,
        float var10,
        float var11,
        Identifier var12
    ) {
        this.id_6397(var1, var2, var3, var4, var5, new Vector4f(var6, var6, var6, var6), var7, var8, var9, var10, var11, var12);
    }

    public void id_6397(
        MatrixStack var1,
        float var2,
        float var3,
        float var4,
        float var5,
        Vector4f var6,
        Color var7,
        float var8,
        float var9,
        float var10,
        float var11,
        Identifier var12
    ) {
        Matrix4f var13 = var1.peek().getPositionMatrix();
        float var14 = 0.0F;
        float var15 = 0.8F;
        float var16 = -var15 / 2.0F + var15 * 2.0F;
        float var17 = var15 / 2.0F + var15;
        float var18 = var2 - var16 / 2.0F;
        float var19 = var3 - var17 / 2.0F;
        float var20 = var4 + var16;
        float var21 = var5 + var17;
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableCull();
        RenderSystem.setShaderTexture(0, var12);
        ShaderProgram var22 = id_6394 != null ? id_6394.id_2890() : null;
        if (var22 == null || id_6394.id_2891("Size") == null) {
            RenderSystem.setShader(ShaderProgramKeys.POSITION_TEX_COLOR);
            BufferBuilder var23 = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
            var23.vertex(var13, var2, var3, var14).texture(var8, var9).color(var7.getRGB());
            var23.vertex(var13, var2, var3 + var5, var14).texture(var8, var9 + var11).color(var7.getRGB());
            var23.vertex(var13, var2 + var4, var3 + var5, var14).texture(var8 + var10, var9 + var11).color(var7.getRGB());
            var23.vertex(var13, var2 + var4, var3, var14).texture(var8 + var10, var9).color(var7.getRGB());
            BufferRenderer.drawWithGlobalProgram(var23.end());
            RenderSystem.enableCull();
            RenderSystem.disableBlend();
        } else {
            id_6394.id_2891("Size").set(var4, var5);
            id_6394.id_2891("Radius").set(var6.x, var6.z, var6.w, var6.y);
            id_6394.id_2891("Smoothness").set(var15);
            BufferBuilder var23 = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
            var23.vertex(var13, var18, var19, var14).texture(var8, var9).color(var7.getRGB());
            var23.vertex(var13, var18, var19 + var21, var14).texture(var8, var9 + var11).color(var7.getRGB());
            var23.vertex(var13, var18 + var20, var19 + var21, var14).texture(var8 + var10, var9 + var11).color(var7.getRGB());
            var23.vertex(var13, var18 + var20, var19, var14).texture(var8 + var10, var9).color(var7.getRGB());
            BufferRenderer.drawWithGlobalProgram(var23.end());
            RenderSystem.setShader(ShaderProgramKeys.POSITION_TEX_COLOR);
            RenderSystem.enableCull();
            RenderSystem.disableBlend();
        }
    }

    public void id_5646(MatrixStack var1, PlayerEntity var2, float var3, float var4, float var5, float var6, float var7, float var8, Color var9) {
        Identifier var10 = ((AbstractClientPlayerEntity)var2).getSkinTextures().texture();
        float var11 = 0.125F;
        float var12 = 0.625F;
        float var13 = var7 * 2.0F;
        Cls_058.id_1196.id_6396(var1, var3 + var7, var4 + var7, var5 - var13, var6 - var13, var8, var9, var11, var11, var11, var11, var10);
        Cls_058.id_1196.id_6396(var1, var3, var4, var5, var6, var8, var9, var12, var11, var11, var11, var10);
    }
}
