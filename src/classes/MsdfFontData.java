package us.m0vy.moondlc.m0vyguard;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public final class MsdfFontData {
    private MsdfAtlasInfo atlas;
    private MsdfFontMetrics metrics;
    private List<MsdfGlyphData> glyphs;
    @SerializedName("kerning")
    private List<MsdfKerning> kernings;

    public MsdfFontMetrics metrics() {
        return this.metrics;
    }

    public MsdfAtlasInfo atlas() {
        return this.atlas;
    }

    public List glyphs() {
        return this.glyphs;
    }

    public List kernings() {
        return this.kernings;
    }
}
