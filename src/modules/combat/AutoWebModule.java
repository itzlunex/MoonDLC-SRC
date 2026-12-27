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

@ModuleInfo(name = "Auto Web", category = ModuleCategory.id_2772, desc = "Automatically places webs on targets")
public class AutoWebModule extends Cls_178 {
    private static AutoWebModule id_9804 = new AutoWebModule();
    public final Cls_214 id_9479 = new Cls_214(this, "Legs").id_0305(true);
    public final Cls_214 Cls_678 = new Cls_214(this, "Head").id_0305(true);
    public final Cls_214 id_2736 = new Cls_214(this, "Surround").id_0305(false);
    public final Cls_214 id_7361 = new Cls_214(this, "Upper Surround").id_0305(false);
    public final Cls_214 id_9805 = new Cls_214(this, "Web Predict").id_0305(false);
    public final Cls_366 id_9806 = new Cls_366(this, "Predict Ticks", this::Cls_646)
        .id_0154(0.0F)
        .id_0155(10.0F)
        .id_0156(0.1F)
        .id_0157(2.0F);
    public final Cls_214 id_9476 = new Cls_214(this, "Integrate With Trap").id_0305(false);
    public final Cls_214 id_0189 = new Cls_214(this, "Auto Sign").id_0305(false);
    public boolean id_4317 = false;
    public final List<BlockPos> id_7939 = new CopyOnWriteArrayList<>();
    private final Cls_255<Cls_024> id_9807 = new Cls_727(this);
    private final Cls_255<Cls_261> id_4958 = this::id_2799;
    private static final int id_2540 = -756450964;
    private static final int id_9808 = -6762184;

    private AutoWebModule() {
        List var1 = this.id_1382();
        var1.remove(this.id_3434);
        var1.remove(this.id_3435);
    }

    @Override
    public void nc() {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        this.id_4317 = false;
        this.id_7939.clear();
        super.nc();
    }

    private int id_5467(double var1, boolean var3) {
        if (var3) {
            return var1 <= 0.3 ? 1 : 0;
        } else {
            return var1 >= 0.7 ? 1 : 0;
        }
    }

    private BlockPos id_9809(Vec3d var1) {
        double var2 = var1.getY() - Math.floor(var1.getY()) > 0.8
            ? Math.floor(var1.getY()) + 1.0
            : Math.floor(var1.getY());
        return new BlockPos(MathHelper.floor(var1.getX()), (int)var2, MathHelper.floor(var1.getZ()));
    }

    private BlockPos id_9814(BlockPos var1, double var2, double var4, double var6) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        if (var1.getX() < 0) {
            var2 = -var2;
        }

        if (var1.getY() < 0) {
            var4 = -var4;
        }

        if (var1.getZ() < 0) {
            var6 = -var6;
        }

        return var1.add((int)var2, (int)var4, (int)var6);
    }

    public PlayerEntity id_9816() {
        MinecraftClient var1 = MinecraftClient.getInstance();
        if (var1.player != null && var1.world != null) {
            AuraModule var2 = AuraModule.id_4217();
            if (var2.id_0007() && var2.id_4673() instanceof PlayerEntity var3 && id_9817(var3)) {
                double var18 = var1.player.squaredDistanceTo(var3);
                double var6 = this.id_3431.id_0175() + 1.0;
                if (var18 <= var6 * var6) {
                    return var3;
                }
            }

            PlayerEntity var17 = null;
            double var19 = 180.0;
            double var20 = this.id_3431.id_0175() * this.id_3431.id_0175();

            for (PlayerEntity var9 : var1.world.getPlayers()) {
                if (var9 != var1.player && id_9817(var9)) {
                    double var10 = var1.player.squaredDistanceTo(var9);
                    if (var10 <= var20) {
                        double var12 = id_9820(var9);
                        if (var12 < var19) {
                            var19 = var12;
                            var17 = var9;
                        }
                    }
                }
            }

            return var17;
        } else {
            return null;
        }
    }

    private int id_6535(double var1) {
        int var8 = var1 >= 0.7
            ? 1
            : (var1 <= 0.3 ? -1 : 0);
        if (Cls_834.id_0661() == 0) {
            var8 ^= 60627;
        }

        return var8;
    }

    private static BlockPos id_9821(Vec3d var0) {
        double var1 = var0.getY() - Math.floor(var0.getY());
        int var3 = var1 > 0.8
            ? (int)Math.floor(var0.getY()) + 1
            : (int)Math.floor(var0.getY());
        return new BlockPos((int)Math.floor(var0.getX()), var3, (int)Math.floor(var0.getZ()));
    }

    public static AutoWebModule id_5046() {
        return id_9804;
    }

    private void id_2799(Cls_261 var1) {
        if (this.id_0007() && this.id_0189.id_0179()) {
            MinecraftClient var2 = MinecraftClient.getInstance();
            if (var2.player != null && var2.world != null) {
                if (var1.id_1704() instanceof SignEditorOpenS2CPacket var3) {
                    BlockPos var8 = var3.getPos();
                    if (this.id_7939.contains(var8)) {
                        this.id_7939.remove(var8);
                        var2.player.networkHandler.sendPacket(new UpdateSignC2SPacket(var8, true, "§bMoondlc", "§cDestroy", "", ""));
                        var1.id_4322();
                    }
                }
            }
        }
    }

    public static boolean id_9825() {
        if (!id_9804.id_0007()) {
            return false;
        }

        PlayerEntity var0 = id_9804.id_9816();
        if (var0 == null) {
            return false;
        }

        ArrayList<BlockPos> var1 = new ArrayList<>();
        ArrayList<BlockPos> var2 = new ArrayList<>();
        id_9804.id_9826(var0, var1, var2);
        MinecraftClient var3 = MinecraftClient.getInstance();
        if (var3.world == null) {
            return false;
        }

        List<BlockPos> var4 = var1.stream().distinct().filter(varP -> var3.world.getBlockState(varP).isReplaceable()).collect(Collectors.toList());
        List<BlockPos> var5 = var2.stream().distinct().filter(varP -> var3.world.getBlockState(varP).isReplaceable()).collect(Collectors.toList());
        List<BlockPos> var6 = id_9804.id_9827(var0, var4);
        List<BlockPos> var7 = id_9804.id_9827(var0, var5);
        return !var6.isEmpty() || !var7.isEmpty();
    }

    private List<BlockPos> id_9828(Vec3d var1) {
        ArrayList<BlockPos> var2 = new ArrayList<>();
        double var3 = var1.getX() - Math.floor(var1.getX());
        double var5 = var1.getZ() - Math.floor(var1.getZ());
        int var7 = this.id_6535(var3);
        int var8 = this.id_6535(var5);
        BlockPos var9 = this.id_9809(var1);
        var2.add(var9);

        for (int var10 = 0; var10 <= Math.abs(var7); var10++) {
            for (int var11 = 0; var11 <= Math.abs(var8); var11++) {
                int var12 = var10 * var7;
                int var13 = var11 * var8;
                var2.add(var9.add(var12, 0, var13));
            }
        }

        return var2.stream().distinct().toList();
    }

    public void id_9826(PlayerEntity var1, List<BlockPos> var2, List<BlockPos> var3) {
        MinecraftClient var4 = MinecraftClient.getInstance();
        if (var4.player != null && var4.world != null) {
            Vec3d var5 = var1.getPos();
            boolean var6 = this.id_4434(var1);
            if (var1 != var4.player && this.id_9805.id_0179() && !var6) {
                var5 = id_1508.id_6502(var1, this.id_9806.id_0175());
            }

            ArrayList<BlockPos> var7 = new ArrayList<>();
            ArrayList<BlockPos> var8 = new ArrayList<>();
            if (this.id_9476.id_0179()) {
                var7.addAll(this.id_9828(var5));
                var8.addAll(this.id_7617(var5));
            } else {
                BlockPos var9 = id_9821(var5);
                var7.add(var9);
                var8.add(var9.north());
                var8.add(var9.south());
                var8.add(var9.east());
                var8.add(var9.west());
            }

            boolean var12 = this.id_0189.id_0179() && this.id_9829() != -1;
            if (var12) {
                for (BlockPos var11 : var7) {
                    var3.add(var11.up());
                }
            } else if (this.Cls_678.id_0179()) {
                for (BlockPos var15 : var7) {
                    var2.add(var15.up());
                }
            }

            if (this.id_9479.id_0179()) {
                var2.addAll(var7);
            }

            if (this.id_2736.id_0179()) {
                var2.addAll(var8);
            }

            if (this.id_7361.id_0179()) {
                for (BlockPos var16 : var8) {
                    var2.add(var16.up());
                }
            }
        }
    }

    private boolean id_4434(PlayerEntity var1) {
        MinecraftClient var2 = MinecraftClient.getInstance();
        if (var2.world == null) {
            return false;
        }

        Box var3 = var1.getBoundingBox();
        BlockPos var4 = var1.getBlockPos();

        for (int var5 = var4.getX() - 1; var5 <= var4.getX() + 1; var5++) {
            for (int var6 = var4.getY() - 1; var6 <= var4.getY() + 2; var6++) {
                for (int var7 = var4.getZ() - 1; var7 <= var4.getZ() + 1; var7++) {
                    BlockPos var8 = new BlockPos(var5, var6, var7);
                    if (var3.intersects(new Box(var8)) && var2.world.getBlockState(var8).getBlock() == Blocks.COBWEB) {
                        return true;
                    }
                }
            }
        }

        return false;
    }

    private List id_7617(Vec3d var1) {
        BlockPos var2 = BlockPos.ofFloored(var1.getX(), var1.getY(), var1.getZ());
        ArrayList var3 = new ArrayList();
        double var4 = Math.abs(var1.getX()) - Math.floor(Math.abs(var1.getX()));
        double var6 = Math.abs(var1.getZ()) - Math.floor(Math.abs(var1.getZ()));
        int var8 = this.id_5467(var4, false);
        int var9 = this.id_5467(var4, true);
        int var10 = this.id_5467(var6, false);
        int var11 = this.id_5467(var6, true);

        for (int var12 = 1; var12 < var8 + 1; var12++) {
            var3.add(this.id_9814(var2, var12, 0.0, 1 + var10));
            var3.add(this.id_9814(var2, var12, 0.0, -(1 + var11)));
        }

        for (int var13 = 0; var13 <= var9; var13++) {
            var3.add(this.id_9814(var2, -var13, 0.0, 1 + var10));
            var3.add(this.id_9814(var2, -var13, 0.0, -(1 + var11)));
        }

        for (int var14 = 1; var14 < var10 + 1; var14++) {
            var3.add(this.id_9814(var2, 1 + var8, 0.0, var14));
            var3.add(this.id_9814(var2, -(1 + var9), 0.0, var14));
        }

        for (int var15 = 0; var15 <= var11; var15++) {
            var3.add(this.id_9814(var2, 1 + var8, 0.0, -var15));
            var3.add(this.id_9814(var2, -(1 + var9), 0.0, -var15));
        }

        return var3.stream().distinct().toList();
    }

    public static boolean id_4451() {
        return id_9804 != null && id_9804.id_0007() && id_9804.id_4317;
    }

    private boolean Cls_646() {
        return !this.id_9805.id_0179();
    }

    private static boolean id_9817(PlayerEntity var0) {
        if (!var0.isAlive() || var0.isSpectator()) {
            int var4 = 0;
            if (Cls_834.id_0661() == 0) {
                var4 = 0 ^ '\uC5FE';
            }

            return var4 != 0;
        } else {
            return AntiBotModule.id_3137(var0) ? false : !Moondlc.getInstance().getFriendManager().id_0177(var0.getName().getString());
        }
    }

    private static double id_9820(PlayerEntity var0) {
        MinecraftClient var1 = MinecraftClient.getInstance();
        if (var1.player == null) {
            return 360.0;
        }

        Vec3d var2 = var1.player.getEyePos();
        double var3 = var0.getX() - var2.x;
        double var5 = var0.getY() + var0.getBoundingBox().getLengthY() / 2.0 - var2.y;
        double var7 = var0.getZ() - var2.z;
        double var9 = Math.sqrt(var3 * var3 + var7 * var7);
        float var11 = (float)Math.toDegrees(Math.atan2(var7, var3)) - 90.0F;
        float var12 = (float)(-Math.toDegrees(Math.atan2(var5, var9)));
        float var13 = Math.abs(id_9836(var1.player.getYaw() - var11));
        float var14 = Math.abs(var1.player.getPitch() - var12);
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

    public List<BlockPos> id_9827(PlayerEntity var1, List<BlockPos> var2) {
        MinecraftClient var3 = MinecraftClient.getInstance();
        if (var3.player != null && var3.world != null) {
            AutoTrapModule var4 = AutoTrapModule.id_4671();
            if (var4.id_0007() && !var4.id_3433.id_0179()) {
                List<BlockPos> var5 = (List<BlockPos>)var4.id_9842(var1);
                if (var5.isEmpty()) {
                    return var2;
                }

                ArrayList<BlockPos> var6 = new ArrayList<>();
                Vec3d var7 = var3.player.getEyePos();

                for (BlockPos var9 : var2) {
                    boolean var10 = false;

                    for (BlockPos var12 : var5) {
                        if (var3.world.getBlockState(var12).isReplaceable() && this.id_9841(var7, var12.toCenterPos(), var9)) {
                            var10 = true;
                            break;
                        }
                    }

                    if (!var10) {
                        var6.add(var9);
                    }
                }

                return var6;
            } else {
                return var2;
            }
        } else {
            return var2;
        }
    }

    public int id_9829() {
        MinecraftClient var1 = MinecraftClient.getInstance();
        if (var1.player == null) {
            return -1;
        }

        for (int var2 = 0; var2 < 9; var2++) {
            ItemStack var3 = var1.player.getInventory().getStack(var2);
            if (!var3.isEmpty()) {
                Item var4 = var3.getItem();
                String var5 = Registries.ITEM.getId(var4).getPath();
                if (var5.contains("sign") && !var5.contains("hanging")) {
                    return var2;
                }
            }
        }

        return -1;
    }

    private boolean id_9841(Vec3d var1, Vec3d var2, BlockPos var3) {
        double var4 = var2.x - var1.x;
        double var6 = var2.y - var1.y;
        double var8 = var2.z - var1.z;
        double var10 = var1.distanceTo(var2);
        int var12 = (int)Math.ceil(var10 * 10.0);

        for (int var13 = 0; var13 <= var12; var13++) {
            double var14 = (double)var13 / var12;
            double var16 = var1.x + var4 * var14;
            double var18 = var1.y + var6 * var14;
            double var20 = var1.z + var8 * var14;
            if (Math.floor(var16) == var3.getX() && Math.floor(var18) == var3.getY() && Math.floor(var20) == var3.getZ()) {
                return true;
            }
        }

        return false;
    }
}
