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

    private static boolean Cls_168() {
        return Cls_834.id_0025();
    }

    public static void id_5332(float var0) {
        id_5279 = var0;
    }

    private static Box id_8999(LivingEntity var0) {
        return var0.getBoundingBox();
    }

    public static void id_8787() {
        id_5279 = 1.0F;
    }

    public static float Cls_504() {
        return id_5279;
    }

    private static Box id_8812(Box var0, double var1, double var3, double var5) {
        return var0.expand(var1, var3, var5);
    }

    private static double Cls_005(double var0) {
        return Math.cos(var0);
    }

    private static float id_0557(ClientPlayerEntity var0) {
        return var0.getYaw();
    }

    private static Scoreboard id_8884(PlayerEntity var0) {
        return var0.getScoreboard();
    }

    public static boolean id_3210() {
        if (mc.player == null) {
            return false;
        }

        ItemStack var0 = mc.player.getMainHandStack();
        Item var1 = var0.getItem();
        return id_9001(var0) ? false : var1 instanceof SwordItem || var1 instanceof AxeItem || var1 instanceof TridentItem || var1 instanceof MaceItem;
    }

    private static boolean id_9002() {
        return Cls_834.id_0021();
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

    private static double id_2635(double var0) {
        return Math.cos(var0);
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
        float var6 = id_0557(mc.player);
        if (var2 == 0.0 && var4 == 0.0) {
            id_9009(mc.player, 0.0, mc.player.getVelocity().y, 0.0);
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

            double var7 = var2 * var0 * Cls_005(id_9010(var6 + 90.0))
                + var4 * var0 * id_8575(Math.toRadians(var6 + 90.0));
            double var9 = var2 * var0 * Math.sin(Math.toRadians(var6 + 90.0))
                - var4 * var0 * id_2635(Math.toRadians(var6 + 90.0));
            mc.player.setVelocity(var7, mc.player.getVelocity().y, var9);
        }
    }

    public static boolean id_9004(LivingEntity var0, float var1) {
        Box var2 = mc.player.getBoundingBox();
        Box var3 = id_8812(id_8999(var0), var1, 0.0, var1);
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

    private static String id_9015(String var0, int var1, int var2, int var3) {
        if (Cls_834.id_0025()) {
            throw null;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ (Integer.reverse((var1 ^ var3 ^ -1821958596) + var2 ^ var5 * -1868137587) ^ id_6426) + id_8997);
        }

        return new String(var4);
    }

    private static void id_9009(ClientPlayerEntity var0, double var1, double var3, double var5) {
        var0.setVelocity(var1, var3, var5);
    }

    private static double id_9010(double var0) {
        return Math.toRadians(var0);
    }

    public static Block id_9003(BlockPos var0, World var1) {
        return var1.getBlockState(var0).getBlock();
    }

    public static float id_9016(PlayerEntity var0) {
        if (!id_9002()) {
            Cls_834.id_0022();
            throw null;
        }

        if (var0 == null) {
            return 0.0F;
        }

        if (!Cls_238.id_4893()) {
            return var0.getHealth() + id_9017(var0);
        }

        ScoreboardObjective var1 = id_8884(var0).getObjectiveForSlot(ScoreboardDisplaySlot.BELOW_NAME);
        if (var1 != null) {
            ReadableScoreboardScore var2 = id_9018(id_9019(var0), var0, var1);
            String var3 = id_9020(ReadableScoreboardScore.getFormattedScore(var2, var1.getNumberFormatOr(StyledNumberFormat.EMPTY)));
            String var4 = var3.replaceAll("[^0-9.]", "");

            try {
                return Float.parseFloat(var4);
            } catch (NumberFormatException var8) {
            }
        }

        return TargetEspModule(var0);
    }

    public static boolean id_9005() {
        if (Cls_168()) {
            throw null;
        } else {
            return mc.player != null && mc.world != null;
        }
    }

    private static float id_9017(PlayerEntity var0) {
        return var0.getAbsorptionAmount();
    }

    private static Scoreboard id_9019(PlayerEntity var0) {
        return var0.getScoreboard();
    }

    private static float TargetEspModule(PlayerEntity var0) {
        return var0.getMaxHealth();
    }

    private static String[] fiigi865(String var0) {
        return var0.split("\u0005\u001b", -1);
    }

    private static String id_9020(MutableText var0) {
        return var0.getString();
    }

    private static double id_8575(double var0) {
        return Math.sin(var0);
    }

    private static ReadableScoreboardScore id_9018(Scoreboard var0, ScoreHolder var1, ScoreboardObjective var2) {
        return var0.getScore(var1, var2);
    }

    private static boolean id_9001(ItemStack var0) {
        return var0.isEmpty();
    }
}
