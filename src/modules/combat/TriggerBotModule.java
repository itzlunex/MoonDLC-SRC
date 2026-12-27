package us.m0vy.moondlc.m0vyguard;

import net.minecraft.util.Hand;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.hit.EntityHitResult;

@ModuleInfo(name = "Trigger Bot", category = ModuleCategory.id_2772, desc = "Automatically attacks targets under your crosshair")
public class TriggerBotModule extends ModuleBase {
    public final Cls_366 cooldownThreshold = new Cls_366(this, "Cooldown")
        .id_0154(0.5F)
        .id_0155(1.0F)
        .id_0156(0.05F)
        .id_0157(0.95F);

    private final Cls_255<Cls_024> onTick = this::handleTick;

    private void handleTick(Cls_024 event) {
        if (mc.player == null || mc.world == null || mc.interactionManager == null) {
            return;
        }
        if (mc.player.getAttackCooldownProgress(0.5F) < this.cooldownThreshold.id_1840()) {
            return;
        }
        if (mc.crosshairTarget instanceof EntityHitResult entityHit) {
            Entity target = entityHit.getEntity();
            if (target instanceof LivingEntity living && living.isAlive() && living != mc.player) {
                mc.interactionManager.attackEntity(mc.player, living);
                mc.player.swingHand(Hand.MAIN_HAND);
            }
        }
    }
}
