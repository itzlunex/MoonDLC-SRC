package us.m0vy.moondlc.m0vyguard;

public class TimedAnimation {
    private long lastTime = 0L;
    private long speedMs = 0L;
    private double value2 = 0.0;
    private double targetValue = 0.0;
    private double value = 0.0;
    private EasingFunction linear = EasingFunction.LINEAR;

    public TimedAnimation computeTimedAnimation(double targetValue, long speedMs, EasingFunction linear, boolean var6) {
        if (!this.isFinished(var6, targetValue)) {
            this.linear = linear;
            this.speedMs = speedMs;
            this.lastTime = System.currentTimeMillis();
            this.value2 = this.value;
            this.targetValue = targetValue;
        }

        return this;
    }

    public void setValue(double value) {
        this.value = value;
    }

    public TimedAnimation computeTimedAnimation(double targetValue, long speedMs, EasingFunction linear) {
        return this.computeTimedAnimation(targetValue, speedMs, linear, false);
    }

    public double getValue() {
        return this.value;
    }

    public boolean update() {
        boolean finished = this.isFinished();
        if (finished) {
            this.value = RandomMath.lerp(this.value2, this.targetValue, this.linear.apply(this.getProgress()));
        } else {
            this.lastTime = 0L;
            this.value = this.targetValue;
        }

        return finished;
    }

    public double getTargetValue() {
        return this.targetValue;
    }

    private double getProgress() {
        return (double)(System.currentTimeMillis() - this.lastTime) / this.speedMs;
    }

    public boolean isFinished() {
        return !this.id_1133();
    }

    public boolean id_1133() {
        return this.getProgress() >= 1.0;
    }

    private boolean isFinished(boolean var1, double targetValue) {
        return var1 && this.isFinished() && (targetValue == this.value2 || targetValue == this.targetValue || targetValue == this.value);
    }

    public TimedAnimation JesusModule(float targetValue, long speedMs, EasingFunction linear) {
        return this.computeTimedAnimation(targetValue, speedMs, linear, false);
    }

    public double getValue2() {
        return this.value2;
    }

    public void setSpeedMs(long speedMs) {
        this.speedMs = speedMs;
    }

    public void setLinear(EasingFunction linear) {
        this.linear = linear;
    }
}
