package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;
import net.minecraft.client.texture.AbstractTexture;
import net.minecraft.util.Identifier;
import net.minecraft.client.MinecraftClient;
import us.movy.moondlc.Moondlc;

public class MsdfFontBuilder {
    private String name = "?";
    private Identifier fontsMsdfTexture;
    private Identifier fontsMsdfTexture2;
    private static final int id_2948 = 1613722933;
    private static final int id_2949 = -1843696260;

    public MsdfFontBuilder() {
    }

    private static void id_2951(AbstractTexture texture) {
        texture.setFilter(true, false);
    }

    private static FontGlyph createFontGlyph(float width, float height, MsdfGlyphData g) {
        return new FontGlyph(g, width, height);
    }

    public MsdfFontBuilder withName(String name) {
        this.name = name;
        return this;
    }

    private static void id_0660(Map map2, MsdfKerning k) {
        Map map = (Map)map2.get(k.leftChar());
        if (map == null) {
            map = new HashMap();
            map2.put(k.leftChar(), map);
        }

        map.put(k.rightChar(), k.advance());
    }

    public MsdfFontBuilder computeMsdfFontBuilder(String file) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        }

        this.fontsMsdfTexture = Identifier.of(Moondlc.NAMESPACE, "fonts/msdf/" + file + ".json");
        return this;
    }

    public MsdfFontBuilder id_0956(String file) {
        this.fontsMsdfTexture2 = Identifier.of(Moondlc.NAMESPACE, "fonts/msdf/" + file + ".png");
        return this;
    }

    public MsdfFont getMsdfFont() {
        MsdfFontData msdfFontData = (MsdfFontData)MsdfJsonResources.fromJson(this.fontsMsdfTexture, MsdfFontData.class);
        AbstractTexture texture = MinecraftClient.getInstance().getTextureManager().getTexture(this.fontsMsdfTexture2);
        if (msdfFontData == null) {
            throw new RuntimeException(
                "Failed to read font data file: " + this.fontsMsdfTexture.toString() + "; Are you sure this is json file? Try to check the correctness of its syntax."
            );
        }

        RenderSystem.recordRenderCall(() -> id_2951(texture));
        float width = msdfFontData.atlas().width();
        float height = msdfFontData.atlas().height();
        Map glyphs = (Map)msdfFontData.glyphs().stream().collect(Collectors.toMap(g -> ((Integer)((MsdfGlyphData)g).unicode()), g -> createFontGlyph(width, height, (MsdfGlyphData)g)));
        HashMap map = new HashMap();
        msdfFontData.kernings().forEach(k -> id_0660(map, (MsdfKerning)k));
        return new MsdfFont(this.name, texture, msdfFontData.atlas(), msdfFontData.metrics(), glyphs, map);
    }
}
