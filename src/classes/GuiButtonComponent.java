package us.m0vy.moondlc.m0vyguard;

import com.google.gson.JsonObject;

public class GuiButtonComponent extends GuiComponent {
    private Runnable action;

    public GuiButtonComponent(String name, Runnable action) {
        super(name);
        this.action = action;
    }

    @Override
    public void addProperty(JsonObject json) {
    }

    @Override
    public void updateDefaultColor(JsonObject json) {
    }

    public Runnable getAction() {
        return this.action;
    }

    public void setAction(Runnable action) {
        this.action = action;
    }

    public void id_4106() {
        this.action.run();
    }
}
