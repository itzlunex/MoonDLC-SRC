package us.m0vy.moondlc.m0vyguard;

import net.minecraft.client.gl.GlUniform;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.util.Identifier;

public class KawaseBlurShader extends ShaderProgramHandle implements WindowAccess {
    private GlUniform resolutionUniform;
    private GlUniform offsetUniform;
    private GlUniform saturationUniform;
    private GlUniform tintIntensityUniform;
    private GlUniform tintColorUniform;

    public KawaseBlurShader(Identifier identifier) {
        super(identifier, VertexFormats.POSITION_TEXTURE_COLOR);
    }

    @Override
    protected void onLoaded() {
        this.resolutionUniform = this.getUniform("Resolution");
        this.offsetUniform = this.getUniform("Offset");
        this.saturationUniform = this.getUniform("Saturation");
        this.tintIntensityUniform = this.getUniform("TintIntensity");
        this.tintColorUniform = this.getUniform("TintColor");
        super.onLoaded();
    }

    public void id_7192(float var1) {
        this.offsetUniform.set(var1);
        this.resolutionUniform.set(1.0F / WINDOW.getScaledWidth(), 1.0F / WINDOW.getScaledHeight());
        this.saturationUniform.set(1.0F);
        this.tintIntensityUniform.set(0.0F);
        this.tintColorUniform.set(1.0F, 1.0F, 1.0F);
    }

    public void FakePlayerModule(float kawaseOffset, int textureWidth, int textureHeight) {
        if (this.offsetUniform == null || this.resolutionUniform == null || this.saturationUniform == null || this.tintIntensityUniform == null || this.tintColorUniform == null) {
            return;
        }
        this.offsetUniform.set(kawaseOffset);
        float var4 = textureWidth > 0 ? 1.0F / textureWidth : 0.0F;
        float var5 = textureHeight > 0 ? 1.0F / textureHeight : 0.0F;
        this.resolutionUniform.set(var4, var5);
        this.saturationUniform.set(1.0F);
        this.tintIntensityUniform.set(0.0F);
        this.tintColorUniform.set(1.0F, 1.0F, 1.0F);
    }
}
