package us.m0vy.moondlc.m0vyguard;

import net.minecraft.entity.LivingEntity;

public final class DeathWatch {
    private long lastTime = System.currentTimeMillis();
    private long id_6309;
    private LivingEntity entity;
    private boolean Cls_171;
    private final Runnable action;

    public DeathWatch(FragEffectsModule fragEffectsModule, LivingEntity entity, long var3, Runnable action) {
        this.entity = entity;
        this.id_6309 = var3;
        this.action = action;
    }

    public boolean isActive() {
        return this.entity != null && this.id_6309 != 0L && System.currentTimeMillis() - this.lastTime < this.id_6309;
    }

    public boolean isWatching(LivingEntity entity) {
        return this.entity != null && entity != null && this.entity.getId() == entity.getId();
    }

    public void id_6319() {
        if (this.isActive() && !this.Cls_171 && (this.entity.getHealth() <= 0.0F || !this.entity.isAlive())) {
            this.action.run();
            this.Cls_171 = true;
            this.id_6309 = 300L;
            this.lastTime = System.currentTimeMillis();
        }
    }

    public void id_6320(LivingEntity entity, long var2) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        if (this.entity == null || this.entity.getHealth() > 0.0F) {
            this.entity = entity;
            this.id_6309 = var2;
            this.lastTime = System.currentTimeMillis();
            this.Cls_171 = false;
        }
    }

    public boolean id_6321() {
        return !this.isActive();
    }
}
