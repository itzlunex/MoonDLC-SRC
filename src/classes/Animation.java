package us.m0vy.moondlc.m0vyguard;

public class Animation {
    private long duration;
    private float value;
    private Easing easing;
    private long startTime;
    private float startValue;
    private float target;
    private boolean finished;
    private boolean id_4284;

    public Animation(long duration, float initialValue, Easing easing) {
        this.duration = duration;
        this.easing = easing;
        this.value = initialValue;
        this.startValue = initialValue;
        this.target = initialValue;
        this.finished = true;
    }

    public Animation(long duration, Easing easing) {
        this(duration, 0.0F, easing);
    }

    public float getValue() {
        return this.value;
    }

    public void setValue(float value) {
        this.value = value;
        this.startValue = value;
        this.target = value;
        this.finished = true;
    }

    public void animate(boolean forward) {
        this.animateTo(forward ? 1.0F : 0.0F);
    }

    public float animateTo(float target) {
        long startTime = System.currentTimeMillis();
        if (target != this.target) {
            this.startValue = this.value;
            this.target = target;
            this.startTime = startTime;
            this.finished = false;
        }

        long var4 = startTime - this.startTime;
        if (var4 >= this.duration) {
            this.value = this.target;
            this.finished = true;
            return this.value;
        } else {
            float time = (float)var4 / (float)this.duration;
            float var7 = this.easing.ease(time, 0.0F, 1.0F, 1.0F);
            this.value = this.startValue + (this.target - this.startValue) * var7;
            return this.value;
        }
    }

    public boolean isFinished() {
        return this.finished;
    }

    public long getDuration() {
        return this.duration;
    }

    public Easing getEasing() {
        return this.easing;
    }

    public void reset() {
        this.snapTo(0.0F);
    }

    public long getStartTime() {
        return this.startTime;
    }

    public void setStartValue(float startValue) {
        this.startValue = startValue;
    }

    public void setFinished(boolean finished) {
        this.finished = finished;
    }

    public void id_9559(boolean var1) {
        this.id_4284 = var1;
    }

    public boolean id_8310() {
        return this.id_4284;
    }

    public float getTarget() {
        return this.target;
    }

    public void setEasing(Easing easing) {
        this.easing = easing;
    }

    public void setStartTime(long startTime) {
        this.startTime = startTime;
    }

    public void snapTo(float value) {
        this.value = value;
        this.startValue = value;
        this.target = value;
        this.finished = true;
    }

    public float getStartValue() {
        return this.startValue;
    }

    public void id_10750() {
        if (this.id_4284) {
            this.animateTo(1.0F);
        } else {
            this.animateTo(0.0F);
        }

        if (this.value == 1.0F) {
            this.id_4284 = false;
        } else if (this.value == 0.0F) {
            this.id_4284 = true;
        }
    }

    public void setTarget(float target) {
        this.target = target;
    }

    public void setDuration(long duration) {
        this.duration = duration;
    }
}
