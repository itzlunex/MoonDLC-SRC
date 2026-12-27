package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;
import net.minecraft.client.texture.AbstractTexture;
import net.minecraft.util.Identifier;
import net.minecraft.client.MinecraftClient;

public class BasicFontBuilder {
    private String name;
    private Identifier identifier;
    private Identifier identifier2;

    public BasicFontBuilder computeBasicFontBuilder(String name) {
        this.name = name;
        this.identifier = Identifier.of("MoonDLC".toLowerCase(), "fonts/" + name + ".json");
        this.identifier2 = Identifier.of("MoonDLC".toLowerCase(), "fonts/" + name + ".png");
        return this;
    }

    public BasicFont getBasicFont() {
        BasicFontData basicFontData = (BasicFontData)BasicJsonResources.fromJson(this.identifier, BasicFontData.class);
        AbstractTexture texture = MinecraftClient.getInstance().getTextureManager().getTexture(this.identifier2);
        if (basicFontData == null) {
            throw new RuntimeException(
                "Failed to read font data file: " + this.identifier.toString() + "; Are you sure this is json file? Try to check the correctness of its syntax."
            );
        }

        RenderSystem.recordRenderCall(() -> id_8336(texture));
        float width = basicFontData.atlas().width();
        float height = basicFontData.atlas().height();
        Map glyphs = (Map)basicFontData.glyphs().stream().collect(Collectors.toMap(g -> ((BasicGlyphData)g).unicode(), g -> createBasicFontGlyph(width, height, (BasicGlyphData)g)));
        HashMap map = new HashMap();
        basicFontData.kernings().forEach(k -> id_8338(map, (BasicKerning)k));
        return new BasicFont(this.name, texture, basicFontData.atlas(), basicFontData.metrics(), glyphs, map);
    }

    private static void id_8336(AbstractTexture texture) {
        texture.setFilter(true, false);
    }

    private static void id_8338(Map map2, BasicKerning k) {
        Map map = (Map)map2.get(k.leftChar());
        if (map == null) {
            map = new HashMap();
            map2.put(k.leftChar(), map);
        }

        map.put(k.rightChar(), k.advance());
    }

    private static BasicFontGlyph createBasicFontGlyph(float width, float height, BasicGlyphData g) {
        return new BasicFontGlyph(g, width, height);
    }
}
