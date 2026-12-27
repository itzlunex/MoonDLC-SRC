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

@ModuleInfo(name = "Trap Escaper", category = ModuleCategory.COMBAT, desc = "Automatically breaks trap materials to escape easily")
public class TrapEscaperModule extends ModuleBase {
    private final SliderSetting range = new SliderSetting(this, "Range")
        .min(1.0F)
        .max(6.0F)
        .step(0.1F)
        .defaultValue(4.5F);
    private final BooleanSetting throughWalls = new BooleanSetting(this, "Through Walls").defaultValue(false);
    private final BooleanSetting returnToSlot = new BooleanSetting(this, "Return To Slot").defaultValue(true);
    private final BooleanSetting breakMinecarts = new BooleanSetting(this, "Break Minecarts").defaultValue(true);
    private final BooleanSetting breakArmorStands = new BooleanSetting(this, "Break ArmorStands").defaultValue(true);
    private final BooleanSetting swordForMinecart = new BooleanSetting(this, "Sword For Minecart").defaultValue(true);
    private final BooleanSetting autoObsidian = new BooleanSetting(this, "Auto Obsidian").defaultValue(false);
    private final SliderSetting delay = new SliderSetting(this, "Delay")
        .min(0.0F)
        .max(500.0F)
        .step(10.0F)
        .defaultValue(0.0F);
    private final BooleanSetting waterLever = new BooleanSetting(this, "Water Lever").defaultValue(true);
    private int selectedSlot = -1;
    private BlockPos pos = null;
    private Entity entity = null;
    private long lastTime = 0L;
    private TrapEscapeState idle = TrapEscapeState.IDLE;
    private BlockPos blockPos = null;
    private int selectedSlot2 = -1;
    private final EventListener<TickEvent> tickListener = this::onTick;
    private static final int id_8675 = 1424177554;
    private static final int id_7830 = 1904725346;

    @Override
    public void onDisable() {
        this.stopBreaking();
        this.restoreSlot();
    }

    private static int id_3451(TrapEscapeTarget trapEscapeTarget, TrapEscapeTarget trapEscapeTarget2) {
        int var2 = 0;

        if (!LauncherSession.isTampered()) {
            if (trapEscapeTarget.id_7014 == trapEscapeTarget2.id_7014) {
                var2 = Double.compare(trapEscapeTarget.id_0285, trapEscapeTarget2.id_0285);
            } else {
                var2 = Integer.compare(trapEscapeTarget.id_7014, trapEscapeTarget2.id_7014);
            }

            return var2;
        }

        throw null;
    }

    private boolean id_8680(Entity entity) {
        if (mc.player == null) {
            return false;
        }

        Vec3d eyePos = mc.player.getEyePos();
        Vec3d center = entity.getBoundingBox().getCenter();
        double var4 = center.x - eyePos.x;
        double var6 = center.y - eyePos.y;
        double var8 = center.z - eyePos.z;
        double var10 = Math.sqrt(var4 * var4 + var8 * var8);
        return var10 <= this.range.getValue() && Math.abs(var6) <= 2.0;
    }

    private void tickEscape() {
        if (mc.player == null || mc.world == null || mc.interactionManager == null) {
            this.stopBreaking();
            this.restoreSlot();
        } else if (this.idle == TrapEscapeState.WAITING) {
            long now = System.currentTimeMillis();
            long delay = Math.round(this.delay.getValue());
            if (now - this.getLastTime() >= delay) {
                int selectedSlot = this.findEmptyBucketSlot();
                if (selectedSlot == -1) {
                    selectedSlot = this.findWaterBucketSlot();
                }

                if (selectedSlot != -1) {
                    mc.player.getInventory().selectedSlot = selectedSlot;
                    mc.interactionManager.interactItem(mc.player, Hand.MAIN_HAND);
                    mc.player.swingHand(Hand.MAIN_HAND);
                }

                this.restoreSlot();
            }
        } else {
            long delay = Math.round(this.delay.getValue());
            if (delay <= 0L || System.currentTimeMillis() - this.lastTime >= delay) {
                TrapEscapeTarget trapEscapeTarget = this.getTrapEscapeTarget();
                if (trapEscapeTarget == null) {
                    if (this.autoObsidian.isEnabled()) {
                        this.interactBlock();
                    }

                    this.stopBreaking();
                } else {
                    Rotation rotation;
                    if (trapEscapeTarget.hasBlockPos()) {
                        rotation = AimPointUtil.getRotationTo(trapEscapeTarget.blockPos.toCenterPos());
                    } else {
                        rotation = AimPointUtil.getRotationTo(trapEscapeTarget.entity.getBoundingBox().getCenter());
                    }

                    RotationController.getInstance().rotateTo(rotation, RotationSettings.SETTINGS, RotationPriority.HIGH, this);
                    RotationController.getInstance().id_8683();
                    Rotation effectiveRotation = RotationController.getInstance().getEffectiveRotation();
                    float var6 = Math.abs(MathHelper.wrapDegrees(effectiveRotation.getYaw() - rotation.getYaw()));
                    float var7 = Math.abs(MathHelper.wrapDegrees(effectiveRotation.getPitch() - rotation.getPitch()));
                    boolean var8 = var6 < 3.0F && var7 < 3.0F;
                    if (var8) {
                        if (trapEscapeTarget.hasBlockPos()) {
                            this.entity = null;
                            BlockState blockState = mc.world.getBlockState(trapEscapeTarget.blockPos);
                            if (blockState.getBlock() instanceof LeverBlock && this.waterLever.isEnabled()) {
                                int selectedSlot = this.findWaterBucketSlot();
                                if (selectedSlot == -1) {
                                    int var11 = this.id_8684();
                                    if (var11 != -1) {
                                        int selectedSlot2 = InventoryUtil.id_4471();
                                        if (selectedSlot2 != -1 && selectedSlot2 != mc.player.getInventory().selectedSlot) {
                                            selectedSlot = selectedSlot2;
                                        }
                                    }
                                }

                                if (selectedSlot != -1) {
                                    if (this.selectedSlot == -1) {
                                        this.selectedSlot = mc.player.getInventory().selectedSlot;
                                    }

                                    mc.player.getInventory().selectedSlot = selectedSlot;
                                    BlockHitResult blockHitResult = new BlockHitResult(trapEscapeTarget.blockPos.toCenterPos(), Direction.UP, trapEscapeTarget.blockPos, false);
                                    mc.interactionManager.interactBlock(mc.player, Hand.MAIN_HAND, blockHitResult);
                                    mc.player.swingHand(Hand.MAIN_HAND);
                                    this.lastTime = System.currentTimeMillis();
                                    if (delay == 0L) {
                                        int selectedSlot2 = this.findEmptyBucketSlot();
                                        if (selectedSlot2 == -1) {
                                            selectedSlot2 = selectedSlot;
                                        }

                                        mc.player.getInventory().selectedSlot = selectedSlot2;
                                        mc.interactionManager.interactItem(mc.player, Hand.MAIN_HAND);
                                        mc.player.swingHand(Hand.MAIN_HAND);
                                        if (this.returnToSlot.isEnabled() && this.selectedSlot != -1) {
                                            mc.player.getInventory().selectedSlot = this.selectedSlot;
                                            this.selectedSlot = -1;
                                        }
                                    } else {
                                        this.idle = TrapEscapeState.WAITING;
                                        this.blockPos = trapEscapeTarget.blockPos;
                                        this.selectedSlot2 = this.selectedSlot;
                                        this.selectedSlot = -1;
                                    }

                                    return;
                                }
                            }

                            int selectedSlot = this.id_8685(blockState);
                            if (mc.player.getInventory().selectedSlot != selectedSlot) {
                                if (this.selectedSlot == -1) {
                                    this.selectedSlot = mc.player.getInventory().selectedSlot;
                                }

                                mc.player.getInventory().selectedSlot = selectedSlot;
                            }

                            if (!trapEscapeTarget.blockPos.equals(this.pos)) {
                                if (this.pos != null) {
                                    mc.interactionManager.cancelBlockBreaking();
                                }

                                this.pos = trapEscapeTarget.blockPos.toImmutable();
                                Direction direction = this.computeDirection(this.pos);
                                mc.interactionManager.attackBlock(this.pos, direction);
                                mc.player.swingHand(Hand.MAIN_HAND);
                            } else {
                                Direction direction = this.computeDirection(this.pos);
                                mc.interactionManager.updateBlockBreakingProgress(this.pos, direction);
                                mc.player.swingHand(Hand.MAIN_HAND);
                            }

                            this.lastTime = System.currentTimeMillis();
                        } else {
                            if (this.pos != null) {
                                mc.interactionManager.cancelBlockBreaking();
                                this.pos = null;
                            }

                            this.entity = trapEscapeTarget.entity;
                            boolean var16 = trapEscapeTarget.entity instanceof AbstractMinecartEntity;
                            boolean var18 = trapEscapeTarget.entity instanceof ArmorStandEntity;
                            if ((var16 || var18) && this.swordForMinecart.isEnabled()) {
                                int selectedSlot = this.id_8687();
                                if (selectedSlot != -1 && mc.player.getInventory().selectedSlot != selectedSlot) {
                                    if (this.selectedSlot == -1) {
                                        this.selectedSlot = mc.player.getInventory().selectedSlot;
                                    }

                                    mc.player.getInventory().selectedSlot = selectedSlot;
                                }
                            }

                            if (this.delay.getValue() == 0.0F) {
                                for (int i = 0; i < 4; i++) {
                                    mc.interactionManager.attackEntity(mc.player, this.entity);
                                }
                            } else {
                                mc.interactionManager.attackEntity(mc.player, this.entity);
                            }

                            mc.player.swingHand(Hand.MAIN_HAND);
                            this.lastTime = System.currentTimeMillis();
                        }
                    }
                }
            }
        }
    }

    private int id_8685(BlockState state) {
        int selectedSlot = 0;
        float miningSpeedMultiplier2 = 0.0F;
        int selectedSlot3 = 0;
        float miningSpeedMultiplier = 0.0F;
        int selectedSlot2 = 0;

        selectedSlot = mc.player.getInventory().selectedSlot;
        miningSpeedMultiplier2 = 1.0F;
        selectedSlot3 = 0;
        while (selectedSlot3 < 9) {
            miningSpeedMultiplier = mc.player.getInventory().getStack(selectedSlot3).getMiningSpeedMultiplier(state);
            if (miningSpeedMultiplier > miningSpeedMultiplier2) {
                miningSpeedMultiplier2 = miningSpeedMultiplier;
                selectedSlot = selectedSlot3;
            }

            selectedSlot3++;
        }
        selectedSlot2 = selectedSlot;
        return selectedSlot2;
    }

    private void interactBlock() {
        if (mc.player != null && mc.world != null && mc.interactionManager != null) {
            BlockPos pos3 = mc.player.getBlockPos().up(2);
            boolean var2 = false;

            for (int distance = 0; distance <= 10; distance++) {
                BlockState blockState = mc.world.getBlockState(pos3.up(distance));
                if (blockState.getBlock() instanceof TrapdoorBlock) {
                    var2 = true;
                    break;
                }
            }

            if (!var2 && this.isReplaceable()) {
                var2 = true;
            }

            if (var2) {
                BlockPos pos = null;

                for (int distance = 0; distance <= 10; distance++) {
                    BlockPos pos2 = pos3.up(distance);
                    if (mc.world.getBlockState(pos2).isAir()) {
                        pos = pos2;
                        break;
                    }
                }

                if (pos != null) {
                    int a = -1;

                    for (int a2 = 0; a2 < 9; a2++) {
                        if (mc.player.getInventory().getStack(a2).isOf(Items.OBSIDIAN)) {
                            a = a2;
                            break;
                        }
                    }

                    if (a != -1) {
                        PlacementRotation placementRotation = BlockPlaceHelper.computePlacementRotation(pos, a, ItemSwapMode.VANILLA, PlacementSwing.PLACEMENT_SWING2, 4.5F, 4.5F, new ArrayList(), this.throughWalls.isEnabled());
                        if (placementRotation != null) {
                            Rotation rotation = new Rotation(placementRotation.yaw(), placementRotation.pitch());
                            RotationController.getInstance().rotateTo(rotation, RotationSettings.SETTINGS, RotationPriority.HIGH, this);
                            RotationController.getInstance().id_8683();
                            Rotation effectiveRotation = RotationController.getInstance().getEffectiveRotation();
                            float var8 = Math.abs(MathHelper.wrapDegrees(effectiveRotation.getYaw() - rotation.getYaw()));
                            float var9 = Math.abs(MathHelper.wrapDegrees(effectiveRotation.getPitch() - rotation.getPitch()));
                            boolean var10 = var8 < 3.0F && var9 < 3.0F;
                            if (var10) {
                                int selectedSlot = mc.player.getInventory().selectedSlot;
                                mc.player.getInventory().selectedSlot = a;

                                try {
                                    mc.interactionManager.interactBlock(mc.player, Hand.MAIN_HAND, placementRotation.hitResult());
                                    mc.player.swingHand(Hand.MAIN_HAND);
                                } catch (Exception exception) {
                                }

                                if (this.returnToSlot.isEnabled()) {
                                    mc.player.getInventory().selectedSlot = selectedSlot;
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    private long getLastTime() {
        return this.lastTime;
    }

    private void onTick(TickEvent event) {
        this.tickEscape();
    }

    private TrapEscapeTarget getTrapEscapeTarget() {
        if (mc.player != null && mc.world != null) {
            ArrayList<TrapEscapeTarget> trapEscapeTargets = new ArrayList<>();
            BlockPos blockPos = mc.player.getBlockPos();
            int range = (int)Math.ceil((double)this.range.getValue());
            Vec3d eyePos = mc.player.getEyePos();
            double range2 = this.range.getValue();
            double var7 = range2 * range2;

            for (int i = -range; i <= range; i++) {
                for (int j = -range; j <= range; j++) {
                    for (int k = -range; k <= range; k++) {
                        BlockPos blockPos2 = blockPos.add(i, j, k);
                        BlockState blockState = mc.world.getBlockState(blockPos2);
                        if (!blockState.isAir()) {
                            Block block = blockState.getBlock();
                            byte var15 = -1;
                            if (block instanceof AbstractBannerBlock) {
                                var15 = 0;
                            } else if (block instanceof AbstractSignBlock) {
                                var15 = 1;
                            } else if (block instanceof LeverBlock) {
                                var15 = 2;
                            } else if (block instanceof FenceBlock) {
                                var15 = 3;
                            }

                            if (var15 != -1) {
                                Vec3d centerPos = blockPos2.toCenterPos();
                                double var17 = eyePos.squaredDistanceTo(centerPos);
                                if (var17 <= var7 && (this.throughWalls.isEnabled() || this.id_7063(blockPos2))) {
                                    trapEscapeTargets.add(new TrapEscapeTarget(blockPos2, var15, var17));
                                }
                            }
                        }
                    }
                }
            }

            for (Entity entity : mc.world.getEntities()) {
                if (entity != null && entity.isAlive()) {
                    byte var23 = -1;
                    boolean var24 = entity instanceof AbstractMinecartEntity;
                    boolean var25 = entity instanceof ArmorStandEntity;
                    if (var24 && this.breakMinecarts.isEnabled() || var25 && this.breakArmorStands.isEnabled()) {
                        if (this.id_8680(entity)) {
                            var23 = -1;
                        }
                    } else if (entity instanceof PaintingEntity) {
                        var23 = 4;
                    } else if (entity instanceof ItemFrameEntity) {
                        var23 = 5;
                    }

                    if (var23 != -2147483648 && var23 != -1) {
                        Vec3d center = entity.getBoundingBox().getCenter();
                        double var29 = eyePos.squaredDistanceTo(center);
                        if (var29 <= var7 && (this.throughWalls.isEnabled() || this.id_8696(entity))) {
                            trapEscapeTargets.add(new TrapEscapeTarget(entity, var23, var29));
                        }
                    } else if ((var24 && this.breakMinecarts.isEnabled() || var25 && this.breakArmorStands.isEnabled()) && this.id_8680(entity)) {
                        Vec3d center = entity.getBoundingBox().getCenter();
                        double var28 = eyePos.squaredDistanceTo(center);
                        if (var28 <= var7) {
                            trapEscapeTargets.add(new TrapEscapeTarget(entity, -1, var28));
                        }
                    }
                }
            }

            if (trapEscapeTargets.isEmpty()) {
                return null;
            }

            trapEscapeTargets.sort(TrapEscaperModule::id_3451);
            return (TrapEscapeTarget)trapEscapeTargets.get(0);
        } else {
            return null;
        }
    }

    private int id_8687() {
        if (mc.player == null) {
            return -1;
        }

        int i2 = -1;
        int var2 = -1;

        for (int i = 0; i < 9; i++) {
            ItemStack stack = mc.player.getInventory().getStack(i);
            if (stack.getItem() instanceof SwordItem) {
                int var5 = Cls_350(stack.getItem());
                if (var5 > var2) {
                    var2 = var5;
                    i2 = i;
                }
            }
        }

        return i2;
    }

    private static int Cls_350(Item item) {
        byte var1 = 0;

        if (item == Items.NETHERITE_SWORD) {
            var1 = 5;
        } else if (item != Items.DIAMOND_SWORD) {
            if (item == Items.IRON_SWORD) {
                var1 = 3;
            } else if (item != Items.STONE_SWORD) {
                if (item == Items.GOLDEN_SWORD) {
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

    private boolean id_8696(Entity entity) {
        if (mc.world != null && mc.player != null) {
            Vec3d center = entity.getBoundingBox().getCenter();
            BlockHitResult blockHitResult = mc.world.raycast(new RaycastContext(mc.player.getEyePos(), center, ShapeType.COLLIDER, FluidHandling.NONE, mc.player));
            return blockHitResult == null || blockHitResult.getType() == net.minecraft.util.hit.HitResult.Type.MISS;
        } else {
            return false;
        }
    }

    private int findWaterBucketSlot() {
        int var1 = 0;
        int var2 = 0;

        var1 = 0;
        loop1:
        while (true) {
            if (var1 >= 9) {
                var2 = -1;
            } else {
                if (!mc.player.getInventory().getStack(var1).isOf(Items.WATER_BUCKET)) {
                    var1++;
                    continue loop1;
                }

                var2 = var1;
            }

            return var2;
        }
    }

    private boolean id_7063(BlockPos blockPos2) {
        if (mc.world != null && mc.player != null) {
            BlockHitResult blockHitResult = mc.world
                .raycast(new RaycastContext(mc.player.getEyePos(), blockPos2.toCenterPos(), ShapeType.COLLIDER, FluidHandling.NONE, mc.player));
            return blockHitResult == null || blockHitResult.getType() == net.minecraft.util.hit.HitResult.Type.MISS || blockHitResult.getBlockPos().equals(blockPos2);
        } else {
            return false;
        }
    }

    private Direction computeDirection(BlockPos pos) {
        Vec3d position = pos.toCenterPos().subtract(mc.player.getEyePos());
        return Direction.getFacing(position.x, position.y, position.z).getOpposite();
    }

    private int id_8684() {
        int var1 = 0;
        int var2 = 0;

        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        var1 = 9;
        loop1:
        while (true) {
            if (var1 < 36) {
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

    private int findEmptyBucketSlot() {
        int var1 = 0;
        int var2 = 0;

        var1 = 0;
        loop1:
        while (true) {
            if (var1 < 9) {
                if (!mc.player.getInventory().getStack(var1).isOf(Items.BUCKET)) {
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

    private void stopBreaking() {
        if (this.pos != null && mc.interactionManager != null) {
            mc.interactionManager.cancelBlockBreaking();
        }

        this.pos = null;
        this.entity = null;
        if (this.returnToSlot.isEnabled() && this.selectedSlot != -1 && mc.player != null) {
            mc.player.getInventory().selectedSlot = this.selectedSlot;
        }

        this.selectedSlot = -1;
        RotationController.getInstance().id_8703(this);
    }

    private void restoreSlot() {
        if (this.idle != TrapEscapeState.IDLE) {
            if (this.returnToSlot.isEnabled()) {
                if (this.selectedSlot2 != -1) {
                    if (mc.player != null) {
                        mc.player.getInventory().selectedSlot = this.selectedSlot2;
                    }
                }
            }
        }

        this.idle = TrapEscapeState.IDLE;
        this.blockPos = null;
        this.selectedSlot2 = -1;
    }

    private boolean isReplaceable() {
        if (mc.player != null && mc.world != null) {
            BlockPos blockPos = mc.player.getBlockPos();

            for (int distance = 0; distance < 6; distance++) {
                BlockPos pos = blockPos.up(distance);
                BlockState blockState = mc.world.getBlockState(pos);
                if (!blockState.isAir() && blockState.getBlock() != Blocks.WATER && blockState.getBlock() != Blocks.LAVA) {
                    return false;
                }

                for (Direction direction : net.minecraft.util.math.Direction.Type.HORIZONTAL) {
                    BlockState blockState2 = mc.world.getBlockState(pos.offset(direction));
                    if (blockState2.isAir() || blockState2.isReplaceable()) {
                        return false;
                    }
                }
            }

            return true;
        } else {
            return false;
        }
    }
}
