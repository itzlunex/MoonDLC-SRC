package us.m0vy.moondlc.m0vyguard;

import net.minecraft.util.Hand;
import net.minecraft.item.BlockItem;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.block.FallingBlock;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.block.BlockState;
import net.minecraft.util.hit.BlockHitResult;
import us.movy.moondlc.Moondlc;

@ModuleInfo(name = "Scaffold", category = ModuleCategory.id_2773, desc = "Places blocks under you while moving")
public class ScaffoldModule extends ModuleBase {
    private static final double REACH_SQUARED = 4.5 * 4.5;

    private final Cls_214 rotate = new Cls_214(this, "Rotate").id_0305(true);
    private final Cls_214 autoSwitch = new Cls_214(this, "Auto Switch").id_0305(true);
    private final Cls_214 switchBack = new Cls_214(this, "Switch Back").id_0305(true);
    private final Cls_214 tower = new Cls_214(this, "Tower").id_0305(true);
    private final Cls_214 swing = new Cls_214(this, "Swing").id_0305(true);
    private final Cls_366 delay = new Cls_366(this, "Delay")
        .id_0154(0.0F)
        .id_0155(5.0F)
        .id_0156(1.0F)
        .id_0157(0.0F);
    private final Cls_255<Cls_024> onTick = this::handleTick;

    private int cooldown;
    private int floorY;

    @Override
    public void nt() {
        this.cooldown = 0;
        if (mc.player != null) {
            this.floorY = mc.player.getBlockY() - 1;
        }
    }

    private void handleTick(Cls_024 event) {
        if (mc.player == null || mc.world == null || mc.interactionManager == null || mc.currentScreen != null) {
            return;
        }

        int below = mc.player.getBlockY() - 1;
        boolean towering = this.tower.id_0179() && mc.options.jumpKey.isPressed() && !this.isMoving();
        if (mc.player.isOnGround() || towering || below < this.floorY) {
            this.floorY = below;
        }

        if (this.cooldown > 0) {
            this.cooldown--;
            return;
        }

        BlockPos target = new BlockPos(mc.player.getBlockX(), this.floorY, mc.player.getBlockZ());
        if (!this.isReplaceable(target)) {
            return;
        }

        BlockHitResult hit = this.findPlacement(target);
        int slot = this.findBlockSlot();
        if (hit != null && slot != -1) {
            this.place(hit, slot);
        }
    }

    private void place(BlockHitResult hit, int slot) {
        if (this.rotate.id_0179()) {
            Vec3d delta = hit.getPos().subtract(mc.player.getEyePos());
            double horizontal = Math.sqrt(delta.x * delta.x + delta.z * delta.z);
            float yaw = (float)Math.toDegrees(Math.atan2(delta.z, delta.x)) - 90.0F;
            float pitch = (float)-Math.toDegrees(Math.atan2(delta.y, horizontal));
            Moondlc.getInstance()
                .getRotationHandler()
                .id_3495(new Cls_772(yaw, pitch), Cls_299.id_3496, 180.0F, 180.0F, 180.0F, Cls_294.id_3497);
        }

        int previous = mc.player.getInventory().selectedSlot;
        mc.player.getInventory().selectedSlot = slot;
        boolean placed = mc.interactionManager.interactBlock(mc.player, Hand.MAIN_HAND, hit).isAccepted();
        if (placed) {
            if (this.swing.id_0179()) {
                mc.player.swingHand(Hand.MAIN_HAND);
            }
            this.cooldown = Math.round(this.delay.id_0175());
        }
        if (this.switchBack.id_0179() || !placed) {
            mc.player.getInventory().selectedSlot = previous;
        }
    }

    /** Finds a face to place against for the target, or for a neighbour that would connect to it. */
    private BlockHitResult findPlacement(BlockPos target) {
        BlockHitResult direct = this.supportFor(target);
        if (direct != null) {
            return direct;
        }

        BlockHitResult best = null;
        double bestDistance = Double.MAX_VALUE;
        for (Direction side : Direction.values()) {
            BlockPos step = target.offset(side);
            if (side == Direction.UP || !this.isReplaceable(step)) {
                continue;
            }
            BlockHitResult hit = this.supportFor(step);
            if (hit != null) {
                double distance = mc.player.getEyePos().squaredDistanceTo(hit.getPos());
                if (distance < bestDistance) {
                    bestDistance = distance;
                    best = hit;
                }
            }
        }
        return best;
    }

    private BlockHitResult supportFor(BlockPos pos) {
        for (Direction side : Direction.values()) {
            BlockPos support = pos.offset(side);
            BlockState state = mc.world.getBlockState(support);
            // Block entities (chests, furnaces...) would open instead of being placed against.
            if (state.isReplaceable() || state.hasBlockEntity() || state.getCollisionShape(mc.world, support).isEmpty()) {
                continue;
            }
            Direction face = side.getOpposite();
            Vec3d point = Vec3d.ofCenter(support)
                .add(face.getOffsetX() * 0.5, face.getOffsetY() * 0.5, face.getOffsetZ() * 0.5);
            if (mc.player.getEyePos().squaredDistanceTo(point) <= REACH_SQUARED) {
                return new BlockHitResult(point, face, support, false);
            }
        }
        return null;
    }

    private int findBlockSlot() {
        int selected = mc.player.getInventory().selectedSlot;
        if (this.isUsableBlock(mc.player.getInventory().getStack(selected))) {
            return selected;
        }
        if (this.autoSwitch.id_0179()) {
            for (int slot = 0; slot < 9; slot++) {
                if (this.isUsableBlock(mc.player.getInventory().getStack(slot))) {
                    return slot;
                }
            }
        }
        return -1;
    }

    private boolean isUsableBlock(ItemStack stack) {
        return !stack.isEmpty()
            && stack.getItem() instanceof BlockItem item
            && !(item.getBlock() instanceof FallingBlock)
            && !item.getBlock().getDefaultState().hasBlockEntity()
            && item.getBlock().getDefaultState().isFullCube(mc.world, BlockPos.ORIGIN);
    }

    private boolean isReplaceable(BlockPos pos) {
        return mc.world.getBlockState(pos).isReplaceable();
    }

    private boolean isMoving() {
        return mc.player.input.movementForward != 0.0F || mc.player.input.movementSideways != 0.0F;
    }
}
