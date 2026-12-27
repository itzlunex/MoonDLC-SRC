package us.m0vy.moondlc.m0vyguard;

import com.google.gson.JsonObject;
import java.util.function.Supplier;

public class GuiBindBase extends GuiComponent {
    private String keyName;
    private int keyCode;

    public GuiBindBase(String name, int keyCode) {
        super(name);
        this.keyCode = keyCode;
        this.keyName = KeyCode.getKeyName(keyCode);
    }

    public GuiBindBase(String name, int keyCode, Supplier supplier) {
        super(name);
        this.setSupplier(supplier);
        this.keyCode = keyCode;
        this.keyName = KeyCode.getKeyName(keyCode);
    }

    public GuiBindBase(String name, Supplier supplier) {
        super(name);
        this.setSupplier(supplier);
        this.keyCode = -1;
        this.keyName = KeyCode.getKeyName(this.keyCode);
    }

    public GuiBindBase(String name) {
        super(name);
        this.keyCode = -1;
        this.keyName = "";
    }

    public String getKeyName() {
        return this.keyName;
    }

    @Override
    public void addProperty(JsonObject json) {
        json.addProperty(String.valueOf(this.name), this.getKeyCode());
    }

    @Override
    public void updateDefaultColor(JsonObject json) {
        this.id_8524(json.get(String.valueOf(this.name)).getAsInt());
    }

    public void id_8524(int keyCode) {
        this.keyCode = keyCode;
        this.keyName = KeyCode.getKeyName(keyCode);
    }

    public int getKeyCode() {
        return this.keyCode;
    }
}
