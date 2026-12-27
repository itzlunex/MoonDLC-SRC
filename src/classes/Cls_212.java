package us.m0vy.moondlc.m0vyguard;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.projectile.FireworkRocketEntity;
import net.minecraft.util.math.Vec3d;

public class Cls_212 extends Event {
    private final LivingEntity entity;
    private Vec3d position;
    private final FireworkRocketEntity fireworkRocketEntity;

    public Cls_212(LivingEntity entity, Vec3d position, FireworkRocketEntity fireworkRocketEntity) {
        this.entity = entity;
        this.position = position;
        this.fireworkRocketEntity = fireworkRocketEntity;
    }

    public void setPosition(Vec3d position) {
        this.position = position;
    }

    public FireworkRocketEntity getFireworkRocketEntity() {
        return this.fireworkRocketEntity;
    }

    public LivingEntity getEntity() {
        return this.entity;
    }

    public Vec3d getPosition() {
        return this.position;
    }
}
