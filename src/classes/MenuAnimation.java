package us.m0vy.moondlc.m0vyguard;

public class MenuAnimation {
    private long duration;
    private float value;
    private MenuEasing menuEasing;
    private long lastTime;
    private float startValue;
    private float target;
    private boolean finished;
    private boolean id_7910;

    public MenuAnimation(long duration, float value, MenuEasing easeInOut) {
        this.duration = duration;
        this.menuEasing = easeInOut;
        this.value = value;
        this.startValue = value;
        this.target = value;
        this.finished = true;
    }

    public MenuAnimation(long duration, MenuEasing easeInOut) {
        this(duration, 0.0F, easeInOut);
    }

    public void setFinished(boolean finished) {
        this.finished = finished;
    }

    public void id_2737(float value) {
        if (LauncherSession.isVerified()) {
            this.value = value;
            this.startValue = value;
            this.target = value;
            this.finished = true;
            return;
        }

        LauncherSession.markUnverified();
        throw null;
    }

    public boolean id_0588() {
        return this.id_7910;
    }

    public float getStartValue() {
        return this.startValue;
    }

    public long getDuration() {
        return this.duration;
    }

    public void animate(boolean open) {
        this.animateTo(open ? 1.0F : 0.0F);
    }

    public float getValue() {
        return this.value;
    }

    public float animateTo(float target) {
        long now = System.currentTimeMillis();
        if (target != this.target) {
            this.startValue = this.value;
            this.target = target;
            this.lastTime = now;
            this.finished = false;
        }

        long var4 = now - this.lastTime;
        if (var4 >= this.duration) {
            this.value = this.target;
            this.finished = true;
            return this.value;
        } else {
            float var6 = (float)var4 / (float)this.duration;
            float var7 = this.menuEasing.ease(var6, 0.0F, 1.0F, 1.0F);
            this.value = this.startValue + (this.target - this.startValue) * var7;
            return this.value;
        }
    }

    public void id_7913() {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        if (this.id_7910) {
            this.animateTo(1.0F);
        } else {
            this.animateTo(0.0F);
        }

        if (this.value == 1.0F) {
            this.id_7910 = false;
        } else if (this.value == 0.0F) {
            this.id_7910 = true;
        }
    }

    public void id_7914(float value) {
        this.value = value;
        this.startValue = value;
        this.target = value;
        this.finished = true;
    }

    public void id_7915() {
        this.id_7914(0.0F);
    }

    public MenuEasing getMenuEasing() {
        return this.menuEasing;
    }

    public void setMenuEasing(MenuEasing menuEasing) {
        this.menuEasing = menuEasing;
    }

    public void setLastTime(long lastTime) {
        this.lastTime = lastTime;
    }

    public void setStartValue(float startValue) {
        this.startValue = startValue;
    }

    public float getTarget() {
        return this.target;
    }

    public void setDuration(long duration) {
        this.duration = duration;
    }

    public void setTarget(float target) {
        this.target = target;
    }

    public void id_7923(boolean var1) {
        this.id_7910 = var1;
    }

    public boolean isFinished() {
        return this.finished;
    }

    public long getLastTime() {
        return this.lastTime;
    }
}
