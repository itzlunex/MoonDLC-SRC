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
            double var2 = id_9562(mc.player).length() * 2.0;
            double var4 = var1.id_4590 + Math.min(3.0, var2);
            if (var1.id_9563 && this.id_9559 != null) {
                if (mc.world.getEntityById(id_6501(this.id_9559)) instanceof LivingEntity var7
                    && var7.isAlive()
                    && id_9564(this, var7, var1)
                    && id_2206(this, var7) <= var4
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
            id_9570(this);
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

        if (!id_9571(var1) || var1.getHealth() <= 0.0F) {
            return false;
        }

        if (var1.isRemoved()) {
            return false;
        }

        if (var1 == mc.player.getControllingVehicle()) {
            return false;
        }

        if (var1 instanceof PlayerEntity var3) {
            if (id_1424(var3)) {
                return false;
            }

            if (id_9572(var3)) {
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

    private static String id_7416(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ -1771572838) + var5 ^ id_7333, 11) ^ var2 + id_1977);
        }

        return new String(var4);
    }

    private static double id_4727(LivingEntity var0) {
        return var0.getArmor();
    }

    private static boolean id_1424(PlayerEntity var0) {
        return var0.isSpectator();
    }

    private static Comparator<LivingEntity> id_9157(ToDoubleFunction<LivingEntity> var0) {
        return Comparator.comparingDouble(var0);
    }

    private static int id_6501(Integer var0) {
        return var0;
    }

    private static String[] l1ncq5i8h8l58h(String var0) {
        return var0.split("\u0002\u0010", -1);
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
            default -> id_9157(Cls_621::id_1922);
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

        if (!id_9580()) {
            Vec3d var2 = mc.player.getEyePos();
            Vec3d var3 = mc.player.getRotationVec(1.0F);
            Vec3d var4 = id_9581(Cls_449.id_7808(var1), var2).normalize();
            var5 = var3.dotProduct(var4);
            return Math.acos(MathHelper.clamp(var5, -1.0, 1.0))
                * 57.29577951308232;
        } else {
            throw null;
        }
    }

    private double id_6158(LivingEntity var1) {
        if (!Cls_834.id_0021()) {
            id_9583();
        }

        Vec3d var2 = mc.player.getEyePos();
        Box var3 = id_7473(var1);
        Vec3d var4 = new Vec3d(
            MathHelper.clamp(var2.x, var3.minX, var3.maxX),
            id_9584(var2.y, var3.minY, var3.maxY),
            MathHelper.clamp(var2.z, var3.minZ, var3.maxZ)
        );
        return id_6680(var4.subtract(var2));
    }

    private static double id_1922(LivingEntity var0) {
        return mc.player.squaredDistanceTo(var0);
    }

    private boolean id_9574(PlayerEntity var1) {
        for (EquipmentSlot var5 : new EquipmentSlot[]{EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET}) {
            if (!Cls_375(id_9585(var1, var5))) {
                return false;
            }
        }

        return true;
    }

    private boolean id_3984(LivingEntity var1, double var2) {
        return var2 >= 360.0
            ? true
            : id_9586(this, var1) <= id_9587(0.0, var2) * 0.5;
    }

    private static boolean id_9580() {
        return Cls_834.id_0025();
    }

    private static void id_9570(Cls_621 var0) {
        var0.id_7698();
    }

    private static double id_9584(double var0, double var2, double var4) {
        return MathHelper.clamp(var0, var2, var4);
    }

    private static boolean id_9564(Cls_621 var0, LivingEntity var1, Cls_720 var2) {
        return var0.id_7746(var1, var2);
    }

    private static Vec3d id_9581(Vec3d var0, Vec3d var1) {
        return var0.subtract(var1);
    }

    private static Vec3d id_9562(ClientPlayerEntity var0) {
        return var0.getVelocity();
    }

    private static double id_6680(Vec3d var0) {
        return var0.length();
    }

    private static ItemStack id_9585(PlayerEntity var0, EquipmentSlot var1) {
        return var0.getEquippedStack(var1);
    }

    private static boolean Cls_375(ItemStack var0) {
        return var0.isEmpty();
    }

    private static boolean id_9572(PlayerEntity var0) {
        return AntiBotModule.id_3137(var0);
    }

    private static Box id_7473(LivingEntity var0) {
        return var0.getBoundingBox();
    }

    private static double id_9586(Cls_621 var0, LivingEntity var1) {
        return var0.id_9578(var1);
    }

    private static void id_9583() {
        Cls_834.id_0022();
    }

    private static double id_2206(Cls_621 var0, LivingEntity var1) {
        return var0.id_6158(var1);
    }

    private static boolean id_9571(LivingEntity var0) {
        return var0.isAlive();
    }

    private static double id_9587(double var0, double var2) {
        return Math.max(var0, var2);
    }

    public LivingEntity id_9588() {
        return this.id_9558;
    }
}
