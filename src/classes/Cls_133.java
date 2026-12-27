package us.m0vy.moondlc.m0vyguard;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Type;
import java.nio.file.FileSystem;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;
import java.util.Map.Entry;

public class Cls_133 {
    private static final Cls_133 id_2685 = new Cls_133();
    private final LinkedHashMap id_2686 = new LinkedHashMap();
    private final File id_2687 = new File(Cls_096.id_0913 + "/drags.json");
    private final Gson id_2688 = new GsonBuilder().setPrettyPrinting().excludeFieldsWithoutExposeAnnotation().create();
    private static final int id_2689 = 1429608372;
    private static final int id_2457 = -1695464118;

    public LinkedHashMap id_2692() {
        return this.id_2686;
    }

    private static float id_2696(Cls_369 var0) {
        return var0.getScale();
    }

    private static String id_2697(String var0, int var1, int var2, int var3) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ (Integer.reverse((var1 ^ var3 ^ 1881240159) + var2 ^ var5 * -880680563) ^ id_2689) + id_2457);
        }

        return new String(var4);
    }

    private static String[] id_2695(String var0) {
        return var0.split("\u0001\u0010", -1);
    }

    public Cls_369 id_1124(IModule var1, String var2, float var3, float var4) {
        if (!id_2698()) {
            id_2699();
            throw null;
        } else {
            this.id_2686.put(var2, new Cls_369(var1, var2, var3, var4));
            return (Cls_369)this.id_2686.get(var2);
        }
    }

    public void id_1798() {
        if (!this.id_2687.exists()) {
            this.id_2687.getParentFile().mkdirs();
        }

        if (id_2700(id_2701(this.id_2687).getFileSystem())) {
            try {
                Files.writeString(id_2702(this.id_2687), this.id_2688.toJson(this.id_2686));
            } catch (IOException var4) {
                var4.printStackTrace();
            }
        } else {
            System.err.println("File system closed. Could not save drag data.");
        }
    }

    private static boolean id_2698() {
        return Cls_834.id_0021();
    }

    public void id_2703() {
        if (!this.id_2687.exists()) {
            id_2704(this.id_2687.getParentFile());
        } else {
            try {
                String var1 = Files.readString(this.id_2687.toPath());
                Map<String, Cls_369> var2 = (Map<String, Cls_369>)id_2705(this.id_2688, var1, new Cls_143(this).getType());
                if (var2 != null) {
                    for (Entry<String, Cls_369> var4 : var2.entrySet()) {
                        String var5 = (String)var4.getKey();
                        Cls_369 var6 = (Cls_369)var4.getValue();
                        if (var6 != null) {
                            Cls_369 var7 = (Cls_369)id_2706(this.id_2686, var5);
                            if (var7 == null) {
                                var7 = this.id_2707(var5);
                            }

                            if (var7 != null) {
                                var7.setX(var6.getX());
                                id_2708(var7, var6.getY());
                                var7.setScale(id_2696(var6));
                                this.id_2686.put(id_2709(var7), var7);
                            }
                        }
                    }
                }
            } catch (IOException var10) {
                id_2710(var10);
            }
        }
    }

    private Cls_369 id_2707(String var1) {
        String var2 = this.id_2711(var1);
        return (Cls_369)id_2712(((java.util.Collection<Cls_369>)this.id_2686.values()).stream().filter(w -> this.id_2713(var2, w)).findFirst(), null);
    }

    private boolean id_2713(String var1, Cls_369 var2) {
        boolean var9 = this.id_2711(var2.getName()).equalsIgnoreCase(var1);
        if (Cls_834.id_0661() == 0) {
            var9 = !var9;
        }

        return var9;
    }

    private String id_2711(String var1) {
        int var2 = var1.indexOf(32);
        return var2 >= 0 ? var1.substring(var2 + 1) : var1;
    }

    private static Collection id_2714(LinkedHashMap var0) {
        return var0.values();
    }

    private static Path id_2702(File var0) {
        return var0.toPath();
    }

    private static boolean id_2700(FileSystem var0) {
        return var0.isOpen();
    }

    private static boolean id_2704(File var0) {
        return var0.mkdirs();
    }

    private static String id_2709(Cls_369 var0) {
        return var0.getName();
    }

    private static Object id_2706(LinkedHashMap var0, Object var1) {
        return var0.get(var1);
    }

    private static void id_2699() {
        Cls_834.id_0022();
    }

    private static Path id_2701(File var0) {
        return var0.toPath();
    }

    private static void id_2708(Cls_369 var0, float var1) {
        var0.setY(var1);
    }

    private static void id_2710(IOException var0) {
        var0.printStackTrace();
    }

    private static Object id_2705(Gson var0, String var1, Type var2) {
        return var0.fromJson(var1, var2);
    }

    public static Cls_133 id_1797() {
        return id_2685;
    }

    public Cls_369 id_2715() {
        return ((java.util.Collection<Cls_369>)id_2714(this.id_2686)).stream().filter(Cls_369::isActive).findFirst().orElse(null);
    }

    private static Object id_2712(Optional var0, Object var1) {
        return var0.orElse(var1);
    }

    private static String[] l5p9l4a044gde(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }
}
