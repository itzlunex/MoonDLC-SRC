package us.m0vy.moondlc.m0vyguard;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.function.ToDoubleFunction;
import java.util.stream.StreamSupport;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.passive.AnimalEntity;
import net.minecraft.entity.decoration.ArmorStandEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.network.ClientPlayerEntity;

public class AuraTargetFinder implements ClientAccess {
    private LivingEntity entity;
    private Integer id = null;
    private static final int id_7333 = -383101889;
    private static final int id_1977 = 2130922863;

    public LivingEntity computeEntity(TargetFilterConfig targetFilterConfig) {
        if (mc.player != null && mc.world != null) {
            double var2 = mc.player.getVelocity().length() * 2.0;
            double var4 = targetFilterConfig.searchRange + Math.min(3.0, var2);
            if (targetFilterConfig.focusTarget && this.id != null) {
                if (mc.world.getEntityById((int)this.id) instanceof LivingEntity entity
                    && entity.isAlive()
                    && this.isValidTarget(entity, targetFilterConfig)
                    && this.getDistanceTo(entity) <= var4
                    && this.isInFov(entity, targetFilterConfig.maxFov)
                    && (targetFilterConfig.ignoreWalls || mc.player.canSee(entity))) {
                    this.entity = entity;
                    return this.entity;
                }

                this.id = null;
            }

            ArrayList<LivingEntity> entities = new ArrayList<>(
                StreamSupport.<Entity>stream(mc.world.getEntities().spliterator(), false)
                    .filter(LivingEntity.class::isInstance)
                    .map(LivingEntity.class::cast)
                    .filter(e -> this.isValidTarget(targetFilterConfig, e))
                    .filter(e -> this.id_9568(targetFilterConfig.searchRange, e))
                    .filter(e -> this.isInFov(targetFilterConfig, e))
                    .filter(e -> canSee(targetFilterConfig, e))
                    .toList()
            );
            if (entities.isEmpty()) {
                this.reset();
                return null;
            }

            entities.sort(this.computeComparator(targetFilterConfig.sortMode));
            this.entity = (LivingEntity)entities.getFirst();
            if (targetFilterConfig.focusTarget) {
                this.id = this.entity.getId();
            }

            return this.entity;
        } else {
            this.reset();
            return null;
        }
    }

    public void reset() {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        this.entity = null;
        this.id = null;
    }

    public boolean isValidTarget(LivingEntity entity, TargetFilterConfig targetFilterConfig) {
        if (entity == mc.player) {
            return false;
        }

        if (!entity.isAlive() || entity.getHealth() <= 0.0F) {
            return false;
        }

        if (entity.isRemoved()) {
            return false;
        }

        if (entity == mc.player.getControllingVehicle()) {
            return false;
        }

        if (entity instanceof PlayerEntity entity2) {
            if (entity2.isSpectator()) {
                return false;
            }

            if (AntiBotModule.isBot(entity2)) {
                return false;
            }

            if (FriendStorage.getInstance().contains(entity2.getName().getString())) {
                return false;
            }

            if (!targetFilterConfig.targetPlayers) {
                return false;
            }

            if (!targetFilterConfig.targetInvisibles && entity2.isInvisible()) {
                return false;
            }

            if (!targetFilterConfig.targetNaked && this.id_9574(entity2)) {
                return false;
            }
        } else if (entity instanceof AnimalEntity) {
            if (!targetFilterConfig.targetAnimals) {
                return false;
            }
        } else {
            if (!(entity instanceof MobEntity)) {
                if (entity instanceof ArmorStandEntity) {
                    return false;
                }

                return false;
            }

            if (!targetFilterConfig.targetMobs) {
                return false;
            }
        }

        return true;
    }

    private static double getArmor(LivingEntity entity) {
        return entity.getArmor();
    }

    private boolean isValidTarget(TargetFilterConfig targetFilterConfig, LivingEntity e) {
        return this.isValidTarget(e, targetFilterConfig);
    }

    private static boolean canSee(TargetFilterConfig targetFilterConfig, LivingEntity entity) {
        return targetFilterConfig.ignoreWalls || mc.player.canSee(entity);
    }

    private boolean isInFov(TargetFilterConfig targetFilterConfig, LivingEntity e) {
        return this.isInFov(e, targetFilterConfig.maxFov);
    }

    private boolean id_9568(double searchRange, LivingEntity e) {
        if (LauncherSession.isTampered()) {
            throw null;
        } else {
            return this.getDistanceTo(e) <= searchRange;
        }
    }

    private Comparator computeComparator(String sortMode) {
        return switch (sortMode) {
            case "Health" -> Comparator.comparingDouble(AuraTargetFinder::id_9577).thenComparingDouble(AuraTargetFinder::getSquaredDistance);
            case "FOV" -> Comparator.comparingDouble(this::getAngleTo).thenComparingDouble(AuraTargetFinder::squaredDistanceTo);
            case "Armor" -> Comparator.comparingDouble(AuraTargetFinder::getArmor).thenComparingDouble(AuraTargetFinder::id_6990);
            default -> Comparator.comparingDouble(AuraTargetFinder::id_1922);
        };
    }

    private static double id_9577(LivingEntity entity) {
        return entity.getHealth() + entity.getAbsorptionAmount();
    }

    private static double squaredDistanceTo(LivingEntity entity) {
        return mc.player.squaredDistanceTo(entity);
    }

    private static double getSquaredDistance(LivingEntity entity) {
        return mc.player.squaredDistanceTo(entity);
    }

    private static double id_6990(LivingEntity entity) {
        if (LauncherSession.isTampered()) {
            throw null;
        } else {
            return entity.getHealth() + entity.getAbsorptionAmount();
        }
    }

    private double getAngleTo(LivingEntity entity) {
        double value = 0.0;

        if (!LauncherSession.isTampered()) {
            Vec3d eyePos = mc.player.getEyePos();
            Vec3d rotationVec = mc.player.getRotationVec(1.0F);
            Vec3d vec = AimPointUtil.computePosition(entity).subtract(eyePos).normalize();
            value = rotationVec.dotProduct(vec);
            return Math.acos(MathHelper.clamp(value, -1.0, 1.0))
                * 57.29577951308232;
        } else {
            throw null;
        }
    }

    private double getDistanceTo(LivingEntity entity) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        Vec3d eyePos = mc.player.getEyePos();
        Box boundingBox = entity.getBoundingBox();
        Vec3d position = new Vec3d(
            MathHelper.clamp(eyePos.x, boundingBox.minX, boundingBox.maxX),
            MathHelper.clamp(eyePos.y, boundingBox.minY, boundingBox.maxY),
            MathHelper.clamp(eyePos.z, boundingBox.minZ, boundingBox.maxZ)
        );
        return position.subtract(eyePos).length();
    }

    private static double id_1922(LivingEntity entity) {
        return mc.player.squaredDistanceTo(entity);
    }

    private boolean id_9574(PlayerEntity entity2) {
        for (EquipmentSlot equipmentSlot : new EquipmentSlot[]{EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET}) {
            if (!entity2.getEquippedStack(equipmentSlot).isEmpty()) {
                return false;
            }
        }

        return true;
    }

    private boolean isInFov(LivingEntity entity, double maxFov) {
        return maxFov >= 360.0
            ? true
            : this.getAngleTo(entity) <= Math.max(0.0, maxFov) * 0.5;
    }

    public LivingEntity getEntity() {
        return this.entity;
    }
}
