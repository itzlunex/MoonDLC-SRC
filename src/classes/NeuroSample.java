package us.m0vy.moondlc.m0vyguard;

public final class NeuroSample {
    private final float[] values;
    private final float yawDelta;
    private final float pitchDelta;

    public NeuroSample(float[] values, float yawDelta, float pitchDelta) {
        this.values = values;
        this.yawDelta = yawDelta;
        this.pitchDelta = pitchDelta;
    }

    public float getYawDelta() {
        return this.yawDelta;
    }

    public float getPitchDelta() {
        return this.pitchDelta;
    }

    public float[] getValues() {
        return this.values;
    }
}
