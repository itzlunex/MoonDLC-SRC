package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;
import net.minecraft.client.texture.AbstractTexture;
import net.minecraft.util.Identifier;
import net.minecraft.client.MinecraftClient;
import us.movy.moondlc.Moondlc;

public class Cls_153 {
    private String id_2946 = "?";
    private Identifier Cls_247;
    private Identifier id_2947;
    private static final int id_2948 = 1613722933;
    private static final int id_2949 = -1843696260;

    public Cls_153() {
    }

    private static void id_2951(AbstractTexture var0) {
        var0.setFilter(true, false);
    }

    private static Cls_030 Cls_801(float var0, float var1, Cls_491 var2) {
        return new Cls_030(var2, var0, var1);
    }

    public Cls_153 id_1252(String var1) {
        this.id_2946 = var1;
        return this;
    }

    private static void id_0660(Map var0, Cls_234 var1) {
        Map var2 = (Map)var0.get(var1.leftChar());
        if (var2 == null) {
            var2 = new HashMap();
            var0.put(var1.leftChar(), var2);
        }

        var2.put(var1.rightChar(), var1.advance());
    }

    public Cls_153 id_2953(String var1) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        this.Cls_247 = Identifier.of(Moondlc.id_2669, "fonts/msdf/" + var1 + ".json");
        return this;
    }

    public Cls_153 id_0956(String var1) {
        this.id_2947 = Identifier.of(Moondlc.id_2669, "fonts/msdf/" + var1 + ".png");
        return this;
    }

    public Cls_258 id_2955() {
        Cls_819 var1 = (Cls_819)Cls_534.id_1736(this.Cls_247, Cls_819.class);
        AbstractTexture var2 = MinecraftClient.getInstance().getTextureManager().getTexture(this.id_2947);
        if (var1 == null) {
            throw new RuntimeException(
                "Failed to read font data file: " + this.Cls_247.toString() + "; Are you sure this is json file? Try to check the correctness of its syntax."
            );
        }

        RenderSystem.recordRenderCall(() -> id_2951(var2));
        float var3 = var1.atlas().width();
        float var4 = var1.atlas().height();
        Map var5 = (Map)var1.glyphs().stream().collect(Collectors.toMap(g -> ((Integer)((Cls_491)g).unicode()), g -> Cls_801(var3, var4, (Cls_491)g)));
        HashMap var6 = new HashMap();
        var1.kernings().forEach(k -> id_0660(var6, (Cls_234)k));
        return new Cls_258(this.id_2946, var2, var1.atlas(), var1.metrics(), var5, var6);
    }
}
