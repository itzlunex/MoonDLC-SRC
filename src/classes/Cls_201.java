package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.gl.ShaderProgramKeys;
import com.mojang.blaze3d.systems.ProjectionType;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.render.VertexFormat.DrawMode;
import org.joml.Matrix4f;
import org.joml.Matrix4fStack;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL30;
import us.movy.moondlc.Moondlc;
import us.movy.moondlc.mixin.accessors.FramebufferAccessor;

public class Cls_201 implements Cls_412, Cls_079 {
    private final Cls_788 id_4022 = new Cls_788(false).setLinear();
    private final Cls_788 Cls_370 = new Cls_788(false).setDownscale(0.5F).setLinear();
    private final Cls_788 id_4023 = new Cls_788(false).setDownscale(0.5F).setLinear();
    private final Cls_788 outputBuffer = new Cls_788(false).setLinear();
    private Cls_725 id_4024;
    private Cls_725 id_2096;
    private Cls_189 id_4025;
    private int id_4026;
    private int id_4027;

    private int id_0659(float var1, int var2) {
        this.Cls_370.setDownscale(0.5F).setLinear();
        this.id_4023.setDownscale(0.5F).setLinear();
        Cls_788[] var3 = new Cls_788[]{this.Cls_370, this.id_4023};
        Cls_788 var4 = this.id_4022;
        int var5 = Math.min(var2, 16);
        this.id_4024.id_0986();

        for (int var6 = 0; var6 < var5; var6++) {
            Cls_788 var7 = var3[var6 % var3.length];
            this.Cls_062(var7);
            var4.beginRead();
            RenderSystem.setShaderTexture(0, var4.getColorAttachment());
            this.id_4024.FakePlayerModule(var1, var4.textureWidth, var4.textureHeight);
            this.id_4028();
            var4.endRead();
            var7.stop();
            var4 = var7;
        }

        this.id_2096.id_0986();

        for (int var8 = 0; var8 < var5; var8++) {
            Cls_788 var9 = var4 == this.Cls_370 ? this.id_4023 : this.Cls_370;
            this.Cls_062(var9);
            var4.beginRead();
            RenderSystem.setShaderTexture(0, var4.getColorAttachment());
            this.id_2096.FakePlayerModule(var1, var4.textureWidth, var4.textureHeight);
            this.id_4028();
            var4.endRead();
            var9.stop();
            var4 = var9;
        }

        RenderSystem.setShaderTexture(0, 0);
        return var4.getColorAttachment();
    }

    private void id_4029(Framebuffer var1, int var2, int var3, float var4, float var5, float var6, float var7, float var8, boolean var9) {
        this.outputBuffer.setDownscale(1.0F).setLinear();
        this.Cls_062(this.outputBuffer);
        RenderSystem.disableDepthTest();
        RenderSystem.depthMask(false);
        RenderSystem.disableBlend();
        this.id_4025.id_0986();
        this.id_4025.id_3645(var4, var5, 0.05F, var6, var7, Math.max(0.0F, var8), var9);
        RenderSystem.setShaderTexture(0, this.id_4022.getColorAttachment());
        RenderSystem.setShaderTexture(1, var3);
        RenderSystem.setShaderTexture(2, var2);
        this.id_4028();
        RenderSystem.setShaderTexture(0, 0);
        RenderSystem.setShaderTexture(1, 0);
        RenderSystem.setShaderTexture(2, 0);
        this.outputBuffer.stop();

        var1.beginWrite(true);
        RenderSystem.disableDepthTest();
        RenderSystem.depthMask(false);
        RenderSystem.disableBlend();
        RenderSystem.setShader(ShaderProgramKeys.POSITION_TEX_COLOR);
        RenderSystem.setShaderTexture(0, this.outputBuffer.getColorAttachment());
        this.id_4028();
        RenderSystem.setShaderTexture(0, 0);
        RenderSystem.depthMask(true);
        RenderSystem.enableDepthTest();
    }

    private void id_4030(Framebuffer var1) {
        this.id_4022.setDownscale(1.0F).setLinear();
        this.Cls_062(this.id_4022);
        // Blit instead of drawing a quad: the sky is cleared with alpha 0, and position_tex_color
        // discards such pixels, which left black holes in the copy that then bled into the fog.
        GlStateManager._glBindFramebuffer(GL30.GL_READ_FRAMEBUFFER, var1.fbo);
        GlStateManager._glBindFramebuffer(GL30.GL_DRAW_FRAMEBUFFER, this.id_4022.fbo);
        GlStateManager._glBlitFrameBuffer(
            0, 0, var1.textureWidth, var1.textureHeight, 0, 0, this.id_4022.textureWidth, this.id_4022.textureHeight, GL11.GL_COLOR_BUFFER_BIT, GL11.GL_NEAREST
        );
        this.id_4022.stop();
    }

    public void id_1994() {
        this.id_4024 = new Cls_725(Moondlc.id("kawase_down/data"));
        this.id_2096 = new Cls_725(Moondlc.id("kawase_up/data"));
        this.id_4025 = new Cls_189(Moondlc.id("fog_blur/data"));
    }

    public void id_4031(float var1, float var2, float var3, int var4, float var5, float var6, boolean var7) {
        Framebuffer var8 = mc.getFramebuffer();
        int var9 = var8 == null ? 0 : ((FramebufferAccessor)var8).getDepthAttachment();
        if (this.id_4024 != null
            && this.id_2096 != null
            && this.id_4025 != null
            && var9 > 0
            && var8 != null
            && var8.getColorAttachment() > 0
            && var8.textureWidth > 0
            && var8.textureHeight > 0) {
            this.id_4026 = var8.textureWidth;
            this.id_4027 = var8.textureHeight;
            this.id_4022.setFixedSize(this.id_4026, this.id_4027);
            this.Cls_370.setFixedSize(this.id_4026, this.id_4027);
            this.id_4023.setFixedSize(this.id_4026, this.id_4027);
            this.outputBuffer.setFixedSize(this.id_4026, this.id_4027);
            RenderSystem.backupProjectionMatrix();
            Matrix4fStack var10 = RenderSystem.getModelViewStack();
            var10.pushMatrix();
            var10.translation(0.0F, 0.0F, -11000.0F);
            RenderSystem.setProjectionMatrix(new Matrix4f().setOrtho(0.0F, this.id_4026, this.id_4027, 0.0F, 1000.0F, 21000.0F), ProjectionType.ORTHOGRAPHIC);

            try {
                this.id_4030(var8);
                int var11 = this.id_0659(Math.max(1.0F, var5), Math.max(1, var4));
                this.id_4029(var8, var9, var11, var1, var2, Math.max(this.id_4032(), var2 + 16.0F), var3, var6, var7);
            } finally {
                var10.popMatrix();
                RenderSystem.restoreProjectionMatrix();
                var8.beginWrite(true);
            }
        }
    }

    private void Cls_062(Cls_788 var1) {
        var1.setup();
        var1.beginWrite(true);
    }

    private float id_4032() {
        return mc.gameRenderer == null ? 1024.0F : Math.max(64.0F, mc.gameRenderer.getFarPlaneDistance());
    }

    private void id_4028() {
        this.id_4033(0.0F, 0.0F, this.id_4026, this.id_4027);
    }

    private void id_4033(float var1, float var2, float var3, float var4) {
        BufferBuilder var5 = RenderSystem.renderThreadTesselator().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
        var5.vertex(var1, var2, 0.0F).texture(0.0F, 1.0F).color(-1);
        var5.vertex(var1, var2 + var4, 0.0F).texture(0.0F, 0.0F).color(-1);
        var5.vertex(var1 + var3, var2 + var4, 0.0F).texture(1.0F, 0.0F).color(-1);
        var5.vertex(var1 + var3, var2, 0.0F).texture(1.0F, 1.0F).color(-1);
        BufferRenderer.drawWithGlobalProgram(var5.end());
    }

    private static String[] fmr5fi4q0v3mob(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }
}
