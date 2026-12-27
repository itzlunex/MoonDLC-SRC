package us.m0vy.moondlc.m0vyguard;

import net.minecraft.client.gl.GlUniform;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.util.Identifier;

public class AmbientSkyShader extends ShaderProgramHandle {
    private GlUniform timeUniform;
    private GlUniform accentUniform;

    public AmbientSkyShader(Identifier identifier) {
        super(identifier, VertexFormats.POSITION_TEXTURE_COLOR);
    }

    public void id_4158(float var1, ClientColor color) {
        if (this.timeUniform != null) {
            this.timeUniform.set(var1);
        }

        if (this.accentUniform != null && color != null) {
            this.accentUniform.set(color.getRed() / 255.0F, color.getGreen() / 255.0F, color.getBlue() / 255.0F);
        }
    }

    @Override
    protected void onLoaded() {
        this.timeUniform = this.getUniform("Time");
        this.accentUniform = this.getUniform("Accent");
    }
}
