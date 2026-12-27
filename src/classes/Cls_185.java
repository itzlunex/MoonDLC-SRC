package us.m0vy.moondlc.m0vyguard;

import java.awt.Color;
import net.minecraft.client.render.VertexFormat;
import net.minecraft.util.Identifier;
import net.minecraft.client.gl.ShaderProgram;

public class Cls_185 extends Cls_733 {
    public Cls_185(Identifier var1, VertexFormat var2) {
        super(var1, var2);
    }

    @Override
    public void Cls_756(ShaderProgram var1) {
        if (id_3566()) {
            throw null;
        }

        if (ChamsModule.id_3561 != null) {
            ChamsModule.id_3561.id_2120(var1, Color.WHITE, 0.0F);
        }
    }

    private static String[] ss05kin06oo(String var0) {
        return var0.split("\b\u0012", -1);
    }

    private static boolean id_3566() {
        return Cls_834.id_0025();
    }
}
