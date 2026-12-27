package us.m0vy.moondlc.m0vyguard;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public final class BasicFontData {
    private BasicAtlasInfo atlas;
    private BasicFontMetrics metrics;
    private List<BasicGlyphData> glyphs;
    @SerializedName("kerning")
    private List<BasicKerning> kernings;

    public BasicFontMetrics metrics() {
        return this.metrics;
    }

    public BasicAtlasInfo atlas() {
        return this.atlas;
    }

    public List glyphs() {
        return this.glyphs;
    }

    public List kernings() {
        return this.kernings;
    }
}
