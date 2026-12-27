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

public final class BlockPlaceUtil {
    private static MinecraftClient mc = MinecraftClient.getInstance();
    private static List list = new java.util.concurrent.CopyOnWriteArrayList<>();
    public static Map<BlockPos, Long> recentPlacements = new java.util.concurrent.ConcurrentHashMap<>();
    public static float[] id_3123 = new float[0];
    public static Boolean id_3575;
    public static Float overrideYaw;
    private static final int id_3577 = 1546094096;
    private static final int id_3578 = -569734110;

    public static void reset() {
        id_3123 = null;
        id_3575 = null;
        overrideYaw = null;
    }

    public static boolean id_3582(BlockPos pos, BlockHitResult blockHitResult, boolean var2) {
        if (blockHitResult != null && mc.world != null && mc.interactionManager != null && mc.player != null) {
            BlockState blockState = mc.world.getBlockState(blockHitResult.getBlockPos());
            if ((blockState.isAir() || blockState.isLiquid()) && !recentPlacements.containsKey(blockHitResult.getBlockPos())) {
                return false;
            }

            boolean var4 = isInteractableBlock(mc.world.getBlockState(blockHitResult.getBlockPos()).getBlock()) && !mc.player.isSneaking();
            if (var4) {
                mc.player.networkHandler.sendPacket(new ClientCommandC2SPacket(mc.player, Mode.PRESS_SHIFT_KEY));
            }

            sendSequencedPacket(seq -> createPacket(blockHitResult, seq));
            recentPlacements.put(pos, System.currentTimeMillis());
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

    public static float[] calculateRotations(Vec3d position, Vec3d pos) {
        double var2 = pos.x - position.x;
        double var4 = (pos.y - position.y) * -1.0;
        double var6 = pos.z - position.z;
        double var8 = MathHelper.sqrt((float)(var2 * var2 + var6 * var6));
        float var10 = (float)MathHelper.wrapDegrees(Math.toDegrees(Math.atan2(var6, var2)) - 90.0);
        float var11 = (float)MathHelper.clamp(MathHelper.wrapDegrees(Math.toDegrees(Math.atan2(var4, var8))), -90.0, 90.0);
        float var12 = MathHelper.wrapDegrees(var10 - mc.player.getYaw());
        var10 = mc.player.getYaw() + var12;
        return new float[]{var10, var11};
    }

    public static boolean id_3585(BlockPos pos, RaycastMode raycastMode, boolean var2) {
        return id_3586(pos, raycastMode, var2, true);
    }

    public static boolean Cls_309(BlockPos pos, RaycastMode raycastMode, boolean var2) {
        BlockHitResult blockHitResult = computeBlockHitResult(pos, raycastMode, var2);
        if (blockHitResult != null && mc.world != null && mc.interactionManager != null && mc.player != null) {
            boolean var4 = isInteractableBlock(mc.world.getBlockState(blockHitResult.getBlockPos()).getBlock()) && !mc.player.isSneaking();
            if (var4) {
                SequencedPacketUtil.sendPacketSilently(new ClientCommandC2SPacket(mc.player, Mode.PRESS_SHIFT_KEY));
            }

            SequencedPacketUtil.sendSequenced(seq -> id_3588(blockHitResult, seq));
            recentPlacements.put(pos, System.currentTimeMillis());
            SequencedPacketUtil.sendPacketSilently(new HandSwingC2SPacket(Hand.MAIN_HAND));
            if (var4) {
                SequencedPacketUtil.sendPacketSilently(new ClientCommandC2SPacket(mc.player, Mode.RELEASE_SHIFT_KEY));
            }

            return true;
        } else {
            return false;
        }
    }

    // $VF: Unable to simplify switch on enum
    // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
    private static Box computeBox(Direction side) {
        return switch (side) {
            case UP -> new Box(0.15000000596046448, 1.0, 0.15000000596046448, 0.8500000238418579, 1.0, 0.8500000238418579);
            case DOWN -> new Box(0.15000000596046448, 0.0, 0.15000000596046448, 0.8500000238418579, 0.0, 0.8500000238418579);
            case EAST -> new Box(1.0, 0.15000000596046448, 0.15000000596046448, 1.0, 0.8500000238418579, 0.8500000238418579);
            case WEST -> new Box(0.0, 0.15000000596046448, 0.15000000596046448, 0.0, 0.8500000238418579, 0.8500000238418579);
            case NORTH -> new Box(0.15000000596046448, 0.15000000596046448, 0.0, 0.8500000238418579, 0.8500000238418579, 0.0);
            case SOUTH -> new Box(0.15000000596046448, 0.15000000596046448, 1.0, 0.8500000238418579, 0.8500000238418579, 1.0);
        };
    }

    public static boolean placeBlock(BlockPos pos, InteractResult interactResult, RaycastMode raycastMode, BlockPlaceResult blockPlaceResult) {
        return placeBlock(pos, interactResult, raycastMode, blockPlaceResult, true);
    }

    public static void removeExpiredPlacements() {
        long now = System.currentTimeMillis();
        recentPlacements.entrySet().removeIf(entry -> isReplaceable(now, entry));
    }

    public static float getDistanceTo(Vec3d end) {
        double var1 = 0.0;
        double var3 = 0.0;
        double var5 = 0.0;
        float var7 = 0.0F;

        if (mc.player == null) {
            var7 = 3.4028235E38F;
        } else {
            var1 = end.x - mc.player.getX();
            var3 = end.z - mc.player.getZ();
            var5 = end.y - (mc.player.getY() + mc.player.getEyeHeight(mc.player.getPose()));
            var7 = (float)(var1 * var1 + var3 * var3 + var5 * var5);
        }

        return var7;
    }

    public static Vec3d computePosition(Entity player) {
        if (LauncherSession.isTampered()) {
            throw null;
        } else {
            return player.getPos().add(0.0, player.getEyeHeight(player.getPose()), 0.0);
        }
    }

    public static Vec3d computePosition(Direction side, BlockPos blockPos, float var2, float var3) {
        Box box = computeBox(side);
        double var5 = (box.minX + box.maxX) / 2.0;
        double var7 = (box.minY + box.maxY) / 2.0;
        double var9 = (box.minZ + box.maxZ) / 2.0;
        Vec3d position = new Vec3d(blockPos.getX() + var5, blockPos.getY() + var7, blockPos.getZ() + var9);
        if (!canSeeFace(position, blockPos, side, var2, var3)) {
            return position;
        }

        if (box.maxX - box.minX == 0.0) {
            for (double minY = box.minY; minY < box.maxY; minY += 0.10000000149011612) {
                for (double minZ = box.minZ; minZ < box.maxZ; minZ += 0.10000000149011612) {
                    Vec3d position2 = new Vec3d(blockPos.getX() + box.minX, blockPos.getY() + minY, blockPos.getZ() + minZ);
                    if (!canSeeFace(position2, blockPos, side, var2, var3)) {
                        return position2;
                    }
                }
            }
        }

        if (box.maxY - box.minY == 0.0) {
            for (double minX = box.minX; minX < box.maxX; minX += 0.10000000149011612) {
                for (double minZ = box.minZ; minZ < box.maxZ; minZ += 0.10000000149011612) {
                    Vec3d position2 = new Vec3d(blockPos.getX() + minX, blockPos.getY() + box.minY, blockPos.getZ() + minZ);
                    if (!canSeeFace(position2, blockPos, side, var2, var3)) {
                        return position2;
                    }
                }
            }
        }

        if (box.maxZ - box.minZ == 0.0) {
            for (double minX = box.minX; minX < box.maxX; minX += 0.10000000149011612) {
                for (double minY = box.minY; minY < box.maxY; minY += 0.10000000149011612) {
                    Vec3d position2 = new Vec3d(blockPos.getX() + minX, blockPos.getY() + minY, blockPos.getZ() + box.minZ);
                    if (!canSeeFace(position2, blockPos, side, var2, var3)) {
                        return position2;
                    }
                }
            }
        }

        return null;
    }

    public static void sendSequencedPacket(SequencedPacketCreator sequencedPacketCreator) {
        SequencedPacketUtil.sendSequenced(sequencedPacketCreator);
    }

    public static float[] getRotationsTo(Vec3d pos) {
        return id_3603(computePosition(mc.player), pos);
    }

    public static void updateOverrideYaw(float overrideYaw2, float value) {
        id_3123 = new float[]{
            overrideYaw2, MathHelper.clamp(value, -90.0F, 90.0F)
        };
        overrideYaw = overrideYaw2;
    }

    public static boolean isInteractable(BlockPos pos) {
        if (mc.world == null) {
            return false;
        }

        BlockState blockState = mc.world.getBlockState(pos);
        if (blockState.getBlock() instanceof AbstractSignBlock) {
            return false;
        }

        String simpleName = blockState.getBlock().getClass().getSimpleName();
        if (simpleName.contains("SignBlock") || simpleName.contains("Sign")) {
            return false;
        }

        if (blockState.isSolid()) {
            return true;
        }

        Long recentPlacements2 = (Long)recentPlacements.get(pos);
        if (recentPlacements2 == null) {
            return false;
        }

        long var4 = System.currentTimeMillis() - recentPlacements2;
        if (var4 > 250L) {
            if (mc.world.getBlockState(pos).isReplaceable()) {
                recentPlacements.remove(pos);
            }

            return false;
        } else {
            return true;
        }
    }

    public static BlockHitResult computeBlockHitResult(BlockPos pos, RaycastMode raycastMode, boolean var2) {
        if (mc.world != null && mc.player != null) {
            removeExpiredPlacements();
            if (!var2) {
                for (Entity entity : new ArrayList<Entity>(mc.world.getNonSpectatingEntities(Entity.class, new Box(pos)))) {
                    if (!(entity instanceof ItemEntity) && !(entity instanceof ExperienceOrbEntity)) {
                        return null;
                    }
                }
            }

            if (!mc.world.getBlockState(pos).isReplaceable()) {
                return null;
            }

            if (raycastMode == RaycastMode.id_3611) {
                return BlockRaycastUtil.createMissed(new RaycastContext(computePosition(mc.player), pos.toCenterPos(), ShapeType.COLLIDER, FluidHandling.NONE, mc.player), pos);
            }

            ArrayList list = id_3614(pos);
            Iterator iterator = list.iterator();

            PlaceSide placeSide;
            List list2;
            do {
                if (!iterator.hasNext()) {
                    return null;
                }

                placeSide = (PlaceSide)iterator.next();
                if (raycastMode == RaycastMode.Cls_576) {
                    break;
                }

                list2 = id_3615(pos);
                if (list2.isEmpty()) {
                    return null;
                }
            } while (!list2.contains(placeSide.side));

            BlockHitResult blockHitResult = null;
            if (raycastMode == RaycastMode.id_3617) {
                Vec3d pos2 = computePosition(placeSide.side, placeSide.blockPos, 0.0F, 6.0F);
                if (pos2 != null) {
                    return new BlockHitResult(pos2, placeSide.side, placeSide.blockPos, false);
                }
            } else {
                double var20 = (Math.random() - 0.5) * 0.02;
                double var9 = (Math.random() - 0.5) * 0.02;
                double var11 = (Math.random() - 0.5) * 0.02;
                int x = placeSide.side.getVector().getX();
                int y = placeSide.side.getVector().getY();
                int z = placeSide.side.getVector().getZ();
                Vec3d position = new Vec3d(
                    placeSide.blockPos.getX() + 0.5 + x * 0.5 + (x == 0 ? var20 : 0.0),
                    placeSide.blockPos.getY() + 0.5 + y * 0.5 + (y == 0 ? var9 : 0.0),
                    placeSide.blockPos.getZ() + 0.5 + z * 0.5 + (z == 0 ? var11 : 0.0)
                );
                blockHitResult = new BlockHitResult(position, placeSide.side, placeSide.blockPos, false);
            }

            return blockHitResult;
        } else {
            return null;
        }
    }

    private static Packet createPacket(BlockHitResult blockHitResult, int sequence) {
        return new PlayerInteractBlockC2SPacket(Hand.MAIN_HAND, blockHitResult, sequence);
    }

    public static boolean id_3619(BlockPos pos, RaycastMode raycastMode, boolean var2, boolean var3) {
        BlockHitResult blockHitResult = computeBlockHitResult(pos, raycastMode, var2);
        return id_3582(pos, blockHitResult, var3);
    }

    public static float[] id_3603(Vec3d position, Vec3d pos) {
        double var2 = pos.x - position.x;
        double var4 = (pos.y - position.y) * -1.0;
        double var6 = pos.z - position.z;
        double var8 = MathHelper.sqrt((float)(var2 * var2 + var6 * var6));
        float var10 = (float)MathHelper.wrapDegrees(Math.toDegrees(Math.atan2(var6, var2)) - 90.0);
        float var11 = (float)MathHelper.clamp(MathHelper.wrapDegrees(Math.toDegrees(Math.atan2(var4, var8))), -90.0, 90.0);
        float gcd = MouseSensitivityUtil.getGcd();
        float degrees = var10 - mc.player.getYaw();
        float var14 = var11 - mc.player.getPitch();
        degrees = MathHelper.wrapDegrees(degrees);
        degrees = Math.round(degrees / gcd) * gcd;
        var14 = Math.round(var14 / gcd) * gcd;
        return new float[]{mc.player.getYaw() + degrees, mc.player.getPitch() + var14};
    }

    public static boolean id_3620(BlockPos pos, RaycastMode raycastMode, boolean var2) {
        return id_3619(pos, raycastMode, var2, true);
    }

    public static boolean placeBlock(BlockPos pos, InteractResult interactResult, RaycastMode raycastMode, BlockPlaceResult blockPlaceResult, boolean var4) {
        return placeBlock(pos, interactResult, raycastMode, blockPlaceResult, var4, true);
    }

    private static Packet computePacket(BlockHitResult blockHitResult, int sequence) {
        return new PlayerInteractBlockC2SPacket(Hand.MAIN_HAND, blockHitResult, sequence);
    }

    public static boolean id_3623(BlockPos pos, InteractResult interactResult, RaycastMode raycastMode, BlockPlaceResult blockPlaceResult, int var4, boolean var5, boolean var6, boolean var7) {
        if (mc.player != null && mc.interactionManager != null) {
            int selectedSlot = mc.player.getInventory().selectedSlot;
            if (var4 != -1) {
                boolean var9 = placeBlock(pos, interactResult, raycastMode, blockPlaceResult, var6, var7);

                return var9;
            } else {
                return false;
            }
        } else {
            return false;
        }
    }

    private static Packet id_3624(BlockHitResult blockHitResult, int sequence) {
        return new PlayerInteractBlockC2SPacket(Hand.MAIN_HAND, blockHitResult, sequence);
    }

    public static boolean placeBlock(BlockPos pos, InteractResult interactResult, RaycastMode raycastMode, BlockPlaceResult blockPlaceResult, boolean var4, boolean var5) {
        BlockHitResult hitResult = computeBlockHitResult(pos, raycastMode, var4);
        if (hitResult != null && mc.world != null && mc.interactionManager != null && mc.player != null) {
            boolean sprinting = mc.player.isSprinting();
            boolean var8 = isInteractableBlock(mc.world.getBlockState(hitResult.getBlockPos()).getBlock()) && !mc.player.isSneaking();
            if (interactResult == InteractResult.SILENT_ROTATION) {
                float[] values = calculateRotations(hitResult.getPos());
                float yaw = mc.player.getYaw();
                float pitch = mc.player.getPitch();
                mc.player.setYaw(values[0]);
                mc.player.setPitch(values[1]);
                if (var8) {
                    mc.player.networkHandler.sendPacket(new ClientCommandC2SPacket(mc.player, Mode.PRESS_SHIFT_KEY));
                }

                sendSequencedPacket(seq -> id_3627(hitResult, seq));
                recentPlacements.put(pos, System.currentTimeMillis());
                if (var8) {
                    mc.player.networkHandler.sendPacket(new ClientCommandC2SPacket(mc.player, Mode.RELEASE_SHIFT_KEY));
                }

                mc.player.setYaw(yaw);
                mc.player.setPitch(pitch);
                if (var5) {
                    mc.player.swingHand(Hand.MAIN_HAND);
                }

                return true;
            } else if (interactResult == InteractResult.PACKET_ROTATION) {
                float[] values = getRotationsTo(hitResult.getPos());
                if (sprinting) {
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
                            values[0],
                            values[1],
                            mc.player.isOnGround(),
                            mc.player.horizontalCollision
                        )
                    );
                sendSequencedPacket(seq -> id_3624(hitResult, seq));
                recentPlacements.put(pos, System.currentTimeMillis());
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

                if (sprinting) {
                    mc.player.networkHandler.sendPacket(new ClientCommandC2SPacket(mc.player, Mode.START_SPRINTING));
                }

                if (var5) {
                    mc.player.swingHand(Hand.MAIN_HAND);
                }

                return true;
            } else {
                if (sprinting) {
                    mc.player.networkHandler.sendPacket(new ClientCommandC2SPacket(mc.player, Mode.STOP_SPRINTING));
                }

                if (var8) {
                    mc.player.networkHandler.sendPacket(new ClientCommandC2SPacket(mc.player, Mode.PRESS_SHIFT_KEY));
                }

                float[] values = getRotationsTo(hitResult.getPos());
                switch (interactResult.ordinal()) {
                    case 1:
                        mc.player.networkHandler.sendPacket(new LookAndOnGround(values[0], values[1], mc.player.isOnGround(), mc.player.horizontalCollision));
                    case 0:
                    default:
                        if (blockPlaceResult == BlockPlaceResult.INTERACTION_MANAGER) {
                            mc.interactionManager.interactBlock(mc.player, Hand.MAIN_HAND, hitResult);
                        } else if (blockPlaceResult == BlockPlaceResult.PACKET) {
                            sendSequencedPacket(seq -> id_3631(hitResult, seq));
                        }

                        recentPlacements.put(pos, System.currentTimeMillis());
                        if (var8) {
                            mc.player.networkHandler.sendPacket(new ClientCommandC2SPacket(mc.player, Mode.RELEASE_SHIFT_KEY));
                        }

                        if (sprinting) {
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

    public static boolean id_3632(BlockPos pos, RaycastMode raycastMode, boolean var2) {
        return id_3633(pos, raycastMode, var2) != null;
    }

    private static Packet id_3588(BlockHitResult blockHitResult, int sequence) {
        return new PlayerInteractBlockC2SPacket(Hand.MAIN_HAND, blockHitResult, sequence);
    }

    private static Packet id_3627(BlockHitResult blockHitResult, int sequence) {
        return new PlayerInteractBlockC2SPacket(Hand.MAIN_HAND, blockHitResult, sequence);
    }

    private static Packet id_3631(BlockHitResult blockHitResult, int sequence) {
        return new PlayerInteractBlockC2SPacket(Hand.MAIN_HAND, blockHitResult, sequence);
    }

    public static boolean id_3634(BlockPos pos, InteractResult interactResult, RaycastMode raycastMode, BlockPlaceResult blockPlaceResult, int var4, boolean var5, boolean var6) {
        return id_3623(pos, interactResult, raycastMode, blockPlaceResult, var4, var5, var6, true);
    }

    public static BlockHitResult id_3633(BlockPos pos, RaycastMode raycastMode, boolean var2) {
        removeExpiredPlacements();
        if (recentPlacements.containsKey(pos)) {
            long var3 = System.currentTimeMillis() - (Long)recentPlacements.get(pos);
            if (var3 <= 50L || mc.world == null || !mc.world.getBlockState(pos).isReplaceable()) {
                return null;
            }

            recentPlacements.remove(pos);
        }

        return computeBlockHitResult(pos, raycastMode, var2);
    }

    private static boolean canSeeFace(Vec3d end, BlockPos blockPos, Direction side, float var3, float var4) {
        RaycastContext raycastContext = new RaycastContext(computePosition(mc.player), end, ShapeType.COLLIDER, FluidHandling.NONE, mc.player);
        BlockHitResult blockHitResult = mc.world.raycast(raycastContext);
        float distanceTo = getDistanceTo(end);
        return blockHitResult != null && blockHitResult.getType() == Type.BLOCK && !blockHitResult.getBlockPos().equals(blockPos) && distanceTo > var3 * var3
            ? true
            : distanceTo > var4 * var4;
    }

    public static ArrayList id_3614(BlockPos pos) {
        ArrayList list = new ArrayList();
        if (mc.world == null) {
            return list;
        }

        removeExpiredPlacements();
        if (isInteractable(pos.add(0, -1, 0))) {
            list.add(new PlaceSide(pos.add(0, -1, 0), Direction.UP));
        }

        if (isInteractable(pos.add(0, 1, 0))) {
            list.add(new PlaceSide(pos.add(0, 1, 0), Direction.DOWN));
        }

        if (isInteractable(pos.add(-1, 0, 0))) {
            list.add(new PlaceSide(pos.add(-1, 0, 0), Direction.EAST));
        }

        if (isInteractable(pos.add(1, 0, 0))) {
            list.add(new PlaceSide(pos.add(1, 0, 0), Direction.WEST));
        }

        if (isInteractable(pos.add(0, 0, 1))) {
            list.add(new PlaceSide(pos.add(0, 0, 1), Direction.NORTH));
        }

        if (isInteractable(pos.add(0, 0, -1))) {
            list.add(new PlaceSide(pos.add(0, 0, -1), Direction.SOUTH));
        }

        return list;
    }

    public static List id_3615(BlockPos pos) {
        ArrayList list = new ArrayList();
        if (mc.player == null) {
            return list;
        }

        Vec3d centerPos = pos.toCenterPos();
        Vec3d position = computePosition(mc.player);
        double var4 = position.x - centerPos.add(0.5, 0.0, 0.0).x;
        double var6 = position.x - centerPos.add(-0.5, 0.0, 0.0).x;
        double var8 = position.z - centerPos.add(0.0, 0.0, 0.5).z;
        double var10 = position.z - centerPos.add(0.0, 0.0, -0.5).z;
        double var12 = position.y - centerPos.add(0.0, 0.5, 0.0).y;
        double var14 = position.y - centerPos.add(0.0, -0.5, 0.0).y;
        if (var4 > 0.0 && isInteractable(pos.west())) {
            list.add(Direction.EAST);
        }

        if (var6 < 0.0 && isInteractable(pos.east())) {
            list.add(Direction.WEST);
        }

        if (var8 > 0.0 && isInteractable(pos.north())) {
            list.add(Direction.SOUTH);
        }

        if (var10 < 0.0 && isInteractable(pos.south())) {
            list.add(Direction.NORTH);
        }

        if (var12 < 0.0 && isInteractable(pos.up())) {
            list.add(Direction.DOWN);
        }

        if (var14 > 0.0 && isInteractable(pos.down())) {
            list.add(Direction.UP);
        }

        return list;
    }

    public static boolean isInteractableBlock(Block block) {
        if (list.contains(block)) {
            return true;
        }

        if (block instanceof AbstractSignBlock) {
            return true;
        }

        String simpleName = block.getClass().getSimpleName();
        return simpleName.contains("SignBlock") || simpleName.contains("Sign");
    }

    private static boolean isReplaceable(long now, Entry entry) {
        if (now - (Long)entry.getValue() > 750L) {
            return true;
        } else {
            return mc.world == null ? false : !mc.world.getBlockState((BlockPos)entry.getKey()).isReplaceable();
        }
    }

    public static boolean id_3636(BlockPos pos, InteractResult interactResult, RaycastMode raycastMode, BlockPlaceResult blockPlaceResult, int var4, boolean var5) {
        return id_3634(pos, interactResult, raycastMode, blockPlaceResult, var4, var5, true);
    }

    public static float[] id_3637(BlockPos pos, RaycastMode raycastMode, boolean var2) {
        BlockHitResult blockHitResult = computeBlockHitResult(pos, raycastMode, var2);
        return blockHitResult != null ? getRotationsTo(blockHitResult.getPos()) : null;
    }

    public static float[] calculateRotations(Vec3d pos) {
        return calculateRotations(computePosition(mc.player), pos);
    }

    public static boolean id_3586(BlockPos pos, RaycastMode raycastMode, boolean var2, boolean var3) {
        BlockHitResult blockHitResult = computeBlockHitResult(pos, raycastMode, var2);
        if (blockHitResult != null && mc.world != null && mc.interactionManager != null && mc.player != null) {
            boolean var5 = isInteractableBlock(mc.world.getBlockState(blockHitResult.getBlockPos()).getBlock()) && !mc.player.isSneaking();
            if (var5) {
                mc.player.networkHandler.sendPacket(new ClientCommandC2SPacket(mc.player, Mode.PRESS_SHIFT_KEY));
            }

            float[] values = getRotationsTo(blockHitResult.getPos());
            mc.player
                .networkHandler
                .sendPacket(
                    new Full(
                        mc.player.getX(),
                        mc.player.getY(),
                        mc.player.getZ(),
                        values[0],
                        values[1],
                        mc.player.isOnGround(),
                        mc.player.horizontalCollision
                    )
                );
            sendSequencedPacket(seq -> computePacket(blockHitResult, seq));
            recentPlacements.put(pos, System.currentTimeMillis());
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
