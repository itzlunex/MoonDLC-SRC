package us.m0vy.moondlc.m0vyguard;

import net.minecraft.util.Hand;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.hit.EntityHitResult;

@ModuleInfo(name = "Trigger Bot", category = ModuleCategory.COMBAT, desc = "Automatically attacks targets under your crosshair")
public class TriggerBotModule extends ModuleBase {
    public final SliderSetting cooldownThreshold = new SliderSetting(this, "Cooldown")
        .min(0.5F)
        .max(1.0F)
        .step(0.05F)
        .defaultValue(0.95F);

    private final EventListener<TickEvent> onTick = this::handleTick;

    private void handleTick(TickEvent event) {
        if (mc.player == null || mc.world == null || mc.interactionManager == null) {
            return;
        }
        if (mc.player.getAttackCooldownProgress(0.5F) < this.cooldownThreshold.getCurrentValue()) {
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
