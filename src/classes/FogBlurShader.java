package us.m0vy.moondlc.m0vyguard;

import net.minecraft.client.gl.GlUniform;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.util.Identifier;

public class FogBlurShader extends ShaderProgramHandle {
    private GlUniform fogParamsUniform;
    private GlUniform blurStrengthUniform;
    private GlUniform blurFloorUniform;
    private GlUniform skipSkyUniform;

    public FogBlurShader(Identifier identifier) {
        super(identifier, VertexFormats.POSITION_TEXTURE_COLOR);
    }

    @Override
    protected void onLoaded() {
        this.fogParamsUniform = this.getUniform("FogParams");
        this.blurStrengthUniform = this.getUniform("BlurStrength");
        this.blurFloorUniform = this.getUniform("BlurFloor");
        this.skipSkyUniform = this.getUniform("SkipSky");
        super.onLoaded();
    }

    public void id_3645(float blurStart, float blurEnd, float var3, float var4, float strength, float var6, boolean skipSky) {
        if (this.fogParamsUniform != null) {
            this.fogParamsUniform.set(blurStart, blurEnd, var3, var4);
        }

        if (this.blurStrengthUniform != null) {
            this.blurStrengthUniform.set(strength);
        }

        if (this.blurFloorUniform != null) {
            this.blurFloorUniform.set(var6);
        }

        if (this.skipSkyUniform != null) {
            this.skipSkyUniform.set(skipSky ? 1.0F : 0.0F);
        }
    }
}
