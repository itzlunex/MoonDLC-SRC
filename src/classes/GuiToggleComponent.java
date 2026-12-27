package us.m0vy.moondlc.m0vyguard;

import com.google.gson.JsonObject;

public final class GuiToggleComponent extends GuiToggleBase {
    private final BooleanSetting booleanSetting;

    public GuiToggleComponent(BooleanSetting booleanSetting, VisibilityCondition visible) {
        super(booleanSetting.getName(), booleanSetting.isEnabled(), visible::visible);
        this.booleanSetting = booleanSetting;
    }

    @Override
    public boolean isBooleanSetting() {
        return this.booleanSetting.isEnabled();
    }

    @Override
    public void setValue(boolean value) {
        this.booleanSetting.setValue(value);
        super.setValue(value);
    }

    @Override
    public void addProperty(JsonObject json) {
    }

    @Override
    public void updateDefaultColor(JsonObject json) {
    }

    @Override
    public void id_1574() {
        this.setValue(!this.isBooleanSetting());
    }

    public void id_7477() {
        super.setValue(this.booleanSetting.isEnabled());
    }
}
