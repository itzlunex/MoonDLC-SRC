package us.m0vy.moondlc.m0vyguard;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public final class MenuFontData {
    private MenuAtlasInfo atlas;
    private MenuFontMetrics metrics;
    private List<MenuGlyphData> glyphs;
    @SerializedName("kerning")
    private List<MenuKerning> kernings;

    public MenuFontMetrics metrics() {
        return this.metrics;
    }

    public MenuAtlasInfo atlas() {
        return this.atlas;
    }

    public List glyphs() {
        return this.glyphs;
    }

    public List kernings() {
        return this.kernings;
    }
}
