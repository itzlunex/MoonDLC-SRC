package us.m0vy.moondlc.m0vyguard;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.util.ArrayList;
import java.util.List;

public class GifMetadata {
    private final int id_8223;
    private final int TargetEspModule;
    private final int id_11620;
    private final boolean id_10763;
    private final List list;

    public GifMetadata(int var1, int var2, int var3, boolean var4, List list) {
        this.id_8223 = var1;
        this.TargetEspModule = var2;
        this.id_11620 = var3;
        this.id_10763 = var4;
        this.list = list;
    }

    public static GifMetadata create(String output2) {
        JsonObject json = JsonParser.parseString(output2).getAsJsonObject();
        int var2 = json.get("width").getAsInt();
        int var3 = json.get("height").getAsInt();
        int var4 = json.get("fps").getAsInt();
        boolean var5 = json.get("loop_mode").getAsString().equals("loop");
        ArrayList list = new ArrayList();
        JsonArray frames = json.getAsJsonArray("frames");

        for (int i = 0; i < frames.size(); i++) {
            JsonObject json2 = frames.get(i).getAsJsonObject();
            list.add(json2.get("file").getAsString());
        }

        return new GifMetadata(var2, var3, var4, var5, list);
    }

    public long id_6090() {
        return 1000L / this.id_11620;
    }

    public int id_11621() {
        return this.TargetEspModule;
    }

    public List getList() {
        return this.list;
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

    public int getListCount() {
        return this.list.size();
    }
}
