package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;

public class ShaderHandlePhase extends net.minecraft.client.render.RenderPhase.ShaderProgram {
    private final ShaderProgramHandle shaderProgramHandle;

    public ShaderHandlePhase(ShaderProgramHandle shaderProgramHandle) {
        super(shaderProgramHandle.programKey);
        this.shaderProgramHandle = shaderProgramHandle;
    }

    public void startDrawing() {
        super.startDrawing();
        net.minecraft.client.gl.ShaderProgram shader = RenderSystem.getShader();
        if (shader != null) {
            this.shaderProgramHandle.Cls_756(shader);
        }
    }
}
