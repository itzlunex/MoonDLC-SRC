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

public abstract class Cls_672 extends Cls_178 {
    public final Cls_350 id_2827 = new Cls_350(this, "Blocks").id_3436(Blocks.OBSIDIAN);
    public final Cls_214 id_10031 = new Cls_214(this, "Only Standing").id_0305(true);
    public final Cls_575 id_10032 = new Cls_575(this, "Trap Mode");
    public final Cls_743 id_10033 = new Cls_743(this.id_10032, "Full");
    public final Cls_743 id_5447 = new Cls_743(this.id_10032, "Legs");
    public final Cls_743 id_10034 = new Cls_743(this.id_10032, "Head");
    public final Cls_214 id_2289 = new Cls_214(this, "Trap Predict").id_0305(false);
    public final Cls_366 id_2639 = new Cls_366(this, "Predict Ticks", this::Cls_646)
        .id_0154(0.0F)
        .id_0155(10.0F)
        .id_0156(0.1F)
        .id_0157(2.0F);
    public final Cls_214 id_3012 = new Cls_214(this, "Predict Sort", this::id_3399).id_0305(true);
    private static final int id_8985 = -367395590;
    private static final int id_10035 = -2116397661;

    public Cls_672() {
        List var1 = this.id_1382();
        if (var1.contains(this.id_2827) && var1.contains(this.id_3434) && var1.contains(this.id_3435)) {
            var1.remove(this.id_3434);
            var1.remove(this.id_3435);
            int var2 = var1.indexOf(this.id_2827);
            if (var2 != -1) {
                var1.add(var2 + 1, this.id_3434);
                var1.add(var2 + 2, this.id_3435);
            }
        }
    }

    private static String[] yuetptpcwvtvql(String var0) {
        return var0.split("\u0002\u001b", -1);
    }

    public boolean id_10038(PlayerEntity var1) {
        List var2 = this.id_9842(var1);
        return !var2.isEmpty() ? this.id_3501(var2, this.id_2827.id_3488()) : false;
    }

    private List<BlockPos> id_10039(Vec3d var1) {
        ArrayList<BlockPos> var2 = new ArrayList<>();
        List<BlockPos> var3 = this.id_5989(var1);
        List<BlockPos> var4 = this.id_5810(var1);

        for (BlockPos var6 : var3) {
            var2.add(var6.down());
        }

        if (this.id_10032.id_1907("Full") || this.id_10032.id_1907("Legs")) {
            var2.addAll(var4);
        }

        if (this.id_10032.id_1907("Full") || this.id_10032.id_1907("Head")) {
            for (BlockPos var9 : var4) {
                var2.add(var9.up());
            }
        }

        for (BlockPos var10 : var3) {
            var2.add(var10.up(2));
        }

        return var2.stream().distinct().toList();
    }

    public List id_10040() {
        return this.id_2827.id_3488();
    }

    private boolean id_3399() {
        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return !this.id_2289.id_0179();
        }
    }

    public List id_9842(PlayerEntity var1) {
        MinecraftClient var2 = MinecraftClient.getInstance();
        ClientPlayerEntity var3 = var2.player;
        ArrayList<BlockPos> var4 = new ArrayList<>();
        if (var3 != null && var2.world != null) {
            if (var1 == var3 && var3.isOnGround() && this.id_10031.id_0179()) {
                return var4;
            }

            Box var5 = var1.getBoundingBox();
            if (!var1.isOnGround()) {
                var1.setBoundingBox(new Box(var5.minX, var5.minY, var5.minZ, var5.maxX, var5.maxY - 0.5, var5.maxZ));
            }

            Vec3d var6 = var1.getPos();
            if (var1 != var3 && this.id_2289.id_0179()) {
                var6 = id_1508.id_6502(var1, this.id_2639.id_0175());
            }

            var4.addAll(this.id_10039(var6));
            if (var1 == var3) {
                double[] var7 = id_1508.id_5530(var3, 0.5F);
                var4.sort(new id_8554(var7));
            } else if (var1 != var3 && this.id_2289.id_0179() && this.id_3012.id_0179()) {
                double var14 = var1.getX() - var1.prevX;
                double var9 = var1.getZ() - var1.prevZ;
                Vec3d var11 = new Vec3d(var14, 0.0, var9);
                if (var11.lengthSquared() > 1.0E-5) {
                    var4.sort(new id_10042(var1.getPos(), var11.normalize()));
                } else {
                    var4.sort(new id_3355());
                }
            } else {
                var4.sort(new id_3355());
            }

            List<BlockPos> var15 = this.id_7203(var1, var6);
            HashSet var8 = new HashSet();
            this.id_10043(var4, var1, var6, var8, var15);
            Vec3d var16 = var2.player.getEyePos();

            for (BlockPos var18 : var4) {
                for (BlockPos var13 : var15) {
                    if (this.id_4802(var16, var18.toCenterPos(), var13)) {
                        var8.add(var18);
                        break;
                    }
                }
            }

            if (!var8.isEmpty()) {
                ArrayList var17 = new ArrayList();
                ArrayList var19 = new ArrayList();

                for (BlockPos var21 : var4) {
                    if (var8.contains(var21)) {
                        var17.add(var21);
                    } else {
                        var19.add(var21);
                    }
                }

                var4.clear();
                var4.addAll(var17);
                var4.addAll(var19);
            }

            if (!var1.isOnGround()) {
                var1.setBoundingBox(var5);
            }

            return var4;
        } else {
            return var4;
        }
    }

    private BlockPos id_10044(Vec3d var1) {
        if (id_10045()) {
            throw null;
        }

        double var2 = var1.getY() - Math.floor(var1.getY()) > 0.8
            ? Math.floor(id_10046(var1)) + 1.0
            : Math.floor(var1.getY());
        return new BlockPos(id_10047(id_10048(var1)), (int)var2, MathHelper.floor(id_3938(var1)));
    }

    private List<BlockPos> id_5810(Vec3d var1) {
        BlockPos var2 = BlockPos.ofFloored(var1.getX(), var1.getY(), var1.getZ());
        ArrayList<BlockPos> var3 = new ArrayList<>();
        double var4 = Math.abs(var1.getX()) - Math.floor(Math.abs(var1.getX()));
        double var6 = Math.abs(var1.getZ()) - Math.floor(Math.abs(var1.getZ()));
        int var8 = this.id_9125(var4, false);
        int var9 = this.id_9125(var4, true);
        int var10 = this.id_9125(var6, false);
        int var11 = this.id_9125(var6, true);

        for (int var12 = 1; var12 < var8 + 1; var12++) {
            var3.add(this.id_8978(var2, var12, 0.0, 1 + var10));
            var3.add(this.id_8978(var2, var12, 0.0, -(1 + var11)));
        }

        for (int var13 = 0; var13 <= var9; var13++) {
            var3.add(this.id_8978(var2, -var13, 0.0, 1 + var10));
            var3.add(this.id_8978(var2, -var13, 0.0, -(1 + var11)));
        }

        for (int var14 = 1; var14 < var10 + 1; var14++) {
            var3.add(this.id_8978(var2, 1 + var8, 0.0, var14));
            var3.add(this.id_8978(var2, -(1 + var9), 0.0, var14));
        }

        for (int var15 = 0; var15 <= var11; var15++) {
            var3.add(this.id_8978(var2, 1 + var8, 0.0, -var15));
            var3.add(this.id_8978(var2, -(1 + var9), 0.0, -var15));
        }

        return var3.stream().distinct().toList();
    }

    private int id_9125(double var1, boolean var3) {
        if (id_10049()) {
            throw null;
        } else if (var3) {
            return var1 <= 0.3 ? 1 : 0;
        } else {
            return var1 >= 0.7 ? 1 : 0;
        }
    }

    private List<BlockPos> id_5989(Vec3d var1) {
        ArrayList<BlockPos> var2 = new ArrayList<>();
        double var3 = var1.getX() - Math.floor(var1.getX());
        double var5 = var1.getZ() - Math.floor(var1.getZ());
        int var7 = this.id_10050(var3);
        int var8 = this.id_10050(var5);
        BlockPos var9 = this.id_10044(var1);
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

    private int id_10050(double var1) {
        if (!id_1342()) {
            F5ControllerModule();
            throw null;
        } else {
            return var1 >= 0.7
                ? 1
                : (var1 <= 0.3 ? -1 : 0);
        }
    }

    private static int id_10051(Vec3d var0, BlockPos var1, Direction var2, Direction var3) {
        double var4 = var0.squaredDistanceTo(var1.offset(var2).toCenterPos());
        double var6 = var0.squaredDistanceTo(var1.offset(var3).toCenterPos());
        return Double.compare(var6, var4);
    }

    private static int id_10052(Vec3d var0, BlockPos var1, BlockPos var2) {
        double var3 = var0.squaredDistanceTo(var1.toCenterPos());
        double var5 = var0.squaredDistanceTo(var2.toCenterPos());
        return Double.compare(var5, var3);
    }

    private void id_10043(List<BlockPos> var1, PlayerEntity var2, Vec3d var3, HashSet var4, List<BlockPos> var5) {
        MinecraftClient var6 = MinecraftClient.getInstance();
        if (var6.world != null && var6.player != null) {
            ArrayList<BlockPos> var7 = new ArrayList<>();
            double var8 = var3.getY();
            double var10 = var8 - Math.floor(var8);
            int var12 = (int)(var10 > 0.8 ? Math.floor(var8) + 1.0 : Math.floor(var8)) + 2;

            for (BlockPos var14 : var1) {
                if (var14.getY() >= var12) {
                    var7.add(var14);
                }
            }

            if (!var7.isEmpty()) {
                Vec3d var38 = var6.player.getEyePos();
                var7.sort((a, b) -> id_10052(var38, a, b));
                HashSet var39 = new HashSet();
                BlockPos var15 = BlockPos.ofFloored(var3.getX(), var3.getY(), var3.getZ());
                byte var16 = 6;

                for (int var17 = -var16; var17 <= var16; var17++) {
                    for (int var18 = -3; var18 <= 4; var18++) {
                        for (int var19 = -var16; var19 <= var16; var19++) {
                            BlockPos var20 = var15.add(var17, var18, var19);
                            BlockState var21 = var6.world.getBlockState(var20);
                            boolean var22 = var21.getBlock() instanceof AbstractSignBlock
                                || var21.getBlock().getClass().getSimpleName().contains("SignBlock")
                                || var21.getBlock().getClass().getSimpleName().contains("Sign");
                            if (!var21.isAir() && !var21.isReplaceable() && !var22) {
                                var39.add(var20);
                            }
                        }
                    }
                }

                HashSet var41 = new HashSet(var1);

                boolean var40;
                do {
                    var40 = false;

                    for (BlockPos var44 : var1) {
                        if (!var39.contains(var44)) {
                            for (Direction var24 : Direction.values()) {
                                BlockPos var25 = var44.offset(var24);
                                if (var39.contains(var25)) {
                                    var39.add(var44);
                                    var40 = true;
                                    break;
                                }
                            }
                        }
                    }
                } while (var40);

                ArrayList var43 = new ArrayList();

                for (BlockPos var47 : var7) {
                    if (!var39.contains(var47)) {
                        LinkedList var49 = new LinkedList();
                        HashMap var50 = new HashMap();
                        HashSet var51 = new HashSet();
                        var49.add(var47);
                        var51.add(var47);
                        BlockPos var52 = null;

                        while (!var49.isEmpty()) {
                            BlockPos var26 = (BlockPos)var49.poll();
                            if (var39.contains(var26)) {
                                var52 = var26;
                                break;
                            }

                            Direction[] var27 = (Direction[])Direction.values().clone();
                            Vec3d var28 = var6.player.getEyePos();
                            Arrays.sort(var27, (a, b) -> id_10051(var28, var26, a, b));

                            for (Direction var32 : var27) {
                                BlockPos var33 = var26.offset(var32);
                                if (!var51.contains(var33) && !this.id_1856(var33)) {
                                    double var34 = var6.player.getEyePos().squaredDistanceTo(var33.toCenterPos());
                                    if (!(var34 > this.id_3431.id_0175() * this.id_3431.id_0175())) {
                                        boolean var36 = var6.world.getBlockState(var33).isAir() || var6.world.getBlockState(var33).isReplaceable();
                                        boolean var37 = var41.contains(var33) || var43.contains(var33);
                                        if (var36 || var37) {
                                            var51.add(var33);
                                            var50.put(var33, var26);
                                            var49.add(var33);
                                        }
                                    }
                                }
                            }
                        }

                        if (var52 != null) {
                            boolean var53 = false;

                            for (BlockPos var56 : var5) {
                                if (this.id_4802(var38, var47.toCenterPos(), var56)) {
                                    var53 = true;
                                    break;
                                }
                            }

                            for (BlockPos var55 = var52; var55 != null; var55 = (BlockPos)var50.get(var55)) {
                                if (var53) {
                                    var4.add(var55);
                                }

                                if (!var41.contains(var55) && !var43.contains(var55) && !var39.contains(var55)) {
                                    var43.add(var55);
                                }

                                var39.add(var55);
                            }
                        }
                    }
                }

                var1.addAll(var43);
            }
        }
    }

    private BlockPos id_8978(BlockPos var1, double var2, double var4, double var6) {
        if (id_9084(var1) < 0) {
            var2 = -var2;
        }

        if (var1.getY() < 0) {
            var4 = -var4;
        }

        if (var1.getZ() < 0) {
            var6 = -var6;
        }

        return id_5550(var1, (int)var2, (int)var4, (int)var6);
    }

    private boolean id_1856(BlockPos var1) {
        MinecraftClient var2 = id_8500();
        if (var2.world == null) {
            return false;
        }

        Box var3 = new Box(var1);

        for (PlayerEntity var5 : id_5572(var2.world)) {
            if (!id_0631(var5) && id_10053(var5) && var3.intersects(var5.getBoundingBox())) {
                return true;
            }
        }

        return false;
    }

    private List<BlockPos> id_7203(PlayerEntity var1, Vec3d var2) {
        ArrayList<BlockPos> var3 = new ArrayList<>();
        AutoWebModule var4 = AutoWebModule.id_5046();
        if (!var4.id_0007()) {
            return var3;
        }

        ArrayList<BlockPos> var5 = new ArrayList<>();
        ArrayList<BlockPos> var6 = new ArrayList<>();
        if (var4.id_9476.id_0179()) {
            var5.addAll(this.id_5989(var2));
            var6.addAll(this.id_5810(var2));
        } else {
            double var7 = var2.getY() - Math.floor(var2.getY());
            int var9 = var7 > 0.8 ? (int)Math.floor(var2.getY()) + 1 : (int)Math.floor(var2.getY());
            BlockPos var10 = new BlockPos((int)Math.floor(var2.getX()), var9, (int)Math.floor(var2.getZ()));
            var5.add(var10);
            var6.add(var10.north());
            var6.add(var10.south());
            var6.add(var10.east());
            var6.add(var10.west());
        }

        boolean var11 = var4.id_0189.id_0179();
        if (var11) {
            for (BlockPos var14 : var5) {
                var3.add(var14.up());
            }
        } else if (var4.Cls_678.id_0179()) {
            for (BlockPos var15 : var5) {
                var3.add(var15.up());
            }
        }

        if (var4.id_9479.id_0179()) {
            var3.addAll(var5);
        }

        if (var4.id_2736.id_0179()) {
            var3.addAll(var6);
        }

        if (var4.id_7361.id_0179()) {
            for (BlockPos var16 : var6) {
                var3.add(var16.up());
            }
        }

        return var3.stream().distinct().toList();
    }

    private static boolean id_10049() {
        return Cls_834.id_0025();
    }

    private static MinecraftClient id_8500() {
        return MinecraftClient.getInstance();
    }

    private static double id_10046(Vec3d var0) {
        return var0.getY();
    }

    private static boolean id_10045() {
        return Cls_834.id_0025();
    }

    private static int id_9084(BlockPos var0) {
        return var0.getX();
    }

    private static BlockPos id_5550(BlockPos var0, int var1, int var2, int var3) {
        return var0.add(var1, var2, var3);
    }

    private static boolean id_1342() {
        return Cls_834.id_0021();
    }

    private static boolean id_0631(PlayerEntity var0) {
        return var0.isSpectator();
    }

    private static int id_10047(double var0) {
        return MathHelper.floor(var0);
    }

    private static boolean id_10053(PlayerEntity var0) {
        return var0.isAlive();
    }

    private static String id_10054(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft(var1 ^ var3 ^ -513969522 ^ var2 ^ var5 * -659387187 ^ id_8985, 20) ^ id_10035);
        }

        return new String(var4);
    }

    private static double id_3938(Vec3d var0) {
        return var0.getZ();
    }

    private static void F5ControllerModule() {
        Cls_834.id_0022();
    }

    private static String[] id_10037(String var0) {
        return var0.split("\u0001\u0015", -1);
    }

    private static double id_10048(Vec3d var0) {
        return var0.getX();
    }

    private boolean id_4802(Vec3d var1, Vec3d var2, BlockPos var3) {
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

    private boolean Cls_646() {
        int var5 = !this.id_2289.id_0179() ? 1 : 0;
        if (Cls_834.id_0661() == 0) {
            var5 ^= 13602;
        }

        return var5 != 0;
    }

    private static List<? extends PlayerEntity> id_5572(ClientWorld var0) {
        return var0.getPlayers();
    }
}
