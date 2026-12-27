package us.m0vy.moondlc.m0vyguard;

import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.network.ClientPlayerEntity;

@ModuleInfo(name = "Jesus", category = ModuleCategory.MOVEMENT, desc = "Walk on water and lava")
public class JesusModule extends ModuleBase {
    private final ModeSetting mode = new ModeSetting(this, "Mode");
    private final ModeOption solid = new ModeOption(this.mode, "Solid");
    private final ModeOption dolphin = new ModeOption(this.mode, "Dolphin");
    private final ModeOption bounce = new ModeOption(this.mode, "Bounce");
    private final ModeOption metaHvH = new ModeOption(this.mode, "MetaHvH");
    private final EventListener<TickEvent> tickListener = this::onTick;
    private static final int id_4685 = 213388326;
    private static final int id_4686 = 259506200;

    private static void id_4689(double var0) {
    }

    private void onTick(TickEvent event) {
        if (mc.player != null) {
            if (this.metaHvH.isSelected()) {
                this.id_4692();
                return;
            }

            if (this.solid.isSelected()) {
                if (mc.player.isTouchingWater()) {
                    if (!mc.player.isSubmergedInWater()) {
                        mc.player
                            .setVelocity(
                                mc.player.getVelocity().x,
                                0.1,
                                mc.player.getVelocity().z
                            );
                    }
                }
            }

            return;
        }
    }

    private boolean id_4695(String text) {
        return text.contains("Melon") || text.contains("Slice") || text.contains("Ломтик Дыни");
    }

    private void id_4692() {
        if (mc.player != null && (mc.player.isTouchingWater() || mc.player.isInLava())) {
            StatusEffectInstance statusEffect = mc.player.getStatusEffect(StatusEffects.SPEED);
            StatusEffectInstance statusEffect2 = mc.player.getStatusEffect(StatusEffects.SLOWNESS);
            String text = mc.player.getOffHandStack().getName().getString();
            float var4;
            if (this.id_4695(text) && statusEffect != null && statusEffect.getAmplifier() == 2) {
                var4 = 0.49254498F;
            } else if (statusEffect != null) {
                if (statusEffect.getAmplifier() == 2) {
                    var4 = 0.506F;
                } else if (statusEffect.getAmplifier() == 1) {
                    var4 = 0.44F;
                } else {
                    var4 = 0.44F * (1.0F + 0.1F * (statusEffect.getAmplifier() + 1));
                }
            } else {
                var4 = 0.2992F;
            }

            if (statusEffect2 != null) {
                var4 *= 0.85F;
            }

            id_4689(var4);
            if (!MovementUtil.id_4702()) {
                mc.player.setVelocity(0.0, mc.player.getVelocity().y, 0.0);
            }

            mc.player.setVelocity(mc.player.getVelocity().x, mc.options.jumpKey.isPressed()
                    ? 0.019
                    : 0.003, mc.player.getVelocity().z);
        }
    }
}
