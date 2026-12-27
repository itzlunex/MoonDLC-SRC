package us.m0vy.moondlc.m0vyguard;

import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.EntityHitResult;

@ModuleInfo(name = "MultiTask", category = ModuleCategory.id_2772, desc = "Allows mining and attacking while using items")
public class MultiTaskModule extends ModuleBase {
    private final Cls_255<Cls_024> id_5144 = MultiTaskModule::id_10295;

    private static void id_10295(Cls_024 var0) {
        if (mc.player != null && mc.world != null && mc.interactionManager != null) {
            if (mc.crosshairTarget instanceof BlockHitResult var1
                && var1.getBlockPos() != null
                && mc.options.attackKey.isPressed()
                && !mc.world.getBlockState(var1.getBlockPos()).isAir()) {
                mc.interactionManager.attackBlock(var1.getBlockPos(), var1.getSide());
                mc.player.swingHand(Hand.MAIN_HAND);
            }

            if (mc.crosshairTarget instanceof EntityHitResult var5
                && var5.getEntity() != null
                && mc.options.attackKey.isPressed()
                && mc.player.getAttackCooldownProgress(0.5F) > 0.9F) {
                mc.interactionManager.attackEntity(mc.player, var5.getEntity());
                mc.player.swingHand(Hand.MAIN_HAND);
            }
        }
    }
}
