package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;
import net.minecraft.client.texture.AbstractTexture;
import net.minecraft.util.Identifier;
import net.minecraft.client.MinecraftClient;

public class Cls_490 {
    private String id_5120;
    private Identifier id_0303;
    private Identifier id_5465;

    public Cls_490 id_2603(String var1) {
        this.id_5120 = var1;
        this.id_0303 = Identifier.of("MoonDLC".toLowerCase(), "fonts/" + var1 + ".json");
        this.id_5465 = Identifier.of("MoonDLC".toLowerCase(), "fonts/" + var1 + ".png");
        return this;
    }

    public Cls_148 id_2604() {
        Cls_646 var1 = (Cls_646)Cls_713.id_2528(this.id_0303, Cls_646.class);
        AbstractTexture var2 = MinecraftClient.getInstance().getTextureManager().getTexture(this.id_5465);
        if (var1 == null) {
            throw new RuntimeException(
                "Failed to read font data file: " + this.id_0303.toString() + "; Are you sure this is json file? Try to check the correctness of its syntax."
            );
        }

        RenderSystem.recordRenderCall(() -> id_8336(var2));
        float var3 = var1.atlas().width();
        float var4 = var1.atlas().height();
        Map var5 = (Map)var1.glyphs().stream().collect(Collectors.toMap(g -> ((Cls_075)g).unicode(), g -> id_8337(var3, var4, (Cls_075)g)));
        HashMap var6 = new HashMap();
        var1.kernings().forEach(k -> id_8338(var6, (Cls_836)k));
        return new Cls_148(this.id_5120, var2, var1.atlas(), var1.metrics(), var5, var6);
    }

    private static void id_8336(AbstractTexture var0) {
        var0.setFilter(true, false);
    }

    private static void id_8338(Map var0, Cls_836 var1) {
        Map var2 = (Map)var0.get(var1.leftChar());
        if (var2 == null) {
            var2 = new HashMap();
            var0.put(var1.leftChar(), var2);
        }

        var2.put(var1.rightChar(), var1.advance());
    }

    private static Cls_688 id_8337(float var0, float var1, Cls_075 var2) {
        return new Cls_688(var2, var0, var1);
    }
}
