package us.m0vy.moondlc.m0vyguard;

import com.google.common.base.Supplier;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.util.Identifier;
import net.minecraft.client.render.VertexFormat.DrawMode;

public class MenuBlurRenderer implements ClientHolder, MenuWindowAccess {
    public static Supplier supplier;
    public static Supplier supplier2;
    private long lastTime = 0L;
    private static MenuBlurShader kawaseDownShader;
    private static MenuBlurShader kawaseUpShader;
    private float id_4395 = 1.0F;
    private float id_5509 = 0.5F;

    public void id_5511() {
        kawaseDownShader = new MenuBlurShader(Identifier.of("moondlc", "kawase_down/data"));
        kawaseUpShader = new MenuBlurShader(Identifier.of("moondlc", "kawase_up/data"));
    }

    public void id_5512(float var1) {
        this.id_4395 = var1;
    }

    public void id_2619(float var1) {
        this.id_5509 = var1;
    }

    private void id_5513(float var1, float var2, float scaledWidth, float scaledHeight) {
        byte argb = -1;
        BufferBuilder buffer = RenderSystem.renderThreadTesselator().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
        buffer.vertex(var1, var2, 0.0F).texture(0.0F, 1.0F).color(argb);
        buffer.vertex(var1, var2 + scaledHeight, 0.0F).texture(0.0F, 0.0F).color(argb);
        buffer.vertex(var1 + scaledWidth, var2 + scaledHeight, 0.0F).texture(1.0F, 0.0F).color(argb);
        buffer.vertex(var1 + scaledWidth, var2, 0.0F).texture(1.0F, 1.0F).color(argb);
        BufferRenderer.drawWithGlobalProgram(buffer.end());
    }

    public static int getColorAttachment() {
        return ((ScaledFramebuffer)supplier2.get()).getColorAttachment();
    }

    public void id_5515() {
        if (kawaseDownShader == null || kawaseUpShader == null || supplier == null || supplier2 == null || kawaseDownShader.getUniform("Offset") == null) {
            return;
        }
        if (kawaseDownShader != null && kawaseUpShader != null) {
            long now = System.currentTimeMillis();
            if (now - this.lastTime > 25L) {
                this.lastTime = now;
                this.id_4395 = 1.0F;
                ScaledFramebuffer supplier3 = (ScaledFramebuffer)supplier.get();
                ScaledFramebuffer supplier22 = (ScaledFramebuffer)supplier2.get();
                supplier3.setDownscale(this.id_5509).setLinear();
                supplier22.setDownscale(this.id_5509).setLinear();
                RenderSystem.enableBlend();
                RenderSystem.defaultBlendFunc();
                kawaseDownShader.getShaderProgram();
                kawaseDownShader.id_5516(this.id_4395, mc.getFramebuffer().textureWidth, mc.getFramebuffer().textureHeight);
                supplier3.setup();
                mc.getFramebuffer().beginRead();
                RenderSystem.setShaderTexture(0, mc.getFramebuffer().getColorAttachment());
                this.id_5513(0.0F, 0.0F, WINDOW.getScaledWidth(), WINDOW.getScaledHeight());
                supplier3.stop();
                ScaledFramebuffer[] scaledFramebuffers = new ScaledFramebuffer[]{supplier3, supplier22};

                for (int i = 1; i < 3; i++) {
                    int var8 = i % 2;
                    scaledFramebuffers[var8].setup();
                    scaledFramebuffers[(var8 + 1) % 2].beginRead();
                    RenderSystem.setShaderTexture(0, scaledFramebuffers[(var8 + 1) % 2].getColorAttachment());
                    kawaseDownShader.id_5516(this.id_4395, scaledFramebuffers[(var8 + 1) % 2].textureWidth, scaledFramebuffers[(var8 + 1) % 2].textureHeight);
                    this.id_5513(0.0F, 0.0F, WINDOW.getScaledWidth(), WINDOW.getScaledHeight());
                    scaledFramebuffers[(var8 + 1) % 2].endRead();
                    scaledFramebuffers[var8].stop();
                }

                kawaseUpShader.getShaderProgram();

                for (int i = 0; i < 3; i++) {
                    int var10 = i % 2;
                    scaledFramebuffers[(var10 + 1) % 2].setup();
                    scaledFramebuffers[var10].beginRead();
                    RenderSystem.setShaderTexture(0, scaledFramebuffers[var10].getColorAttachment());
                    kawaseUpShader.id_5516(this.id_4395, scaledFramebuffers[var10].textureWidth, scaledFramebuffers[var10].textureHeight);
                    this.id_5513(0.0F, 0.0F, WINDOW.getScaledWidth(), WINDOW.getScaledHeight());
                    scaledFramebuffers[var10].endRead();
                    scaledFramebuffers[var10].stop();
                }

                mc.getFramebuffer().endRead();
                mc.getFramebuffer().beginWrite(true);
                RenderSystem.setShaderTexture(0, 0);
                RenderSystem.enableBlend();
                RenderSystem.defaultBlendFunc();
            }
        }
    }
}
