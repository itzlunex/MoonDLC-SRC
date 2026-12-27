package us.m0vy.moondlc.m0vyguard;

import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.render.VertexFormat.DrawMode;
import us.movy.moondlc.Moondlc;

public class KawaseBlurRenderer implements ClientAccess, WindowAccess {
    public static final Supplier SUPPLIER = Suppliers.memoize(KawaseBlurRenderer::setLinear);
    public static final Supplier SUPPLIER2 = Suppliers.memoize(KawaseBlurRenderer::getSetLinear);
    private final Timer timer = new Timer();
    private static KawaseBlurShader kawaseDownShader;
    private static KawaseBlurShader kawaseUpShader;
    private float id_0979 = 1.0F;
    private float id_0980 = 0.5F;
    private final ScaledFramebuffer[] scaledFramebuffers = new ScaledFramebuffer[2];

    public void id_0984() {
        if (kawaseDownShader != null && kawaseUpShader != null) {
            if (this.timer.hasElapsed(25L)) {
                Framebuffer framebuffer = mc.getFramebuffer();
                if (framebuffer != null && framebuffer.getColorAttachment() > 0 && framebuffer.textureWidth > 0 && framebuffer.textureHeight > 0) {
                    this.id_0979 = GlassSettings.id_0985();
                    float var2 = this.id_0979 - 0.5F;
                    float kawaseOffset;
                    float var4;
                    byte var5;
                    if (var2 >= 0.0F) {
                        kawaseOffset = Math.max(0.005F, var2);
                        var4 = 0.5F;
                        if (var2 > 5.0F) {
                            var5 = 7;
                        } else if (var2 > 3.0F) {
                            var5 = 5;
                        } else {
                            var5 = 3;
                        }
                    } else {
                        float var6 = MathHelper.clamp(this.id_0979 / 0.5F, 0.0F, 1.0F);
                        var4 = 1.0F - 0.5F * var6;
                        kawaseOffset = 0.005F;
                        var5 = 3;
                    }

                    ScaledFramebuffer supplier = (ScaledFramebuffer)SUPPLIER.get();
                    ScaledFramebuffer supplier2 = (ScaledFramebuffer)SUPPLIER2.get();
                    supplier.setDownscale(var4).setLinear();
                    supplier2.setDownscale(var4).setLinear();
                    RenderSystem.enableBlend();
                    RenderSystem.defaultBlendFunc();
                    int scaledWidth = WINDOW.getScaledWidth();
                    int scaledHeight = WINDOW.getScaledHeight();
                    kawaseDownShader.use();
                    kawaseDownShader.FakePlayerModule(kawaseOffset, framebuffer.textureWidth, framebuffer.textureHeight);
                    supplier.setup();
                    framebuffer.beginRead();
                    RenderSystem.setShaderTexture(0, framebuffer.getColorAttachment());
                    this.id_0987(0.0F, 0.0F, scaledWidth, scaledHeight);
                    supplier.stop();
                    ScaledFramebuffer[] scaledFramebuffers = this.scaledFramebuffers;
                    scaledFramebuffers[0] = supplier;
                    scaledFramebuffers[1] = supplier2;

                    for (int i = 1; i < var5; i++) {
                        int var12 = i & 1;
                        int var13 = var12 ^ 1;
                        ScaledFramebuffer scaledFramebuffer = scaledFramebuffers[var13];
                        ScaledFramebuffer scaledFramebuffer2 = scaledFramebuffers[var12];
                        scaledFramebuffer2.setup();
                        scaledFramebuffer.beginRead();
                        RenderSystem.setShaderTexture(0, scaledFramebuffer.getColorAttachment());
                        kawaseDownShader.FakePlayerModule(kawaseOffset, scaledFramebuffer.textureWidth, scaledFramebuffer.textureHeight);
                        this.id_0987(0.0F, 0.0F, scaledWidth, scaledHeight);
                        scaledFramebuffer.endRead();
                        scaledFramebuffer2.stop();
                    }

                    kawaseUpShader.use();

                    for (int i = 0; i < var5; i++) {
                        int var18 = i & 1;
                        int var19 = var18 ^ 1;
                        ScaledFramebuffer scaledFramebuffer = scaledFramebuffers[var18];
                        ScaledFramebuffer scaledFramebuffer2 = scaledFramebuffers[var19];
                        scaledFramebuffer2.setup();
                        scaledFramebuffer.beginRead();
                        RenderSystem.setShaderTexture(0, scaledFramebuffer.getColorAttachment());
                        kawaseUpShader.FakePlayerModule(kawaseOffset, scaledFramebuffer.textureWidth, scaledFramebuffer.textureHeight);
                        this.id_0987(0.0F, 0.0F, scaledWidth, scaledHeight);
                        scaledFramebuffer.endRead();
                        scaledFramebuffer.stop();
                    }

                    framebuffer.endRead();
                    framebuffer.beginWrite(true);
                    RenderSystem.setShaderTexture(0, 0);
                    RenderSystem.enableBlend();
                    RenderSystem.defaultBlendFunc();
                }
            }
        }
    }

    private static ScaledFramebuffer setLinear() {
        return new ScaledFramebuffer(false).setLinear();
    }

    public void Cls_054(float var1) {
        this.id_0980 = var1;
    }

    public static int getColorAttachment() {
        return ((ScaledFramebuffer)SUPPLIER2.get()).getColorAttachment();
    }

    public void id_0989(float var1) {
        this.id_0979 = var1;
    }

    private void id_0987(float var1, float var2, float scaledWidth, float scaledHeight) {
        byte argb = -1;
        BufferBuilder buffer = RenderSystem.renderThreadTesselator().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
        buffer.vertex(var1, var2, 0.0F).texture(0.0F, 1.0F).color(argb);
        buffer.vertex(var1, var2 + scaledHeight, 0.0F).texture(0.0F, 0.0F).color(argb);
        buffer.vertex(var1 + scaledWidth, var2 + scaledHeight, 0.0F).texture(1.0F, 0.0F).color(argb);
        buffer.vertex(var1 + scaledWidth, var2, 0.0F).texture(1.0F, 1.0F).color(argb);
        BufferRenderer.drawWithGlobalProgram(buffer.end());
    }

    private static ScaledFramebuffer getSetLinear() {
        return new ScaledFramebuffer(false).setLinear();
    }

    public void id_0990() {
        kawaseDownShader = new KawaseBlurShader(Moondlc.id("kawase_down/data"));
        kawaseUpShader = new KawaseBlurShader(Moondlc.id("kawase_up/data"));
    }
}
