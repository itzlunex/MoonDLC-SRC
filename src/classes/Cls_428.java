package us.m0vy.moondlc.m0vyguard;

import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.LivingEntity;

public class Cls_428 {
    private final LivingEntity entity;
    private final DamageSource damageSource;

    public Cls_428(LivingEntity entity, DamageSource damageSource) {
        this.entity = entity;
        this.damageSource = damageSource;
    }

    public DamageSource getDamageSource() {
        return this.damageSource;
    }

    public LivingEntity getEntity() {
        return this.entity;
    }
}
