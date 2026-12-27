package us.m0vy.moondlc.m0vyguard;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.stream.Collectors;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Blocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.block.BlockState;
import net.minecraft.network.packet.s2c.play.SignEditorOpenS2CPacket;
import net.minecraft.network.packet.c2s.play.UpdateSignC2SPacket;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.registry.Registries;
import us.movy.moondlc.Moondlc;

@ModuleInfo(name = "Auto Web", category = ModuleCategory.COMBAT, desc = "Automatically places webs on targets")
public class AutoWebModule extends AbstractBlockPlaceModule {
    private static AutoWebModule autoWebModule = new AutoWebModule();
    public final BooleanSetting legs = new BooleanSetting(this, "Legs").defaultValue(true);
    public final BooleanSetting head = new BooleanSetting(this, "Head").defaultValue(true);
    public final BooleanSetting surround = new BooleanSetting(this, "Surround").defaultValue(false);
    public final BooleanSetting upperSurround = new BooleanSetting(this, "Upper Surround").defaultValue(false);
    public final BooleanSetting webPredict = new BooleanSetting(this, "Web Predict").defaultValue(false);
    public final SliderSetting predictTicks = new SliderSetting(this, "Predict Ticks", this::Cls_646)
        .min(0.0F)
        .max(10.0F)
        .step(0.1F)
        .defaultValue(2.0F);
    public final BooleanSetting integrateWithTrap = new BooleanSetting(this, "Integrate With Trap").defaultValue(false);
    public final BooleanSetting autoSign = new BooleanSetting(this, "Auto Sign").defaultValue(false);
    public boolean id_4317 = false;
    public final List<BlockPos> poses = new CopyOnWriteArrayList<>();
    private final EventListener<TickEvent> tickListener = new AutoWebTickListener(this);
    private final EventListener<PacketReceiveEvent> packetReceiveListener2 = this::onPacketReceive2;
    private static final int id_2540 = -756450964;
    private static final int id_9808 = -6762184;

    private AutoWebModule() {
        List settings = this.getSettings();
        settings.remove(this.alternativeBlock);
        settings.remove(this.alternativeBlocks);
    }

    @Override
    public void onDisable() {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        this.id_4317 = false;
        this.poses.clear();
        super.onDisable();
    }

    private int id_5467(double var1, boolean var3) {
        if (var3) {
            return var1 <= 0.3 ? 1 : 0;
        } else {
            return var1 >= 0.7 ? 1 : 0;
        }
    }

    private BlockPos computePos(Vec3d pos) {
        double var2 = pos.getY() - Math.floor(pos.getY()) > 0.8
            ? Math.floor(pos.getY()) + 1.0
            : Math.floor(pos.getY());
        return new BlockPos(MathHelper.floor(pos.getX()), (int)var2, MathHelper.floor(pos.getZ()));
    }

    private BlockPos computePos(BlockPos pos, double i, double var4, double i2) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        }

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

    public PlayerEntity getPlayer() {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player != null && client.world != null) {
            AuraModule auraModule = AuraModule.getInstance();
            if (auraModule.isEnabled() && auraModule.getTarget() instanceof PlayerEntity entity && isValidTarget(entity)) {
                double var18 = client.player.squaredDistanceTo(entity);
                double var6 = this.range.getValue() + 1.0;
                if (var18 <= var6 * var6) {
                    return entity;
                }
            }

            PlayerEntity entity22 = null;
            double var19 = 180.0;
            double var20 = this.range.getValue() * this.range.getValue();

            for (PlayerEntity entity2 : client.world.getPlayers()) {
                if (entity2 != client.player && isValidTarget(entity2)) {
                    double var10 = client.player.squaredDistanceTo(entity2);
                    if (var10 <= var20) {
                        double var12 = id_9820(entity2);
                        if (var12 < var19) {
                            var19 = var12;
                            entity22 = entity2;
                        }
                    }
                }
            }

            return entity22;
        } else {
            return null;
        }
    }

    private int id_6535(double var1) {
        int var8 = var1 >= 0.7
            ? 1
            : (var1 <= 0.3 ? -1 : 0);
        if (LauncherSession.getStateCode() == 0) {
            var8 ^= 60627;
        }

        return var8;
    }

    private static BlockPos id_9821(Vec3d pos) {
        double var1 = pos.getY() - Math.floor(pos.getY());
        int var3 = var1 > 0.8
            ? (int)Math.floor(pos.getY()) + 1
            : (int)Math.floor(pos.getY());
        return new BlockPos((int)Math.floor(pos.getX()), var3, (int)Math.floor(pos.getZ()));
    }

    public static AutoWebModule getInstance() {
        return autoWebModule;
    }

    private void onPacketReceive2(PacketReceiveEvent event) {
        if (this.isEnabled() && this.autoSign.isEnabled()) {
            MinecraftClient client = MinecraftClient.getInstance();
            if (client.player != null && client.world != null) {
                if (event.getPacket() instanceof SignEditorOpenS2CPacket packet) {
                    BlockPos pos = packet.getPos();
                    if (this.poses.contains(pos)) {
                        this.poses.remove(pos);
                        client.player.networkHandler.sendPacket(new UpdateSignC2SPacket(pos, true, "§bMoondlc", "§cDestroy", "", ""));
                        event.cancel();
                    }
                }
            }
        }
    }

    public static boolean isReplaceable() {
        if (!autoWebModule.isEnabled()) {
            return false;
        }

        PlayerEntity entity = autoWebModule.getPlayer();
        if (entity == null) {
            return false;
        }

        ArrayList<BlockPos> poses = new ArrayList<>();
        ArrayList<BlockPos> poses2 = new ArrayList<>();
        autoWebModule.id_9826(entity, poses, poses2);
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.world == null) {
            return false;
        }

        List<BlockPos> distinct = poses.stream().distinct().filter(varP -> client.world.getBlockState(varP).isReplaceable()).collect(Collectors.toList());
        List<BlockPos> distinct2 = poses2.stream().distinct().filter(varP -> client.world.getBlockState(varP).isReplaceable()).collect(Collectors.toList());
        List<BlockPos> poses3 = autoWebModule.computePoses(entity, distinct);
        List<BlockPos> poses4 = autoWebModule.computePoses(entity, distinct2);
        return !poses3.isEmpty() || !poses4.isEmpty();
    }

    private List<BlockPos> findPoses(Vec3d pos) {
        ArrayList<BlockPos> poses = new ArrayList<>();
        double var3 = pos.getX() - Math.floor(pos.getX());
        double var5 = pos.getZ() - Math.floor(pos.getZ());
        int var7 = this.id_6535(var3);
        int var8 = this.id_6535(var5);
        BlockPos pos2 = this.computePos(pos);
        poses.add(pos2);

        for (int i = 0; i <= Math.abs(var7); i++) {
            for (int j = 0; j <= Math.abs(var8); j++) {
                int var12 = i * var7;
                int var13 = j * var8;
                poses.add(pos2.add(var12, 0, var13));
            }
        }

        return poses.stream().distinct().toList();
    }

    public void id_9826(PlayerEntity entity, List<BlockPos> poses3, List<BlockPos> poses22) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player != null && client.world != null) {
            Vec3d pos = entity.getPos();
            boolean var6 = this.id_4434(entity);
            if (entity != client.player && this.webPredict.isEnabled() && !var6) {
                pos = PredictionUtil.computePosition(entity, this.predictTicks.getValue());
            }

            ArrayList<BlockPos> poses = new ArrayList<>();
            ArrayList<BlockPos> poses2 = new ArrayList<>();
            if (this.integrateWithTrap.isEnabled()) {
                poses.addAll(this.findPoses(pos));
                poses2.addAll(this.computeDistinct(pos));
            } else {
                BlockPos pos2 = id_9821(pos);
                poses.add(pos2);
                poses2.add(pos2.north());
                poses2.add(pos2.south());
                poses2.add(pos2.east());
                poses2.add(pos2.west());
            }

            boolean var12 = this.autoSign.isEnabled() && this.findWebSlot() != -1;
            if (var12) {
                for (BlockPos pos2 : poses) {
                    poses22.add(pos2.up());
                }
            } else if (this.head.isEnabled()) {
                for (BlockPos pos2 : poses) {
                    poses3.add(pos2.up());
                }
            }

            if (this.legs.isEnabled()) {
                poses3.addAll(poses);
            }

            if (this.surround.isEnabled()) {
                poses3.addAll(poses2);
            }

            if (this.upperSurround.isEnabled()) {
                for (BlockPos pos2 : poses2) {
                    poses3.add(pos2.up());
                }
            }
        }
    }

    private boolean id_4434(PlayerEntity entity) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.world == null) {
            return false;
        }

        Box boundingBox = entity.getBoundingBox();
        BlockPos blockPos = entity.getBlockPos();

        for (int i = blockPos.getX() - 1; i <= blockPos.getX() + 1; i++) {
            for (int j = blockPos.getY() - 1; j <= blockPos.getY() + 2; j++) {
                for (int k = blockPos.getZ() - 1; k <= blockPos.getZ() + 1; k++) {
                    BlockPos pos = new BlockPos(i, j, k);
                    if (boundingBox.intersects(new Box(pos)) && client.world.getBlockState(pos).getBlock() == Blocks.COBWEB) {
                        return true;
                    }
                }
            }
        }

        return false;
    }

    private List computeDistinct(Vec3d pos) {
        BlockPos pos2 = BlockPos.ofFloored(pos.getX(), pos.getY(), pos.getZ());
        ArrayList list = new ArrayList();
        double var4 = Math.abs(pos.getX()) - Math.floor(Math.abs(pos.getX()));
        double var6 = Math.abs(pos.getZ()) - Math.floor(Math.abs(pos.getZ()));
        int var8 = this.id_5467(var4, false);
        int var9 = this.id_5467(var4, true);
        int var10 = this.id_5467(var6, false);
        int var11 = this.id_5467(var6, true);

        for (int i = 1; i < var8 + 1; i++) {
            list.add(this.computePos(pos2, i, 0.0, 1 + var10));
            list.add(this.computePos(pos2, i, 0.0, -(1 + var11)));
        }

        for (int i = 0; i <= var9; i++) {
            list.add(this.computePos(pos2, -i, 0.0, 1 + var10));
            list.add(this.computePos(pos2, -i, 0.0, -(1 + var11)));
        }

        for (int i = 1; i < var10 + 1; i++) {
            list.add(this.computePos(pos2, 1 + var8, 0.0, i));
            list.add(this.computePos(pos2, -(1 + var9), 0.0, i));
        }

        for (int i = 0; i <= var11; i++) {
            list.add(this.computePos(pos2, 1 + var8, 0.0, -i));
            list.add(this.computePos(pos2, -(1 + var9), 0.0, -i));
        }

        return list.stream().distinct().toList();
    }

    public static boolean id_4451() {
        return autoWebModule != null && autoWebModule.isEnabled() && autoWebModule.id_4317;
    }

    private boolean Cls_646() {
        return !this.webPredict.isEnabled();
    }

    private static boolean isValidTarget(PlayerEntity entity) {
        if (!entity.isAlive() || entity.isSpectator()) {
            int var4 = 0;
            if (LauncherSession.getStateCode() == 0) {
                var4 = 0 ^ '\uC5FE';
            }

            return var4 != 0;
        } else {
            return AntiBotModule.isBot(entity) ? false : !Moondlc.getInstance().getFriendManager().isFriend(entity.getName().getString());
        }
    }

    private static double id_9820(PlayerEntity entity2) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player == null) {
            return 360.0;
        }

        Vec3d eyePos = client.player.getEyePos();
        double var3 = entity2.getX() - eyePos.x;
        double var5 = entity2.getY() + entity2.getBoundingBox().getLengthY() / 2.0 - eyePos.y;
        double var7 = entity2.getZ() - eyePos.z;
        double var9 = Math.sqrt(var3 * var3 + var7 * var7);
        float var11 = (float)Math.toDegrees(Math.atan2(var7, var3)) - 90.0F;
        float var12 = (float)(-Math.toDegrees(Math.atan2(var5, var9)));
        float var13 = Math.abs(id_9836(client.player.getYaw() - var11));
        float var14 = Math.abs(client.player.getPitch() - var12);
        return Math.sqrt(var13 * var13 + var14 * var14);
    }

    private static float id_9836(float var0) {
        float var1 = 0.0F;

        var1 = var0 % 360.0F;
        if (var1 >= 180.0F) {
            var1 -= 360.0F;
        }

        if (var1 < -180.0F) {
            var1 += 360.0F;
        }

        return var1;
    }

    public List<BlockPos> computePoses(PlayerEntity entity, List<BlockPos> distinct) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player != null && client.world != null) {
            AutoTrapModule autoTrapModule = AutoTrapModule.getInstance();
            if (autoTrapModule.isEnabled() && !autoTrapModule.throughWalls.isEnabled()) {
                List<BlockPos> poses2 = (List<BlockPos>)autoTrapModule.computePoses(entity);
                if (poses2.isEmpty()) {
                    return distinct;
                }

                ArrayList<BlockPos> poses = new ArrayList<>();
                Vec3d eyePos = client.player.getEyePos();

                for (BlockPos pos : distinct) {
                    boolean var10 = false;

                    for (BlockPos pos2 : poses2) {
                        if (client.world.getBlockState(pos2).isReplaceable() && this.id_9841(eyePos, pos2.toCenterPos(), pos)) {
                            var10 = true;
                            break;
                        }
                    }

                    if (!var10) {
                        poses.add(pos);
                    }
                }

                return poses;
            } else {
                return distinct;
            }
        } else {
            return distinct;
        }
    }

    public int findWebSlot() {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player == null) {
            return -1;
        }

        for (int i = 0; i < 9; i++) {
            ItemStack stack = client.player.getInventory().getStack(i);
            if (!stack.isEmpty()) {
                Item item = stack.getItem();
                String path = Registries.ITEM.getId(item).getPath();
                if (path.contains("sign") && !path.contains("hanging")) {
                    return i;
                }
            }
        }

        return -1;
    }

    private boolean id_9841(Vec3d eyePos, Vec3d vec, BlockPos pos) {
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
}
