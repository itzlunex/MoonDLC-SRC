package us.m0vy.moondlc.m0vyguard;

import net.minecraft.client.gl.GlUniform;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.util.Identifier;

public class MenuBlurShader extends ShaderHandle implements MenuWindowAccess {
    private GlUniform resolutionUniform;
    private GlUniform offsetUniform;
    private GlUniform saturationUniform;
    private GlUniform tintIntensityUniform;
    private GlUniform tintColorUniform;

    public MenuBlurShader(Identifier identifier) {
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

    public void id_5516(float var1, int textureWidth, int textureHeight) {
        this.offsetUniform.set(var1);
        float var4 = textureWidth > 0 ? 1.0F / textureWidth : 0.0F;
        float var5 = textureHeight > 0 ? 1.0F / textureHeight : 0.0F;
        this.resolutionUniform.set(var4, var5);
        this.saturationUniform.set(1.0F);
        this.tintIntensityUniform.set(0.0F);
        this.tintColorUniform.set(1.0F, 1.0F, 1.0F);
    }

    public void Cls_292(float var1) {
        this.offsetUniform.set(var1);
        this.resolutionUniform.set(1.0F / WINDOW.getScaledWidth(), 1.0F / WINDOW.getScaledHeight());
        this.saturationUniform.set(1.0F);
        this.tintIntensityUniform.set(0.0F);
        this.tintColorUniform.set(1.0F, 1.0F, 1.0F);
    }
}
