package us.m0vy.moondlc.m0vyguard;

import net.minecraft.entity.Entity;

public class PostAttackEvent extends Event {
    private final Entity entity;

    public PostAttackEvent(Entity target) {
        this.entity = target;
    }

    public Entity getEntity() {
        return this.entity;
    }
}
