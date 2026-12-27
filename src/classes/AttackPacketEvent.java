package us.m0vy.moondlc.m0vyguard;

import net.minecraft.entity.Entity;

public class AttackPacketEvent extends CancellableEvent {
    private final Entity entity;

    public AttackPacketEvent(Entity target) {
        this.entity = target;
    }

    public Entity getEntity() {
        return this.entity;
    }
}
