package us.m0vy.moondlc.m0vyguard;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.function.BooleanSupplier;
import net.minecraft.util.math.MathHelper;

public class ColorSetting extends AbstractSetting {
    private ClientColor color = new ClientColor(255.0F, 255.0F, 255.0F, 255.0F);
    private boolean alphaAllowed = true;

    public ColorSetting(SettingContainer container, String text, BooleanSupplier condition) {
        super(container, text, condition);
    }

    public ColorSetting(SettingContainer container, String text) {
        super(container, text);
    }

    @Override
    public void load(JsonElement json) {
        if (json.isJsonObject()) {
            JsonObject json2 = json.getAsJsonObject();
            int value = json2.get("r").getAsInt();
            int value2 = json2.get("g").getAsInt();
            int value3 = json2.get("b").getAsInt();
            int value4 = json2.get("a").getAsInt();
            this.color = new ClientColor(this.clampChannel(value), this.clampChannel(value2), this.clampChannel(value3), this.alphaAllowed ? this.clampChannel(value4) : 255.0F);
        }
    }

    @Override
    public JsonElement save() {
        JsonObject json = new JsonObject();
        ClientColor c = this.color != null ? this.color : new ClientColor(255.0F, 255.0F, 255.0F, 255.0F);
        json.addProperty("r", c.getRed());
        json.addProperty("g", c.getGreen());
        json.addProperty("b", c.getBlue());
        json.addProperty("a", c.getAlpha());
        return json;
    }

    public ClientColor getColor() {
        return this.color;
    }

    private int clampChannel(int value) {
        return MathHelper.clamp(value, 0, 255);
    }

    public boolean isAlphaAllowed() {
        return this.alphaAllowed;
    }

    public void setColor(ClientColor color) {
        this.color = color;
    }

    public ColorSetting computeColorSetting(boolean alphaAllowed) {
        this.alphaAllowed = alphaAllowed;
        if (!alphaAllowed && this.color != null) {
            this.color = this.color.withAlpha(255.0F);
        }

        return this;
    }

    public void setAlphaAllowed(boolean alphaAllowed) {
        this.alphaAllowed = alphaAllowed;
    }

    public ColorSetting defaultColor(ClientColor color) {
        this.color = this.alphaAllowed ? color : color.withAlpha(255.0F);
        return this;
    }
}
