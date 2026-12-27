package us.m0vy.moondlc.m0vyguard;

import com.google.gson.JsonObject;
import java.util.function.Supplier;

public class GuiToggleBase extends GuiComponent {
    private boolean value;
    private final String text;
    private final GuiAnimation guiAnimation2 = new GuiAnimation(250L, GuiEasing.CUBIC_OUT);

    public GuiToggleBase(String name, boolean booleanSetting, Supplier supplier) {
        super(name);
        this.value = booleanSetting;
        this.setSupplier(supplier);
        this.text = "";
    }

    public GuiToggleBase(String name, String text, boolean value, Supplier supplier) {
        super(name);
        this.value = value;
        this.setSupplier(supplier);
        this.text = text;
    }

    public GuiToggleBase(String name, String text, boolean value) {
        super(name);
        this.value = value;
        this.text = text;
    }

    public GuiToggleBase(String name, boolean value) {
        super(name);
        this.value = value;
        this.text = "";
    }

    public boolean isBooleanSetting() {
        return this.value;
    }

    public GuiAnimation getGuiAnimation2() {
        return this.guiAnimation2;
    }

    public void setValue(boolean value) {
        this.value = value;
    }

    @Override
    public void addProperty(JsonObject json) {
        json.addProperty(String.valueOf(this.name), this.isBooleanSetting());
    }

    public static GuiToggleBase createGuiToggleBase(String name) {
        return new GuiToggleBase(name, true);
    }

    public String getText() {
        return this.text;
    }

    @Override
    public void updateDefaultColor(JsonObject json) {
        this.setValue(json.get(String.valueOf(this.name)).getAsBoolean());
    }

    public void id_1574() {
        this.value = !this.value;
    }

    public static GuiToggleBase createGuiToggleBase(String name, boolean value) {
        return new GuiToggleBase(name, value);
    }
}
