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
            GameProfile var1 = new GameProfile(id_4814(), id_4815(mc.player.getGameProfile()));
            id_4816(var1.getProperties(), mc.player.getGameProfile().getProperties());
            id_4805 = new OtherClientPlayerEntity(mc.world, var1);
            id_4805.copyFrom(mc.player);
            id_4817(id_4805, mc.player.getHealth());
            id_4805.setAbsorptionAmount(mc.player.getAbsorptionAmount());
            id_4805.hurtTime = 0;
            id_4805.maxHurtTime = 10;
            id_4805.setCustomName(id_4818(id_4805));
            id_4805.setCustomNameVisible(true);
            if (id_4819(this.id_4801)) {
                id_4820(id_4805, Hand.MAIN_HAND, id_4821(mc.player.getMainHandStack()));
                id_4822(id_4805, Hand.OFF_HAND, mc.player.getOffHandStack().copy());
                id_4805.getInventory().setStack(36, id_2897(id_4823(id_4824(mc.player), 36)));
                id_2674(id_4805).setStack(37, id_4825(mc.player.getInventory(), 37).copy());
                id_4826(id_4805.getInventory(), 38, id_4827(mc.player.getInventory(), 38).copy());
                id_2983(id_4828(id_4805), 39, id_4829(mc.player.getInventory().getStack(id_4830(1805172167) ^ -474146319)));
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

    private static boolean id_4816(PropertyMap var0, Multimap var1) {
        return var0.putAll(var1);
    }

    private static String[] rp8i9yl76gi(String var0) {
        return var0.split("\b\u001a", -1);
    }

    private static int id_4830(int var0) {
        return Integer.reverse(var0);
    }

    private static ItemStack id_4832(OtherClientPlayerEntity var0) {
        return var0.getOffHandStack();
    }

    private static boolean id_4834(PlayerEntity var0) {
        return var0.isClimbing();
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

    private static StatusEffectInstance id_4800(OtherClientPlayerEntity var0, RegistryEntry var1) {
        return var0.getStatusEffect(var1);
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

        return Math.max(0.1F, id_4840(this, var5));
    }

    private boolean id_4837(PlayerEntity var1) {
        return var1.fallDistance > 0.0F
            && !id_4841(var1)
            && !id_4834(var1)
            && !var1.isTouchingWater()
            && !id_4842(var1)
            && !var1.isInLava()
            && !id_2912(var1, StatusEffects.BLINDNESS)
            && !var1.hasVehicle()
            && !id_4843(var1)
            && !var1.getAbilities().flying;
    }

    private void id_4836(float var1, boolean var2) {
        float var3 = 0.0F;
        float var4 = 0.0F;
        float var5 = 0.0F;

        if (id_4805 != null) {
            id_4805.hurtTime = 10;
            id_4805.maxHurtTime = id_4844(-669583873) ^ -5281775;
            id_4805.timeUntilRegen = 10;
            this.id_4845((boolean)var2);
            id_4846(this);
            var3 = id_4805.getAbsorptionAmount();
            var4 = Math.min(var3, var1);
            id_4805.setAbsorptionAmount(Math.max(0.0F, var3 - var4));
            var1 -= var4;
            var5 = id_4847(id_4805) - var1;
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
        StatusEffectInstance var6 = id_4800(id_4805, StatusEffects.RESISTANCE);
        if (var6 != null) {
            var1 *= Math.max(0.0F, 1.0F - (var6.getAmplifier() + 1) * 0.2F);
        }

        return var1;
    }

    private void id_4848() {
        if (id_4805 != null) {
            if (mc.world != null) {
                if (!id_4850(id_4832(id_4805), Items.TOTEM_OF_UNDYING)) {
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

    private static UUID id_4814() {
        return UUID.randomUUID();
    }

    private static boolean id_4819(Cls_214 var0) {
        return var0.id_0179();
    }

    private static PlayerInventory id_4824(ClientPlayerEntity var0) {
        return var0.getInventory();
    }

    private static String id_4815(GameProfile var0) {
        return var0.getName();
    }

    private static ItemStack id_2897(ItemStack var0) {
        return var0.copy();
    }

    private static ItemStack id_4821(ItemStack var0) {
        return var0.copy();
    }

    private static ItemStack id_4825(PlayerInventory var0, int var1) {
        return var0.getStack(var1);
    }

    private static ItemStack id_4827(PlayerInventory var0, int var1) {
        return var0.getStack(var1);
    }

    private static void id_4826(PlayerInventory var0, int var1, ItemStack var2) {
        var0.setStack(var1, var2);
    }

    private static PlayerInventory id_4828(OtherClientPlayerEntity var0) {
        return var0.getInventory();
    }

    private static boolean id_4842(PlayerEntity var0) {
        return var0.isSubmergedInWater();
    }

    private static void id_4822(OtherClientPlayerEntity var0, Hand var1, ItemStack var2) {
        var0.setStackInHand(var1, var2);
    }

    private static ItemStack id_4823(PlayerInventory var0, int var1) {
        return var0.getStack(var1);
    }

    private static float id_4847(OtherClientPlayerEntity var0) {
        return var0.getHealth();
    }

    private static String id_4851(String var0, int var1, int var2, int var3) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft(var1 ^ var3 ^ -939621959 ^ var2 ^ var5 * -1603986555 ^ id_4812, 16) ^ id_4197);
        }

        return new String(var4);
    }

    private static boolean id_4843(PlayerEntity var0) {
        return var0.isSprinting();
    }

    private static boolean id_4850(ItemStack var0, Item var1) {
        return var0.isOf(var1);
    }

    private static Text id_4818(OtherClientPlayerEntity var0) {
        return var0.getName();
    }

    private static String[] id_4839(String var0) {
        return var0.split("\u0002\u0019", -1);
    }

    private static PlayerInventory id_2674(OtherClientPlayerEntity var0) {
        return var0.getInventory();
    }

    private static float id_4840(FakePlayerModule var0, float var1) {
        return var0.id_4849(var1);
    }

    private static ItemStack id_4829(ItemStack var0) {
        return var0.copy();
    }

    private static boolean id_2912(PlayerEntity var0, RegistryEntry var1) {
        return var0.hasStatusEffect(var1);
    }

    private static int id_4844(int var0) {
        return Integer.reverse(var0);
    }

    private static void id_4846(FakePlayerModule var0) {
        var0.id_4852();
    }

    private static void id_2983(PlayerInventory var0, int var1, ItemStack var2) {
        var0.setStack(var1, var2);
    }

    private static boolean id_4841(PlayerEntity var0) {
        return var0.isOnGround();
    }

    private static void id_4817(OtherClientPlayerEntity var0, float var1) {
        var0.setHealth(var1);
    }

    private static void id_4820(OtherClientPlayerEntity var0, Hand var1, ItemStack var2) {
        var0.setStackInHand(var1, var2);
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
