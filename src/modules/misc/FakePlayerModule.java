package us.m0vy.moondlc.m0vyguard;

import com.google.common.collect.Multimap;
import com.mojang.authlib.GameProfile;
import com.mojang.authlib.properties.PropertyMap;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import net.minecraft.util.Hand;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.math.Vec3d;
import net.minecraft.text.Text;
import net.minecraft.sound.SoundEvents;
import net.minecraft.sound.SoundCategory;
import net.minecraft.util.math.MathHelper;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.client.network.OtherClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity.RemovalReason;

@ModuleInfo(name = "Fake Player", category = ModuleCategory.MISC, desc = "Spawns a fake player for testing")
public class FakePlayerModule extends ModuleBase {
    private static final int id_4800 = 100;
    private final BooleanSetting copyInventory = new BooleanSetting(this, "Copy Inventory").defaultValue(false);
    private final BooleanSetting recordValue = new BooleanSetting(this, "Record").defaultValue(false);
    private final BooleanSetting play = new BooleanSetting(this, "Play").defaultValue(false);
    private final BooleanSetting autoTotem = new BooleanSetting(this, "Auto Totem").defaultValue(false);
    private final SliderSetting totems = new SliderSetting(this, "Totems", this::id_4804)
        .min(0.0F)
        .max(64.0F)
        .step(1.0F)
        .defaultValue(8.0F);
    public static OtherClientPlayerEntity fakePlayer;
    private final List list = new ArrayList();
    private int id_4807;
    private int id_4808;
    private int id_4809;
    private int id_4810;
    private final EventListener<AttackEntityEvent> attackEntityListener = this::onAttackEntity;
    private final EventListener<TickEvent> tickListener = this::onTick;
    private static final int id_4812 = 272153087;
    private static final int id_4197 = 217885394;

    @Override
    public void onEnable() {
        if (mc != null && mc.world != null && mc.player != null) {
            GameProfile gameProfile = new GameProfile(UUID.randomUUID(), mc.player.getGameProfile().getName());
            gameProfile.getProperties().putAll(mc.player.getGameProfile().getProperties());
            fakePlayer = new OtherClientPlayerEntity(mc.world, gameProfile);
            fakePlayer.copyFrom(mc.player);
            fakePlayer.setHealth(mc.player.getHealth());
            fakePlayer.setAbsorptionAmount(mc.player.getAbsorptionAmount());
            fakePlayer.hurtTime = 0;
            fakePlayer.maxHurtTime = 10;
            fakePlayer.setCustomName(fakePlayer.getName());
            fakePlayer.setCustomNameVisible(true);
            if (this.copyInventory.isEnabled()) {
                fakePlayer.setStackInHand(Hand.MAIN_HAND, mc.player.getMainHandStack().copy());
                fakePlayer.setStackInHand(Hand.OFF_HAND, mc.player.getOffHandStack().copy());
                fakePlayer.getInventory().setStack(36, mc.player.getInventory().getStack(36).copy());
                fakePlayer.getInventory().setStack(37, mc.player.getInventory().getStack(37).copy());
                fakePlayer.getInventory().setStack(38, mc.player.getInventory().getStack(38).copy());
                fakePlayer.getInventory().setStack(39, mc.player.getInventory().getStack(39).copy());
            }

            mc.world.addEntity(fakePlayer);
            this.id_4809 = this.autoTotem.isEnabled() ? Math.round(this.totems.getValue()) : 0;
            this.id_4810 = 0;
            this.updateTotem();
        } else {
            this.disable();
        }
    }

    @Override
    public void onDisable() {
        if (fakePlayer != null) {
            fakePlayer.setRemoved(RemovalReason.KILLED);
            fakePlayer.onRemoved();
            fakePlayer = null;
        }

        this.list.clear();
        this.id_4808 = 0;
        this.id_4807 = 0;
        this.id_4809 = 0;
        this.id_4810 = 0;
    }

    private void onAttackEntity(AttackEntityEvent event) {
        float var2 = 0.0F;

        if (mc.player != null) {
            if (fakePlayer != null) {
                if (event.getTarget() == fakePlayer) {
                    var2 = this.id_4835(mc.player, false);
                    this.damage(var2, this.id_4837(mc.player));
                    mc.player.resetLastAttackedTicks();
                    return;
                }
            }
        }
    }

    private void onTick(TickEvent event) {
        if (LauncherSession.isTampered()) {
            throw null;
        }

        if (mc.player != null && mc.world != null && fakePlayer != null) {
            if (this.recordValue.isEnabled()) {
                this.list
                    .add(
                        new FakePlayerPosition(
                            mc.player.getX(),
                            mc.player.getY(),
                            mc.player.getZ(),
                            mc.player.getYaw(),
                            mc.player.getPitch()
                        )
                    );
            } else {
                if (this.play.isEnabled() && !this.list.isEmpty()) {
                    this.id_4807++;
                    if (this.id_4807 >= this.list.size()) {
                        this.id_4807 = 0;
                        return;
                    }

                    FakePlayerPosition list = (FakePlayerPosition)this.list.get(this.id_4807);
                    fakePlayer.setYaw(list.yaw());
                    fakePlayer.setPitch(list.pitch());
                    fakePlayer.setBodyYaw(list.yaw());
                    fakePlayer.setPosition(list.x(), list.y(), list.z());
                } else {
                    this.id_4807 = 0;
                }

                this.updateTotem();
                if (fakePlayer.isDead()) {
                    this.id_4808++;
                    if (this.id_4808 > 10) {
                        this.disable();
                    }
                } else {
                    this.id_4808 = 0;
                }
            }
        }
    }

    private boolean id_4804() {
        return !this.autoTotem.isEnabled();
    }

    private float id_4835(PlayerEntity player, boolean var2) {
        float attackCooldownProgress = 0.0F;
        float attributeValue = 0.0F;
        float var5 = 0.0F;

        attackCooldownProgress = player.getAttackCooldownProgress(0.5F);
        attributeValue = Math.max(1.0F, (float)player.getAttributeValue(EntityAttributes.ATTACK_DAMAGE));
        var5 = attributeValue * (0.2F + attackCooldownProgress * attackCooldownProgress * 0.8F);
        if (var2) {
            if (attackCooldownProgress > 0.85F) {
                var5 *= 1.5F;
            }
        }

        return Math.max(0.1F, this.id_4849(var5));
    }

    private boolean id_4837(PlayerEntity player) {
        return player.fallDistance > 0.0F
            && !player.isOnGround()
            && !player.isClimbing()
            && !player.isTouchingWater()
            && !player.isSubmergedInWater()
            && !player.isInLava()
            && !player.hasStatusEffect(StatusEffects.BLINDNESS)
            && !player.hasVehicle()
            && !player.isSprinting()
            && !player.getAbilities().flying;
    }

    private void damage(float var1, boolean var2) {
        float absorptionAmount = 0.0F;
        float var4 = 0.0F;
        float var5 = 0.0F;

        if (fakePlayer != null) {
            fakePlayer.hurtTime = 10;
            fakePlayer.maxHurtTime = 10;
            fakePlayer.timeUntilRegen = 10;
            this.playHitSound(var2);
            this.id_4852();
            absorptionAmount = fakePlayer.getAbsorptionAmount();
            var4 = Math.min(absorptionAmount, var1);
            fakePlayer.setAbsorptionAmount(Math.max(0.0F, absorptionAmount - var4));
            var1 -= var4;
            var5 = fakePlayer.getHealth() - var1;
            if (var5 <= 0.0F) {
                if (this.autoTotem.isEnabled()) {
                    if (!(this.id_4809 <= 0)) {
                        this.popTotem();
                        return;
                    }
                }
            }

            fakePlayer.setHealth(Math.max(0.0F, var5));
            return;
        }
    }

    private float id_4849(float var1) {
        if (LauncherSession.isTampered()) {
            throw null;
        }

        if (fakePlayer == null) {
            return var1;
        }

        float armor = fakePlayer.getArmor();
        float attributeValue = (float)fakePlayer.getAttributeValue(EntityAttributes.ARMOR_TOUGHNESS);
        float var4 = 2.0F + attributeValue / 4.0F;
        float var5 = MathHelper.clamp(
            armor - var1 / var4,
            armor * 0.2F,
            20.0F
        );
        var1 *= 1.0F - var5 / 25.0F;
        StatusEffectInstance statusEffect = fakePlayer.getStatusEffect(StatusEffects.RESISTANCE);
        if (statusEffect != null) {
            var1 *= Math.max(0.0F, 1.0F - (statusEffect.getAmplifier() + 1) * 0.2F);
        }

        return var1;
    }

    private void popTotem() {
        if (fakePlayer != null) {
            if (mc.world != null) {
                if (!fakePlayer.getOffHandStack().isOf(Items.TOTEM_OF_UNDYING)) {
                    fakePlayer.setStackInHand(Hand.OFF_HAND, new ItemStack(Items.TOTEM_OF_UNDYING));
                }

                this.id_4809 = Math.max(0, this.id_4809 - 1);
                fakePlayer.setStackInHand(Hand.OFF_HAND, ItemStack.EMPTY);
                fakePlayer.clearStatusEffects();
                fakePlayer.setHealth(1.0F);
                fakePlayer.setAbsorptionAmount(8.0F);
                fakePlayer.handleStatus((byte)35);
                mc.world
                    .playSound(
                        mc.player,
                        fakePlayer.getX(),
                        fakePlayer.getY(),
                        fakePlayer.getZ(),
                        SoundEvents.ITEM_TOTEM_USE,
                        SoundCategory.PLAYERS,
                        1.0F,
                        1.0F
                    );
                fakePlayer.addStatusEffect(new StatusEffectInstance(StatusEffects.REGENERATION, 900, 1));
                fakePlayer.addStatusEffect(new StatusEffectInstance(StatusEffects.ABSORPTION, 100, 1));
                fakePlayer.addStatusEffect(new StatusEffectInstance(StatusEffects.FIRE_RESISTANCE, 800, 0));
                this.id_4808 = 0;
                this.id_4810 = 1;
                return;
            }
        }
    }

    private void updateTotem() {
        if (LauncherSession.isTampered()) {
            throw null;
        }

        if (fakePlayer != null && this.autoTotem.isEnabled() && !fakePlayer.getOffHandStack().isOf(Items.TOTEM_OF_UNDYING) && this.id_4809 > 0) {
            if (this.id_4810 > 0) {
                this.id_4810--;
            } else {
                fakePlayer.setStackInHand(Hand.OFF_HAND, new ItemStack(Items.TOTEM_OF_UNDYING));
            }
        }
    }

    private void id_4852() {
        if (fakePlayer != null && mc.player != null) {
            Vec3d rotationVec = fakePlayer.getPos().subtract(mc.player.getPos());
            if (rotationVec.lengthSquared() < 1.0E-4) {
                rotationVec = mc.player.getRotationVec(1.0F);
            }

            Vec3d position = new Vec3d(rotationVec.x, 0.0, rotationVec.z);
            if (!(position.lengthSquared() < 1.0E-4)) {
                Vec3d position2 = position.normalize().multiply(0.34);
                fakePlayer.setVelocity(position2.x, 0.18, position2.z);
                fakePlayer.velocityModified = true;
            }
        }
    }

    private void playHitSound(boolean var1) {
        if (LauncherSession.isTampered()) {
            throw null;
        }

        if (mc.world != null && mc.player != null && fakePlayer != null) {
            mc.world
                .playSound(
                    mc.player,
                    fakePlayer.getX(),
                    fakePlayer.getY(),
                    fakePlayer.getZ(),
                    var1 ? SoundEvents.ENTITY_PLAYER_ATTACK_CRIT : SoundEvents.ENTITY_PLAYER_HURT,
                    SoundCategory.PLAYERS,
                    var1 ? 1.0F : 0.75F,
                    var1 ? 1.0F : 1.12F
                );
            if (var1) {
                mc.player.addCritParticles(fakePlayer);
            }
        }
    }
}
