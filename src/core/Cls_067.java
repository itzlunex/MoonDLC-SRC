package us.m0vy.moondlc.m0vyguard;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Map.Entry;
import java.util.stream.Collectors;
import net.minecraft.class_310;
import net.minecraft.class_642;
import us.movy.moondlc.Moondlc;

public class Cls_067 {
    private static final Gson id_1369 = new GsonBuilder().setPrettyPrinting().create();
    private static final Cls_067 id_1370 = new Cls_067();
    private final Path id_1371;
    private String id_1372 = "default";
    private long id_1373 = System.currentTimeMillis();
    private static final int li62ka6l6w = 53924550;
    private static final int aym3edl9hwtc = -810607676;

    private Cls_067() {
        this.id_1371 = Paths.get(Cls_096.id_0220);

        try {
            Files.createDirectories(this.id_1371);
            if (!Files.exists(this.id_1371.resolve("default.moon"))) {
                this.id_1240("default");
            }
        } catch (IOException var2) {
            throw new RuntimeException("Failed to create config dir", var2);
        }
    }



    public String id_1374() {
        Path var1 = this.id_1371.resolve("last_config.txt");

        try {
            if (Files.exists(var1)) {
                String var2 = Files.readString(var1).trim();
                if (!var2.isEmpty() && this.id_1375(var2)) {
                    return var2;
                }
            }
        } catch (IOException var3) {
            System.err.printf("Failed to read last config name: %s%n", var3.getMessage());
        }

        return "default";
    }

    private long id_1376(Path var1, long var2) {
        try {
            return !Files.exists(var1) ? var2 : Files.getLastModifiedTime(var1).toMillis();
        } catch (IOException var5) {
            return var2;
        }
    }

    private JsonObject id_1377(Path var1) {
        try {
            if (!Files.exists(var1)) {
                return null;
            }

            JsonObject var2 = (JsonObject)id_1369.fromJson(Files.readString(var1), JsonObject.class);
            return var2 != null && var2.has("Metadata") && var2.get("Metadata").isJsonObject() ? var2.getAsJsonObject("Metadata") : null;
        } catch (Exception var3) {
            return null;
        }
    }

    public String id_1378() {
        return this.id_1372;
    }

    private static boolean id_1379(File var0, String var1) {
        return var1.endsWith(".moon");
    }

    private void id_1380(IModule var1, JsonObject var2) {
        if (var2.has("bind")) {
            var1.id_0942(var2.get("bind").getAsInt());
        }

        if (var2.has("bindMode")) {
            var1.id_1381("hold".equalsIgnoreCase(var2.get("bindMode").getAsString()));
        } else {
            var1.id_1381(false);
        }

        if (var2.has("settings")) {
            JsonObject var3 = var2.getAsJsonObject("settings");
            var1.id_1382().forEach(s -> id_1383(var3, var1, (Cls_113)s));
        }

        if (var2.has("enabled")) {
            var1.id_1384(var2.get("enabled").getAsBoolean(), true);
        }
    }

    public Cls_060 id_1385(String var1) {
        return this.id_1386(var1, "", Collections.emptyList(), "");
    }

    private boolean id_1387(JsonObject var1, String var2, boolean var3) {
        try {
            return var1.has(var2) && !var1.get(var2).isJsonNull() ? var1.get(var2).getAsBoolean() : var3;
        } catch (Exception var5) {
            return var3;
        }
    }

    public List id_1236(String var1) {
        Path var2 = this.id_1388(var1);
        JsonObject var3 = this.id_1377(var2);
        if (var3 != null && var3.has("tags") && var3.get("tags").isJsonArray()) {
            ArrayList<String> var4 = new ArrayList<>();
            var3.getAsJsonArray("tags").forEach(e -> id_1389(var4, e));
            if (!var4.isEmpty()) {
                return var4;
            }
        }

        return List.of("HvH", "Visuals");
    }

    public void Cls_331(String var1, String var2, List<String> var3, String var4) {
        Path var5 = this.id_1388(var1);
        if (Files.exists(var5)) {
            try {
                JsonObject var6 = (JsonObject)id_1369.fromJson(Files.readString(var5), JsonObject.class);
                if (var6 == null) {
                    var6 = new JsonObject();
                }

                JsonObject var7 = var6.has("Metadata") && var6.get("Metadata").isJsonObject() ? var6.getAsJsonObject("Metadata") : new JsonObject();
                if (var2 != null) {
                    var7.addProperty("description", var2);
                }

                if (var4 != null) {
                    var7.addProperty("imagePath", var4);
                }

                if (var3 != null) {
                    JsonArray var8 = new JsonArray();

                    for (String var10 : var3) {
                        var8.add(var10);
                    }

                    var7.add("tags", var8);
                }

                var6.add("Metadata", var7);
                Files.writeString(var5, id_1369.toJson(var6));
            } catch (Exception var11) {
                System.err.printf("Failed to set metadata for config %s: %s%n", var1, var11.getMessage());
            }
        }
    }

    public String id_1243(String var1) {
        Path var2 = this.id_1388(var1);
        JsonObject var3 = this.id_1377(var2);
        return var3 != null && var3.has("imagePath") && !var3.get("imagePath").isJsonNull() ? var3.get("imagePath").getAsString() : "";
    }

    private static String id_1390(File var0) {
        return var0.getName().replace(".moon", "");
    }

    public void id_1245(String var1, List var2) {
        this.Cls_331(var1, null, var2, null);
    }

    public List id_1391() {
        List<String> var1 = this.id_1392();
        ArrayList var2 = new ArrayList(var1.size());

        for (String var4 : var1) {
            var2.add(new Cls_060(var4, this.id_1388(var4)));
        }

        return var2;
    }

    public void id_1393() {
    }

    private static void id_1394(JsonObject var0, Cls_113 var1) {
        JsonElement var2 = var1.Cls_455();
        if (var2 != null) {
            var0.add(var1.getName(), var2);
        }
    }

    public void id_0874(String var1) {
        Path var2 = this.id_1388(var1);
        if (Files.exists(var2)) {
            this.id_1372 = var1;
            this.id_1395();

            try {
                JsonObject var3 = (JsonObject)id_1369.fromJson(Files.readString(var2), JsonObject.class);
                if (!var3.has("Modules")) {
                    return;
                }

                JsonObject var4 = var3.getAsJsonObject("Modules");
                var4.entrySet().forEach(this::id_1396);
                Moondlc.getInstance().getNotificationManager().id_1397(Cls_754.id_0119, Cls_681.id_1398("configs.loaded"));
            } catch (IOException var5) {
                System.err.printf("Failed to load config %s: %s%n", var1, var5.getMessage());
            }
        }
    }

    public void id_1399() {
        if (System.currentTimeMillis() - this.id_1373 > 600000L) {
            this.id_1240(this.id_1372);
            this.id_1373 = System.currentTimeMillis();
        }
    }

    public static Cls_067 id_0873() {
        return id_1370;
    }

    public void id_1227(String var1) {
        try {
            Files.deleteIfExists(this.id_1388(var1));
        } catch (IOException var3) {
            System.err.printf("Failed to remove config %s: %s%n", var1, var3.getMessage());
        }
    }

    public Cls_060 id_1386(String var1, String var2, List var3, String var4) {
        this.id_1240(var1);
        this.Cls_331(var1, var2, var3, var4);
        return new Cls_060(var1, this.id_1388(var1));
    }

    public void id_1240(String var1) {
        this.id_1372 = var1;
        this.id_1373 = System.currentTimeMillis();
        JsonObject var2 = new JsonObject();
        List<IModule> var3 = Moondlc.getInstance().getModuleManager().id_1400();
        JsonObject var4 = new JsonObject();

        for (IModule var6 : var3) {
            var4.add(var6.getName(), this.id_0822(var6));
        }

        var2.add("Modules", var4);
        Path var8 = this.id_1388(var1);
        var2.add("Metadata", this.id_1401(var8));

        try {
            if (!Files.exists(var8)) {
                Files.createFile(var8);
            }

            Files.writeString(var8, id_1369.toJson(var2));
            this.id_1395();
        } catch (IOException var7) {
            System.err.printf("Failed to save config %s: %s%n", var1, var7.getMessage());
        }
    }

    private void id_1396(Entry var1) {
        IModule var2 = this.Cls_014((String)var1.getKey());
        if (var2 == null) {
            System.err.println("Module not found for config: " + (String)var1.getKey());
        } else {
            this.id_1380(var2, ((JsonElement)var1.getValue()).getAsJsonObject());
        }
    }

    public List<String> id_1392() {
        File var1 = new File(Cls_096.id_0220);
        if (!var1.exists()) {
            return Collections.emptyList();
        }

        File[] var2 = var1.listFiles(Cls_067::id_1379);
        return var2 == null ? Collections.emptyList() : Arrays.stream(var2).map(Cls_067::id_1390).collect(Collectors.toList());
    }

    private Path id_1388(String var1) {
        return this.id_1371.resolve(var1 + ".moon");
    }

    public Cls_060 id_1402() {
        if (this.id_1372 != null && !this.id_1372.isBlank()) {
            Path var1 = this.id_1388(this.id_1372);
            return !Files.exists(var1) ? null : new Cls_060(this.id_1372, var1);
        } else {
            return null;
        }
    }

    public void id_1395() {
        try {
            Files.writeString(this.id_1371.resolve("last_config.txt"), this.id_1372);
        } catch (IOException var2) {
            System.err.printf("Failed to save last config name: %s%n", var2.getMessage());
        }
    }

    public Cls_060 id_1403(String var1, List var2) {
        return this.id_1386(var1, "", var2, "");
    }

    public boolean id_1375(String var1) {
        return Files.exists(this.id_1388(var1));
    }

    public Cls_060 id_1404(String var1, boolean var2) {
        if (!this.id_1375(var1)) {
            return var2 ? null : null;
        } else {
            return new Cls_060(var1, this.id_1388(var1));
        }
    }

    public String id_1232(String var1) {
        Path var2 = this.id_1388(var1);
        JsonObject var3 = this.id_1377(var2);
        return var3 != null && var3.has("description") && !var3.get("description").isJsonNull() ? var3.get("description").getAsString() : "";
    }

    private static void id_1389(List var0, JsonElement var1) {
        var0.add(var1.getAsString());
    }

    private IModule Cls_014(String var1) {
        IModule var2 = this.Cls_424(var1);
        if (var2 != null) {
            return var2;
        }

        return switch (var1.toLowerCase(Locale.ROOT)) {
            case "shield braker" -> this.Cls_424("ShieldBreaker");
            case "ghost aura" -> this.Cls_424("Halo Hat");
            default -> null;
        };
    }

    private static void id_1383(JsonObject var0, IModule var1, Cls_113 var2) {
        if (var0.has(var2.getName())) {
            try {
                var2.id_0470(var0.get(var2.getName()));
            } catch (Exception var4) {
                System.err.printf("Failed to deserialize setting %s for module %s: %s%n", var2.getName(), var1.getName(), var4.getMessage());
            }
        }
    }

    private long id_1405(JsonObject var1, String var2, long var3) {
        try {
            return var1.has(var2) && !var1.get(var2).isJsonNull() ? var1.get(var2).getAsLong() : var3;
        } catch (Exception var6) {
            return var3;
        }
    }

    public void id_1406(String var1) {
        this.id_1372 = var1;
    }

    private JsonObject id_0822(IModule var1) {
        JsonObject var2 = new JsonObject();
        var2.addProperty("enabled", var1.id_0007());
        var2.addProperty("bind", var1.id_1407());
        var2.addProperty("bindMode", var1.id_1408() ? "hold" : "toggle");
        JsonObject var3 = new JsonObject();
        var1.id_1382().forEach(s -> id_1394(var3, (Cls_113)s));
        var2.add("settings", var3);
        return var2;
    }

    private JsonObject id_1401(Path var1) {
        long var2 = System.currentTimeMillis();
        JsonObject var4 = this.id_1377(var1);
        if (var4 == null) {
            var4 = new JsonObject();
            var4.addProperty("createdAt", this.id_1376(var1, var2));
            JsonObject var5 = this.id_1409();
            var4.addProperty("serverName", this.id_1410(var5, "serverName", "Singleplayer"));
            var4.addProperty("serverAddress", this.id_1410(var5, "serverAddress", "singleplayer"));
            var4.addProperty("singleplayer", this.id_1387(var5, "singleplayer", true));
            var4.addProperty("serverIcon", this.id_1410(var5, "serverIcon", ""));
        } else if (!var4.has("createdAt")) {
            var4.addProperty("createdAt", this.id_1376(var1, var2));
        }

        if (!var4.has("serverIcon") || this.id_1410(var4, "serverIcon", "").isBlank()) {
            JsonObject var6 = this.id_1409();
            if (!this.id_1387(var6, "singleplayer", true)) {
                var4.addProperty("serverIcon", this.id_1410(var6, "serverIcon", ""));
            }
        }

        var4.addProperty("updatedAt", var2);
        return var4;
    }

    private IModule Cls_424(String var1) {
        return Moondlc.getInstance().getModuleManager().id_1400().stream().filter(m -> id_1411(var1, m)).findFirst().orElse(null);
    }

    private String id_1410(JsonObject var1, String var2, String var3) {
        return var1.has(var2) && !var1.get(var2).isJsonNull() ? var1.get(var2).getAsString() : var3;
    }

    private static boolean id_1411(String var0, IModule var1) {
        return var1.getName().equalsIgnoreCase(var0);
    }

    private JsonObject id_1409() {
        JsonObject var1 = new JsonObject();
        var1.addProperty("serverName", "Singleplayer");
        var1.addProperty("serverAddress", "singleplayer");
        var1.addProperty("singleplayer", true);
        class_310 var2 = class_310.method_1551();
        if (var2 != null && var2.method_1558() != null && !var2.method_1542()) {
            class_642 var3 = var2.method_1558();
            String var4 = var3.field_3761 != null && !var3.field_3761.isBlank() ? var3.field_3761 : "server";
            String var5 = var3.field_3752 != null && !var3.field_3752.isBlank() ? var3.field_3752 : var4;
            var1.addProperty("serverName", var5);
            var1.addProperty("serverAddress", var4);
            var1.addProperty("singleplayer", false);
            if (var3.method_49306() != null) {
                var1.addProperty("serverIcon", Base64.getEncoder().encodeToString(var3.method_49306()));
            } else {
                var1.addProperty("serverIcon", "");
            }
        }

        return var1;
    }

    private static String[] vb9t3mcl8v(String var0) {
        return var0.split("\u0004\u0015", -1);
    }

    private static CallSite trl5xbidbd384(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ li62ka6l6w ^ var1.hashCode()) + var5 + aym3edl9hwtc + var8 ^ li62ka6l6w, 16) + aym3edl9hwtc
                );
            }

            String[] var9 = vb9t3mcl8v(new String(var7));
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

    public Cls_803 id_1412(String var1) {
        Path var2 = this.id_1388(var1);
        long var3 = this.id_1376(var2, System.currentTimeMillis());
        long var5 = var3;
        long var7 = var3;
        String var9 = "Singleplayer";
        String var10 = "singleplayer";
        boolean var11 = true;
        String var12 = "";
        JsonObject var13 = this.id_1377(var2);
        if (var13 != null) {
            var5 = this.id_1405(var13, "createdAt", var5);
            var7 = this.id_1405(var13, "updatedAt", var7);
            var9 = this.id_1410(var13, "serverName", var9);
            var10 = this.id_1410(var13, "serverAddress", var10);
            var11 = this.id_1387(var13, "singleplayer", var11);
            var12 = this.id_1410(var13, "serverIcon", var12);
        }

        return new Cls_803(var1, var5, var7, var9, var10, var11, var12);
    }
}
