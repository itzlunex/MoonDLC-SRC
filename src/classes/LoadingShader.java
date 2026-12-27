package us.m0vy.moondlc.m0vyguard;

import net.minecraft.client.gl.GlUniform;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.util.Identifier;

public class LoadingShader extends ShaderProgramHandle {
    private GlUniform sizeUniform;
    private GlUniform progressUniform;

    public LoadingShader(Identifier identifier) {
        super(identifier, VertexFormats.POSITION_COLOR);
    }

    @Override
    protected void onLoaded() {
        this.sizeUniform = this.getUniform("Size");
        this.progressUniform = this.getUniform("Progress");
    }

    public void id_10927(float var1, float var2, float var3) {
        if (this.sizeUniform == null) {
            this.sizeUniform = this.getUniform("Size");
        }

        if (this.progressUniform == null) {
            this.progressUniform = this.getUniform("Progress");
        }

        if (this.sizeUniform != null) {
            this.sizeUniform.set(var1, var2);
        }

        if (this.progressUniform != null) {
            this.progressUniform.set(var3);
        }
    }
}
