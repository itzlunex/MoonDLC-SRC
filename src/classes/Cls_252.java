package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.gl.ShaderProgramKeys;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.render.VertexFormat;
import net.minecraft.client.util.math.MatrixStack;

public class Cls_252 extends Cls_419 {
    private final MatrixStack id_5122;

    public Cls_252(VertexFormat var1, MatrixStack var2) {
        super(var1);
        this.id_5122 = var2;
    }

    public Cls_252(MatrixStack var1) {
        super(VertexFormats.POSITION_COLOR);
        this.id_5122 = var1;
    }

    @Override
    public void id_0253() {
        RenderSystem.setShader(ShaderProgramKeys.POSITION_COLOR);
        Cls_097.id_1959();
        this.id_1190();
        Cls_097.id_1960();
        if (id_1191 == this) {
            id_1191 = null;
        }
    }

    public MatrixStack id_1963() {
        return this.id_5122;
    }

    private static String[] x01kgws81ti213(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }
}
