package us.m0vy.moondlc.m0vyguard;

public final class HitBubbleRipple {
    public final float id_6133;
    public final float id_3944;
    public final float id_6134;
    public final float Cls_743;
    public final long lastTime2;

    public HitBubbleRipple(float var1, float var2, float var3, float var4, long lastTime2) {
        this.id_6133 = var1;
        this.id_3944 = var2;
        this.id_6134 = var3;
        this.Cls_743 = var4;
        this.lastTime2 = lastTime2;
    }

    public float getProgress(long lastTime) {
        return (float)(lastTime - this.lastTime2) / this.Cls_743;
    }
}
