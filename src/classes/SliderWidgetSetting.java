package us.m0vy.moondlc.m0vyguard;

import net.minecraft.util.math.MathHelper;

public class SliderWidgetSetting extends WidgetSetting {
    private final float min;
    private final float max;
    private final float step;
    private final String format;
    private float progress;

    public SliderWidgetSetting(String name, float min, float max, float var4, float value, String text) {
        super(name, MathHelper.clamp(value, min, max));
        this.min = min;
        this.max = max;
        this.step = Math.max(0.001F, var4);
        this.format = text != null ? text : "%.1f";
        this.progress = this.getProgress();
    }

    public String getFormat() {
        return this.format;
    }

    @Override
    public String serialize() {
        return String.valueOf(this.value);
    }

    public float computeProgress(float var1) {
        float progress = this.getProgress();
        this.progress = this.progress + (progress - this.progress) * MathHelper.clamp(var1 * 16.0F, 0.05F, 1.0F);
        if (Math.abs(progress - this.progress) < 0.001F) {
            this.progress = progress;
        }

        return this.progress;
    }

    public String getFormattedValue() {
        return String.format(this.format, this.value);
    }

    @Override
    public void deserialize(String text) {
        if (text != null) {
            try {
                float value = Float.parseFloat(text.trim());
                this.setValue(MathHelper.clamp(value, this.min, this.max));
                this.progress = this.getProgress();
            } catch (NumberFormatException exception) {
            }
        }
    }

    public float getProgress() {
        return this.max <= this.min ? 0.0F : MathHelper.clamp(((Float)this.value - this.min) / (this.max - this.min), 0.0F, 1.0F);
    }

    public float getStep() {
        return this.step;
    }

    public float getMin() {
        return this.min;
    }

    public float getMax() {
        return this.max;
    }

    public void setProgress(float value) {
        float var2 = this.min + (this.max - this.min) * MathHelper.clamp(value, 0.0F, 1.0F);
        float value2 = Math.round((var2 - this.min) / this.step) * this.step + this.min;
        this.setValue(MathHelper.clamp(value2, this.min, this.max));
    }
}
