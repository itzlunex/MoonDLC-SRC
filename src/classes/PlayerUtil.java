package us.m0vy.moondlc.m0vyguard;

import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.AxeItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.SwordItem;
import net.minecraft.item.TridentItem;
import net.minecraft.world.World;
import net.minecraft.block.Blocks;
import net.minecraft.block.Block;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.scoreboard.ScoreboardObjective;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.text.MutableText;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.scoreboard.ScoreboardDisplaySlot;
import net.minecraft.scoreboard.ReadableScoreboardScore;
import net.minecraft.scoreboard.ScoreHolder;
import net.minecraft.scoreboard.number.StyledNumberFormat;
import net.minecraft.item.MaceItem;

public final class PlayerUtil implements ClientAccess {
    private static float multiplier2;
    private static final int id_6426 = -989386861;
    private static final int id_8997 = -2121394110;

    private PlayerUtil() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }

    public static void setMultiplier2(float multiplier) {
        multiplier2 = multiplier;
    }

    public static void id_8787() {
        multiplier2 = 1.0F;
    }

    public static float getMultiplier2() {
        return multiplier2;
    }

    public static boolean id_3210() {
        if (mc.player == null) {
            return false;
        }

        ItemStack mainHandStack = mc.player.getMainHandStack();
        Item item = mainHandStack.getItem();
        return mainHandStack.isEmpty() ? false : item instanceof SwordItem || item instanceof AxeItem || item instanceof TridentItem || item instanceof MaceItem;
    }

    public static boolean id_5403() {
        return mc.player != null && mc.world != null && mc.player.input != null
            ? mc.player.forwardSpeed != 0.0 || mc.player.input.movementSideways != 0.0
            : false;
    }

    public static Block getBlock() {
        if (mc.player != null && mc.world != null) {
            BlockPos up = mc.player.getBlockPos().up();
            return getBlock(up, mc.world);
        } else {
            return null;
        }
    }

    public static boolean id_4171(LivingEntity entity) {
        return id_9004(entity, 0.0F);
    }

    public static double getMovementDirection(float playerYaw, double forward, double strafe) {
        if (forward < 0.0) {
            playerYaw += 180.0F;
        }

        float var5 = 1.0F;
        if (forward < 0.0) {
            var5 = -0.5F;
        } else if (forward > 0.0) {
            var5 = 0.5F;
        }

        if (strafe > 0.0) {
            playerYaw -= 90.0F * var5;
        }

        if (strafe < 0.0) {
            playerYaw += 90.0F * var5;
        }

        return Math.toRadians(playerYaw);
    }

    public static Block id_1726() {
        if (mc.player != null && mc.world != null) {
            BlockPos blockPos = mc.player.getBlockPos();
            return getBlock(blockPos, mc.world);
        } else {
            return null;
        }
    }

    public static Block computeBlock(double x, double y, double z) {
        return !id_9005()
            ? Blocks.AIR
            : mc.world.getBlockState(BlockPos.ofFloored(mc.player.getPos().add(x, y, z))).getBlock();
    }

    public static Block computeBlock(Entity entity) {
        if (entity == null) {
            return null;
        }

        BlockPos blockPos = entity.getBlockPos();
        return getBlock(blockPos, entity.getWorld());
    }

    public static Block id_9007(Entity entity) {
        if (entity == null) {
            return null;
        }

        BlockPos up = entity.getBlockPos().add(0, Math.round(entity.getHeight()), 0).up();
        return getBlock(up, entity.getWorld());
    }

    public static void id_9008(double var0) {
        double movementForward = mc.player.input.movementForward;
        double movementSideways = mc.player.input.movementSideways;
        float yaw = mc.player.getYaw();
        if (movementForward == 0.0 && movementSideways == 0.0) {
            mc.player.setVelocity(0.0, mc.player.getVelocity().y, 0.0);
        } else {
            if (movementForward != 0.0) {
                if (movementSideways > 0.0) {
                    yaw += movementForward > 0.0 ? -45.0F : 45.0F;
                } else if (movementSideways < 0.0) {
                    yaw += movementForward > 0.0 ? 45.0F : -45.0F;
                }

                movementSideways = 0.0;
                movementForward = movementForward > 0.0 ? 1.0 : -1.0;
            }

            double x = movementForward * var0 * Math.cos(Math.toRadians(yaw + 90.0))
                + movementSideways * var0 * Math.sin(Math.toRadians(yaw + 90.0));
            double z = movementForward * var0 * Math.sin(Math.toRadians(yaw + 90.0))
                - movementSideways * var0 * Math.cos(Math.toRadians(yaw + 90.0));
            mc.player.setVelocity(x, mc.player.getVelocity().y, z);
        }
    }

    public static boolean id_9004(LivingEntity entity, float x) {
        Box boundingBox = mc.player.getBoundingBox();
        Box box = entity.getBoundingBox().expand((double)x, 0.0, (double)x);
        return boundingBox.maxX > box.minX
            && boundingBox.maxY > box.minY
            && boundingBox.maxZ > box.minZ
            && boundingBox.minX < box.maxX
            && boundingBox.minY < box.maxY
            && boundingBox.minZ < box.maxZ;
    }

    public static Block id_9011() {
        if (mc.player != null && mc.world != null) {
            BlockPos up = mc.player.getBlockPos().down().up();
            return getBlock(up, mc.world);
        } else {
            return null;
        }
    }

    public static double id_9012() {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        return Math.hypot(mc.player.getVelocity().x, mc.player.getVelocity().z);
    }

    public static Block id_9013(Entity entity) {
        if (entity == null) {
            return null;
        }

        BlockPos down = entity.getBlockPos().down();
        return getBlock(down, entity.getWorld());
    }

    public static Block computeBlock() {
        return computeBlock(0.0, 0.0, 0.0);
    }

    public static Block getBlock(BlockPos up, World world) {
        return world.getBlockState(up).getBlock();
    }

    public static float id_9016(PlayerEntity scoreHolder) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        }

        if (scoreHolder == null) {
            return 0.0F;
        }

        if (!ServerUtil.id_4893()) {
            return scoreHolder.getHealth() + scoreHolder.getAbsorptionAmount();
        }

        ScoreboardObjective objectiveForSlot = scoreHolder.getScoreboard().getObjectiveForSlot(ScoreboardDisplaySlot.BELOW_NAME);
        if (objectiveForSlot != null) {
            ReadableScoreboardScore score = scoreHolder.getScoreboard().getScore(scoreHolder, objectiveForSlot);
            String text = ReadableScoreboardScore.getFormattedScore(score, objectiveForSlot.getNumberFormatOr(StyledNumberFormat.EMPTY)).getString();
            String text2 = text.replaceAll("[^0-9.]", "");

            try {
                return Float.parseFloat(text2);
            } catch (NumberFormatException exception) {
            }
        }

        return scoreHolder.getMaxHealth();
    }

    public static boolean id_9005() {
        if (LauncherSession.isTampered()) {
            throw null;
        } else {
            return mc.player != null && mc.world != null;
        }
    }
}
