package us.m0vy.moondlc.m0vyguard;

import net.minecraft.util.math.Vec3d;

public final class JumpCircle {
    public final Vec3d position;
    public final int id_7892;
    public final float maxTime;
    public final long lastTime;
    public final float id_7893;
    public final float id_7894;
    public final float id_5070;

    public JumpCircle(Vec3d position, int var2, float maxTime, long now, float var6, float var7, float var8) {
        this.position = position;
        this.id_7892 = var2;
        this.maxTime = maxTime;
        this.lastTime = now;
        this.id_7893 = var6;
        this.id_7894 = var7;
        this.id_5070 = var8;
    }

    public float getProgress(long lastTime) {
        return (float)(lastTime - this.lastTime) / this.maxTime;
    }
}
