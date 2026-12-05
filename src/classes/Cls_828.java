package us.m0vy.moondlc.m0vyguard;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.ArrayList;
import java.util.List;

public class Cls_828 {
    private final int id_8223;
    private final int TargetEspModule;
    private final int id_11620;
    private final boolean id_10763;
    private final List id_2213;
    private static final int ia5qv75bfk = 1027983072;
    private static final int rxzw2twz9m3v6 = -717199607;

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

    private static CallSite nt6j8frk2c19r(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8]
                        ^ Integer.rotateLeft(var4 ^ ia5qv75bfk ^ var1.hashCode() ^ var5 + rxzw2twz9m3v6 ^ var8 * -1565764617 ^ ia5qv75bfk, 11)
                        ^ rxzw2twz9m3v6
                );
            }

            String[] var9 = orf99lh8(new String(var7));
            int var10 = Integer.parseInt(var9[0]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[3], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[2], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[2], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }

    public int id_1318() {
        return this.id_11620;
    }

    public int id_5992() {
        return this.id_2213.size();
    }
}
