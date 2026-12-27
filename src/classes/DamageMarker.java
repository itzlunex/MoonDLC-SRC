package us.m0vy.moondlc.m0vyguard;

import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.Vec3d;

public final class DamageMarker {
    public final LivingEntity entity;
    public final String plainString;
    public final float id_9105;
    public final Vec3d position;
    public final long lastTime;
    public final long lifeTime;

    public DamageMarker(LivingEntity entity, String plainString, float var3, Vec3d position, long now, long lifeTime) {
        this.entity = entity;
        this.plainString = plainString;
        this.id_9105 = var3;
        this.position = position;
        this.lastTime = now;
        this.lifeTime = Math.max(1L, lifeTime);
    }
}
