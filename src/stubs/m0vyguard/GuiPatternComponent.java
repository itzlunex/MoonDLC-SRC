package us.m0vy.moondlc.m0vyguard;

public class GuiPatternComponent extends GuiComponent {
    public GuiPatternComponent(RotationPatternSetting setting, VisibilityCondition visible) {
        super(setting != null ? setting.getName() : "");
        if (visible != null) {
            this.setSupplier(visible::visible);
        }
    }

    @Override
    public void updateDefaultColor(com.google.gson.JsonObject json) {
    }

    @Override
    public void addProperty(com.google.gson.JsonObject json) {
    }
}
