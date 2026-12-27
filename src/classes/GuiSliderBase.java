package us.m0vy.moondlc.m0vyguard;

import com.google.gson.JsonObject;
import java.util.function.Supplier;

public class GuiSliderBase extends GuiComponent {
    private final String text;
    private float slider2;
    private final float min;
    private final float max;
    private final float step;
    private SliderChangeListener sliderChangeListener;

    public GuiSliderBase(String name, float slider, float min, float max, float step, Supplier supplier) {
        super(name);
        this.min = min;
        this.max = max;
        this.slider2 = slider;
        this.step = step;
        this.setSupplier(supplier);
        this.text = "";
    }

    public GuiSliderBase(String name, float slider, float min, float max, float step) {
        super(name);
        this.min = min;
        this.max = max;
        this.slider2 = slider;
        this.step = step;
        this.text = "";
    }

    public GuiSliderBase(String name, float slider, float min, float max, float step, String text) {
        super(name);
        this.min = min;
        this.max = max;
        this.slider2 = slider;
        this.step = step;
        this.text = text;
    }

    public GuiSliderBase(String name, float slider, float min, float max, float step, SliderChangeListener sliderChangeListener) {
        super(name);
        this.min = min;
        this.max = max;
        this.slider2 = slider;
        this.step = step;
        this.sliderChangeListener = sliderChangeListener;
        this.text = "";
    }

    public float getMin() {
        return this.min;
    }

    public float getSlider() {
        return this.slider2;
    }

    public void id_2627(float slider) {
        float slider2 = this.slider2;
        this.slider2 = slider;
        if (this.sliderChangeListener != null) {
            this.sliderChangeListener.id_2747(slider2, slider);
        }
    }

    @Override
    public void addProperty(JsonObject json) {
        json.addProperty(String.valueOf(this.name), this.getSlider());
    }

    public String getText() {
        return this.text;
    }

    public SliderChangeListener getSliderChangeListener() {
        return this.sliderChangeListener;
    }

    public float getStep() {
        return this.step;
    }

    @Override
    public void updateDefaultColor(JsonObject json) {
        this.id_2627(json.get(String.valueOf(this.name)).getAsFloat());
    }

    public float getMax() {
        return this.max;
    }
}
