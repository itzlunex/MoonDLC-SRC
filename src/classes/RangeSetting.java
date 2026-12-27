package us.m0vy.moondlc.m0vyguard;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.function.BooleanSupplier;
import net.minecraft.util.math.MathHelper;

public class RangeSetting extends AbstractSetting {
    private float lowerValue;
    private float upperValue;
    private float min;
    private float max;
    private float step;

    public RangeSetting(SettingContainer container, String text, BooleanSupplier condition) {
        super(container, text, condition);
    }

    public RangeSetting(SettingContainer container, String text) {
        super(container, text);
    }

    @Override
    public void load(JsonElement json) {
        if (json.isJsonObject()) {
            JsonObject json2 = json.getAsJsonObject();
            if (json2.has("first")) {
                this.setLowerValue(json2.get("first").getAsFloat());
            }

            if (json2.has("second")) {
                this.setUpperValue(json2.get("second").getAsFloat());
            }
        }
    }

    @Override
    public JsonElement save() {
        JsonObject json = new JsonObject();
        json.addProperty("first", this.lowerValue);
        json.addProperty("second", this.upperValue);
        return json;
    }

    public float getUpperValue() {
        return this.upperValue;
    }

    public void setLowerValue(float var1) {
        this.lowerValue = (float)MathHelper.clamp(Math.round(var1 * (1.0 / this.step)) / (1.0 / this.step), this.min, this.max);
    }

    public RangeSetting computeRangeSetting(float min) {
        this.min = min;
        return this;
    }

    public float getLower() {
        return this.lowerValue;
    }

    public RangeSetting max(float max) {
        this.max = max;
        return this;
    }

    public void setUpperValue(float var1) {
        this.upperValue = (float)MathHelper.clamp(Math.round(var1 * (1.0 / this.step)) / (1.0 / this.step), this.min, this.max);
    }

    public RangeSetting defaultUpper(float upperValue) {
        this.upperValue = upperValue;
        return this;
    }

    public float getLowerValue() {
        return this.lowerValue;
    }

    public float getMinValue() {
        return this.min;
    }

    public void setStep(float step) {
        this.step = step;
    }

    public RangeSetting step(float step) {
        this.step = step;
        return this;
    }

    public float getUpper() {
        return this.upperValue;
    }

    public void setMax(float max) {
        this.max = max;
    }

    public float getMaxValue() {
        return this.max;
    }

    public void id_7622(float var1) {
        this.setUpperValue(var1);
    }

    public RangeSetting defaultLower(float lowerValue) {
        this.lowerValue = lowerValue;
        return this;
    }

    public void id_5504(float var1) {
        this.setLowerValue(var1);
    }

    public float getStep() {
        return this.step;
    }

    public void setMin(float min) {
        this.min = min;
    }
}
