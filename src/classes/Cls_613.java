package us.m0vy.moondlc.m0vyguard;

import java.util.Optional;
import java.util.function.Predicate;
import net.minecraft.entity.Entity;
import net.minecraft.entity.projectile.ProjectileUtil;
import net.minecraft.world.BlockView;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.block.BlockState;
import net.minecraft.world.RaycastContext;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;

public class Cls_613 implements Cls_595 {
    private static boolean id_9475(Predicate var0, Entity var1) {
        return var1.canHit() && var1.isAlive() && !var1.isSpectator() && var0.test(var1);
    }

    private static boolean id_9476(Entity var0) {
        return true;
    }

    private static BlockPos id_3043(BlockHitResult var0) {
        return var0.getBlockPos();
    }

    public static BlockHitResult id_9477(double var0, boolean var2, Vec3d var3, Vec3d var4, Entity var5) {
        Vec3d var6 = var3.add(var4.x * var0, var4.y * var0, var4.z * var0);
        return mc.world.raycast(new RaycastContext(var3, var6, ShapeType.OUTLINE, var2 ? FluidHandling.ANY : FluidHandling.NONE, var5));
    }

    private static Vec3d id_9478(BlockHitResult var0) {
        return var0.getPos();
    }

    public static BlockHitResult id_2413(Cls_356 var0, double var1, boolean var3, float var4) {
        return id_9477(var1, var3, mc.player.getCameraPosVec(var4), var0.id_6265(), mc.cameraEntity);
    }

    private static boolean id_9481(Entity var0) {
        return true;
    }

    private static Type id_9482(BlockHitResult var0) {
        return var0.getType();
    }

    private static boolean id_9483(Vec3d var0, Vec3d var1, BlockHitResult var2) {
        if (var2 == null || id_9482(var2) != Type.BLOCK) {
            return false;
        } else if (mc.world == null) {
            return false;
        } else {
            BlockState var3 = mc.world.getBlockState(var2.getBlockPos());
            if (var3 == null) {
                return false;
            } else if (!id_9484(id_9485(var3, mc.world, id_3043(var2)))) {
                Vec3d var4 = id_9478(var2);
                return var4.squaredDistanceTo(var0) < var1.squaredDistanceTo(var0);
            } else {
                return false;
            }
        }
    }

    private static VoxelShape id_9485(BlockState var0, BlockView var1, BlockPos var2) {
        return var0.getCollisionShape(var1, var2);
    }

    private static boolean Cls_409(Predicate var0, Entity var1) {
        return var1.canHit() && var1.isAlive() && !var1.isSpectator() && var0.test(var1);
    }

    private static boolean id_9484(VoxelShape var0) {
        return var0.isEmpty();
    }

    private static String[] hfedq8i5(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    public static EntityHitResult id_9486(double var0, Cls_356 var2, boolean var3, float var4) {
        return id_9487(var0, var2, var3, x -> Cls_613.id_9481((Entity)x), var4);
    }

    private static EntityHitResult id_9488(Entity var0, Vec3d var1, Vec3d var2, Box var3, Predicate var4, float var5, double var6) {
        EntityHitResult var8 = null;
        double var9 = var6;

        for (Entity var12 : mc.world.getOtherEntities(var0, var3, x -> Cls_613.id_9475(var4, x))) {
            Box var13 = var12.getBoundingBox().expand(var12.getTargetingMargin() + var5);
            double var14;
            Vec3d var16;
            if (var13.contains(var1)) {
                var14 = 0.0;
                var16 = var1;
            } else {
                Optional var17 = var13.raycast(var1, var2);
                if (var17.isEmpty()) {
                    continue;
                }

                var16 = (Vec3d)var17.get();
                var14 = var1.squaredDistanceTo(var16);
            }

            if (var14 < var9) {
                var9 = var14;
                var8 = new EntityHitResult(var12, var16);
            }
        }

        return var8;
    }

    public static EntityHitResult id_9487(double var0, Cls_356 var2, boolean var3, Predicate var4, float var5) {
        Entity var6 = mc.getCameraEntity();
        if (var6 == null) {
            return null;
        }

        Vec3d var7 = var6.getEyePos();
        Vec3d var8 = var2.id_6265();
        Vec3d var9 = var7.add(var8.x * var0, var8.y * var0, var8.z * var0);
        Box var10 = var6.getBoundingBox().stretch(var8.multiply(var0)).expand(1.0, 1.0, 1.0);
        EntityHitResult var11 = var5 <= 0.0F
            ? ProjectileUtil.raycast(var6, var7, var9, var10, x -> Cls_613.Cls_409(var4, x), var0 * var0)
            : id_9488(var6, var7, var9, var10, var4, var5, var0 * var0);
        if (var11 == null) {
            return null;
        }

        if (var3) {
            return var11;
        }

        Vec3d var12 = var11.getEntity().getBoundingBox().raycast(var7, var9).orElse(var11.getEntity().getPos());
        BlockHitResult var13 = mc.world != null
            ? mc.world.raycast(new RaycastContext(var7, var12, ShapeType.COLLIDER, FluidHandling.ANY, mc.player))
            : null;
        return id_9483(var7, var12, var13) ? null : var11;
    }

    public static EntityHitResult id_9489(double var0, Cls_356 var2, boolean var3) {
        return id_9487(var0, var2, var3, x -> Cls_613.id_9476((Entity)x), 0.0F);
    }
}
