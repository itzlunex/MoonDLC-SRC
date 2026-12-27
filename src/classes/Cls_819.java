package us.m0vy.moondlc.m0vyguard;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public final class Cls_819 {
    private Cls_837 atlas;
    private Cls_306 metrics;
    private List<Cls_491> glyphs;
    @SerializedName("kerning")
    private List<Cls_234> kernings;

    public Cls_306 metrics() {
        return this.metrics;
    }

    public Cls_837 atlas() {
        return this.atlas;
    }

    public List glyphs() {
        return this.glyphs;
    }

    public List kernings() {
        return this.kernings;
    }
}
