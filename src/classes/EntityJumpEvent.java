package us.m0vy.moondlc.m0vyguard;

import net.minecraft.entity.LivingEntity;

public class EntityJumpEvent extends CancellableEvent {
    private final LivingEntity entity;

    public EntityJumpEvent(LivingEntity entity) {
        this.entity = entity;
    }

    public LivingEntity getEntity() {
        return this.entity;
    }
}
