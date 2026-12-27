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

    public Cls_369 id_1124(IModule var1, String var2, float var3, float var4) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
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

        if (this.id_2687.toPath().getFileSystem().isOpen()) {
            try {
                Files.writeString(this.id_2687.toPath(), this.id_2688.toJson(this.id_2686));
            } catch (IOException var4) {
                var4.printStackTrace();
            }
        } else {
            System.err.println("File system closed. Could not save drag data.");
        }
    }

    public void id_2703() {
        if (!this.id_2687.exists()) {
            this.id_2687.getParentFile().mkdirs();
        } else {
            try {
                String var1 = Files.readString(this.id_2687.toPath());
                Map<String, Cls_369> var2 = (Map<String, Cls_369>)this.id_2688.fromJson(var1, new Cls_143(this).getType());
                if (var2 != null) {
                    for (Entry<String, Cls_369> var4 : var2.entrySet()) {
                        String var5 = (String)var4.getKey();
                        Cls_369 var6 = (Cls_369)var4.getValue();
                        if (var6 != null) {
                            Cls_369 var7 = (Cls_369)this.id_2686.get(var5);
                            if (var7 == null) {
                                var7 = this.id_2707(var5);
                            }

                            if (var7 != null) {
                                var7.setX(var6.getX());
                                var7.setY(var6.getY());
                                var7.setScale(var6.getScale());
                                this.id_2686.put(var7.getName(), var7);
                            }
                        }
                    }
                }
            } catch (IOException var10) {
                var10.printStackTrace();
            }
        }
    }

    private Cls_369 id_2707(String var1) {
        String var2 = this.id_2711(var1);
        return (Cls_369)((java.util.Collection<Cls_369>)this.id_2686.values()).stream().filter(w -> this.id_2713(var2, w)).findFirst().orElse(null);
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

    public static Cls_133 id_1797() {
        return id_2685;
    }

    public Cls_369 id_2715() {
        return ((java.util.Collection<Cls_369>)this.id_2686.values()).stream().filter(Cls_369::isActive).findFirst().orElse(null);
    }
}
