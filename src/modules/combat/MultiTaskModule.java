package us.m0vy.moondlc.m0vyguard;

import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.EntityHitResult;

@ModuleInfo(name = "MultiTask", category = ModuleCategory.COMBAT, desc = "Allows mining and attacking while using items")
public class MultiTaskModule extends ModuleBase {
    private final EventListener<TickEvent> tickListener = MultiTaskModule::onTick;

    private static void onTick(TickEvent event) {
        if (mc.player != null && mc.world != null && mc.interactionManager != null) {
            if (mc.crosshairTarget instanceof BlockHitResult blockHitResult
                && blockHitResult.getBlockPos() != null
                && mc.options.attackKey.isPressed()
                && !mc.world.getBlockState(blockHitResult.getBlockPos()).isAir()) {
                mc.interactionManager.attackBlock(blockHitResult.getBlockPos(), blockHitResult.getSide());
                mc.player.swingHand(Hand.MAIN_HAND);
            }

            if (mc.crosshairTarget instanceof EntityHitResult entityHitResult
                && entityHitResult.getEntity() != null
                && mc.options.attackKey.isPressed()
                && mc.player.getAttackCooldownProgress(0.5F) > 0.9F) {
                mc.interactionManager.attackEntity(mc.player, entityHitResult.getEntity());
                mc.player.swingHand(Hand.MAIN_HAND);
            }
        }
    }
}
