package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;
import net.minecraft.client.texture.AbstractTexture;
import net.minecraft.util.Identifier;
import net.minecraft.client.MinecraftClient;

public class MenuFontBuilder {
    private String name = "?";
    private Identifier fontsMsdfTexture;
    private Identifier fontsMsdfTexture2;

    public MenuFontBuilder() {
    }

    public MenuFontBuilder computeMenuFontBuilder(String file) {
        this.fontsMsdfTexture = Identifier.of("moondlc", "fonts/msdf/" + file + ".json");
        return this;
    }

    public MenuFontBuilder withName(String name) {
        this.name = name;
        return this;
    }

    private static MenuFontGlyph createMenuFontGlyph(float width, float height, MenuGlyphData g) {
        return new MenuFontGlyph(g, width, height);
    }

    public MenuFontBuilder id_5754(String file) {
        this.fontsMsdfTexture2 = Identifier.of("moondlc", "fonts/msdf/" + file + ".png");
        return this;
    }

    public MenuFont getMenuFont() {
        MenuFontData menuFontData = (MenuFontData)MenuJsonResources.fromJson(this.fontsMsdfTexture, MenuFontData.class);
        AbstractTexture texture = MinecraftClient.getInstance().getTextureManager().getTexture(this.fontsMsdfTexture2);
        if (menuFontData == null) {
            throw new RuntimeException(
                "Failed to read font data file: " + this.fontsMsdfTexture.toString() + "; Are you sure this is json file? Try to check the correctness of its syntax."
            );
        }

        RenderSystem.recordRenderCall(() -> id_5762(texture));
        float width = menuFontData.atlas().width();
        float height = menuFontData.atlas().height();
        Map glyphs = (Map)menuFontData.glyphs().stream().collect(Collectors.toMap(g -> ((Integer)((MenuGlyphData)g).unicode()), g -> createMenuFontGlyph(width, height, (MenuGlyphData)g)));
        HashMap map = new HashMap();
        menuFontData.kernings().forEach(k -> id_5763(map, (MenuKerning)k));
        return new MenuFont(this.name, texture, menuFontData.atlas(), menuFontData.metrics(), glyphs, map);
    }

    private static void id_5762(AbstractTexture texture) {
        texture.setFilter(true, false);
    }

    private static void id_5763(Map map2, MenuKerning k) {
        Map map = (Map)map2.get(k.leftChar());
        if (map == null) {
            map = new HashMap();
            map2.put(k.leftChar(), map);
        }

        map.put(k.rightChar(), k.advance());
    }
}
