package us.m0vy.moondlc.m0vyguard;

import java.awt.Color;
import net.minecraft.client.render.VertexFormat;
import net.minecraft.util.Identifier;
import net.minecraft.client.gl.ShaderProgram;

public class Cls_181 extends Cls_733 {
    public Cls_181(Identifier var1, VertexFormat var2) {
        super(var1, var2);
    }

    @Override
    public void Cls_756(ShaderProgram var1) {
        if (ChamsModule.id_3561 != null) {
            ChamsModule.id_3561.id_2120(var1, Color.WHITE, 0.0F);
        }
    }

    private static String[] gl9a8shru90w(String var0) {
        return var0.split("\u0003\u0013", -1);
    }
}
