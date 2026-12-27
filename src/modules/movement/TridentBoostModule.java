package us.m0vy.moondlc.m0vyguard;

import net.minecraft.entity.MovementType;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.sound.SoundCategory;
import net.minecraft.util.math.MathHelper;

@ModuleInfo(name = "TridentBoost", category = ModuleCategory.MOVEMENT, desc = "Boosts riptide trident movement")
public class TridentBoostModule extends ModuleBase {
    private final ModeSetting mode = new ModeSetting(this, "Mode");
    private final ModeOption motion = new ModeOption(this.mode, "Motion");
    private final ModeOption factor = new ModeOption(this.mode, "Factor");
    private final ModeOption none = new ModeOption(this.mode, "None");
    private final SliderSetting factorAmount = new SliderSetting(this, "Factor")
        .min(0.1F)
        .max(20.0F)
        .step(0.1F)
        .defaultValue(1.0F);
    private final SliderSetting cooldown = new SliderSetting(this, "Cooldown")
        .min(0.0F)
        .max(20.0F)
        .step(1.0F)
        .defaultValue(10.0F);
    private final BooleanSetting anyWeather = new BooleanSetting(this, "AnyWeather").defaultValue(true);
    private static TridentBoostModule instance;
    private final EventListener<TridentUseEvent> tridentUseListener = this::onTridentUse;
    private static final int id_10656 = -1181118838;
    private static final int id_10657 = 393582519;

    public TridentBoostModule() {
        instance = this;
    }

    public static TridentBoostModule getInstance() {
        return instance;
    }

    private void onTridentUse(TridentUseEvent event) {
        if (mc.player != null && mc.world != null) {
            if (mc.player.getItemUseTime() >= this.cooldown.getValue()) {
                float tridentSpinAttackStrength = EnchantmentHelper.getTridentSpinAttackStrength(mc.player.getActiveItem(), mc.player);
                boolean var3 = this.anyWeather.isEnabled() || mc.player.isTouchingWaterOrRain() || this.none.isSelected();
                if (var3 && tridentSpinAttackStrength > 0.0F) {
                    float yaw = mc.player.getYaw();
                    float pitch = mc.player.getPitch();
                    float deltaX = -MathHelper.sin(yaw * 0.017453292F)
                        * MathHelper.cos(pitch * 0.017453292F);
                    float deltaY = -MathHelper.sin(pitch * 0.017453292F);
                    float deltaZ = MathHelper.cos(yaw * 0.017453292F)
                        * MathHelper.cos(pitch * 0.017453292F);
                    float var9 = MathHelper.sqrt(deltaX * deltaX + deltaY * deltaY + deltaZ * deltaZ);
                    float factorAmount;
                    if (this.factor.isSelected()) {
                        factorAmount = this.factorAmount.getValue()
                            * 3.0F
                            * ((1.0F + tridentSpinAttackStrength) / 4.0F);
                    } else if (this.motion.isSelected()) {
                        factorAmount = this.factorAmount.getValue();
                    } else {
                        factorAmount = 3.0F;
                    }

                    deltaX *= factorAmount / var9;
                    deltaY *= factorAmount / var9;
                    deltaZ *= factorAmount / var9;
                    mc.player.addVelocity(deltaX, deltaY, deltaZ);
                    mc.player
                        .useRiptide(20, 8.0F, mc.player.getActiveItem());
                    if (mc.player.isOnGround()) {
                        mc.player
                            .move(MovementType.SELF, new Vec3d(0.0, 1.1999999284744263, 0.0));
                    }

                    mc.world.playSoundFromEntity(null, mc.player, (SoundEvent)SoundEvents.ITEM_TRIDENT_RIPTIDE_1.value(), SoundCategory.PLAYERS, 1.0F, 1.0F);
                }
            }

            event.cancel();
        }
    }

    public boolean isAnyWeather() {
        return this.anyWeather.isEnabled();
    }
}
