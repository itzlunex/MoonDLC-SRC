package us.m0vy.moondlc.m0vyguard;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import java.util.function.BooleanSupplier;

public class BooleanSetting extends AbstractSetting implements Toggleable {
    private boolean value;

    public BooleanSetting(SettingContainer container, String text) {
        super(container, text);
    }

    public BooleanSetting(SettingContainer container, String text, String text2) {
        super(container, text);
    }

    public BooleanSetting(SettingContainer container, String text, BooleanSupplier condition) {
        super(container, text, condition);
    }

    public BooleanSetting(SettingContainer container, String text, String text2, BooleanSupplier condition) {
        super(container, text, condition);
    }

    @Override
    public void onEnable() {
    }

    @Override
    public void onDisable() {
    }

    @Override
    public void load(JsonElement json) {
        this.setValue(json.getAsBoolean());
    }

    @Override
    public JsonElement save() {
        return new JsonPrimitive(this.value);
    }

    @Override
    public void toggle() {
        this.value = !this.value;
    }

    public BooleanSetting getBooleanSetting() {
        this.value = true;
        return this;
    }

    public BooleanSetting defaultValue(boolean value) {
        this.value = value;
        return this;
    }

    public void ESPModule(boolean value) {
        this.setValue(value);
    }

    public boolean getValue() {
        return this.value;
    }

    public void setValue(boolean value) {
        this.value = value;
    }

    public boolean isEnabled() {
        return this.value;
    }
}
