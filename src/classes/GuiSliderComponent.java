package us.m0vy.moondlc.m0vyguard;

import com.google.gson.JsonObject;

public final class GuiSliderComponent extends GuiSliderBase {
    private final SliderSetting slider;

    public GuiSliderComponent(SliderSetting slider, VisibilityCondition visible) {
        super(slider.getName(), slider.getValue(), slider.getMin(), slider.getMax(), slider.getStep(), visible::visible);
        this.slider = slider;
    }

    @Override
    public float getSlider() {
        return this.slider.getValue();
    }

    @Override
    public void id_2627(float value) {
        if (!LauncherSession.isTampered()) {
            this.slider.setValue(value);
            super.id_2627(this.slider.getValue());
            return;
        }

        throw null;
    }

    @Override
    public void addProperty(JsonObject json) {
    }

    public void id_2631() {
        super.id_2627(this.slider.getValue());
    }

    @Override
    public void updateDefaultColor(JsonObject json) {
    }
}
