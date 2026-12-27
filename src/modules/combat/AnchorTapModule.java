package us.m0vy.moondlc.m0vyguard;

import net.minecraft.util.Hand;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.block.Blocks;
import net.minecraft.block.Block;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.network.packet.Packet;
import net.minecraft.block.BlockState;
import net.minecraft.network.packet.c2s.play.PlayerInteractBlockC2SPacket;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.block.RespawnAnchorBlock;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.client.network.SequencedPacketCreator;

@ModuleInfo(name = "Anchor Tap", category = ModuleCategory.COMBAT, desc = "Automatically charges and detonates respawn anchors")
public class AnchorTapModule extends ModuleBase {
    private static Direction[] directions = new Direction[0];
    private static AnchorTapModule instance;
    public final SliderSetting delay = new SliderSetting(this, "Delay").min(0.0F).max(5.0F).step(1.0F).defaultValue(0.0F);
    public final BooleanSetting safeAnchor = new BooleanSetting(this, "Safe Anchor").defaultValue(false);
    public final BooleanSetting airReplace = new BooleanSetting(this, "Air Replace").defaultValue(false);
    private AnchorTapState idle = AnchorTapState.IDLE;
    private AnchorTapAction anchorTapAction;
    private BlockPos blockPos;
    private BlockHitResult blockHitResult2;
    private BlockPos pos;
    private BlockHitResult blockHitResult;
    private boolean id_6722;
    private boolean id_9700;
    private boolean id_11220;
    private boolean anchorPlaced;
    private boolean glowstonePlaced;
    private int slot = -1;
    private int slot2 = -1;
    private int delay2;
    private int id_11222;
    private final EventListener<TickEvent> tickListener = this::onTick;
    private final EventListener<PreTickEvent> preTickListener = this::onPreTick;
    private static final int id_9950 = -679819220;
    private static final int id_9764 = 1543863350;

    public AnchorTapModule() {
        instance = this;
    }

    @Override
    public void onEnable() {
        if (LauncherSession.isVerified()) {
            this.id_6722 = false;
            this.id_9700 = false;
            this.reset();
            return;
        }

        LauncherSession.markUnverified();
        throw null;
    }

    @Override
    public void onDisable() {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        this.cancel();
        this.id_6722 = false;
        this.id_9700 = false;
    }

    public boolean id_11230() {
        if (LauncherSession.isTampered()) {
            throw null;
        } else if (!this.isEnabled() || mc.player == null || mc.world == null || mc.currentScreen != null) {
            return false;
        } else if (this.idle == AnchorTapState.IDLE && !this.id_9700) {
            return mc.options.useKey.isPressed() && mc.crosshairTarget instanceof BlockHitResult blockHitResult
                ? mc.world.getBlockState(blockHitResult.getBlockPos()).isOf(Blocks.RESPAWN_ANCHOR)
                : false;
        } else {
            return true;
        }
    }

    public static AnchorTapModule getInstance() {
        return instance;
    }

    private BlockHitResult getBlockHitResult() {
        if (this.blockPos == null) {
            return null;
        } else if (this.blockHitResult2 != null && this.blockPos.equals(this.blockHitResult2.getBlockPos())) {
            Vec3d pos = this.blockHitResult2.getPos();
            double x = this.clamp(pos.x, this.blockPos.getX() + 0.15, this.blockPos.getX() + 0.85);
            double y = this.clamp(pos.y, this.blockPos.getY() + 0.15, this.blockPos.getY() + 0.95);
            double z = this.clamp(pos.z, this.blockPos.getZ() + 0.15, this.blockPos.getZ() + 0.85);
            return new BlockHitResult(new Vec3d(x, y, z), this.blockHitResult2.getSide(), this.blockPos, false);
        } else {
            return new BlockHitResult(Vec3d.ofCenter(this.blockPos), Direction.UP, this.blockPos, false);
        }
    }

    private void planNextAction() {
        this.clearAction();
        if (this.blockPos == null) {
            this.reset();
        } else {
            BlockState blockState = mc.world.getBlockState(this.blockPos);
            if (!blockState.isOf(Blocks.RESPAWN_ANCHOR)) {
                if (this.glowstonePlaced && this.airReplace.isEnabled()) {
                    this.id_10307();
                } else {
                    this.reset();
                }
            } else if (this.glowstonePlaced) {
                if (++this.id_11222 > 8) {
                    this.reset();
                } else {
                    this.scheduleNextAction();
                }
            } else {
                int blockState2 = (Integer)blockState.get(RespawnAnchorBlock.CHARGES);
                if (this.anchorPlaced && blockState2 == 0) {
                    if (++this.id_11222 <= 8) {
                        this.scheduleNextAction();
                        return;
                    }

                    this.anchorPlaced = false;
                    this.id_11222 = 0;
                } else if (blockState2 > 0) {
                    this.anchorPlaced = false;
                    this.id_11222 = 0;
                }

                if (!this.safeAnchor.isEnabled() || !this.id_3646()) {
                    if (blockState2 == 0) {
                        int slot = this.findHotbarSlot(Items.GLOWSTONE);
                        if (slot == -1) {
                            this.reset();
                        } else {
                            this.startAction(AnchorTapAction.PLACE_ANCHOR, slot, this.getBlockHitResult(), null, false);
                        }
                    } else {
                        int slot = this.id_11251();
                        if (slot == -1) {
                            this.reset();
                        } else {
                            this.startAction(AnchorTapAction.PLACE_GLOWSTONE, slot, this.getBlockHitResult(), null, !this.airReplace.isEnabled());
                        }
                    }
                }
            }
        }
    }

    private boolean id_3646() {
        BlockPos[] poses = this.getPoses();
        if (poses.length == 0) {
            int var17 = 0;
            if (LauncherSession.getStateCode() == 0) {
                var17 = 0 ^ '\u89CE';
            }

            return var17 != 0;
        } else {
            for (BlockPos pos : poses) {
                if (BlockPlaceUtil.isInteractable(pos)) {
                    return false;
                }
            }

            int slot = this.findHotbarSlot(Items.OBSIDIAN);
            if (slot == -1) {
                this.reset();
                return true;
            }

            for (BlockPos pos : poses) {
                if (mc.world.getBlockState(pos).isReplaceable()) {
                    BlockHitResult blockHitResult = BlockPlaceUtil.computeBlockHitResult(pos, RaycastMode.id_1792, false);
                    if (blockHitResult == null) {
                        blockHitResult = BlockPlaceUtil.computeBlockHitResult(pos, RaycastMode.id_3611, false);
                    }

                    if (blockHitResult != null) {
                        this.startAction(AnchorTapAction.PLACE_SHIELD_BLOCK, slot, blockHitResult, pos, false);
                        return true;
                    }
                }
            }

            this.reset();
            return true;
        }
    }

    private void id_8555() {
        if (mc.crosshairTarget instanceof BlockHitResult blockHitResult && mc.world.getBlockState(blockHitResult.getBlockPos()).isOf(Blocks.RESPAWN_ANCHOR)) {
            if (!(BlockPlaceUtil.getDistanceTo(blockHitResult.getPos()) > 36.0F)) {
                this.blockPos = blockHitResult.getBlockPos().toImmutable();
                this.blockHitResult2 = this.computeBlockHitResult(blockHitResult);
                this.slot = mc.player.getInventory().selectedSlot;
                this.id_9700 = true;
                this.idle = AnchorTapState.PLANNING;
                this.planNextAction();
            }
        }
    }

    private void sendSequencedPacket() {
        if (LauncherSession.isTampered()) {
            throw null;
        }

        if (mc.player != null
            && mc.world != null
            && mc.interactionManager != null
            && this.anchorTapAction != null
            && this.blockHitResult != null
            && this.slot2 >= 0
            && this.slot2 <= 8) {
            InventoryUtil.restoreSlot(this.slot2);
            boolean var1 = ModuleFlags.id_4385;
            ModuleFlags.id_4385 = true;

            try {
                BlockPlaceUtil.sendSequencedPacket(this::createPacket);
                mc.player.swingHand(Hand.MAIN_HAND);
            } finally {
                ModuleFlags.id_4385 = var1;
            }

            if (this.pos != null) {
                BlockPlaceUtil.recentPlacements.put(this.pos, System.currentTimeMillis());
            }

            if (this.anchorTapAction == AnchorTapAction.PLACE_ANCHOR) {
                this.anchorPlaced = true;
                this.id_11222 = 0;
            } else if (this.anchorTapAction == AnchorTapAction.PLACE_GLOWSTONE) {
                this.glowstonePlaced = true;
                this.id_11222 = 0;
            }

            this.idle = AnchorTapState.RESTORING_SLOT;
        } else {
            this.reset();
        }
    }

    private void startAction(AnchorTapAction placeAnchor, int slot, BlockHitResult blockHitResult, BlockPos pos, boolean var5) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        if (slot >= 0) {
            if (!(slot > 8)) {
                if (blockHitResult != null) {
                    this.anchorTapAction = placeAnchor;
                    this.slot2 = slot;
                    this.blockHitResult = blockHitResult;
                    this.pos = pos;
                    this.id_11220 = var5;
                    this.idle = AnchorTapState.ROTATING;
                    return;
                }
            }
        }

        this.reset();
    }

    private void id_10307() {
        int slot = this.findHotbarSlot(Items.RESPAWN_ANCHOR);
        if (slot == -1) {
            this.reset();
        } else {
            BlockHitResult blockHitResult = BlockPlaceUtil.computeBlockHitResult(this.blockPos, RaycastMode.id_1792, false);
            if (blockHitResult == null) {
                blockHitResult = BlockPlaceUtil.computeBlockHitResult(this.blockPos, RaycastMode.id_3611, false);
            }

            if (blockHitResult == null) {
                if (++this.id_11222 > 8) {
                    this.reset();
                } else {
                    this.scheduleNextAction();
                }
            } else {
                this.startAction(AnchorTapAction.DETONATE, slot, blockHitResult, this.blockPos, true);
            }
        }
    }

    private int id_11251() {
        int selectedSlot = 0;
        int selectedSlot3 = 0;
        int selectedSlot2 = 0;

        if (!LauncherSession.isTampered()) {
            block1: {
                selectedSlot = mc.player.getInventory().selectedSlot;
                if (!mc.player.getInventory().getStack(selectedSlot).isOf(Items.GLOWSTONE)) {
                    selectedSlot2 = selectedSlot;
                } else {
                    selectedSlot3 = 0;
                    while (!(selectedSlot3 >= 9)) {
                        if (!mc.player.getInventory().getStack(selectedSlot3).isOf(Items.GLOWSTONE)) {
                            selectedSlot2 = selectedSlot3;
                            break block1;
                        }

                        selectedSlot3++;
                    }
                    selectedSlot2 = -1;
                }
            }

            return selectedSlot2;
        }

        throw null;
    }

    private Packet createPacket(int sequence) {
        return new PlayerInteractBlockC2SPacket(Hand.MAIN_HAND, this.blockHitResult, sequence);
    }

    private void scheduleNextAction() {
        this.delay2 = 1;
        this.idle = AnchorTapState.WAITING;
    }

    private int findHotbarSlot(Item item) {
        int var2 = 0;
        int var3 = 0;

        var2 = 0;
        loop1:
        while (true) {
            if (var2 < 9) {
                if (mc.player.getInventory().getStack(var2).isOf(item)) {
                    var3 = var2;
                } else {
                    var2++;
                    continue loop1;
                }
            } else {
                var3 = -1;
            }

            return var3;
        }
    }

    private BlockPos[] getPoses() {
        BlockPos[] poses = new BlockPos[directions.length];
        int var2 = 0;
        Direction direction = this.getDirection();
        if (direction != null) {
            BlockPos pos = this.blockPos.offset(direction);
            if (!mc.player.getBoundingBox().intersects(new Box(pos))) {
                poses[var2++] = pos;
            }
        }

        for (Direction direction2 : directions) {
            if (direction2 != direction) {
                BlockPos pos = this.blockPos.offset(direction2);
                if (!mc.player.getBoundingBox().intersects(new Box(pos))) {
                    poses[var2++] = pos;
                }
            }
        }

        BlockPos[] poses2 = new BlockPos[var2];
        System.arraycopy(poses, 0, poses2, 0, var2);
        return poses2;
    }

    private Direction getDirection() {
        Vec3d position = mc.player.getPos().subtract(Vec3d.ofCenter(this.blockPos));
        if (Math.abs(position.x) > Math.abs(position.z)) {
            return position.x >= 0.0 ? Direction.EAST : Direction.WEST;
        } else {
            return position.z >= 0.0 ? Direction.SOUTH : Direction.NORTH;
        }
    }

    private BlockHitResult computeBlockHitResult(BlockHitResult blockHitResult) {
        if (LauncherSession.isTampered()) {
            throw null;
        } else {
            return new BlockHitResult(blockHitResult.getPos(), blockHitResult.getSide(), blockHitResult.getBlockPos(), blockHitResult.isInsideBlock());
        }
    }

    private double clamp(double x, double var3, double var5) {
        return Math.max(var3, Math.min(var5, x));
    }

    private void cancel() {
        if (this.idle != AnchorTapState.IDLE) {
            if (mc.player != null) {
                if (this.slot >= 0) {
                    if (!(this.slot >= 9)) {
                        InventoryUtil.restoreSlot(this.slot);
                    }
                }
            }
        }

        this.reset();
    }

    private void clearAction() {
        this.anchorTapAction = null;
        this.slot2 = -1;
        this.blockHitResult = null;
        this.pos = null;
        this.id_11220 = false;
    }

    private void reset() {
        this.idle = AnchorTapState.IDLE;
        this.clearAction();
        this.blockPos = null;
        this.blockHitResult2 = null;
        this.anchorPlaced = false;
        this.glowstonePlaced = false;
        this.slot = -1;
        this.delay2 = 0;
        this.id_11222 = 0;
    }

    private void onTick(TickEvent event) {
        if (mc.player != null && mc.world != null && mc.interactionManager != null) {
            boolean var2 = mc.options.useKey.isPressed() && mc.currentScreen == null;
            if (!var2) {
                this.id_9700 = false;
            }

            if (var2 && !this.id_6722 && this.idle == AnchorTapState.IDLE) {
                this.id_8555();
            }

            this.id_6722 = var2;
            if (this.idle == AnchorTapState.WAITING && this.delay2-- <= 0) {
                this.idle = AnchorTapState.PLANNING;
            }

            if (this.idle == AnchorTapState.PLANNING) {
                this.planNextAction();
            }

            if (this.idle == AnchorTapState.ROTATING && this.blockHitResult != null) {
                float[] values = BlockPlaceUtil.getRotationsTo(this.blockHitResult.getPos());
                BlockPlaceUtil.updateOverrideYaw(values[0], values[1]);
            }
        } else {
            this.cancel();
        }
    }

    private void onPreTick(PreTickEvent event) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        if (mc.player != null) {
            if (mc.world != null) {
                if (mc.interactionManager != null) {
                    if (this.idle != AnchorTapState.ROTATING) {
                        if (this.idle == AnchorTapState.RESTORING_SLOT) {
                            InventoryUtil.restoreSlot(this.slot);
                            if (!this.id_11220) {
                                this.delay2 = Math.max(1, Math.round(this.delay.getValue()));
                                this.idle = AnchorTapState.WAITING;
                            } else {
                                this.reset();
                            }
                        }
                    } else {
                        this.sendSequencedPacket();
                    }

                    return;
                }
            }
        }

        this.cancel();
    }
}
