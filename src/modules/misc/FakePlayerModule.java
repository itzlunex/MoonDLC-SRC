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

@ModuleInfo(name = "Fake Player", category = ModuleCategory.id_2775, desc = "Spawns a fake player for testing")
public class FakePlayerModule extends ModuleBase {
    private static final int id_4800 = 100;
    private final Cls_214 id_4801 = new Cls_214(this, "Copy Inventory").id_0305(false);
    private final Cls_214 id_1455 = new Cls_214(this, "Record").id_0305(false);
    private final Cls_214 id_4802 = new Cls_214(this, "Play").id_0305(false);
    private final Cls_214 id_4803 = new Cls_214(this, "Auto Totem").id_0305(false);
    private final Cls_366 id_1594 = new Cls_366(this, "Totems", this::id_4804)
        .id_0154(0.0F)
        .id_0155(64.0F)
        .id_0156(1.0F)
        .id_0157(8.0F);
    public static OtherClientPlayerEntity id_4805;
    private final List id_4806 = new ArrayList();
    private int id_4807;
    private int id_4808;
    private int id_4809;
    private int id_4810;
    private final Cls_255<Cls_048> id_1095 = this::id_4427;
    private final Cls_255<Cls_024> Cls_548 = this::id_4811;
    private static final int id_4812 = 272153087;
    private static final int id_4197 = 217885394;

    @Override
    public void nt() {
        if (mc != null && mc.world != null && mc.player != null) {
            GameProfile var1 = new GameProfile(UUID.randomUUID(), mc.player.getGameProfile().getName());
            var1.getProperties().putAll(mc.player.getGameProfile().getProperties());
            id_4805 = new OtherClientPlayerEntity(mc.world, var1);
            id_4805.copyFrom(mc.player);
            id_4805.setHealth(mc.player.getHealth());
            id_4805.setAbsorptionAmount(mc.player.getAbsorptionAmount());
            id_4805.hurtTime = 0;
            id_4805.maxHurtTime = 10;
            id_4805.setCustomName(id_4805.getName());
            id_4805.setCustomNameVisible(true);
            if (this.id_4801.id_0179()) {
                id_4805.setStackInHand(Hand.MAIN_HAND, mc.player.getMainHandStack().copy());
                id_4805.setStackInHand(Hand.OFF_HAND, mc.player.getOffHandStack().copy());
                id_4805.getInventory().setStack(36, mc.player.getInventory().getStack(36).copy());
                id_4805.getInventory().setStack(37, mc.player.getInventory().getStack(37).copy());
                id_4805.getInventory().setStack(38, mc.player.getInventory().getStack(38).copy());
                id_4805.getInventory().setStack(39, mc.player.getInventory().getStack(Integer.reverse(1805172167) ^ -474146319).copy());
            }

            mc.world.addEntity(id_4805);
            this.id_4809 = this.id_4803.id_0179() ? Math.round(this.id_1594.id_0175()) : 0;
            this.id_4810 = 0;
            this.id_4831();
        } else {
            this.id_2790();
        }
    }

    @Override
    public void nc() {
        if (id_4805 != null) {
            id_4805.setRemoved(RemovalReason.KILLED);
            id_4805.onRemoved();
            id_4805 = null;
        }

        this.id_4806.clear();
        this.id_4808 = 0;
        this.id_4807 = 0;
        this.id_4809 = 0;
        this.id_4810 = 0;
    }

    private void id_4427(Cls_048 var1) {
        float var2 = 0.0F;

        if (mc.player != null) {
            if (id_4805 != null) {
                if (var1.id_0453() == id_4805) {
                    var2 = this.id_4835(mc.player, false);
                    this.id_4836(var2, this.id_4837(mc.player));
                    mc.player.resetLastAttackedTicks();
                    return;
                }
            }
        }
    }

    private void id_4811(Cls_024 var1) {
        if (Cls_834.id_0025()) {
            throw null;
        }

        if (mc.player != null && mc.world != null && id_4805 != null) {
            if (this.id_1455.id_0179()) {
                this.id_4806
                    .add(
                        new id_0301(
                            mc.player.getX(),
                            mc.player.getY(),
                            mc.player.getZ(),
                            mc.player.getYaw(),
                            mc.player.getPitch()
                        )
                    );
            } else {
                if (this.id_4802.id_0179() && !this.id_4806.isEmpty()) {
                    this.id_4807++;
                    if (this.id_4807 >= this.id_4806.size()) {
                        this.id_4807 = 0;
                        return;
                    }

                    id_0301 var2 = (id_0301)this.id_4806.get(this.id_4807);
                    id_4805.setYaw(var2.yaw());
                    id_4805.setPitch(var2.pitch());
                    id_4805.setBodyYaw(var2.yaw());
                    id_4805.setPosition(var2.x(), var2.y(), var2.z());
                } else {
                    this.id_4807 = 0;
                }

                this.id_4831();
                if (id_4805.isDead()) {
                    this.id_4808++;
                    if (this.id_4808 > (10)) {
                        this.id_2790();
                    }
                } else {
                    this.id_4808 = 0;
                }
            }
        }
    }

    private boolean id_4804() {
        return !this.id_4803.id_0179();
    }

    private float id_4835(PlayerEntity var1, boolean var2) {
        float var3 = 0.0F;
        float var4 = 0.0F;
        float var5 = 0.0F;

        var3 = var1.getAttackCooldownProgress(0.5F);
        var4 = Math.max(1.0F, (float)var1.getAttributeValue(EntityAttributes.ATTACK_DAMAGE));
        var5 = var4 * (0.2F + var3 * var3 * 0.8F);
        if (var2) {
            if (var3 > 0.85F) {
                var5 *= 1.5F;
            }
        }

        return Math.max(0.1F, this.id_4849(var5));
    }

    private boolean id_4837(PlayerEntity var1) {
        return var1.fallDistance > 0.0F
            && !var1.isOnGround()
            && !var1.isClimbing()
            && !var1.isTouchingWater()
            && !var1.isSubmergedInWater()
            && !var1.isInLava()
            && !var1.hasStatusEffect(StatusEffects.BLINDNESS)
            && !var1.hasVehicle()
            && !var1.isSprinting()
            && !var1.getAbilities().flying;
    }

    private void id_4836(float var1, boolean var2) {
        float var3 = 0.0F;
        float var4 = 0.0F;
        float var5 = 0.0F;

        if (id_4805 != null) {
            id_4805.hurtTime = 10;
            id_4805.maxHurtTime = Integer.reverse(-669583873) ^ -5281775;
            id_4805.timeUntilRegen = 10;
            this.id_4845((boolean)var2);
            this.id_4852();
            var3 = id_4805.getAbsorptionAmount();
            var4 = Math.min(var3, var1);
            id_4805.setAbsorptionAmount(Math.max(0.0F, var3 - var4));
            var1 -= var4;
            var5 = id_4805.getHealth() - var1;
            if (var5 <= 0.0F) {
                if (this.id_4803.id_0179()) {
                    if (!(this.id_4809 <= 0)) {
                        this.id_4848();
                        return;
                    }
                }
            }

            id_4805.setHealth(Math.max(0.0F, var5));
            return;
        }
    }

    private float id_4849(float var1) {
        if (Cls_834.id_0025()) {
            throw null;
        }

        if (id_4805 == null) {
            return var1;
        }

        float var2 = id_4805.getArmor();
        float var3 = (float)id_4805.getAttributeValue(EntityAttributes.ARMOR_TOUGHNESS);
        float var4 = 2.0F + var3 / 4.0F;
        float var5 = MathHelper.clamp(
            var2 - var1 / var4,
            var2 * 0.2F,
            20.0F
        );
        var1 *= 1.0F - var5 / 25.0F;
        StatusEffectInstance var6 = id_4805.getStatusEffect(StatusEffects.RESISTANCE);
        if (var6 != null) {
            var1 *= Math.max(0.0F, 1.0F - (var6.getAmplifier() + 1) * 0.2F);
        }

        return var1;
    }

    private void id_4848() {
        if (id_4805 != null) {
            if (mc.world != null) {
                if (!id_4805.getOffHandStack().isOf(Items.TOTEM_OF_UNDYING)) {
                    id_4805.setStackInHand(Hand.OFF_HAND, new ItemStack(Items.TOTEM_OF_UNDYING));
                }

                this.id_4809 = Math.max(0, this.id_4809 - 1);
                id_4805.setStackInHand(Hand.OFF_HAND, ItemStack.EMPTY);
                id_4805.clearStatusEffects();
                id_4805.setHealth(1.0F);
                id_4805.setAbsorptionAmount(8.0F);
                id_4805.handleStatus((byte)(35));
                mc.world
                    .playSound(
                        mc.player,
                        id_4805.getX(),
                        id_4805.getY(),
                        id_4805.getZ(),
                        SoundEvents.ITEM_TOTEM_USE,
                        SoundCategory.PLAYERS,
                        1.0F,
                        1.0F
                    );
                id_4805.addStatusEffect(new StatusEffectInstance(StatusEffects.REGENERATION, 900, 1));
                id_4805.addStatusEffect(new StatusEffectInstance(StatusEffects.ABSORPTION, 100, 1));
                id_4805.addStatusEffect(new StatusEffectInstance(StatusEffects.FIRE_RESISTANCE, 800, 0));
                this.id_4808 = 0;
                this.id_4810 = 1;
                return;
            }
        }
    }

    private void id_4831() {
        if (Cls_834.id_0025()) {
            throw null;
        }

        if (id_4805 != null && this.id_4803.id_0179() && !id_4805.getOffHandStack().isOf(Items.TOTEM_OF_UNDYING) && this.id_4809 > 0) {
            if (this.id_4810 > 0) {
                this.id_4810--;
            } else {
                id_4805.setStackInHand(Hand.OFF_HAND, new ItemStack(Items.TOTEM_OF_UNDYING));
            }
        }
    }

    private void id_4852() {
        if (id_4805 != null && mc.player != null) {
            Vec3d var1 = id_4805.getPos().subtract(mc.player.getPos());
            if (var1.lengthSquared() < 1.0E-4) {
                var1 = mc.player.getRotationVec(1.0F);
            }

            Vec3d var2 = new Vec3d(var1.x, 0.0, var1.z);
            if (!(var2.lengthSquared() < 1.0E-4)) {
                Vec3d var3 = var2.normalize().multiply(0.34);
                id_4805.setVelocity(var3.x, 0.18, var3.z);
                id_4805.velocityModified = true;
            }
        }
    }

    private void id_4845(boolean var1) {
        if (Cls_834.id_0025()) {
            throw null;
        }

        if (mc.world != null && mc.player != null && id_4805 != null) {
            mc.world
                .playSound(
                    mc.player,
                    id_4805.getX(),
                    id_4805.getY(),
                    id_4805.getZ(),
                    var1 ? SoundEvents.ENTITY_PLAYER_ATTACK_CRIT : SoundEvents.ENTITY_PLAYER_HURT,
                    SoundCategory.PLAYERS,
                    var1 ? 1.0F : 0.75F,
                    var1 ? 1.0F : 1.12F
                );
            if (var1) {
                mc.player.addCritParticles(id_4805);
            }
        }
    }
}
