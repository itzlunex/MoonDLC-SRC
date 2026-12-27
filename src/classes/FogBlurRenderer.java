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

public class FogBlurRenderer implements ClientAccess, WindowAccess {
    private final ScaledFramebuffer setLinear = new ScaledFramebuffer(false).setLinear();
    private final ScaledFramebuffer setLinear2 = new ScaledFramebuffer(false).setDownscale(0.5F).setLinear();
    private final ScaledFramebuffer setLinear3 = new ScaledFramebuffer(false).setDownscale(0.5F).setLinear();
    private final ScaledFramebuffer outputBuffer = new ScaledFramebuffer(false).setLinear();
    private KawaseBlurShader kawaseDownShader;
    private KawaseBlurShader kawaseUpShader;
    private FogBlurShader fogBlurShader;
    private int textureWidth;
    private int textureHeight;

    private int computeColorAttachment(float kawaseOffset, int iterations) {
        this.setLinear2.setDownscale(0.5F).setLinear();
        this.setLinear3.setDownscale(0.5F).setLinear();
        ScaledFramebuffer[] scaledFramebuffers = new ScaledFramebuffer[]{this.setLinear2, this.setLinear3};
        ScaledFramebuffer setLinear = this.setLinear;
        int iterations2 = Math.min(iterations, 16);
        this.kawaseDownShader.use();

        for (int i = 0; i < iterations2; i++) {
            ScaledFramebuffer setLinear2 = scaledFramebuffers[i % scaledFramebuffers.length];
            this.Cls_062(setLinear2);
            setLinear.beginRead();
            RenderSystem.setShaderTexture(0, setLinear.getColorAttachment());
            this.kawaseDownShader.FakePlayerModule(kawaseOffset, setLinear.textureWidth, setLinear.textureHeight);
            this.id_4028();
            setLinear.endRead();
            setLinear2.stop();
            setLinear = setLinear2;
        }

        this.kawaseUpShader.use();

        for (int i = 0; i < iterations2; i++) {
            ScaledFramebuffer setLinear2 = setLinear == this.setLinear2 ? this.setLinear3 : this.setLinear2;
            this.Cls_062(setLinear2);
            setLinear.beginRead();
            RenderSystem.setShaderTexture(0, setLinear.getColorAttachment());
            this.kawaseUpShader.FakePlayerModule(kawaseOffset, setLinear.textureWidth, setLinear.textureHeight);
            this.id_4028();
            setLinear.endRead();
            setLinear2.stop();
            setLinear = setLinear2;
        }

        RenderSystem.setShaderTexture(0, 0);
        return setLinear.getColorAttachment();
    }

    private void id_4029(Framebuffer framebuffer, int glId2, int glId, float blurStart, float blurEnd, float var6, float strength, float var8, boolean skipSky) {
        this.outputBuffer.setDownscale(1.0F).setLinear();
        this.Cls_062(this.outputBuffer);
        RenderSystem.disableDepthTest();
        RenderSystem.depthMask(false);
        RenderSystem.disableBlend();
        this.fogBlurShader.use();
        this.fogBlurShader.id_3645(blurStart, blurEnd, 0.05F, var6, strength, Math.max(0.0F, var8), skipSky);
        RenderSystem.setShaderTexture(0, this.setLinear.getColorAttachment());
        RenderSystem.setShaderTexture(1, glId);
        RenderSystem.setShaderTexture(2, glId2);
        this.id_4028();
        RenderSystem.setShaderTexture(0, 0);
        RenderSystem.setShaderTexture(1, 0);
        RenderSystem.setShaderTexture(2, 0);
        this.outputBuffer.stop();

        framebuffer.beginWrite(true);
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

    private void id_4030(Framebuffer framebuffer) {
        this.setLinear.setDownscale(1.0F).setLinear();
        this.Cls_062(this.setLinear);
        // Blit instead of drawing a quad: the sky is cleared with alpha 0, and position_tex_color
        // discards such pixels, which left black holes in the copy that then bled into the fog.
        GlStateManager._glBindFramebuffer(GL30.GL_READ_FRAMEBUFFER, framebuffer.fbo);
        GlStateManager._glBindFramebuffer(GL30.GL_DRAW_FRAMEBUFFER, this.setLinear.fbo);
        GlStateManager._glBlitFrameBuffer(
            0, 0, framebuffer.textureWidth, framebuffer.textureHeight, 0, 0, this.setLinear.textureWidth, this.setLinear.textureHeight, GL11.GL_COLOR_BUFFER_BIT, GL11.GL_NEAREST
        );
        this.setLinear.stop();
    }

    public void id_1994() {
        this.kawaseDownShader = new KawaseBlurShader(Moondlc.id("kawase_down/data"));
        this.kawaseUpShader = new KawaseBlurShader(Moondlc.id("kawase_up/data"));
        this.fogBlurShader = new FogBlurShader(Moondlc.id("fog_blur/data"));
    }

    public void id_4031(float blurStart, float blurEnd, float strength, int iterations, float kawaseOffset, float var6, boolean skipSky) {
        Framebuffer framebuffer = mc.getFramebuffer();
        int glId = framebuffer == null ? 0 : ((FramebufferAccessor)framebuffer).getDepthAttachment();
        if (this.kawaseDownShader != null
            && this.kawaseUpShader != null
            && this.fogBlurShader != null
            && glId > 0
            && framebuffer != null
            && framebuffer.getColorAttachment() > 0
            && framebuffer.textureWidth > 0
            && framebuffer.textureHeight > 0) {
            this.textureWidth = framebuffer.textureWidth;
            this.textureHeight = framebuffer.textureHeight;
            this.setLinear.setFixedSize(this.textureWidth, this.textureHeight);
            this.setLinear2.setFixedSize(this.textureWidth, this.textureHeight);
            this.setLinear3.setFixedSize(this.textureWidth, this.textureHeight);
            this.outputBuffer.setFixedSize(this.textureWidth, this.textureHeight);
            RenderSystem.backupProjectionMatrix();
            Matrix4fStack modelViewStack = RenderSystem.getModelViewStack();
            modelViewStack.pushMatrix();
            modelViewStack.translation(0.0F, 0.0F, -11000.0F);
            RenderSystem.setProjectionMatrix(new Matrix4f().setOrtho(0.0F, this.textureWidth, this.textureHeight, 0.0F, 1000.0F, 21000.0F), ProjectionType.ORTHOGRAPHIC);

            try {
                this.id_4030(framebuffer);
                int glId2 = this.computeColorAttachment(Math.max(1.0F, kawaseOffset), Math.max(1, iterations));
                this.id_4029(framebuffer, glId, glId2, blurStart, blurEnd, Math.max(this.id_4032(), blurEnd + 16.0F), strength, var6, skipSky);
            } finally {
                modelViewStack.popMatrix();
                RenderSystem.restoreProjectionMatrix();
                framebuffer.beginWrite(true);
            }
        }
    }

    private void Cls_062(ScaledFramebuffer setLinear2) {
        setLinear2.setup();
        setLinear2.beginWrite(true);
    }

    private float id_4032() {
        return mc.gameRenderer == null ? 1024.0F : Math.max(64.0F, mc.gameRenderer.getFarPlaneDistance());
    }

    private void id_4028() {
        this.id_4033(0.0F, 0.0F, this.textureWidth, this.textureHeight);
    }

    private void id_4033(float var1, float var2, float textureWidth, float textureHeight) {
        BufferBuilder buffer = RenderSystem.renderThreadTesselator().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
        buffer.vertex(var1, var2, 0.0F).texture(0.0F, 1.0F).color(-1);
        buffer.vertex(var1, var2 + textureHeight, 0.0F).texture(0.0F, 0.0F).color(-1);
        buffer.vertex(var1 + textureWidth, var2 + textureHeight, 0.0F).texture(1.0F, 0.0F).color(-1);
        buffer.vertex(var1 + textureWidth, var2, 0.0F).texture(1.0F, 1.0F).color(-1);
        BufferRenderer.drawWithGlobalProgram(buffer.end());
    }
}
