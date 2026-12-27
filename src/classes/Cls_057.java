package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.class_290;
import net.minecraft.class_293;
import net.minecraft.class_5944;

public class Cls_057 extends Cls_419 {
    protected Cls_258 id_1186;

    public Cls_057(Cls_481 var1) {
        this(var1.id_0250());
    }

    public Cls_057(Cls_258 var1) {
        super(class_290.field_1575);
        this.id_1186 = var1;
    }

    public Cls_057(class_293 var1, Cls_258 var2) {
        super(var1);
        this.id_1186 = var2;
    }

    @Override
    public void id_0253() {
        if (this.id_1186 == null || this.id_1186.id_1187() == 0 || Cls_372.id_1188 == null) {
            net.minecraft.class_9801 built = this.id_7162.method_60794();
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
        class_5944 var4 = RenderSystem.setShader(Cls_372.id_1188);
        var4.method_34582("Range").method_1251(this.id_1186.id_1189().range());
        var4.method_34582("Thickness").method_1251(var1);
        var4.method_34582("Smoothness").method_1251(var2);
        var4.method_34582("EnableFadeout").method_35649(0);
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
