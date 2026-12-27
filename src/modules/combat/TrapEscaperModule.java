package us.m0vy.moondlc.m0vyguard;

import java.util.ArrayList;
import net.minecraft.util.Hand;
import net.minecraft.entity.Entity;
import net.minecraft.entity.decoration.ArmorStandEntity;
import net.minecraft.entity.decoration.ItemFrameEntity;
import net.minecraft.entity.decoration.painting.PaintingEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.entity.vehicle.AbstractMinecartEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.item.SwordItem;
import net.minecraft.block.AbstractBannerBlock;
import net.minecraft.block.Blocks;
import net.minecraft.block.Block;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.block.FenceBlock;
import net.minecraft.util.math.Box;
import net.minecraft.block.LeverBlock;
import net.minecraft.util.math.Vec3d;
import net.minecraft.block.AbstractSignBlock;
import net.minecraft.block.TrapdoorBlock;
import net.minecraft.block.BlockState;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.RaycastContext;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;

@ModuleInfo(name = "Trap Escaper", category = ModuleCategory.id_2772, desc = "Automatically breaks trap materials to escape easily")
public class TrapEscaperModule extends ModuleBase {
    private final Cls_366 id_8664 = new Cls_366(this, "Range")
        .id_0154(1.0F)
        .id_0155(6.0F)
        .id_0156(0.1F)
        .id_0157(4.5F);
    private final Cls_214 id_8665 = new Cls_214(this, "Through Walls").id_0305(false);
    private final Cls_214 FlameHandsModule = new Cls_214(this, "Return To Slot").id_0305(true);
    private final Cls_214 id_8666 = new Cls_214(this, "Break Minecarts").id_0305(true);
    private final Cls_214 Cls_592 = new Cls_214(this, "Break ArmorStands").id_0305(true);
    private final Cls_214 id_3487 = new Cls_214(this, "Sword For Minecart").id_0305(true);
    private final Cls_214 id_8667 = new Cls_214(this, "Auto Obsidian").id_0305(false);
    private final Cls_366 id_8668 = new Cls_366(this, "Delay")
        .id_0154(0.0F)
        .id_0155(500.0F)
        .id_0156(10.0F)
        .id_0157(0.0F);
    private final Cls_214 id_8669 = new Cls_214(this, "Water Lever").id_0305(true);
    private int id_8670 = -1;
    private BlockPos id_1158 = null;
    private Entity id_6407 = null;
    private long id_8671 = 0L;
    private Cls_561 id_0937 = Cls_561.id_8672;
    private BlockPos id_5020 = null;
    private int id_7011 = -1;
    private final Cls_255<Cls_024> id_8673 = this::id_8674;
    private static final int id_8675 = 1424177554;
    private static final int id_7830 = 1904725346;

    @Override
    public void nc() {
        this.id_8678();
        id_8679(this);
    }

    private static int id_3451(Cls_408 var0, Cls_408 var1) {
        int var2 = 0;

        if (!Cls_834.id_0025()) {
            if (var0.id_7014 == var1.id_7014) {
                var2 = Double.compare(var0.id_0285, var1.id_0285);
            } else {
                var2 = Integer.compare(var0.id_7014, var1.id_7014);
            }

            return var2;
        }

        throw null;
    }

    private static Box id_6758(Entity var0) {
        return var0.getBoundingBox();
    }

    private boolean id_8680(Entity var1) {
        if (mc.player == null) {
            return false;
        }

        Vec3d var2 = mc.player.getEyePos();
        Vec3d var3 = var1.getBoundingBox().getCenter();
        double var4 = var3.x - var2.x;
        double var6 = var3.y - var2.y;
        double var8 = var3.z - var2.z;
        double var10 = Math.sqrt(var4 * var4 + var8 * var8);
        return var10 <= this.id_8664.id_0175() && Math.abs(var6) <= 2.0;
    }

    private void id_3069() {
        if (mc.player == null || mc.world == null || mc.interactionManager == null) {
            this.id_8678();
            this.id_8681();
        } else if (this.id_0937 == Cls_561.id_0662) {
            long var13 = System.currentTimeMillis();
            long var14 = Math.round(this.id_8668.id_0175());
            if (var13 - this.id_7252() >= var14) {
                int var15 = this.id_3593();
                if (var15 == -1) {
                    var15 = this.id_8682();
                }

                if (var15 != -1) {
                    mc.player.getInventory().selectedSlot = var15;
                    mc.interactionManager.interactItem(mc.player, Hand.MAIN_HAND);
                    mc.player.swingHand(Hand.MAIN_HAND);
                }

                this.id_8681();
            }
        } else {
            long var1 = Math.round(this.id_8668.id_0175());
            if (var1 <= 0L || System.currentTimeMillis() - this.id_8671 >= var1) {
                Cls_408 var3 = this.Cls_520();
                if (var3 == null) {
                    if (this.id_8667.id_0179()) {
                        this.id_0055();
                    }

                    this.id_8678();
                } else {
                    Cls_356 var4;
                    if (var3.id_7015()) {
                        var4 = Cls_449.id_7805(var3.id_7013.toCenterPos());
                    } else {
                        var4 = Cls_449.id_7805(var3.id_0505.getBoundingBox().getCenter());
                    }

                    Cls_767.id_6267().id_7489(var4, Cls_642.id_1846, Cls_084.id_1721, this);
                    Cls_767.id_6267().id_8683();
                    Cls_356 var5 = Cls_767.id_6267().id_8041();
                    float var6 = Math.abs(MathHelper.wrapDegrees(var5.id_4529() - var4.id_4529()));
                    float var7 = Math.abs(MathHelper.wrapDegrees(var5.id_6263() - var4.id_6263()));
                    boolean var8 = var6 < 3.0F && var7 < 3.0F;
                    if (var8) {
                        if (var3.id_7015()) {
                            this.id_6407 = null;
                            BlockState var9 = mc.world.getBlockState(var3.id_7013);
                            if (var9.getBlock() instanceof LeverBlock && this.id_8669.id_0179()) {
                                int var10 = this.id_8682();
                                if (var10 == -1) {
                                    int var11 = this.id_8684();
                                    if (var11 != -1) {
                                        int var12 = id_0432.id_4471();
                                        if (var12 != -1 && var12 != mc.player.getInventory().selectedSlot) {
                                            var10 = var12;
                                        }
                                    }
                                }

                                if (var10 != -1) {
                                    if (this.id_8670 == -1) {
                                        this.id_8670 = mc.player.getInventory().selectedSlot;
                                    }

                                    mc.player.getInventory().selectedSlot = var10;
                                    BlockHitResult var21 = new BlockHitResult(var3.id_7013.toCenterPos(), Direction.UP, var3.id_7013, false);
                                    mc.interactionManager.interactBlock(mc.player, Hand.MAIN_HAND, var21);
                                    mc.player.swingHand(Hand.MAIN_HAND);
                                    this.id_8671 = System.currentTimeMillis();
                                    if (var1 == 0L) {
                                        int var24 = this.id_3593();
                                        if (var24 == -1) {
                                            var24 = var10;
                                        }

                                        mc.player.getInventory().selectedSlot = var24;
                                        mc.interactionManager.interactItem(mc.player, Hand.MAIN_HAND);
                                        mc.player.swingHand(Hand.MAIN_HAND);
                                        if (this.FlameHandsModule.id_0179() && this.id_8670 != -1) {
                                            mc.player.getInventory().selectedSlot = this.id_8670;
                                            this.id_8670 = -1;
                                        }
                                    } else {
                                        this.id_0937 = Cls_561.id_0662;
                                        this.id_5020 = var3.id_7013;
                                        this.id_7011 = this.id_8670;
                                        this.id_8670 = -1;
                                    }

                                    return;
                                }
                            }

                            int var17 = this.id_8685(var9);
                            if (mc.player.getInventory().selectedSlot != var17) {
                                if (this.id_8670 == -1) {
                                    this.id_8670 = mc.player.getInventory().selectedSlot;
                                }

                                mc.player.getInventory().selectedSlot = var17;
                            }

                            if (!var3.id_7013.equals(this.id_1158)) {
                                if (this.id_1158 != null) {
                                    mc.interactionManager.cancelBlockBreaking();
                                }

                                this.id_1158 = var3.id_7013.toImmutable();
                                Direction var19 = this.id_8686(this.id_1158);
                                mc.interactionManager.attackBlock(this.id_1158, var19);
                                mc.player.swingHand(Hand.MAIN_HAND);
                            } else {
                                Direction var20 = this.id_8686(this.id_1158);
                                mc.interactionManager.updateBlockBreakingProgress(this.id_1158, var20);
                                mc.player.swingHand(Hand.MAIN_HAND);
                            }

                            this.id_8671 = System.currentTimeMillis();
                        } else {
                            if (this.id_1158 != null) {
                                mc.interactionManager.cancelBlockBreaking();
                                this.id_1158 = null;
                            }

                            this.id_6407 = var3.id_0505;
                            boolean var16 = var3.id_0505 instanceof AbstractMinecartEntity;
                            boolean var18 = var3.id_0505 instanceof ArmorStandEntity;
                            if ((var16 || var18) && this.id_3487.id_0179()) {
                                int var22 = this.id_8687();
                                if (var22 != -1 && mc.player.getInventory().selectedSlot != var22) {
                                    if (this.id_8670 == -1) {
                                        this.id_8670 = mc.player.getInventory().selectedSlot;
                                    }

                                    mc.player.getInventory().selectedSlot = var22;
                                }
                            }

                            if (this.id_8668.id_0175() == 0.0F) {
                                for (int var23 = 0; var23 < 4; var23++) {
                                    mc.interactionManager.attackEntity(mc.player, this.id_6407);
                                }
                            } else {
                                mc.interactionManager.attackEntity(mc.player, this.id_6407);
                            }

                            mc.player.swingHand(Hand.MAIN_HAND);
                            this.id_8671 = System.currentTimeMillis();
                        }
                    }
                }
            }
        }
    }

    private int id_8685(BlockState var1) {
        int var2 = 0;
        float var3 = 0.0F;
        int var4 = 0;
        float var5 = 0.0F;
        int var6 = 0;

        var2 = mc.player.getInventory().selectedSlot;
        var3 = 1.0F;
        var4 = 0;
        while (var4 < (9)) {
            var5 = mc.player.getInventory().getStack(var4).getMiningSpeedMultiplier(var1);
            if (var5 > var3) {
                var3 = var5;
                var2 = var4;
            }

            var4++;
        }
        var6 = var2;
        return var6;
    }

    private static boolean id_8688(Cls_214 var0) {
        return var0.id_0179();
    }

    private void id_0055() {
        if (mc.player != null && mc.world != null && mc.interactionManager != null) {
            BlockPos var1 = mc.player.getBlockPos().up(2);
            boolean var2 = false;

            for (int var3 = 0; var3 <= 10; var3++) {
                BlockState var4 = mc.world.getBlockState(var1.up(var3));
                if (var4.getBlock() instanceof TrapdoorBlock) {
                    var2 = true;
                    break;
                }
            }

            if (!var2 && this.id_8689()) {
                var2 = true;
            }

            if (var2) {
                BlockPos var14 = null;

                for (int var15 = 0; var15 <= 10; var15++) {
                    BlockPos var5 = var1.up(var15);
                    if (mc.world.getBlockState(var5).isAir()) {
                        var14 = var5;
                        break;
                    }
                }

                if (var14 != null) {
                    int var16 = -1;

                    for (int var17 = 0; var17 < 9; var17++) {
                        if (mc.player.getInventory().getStack(var17).isOf(Items.OBSIDIAN)) {
                            var16 = var17;
                            break;
                        }
                    }

                    if (var16 != -1) {
                        id_2777 var18 = id_0306.id_3494(var14, var16, Cls_130.id_2672, id_3493.id_8690, 4.5F, 4.5F, new ArrayList(), this.id_8665.id_0179());
                        if (var18 != null) {
                            Cls_356 var6 = new Cls_356(var18.yaw(), var18.pitch());
                            Cls_767.id_6267().id_7489(var6, Cls_642.id_1846, Cls_084.id_1721, this);
                            Cls_767.id_6267().id_8683();
                            Cls_356 var7 = Cls_767.id_6267().id_8041();
                            float var8 = Math.abs(MathHelper.wrapDegrees(var7.id_4529() - var6.id_4529()));
                            float var9 = Math.abs(MathHelper.wrapDegrees(var7.id_6263() - var6.id_6263()));
                            boolean var10 = var8 < 3.0F && var9 < 3.0F;
                            if (var10) {
                                int var11 = mc.player.getInventory().selectedSlot;
                                mc.player.getInventory().selectedSlot = var16;

                                try {
                                    mc.interactionManager.interactBlock(mc.player, Hand.MAIN_HAND, var18.hitResult());
                                    mc.player.swingHand(Hand.MAIN_HAND);
                                } catch (Exception var13) {
                                }

                                if (this.FlameHandsModule.id_0179()) {
                                    mc.player.getInventory().selectedSlot = var11;
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    private static Block id_2104(BlockState var0) {
        return var0.getBlock();
    }

    private static boolean id_6683(Cls_214 var0) {
        return var0.id_0179();
    }

    private static String[] tsp5682lvmw(String var0) {
        return var0.split("\b\u0012", -1);
    }

    private long id_7252() {
        return this.id_8671;
    }

    private void id_8674(Cls_024 var1) {
        this.id_3069();
    }

    private Cls_408 Cls_520() {
        if (mc.player != null && mc.world != null) {
            ArrayList<Cls_408> var1 = new ArrayList<>();
            BlockPos var2 = mc.player.getBlockPos();
            int var3 = (int)id_5794(this.id_8664.id_0175());
            Vec3d var4 = mc.player.getEyePos();
            double var5 = Cls_249(this.id_8664);
            double var7 = var5 * var5;

            for (int var9 = -var3; var9 <= var3; var9++) {
                for (int var10 = -var3; var10 <= var3; var10++) {
                    for (int var11 = -var3; var11 <= var3; var11++) {
                        BlockPos var12 = var2.add(var9, var10, var11);
                        BlockState var13 = mc.world.getBlockState(var12);
                        if (!var13.isAir()) {
                            Block var14 = id_2104(var13);
                            byte var15 = -1;
                            if (var14 instanceof AbstractBannerBlock) {
                                var15 = 0;
                            } else if (var14 instanceof AbstractSignBlock) {
                                var15 = 1;
                            } else if (var14 instanceof LeverBlock) {
                                var15 = 2;
                            } else if (var14 instanceof FenceBlock) {
                                var15 = 3;
                            }

                            if (var15 != -1) {
                                Vec3d var16 = id_8693(var12);
                                double var17 = var4.squaredDistanceTo(var16);
                                if (var17 <= var7 && (this.id_8665.id_0179() || id_8694(this, var12))) {
                                    var1.add(new Cls_408(var12, var15, var17));
                                }
                            }
                        }
                    }
                }
            }

            for (Entity var22 : mc.world.getEntities()) {
                if (var22 != null && id_8695(var22)) {
                    byte var23 = -1;
                    boolean var24 = var22 instanceof AbstractMinecartEntity;
                    boolean var25 = var22 instanceof ArmorStandEntity;
                    if (var24 && this.id_8666.id_0179() || var25 && this.Cls_592.id_0179()) {
                        if (this.id_8680(var22)) {
                            var23 = -1;
                        }
                    } else if (var22 instanceof PaintingEntity) {
                        var23 = 4;
                    } else if (var22 instanceof ItemFrameEntity) {
                        var23 = 5;
                    }

                    if (var23 != -2147483648 && var23 != -1) {
                        Vec3d var27 = var22.getBoundingBox().getCenter();
                        double var29 = var4.squaredDistanceTo(var27);
                        if (var29 <= var7 && (id_8688(this.id_8665) || this.id_8696(var22))) {
                            var1.add(new Cls_408(var22, var23, var29));
                        }
                    } else if ((var24 && id_6683(this.id_8666) || var25 && id_3144(this.Cls_592)) && this.id_8680(var22)) {
                        Vec3d var26 = id_8697(var22.getBoundingBox());
                        double var28 = var4.squaredDistanceTo(var26);
                        if (var28 <= var7) {
                            var1.add(new Cls_408(var22, -1, var28));
                        }
                    }
                }
            }

            if (var1.isEmpty()) {
                return null;
            }

            var1.sort(TrapEscaperModule::id_3451);
            return (Cls_408)var1.get(0);
        } else {
            return null;
        }
    }

    private int id_8687() {
        if (mc.player == null) {
            return -1;
        }

        int var1 = -1;
        int var2 = -1;

        for (int var3 = 0; var3 < 9; var3++) {
            ItemStack var4 = id_8698(mc.player).getStack(var3);
            if (var4.getItem() instanceof SwordItem) {
                int var5 = Cls_350(id_8699(var4));
                if (var5 > var2) {
                    var2 = var5;
                    var1 = var3;
                }
            }
        }

        return var1;
    }

    private static int Cls_350(Item var0) {
        byte var1 = 0;

        if (var0 == Items.NETHERITE_SWORD) {
            var1 = 5;
        } else if (var0 != Items.DIAMOND_SWORD) {
            if (var0 == Items.IRON_SWORD) {
                var1 = 3;
            } else if (var0 != Items.STONE_SWORD) {
                if (var0 == Items.GOLDEN_SWORD) {
                    var1 = 1;
                } else {
                    var1 = 0;
                }
            } else {
                var1 = 2;
            }
        } else {
            var1 = 4;
        }

        return var1;
    }

    private boolean id_8696(Entity var1) {
        if (mc.world != null && mc.player != null) {
            Vec3d var2 = id_8700(id_6758(var1));
            BlockHitResult var3 = id_8701(mc.world, new RaycastContext(id_5561(mc.player), var2, ShapeType.COLLIDER, FluidHandling.NONE, mc.player));
            return var3 == null || var3.getType() == net.minecraft.util.hit.HitResult.Type.MISS;
        } else {
            return false;
        }
    }

    private int id_8682() {
        int var1 = 0;
        int var2 = 0;

        var1 = 0;
        loop1:
        while (true) {
            if (var1 >= (9)) {
                var2 = -1;
            } else {
                if (!id_7569(mc.player.getInventory(), var1).isOf(Items.WATER_BUCKET)) {
                    var1++;
                    continue loop1;
                }

                var2 = var1;
            }

            return var2;
        }
    }

    private boolean id_7063(BlockPos var1) {
        if (mc.world != null && mc.player != null) {
            BlockHitResult var2 = mc.world
                .raycast(new RaycastContext(mc.player.getEyePos(), var1.toCenterPos(), ShapeType.COLLIDER, FluidHandling.NONE, mc.player));
            return var2 == null || var2.getType() == net.minecraft.util.hit.HitResult.Type.MISS || var2.getBlockPos().equals(var1);
        } else {
            return false;
        }
    }

    private Direction id_8686(BlockPos var1) {
        Vec3d var2 = var1.toCenterPos().subtract(mc.player.getEyePos());
        return Direction.getFacing(var2.x, var2.y, var2.z).getOpposite();
    }

    private int id_8684() {
        int var1 = 0;
        int var2 = 0;

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        var1 = 9;
        loop1:
        while (true) {
            if (var1 < (36)) {
                if (!mc.player.getInventory().getStack(var1).isOf(Items.WATER_BUCKET)) {
                    var1++;
                    continue loop1;
                }

                var2 = var1;
            } else {
                var2 = -1;
            }

            return var2;
        }
    }

    private int id_3593() {
        int var1 = 0;
        int var2 = 0;

        var1 = 0;
        loop1:
        while (true) {
            if (var1 < (9)) {
                if (!id_8702(mc.player).getStack(var1).isOf(Items.BUCKET)) {
                    var1++;
                    continue loop1;
                }

                var2 = var1;
            } else {
                var2 = -1;
            }

            return var2;
        }
    }

    private void id_8678() {
        if (this.id_1158 != null && mc.interactionManager != null) {
            mc.interactionManager.cancelBlockBreaking();
        }

        this.id_1158 = null;
        this.id_6407 = null;
        if (this.FlameHandsModule.id_0179() && this.id_8670 != -1 && mc.player != null) {
            mc.player.getInventory().selectedSlot = this.id_8670;
        }

        this.id_8670 = -1;
        Cls_767.id_6267().id_8703(this);
    }

    private void id_8681() {
        if (this.id_0937 != Cls_561.id_8672) {
            if (this.FlameHandsModule.id_0179()) {
                if (this.id_7011 != -1) {
                    if (mc.player != null) {
                        mc.player.getInventory().selectedSlot = this.id_7011;
                    }
                }
            }
        }

        this.id_0937 = Cls_561.id_8672;
        this.id_5020 = null;
        this.id_7011 = -1;
    }

    private boolean id_8689() {
        if (mc.player != null && mc.world != null) {
            BlockPos var1 = mc.player.getBlockPos();

            for (int var2 = 0; var2 < 6; var2++) {
                BlockPos var3 = var1.up(var2);
                BlockState var4 = mc.world.getBlockState(var3);
                if (!var4.isAir() && var4.getBlock() != Blocks.WATER && var4.getBlock() != Blocks.LAVA) {
                    return false;
                }

                for (Direction var6 : net.minecraft.util.math.Direction.Type.HORIZONTAL) {
                    BlockState var7 = mc.world.getBlockState(var3.offset(var6));
                    if (var7.isAir() || var7.isReplaceable()) {
                        return false;
                    }
                }
            }

            return true;
        } else {
            return false;
        }
    }

    private static String id_7549(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft((var1 ^ var3 ^ 122905953) + id_8675 ^ Integer.reverse(var2 + var5 * -1688228727), 23) - id_7830);
        }

        return new String(var4);
    }

    private static Vec3d id_8693(BlockPos var0) {
        return var0.toCenterPos();
    }

    private static boolean id_8694(TrapEscaperModule var0, BlockPos var1) {
        return var0.id_7063(var1);
    }

    private static boolean id_8695(Entity var0) {
        return var0.isAlive();
    }

    private static Vec3d id_8697(Box var0) {
        return var0.getCenter();
    }

    private static PlayerInventory id_8698(ClientPlayerEntity var0) {
        return var0.getInventory();
    }

    private static Item id_8699(ItemStack var0) {
        return var0.getItem();
    }

    private static Vec3d id_8700(Box var0) {
        return var0.getCenter();
    }

    private static void id_8679(TrapEscaperModule var0) {
        var0.id_8681();
    }

    private static double id_5794(double var0) {
        return Math.ceil(var0);
    }

    private static Vec3d id_5561(ClientPlayerEntity var0) {
        return var0.getEyePos();
    }

    private static BlockHitResult id_8701(ClientWorld var0, RaycastContext var1) {
        return var0.raycast(var1);
    }

    private static float Cls_249(Cls_366 var0) {
        return var0.id_0175();
    }

    private static ItemStack id_7569(PlayerInventory var0, int var1) {
        return var0.getStack(var1);
    }

    private static PlayerInventory id_8702(ClientPlayerEntity var0) {
        return var0.getInventory();
    }

    private static String[] id_8692(String var0) {
        return var0.split("\u0002\u0010", -1);
    }

    private static boolean id_3144(Cls_214 var0) {
        return var0.id_0179();
    }
}
