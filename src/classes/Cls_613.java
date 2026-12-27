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

public class Cls_613 implements ClientHolder {
    private static boolean id_9475(Predicate filter, Entity x) {
        return x.canHit() && x.isAlive() && !x.isSpectator() && filter.test(x);
    }

    private static boolean id_9476(Entity x) {
        return true;
    }

    public static BlockHitResult computeBlockHitResult(double var0, boolean var2, Vec3d start, Vec3d vector, Entity entity) {
        Vec3d end = start.add(vector.x * var0, vector.y * var0, vector.z * var0);
        return mc.world.raycast(new RaycastContext(start, end, ShapeType.OUTLINE, var2 ? FluidHandling.ANY : FluidHandling.NONE, entity));
    }

    public static BlockHitResult computeBlockHitResult(Rotation rotation, double var1, boolean var3, float tickDelta) {
        return computeBlockHitResult(var1, var3, mc.player.getCameraPosVec(tickDelta), rotation.toVector(), mc.cameraEntity);
    }

    private static boolean id_9481(Entity x) {
        return true;
    }

    private static boolean id_9483(Vec3d vec, Vec3d end, BlockHitResult blockHitResult) {
        if (blockHitResult == null || blockHitResult.getType() != Type.BLOCK) {
            return false;
        } else if (mc.world == null) {
            return false;
        } else {
            BlockState blockState = mc.world.getBlockState(blockHitResult.getBlockPos());
            if (blockState == null) {
                return false;
            } else if (!blockState.getCollisionShape(mc.world, blockHitResult.getBlockPos()).isEmpty()) {
                Vec3d pos = blockHitResult.getPos();
                return pos.squaredDistanceTo(vec) < end.squaredDistanceTo(vec);
            } else {
                return false;
            }
        }
    }

    private static boolean Cls_409(Predicate filter, Entity x) {
        return x.canHit() && x.isAlive() && !x.isSpectator() && filter.test(x);
    }

    public static EntityHitResult computeEntityHitResult(double value, Rotation rotation, boolean var3, float var4) {
        return computeEntityHitResult(value, rotation, var3, x -> Cls_613.id_9481((Entity)x), var4);
    }

    private static EntityHitResult findEntityHitResult(Entity cameraEntity, Vec3d pos, Vec3d to, Box box, Predicate filter, float var5, double var6) {
        EntityHitResult entityHitResult = null;
        double var9 = var6;

        for (Entity entity : mc.world.getOtherEntities(cameraEntity, box, x -> Cls_613.id_9475(filter, x))) {
            Box box2 = entity.getBoundingBox().expand(entity.getTargetingMargin() + var5);
            double var14;
            Vec3d vec;
            if (box2.contains(pos)) {
                var14 = 0.0;
                vec = pos;
            } else {
                Optional optional = box2.raycast(pos, to);
                if (optional.isEmpty()) {
                    continue;
                }

                vec = (Vec3d)optional.get();
                var14 = pos.squaredDistanceTo(vec);
            }

            if (var14 < var9) {
                var9 = var14;
                entityHitResult = new EntityHitResult(entity, vec);
            }
        }

        return entityHitResult;
    }

    public static EntityHitResult computeEntityHitResult(double value, Rotation rotation, boolean var3, Predicate filter, float var5) {
        Entity cameraEntity = mc.getCameraEntity();
        if (cameraEntity == null) {
            return null;
        }

        Vec3d eyePos = cameraEntity.getEyePos();
        Vec3d vector = rotation.toVector();
        Vec3d max = eyePos.add(vector.x * value, vector.y * value, vector.z * value);
        Box box = cameraEntity.getBoundingBox().stretch(vector.multiply(value)).expand(1.0, 1.0, 1.0);
        EntityHitResult entityHitResult = var5 <= 0.0F
            ? ProjectileUtil.raycast(cameraEntity, eyePos, max, box, x -> Cls_613.Cls_409(filter, x), value * value)
            : findEntityHitResult(cameraEntity, eyePos, max, box, filter, var5, value * value);
        if (entityHitResult == null) {
            return null;
        }

        if (var3) {
            return entityHitResult;
        }

        Vec3d end = entityHitResult.getEntity().getBoundingBox().raycast(eyePos, max).orElse(entityHitResult.getEntity().getPos());
        BlockHitResult blockHitResult = mc.world != null
            ? mc.world.raycast(new RaycastContext(eyePos, end, ShapeType.COLLIDER, FluidHandling.ANY, mc.player))
            : null;
        return id_9483(eyePos, end, blockHitResult) ? null : entityHitResult;
    }

    public static EntityHitResult computeEntityHitResult(double value, Rotation rotation, boolean var3) {
        return computeEntityHitResult(value, rotation, var3, x -> Cls_613.id_9476((Entity)x), 0.0F);
    }
}
