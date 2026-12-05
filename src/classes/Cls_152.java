package us.m0vy.moondlc.m0vyguard;

import com.google.gson.annotations.SerializedName;
import java.io.InputStream;
import java.util.List;

public final class Cls_152 {
    private Cls_626 atlas;
    private Cls_271 metrics;
    private List<Cls_666> glyphs;
    @SerializedName("kerning")
    private List<Cls_782> kernings;



    public Cls_271 metrics() {
        return this.metrics;
    }

    public Cls_626 atlas() {
        return this.atlas;
    }

    public List glyphs() {
        return this.glyphs;
    }

    public List kernings() {
        return this.kernings;
    }
}
