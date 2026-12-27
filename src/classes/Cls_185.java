package us.m0vy.moondlc.m0vyguard;

import java.awt.Color;
import net.minecraft.client.render.VertexFormat;
import net.minecraft.util.Identifier;
import net.minecraft.client.gl.ShaderProgram;

public class Cls_185 extends ShaderProgramHandle {
    public Cls_185(Identifier identifier, VertexFormat positionTextureColor) {
        super(identifier, positionTextureColor);
    }

    @Override
    public void Cls_756(ShaderProgram shaderProgram) {
        if (LauncherSession.isTampered()) {
            throw null;
        }

        if (ChamsModule.instance != null) {
            ChamsModule.instance.setTintUniforms(shaderProgram, Color.WHITE, 0.0F);
        }
    }
}
