package us.m0vy.moondlc.m0vyguard;

import net.minecraft.client.util.math.MatrixStack;

public class ScrollHandler implements ClientAccess {
    private double minScroll;
    private double scroll;
    private double targetScroll;
    private double speed;
    public static final double id_5924 = 1.0;
    private final Animation animation = new Animation(100L, Easing.OVERSHOOT_STRONG);

    public ScrollHandler() {
        this.scroll = 0.0;
        this.targetScroll = 0.0;
        this.speed = 28.0;
    }

    public void scrollBy(double vertical) {
        this.targetScroll = Math.min(Math.max(this.targetScroll + vertical * this.speed, this.minScroll), 0.0);
    }

    public void update() {
        this.targetScroll = Math.min(Math.max(this.targetScroll, this.minScroll), 0.0);
        double var1 = (this.targetScroll - this.scroll) * 0.18;
        this.scroll += var1;
        if (Math.abs(this.targetScroll - this.scroll) < 0.05) {
            this.scroll = this.targetScroll;
        }
    }

    public void setTargetScroll(double targetScroll) {
        this.targetScroll = targetScroll;
    }

    public double getTargetScroll() {
        return this.targetScroll;
    }

    public double getScroll() {
        return -this.scroll;
    }

    public double getMinScroll() {
        return this.minScroll;
    }

    public void reset() {
        this.scroll = 0.0;
        this.targetScroll = 0.0;
    }

    public void setMinScroll(double minScroll) {
        this.minScroll = minScroll;
        this.targetScroll = Math.min(Math.max(this.targetScroll, this.minScroll), 0.0);
    }

    public void onKeyPressed(int keyCode) {
        if (keyCode == 265) {
            this.scrollBy(1.0);
        } else if (keyCode == 264) {
            this.scrollBy(-1.0);
        }
    }

    public void id_5930(MatrixStack matrices, double var2, double var4, double var6, double var8, double var10) {
        if (!(var10 <= var8)) {
            double var12 = 50.0;
            double var14 = var4 + this.scroll / this.minScroll * (var8 - var12);
        }
    }

    public void setSpeed(double speed) {
        this.speed = speed;
    }

    public double getSpeed() {
        return this.speed;
    }

    public void setScroll(double scroll) {
        this.scroll = scroll;
    }

    public Animation getAnimation() {
        return this.animation;
    }
}
