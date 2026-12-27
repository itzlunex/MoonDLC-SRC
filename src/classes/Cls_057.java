package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.render.VertexFormat;
import net.minecraft.client.gl.ShaderProgram;

public class Cls_057 extends Cls_419 {
    protected Cls_258 id_1186;

    public Cls_057(Cls_481 var1) {
        this(var1.id_0250());
    }

    public Cls_057(Cls_258 var1) {
        super(VertexFormats.POSITION_TEXTURE_COLOR);
        this.id_1186 = var1;
    }

    public Cls_057(VertexFormat var1, Cls_258 var2) {
        super(var1);
        this.id_1186 = var2;
    }

    @Override
    public void id_0253() {
        if (this.id_1186 == null || this.id_1186.id_1187() == 0 || Cls_372.id_1188 == null) {
            net.minecraft.client.render.BuiltBuffer built = this.id_7162.endNullable();
            if (built != null) {
                built.close();
            }
            if (id_1191 == this) {
                id_1191 = null;
            }
            return;
        }
        float var1 = 0.05F;
        float var2 = 0.5F;
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableCull();
        RenderSystem.setShaderTexture(0, this.id_1186.id_1187());
        ShaderProgram var4 = RenderSystem.setShader(Cls_372.id_1188);
        var4.getUniform("Range").set(this.id_1186.id_1189().range());
        var4.getUniform("Thickness").set(var1);
        var4.getUniform("Smoothness").set(var2);
        var4.getUniform("EnableFadeout").set(0);
        this.id_1190();
        RenderSystem.setShaderTexture(0, 0);
        RenderSystem.enableCull();
        RenderSystem.disableBlend();
        if (id_1191 == this) {
            id_1191 = null;
        }
    }

    private static String[] pq0ckmwnkob(String var0) {
        return var0.split("\u0006\u000e", -1);
    }
}
