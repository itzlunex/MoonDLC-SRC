package us.m0vy.moondlc.m0vyguard;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import java.util.function.BooleanSupplier;

public class TextSetting extends AbstractSetting {
    private String text;

    public TextSetting(SettingContainer container, String text) {
        super(container, text);
    }

    public TextSetting(SettingContainer container, String text, String text2) {
        super(container, text);
    }

    public TextSetting(SettingContainer container, String text, BooleanSupplier condition) {
        super(container, text, condition);
    }

    public TextSetting(SettingContainer container, String text, String text2, BooleanSupplier condition) {
        super(container, text, condition);
    }

    public String getText() {
        return this.text;
    }

    @Override
    public void load(JsonElement json) {
        this.withText(json.getAsString());
    }

    @Override
    public JsonElement save() {
        return new JsonPrimitive(this.text);
    }

    public void setText(String text) {
        this.text = text;
    }

    public TextSetting withText(String text) {
        this.text = text;
        return this;
    }
}
