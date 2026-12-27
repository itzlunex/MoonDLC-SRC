package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.render.VertexFormat;
import net.minecraft.client.gl.ShaderProgram;

public class MsdfTextBuffer extends VertexBuffer {
    protected MsdfFont msdfFont;

    public MsdfTextBuffer(SizedFont sizedFont) {
        this(sizedFont.getFont());
    }

    public MsdfTextBuffer(MsdfFont font) {
        super(VertexFormats.POSITION_TEXTURE_COLOR);
        this.msdfFont = font;
    }

    public MsdfTextBuffer(VertexFormat format, MsdfFont semibold) {
        super(format);
        this.msdfFont = semibold;
    }

    @Override
    public void flush() {
        if (this.msdfFont == null || this.msdfFont.getGlId() == 0 || MsdfTextDrawer.msdfFontShader == null) {
            net.minecraft.client.render.BuiltBuffer built = this.buffer.endNullable();
            if (built != null) {
                built.close();
            }
            if (instance == this) {
                instance = null;
            }
            return;
        }
        float var1 = 0.05F;
        float var2 = 0.5F;
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableCull();
        RenderSystem.setShaderTexture(0, this.msdfFont.getGlId());
        ShaderProgram shaderProgram = RenderSystem.setShader(MsdfTextDrawer.msdfFontShader);
        shaderProgram.getUniform("Range").set(this.msdfFont.getMsdfAtlasInfo().range());
        shaderProgram.getUniform("Thickness").set(var1);
        shaderProgram.getUniform("Smoothness").set(var2);
        shaderProgram.getUniform("EnableFadeout").set(0);
        this.draw();
        RenderSystem.setShaderTexture(0, 0);
        RenderSystem.enableCull();
        RenderSystem.disableBlend();
        if (instance == this) {
            instance = null;
        }
    }
}
