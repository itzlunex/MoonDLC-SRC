package us.m0vy.moondlc.m0vyguard;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.util.Hand;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ExperienceOrbEntity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.block.Block;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.block.AbstractSignBlock;
import net.minecraft.network.packet.Packet;
import net.minecraft.block.BlockState;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket;
import net.minecraft.network.packet.c2s.play.HandSwingC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractBlockC2SPacket;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.RaycastContext;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.entity.EntityPose;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.client.network.SequencedPacketCreator;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket.Full;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket.LookAndOnGround;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket.Mode;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;

public final class Cls_187 {
    private static MinecraftClient mc = MinecraftClient.getInstance();
    private static List id_3573 = new java.util.concurrent.CopyOnWriteArrayList<>();
    public static Map<BlockPos, Long> id_3574 = new java.util.concurrent.ConcurrentHashMap<>();
    public static float[] id_3123 = new float[0];
    public static Boolean id_3575;
    public static Float id_3576;
    private static final int id_3577 = 1546094096;
    private static final int id_3578 = -569734110;

    public static void id_3581() {
        id_3123 = null;
        id_3575 = null;
        id_3576 = null;
    }

    public static boolean id_3582(BlockPos var0, BlockHitResult var1, boolean var2) {
        if (var1 != null && mc.world != null && mc.interactionManager != null && mc.player != null) {
            BlockState var3 = mc.world.getBlockState(var1.getBlockPos());
            if ((var3.isAir() || var3.isLiquid()) && !id_3574.containsKey(var1.getBlockPos())) {
                return false;
            }

            boolean var4 = id_3509(mc.world.getBlockState(var1.getBlockPos()).getBlock()) && !mc.player.isSneaking();
            if (var4) {
                mc.player.networkHandler.sendPacket(new ClientCommandC2SPacket(mc.player, Mode.PRESS_SHIFT_KEY));
            }

            id_3583(seq -> id_3584(var1, seq));
            id_3574.put(var0, System.currentTimeMillis());
            if (var4) {
                mc.player.networkHandler.sendPacket(new ClientCommandC2SPacket(mc.player, Mode.RELEASE_SHIFT_KEY));
            }

            if (var2) {
                mc.player.swingHand(Hand.MAIN_HAND);
            }

            return true;
        } else {
            return false;
        }
    }

    public static float[] id_1224(Vec3d var0, Vec3d var1) {
        double var2 = var1.x - var0.x;
        double var4 = (var1.y - var0.y) * -1.0;
        double var6 = var1.z - var0.z;
        double var8 = MathHelper.sqrt((float)(var2 * var2 + var6 * var6));
        float var10 = (float)MathHelper.wrapDegrees(Math.toDegrees(Math.atan2(var6, var2)) - 90.0);
        float var11 = (float)MathHelper.clamp(MathHelper.wrapDegrees(Math.toDegrees(Math.atan2(var4, var8))), -90.0, 90.0);
        float var12 = MathHelper.wrapDegrees(var10 - mc.player.getYaw());
        var10 = mc.player.getYaw() + var12;
        return new float[]{var10, var11};
    }

    public static boolean id_3585(BlockPos var0, Cls_670 var1, boolean var2) {
        return id_3586(var0, var1, var2, true);
    }

    public static boolean Cls_309(BlockPos var0, Cls_670 var1, boolean var2) {
        BlockHitResult var3 = id_3587(var0, var1, var2);
        if (var3 != null && mc.world != null && mc.interactionManager != null && mc.player != null) {
            boolean var4 = id_3509(mc.world.getBlockState(var3.getBlockPos()).getBlock()) && !mc.player.isSneaking();
            if (var4) {
                Cls_430.Cls_598(new ClientCommandC2SPacket(mc.player, Mode.PRESS_SHIFT_KEY));
            }

            Cls_430.id_3510(seq -> id_3588(var3, seq));
            id_3574.put(var0, System.currentTimeMillis());
            Cls_430.Cls_598(new HandSwingC2SPacket(Hand.MAIN_HAND));
            if (var4) {
                Cls_430.Cls_598(new ClientCommandC2SPacket(mc.player, Mode.RELEASE_SHIFT_KEY));
            }

            return true;
        } else {
            return false;
        }
    }

    // $VF: Unable to simplify switch on enum
    // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
    private static Box Cls_334(Direction var0) {
        return switch (var0) {
            case UP -> new Box(0.15000000596046448, 1.0, 0.15000000596046448, 0.8500000238418579, 1.0, 0.8500000238418579);
            case DOWN -> new Box(0.15000000596046448, 0.0, 0.15000000596046448, 0.8500000238418579, 0.0, 0.8500000238418579);
            case EAST -> new Box(1.0, 0.15000000596046448, 0.15000000596046448, 1.0, 0.8500000238418579, 0.8500000238418579);
            case WEST -> new Box(0.0, 0.15000000596046448, 0.15000000596046448, 0.0, 0.8500000238418579, 0.8500000238418579);
            case NORTH -> new Box(0.15000000596046448, 0.15000000596046448, 0.0, 0.8500000238418579, 0.8500000238418579, 0.0);
            case SOUTH -> new Box(0.15000000596046448, 0.15000000596046448, 1.0, 0.8500000238418579, 0.8500000238418579, 1.0);
        };
    }

    public static boolean id_2653(BlockPos var0, Cls_801 var1, Cls_670 var2, Cls_526 var3) {
        return id_3591(var0, var1, var2, var3, true);
    }

    public static void id_3592() {
        long var0 = System.currentTimeMillis();
        id_3574.entrySet().removeIf(entry -> id_3595(var0, entry));
    }

    public static float id_3562(Vec3d var0) {
        double var1 = 0.0;
        double var3 = 0.0;
        double var5 = 0.0;
        float var7 = 0.0F;

        if (mc.player == null) {
            var7 = 3.4028235E38F;
        } else {
            var1 = var0.x - mc.player.getX();
            var3 = var0.z - id_3596(mc.player);
            var5 = var0.y - (id_3597(mc.player) + mc.player.getEyeHeight(id_3598(mc.player)));
            var7 = (float)(var1 * var1 + var3 * var3 + var5 * var5);
        }

        return var7;
    }

    public static Vec3d id_2172(Entity var0) {
        if (id_3599()) {
            throw null;
        } else {
            return var0.getPos().add(0.0, id_3600(var0, var0.getPose()), 0.0);
        }
    }

    public static Vec3d id_3601(Direction var0, BlockPos var1, float var2, float var3) {
        Box var4 = Cls_334(var0);
        double var5 = (var4.minX + var4.maxX) / 2.0;
        double var7 = (var4.minY + var4.maxY) / 2.0;
        double var9 = (var4.minZ + var4.maxZ) / 2.0;
        Vec3d var11 = new Vec3d(var1.getX() + var5, var1.getY() + var7, var1.getZ() + var9);
        if (!id_3602(var11, var1, var0, var2, var3)) {
            return var11;
        }

        if (var4.maxX - var4.minX == 0.0) {
            for (double var12 = var4.minY; var12 < var4.maxY; var12 += 0.10000000149011612) {
                for (double var14 = var4.minZ; var14 < var4.maxZ; var14 += 0.10000000149011612) {
                    Vec3d var16 = new Vec3d(var1.getX() + var4.minX, var1.getY() + var12, var1.getZ() + var14);
                    if (!id_3602(var16, var1, var0, var2, var3)) {
                        return var16;
                    }
                }
            }
        }

        if (var4.maxY - var4.minY == 0.0) {
            for (double var17 = var4.minX; var17 < var4.maxX; var17 += 0.10000000149011612) {
                for (double var19 = var4.minZ; var19 < var4.maxZ; var19 += 0.10000000149011612) {
                    Vec3d var21 = new Vec3d(var1.getX() + var17, var1.getY() + var4.minY, var1.getZ() + var19);
                    if (!id_3602(var21, var1, var0, var2, var3)) {
                        return var21;
                    }
                }
            }
        }

        if (var4.maxZ - var4.minZ == 0.0) {
            for (double var18 = var4.minX; var18 < var4.maxX; var18 += 0.10000000149011612) {
                for (double var20 = var4.minY; var20 < var4.maxY; var20 += 0.10000000149011612) {
                    Vec3d var22 = new Vec3d(var1.getX() + var18, var1.getY() + var20, var1.getZ() + var4.minZ);
                    if (!id_3602(var22, var1, var0, var2, var3)) {
                        return var22;
                    }
                }
            }
        }

        return null;
    }

    public static void id_3583(SequencedPacketCreator var0) {
        Cls_430.id_3510(var0);
    }

    public static float[] Cls_784(Vec3d var0) {
        return id_3603(id_2172(mc.player), var0);
    }

    public static void id_0613(float var0, float var1) {
        id_3123 = new float[]{
            var0, MathHelper.clamp(var1, -90.0F, 90.0F)
        };
        id_3576 = var0;
    }

    public static boolean id_3605(BlockPos var0) {
        if (mc.world == null) {
            return false;
        }

        BlockState var1 = id_3606(mc.world, var0);
        if (var1.getBlock() instanceof AbstractSignBlock) {
            return false;
        }

        String var2 = id_3607(var1.getBlock().getClass());
        if (var2.contains("SignBlock") || var2.contains(id_3608("䁓♵\uef60諅", -15450525, 1101925546, id_3609(999931995) ^ -281231823))) {
            return false;
        }

        if (id_3610(var1)) {
            return true;
        }

        Long var3 = (Long)id_3574.get(var0);
        if (var3 == null) {
            return false;
        }

        long var4 = Cls_496() - var3;
        if (var4 > (250L)) {
            if (mc.world.getBlockState(var0).isReplaceable()) {
                id_3574.remove(var0);
            }

            return false;
        } else {
            return true;
        }
    }

    public static BlockHitResult id_3587(BlockPos var0, Cls_670 var1, boolean var2) {
        if (mc.world != null && mc.player != null) {
            id_3592();
            if (!var2) {
                for (Entity var4 : new ArrayList<Entity>(mc.world.getNonSpectatingEntities(Entity.class, new Box(var0)))) {
                    if (!(var4 instanceof ItemEntity) && !(var4 instanceof ExperienceOrbEntity)) {
                        return null;
                    }
                }
            }

            if (!mc.world.getBlockState(var0).isReplaceable()) {
                return null;
            }

            if (var1 == Cls_670.id_3611) {
                return id_3612.id_3613(new RaycastContext(id_2172(mc.player), var0.toCenterPos(), ShapeType.COLLIDER, FluidHandling.NONE, mc.player), var0);
            }

            ArrayList var17 = id_3614(var0);
            Iterator var18 = var17.iterator();

            id_2946 var5;
            List var6;
            do {
                if (!var18.hasNext()) {
                    return null;
                }

                var5 = (id_2946)var18.next();
                if (var1 == Cls_670.Cls_576) {
                    break;
                }

                var6 = id_3615(var0);
                if (var6.isEmpty()) {
                    return null;
                }
            } while (!var6.contains(var5.id_3616));

            BlockHitResult var19 = null;
            if (var1 == Cls_670.id_3617) {
                Vec3d var7 = id_3601(var5.id_3616, var5.id_3618, 0.0F, 6.0F);
                if (var7 != null) {
                    return new BlockHitResult(var7, var5.id_3616, var5.id_3618, false);
                }
            } else {
                double var20 = (Math.random() - 0.5) * 0.02;
                double var9 = (Math.random() - 0.5) * 0.02;
                double var11 = (Math.random() - 0.5) * 0.02;
                int var13 = var5.id_3616.getVector().getX();
                int var14 = var5.id_3616.getVector().getY();
                int var15 = var5.id_3616.getVector().getZ();
                Vec3d var16 = new Vec3d(
                    var5.id_3618.getX() + 0.5 + var13 * 0.5 + (var13 == 0 ? var20 : 0.0),
                    var5.id_3618.getY() + 0.5 + var14 * 0.5 + (var14 == 0 ? var9 : 0.0),
                    var5.id_3618.getZ() + 0.5 + var15 * 0.5 + (var15 == 0 ? var11 : 0.0)
                );
                var19 = new BlockHitResult(var16, var5.id_3616, var5.id_3618, false);
            }

            return var19;
        } else {
            return null;
        }
    }

    private static Packet id_3584(BlockHitResult var0, int var1) {
        return new PlayerInteractBlockC2SPacket(Hand.MAIN_HAND, var0, var1);
    }

    public static boolean id_3619(BlockPos var0, Cls_670 var1, boolean var2, boolean var3) {
        BlockHitResult var4 = id_3587(var0, var1, var2);
        return id_3582(var0, var4, var3);
    }

    public static float[] id_3603(Vec3d var0, Vec3d var1) {
        double var2 = var1.x - var0.x;
        double var4 = (var1.y - var0.y) * -1.0;
        double var6 = var1.z - var0.z;
        double var8 = MathHelper.sqrt((float)(var2 * var2 + var6 * var6));
        float var10 = (float)MathHelper.wrapDegrees(Math.toDegrees(Math.atan2(var6, var2)) - 90.0);
        float var11 = (float)MathHelper.clamp(MathHelper.wrapDegrees(Math.toDegrees(Math.atan2(var4, var8))), -90.0, 90.0);
        float var12 = Cls_009.id_0282();
        float var13 = var10 - mc.player.getYaw();
        float var14 = var11 - mc.player.getPitch();
        var13 = MathHelper.wrapDegrees(var13);
        var13 = Math.round(var13 / var12) * var12;
        var14 = Math.round(var14 / var12) * var12;
        return new float[]{mc.player.getYaw() + var13, mc.player.getPitch() + var14};
    }

    public static boolean id_3620(BlockPos var0, Cls_670 var1, boolean var2) {
        return id_3619(var0, var1, var2, true);
    }

    public static boolean id_3591(BlockPos var0, Cls_801 var1, Cls_670 var2, Cls_526 var3, boolean var4) {
        return id_3621(var0, var1, var2, var3, var4, true);
    }

    private static Packet id_3622(BlockHitResult var0, int var1) {
        return new PlayerInteractBlockC2SPacket(Hand.MAIN_HAND, var0, var1);
    }

    public static boolean id_3623(BlockPos var0, Cls_801 var1, Cls_670 var2, Cls_526 var3, int var4, boolean var5, boolean var6, boolean var7) {
        if (mc.player != null && mc.interactionManager != null) {
            int var8 = mc.player.getInventory().selectedSlot;
            if (var4 != -1) {
                boolean var9 = id_3621(var0, var1, var2, var3, var6, var7);

                return var9;
            } else {
                return false;
            }
        } else {
            return false;
        }
    }

    private static Packet id_3624(BlockHitResult var0, int var1) {
        return new PlayerInteractBlockC2SPacket(Hand.MAIN_HAND, var0, var1);
    }

    public static boolean id_3621(BlockPos var0, Cls_801 var1, Cls_670 var2, Cls_526 var3, boolean var4, boolean var5) {
        BlockHitResult var6 = id_3587(var0, var2, var4);
        if (var6 != null && mc.world != null && mc.interactionManager != null && mc.player != null) {
            boolean var7 = mc.player.isSprinting();
            boolean var8 = id_3509(mc.world.getBlockState(var6.getBlockPos()).getBlock()) && !mc.player.isSneaking();
            if (var1 == Cls_801.id_3625) {
                float[] var13 = id_3626(var6.getPos());
                float var10 = mc.player.getYaw();
                float var11 = mc.player.getPitch();
                mc.player.setYaw(var13[0]);
                mc.player.setPitch(var13[1]);
                if (var8) {
                    mc.player.networkHandler.sendPacket(new ClientCommandC2SPacket(mc.player, Mode.PRESS_SHIFT_KEY));
                }

                id_3583(seq -> id_3627(var6, seq));
                id_3574.put(var0, System.currentTimeMillis());
                if (var8) {
                    mc.player.networkHandler.sendPacket(new ClientCommandC2SPacket(mc.player, Mode.RELEASE_SHIFT_KEY));
                }

                mc.player.setYaw(var10);
                mc.player.setPitch(var11);
                if (var5) {
                    mc.player.swingHand(Hand.MAIN_HAND);
                }

                return true;
            } else if (var1 == Cls_801.id_3628) {
                float[] var12 = Cls_784(var6.getPos());
                if (var7) {
                    mc.player.networkHandler.sendPacket(new ClientCommandC2SPacket(mc.player, Mode.STOP_SPRINTING));
                }

                if (var8) {
                    mc.player.networkHandler.sendPacket(new ClientCommandC2SPacket(mc.player, Mode.PRESS_SHIFT_KEY));
                }

                mc.player
                    .networkHandler
                    .sendPacket(
                        new Full(
                            mc.player.getX(),
                            mc.player.getY(),
                            mc.player.getZ(),
                            var12[0],
                            var12[1],
                            mc.player.isOnGround(),
                            mc.player.horizontalCollision
                        )
                    );
                id_3583(seq -> id_3624(var6, seq));
                id_3574.put(var0, System.currentTimeMillis());
                mc.player
                    .networkHandler
                    .sendPacket(
                        new Full(
                            mc.player.getX(),
                            mc.player.getY(),
                            mc.player.getZ(),
                            mc.player.getYaw(),
                            mc.player.getPitch(),
                            mc.player.isOnGround(),
                            mc.player.horizontalCollision
                        )
                    );
                if (var8) {
                    mc.player.networkHandler.sendPacket(new ClientCommandC2SPacket(mc.player, Mode.RELEASE_SHIFT_KEY));
                }

                if (var7) {
                    mc.player.networkHandler.sendPacket(new ClientCommandC2SPacket(mc.player, Mode.START_SPRINTING));
                }

                if (var5) {
                    mc.player.swingHand(Hand.MAIN_HAND);
                }

                return true;
            } else {
                if (var7) {
                    mc.player.networkHandler.sendPacket(new ClientCommandC2SPacket(mc.player, Mode.STOP_SPRINTING));
                }

                if (var8) {
                    mc.player.networkHandler.sendPacket(new ClientCommandC2SPacket(mc.player, Mode.PRESS_SHIFT_KEY));
                }

                float[] var9 = Cls_784(var6.getPos());
                switch (var1.ordinal()) {
                    case 1:
                        mc.player.networkHandler.sendPacket(new LookAndOnGround(var9[0], var9[1], mc.player.isOnGround(), mc.player.horizontalCollision));
                    case 0:
                    default:
                        if (var3 == Cls_526.id_3629) {
                            mc.interactionManager.interactBlock(mc.player, Hand.MAIN_HAND, var6);
                        } else if (var3 == Cls_526.id_3630) {
                            id_3583(seq -> id_3631(var6, seq));
                        }

                        id_3574.put(var0, System.currentTimeMillis());
                        if (var8) {
                            mc.player.networkHandler.sendPacket(new ClientCommandC2SPacket(mc.player, Mode.RELEASE_SHIFT_KEY));
                        }

                        if (var7) {
                            mc.player.networkHandler.sendPacket(new ClientCommandC2SPacket(mc.player, Mode.START_SPRINTING));
                        }

                        if (var5) {
                            mc.player.swingHand(Hand.MAIN_HAND);
                        }

                        return true;
                }
            }
        } else {
            return false;
        }
    }

    public static boolean id_3632(BlockPos var0, Cls_670 var1, boolean var2) {
        return id_3633(var0, var1, var2) != null;
    }

    private static Packet id_3588(BlockHitResult var0, int var1) {
        return new PlayerInteractBlockC2SPacket(Hand.MAIN_HAND, var0, var1);
    }

    private static Packet id_3627(BlockHitResult var0, int var1) {
        return new PlayerInteractBlockC2SPacket(Hand.MAIN_HAND, var0, var1);
    }

    private static Packet id_3631(BlockHitResult var0, int var1) {
        return new PlayerInteractBlockC2SPacket(Hand.MAIN_HAND, var0, var1);
    }

    public static boolean id_3634(BlockPos var0, Cls_801 var1, Cls_670 var2, Cls_526 var3, int var4, boolean var5, boolean var6) {
        return id_3623(var0, var1, var2, var3, var4, var5, var6, true);
    }

    public static BlockHitResult id_3633(BlockPos var0, Cls_670 var1, boolean var2) {
        id_3592();
        if (id_3574.containsKey(var0)) {
            long var3 = System.currentTimeMillis() - (Long)id_3574.get(var0);
            if (var3 <= 50L || mc.world == null || !mc.world.getBlockState(var0).isReplaceable()) {
                return null;
            }

            id_3574.remove(var0);
        }

        return id_3587(var0, var1, var2);
    }

    private static boolean id_3602(Vec3d var0, BlockPos var1, Direction var2, float var3, float var4) {
        RaycastContext var5 = new RaycastContext(id_2172(mc.player), var0, ShapeType.COLLIDER, FluidHandling.NONE, mc.player);
        BlockHitResult var6 = mc.world.raycast(var5);
        float var7 = id_3562(var0);
        return var6 != null && var6.getType() == Type.BLOCK && !var6.getBlockPos().equals(var1) && var7 > var3 * var3
            ? true
            : var7 > var4 * var4;
    }

    public static ArrayList id_3614(BlockPos var0) {
        ArrayList var1 = new ArrayList();
        if (mc.world == null) {
            return var1;
        }

        id_3592();
        if (id_3605(var0.add(0, -1, 0))) {
            var1.add(new id_2946(var0.add(0, -1, 0), Direction.UP));
        }

        if (id_3605(var0.add(0, 1, 0))) {
            var1.add(new id_2946(var0.add(0, 1, 0), Direction.DOWN));
        }

        if (id_3605(var0.add(-1, 0, 0))) {
            var1.add(new id_2946(var0.add(-1, 0, 0), Direction.EAST));
        }

        if (id_3605(var0.add(1, 0, 0))) {
            var1.add(new id_2946(var0.add(1, 0, 0), Direction.WEST));
        }

        if (id_3605(var0.add(0, 0, 1))) {
            var1.add(new id_2946(var0.add(0, 0, 1), Direction.NORTH));
        }

        if (id_3605(var0.add(0, 0, -1))) {
            var1.add(new id_2946(var0.add(0, 0, -1), Direction.SOUTH));
        }

        return var1;
    }

    public static List id_3615(BlockPos var0) {
        ArrayList var1 = new ArrayList();
        if (mc.player == null) {
            return var1;
        }

        Vec3d var2 = var0.toCenterPos();
        Vec3d var3 = id_2172(mc.player);
        double var4 = var3.x - var2.add(0.5, 0.0, 0.0).x;
        double var6 = var3.x - var2.add(-0.5, 0.0, 0.0).x;
        double var8 = var3.z - var2.add(0.0, 0.0, 0.5).z;
        double var10 = var3.z - var2.add(0.0, 0.0, -0.5).z;
        double var12 = var3.y - var2.add(0.0, 0.5, 0.0).y;
        double var14 = var3.y - var2.add(0.0, -0.5, 0.0).y;
        if (var4 > 0.0 && id_3605(var0.west())) {
            var1.add(Direction.EAST);
        }

        if (var6 < 0.0 && id_3605(var0.east())) {
            var1.add(Direction.WEST);
        }

        if (var8 > 0.0 && id_3605(var0.north())) {
            var1.add(Direction.SOUTH);
        }

        if (var10 < 0.0 && id_3605(var0.south())) {
            var1.add(Direction.NORTH);
        }

        if (var12 < 0.0 && id_3605(var0.up())) {
            var1.add(Direction.DOWN);
        }

        if (var14 > 0.0 && id_3605(var0.down())) {
            var1.add(Direction.UP);
        }

        return var1;
    }

    public static boolean id_3509(Block var0) {
        if (id_3573.contains(var0)) {
            return true;
        }

        if (var0 instanceof AbstractSignBlock) {
            return true;
        }

        String var1 = var0.getClass().getSimpleName();
        return var1.contains("SignBlock") || var1.contains("Sign");
    }

    private static boolean id_3595(long var0, Entry var2) {
        if (var0 - (Long)var2.getValue() > (750L)) {
            return true;
        } else {
            return mc.world == null ? false : !mc.world.getBlockState((BlockPos)var2.getKey()).isReplaceable();
        }
    }

    private static String id_3607(Class var0) {
        return var0.getSimpleName();
    }

    private static BlockState id_3606(ClientWorld var0, BlockPos var1) {
        return var0.getBlockState(var1);
    }

    private static float id_3600(Entity var0, EntityPose var1) {
        return var0.getEyeHeight(var1);
    }

    private static int id_3609(int var0) {
        return Integer.reverse(var0);
    }

    private static String id_3608(String var0, int var1, int var2, int var3) {
        return id_3635(var0, var1, var2, var3);
    }

    private static double id_3597(ClientPlayerEntity var0) {
        return var0.getY();
    }

    private static String[] t65sm6pacg(String var0) {
        return var0.split("\u0004\u001b", -1);
    }

    private static long Cls_496() {
        return System.currentTimeMillis();
    }

    private static EntityPose id_3598(ClientPlayerEntity var0) {
        return var0.getPose();
    }

    private static double id_3596(ClientPlayerEntity var0) {
        return var0.getZ();
    }

    public static boolean id_3636(BlockPos var0, Cls_801 var1, Cls_670 var2, Cls_526 var3, int var4, boolean var5) {
        return id_3634(var0, var1, var2, var3, var4, var5, true);
    }

    public static float[] id_3637(BlockPos var0, Cls_670 var1, boolean var2) {
        BlockHitResult var3 = id_3587(var0, var1, var2);
        return var3 != null ? Cls_784(var3.getPos()) : null;
    }

    private static String id_3635(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft((var1 ^ var3 ^ 1971701509) + id_3577 ^ Integer.reverse(var2 + var5 * -835656521), 25) - id_3578);
        }

        return new String(var4);
    }

    public static float[] id_3626(Vec3d var0) {
        return id_1224(id_2172(mc.player), var0);
    }

    private static boolean id_3599() {
        return Cls_834.id_0025();
    }

    private static boolean id_3610(BlockState var0) {
        return var0.isSolid();
    }

    public static boolean id_3586(BlockPos var0, Cls_670 var1, boolean var2, boolean var3) {
        BlockHitResult var4 = id_3587(var0, var1, var2);
        if (var4 != null && mc.world != null && mc.interactionManager != null && mc.player != null) {
            boolean var5 = id_3509(mc.world.getBlockState(var4.getBlockPos()).getBlock()) && !mc.player.isSneaking();
            if (var5) {
                mc.player.networkHandler.sendPacket(new ClientCommandC2SPacket(mc.player, Mode.PRESS_SHIFT_KEY));
            }

            float[] var6 = Cls_784(var4.getPos());
            mc.player
                .networkHandler
                .sendPacket(
                    new Full(
                        mc.player.getX(),
                        mc.player.getY(),
                        mc.player.getZ(),
                        var6[0],
                        var6[1],
                        mc.player.isOnGround(),
                        mc.player.horizontalCollision
                    )
                );
            id_3583(seq -> id_3622(var4, seq));
            id_3574.put(var0, System.currentTimeMillis());
            if (var5) {
                mc.player.networkHandler.sendPacket(new ClientCommandC2SPacket(mc.player, Mode.RELEASE_SHIFT_KEY));
            }

            if (var3) {
                mc.player.swingHand(Hand.MAIN_HAND);
            }

            return true;
        } else {
            return false;
        }
    }
}
