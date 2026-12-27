package us.m0vy.moondlc.m0vyguard;

public class GuiAnimation {
    private long duration;
    private float categoryIndex;
    private GuiEasing guiEasing;
    private long lastTime;
    private float categoryIndex2;
    private float categoryIndex3;
    private boolean id_5697;
    private boolean id_5855;

    public GuiAnimation(long duration, float categoryIndex, GuiEasing overshootStrong) {
        this.duration = duration;
        this.guiEasing = overshootStrong;
        this.categoryIndex = categoryIndex;
        this.categoryIndex2 = categoryIndex;
        this.categoryIndex3 = categoryIndex;
        this.id_5697 = true;
    }

    public GuiAnimation(long duration, GuiEasing cubicOut) {
        this(duration, 0.0F, cubicOut);
    }

    public void setValue(float categoryIndex) {
        this.categoryIndex = categoryIndex;
        this.categoryIndex2 = categoryIndex;
        this.categoryIndex3 = categoryIndex;
        this.id_5697 = true;
    }

    public void reset() {
        this.id_5857(0.0F);
    }

    public boolean id_5858() {
        return this.id_5697;
    }

    public void animate(boolean booleanSetting) {
        this.computeCategoryIndex(booleanSetting ? 1.0F : 0.0F);
    }

    public long getLastTime() {
        return this.lastTime;
    }

    public void id_5860(boolean var1) {
        this.id_5855 = var1;
    }

    public void id_5861(float categoryIndex) {
        if (categoryIndex != this.categoryIndex3) {
            this.categoryIndex2 = this.categoryIndex;
            this.categoryIndex3 = categoryIndex;
            this.lastTime = System.currentTimeMillis();
            this.id_5697 = false;
        }
    }

    public void setCategoryIndex2(float categoryIndex) {
        this.categoryIndex2 = categoryIndex;
    }

    public void setCategoryIndex3(float categoryIndex) {
        this.categoryIndex3 = categoryIndex;
    }

    public void setDuration(long duration) {
        this.duration = duration;
    }

    public void id_5857(float categoryIndex) {
        this.categoryIndex = categoryIndex;
        this.categoryIndex2 = categoryIndex;
        this.categoryIndex3 = categoryIndex;
        this.id_5697 = true;
    }

    public float getCategoryIndex() {
        return this.categoryIndex;
    }

    public void id_5865(boolean var1) {
        this.id_5697 = var1;
    }

    public float computeCategoryIndex() {
        return this.computeCategoryIndex(this.categoryIndex3);
    }

    public long getDuration() {
        return this.duration;
    }

    public boolean id_5486() {
        return this.id_5855;
    }

    public void setGuiEasing(GuiEasing overshootStrong) {
        this.guiEasing = overshootStrong;
    }

    public float computeCategoryIndex(float categoryIndex) {
        long now = System.currentTimeMillis();
        if (categoryIndex != this.categoryIndex3) {
            this.categoryIndex2 = this.categoryIndex;
            this.categoryIndex3 = categoryIndex;
            this.lastTime = now;
            this.id_5697 = false;
        }

        long var4 = now - this.lastTime;
        if (var4 >= this.duration) {
            this.categoryIndex = this.categoryIndex3;
            this.id_5697 = true;
            return this.categoryIndex;
        } else {
            float var6 = (float)var4 / (float)this.duration;
            float var7 = this.guiEasing.ease(var6, 0.0F, 1.0F, 1.0F);
            this.categoryIndex = this.categoryIndex2 + (this.categoryIndex3 - this.categoryIndex2) * var7;
            return this.categoryIndex;
        }
    }

    public GuiEasing getGuiEasing() {
        return this.guiEasing;
    }

    public float getCategoryIndex2() {
        return this.categoryIndex2;
    }

    public float getCategoryIndex3() {
        return this.categoryIndex3;
    }

    public void setLastTime(long lastTime) {
        this.lastTime = lastTime;
    }
}
