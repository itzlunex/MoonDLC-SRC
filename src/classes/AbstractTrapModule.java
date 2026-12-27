package us.m0vy.moondlc.m0vyguard;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.block.Blocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.block.AbstractSignBlock;
import net.minecraft.block.BlockState;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.client.network.ClientPlayerEntity;

public abstract class AbstractTrapModule extends AbstractBlockPlaceModule {
    public final BlockListSetting blocks = new BlockListSetting(this, "Blocks").findBlockListSetting(Blocks.OBSIDIAN);
    public final BooleanSetting onlyStanding = new BooleanSetting(this, "Only Standing").defaultValue(true);
    public final ModeSetting trapMode = new ModeSetting(this, "Trap Mode");
    public final ModeOption full = new ModeOption(this.trapMode, "Full");
    public final ModeOption legs = new ModeOption(this.trapMode, "Legs");
    public final ModeOption head = new ModeOption(this.trapMode, "Head");
    public final BooleanSetting trapPredict = new BooleanSetting(this, "Trap Predict").defaultValue(false);
    public final SliderSetting predictTicks = new SliderSetting(this, "Predict Ticks", this::Cls_646)
        .min(0.0F)
        .max(10.0F)
        .step(0.1F)
        .defaultValue(2.0F);
    public final BooleanSetting predictSort = new BooleanSetting(this, "Predict Sort", this::id_3399).defaultValue(true);
    private static final int id_8985 = -367395590;
    private static final int id_10035 = -2116397661;

    public AbstractTrapModule() {
        List settings = this.getSettings();
        if (settings.contains(this.blocks) && settings.contains(this.alternativeBlock) && settings.contains(this.alternativeBlocks)) {
            settings.remove(this.alternativeBlock);
            settings.remove(this.alternativeBlocks);
            int var2 = settings.indexOf(this.blocks);
            if (var2 != -1) {
                settings.add(var2 + 1, this.alternativeBlock);
                settings.add(var2 + 2, this.alternativeBlocks);
            }
        }
    }

    public boolean id_10038(PlayerEntity entity) {
        List distinct = this.computePoses(entity);
        return !distinct.isEmpty() ? this.placeBlocks(distinct, this.blocks.getBlocks()) : false;
    }

    private List<BlockPos> findPoses(Vec3d pos) {
        ArrayList<BlockPos> poses = new ArrayList<>();
        List<BlockPos> poses2 = this.id_5989(pos);
        List<BlockPos> poses3 = this.computeDistinct(pos);

        for (BlockPos pos2 : poses2) {
            poses.add(pos2.down());
        }

        if (this.trapMode.isSelected("Full") || this.trapMode.isSelected("Legs")) {
            poses.addAll(poses3);
        }

        if (this.trapMode.isSelected("Full") || this.trapMode.isSelected("Head")) {
            for (BlockPos pos2 : poses3) {
                poses.add(pos2.up());
            }
        }

        for (BlockPos pos2 : poses2) {
            poses.add(pos2.up(2));
        }

        return poses.stream().distinct().toList();
    }

    public List getBlocks() {
        return this.blocks.getBlocks();
    }

    private boolean id_3399() {
        if (LauncherSession.isTampered()) {
            throw null;
        } else {
            return !this.trapPredict.isEnabled();
        }
    }

    public List computePoses(PlayerEntity entity) {
        MinecraftClient client = MinecraftClient.getInstance();
        ClientPlayerEntity player = client.player;
        ArrayList<BlockPos> poses = new ArrayList<>();
        if (player != null && client.world != null) {
            if (entity == player && player.isOnGround() && this.onlyStanding.isEnabled()) {
                return poses;
            }

            Box boundingBox = entity.getBoundingBox();
            if (!entity.isOnGround()) {
                entity.setBoundingBox(new Box(boundingBox.minX, boundingBox.minY, boundingBox.minZ, boundingBox.maxX, boundingBox.maxY - 0.5, boundingBox.maxZ));
            }

            Vec3d pos = entity.getPos();
            if (entity != player && this.trapPredict.isEnabled()) {
                pos = PredictionUtil.computePosition(entity, this.predictTicks.getValue());
            }

            poses.addAll(this.findPoses(pos));
            if (entity == player) {
                double[] coords = PredictionUtil.id_5530(player, 0.5F);
                poses.sort(new BlockOrderComparator(coords));
            } else if (entity != player && this.trapPredict.isEnabled() && this.predictSort.isEnabled()) {
                double x = entity.getX() - entity.prevX;
                double z = entity.getZ() - entity.prevZ;
                Vec3d position = new Vec3d(x, 0.0, z);
                if (position.lengthSquared() > 1.0E-5) {
                    poses.sort(new TrapPositionComparator(entity.getPos(), position.normalize()));
                } else {
                    poses.sort(new BlockDistanceComparator());
                }
            } else {
                poses.sort(new BlockDistanceComparator());
            }

            List<BlockPos> poses2 = this.computePoses(entity, pos);
            HashSet set = new HashSet();
            this.id_10043(poses, entity, pos, set, poses2);
            Vec3d eyePos = client.player.getEyePos();

            for (BlockPos pos2 : poses) {
                for (BlockPos pos3 : poses2) {
                    if (this.id_4802(eyePos, pos2.toCenterPos(), pos3)) {
                        set.add(pos2);
                        break;
                    }
                }
            }

            if (!set.isEmpty()) {
                ArrayList list = new ArrayList();
                ArrayList list2 = new ArrayList();

                for (BlockPos pos2 : poses) {
                    if (set.contains(pos2)) {
                        list.add(pos2);
                    } else {
                        list2.add(pos2);
                    }
                }

                poses.clear();
                poses.addAll(list);
                poses.addAll(list2);
            }

            if (!entity.isOnGround()) {
                entity.setBoundingBox(boundingBox);
            }

            return poses;
        } else {
            return poses;
        }
    }

    private BlockPos computePos(Vec3d pos) {
        if (LauncherSession.isTampered()) {
            throw null;
        }

        double var2 = pos.getY() - Math.floor(pos.getY()) > 0.8
            ? Math.floor(pos.getY()) + 1.0
            : Math.floor(pos.getY());
        return new BlockPos(MathHelper.floor(pos.getX()), (int)var2, MathHelper.floor(pos.getZ()));
    }

    private List<BlockPos> computeDistinct(Vec3d pos) {
        BlockPos pos2 = BlockPos.ofFloored(pos.getX(), pos.getY(), pos.getZ());
        ArrayList<BlockPos> poses = new ArrayList<>();
        double var4 = Math.abs(pos.getX()) - Math.floor(Math.abs(pos.getX()));
        double var6 = Math.abs(pos.getZ()) - Math.floor(Math.abs(pos.getZ()));
        int var8 = this.id_9125(var4, false);
        int var9 = this.id_9125(var4, true);
        int var10 = this.id_9125(var6, false);
        int var11 = this.id_9125(var6, true);

        for (int i = 1; i < var8 + 1; i++) {
            poses.add(this.computePos(pos2, i, 0.0, 1 + var10));
            poses.add(this.computePos(pos2, i, 0.0, -(1 + var11)));
        }

        for (int i = 0; i <= var9; i++) {
            poses.add(this.computePos(pos2, -i, 0.0, 1 + var10));
            poses.add(this.computePos(pos2, -i, 0.0, -(1 + var11)));
        }

        for (int i = 1; i < var10 + 1; i++) {
            poses.add(this.computePos(pos2, 1 + var8, 0.0, i));
            poses.add(this.computePos(pos2, -(1 + var9), 0.0, i));
        }

        for (int i = 0; i <= var11; i++) {
            poses.add(this.computePos(pos2, 1 + var8, 0.0, -i));
            poses.add(this.computePos(pos2, -(1 + var9), 0.0, -i));
        }

        return poses.stream().distinct().toList();
    }

    private int id_9125(double var1, boolean var3) {
        if (LauncherSession.isTampered()) {
            throw null;
        } else if (var3) {
            return var1 <= 0.3 ? 1 : 0;
        } else {
            return var1 >= 0.7 ? 1 : 0;
        }
    }

    private List<BlockPos> id_5989(Vec3d pos) {
        ArrayList<BlockPos> poses = new ArrayList<>();
        double var3 = pos.getX() - Math.floor(pos.getX());
        double var5 = pos.getZ() - Math.floor(pos.getZ());
        int edgeOffset = this.getEdgeOffset(var3);
        int edgeOffset2 = this.getEdgeOffset(var5);
        BlockPos pos2 = this.computePos(pos);
        poses.add(pos2);

        for (int i = 0; i <= Math.abs(edgeOffset); i++) {
            for (int j = 0; j <= Math.abs(edgeOffset2); j++) {
                int var12 = i * edgeOffset;
                int var13 = j * edgeOffset2;
                poses.add(pos2.add(var12, 0, var13));
            }
        }

        return poses.stream().distinct().toList();
    }

    private int getEdgeOffset(double var1) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        } else {
            return var1 >= 0.7
                ? 1
                : (var1 <= 0.3 ? -1 : 0);
        }
    }

    private static int id_10051(Vec3d eyePos2, BlockPos map2, Direction a, Direction b) {
        double var4 = eyePos2.squaredDistanceTo(map2.offset(a).toCenterPos());
        double var6 = eyePos2.squaredDistanceTo(map2.offset(b).toCenterPos());
        return Double.compare(var6, var4);
    }

    private static int id_10052(Vec3d eyePos, BlockPos a, BlockPos b) {
        double var3 = eyePos.squaredDistanceTo(a.toCenterPos());
        double var5 = eyePos.squaredDistanceTo(b.toCenterPos());
        return Double.compare(var5, var3);
    }

    private void id_10043(List<BlockPos> poses2, PlayerEntity entity, Vec3d pos2, HashSet set4, List<BlockPos> poses3) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.world != null && client.player != null) {
            ArrayList<BlockPos> poses = new ArrayList<>();
            double y = pos2.getY();
            double var10 = y - Math.floor(y);
            int var12 = (int)(var10 > 0.8 ? Math.floor(y) + 1.0 : Math.floor(y)) + 2;

            for (BlockPos pos : poses2) {
                if (pos.getY() >= var12) {
                    poses.add(pos);
                }
            }

            if (!poses.isEmpty()) {
                Vec3d eyePos = client.player.getEyePos();
                poses.sort((a, b) -> id_10052(eyePos, a, b));
                HashSet set = new HashSet();
                BlockPos pos3 = BlockPos.ofFloored(pos2.getX(), pos2.getY(), pos2.getZ());
                byte var16 = 6;

                for (int i = -var16; i <= var16; i++) {
                    for (int j = -3; j <= 4; j++) {
                        for (int k = -var16; k <= var16; k++) {
                            BlockPos pos = pos3.add(i, j, k);
                            BlockState blockState = client.world.getBlockState(pos);
                            boolean var22 = blockState.getBlock() instanceof AbstractSignBlock
                                || blockState.getBlock().getClass().getSimpleName().contains("SignBlock")
                                || blockState.getBlock().getClass().getSimpleName().contains("Sign");
                            if (!blockState.isAir() && !blockState.isReplaceable() && !var22) {
                                set.add(pos);
                            }
                        }
                    }
                }

                HashSet set2 = new HashSet(poses2);

                boolean var40;
                do {
                    var40 = false;

                    for (BlockPos pos : poses2) {
                        if (!set.contains(pos)) {
                            for (Direction direction : Direction.values()) {
                                BlockPos pos4 = pos.offset(direction);
                                if (set.contains(pos4)) {
                                    set.add(pos);
                                    var40 = true;
                                    break;
                                }
                            }
                        }
                    }
                } while (var40);

                ArrayList list = new ArrayList();

                for (BlockPos pos4 : poses) {
                    if (!set.contains(pos4)) {
                        LinkedList list2 = new LinkedList();
                        HashMap map = new HashMap();
                        HashSet set3 = new HashSet();
                        list2.add(pos4);
                        set3.add(pos4);
                        BlockPos map3 = null;

                        while (!list2.isEmpty()) {
                            BlockPos map2 = (BlockPos)list2.poll();
                            if (set.contains(map2)) {
                                map3 = map2;
                                break;
                            }

                            Direction[] directions = (Direction[])Direction.values().clone();
                            Vec3d eyePos2 = client.player.getEyePos();
                            Arrays.sort(directions, (a, b) -> id_10051(eyePos2, map2, a, b));

                            for (Direction direction : directions) {
                                BlockPos pos = map2.offset(direction);
                                if (!set3.contains(pos) && !this.isSpectator(pos)) {
                                    double var34 = client.player.getEyePos().squaredDistanceTo(pos.toCenterPos());
                                    if (!(var34 > this.range.getValue() * this.range.getValue())) {
                                        boolean var36 = client.world.getBlockState(pos).isAir() || client.world.getBlockState(pos).isReplaceable();
                                        boolean var37 = set2.contains(pos) || list.contains(pos);
                                        if (var36 || var37) {
                                            set3.add(pos);
                                            map.put(pos, map2);
                                            list2.add(pos);
                                        }
                                    }
                                }
                            }
                        }

                        if (map3 != null) {
                            boolean var53 = false;

                            for (BlockPos pos : poses3) {
                                if (this.id_4802(eyePos, pos4.toCenterPos(), pos)) {
                                    var53 = true;
                                    break;
                                }
                            }

                            for (BlockPos map2 = map3; map2 != null; map2 = (BlockPos)map.get(map2)) {
                                if (var53) {
                                    set4.add(map2);
                                }

                                if (!set2.contains(map2) && !list.contains(map2) && !set.contains(map2)) {
                                    list.add(map2);
                                }

                                set.add(map2);
                            }
                        }
                    }
                }

                poses2.addAll(list);
            }
        }
    }

    private BlockPos computePos(BlockPos pos, double i, double var4, double i2) {
        if (pos.getX() < 0) {
            i = -i;
        }

        if (pos.getY() < 0) {
            var4 = -var4;
        }

        if (pos.getZ() < 0) {
            i2 = -i2;
        }

        return pos.add((int)i, (int)var4, (int)i2);
    }

    private boolean isSpectator(BlockPos pos) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.world == null) {
            return false;
        }

        Box box = new Box(pos);

        for (PlayerEntity player : getPlayers(client.world)) {
            if (!player.isSpectator() && player.isAlive() && box.intersects(player.getBoundingBox())) {
                return true;
            }
        }

        return false;
    }

    private List<BlockPos> computePoses(PlayerEntity entity, Vec3d pos2) {
        ArrayList<BlockPos> poses = new ArrayList<>();
        AutoWebModule autoWebModule = AutoWebModule.getInstance();
        if (!autoWebModule.isEnabled()) {
            return poses;
        }

        ArrayList<BlockPos> poses2 = new ArrayList<>();
        ArrayList<BlockPos> poses3 = new ArrayList<>();
        if (autoWebModule.integrateWithTrap.isEnabled()) {
            poses2.addAll(this.id_5989(pos2));
            poses3.addAll(this.computeDistinct(pos2));
        } else {
            double var7 = pos2.getY() - Math.floor(pos2.getY());
            int var9 = var7 > 0.8 ? (int)Math.floor(pos2.getY()) + 1 : (int)Math.floor(pos2.getY());
            BlockPos pos = new BlockPos((int)Math.floor(pos2.getX()), var9, (int)Math.floor(pos2.getZ()));
            poses2.add(pos);
            poses3.add(pos.north());
            poses3.add(pos.south());
            poses3.add(pos.east());
            poses3.add(pos.west());
        }

        boolean autoSign = autoWebModule.autoSign.isEnabled();
        if (autoSign) {
            for (BlockPos pos : poses2) {
                poses.add(pos.up());
            }
        } else if (autoWebModule.head.isEnabled()) {
            for (BlockPos pos : poses2) {
                poses.add(pos.up());
            }
        }

        if (autoWebModule.legs.isEnabled()) {
            poses.addAll(poses2);
        }

        if (autoWebModule.surround.isEnabled()) {
            poses.addAll(poses3);
        }

        if (autoWebModule.upperSurround.isEnabled()) {
            for (BlockPos pos : poses3) {
                poses.add(pos.up());
            }
        }

        return poses.stream().distinct().toList();
    }

    private boolean id_4802(Vec3d eyePos, Vec3d vec, BlockPos pos) {
        double var4 = vec.x - eyePos.x;
        double var6 = vec.y - eyePos.y;
        double var8 = vec.z - eyePos.z;
        double var10 = eyePos.distanceTo(vec);
        int var12 = (int)Math.ceil(var10 * 10.0);

        for (int i = 0; i <= var12; i++) {
            double var14 = (double)i / var12;
            double var16 = eyePos.x + var4 * var14;
            double var18 = eyePos.y + var6 * var14;
            double var20 = eyePos.z + var8 * var14;
            if (Math.floor(var16) == pos.getX() && Math.floor(var18) == pos.getY() && Math.floor(var20) == pos.getZ()) {
                return true;
            }
        }

        return false;
    }

    private boolean Cls_646() {
        int var5 = !this.trapPredict.isEnabled() ? 1 : 0;
        if (LauncherSession.getStateCode() == 0) {
            var5 ^= 13602;
        }

        return var5 != 0;
    }

    private static List<? extends PlayerEntity> getPlayers(ClientWorld world) {
        return world.getPlayers();
    }
}
