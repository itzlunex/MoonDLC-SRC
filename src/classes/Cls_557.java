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

public final class Cls_557 implements Cls_412 {
    private static float id_5279;
    private static final int id_6426 = -989386861;
    private static final int id_8997 = -2121394110;

    private Cls_557() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }

    public static void id_5332(float var0) {
        id_5279 = var0;
    }

    public static void id_8787() {
        id_5279 = 1.0F;
    }

    public static float Cls_504() {
        return id_5279;
    }

    public static boolean id_3210() {
        if (mc.player == null) {
            return false;
        }

        ItemStack var0 = mc.player.getMainHandStack();
        Item var1 = var0.getItem();
        return var0.isEmpty() ? false : var1 instanceof SwordItem || var1 instanceof AxeItem || var1 instanceof TridentItem || var1 instanceof MaceItem;
    }

    public static boolean id_5403() {
        return mc.player != null && mc.world != null && mc.player.input != null
            ? mc.player.forwardSpeed != 0.0 || mc.player.input.movementSideways != 0.0
            : false;
    }

    public static Block id_7901() {
        if (mc.player != null && mc.world != null) {
            BlockPos var0 = mc.player.getBlockPos().up();
            return id_9003(var0, mc.world);
        } else {
            return null;
        }
    }

    public static boolean id_4171(LivingEntity var0) {
        return id_9004(var0, 0.0F);
    }

    public static double id_2209(float var0, double var1, double var3) {
        if (var1 < 0.0) {
            var0 += 180.0F;
        }

        float var5 = 1.0F;
        if (var1 < 0.0) {
            var5 = -0.5F;
        } else if (var1 > 0.0) {
            var5 = 0.5F;
        }

        if (var3 > 0.0) {
            var0 -= 90.0F * var5;
        }

        if (var3 < 0.0) {
            var0 += 90.0F * var5;
        }

        return Math.toRadians(var0);
    }

    public static Block id_1726() {
        if (mc.player != null && mc.world != null) {
            BlockPos var0 = mc.player.getBlockPos();
            return id_9003(var0, mc.world);
        } else {
            return null;
        }
    }

    public static Block id_8746(double var0, double var2, double var4) {
        return !id_9005()
            ? Blocks.AIR
            : mc.world.getBlockState(BlockPos.ofFloored(mc.player.getPos().add(var0, var2, var4))).getBlock();
    }

    public static Block id_9006(Entity var0) {
        if (var0 == null) {
            return null;
        }

        BlockPos var1 = var0.getBlockPos();
        return id_9003(var1, var0.getWorld());
    }

    public static Block id_9007(Entity var0) {
        if (var0 == null) {
            return null;
        }

        BlockPos var1 = var0.getBlockPos().add(0, Math.round(var0.getHeight()), 0).up();
        return id_9003(var1, var0.getWorld());
    }

    public static void id_9008(double var0) {
        double var2 = mc.player.input.movementForward;
        double var4 = mc.player.input.movementSideways;
        float var6 = mc.player.getYaw();
        if (var2 == 0.0 && var4 == 0.0) {
            mc.player.setVelocity(0.0, mc.player.getVelocity().y, 0.0);
        } else {
            if (var2 != 0.0) {
                if (var4 > 0.0) {
                    var6 += var2 > 0.0 ? -45.0F : 45.0F;
                } else if (var4 < 0.0) {
                    var6 += var2 > 0.0 ? 45.0F : -45.0F;
                }

                var4 = 0.0;
                var2 = var2 > 0.0 ? 1.0 : -1.0;
            }

            double var7 = var2 * var0 * Math.cos(Math.toRadians(var6 + 90.0))
                + var4 * var0 * Math.sin(Math.toRadians(var6 + 90.0));
            double var9 = var2 * var0 * Math.sin(Math.toRadians(var6 + 90.0))
                - var4 * var0 * Math.cos(Math.toRadians(var6 + 90.0));
            mc.player.setVelocity(var7, mc.player.getVelocity().y, var9);
        }
    }

    public static boolean id_9004(LivingEntity var0, float var1) {
        Box var2 = mc.player.getBoundingBox();
        Box var3 = var0.getBoundingBox().expand((double)var1, 0.0, (double)var1);
        return var2.maxX > var3.minX
            && var2.maxY > var3.minY
            && var2.maxZ > var3.minZ
            && var2.minX < var3.maxX
            && var2.minY < var3.maxY
            && var2.minZ < var3.maxZ;
    }

    public static Block id_9011() {
        if (mc.player != null && mc.world != null) {
            BlockPos var0 = mc.player.getBlockPos().down().up();
            return id_9003(var0, mc.world);
        } else {
            return null;
        }
    }

    public static double id_9012() {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        return Math.hypot(mc.player.getVelocity().x, mc.player.getVelocity().z);
    }

    public static Block id_9013(Entity var0) {
        if (var0 == null) {
            return null;
        }

        BlockPos var1 = var0.getBlockPos().down();
        return id_9003(var1, var0.getWorld());
    }

    public static Block id_9014() {
        return id_8746(0.0, 0.0, 0.0);
    }

    public static Block id_9003(BlockPos var0, World var1) {
        return var1.getBlockState(var0).getBlock();
    }

    public static float id_9016(PlayerEntity var0) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        if (var0 == null) {
            return 0.0F;
        }

        if (!Cls_238.id_4893()) {
            return var0.getHealth() + var0.getAbsorptionAmount();
        }

        ScoreboardObjective var1 = var0.getScoreboard().getObjectiveForSlot(ScoreboardDisplaySlot.BELOW_NAME);
        if (var1 != null) {
            ReadableScoreboardScore var2 = var0.getScoreboard().getScore(var0, var1);
            String var3 = ReadableScoreboardScore.getFormattedScore(var2, var1.getNumberFormatOr(StyledNumberFormat.EMPTY)).getString();
            String var4 = var3.replaceAll("[^0-9.]", "");

            try {
                return Float.parseFloat(var4);
            } catch (NumberFormatException var8) {
            }
        }

        return var0.getMaxHealth();
    }

    public static boolean id_9005() {
        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return mc.player != null && mc.world != null;
        }
    }
}
