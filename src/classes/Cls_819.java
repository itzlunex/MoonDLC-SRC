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

    private static String[] anb6char(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    public List glyphs() {
        return this.glyphs;
    }

    public List kernings() {
        return this.kernings;
    }
}
