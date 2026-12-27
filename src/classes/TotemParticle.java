package us.m0vy.moondlc.m0vyguard;

import net.minecraft.util.math.Vec3d;
import net.minecraft.util.Identifier;

public final class TotemParticle {
    public final int listCount;
    public final int rgb;
    public final Identifier identifier;
    public final long lastTime = System.currentTimeMillis();
    public Vec3d vec22;
    public Vec3d vec2;
    public Vec3d vec;

    public TotemParticle(Vec3d vec, Vec3d vec2, int listCount, int rgb, Identifier identifier) {
        this.vec22 = vec;
        this.vec2 = vec;
        this.vec = vec2;
        this.listCount = listCount;
        this.rgb = rgb;
        this.identifier = identifier;
    }

    public float Cls_289(long var1) {
        float progress = this.getProgress(var1);
        return (float)Math.pow(Math.max(0.0F, 1.0F - progress), 1.350000023841858);
    }

    public float getProgress(long var1) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        return Math.min(1.0F, (float)(System.currentTimeMillis() - this.lastTime) / (float)var1);
    }

    public Vec3d createPosition(float tickDelta) {
        return new Vec3d(
            this.vec22.x + (this.vec2.x - this.vec22.x) * tickDelta,
            this.vec22.y + (this.vec2.y - this.vec22.y) * tickDelta,
            this.vec22.z + (this.vec2.z - this.vec22.z) * tickDelta
        );
    }

    public boolean id_1693(float gravity, long var2, Vec3d pos) {
        this.vec22 = this.vec2;
        this.vec2 = this.vec2.add(this.vec);
        this.vec = this.vec.multiply(0.93).add(0.0, -gravity, 0.0);
        return System.currentTimeMillis() - this.lastTime >= var2 || pos.distanceTo(this.vec2) >= 64.0;
    }
}
