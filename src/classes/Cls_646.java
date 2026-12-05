package us.m0vy.moondlc.m0vyguard;

import com.google.gson.annotations.SerializedName;
import java.io.InputStream;
import java.util.List;

public final class Cls_646 {
    private Cls_485 atlas;
    private Cls_753 metrics;
    private List<Cls_075> glyphs;
    @SerializedName("kerning")
    private List<Cls_836> kernings;



    public Cls_753 metrics() {
        return this.metrics;
    }

    public Cls_485 atlas() {
        return this.atlas;
    }

    public List glyphs() {
        return this.glyphs;
    }

    public List kernings() {
        return this.kernings;
    }
}
