package us.m0vy.moondlc.m0vyguard;

import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.LivingEntity;

public class EntityDeathEvent extends Event {
    private final LivingEntity entity;
    private final DamageSource damageSource;

    public EntityDeathEvent(LivingEntity self, DamageSource source) {
        this.entity = self;
        this.damageSource = source;
    }

    public DamageSource getDamageSource() {
        return this.damageSource;
    }

    public LivingEntity getPrimeAdversary() {
        return this.entity.getPrimeAdversary();
    }

    public LivingEntity getEntity() {
        return this.entity;
    }
}
