package us.m0vy.moondlc.m0vyguard;

import net.minecraft.util.math.Vec3d;

public final class PearlParticle {
    public double x;
    public double y;
    public double z;
    public double x2;
    public double y2;
    public double z2;
    public double velocityX;
    public double velocityY;
    public double velocityZ;
    public final float gravity;
    public final int pearlParticleCount;
    public final long lastTime;
    public final PearlParticlesModule pearlParticlesModule;

    public PearlParticle(PearlParticlesModule pearlParticlesModule, Vec3d pos, double velocityX, double velocityY, double velocityZ, float gravity, int pearlParticleCount) {
        this.pearlParticlesModule = pearlParticlesModule;
        this.x = pos.x;
        this.y = pos.y;
        this.z = pos.z;
        this.x2 = pos.x;
        this.y2 = pos.y;
        this.z2 = pos.z;
        this.velocityX = velocityX;
        this.velocityY = velocityY;
        this.velocityZ = velocityZ;
        this.gravity = gravity;
        this.pearlParticleCount = pearlParticleCount;
        this.lastTime = System.currentTimeMillis();
    }

    public boolean Cls_449() {
        this.x = this.x2;
        this.y = this.y2;
        this.z = this.z2;
        this.x2 = this.x2 + this.velocityX;
        this.y2 = this.y2 + this.velocityY;
        this.z2 = this.z2 + this.velocityZ;
        this.velocityY = this.velocityY - this.gravity;
        this.velocityX *= 0.96;
        this.velocityY *= 0.96;
        this.velocityZ *= 0.96;
        return System.currentTimeMillis() - this.lastTime >= Math.round(this.pearlParticlesModule.lifetime.getValue() * 1000.0F);
    }

    public float id_1049() {
        long var1 = System.currentTimeMillis() - this.lastTime;
        long var3 = Math.max(1L, Math.round(this.pearlParticlesModule.lifetime.getValue() * 1000.0F));
        return Math.min(1.0F, (float)var1 / (float)var3);
    }
}
