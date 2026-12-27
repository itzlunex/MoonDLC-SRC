package us.m0vy.moondlc.m0vyguard;

import java.lang.reflect.Field;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Predicate;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import net.minecraft.block.Blocks;
import net.minecraft.block.Block;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.block.TrapdoorBlock;
import net.minecraft.text.Text;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.block.BlockState;
import net.minecraft.client.gui.hud.BossBarHud;
import net.minecraft.client.gui.hud.ClientBossBar;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.RaycastContext;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;

public final class MathUtil implements ClientAccess {
    private static double[] SINE_TABLE = new double[65536];
    static {
        for (int i = 0; i < 65536; i++) {
            SINE_TABLE[i] = Math.sin(i * 6.283185307179586 / 65536.0);
        }
    }
    private static final int id_3594 = -1244664419;
    private static final int id_8235 = -353673032;

    private MathUtil() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }

    public static int levenshteinDistance(String first, String second) {
        int firstLength = first.length();
        int secondLength = second.length();
        int[] values = new int[secondLength + 1];
        int var5 = 0;

        while (var5 <= secondLength) {
            values[var5] = var5++;
        }

        for (int i = 1; i <= firstLength; i++) {
            int value = values[0];
            values[0] = i;

            for (int j = 1; j <= secondLength; j++) {
                int value2 = values[j];
                int var10 = first.charAt(i - 1) == second.charAt(j - 1) ? 0 : 1;
                values[j] = Math.min(Math.min(values[j] + 1, values[j - 1] + 1), value + var10);
                value = value2;
            }
        }

        return values[secondLength];
    }

    public static HitResult raycast(double distance, float yaw, float pitch, Entity entity) {
        Vec3d cameraPosVec = mc.player.getCameraPosVec(1.0F);
        Vec3d rotationVector = getRotationVector(pitch, yaw);
        Vec3d end = cameraPosVec.add(rotationVector.x * distance, rotationVector.y * distance, rotationVector.z * distance);
        return mc.world.raycast(new RaycastContext(cameraPosVec, end, ShapeType.OUTLINE, FluidHandling.NONE, entity));
    }

    public static boolean intersectsEntity(Entity entity, Vec3d start, Vec3d end, Box box, Predicate filter, double maxDistance, Entity target) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        }

        World world = entity.getWorld();
        double maxDistance2 = maxDistance;

        for (Entity entity2 : world.getOtherEntities(entity, box, (java.util.function.Predicate<Entity>)filter)) {
            Box box2 = entity2.getBoundingBox().expand(entity2.getTargetingMargin());
            Optional optional = box2.raycast(start, end);
            if (box2.contains(start)) {
                if (maxDistance2 >= 0.0) {
                    if (entity2 == target) {
                        return true;
                    }

                    maxDistance2 = 0.0;
                }
            } else if (optional.isPresent()) {
                Vec3d vec = (Vec3d)optional.get();
                double maxDistance3 = start.squaredDistanceTo(vec);
                if (entity2.getRootVehicle() == entity.getRootVehicle()) {
                    if (maxDistance2 == 0.0 && entity2 == target) {
                        return true;
                    }
                } else {
                    if (entity2 == target) {
                        return true;
                    }

                    maxDistance2 = maxDistance3;
                }
            }
        }

        return false;
    }

    public static double fastSin(double angle) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        } else {
            int var2 = (int)(angle * 10430.378350470453) & 65535;
            return SINE_TABLE[var2];
        }
    }

    public static double fastCos(double angle) {
        int var2 = (int)(angle * 10430.378350470453 + 16384.0)
            & 65535;
        return SINE_TABLE[var2];
    }

    public static float angleDifference(float from, float to) {
        float var2 = (from - to) % 360.0F;
        if (var2 < -180.0F) {
            var2 += 360.0F;
        } else if (var2 > 180.0F) {
            var2 -= 360.0F;
        }

        return var2;
    }

    public static float random(double min, double max) {
        float var4 = 0.0F;

        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        var4 = (float)(min + (max - min) * Math.random());
        return var4;
    }

    public static float lerp(double from, double to, double progress) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        }

        return (float)(from + (to - from) * progress);
    }

    public static double cubicBezier(double t, double p0, double p1, double p2, double p3) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        } else {
            return Math.pow(1.0 - t, 3.0) * p0
                + 3.0
                    * t
                    * Math.pow(1.0 - t, 2.0)
                    * p1
                + 3.0
                    * Math.pow(t, 2.0)
                    * (1.0 - t)
                    * p2
                + Math.pow(t, 3.0) * p3;
        }
    }

    public static boolean isVisible(Vec3d point) {
        return mc.world.raycast(new RaycastContext(mc.player.getEyePos(), point, ShapeType.COLLIDER, FluidHandling.NONE, mc.player)).getType()
            == Type.MISS;
    }

    public static String evaluateExpression(String expression) {
        expression = expression.replaceAll("\\s+", "");
        if (expression.isEmpty()) {
            return "";
        }

        try {
            double var1 = new ExpressionEvaluator(expression).getExpressionEvaluator().id_8255();
            return String.valueOf(var1);
        } catch (IllegalArgumentException exception) {
            exception.printStackTrace();
            return expression;
        }
    }

    public static boolean isVisibleThroughEntities(Vec3d point) {
        Vec3d eyePos = mc.player.getEyePos();
        Vec3d position = point.subtract(eyePos);
        double positionLength = position.length();
        position = position.normalize();
        HashSet set = new HashSet();
        int var6 = 0;
        double var7 = 0.25;

        for (double value = 0.0; value <= positionLength; value += var7) {
            Vec3d pos = eyePos.add(position.multiply(value));
            BlockPos pos2 = BlockPos.ofFloored(pos);
            if (!set.contains(pos2)) {
                set.add(pos2);
                BlockState blockState = mc.world.getBlockState(pos2);
                if (!blockState.isAir()) {
                    Block block = blockState.getBlock();
                    if (!blockState.isOf(Blocks.GLASS)
                        && !blockState.isOf(Blocks.GLASS_PANE)
                        && !(blockState.getBlock() instanceof TrapdoorBlock)) {
                        VoxelShape collisionShape = blockState.getCollisionShape(mc.world, pos2);
                        if (!collisionShape.isEmpty()) {
                            var6++;
                        }
                    }
                }
            }
        }

        AtomicBoolean flag = new AtomicBoolean(false);
        BossBarHud bossBarHud = mc.inGameHud.getBossBarHud();
        if (bossBarHud != null) {
            Class<BossBarHud> type = BossBarHud.class;

            try {
                Field declaredField = type.getDeclaredField("byName");
                Map<UUID, ClientBossBar> declaredField2 = (Map<UUID, ClientBossBar>)declaredField.get(bossBarHud);

                for (UUID uuid : declaredField2.keySet()) {
                    ClientBossBar declaredField22 = (ClientBossBar)declaredField2.get(uuid);
                    List<Text> siblings = declaredField22.getName().getSiblings();
                    siblings.stream().allMatch(x -> MathUtil.id_8264(flag, x));
                }
            } catch (Exception exception) {
            }
        }

        return var6 <= (flag.get() ? 3 : (mc.player.getInventory().selectedSlot == 0 ? 2 : 1));
    }

    private static boolean id_8264(AtomicBoolean flag, Text x) {
        if (x.getString().contains("룳ꈣꈃ룲ꈣꈅ")) {
            flag.set(true);
        }

        return true;
    }

    public static Vec3d getRotationVector(float pitch, float yaw) {
        float value = -yaw * 0.017453292F - 3.1415927F;
        float value2 = -pitch * 0.017453292F;
        float var4 = MathHelper.cos(value);
        float var5 = MathHelper.sin(value);
        float var6 = -MathHelper.cos(value2);
        float y = MathHelper.sin(value2);
        return new Vec3d(var5 * var6, y, var4 * var6);
    }

    private static boolean id_8267(Entity e) {
        return !e.isSpectator() && e.canHit();
    }

    public static boolean id_8271(double value, float yaw, float pitch, Entity entity, Entity target, boolean var6) {
        if (target != null && entity != null && mc.world != null) {
            float tickDelta = mc.getRenderTickCounter().getTickDelta(false);
            Vec3d start = entity.getCameraPosVec(tickDelta);
            Vec3d center = target.getBoundingBox().getCenter();
            if (var6) {
                BlockHitResult blockHitResult = mc.world.raycast(new RaycastContext(start, center, ShapeType.COLLIDER, FluidHandling.NONE, entity));
                if (blockHitResult != null && blockHitResult.getType() == Type.BLOCK) {
                    double var11 = blockHitResult.getPos().squaredDistanceTo(start);
                    double var13 = center.squaredDistanceTo(start);
                    if (var11 < var13) {
                        int var22 = 0;
                        if (LauncherSession.getStateCode() == 0) {
                            var22 = 0 ^ 24432;
                        }

                        return var22 != 0;
                    }
                }
            }

            Vec3d rotationVector = getRotationVector(pitch, yaw);
            Vec3d end = start.add(rotationVector.multiply(value));
            Box box = entity.getBoundingBox().stretch(rotationVector.multiply(value)).expand(1.0);
            return intersectsEntity(entity, start, end, box, e -> MathUtil.id_8267((Entity)e), value * value, target);
        } else {
            return false;
        }
    }
}
