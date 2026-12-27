package us.m0vy.moondlc.m0vyguard;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;

public class ThemeSettings {
    private static ThemeSettings INSTANCE = new ThemeSettings();
    private boolean darkMode = false;
    private ClientColor primaryAccentColor = new ClientColor(228.0F, 96.0F, 255.0F, 255.0F);
    private ClientColor secondaryAccentColor = new ClientColor(99.0F, 255.0F, 123.0F, 255.0F);
    private boolean animatedGradient = true;
    private MenuAnimationType menuAnimationType = MenuAnimationType.id_5663;
    private float sidebarSpeedMs = 150.0F;
    private float animationSpeedMs = 400.0F;
    private boolean transparent = false;
    private float backgroundOpacity = 85.0F;
    public static ClientColor[] colors = new ClientColor[0];

    public ThemeSettings() {
        this.id_5667();
    }

    public void updateMenuAnimationType(MenuAnimationType menuAnimationType) {
        this.menuAnimationType = menuAnimationType;
        this.save();
    }

    public static ThemeSettings getInstance() {
        return INSTANCE;
    }

    public void updateTransparent(boolean transparent) {
        this.transparent = transparent;
        this.save();
    }

    public void id_5667() {
        try {
            File file = new File(ClientPaths.ALTS_PATH, "theme_settings.json");
            if (!file.exists()) {
                return;
            }

            try (FileReader fileReader = new FileReader(file)) {
                JsonObject json = JsonParser.parseReader(fileReader).getAsJsonObject();
                if (json.has("darkMode")) {
                    this.darkMode = json.get("darkMode").getAsBoolean();
                }

                if (json.has("transparent")) {
                    this.transparent = json.get("transparent").getAsBoolean();
                }

                if (json.has("bgOpacity")) {
                    this.backgroundOpacity = json.get("bgOpacity").getAsFloat();
                }

                if (json.has("primaryAccent")) {
                    this.primaryAccentColor = ClientColor.fromHex(json.get("primaryAccent").getAsString());
                }

                if (json.has("secondaryAccent")) {
                    this.secondaryAccentColor = ClientColor.fromHex(json.get("secondaryAccent").getAsString());
                }

                if (json.has("animGradient")) {
                    this.animatedGradient = json.get("animGradient").getAsBoolean();
                }

                if (json.has("animType")) {
                    String text = json.get("animType").getAsString();
                    if (text.equalsIgnoreCase("FLAME")) {
                        text = "FADE";
                    }

                    this.menuAnimationType = MenuAnimationType.valueOf(text);
                }

                if (json.has("sidebarSpeedMs")) {
                    this.sidebarSpeedMs = json.get("sidebarSpeedMs").getAsFloat();
                }

                if (json.has("animSpeedMs")) {
                    this.animationSpeedMs = json.get("animSpeedMs").getAsFloat();
                }
            }
        } catch (Exception exception) {
        }
    }

    public ClientColor getColor() {
        return this.computeColor(0.0F);
    }

    public void updateAnimatedGradient(boolean animatedGradient) {
        this.animatedGradient = animatedGradient;
        this.save();
    }

    public boolean isTransparent() {
        return this.transparent;
    }

    public void setSidebarSpeedMs(float var1) {
        this.sidebarSpeedMs = Math.max(10.0F, Math.min(300.0F, var1));
        this.save();
    }

    public void setBackgroundOpacity(float var1) {
        this.backgroundOpacity = Math.max(0.0F, Math.min(100.0F, var1));
        this.save();
    }

    public void updateSecondaryAccentColor(ClientColor secondaryAccentColor) {
        this.secondaryAccentColor = secondaryAccentColor;
        this.save();
    }

    public void save() {
        try {
            File file = new File(ClientPaths.ALTS_PATH);
            if (!file.exists()) {
                file.mkdirs();
            }

            File file2 = new File(file, "theme_settings.json");
            JsonObject json = new JsonObject();
            json.addProperty("darkMode", this.darkMode);
            json.addProperty("transparent", this.transparent);
            json.addProperty("bgOpacity", this.backgroundOpacity);
            json.addProperty("primaryAccent", this.primaryAccentColor.toHex());
            json.addProperty("secondaryAccent", this.secondaryAccentColor.toHex());
            json.addProperty("animGradient", this.animatedGradient);
            json.addProperty("animType", this.menuAnimationType.name());
            json.addProperty("sidebarSpeedMs", this.sidebarSpeedMs);
            json.addProperty("animSpeedMs", this.animationSpeedMs);

            try (FileWriter fileWriter = new FileWriter(file2)) {
                fileWriter.write(json.toString());
            }
        } catch (Exception exception) {
        }
    }

    public ClientColor getSecondaryAccentColor() {
        return this.secondaryAccentColor;
    }

    public float getSidebarSpeedMs() {
        return this.sidebarSpeedMs;
    }

    public float getBackgroundOpacity() {
        return this.backgroundOpacity;
    }

    public float getAnimationSpeedMs() {
        return this.animationSpeedMs;
    }

    public boolean isDarkMode() {
        return this.darkMode;
    }

    public MenuAnimationType getMenuAnimationType() {
        return this.menuAnimationType;
    }

    public void updatePrimaryAccentColor(ClientColor primaryAccentColor) {
        this.primaryAccentColor = primaryAccentColor;
        this.save();
    }

    public ClientColor computeColor(float x) {
        if (!this.animatedGradient) {
            return this.primaryAccentColor;
        }

        double var2 = System.currentTimeMillis() / 800.0;
        double var4 = x * 0.008;
        float progress = (float)Math.sin(var2 + var4) * 0.5F + 0.5F;
        return this.primaryAccentColor.interpolate(this.secondaryAccentColor, progress);
    }

    public ClientColor getPrimaryAccentColor() {
        return this.primaryAccentColor;
    }

    public boolean isAnimatedGradient() {
        return this.animatedGradient;
    }

    public void setAnimationSpeedMs(float var1) {
        this.animationSpeedMs = Math.max(100.0F, Math.min(1000.0F, var1));
        this.save();
    }

    public void setDarkMode(boolean darkMode) {
        this.darkMode = darkMode;
        this.save();
    }
}
