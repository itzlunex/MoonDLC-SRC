package us.m0vy.moondlc.m0vyguard;

import java.awt.image.BufferedImage;
import java.io.File;
import java.nio.file.Path;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.imageio.ImageIO;
import net.minecraft.client.texture.NativeImageBackedTexture;
import net.minecraft.util.Identifier;
import net.minecraft.client.MinecraftClient;
import us.movy.moondlc.Moondlc;

public class ConfigFile {
    private static final Map MAP = new java.util.HashMap();
    private final String name;
    private final Path path;

    public ConfigFile(String name, Path configPath) {
        this.name = name;
        this.path = configPath;
    }

    public void delete() {
        ConfigManager.getInstance().delete(this.name);
    }

    public Identifier getIdentifier() {
        String text = this.getImagePath();
        if (text != null && !text.trim().isEmpty()) {
            File file = new File(text.trim().replace("\"", ""));
            if (file.exists() && file.isFile()) {
                String text2 = this.name + "_" + file.lastModified() + "_" + file.getAbsolutePath();
                if (MAP.containsKey(text2)) {
                    return (Identifier)MAP.get(text2);
                }

                try {
                    BufferedImage bufferedImage = ImageIO.read(file);
                    if (bufferedImage != null) {
                        Identifier configImgTexture = Moondlc.id("config_img_" + Math.abs(text2.hashCode()));
                        MinecraftClient.getInstance().getTextureManager().registerTexture(configImgTexture, new NativeImageBackedTexture(ImageUtil.findNativeImage(bufferedImage, true)));
                        MAP.put(text2, configImgTexture);
                        return configImgTexture;
                    }
                } catch (Exception exception) {
                }

                return null;
            } else {
                return null;
            }
        } else {
            return null;
        }
    }

    public String getDescription() {
        return ConfigManager.getInstance().getDescription(this.name);
    }

    public String getName() {
        return this.name;
    }

    public static void clearMap() {
        MAP.clear();
    }

    public List getTags() {
        return ConfigManager.getInstance().getTags(this.name);
    }

    public String id_1237() {
        long var1 = this.toFile().exists() ? this.toFile().lastModified() : System.currentTimeMillis();
        return new SimpleDateFormat("dd.MM.yyyy HH:mm").format(new Date(var1));
    }

    public void save() {
        ConfigManager.getInstance().save(this.name);
    }

    public void save(String descriptionBar2, List list, String pngImagePathBar2) {
        ConfigManager.getInstance().setMetadata(this.name, descriptionBar2, list, pngImagePathBar2);
    }

    public void id_1242() {
        ConfigManager.getInstance().load(this.name);
    }

    public File toFile() {
        return this.path.toFile();
    }

    public String getImagePath() {
        return ConfigManager.getInstance().getImagePath(this.name);
    }

    public void save(List list) {
        ConfigManager.getInstance().setTags(this.name, list);
    }

    public String id_1246() {
        return "ConfigFile{" + this.name + "}";
    }
}
