package us.m0vy.moondlc.m0vyguard;

public abstract class GuiElasticEasing implements GuiEasing {
    private float amplitude;
    private float period;

    public GuiElasticEasing(float amplitude, float period) {
        this.amplitude = amplitude;
        this.period = period;
    }

    public GuiElasticEasing() {
        this(-1.0F, 0.0F);
    }

    public float getAmplitude() {
        return this.amplitude;
    }

    public void setAmplitude(float amplitude) {
        this.amplitude = amplitude;
    }

    public void setPeriod(float period) {
        this.period = period;
    }

    public float getPeriod() {
        return this.period;
    }
}
