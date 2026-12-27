package us.m0vy.moondlc.m0vyguard;

import net.minecraft.entity.Entity;

public class AttackEntityEvent extends CancellableEvent {
    private final Entity target;

    public AttackEntityEvent(Entity target) {
        this.target = target;
    }

    public Entity getTarget() {
        return this.target;
    }
}
