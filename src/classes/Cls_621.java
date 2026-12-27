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

public class Cls_621 implements Cls_412 {
    private LivingEntity id_9558;
    private Integer id_9559 = null;
    private static final int id_7333 = -383101889;
    private static final int id_1977 = 2130922863;

    public LivingEntity id_7741(Cls_720 var1) {
        if (mc.player != null && mc.world != null) {
            double var2 = mc.player.getVelocity().length() * 2.0;
            double var4 = var1.id_4590 + Math.min(3.0, var2);
            if (var1.id_9563 && this.id_9559 != null) {
                if (mc.world.getEntityById((int)this.id_9559) instanceof LivingEntity var7
                    && var7.isAlive()
                    && this.id_7746(var7, var1)
                    && this.id_6158(var7) <= var4
                    && this.id_3984(var7, var1.id_9565)
                    && (var1.id_9566 || mc.player.canSee(var7))) {
                    this.id_9558 = var7;
                    return this.id_9558;
                }

                this.id_9559 = null;
            }

            ArrayList<LivingEntity> var10 = new ArrayList<>(
                StreamSupport.<Entity>stream(mc.world.getEntities().spliterator(), false)
                    .filter(LivingEntity.class::isInstance)
                    .map(LivingEntity.class::cast)
                    .filter(e -> this.id_9567(var1, e))
                    .filter(e -> this.id_9568(var1.id_4590, e))
                    .filter(e -> this.id_7945(var1, e))
                    .filter(e -> id_7450(var1, e))
                    .toList()
            );
            if (var10.isEmpty()) {
                this.id_7698();
                return null;
            }

            var10.sort(this.id_9569(var1.Cls_639));
            this.id_9558 = (LivingEntity)var10.getFirst();
            if (var1.id_9563) {
                this.id_9559 = this.id_9558.getId();
            }

            return this.id_9558;
        } else {
            this.id_7698();
            return null;
        }
    }

    public void id_7698() {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        this.id_9558 = null;
        this.id_9559 = null;
    }

    public boolean id_7746(LivingEntity var1, Cls_720 var2) {
        if (var1 == mc.player) {
            return false;
        }

        if (!var1.isAlive() || var1.getHealth() <= 0.0F) {
            return false;
        }

        if (var1.isRemoved()) {
            return false;
        }

        if (var1 == mc.player.getControllingVehicle()) {
            return false;
        }

        if (var1 instanceof PlayerEntity var3) {
            if (var3.isSpectator()) {
                return false;
            }

            if (AntiBotModule.id_3137(var3)) {
                return false;
            }

            if (Cls_277.id_0149().id_0150(var3.getName().getString())) {
                return false;
            }

            if (!var2.id_9573) {
                return false;
            }

            if (!var2.id_3160 && var3.isInvisible()) {
                return false;
            }

            if (!var2.id_5749 && this.id_9574(var3)) {
                return false;
            }
        } else if (var1 instanceof AnimalEntity) {
            if (!var2.id_4967) {
                return false;
            }
        } else {
            if (!(var1 instanceof MobEntity)) {
                if (var1 instanceof ArmorStandEntity) {
                    return false;
                }

                return false;
            }

            if (!var2.Cls_620) {
                return false;
            }
        }

        return true;
    }

    private static double id_4727(LivingEntity var0) {
        return var0.getArmor();
    }

    private boolean id_9567(Cls_720 var1, LivingEntity var2) {
        return this.id_7746(var2, var1);
    }

    private static boolean id_7450(Cls_720 var0, LivingEntity var1) {
        return var0.id_9566 || mc.player.canSee(var1);
    }

    private boolean id_7945(Cls_720 var1, LivingEntity var2) {
        return this.id_3984(var2, var1.id_9565);
    }

    private boolean id_9568(double var1, LivingEntity var3) {
        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return this.id_6158(var3) <= var1;
        }
    }

    private Comparator id_9569(String var1) {
        return switch (var1) {
            case "Health" -> Comparator.comparingDouble(Cls_621::id_9577).thenComparingDouble(Cls_621::id_3541);
            case "FOV" -> Comparator.comparingDouble(this::id_9578).thenComparingDouble(Cls_621::id_9579);
            case "Armor" -> Comparator.comparingDouble(Cls_621::id_4727).thenComparingDouble(Cls_621::id_6990);
            default -> Comparator.comparingDouble(Cls_621::id_1922);
        };
    }

    private static double id_9577(LivingEntity var0) {
        return var0.getHealth() + var0.getAbsorptionAmount();
    }

    private static double id_9579(LivingEntity var0) {
        return mc.player.squaredDistanceTo(var0);
    }

    private static double id_3541(LivingEntity var0) {
        return mc.player.squaredDistanceTo(var0);
    }

    private static double id_6990(LivingEntity var0) {
        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return var0.getHealth() + var0.getAbsorptionAmount();
        }
    }

    private double id_9578(LivingEntity var1) {
        double var5 = 0.0;

        if (!Cls_834.id_0025()) {
            Vec3d var2 = mc.player.getEyePos();
            Vec3d var3 = mc.player.getRotationVec(1.0F);
            Vec3d var4 = Cls_449.id_7808(var1).subtract(var2).normalize();
            var5 = var3.dotProduct(var4);
            return Math.acos(MathHelper.clamp(var5, -1.0, 1.0))
                * 57.29577951308232;
        } else {
            throw null;
        }
    }

    private double id_6158(LivingEntity var1) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        Vec3d var2 = mc.player.getEyePos();
        Box var3 = var1.getBoundingBox();
        Vec3d var4 = new Vec3d(
            MathHelper.clamp(var2.x, var3.minX, var3.maxX),
            MathHelper.clamp(var2.y, var3.minY, var3.maxY),
            MathHelper.clamp(var2.z, var3.minZ, var3.maxZ)
        );
        return var4.subtract(var2).length();
    }

    private static double id_1922(LivingEntity var0) {
        return mc.player.squaredDistanceTo(var0);
    }

    private boolean id_9574(PlayerEntity var1) {
        for (EquipmentSlot var5 : new EquipmentSlot[]{EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET}) {
            if (!var1.getEquippedStack(var5).isEmpty()) {
                return false;
            }
        }

        return true;
    }

    private boolean id_3984(LivingEntity var1, double var2) {
        return var2 >= 360.0
            ? true
            : this.id_9578(var1) <= Math.max(0.0, var2) * 0.5;
    }

    public LivingEntity id_9588() {
        return this.id_9558;
    }
}
