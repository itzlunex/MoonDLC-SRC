package us.m0vy.moondlc.m0vyguard;

import com.google.gson.JsonObject;
import java.util.function.Supplier;

public class GuiRangeComponent extends GuiComponent {
    private final RangeSetting rangeSetting;

    public GuiRangeComponent(RangeSetting rangeSetting, Supplier supplier) {
        super(rangeSetting.getName());
        this.rangeSetting = rangeSetting;
        this.setSupplier(supplier);
    }

    public float getStep() {
        return this.rangeSetting.getStep();
    }

    public float getLowerValue() {
        return this.rangeSetting.getLowerValue();
    }

    public float getMinValue() {
        return this.rangeSetting.getMinValue();
    }

    public float getUpperValue() {
        return this.rangeSetting.getUpperValue();
    }

    public void setLowerValue(float var1) {
        this.rangeSetting.setLowerValue(var1);
    }

    @Override
    public void addProperty(JsonObject json) {
    }

    @Override
    public void updateDefaultColor(JsonObject json) {
    }

    public float getMaxValue() {
        return this.rangeSetting.getMaxValue();
    }

    public void setUpperValue(float var1) {
        this.rangeSetting.setUpperValue(var1);
    }
}
