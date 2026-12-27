package us.m0vy.moondlc.m0vyguard;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.util.ArrayList;
import java.util.List;

public class Cls_828 {
    private final int id_8223;
    private final int TargetEspModule;
    private final int id_11620;
    private final boolean id_10763;
    private final List id_2213;

    public Cls_828(int var1, int var2, int var3, boolean var4, List var5) {
        this.id_8223 = var1;
        this.TargetEspModule = var2;
        this.id_11620 = var3;
        this.id_10763 = var4;
        this.id_2213 = var5;
    }

    public static Cls_828 id_1741(String var0) {
        JsonObject var1 = JsonParser.parseString(var0).getAsJsonObject();
        int var2 = var1.get("width").getAsInt();
        int var3 = var1.get("height").getAsInt();
        int var4 = var1.get("fps").getAsInt();
        boolean var5 = var1.get("loop_mode").getAsString().equals("loop");
        ArrayList var6 = new ArrayList();
        JsonArray var7 = var1.getAsJsonArray("frames");

        for (int var8 = 0; var8 < var7.size(); var8++) {
            JsonObject var9 = var7.get(var8).getAsJsonObject();
            var6.add(var9.get("file").getAsString());
        }

        return new Cls_828(var2, var3, var4, var5, var6);
    }

    public long id_6090() {
        return 1000L / this.id_11620;
    }

    private static String[] orf99lh8(String var0) {
        return var0.split("\u0001\u000e", -1);
    }

    public int id_11621() {
        return this.TargetEspModule;
    }

    public List id_11622() {
        return this.id_2213;
    }

    public boolean id_6095() {
        return this.id_10763;
    }

    public int id_11623() {
        return this.id_8223;
    }

    public int id_1318() {
        return this.id_11620;
    }

    public int id_5992() {
        return this.id_2213.size();
    }
}
