package us.m0vy.moondlc.m0vyguard;

public abstract class ElasticEasing implements Easing {
    private float amplitude;
    private float period;

    public ElasticEasing(float amplitude, float period) {
        this.amplitude = amplitude;
        this.period = period;
    }

    public ElasticEasing() {
        this(-1.0F, 0.0F);
    }

    public void setAmplitude(float amplitude) {
        this.amplitude = amplitude;
    }

    public float getPeriod() {
        return this.period;
    }

    public float getAmplitude() {
        return this.amplitude;
    }

    public void setPeriod(float period) {
        this.period = period;
    }
}
