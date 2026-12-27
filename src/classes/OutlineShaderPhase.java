package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;

public class OutlineShaderPhase extends net.minecraft.client.render.RenderPhase.ShaderProgram {
    private final ShaderProgramHandle shaderProgramHandle;
    private final float id_0002;

    public OutlineShaderPhase(ShaderProgramHandle shaderProgramHandle, float var2) {
        super(shaderProgramHandle.getProgramKey());
        this.shaderProgramHandle = shaderProgramHandle;
        this.id_0002 = var2;
    }

    public boolean equals(Object object) {
        return !(object instanceof OutlineShaderPhase outlineShaderPhase) ? false : this.shaderProgramHandle.equals(outlineShaderPhase.shaderProgramHandle) && this.id_0002 == outlineShaderPhase.id_0002;
    }

    public int hashCode() {
        return this.shaderProgramHandle.hashCode() ^ Float.hashCode(this.id_0002);
    }

    public void startDrawing() {
        super.startDrawing();
        net.minecraft.client.gl.ShaderProgram shader = RenderSystem.getShader();
        if (shader != null) {
            this.shaderProgramHandle.Cls_756(shader);
            if (shader.getUniform("OutlineStrength") != null) {
                shader.getUniform("OutlineStrength").set(this.id_0002);
            }
        }
    }
}
