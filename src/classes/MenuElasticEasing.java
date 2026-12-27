package us.m0vy.moondlc.m0vyguard;

public abstract class MenuElasticEasing implements MenuEasing {
    private float amplitude;
    private float period;

    public MenuElasticEasing(float amplitude, float period) {
        this.amplitude = amplitude;
        this.period = period;
    }

    public MenuElasticEasing() {
        this(-1.0F, 0.0F);
    }

    public void setPeriod(float period) {
        this.period = period;
    }

    public float getAmplitude() {
        return this.amplitude;
    }

    public float getPeriod() {
        return this.period;
    }

    public void setAmplitude(float amplitude) {
        this.amplitude = amplitude;
    }
}
