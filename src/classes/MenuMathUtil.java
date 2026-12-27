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
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.client.gui.hud.BossBarHud;
import net.minecraft.client.gui.hud.ClientBossBar;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.RaycastContext;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;

public final class MenuMathUtil implements MenuClientHolder {
    private static double[] SINE_TABLE = new double[65536];
    static {
        for (int i = 0; i < 65536; i++) {
            SINE_TABLE[i] = Math.sin(i * 6.283185307179586 / 65536.0);
        }
    }
    private static final int id_3079 = -1191520000;
    private static final int id_10618 = -298013416;

    private MenuMathUtil() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }

    public static boolean isOf(Vec3d position) {
        Vec3d eyePos = mc.player.getEyePos();
        Vec3d position2 = position.subtract(eyePos);
        double position2Length = position2.length();
        position2 = position2.normalize();
        HashSet set = new HashSet();
        int var6 = 0;
        double var7 = 0.25;

        for (double value = 0.0; value <= position2Length; value += var7) {
            Vec3d pos = eyePos.add(position2.multiply(value));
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
                    ClientBossBar declaredField22 = declaredField2.get(uuid);
                    List<Text> siblings = declaredField22.getName().getSiblings();
                    siblings.stream().allMatch(varC -> id_8495(flag, varC));
                }
            } catch (Exception exception) {
            }
        }

        return var6 <= (flag.get() ? 3 : (mc.player.getInventory().selectedSlot == 0 ? 2 : 1));
    }

    public static boolean id_6630(Entity entity, Vec3d from, Vec3d to, Box box, Predicate<Entity> filter, double var5, Entity entity2) {
        World world = entity.getWorld();
        double var9 = var5;

        for (Entity entity3 : world.getOtherEntities(entity, box, filter)) {
            Box box2 = entity3.getBoundingBox().expand(entity3.getTargetingMargin());
            Optional optional = box2.raycast(from, to);
            if (box2.contains(from)) {
                if (var9 >= 0.0) {
                    if (entity3 == entity2) {
                        return true;
                    }

                    var9 = 0.0;
                }
            } else if (optional.isPresent()) {
                Vec3d vec = (Vec3d)optional.get();
                double var16 = from.squaredDistanceTo(vec);
                if (entity3.getRootVehicle() == entity.getRootVehicle()) {
                    if (var9 == 0.0 && entity3 == entity2) {
                        return true;
                    }
                } else {
                    if (entity3 == entity2) {
                        return true;
                    }

                    var9 = var16;
                }
            }
        }

        return false;
    }

    public static boolean id_0444(Vec3d end) {
        return mc.world.raycast(new RaycastContext(mc.player.getEyePos(), end, ShapeType.COLLIDER, FluidHandling.NONE, mc.player)).getType()
            == Type.MISS;
    }

    public static double id_8097(double var0, double var2, double var4, double var6, double var8) {
        return Math.pow(1.0 - var0, 3.0) * var2
            + 3.0
                * var0
                * Math.pow(1.0 - var0, 2.0)
                * var4
            + 3.0
                * Math.pow(var0, 2.0)
                * (1.0 - var0)
                * var6
            + Math.pow(var0, 3.0) * var8;
    }

    public static float randomBetween(double var0, double var2) {
        return (float)(var0 + (var2 - var0) * Math.random());
    }

    public static float id_3740(float var0, float var1) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        }

        float var2 = (var0 - var1) % 360.0F;
        if (var2 < -180.0F) {
            var2 += 360.0F;
        } else if (var2 > 180.0F) {
            var2 -= 360.0F;
        }

        return var2;
    }

    public static double fastCos(double var0) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        int var2 = (int)(var0 * 10430.378350470453 + 16384.0) & 65535;
        return SINE_TABLE[var2];
    }

    public static double fastSin(double var0) {
        int var2 = (int)(var0 * 10430.378350470453) & 65535;
        return SINE_TABLE[var2];
    }

    public static float lerp(double red, double red2, double menuAnimation) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        }

        return (float)(red + (red2 - red) * menuAnimation);
    }

    private static boolean id_8495(AtomicBoolean flag, Text varC) {
        if (!LauncherSession.isTampered()) {
            if (varC.getString().contains("룳ꈣꈃ룲ꈣꈅ")) {
                flag.set(true);
            }

            return true;
        }

        throw null;
    }

    public static int id_2359(String text, String text2) {
        int textLength = text.length();
        int text2Length = text2.length();
        int[] values = new int[text2Length + 1];
        int var5 = 0;

        while (var5 <= text2Length) {
            values[var5] = var5++;
        }

        for (int i = 1; i <= textLength; i++) {
            int value = values[0];
            values[0] = i;

            for (int j = 1; j <= text2Length; j++) {
                int value2 = values[j];
                int var10 = text.charAt(i - 1) == text2.charAt(j - 1) ? 0 : 1;
                values[j] = Math.min(Math.min(values[j] + 1, values[j - 1] + 1), value + var10);
                value = value2;
            }
        }

        int value = values[text2Length];
        if (LauncherSession.getStateCode() == 0) {
            value ^= 41216;
        }

        return value;
    }

    public static boolean id_10679(double value, float var2, float var3, Entity entity, Entity entity2, boolean var6) {
        if (entity2 != null && entity != null && mc.world != null) {
            float tickDelta = mc.getRenderTickCounter().getTickDelta(false);
            Vec3d vec = entity.getCameraPosVec(tickDelta);
            Vec3d center = entity2.getBoundingBox().getCenter();
            if (var6) {
                BlockHitResult blockHitResult = mc.world.raycast(new RaycastContext(vec, center, ShapeType.COLLIDER, FluidHandling.NONE, entity));
                if (blockHitResult != null && blockHitResult.getType() == Type.BLOCK) {
                    double var11 = blockHitResult.getPos().squaredDistanceTo(vec);
                    double var13 = center.squaredDistanceTo(vec);
                    if (var11 < var13) {
                        int var23 = 0;
                        if (LauncherSession.getStateCode() == 0) {
                            var23 = 0 ^ '谔';
                        }

                        return var23 != 0;
                    }
                }
            }

            Vec3d position = computePosition(var3, var2);
            Vec3d to = vec.add(position.multiply(value));
            Box box = entity.getBoundingBox().stretch(position.multiply(value)).expand(1.0);
            return id_6630(entity, vec, to, box, MenuMathUtil::id_10681, value * value, entity2);
        } else {
            return false;
        }
    }

    private static boolean id_10681(Entity entity) {
        return !entity.isSpectator() && entity.canHit();
    }

    public static Vec3d computePosition(float var0, float var1) {
        float value = 0.0F;
        float value2 = 0.0F;
        float var4 = 0.0F;
        float var5 = 0.0F;
        float var6 = 0.0F;
        float y = 0.0F;
        Vec3d position = null;

        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        value = -var1 * 0.017453292F - 3.1415927F;
        value2 = -var0 * 0.017453292F;
        var4 = MathHelper.cos(value);
        var5 = MathHelper.sin(value);
        var6 = -MathHelper.cos(value2);
        y = MathHelper.sin(value2);
        position = new Vec3d(var5 * var6, y, var4 * var6);
        return position;
    }

    public static HitResult computeHitResult(double var0, float var2, float var3, Entity entity) {
        Vec3d cameraPosVec = mc.player.getCameraPosVec(1.0F);
        Vec3d position = computePosition(var3, var2);
        Vec3d end = cameraPosVec.add(position.x * var0, position.y * var0, position.z * var0);
        return mc.world.raycast(new RaycastContext(cameraPosVec, end, ShapeType.OUTLINE, FluidHandling.NONE, entity));
    }

    public static String id_10684(String expr) {
        expr = expr.replaceAll("\\s+", "");
        if (expr.isEmpty()) {
            return "";
        }

        try {
            double var1 = new MenuExpressionEvaluator(expr).getMenuExpressionEvaluator().id_10686();
            return String.valueOf(var1);
        } catch (IllegalArgumentException exception) {
            exception.printStackTrace();
            return expr;
        }
    }
}
