package us.m0vy.moondlc.m0vyguard;

import java.awt.Color;

public final class HitParticle {
    public double x;
    public double y;
    public double z;
    public double x2;
    public double y2;
    public double z2;
    public double id_7446;
    public double id_9608;
    public double id_9470;
    public float id_2935;
    public final float id_9609;
    public final int hitParticleCount;
    public final long lastTime;
    public final HitParticlesModule hitParticlesModule;

    public HitParticle(HitParticlesModule hitParticlesModule, double x, double y, double z, double var8, double var10, double var12, float var14, float var15, int hitParticleCount) {
        this.hitParticlesModule = hitParticlesModule;
        this.x = x;
        this.y = y;
        this.z = z;
        this.x2 = x;
        this.y2 = y;
        this.z2 = z;
        this.id_7446 = var8;
        this.id_9608 = var10;
        this.id_9470 = var12;
        this.id_2935 = var14;
        this.id_9609 = var15;
        this.hitParticleCount = hitParticleCount;
        this.lastTime = System.currentTimeMillis();
    }

    public Color computeColor(float fade) {
        Color color = this.hitParticlesModule.colorAnimation.isEnabled()
            ? Color.getHSBColor((float)(
                        (
                                System.currentTimeMillis() / 12L
                                    + this.hitParticleCount * 14L
                            )
                            % 360L
                    )
                    / 360.0F, 0.7F, 1.0F)
            : new Color(this.hitParticlesModule.color.getColor().toArgb(), true);
        return new Color(color.getRed(), color.getGreen(), color.getBlue(), Math.max(0, Math.min(255, Math.round(color.getAlpha() * fade))));
    }

    public float getFade() {
        long var1 = System.currentTimeMillis() - this.lastTime;
        long var3 = Math.max(1L, Math.round(this.hitParticlesModule.lifetime.getValue() * 1000.0F));
        float var5 = Math.min(1.0F, (float)var1 / (float)var3);
        return (float)Math.pow(Math.max(0.0F, 1.0F - var5), this.hitParticlesModule.fadeSpeed.getValue());
    }

    public boolean id_2925() {
        this.x2 = this.x;
        this.y2 = this.y;
        this.z2 = this.z;
        this.x = this.x + this.id_7446;
        this.y = this.y + this.id_9608;
        this.z = this.z + this.id_9470;
        this.id_9608 = this.id_9608 - this.hitParticlesModule.gravity.getValue();
        this.id_7446 *= 0.98;
        this.id_9608 *= 0.98;
        this.id_9470 *= 0.98;
        this.id_2935 = this.id_2935 + this.id_9609 * 0.05F;
        return System.currentTimeMillis() - this.lastTime >= Math.round(this.hitParticlesModule.lifetime.getValue() * 1000.0F);
    }
}
