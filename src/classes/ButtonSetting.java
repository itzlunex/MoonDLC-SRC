package us.m0vy.moondlc.m0vyguard;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import java.util.function.BooleanSupplier;

public class ButtonSetting extends AbstractSetting {
    private Runnable action = System.out::println;

    public ButtonSetting(SettingContainer container, String text) {
        super(container, text);
    }

    public ButtonSetting(SettingContainer container, String text, String text2) {
        super(container, text);
    }

    public ButtonSetting(SettingContainer container, String text, BooleanSupplier condition) {
        super(container, text, condition);
    }

    public ButtonSetting(SettingContainer container, String text, String text2, BooleanSupplier condition) {
        super(container, text, condition);
    }

    @Override
    public void load(JsonElement json) {
    }

    @Override
    public JsonElement save() {
        return new JsonPrimitive("button");
    }

    public void setAction(Runnable action) {
        this.action = action;
    }

    public Runnable getAction() {
        return this.action;
    }

    public ButtonSetting withAction(Runnable action) {
        this.action = action;
        return this;
    }
}
