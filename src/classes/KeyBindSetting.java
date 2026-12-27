package us.m0vy.moondlc.m0vyguard;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import java.util.function.BooleanSupplier;

public class KeyBindSetting extends AbstractSetting {
    private int key = -1;

    public KeyBindSetting(SettingContainer container, String text, BooleanSupplier condition) {
        super(container, text, condition);
    }

    public KeyBindSetting(SettingContainer container, String text) {
        super(container, text);
    }

    @Override
    public void load(JsonElement json) {
        if (json != null && json.isJsonPrimitive()) {
            this.updateKey(-1);
            int key = json.getAsInt();
            if (key != -1) {
                this.updateKey(key);
            }
        }
    }

    @Override
    public JsonElement save() {
        return new JsonPrimitive(this.key);
    }

    public int id_1933() {
        return this.key;
    }

    public int getKey() {
        return this.key;
    }

    public boolean isVisible(int var1) {
        return this.key == var1 && this.isVisible();
    }

    public KeyBindSetting withKey(int key) {
        this.key = key;
        return this;
    }

    public void setKey(int key) {
        this.key = key;
    }

    public void updateKey(int key) {
        this.key = key;
    }
}
