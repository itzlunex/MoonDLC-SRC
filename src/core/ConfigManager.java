package us.m0vy.moondlc.m0vyguard;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.io.File;
import java.io.IOException;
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
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ServerInfo;
import us.movy.moondlc.Moondlc;

public class ConfigManager {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final ConfigManager CONFIG_MANAGER = new ConfigManager();
    private final Path path;
    private String name = "default";
    private long lastTime = System.currentTimeMillis();

    private ConfigManager() {
        this.path = Paths.get(ClientPaths.ALTS_PATH);

        try {
            Files.createDirectories(this.path);
            if (!Files.exists(this.path.resolve("default.moon"))) {
                this.save("default");
            }
        } catch (IOException exception) {
            throw new RuntimeException("Failed to create config dir", exception);
        }
    }

    public String id_1374() {
        Path path = this.path.resolve("last_config.txt");

        try {
            if (Files.exists(path)) {
                String name = Files.readString(path).trim();
                if (!name.isEmpty() && this.exists(name)) {
                    return name;
                }
            }
        } catch (IOException exception) {
            System.err.printf("Failed to read last config name: %s%n", exception.getMessage());
        }

        return "default";
    }

    private long getLastModified(Path configPath, long now) {
        try {
            return !Files.exists(configPath) ? now : Files.getLastModifiedTime(configPath).toMillis();
        } catch (IOException exception) {
            return now;
        }
    }

    private JsonObject computeJson(Path configPath) {
        try {
            if (!Files.exists(configPath)) {
                return null;
            }

            JsonObject json = (JsonObject)GSON.fromJson(Files.readString(configPath), JsonObject.class);
            return json != null && json.has("Metadata") && json.get("Metadata").isJsonObject() ? json.getAsJsonObject("Metadata") : null;
        } catch (Exception exception) {
            return null;
        }
    }

    public String getName() {
        return this.name;
    }

    private static boolean id_1379(File file, String text) {
        return text.endsWith(".moon");
    }

    private void id_1380(IModule module, JsonObject json) {
        if (json.has("bind")) {
            module.setKey(json.get("bind").getAsInt());
        }

        if (json.has("bindMode")) {
            module.id_1381("hold".equalsIgnoreCase(json.get("bindMode").getAsString()));
        } else {
            module.id_1381(false);
        }

        if (json.has("settings")) {
            JsonObject settings = json.getAsJsonObject("settings");
            module.getSettings().forEach(s -> id_1383(settings, module, (Setting)s));
        }

        if (json.has("enabled")) {
            module.setEnabled(json.get("enabled").getAsBoolean(), true);
        }
    }

    public ConfigFile computeConfigFile(String name) {
        return this.computeConfigFile(name, "", Collections.emptyList(), "");
    }

    private boolean isJsonNull(JsonObject json2, String text, boolean singleplayer) {
        try {
            return json2.has(text) && !json2.get(text).isJsonNull() ? json2.get(text).getAsBoolean() : singleplayer;
        } catch (Exception exception) {
            return singleplayer;
        }
    }

    public List getTags(String name) {
        Path configPath = this.getConfigPath(name);
        JsonObject json = this.computeJson(configPath);
        if (json != null && json.has("tags") && json.get("tags").isJsonArray()) {
            ArrayList<String> strings = new ArrayList<>();
            json.getAsJsonArray("tags").forEach(e -> id_1389(strings, e));
            if (!strings.isEmpty()) {
                return strings;
            }
        }

        return List.of("HvH", "Visuals");
    }

    public void setMetadata(String name, String descriptionBar2, List<String> strings, String pngImagePathBar2) {
        Path configPath = this.getConfigPath(name);
        if (Files.exists(configPath)) {
            try {
                JsonObject json = (JsonObject)GSON.fromJson(Files.readString(configPath), JsonObject.class);
                if (json == null) {
                    json = new JsonObject();
                }

                JsonObject json2 = json.has("Metadata") && json.get("Metadata").isJsonObject() ? json.getAsJsonObject("Metadata") : new JsonObject();
                if (descriptionBar2 != null) {
                    json2.addProperty("description", descriptionBar2);
                }

                if (pngImagePathBar2 != null) {
                    json2.addProperty("imagePath", pngImagePathBar2);
                }

                if (strings != null) {
                    JsonArray jsonArray = new JsonArray();

                    for (String text : strings) {
                        jsonArray.add(text);
                    }

                    json2.add("tags", jsonArray);
                }

                json.add("Metadata", json2);
                Files.writeString(configPath, GSON.toJson(json));
            } catch (Exception exception) {
                System.err.printf("Failed to set metadata for config %s: %s%n", name, exception.getMessage());
            }
        }
    }

    public String getImagePath(String name) {
        Path configPath = this.getConfigPath(name);
        JsonObject json = this.computeJson(configPath);
        return json != null && json.has("imagePath") && !json.get("imagePath").isJsonNull() ? json.get("imagePath").getAsString() : "";
    }

    private static String replace(File file) {
        return file.getName().replace(".moon", "");
    }

    public void setTags(String name, List list) {
        this.setMetadata(name, null, list, null);
    }

    public List getConfigs() {
        List<String> strings = this.getStrings();
        ArrayList list = new ArrayList(strings.size());

        for (String name : strings) {
            list.add(new ConfigFile(name, this.getConfigPath(name)));
        }

        return list;
    }

    public void id_1393() {
    }

    private static void id_1394(JsonObject json2, Setting s) {
        JsonElement save = s.save();
        if (save != null) {
            json2.add(s.getName(), save);
        }
    }

    public void load(String name) {
        Path configPath = this.getConfigPath(name);
        if (Files.exists(configPath)) {
            this.name = name;
            this.saveLastConfigName();

            try {
                JsonObject json = (JsonObject)GSON.fromJson(Files.readString(configPath), JsonObject.class);
                if (!json.has("Modules")) {
                    return;
                }

                JsonObject modules = json.getAsJsonObject("Modules");
                modules.entrySet().forEach(this::id_1396);
                Moondlc.getInstance().getNotificationManager().add(NotificationType.ENABLED, Localization.translate("configs.loaded"));
            } catch (IOException exception) {
                System.err.printf("Failed to load config %s: %s%n", name, exception.getMessage());
            }
        }
    }

    public void id_1399() {
        if (System.currentTimeMillis() - this.lastTime > 600000L) {
            this.save(this.name);
            this.lastTime = System.currentTimeMillis();
        }
    }

    public static ConfigManager getInstance() {
        return CONFIG_MANAGER;
    }

    public void delete(String name) {
        try {
            Files.deleteIfExists(this.getConfigPath(name));
        } catch (IOException exception) {
            System.err.printf("Failed to remove config %s: %s%n", name, exception.getMessage());
        }
    }

    public ConfigFile computeConfigFile(String name, String descriptionBar, List list, String pngImagePathBar) {
        this.save(name);
        this.setMetadata(name, descriptionBar, list, pngImagePathBar);
        return new ConfigFile(name, this.getConfigPath(name));
    }

    public void save(String name) {
        this.name = name;
        this.lastTime = System.currentTimeMillis();
        JsonObject json = new JsonObject();
        List<IModule> modules = Moondlc.getInstance().getModuleManager().getModules();
        JsonObject json2 = new JsonObject();

        for (IModule module : modules) {
            json2.add(module.getName(), this.id_0822(module));
        }

        json.add("Modules", json2);
        Path configPath = this.getConfigPath(name);
        json.add("Metadata", this.id_1401(configPath));

        try {
            if (!Files.exists(configPath)) {
                Files.createFile(configPath);
            }

            Files.writeString(configPath, GSON.toJson(json));
            this.saveLastConfigName();
        } catch (IOException exception) {
            System.err.printf("Failed to save config %s: %s%n", name, exception.getMessage());
        }
    }

    private void id_1396(Entry entry) {
        IModule module = this.computeModule((String)entry.getKey());
        if (module == null) {
            System.err.println("Module not found for config: " + (String)entry.getKey());
        } else {
            this.id_1380(module, ((JsonElement)entry.getValue()).getAsJsonObject());
        }
    }

    public List<String> getStrings() {
        File file = new File(ClientPaths.ALTS_PATH);
        if (!file.exists()) {
            return Collections.emptyList();
        }

        File[] files = file.listFiles(ConfigManager::id_1379);
        return files == null ? Collections.emptyList() : Arrays.stream(files).map(ConfigManager::replace).collect(Collectors.toList());
    }

    private Path getConfigPath(String name) {
        return this.path.resolve(name + ".moon");
    }

    public ConfigFile getConfigFile() {
        if (this.name != null && !this.name.isBlank()) {
            Path configPath = this.getConfigPath(this.name);
            return !Files.exists(configPath) ? null : new ConfigFile(this.name, configPath);
        } else {
            return null;
        }
    }

    public void saveLastConfigName() {
        try {
            Files.writeString(this.path.resolve("last_config.txt"), this.name);
        } catch (IOException exception) {
            System.err.printf("Failed to save last config name: %s%n", exception.getMessage());
        }
    }

    public ConfigFile computeConfigFile(String name, List list) {
        return this.computeConfigFile(name, "", list, "");
    }

    public boolean exists(String name) {
        return Files.exists(this.getConfigPath(name));
    }

    public ConfigFile computeConfigFile(String name, boolean var2) {
        if (!this.exists(name)) {
            return var2 ? null : null;
        } else {
            return new ConfigFile(name, this.getConfigPath(name));
        }
    }

    public String getDescription(String name) {
        Path configPath = this.getConfigPath(name);
        JsonObject json = this.computeJson(configPath);
        return json != null && json.has("description") && !json.get("description").isJsonNull() ? json.get("description").getAsString() : "";
    }

    private static void id_1389(List strings, JsonElement e) {
        strings.add(e.getAsString());
    }

    private IModule computeModule(String key) {
        IModule module = this.orElse(key);
        if (module != null) {
            return module;
        }

        return switch (key.toLowerCase(Locale.ROOT)) {
            case "shield braker" -> this.orElse("ShieldBreaker");
            case "ghost aura" -> this.orElse("Halo Hat");
            default -> null;
        };
    }

    private static void id_1383(JsonObject settings, IModule module, Setting s) {
        if (settings.has(s.getName())) {
            try {
                s.load(settings.get(s.getName()));
            } catch (Exception exception) {
                System.err.printf("Failed to deserialize setting %s for module %s: %s%n", s.getName(), module.getName(), exception.getMessage());
            }
        }
    }

    private long getLong(JsonObject json, String text, long createdAt) {
        try {
            return json.has(text) && !json.get(text).isJsonNull() ? json.get(text).getAsLong() : createdAt;
        } catch (Exception exception) {
            return createdAt;
        }
    }

    public void setName(String name) {
        this.name = name;
    }

    private JsonObject id_0822(IModule module) {
        JsonObject json = new JsonObject();
        json.addProperty("enabled", module.isEnabled());
        json.addProperty("bind", module.getKeyCode());
        json.addProperty("bindMode", module.id_1408() ? "hold" : "toggle");
        JsonObject json2 = new JsonObject();
        module.getSettings().forEach(s -> id_1394(json2, (Setting)s));
        json.add("settings", json2);
        return json;
    }

    private JsonObject id_1401(Path configPath) {
        long now = System.currentTimeMillis();
        JsonObject json = this.computeJson(configPath);
        if (json == null) {
            json = new JsonObject();
            json.addProperty("createdAt", this.getLastModified(configPath, now));
            JsonObject json2 = this.getJson();
            json.addProperty("serverName", this.getString(json2, "serverName", "Singleplayer"));
            json.addProperty("serverAddress", this.getString(json2, "serverAddress", "singleplayer"));
            json.addProperty("singleplayer", this.isJsonNull(json2, "singleplayer", true));
            json.addProperty("serverIcon", this.getString(json2, "serverIcon", ""));
        } else if (!json.has("createdAt")) {
            json.addProperty("createdAt", this.getLastModified(configPath, now));
        }

        if (!json.has("serverIcon") || this.getString(json, "serverIcon", "").isBlank()) {
            JsonObject json2 = this.getJson();
            if (!this.isJsonNull(json2, "singleplayer", true)) {
                json.addProperty("serverIcon", this.getString(json2, "serverIcon", ""));
            }
        }

        json.addProperty("updatedAt", now);
        return json;
    }

    private IModule orElse(String key) {
        return Moondlc.getInstance().getModuleManager().getModules().stream().filter(m -> id_1411(key, m)).findFirst().orElse(null);
    }

    private String getString(JsonObject json, String text, String serverName) {
        return json.has(text) && !json.get(text).isJsonNull() ? json.get(text).getAsString() : serverName;
    }

    private static boolean id_1411(String key, IModule m) {
        return m.getName().equalsIgnoreCase(key);
    }

    private JsonObject getJson() {
        JsonObject json = new JsonObject();
        json.addProperty("serverName", "Singleplayer");
        json.addProperty("serverAddress", "singleplayer");
        json.addProperty("singleplayer", true);
        MinecraftClient client = MinecraftClient.getInstance();
        if (client != null && client.getCurrentServerEntry() != null && !client.isInSingleplayer()) {
            ServerInfo currentServerEntry = client.getCurrentServerEntry();
            String text = currentServerEntry.address != null && !currentServerEntry.address.isBlank() ? currentServerEntry.address : "server";
            String text2 = currentServerEntry.name != null && !currentServerEntry.name.isBlank() ? currentServerEntry.name : text;
            json.addProperty("serverName", text2);
            json.addProperty("serverAddress", text);
            json.addProperty("singleplayer", false);
            if (currentServerEntry.getFavicon() != null) {
                json.addProperty("serverIcon", Base64.getEncoder().encodeToString(currentServerEntry.getFavicon()));
            } else {
                json.addProperty("serverIcon", "");
            }
        }

        return json;
    }

    public WorldSessionInfo computeWorldSessionInfo(String name) {
        Path configPath = this.getConfigPath(name);
        long createdAt2 = this.getLastModified(configPath, System.currentTimeMillis());
        long createdAt = createdAt2;
        long updatedAt = createdAt2;
        String serverName = "Singleplayer";
        String serverAddress = "singleplayer";
        boolean singleplayer = true;
        String serverIconBase64 = "";
        JsonObject json = this.computeJson(configPath);
        if (json != null) {
            createdAt = this.getLong(json, "createdAt", createdAt);
            updatedAt = this.getLong(json, "updatedAt", updatedAt);
            serverName = this.getString(json, "serverName", serverName);
            serverAddress = this.getString(json, "serverAddress", serverAddress);
            singleplayer = this.isJsonNull(json, "singleplayer", singleplayer);
            serverIconBase64 = this.getString(json, "serverIcon", serverIconBase64);
        }

        return new WorldSessionInfo(name, createdAt, updatedAt, serverName, serverAddress, singleplayer, serverIconBase64);
    }
}
