package us.m0vy.moondlc.m0vyguard;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import java.util.function.BooleanSupplier;
import net.minecraft.util.math.MathHelper;

public class SliderSetting extends AbstractSetting {
    protected float min;
    protected float max;
    protected float step;
    protected float value;
    private SliderFormatter formatter = SliderSetting::id_6401;

    public SliderSetting(SettingContainer container, String text) {
        super(container, text);
    }

    public SliderSetting(SettingContainer container, String text, String text2) {
        super(container, text);
    }

    public SliderSetting(SettingContainer container, String text, BooleanSupplier condition) {
        super(container, text, condition);
    }

    public SliderSetting(SettingContainer container, String text, String text2, BooleanSupplier condition) {
        super(container, text, condition);
    }

    public float getStep() {
        return this.step;
    }

    public SliderSetting withFormatter(SliderFormatter formatter) {
        this.formatter = formatter;
        return this;
    }

    @Override
    public void load(JsonElement json) {
        if (json.isJsonPrimitive() && json.getAsJsonPrimitive().isNumber()) {
            this.setValue(json.getAsFloat());
        }
    }

    public void id_6403(float value) {
        this.setValue(value);
    }

    public void setValue(float value) {
        this.value = MathHelper.clamp((float)(Math.round(value * (1.0 / this.step)) / (1.0 / this.step)), this.min, this.max);
    }

    public SliderSetting min(float min) {
        this.min = min;
        return this;
    }

    public String getFormattedSuffix() {
        return this.formatter.apply(this.getValue()).contains(" ") ? " " + Localization.translate(this.formatter.apply(this.getValue()).replace(" ", "")) : Localization.translate(this.formatter.apply(this.getValue()));
    }

    public SliderSetting max(float max) {
        this.max = max;
        return this;
    }

    public SliderSetting suffix(String suffix) {
        this.formatter = v -> computeSuffix(suffix, (Float)v);
        return this;
    }

    public SliderSetting step(float step) {
        this.step = step;
        return this;
    }

    private static String id_6401(float var0) {
        return "";
    }

    public float getMin() {
        return this.min;
    }

    public float getMax() {
        return this.max;
    }

    public float getValue() {
        return this.value;
    }

    private static String computeSuffix(String suffix, float v) {
        return suffix;
    }

    @Override
    public JsonElement save() {
        return new JsonPrimitive(this.value);
    }

    public SliderSetting defaultValue(float value) {
        this.setValue(value);
        return this;
    }

    public float getCurrentValue() {
        return this.value;
    }
}
