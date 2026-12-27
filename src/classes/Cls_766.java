package us.m0vy.moondlc.m0vyguard;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.entity.Entity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.consume.UseAction;
import net.minecraft.block.Blocks;
import net.minecraft.block.Block;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.math.Vec3d;
import net.minecraft.block.BlockState;
import net.minecraft.client.MinecraftClient;
import net.minecraft.world.RaycastContext;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.component.ComponentMap;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;

public class Cls_766 implements Cls_595 {
    private static Pattern id_11091 = Pattern.compile("^[a-zA-Z0-9_]{3,16}$");

    public static boolean Cls_659(Entity var0) {
        return id_11094(var0, 0.0F);
    }

    public static boolean id_2260() {
        if (mc.player != null && mc.player.isUsingItem()) {
            ItemStack var0 = mc.player.getActiveItem();
            if (var0.isEmpty()) {
                return false;
            }

            if (var0.getComponents().contains(DataComponentTypes.FOOD)) {
                return true;
            }

            UseAction var1 = var0.getUseAction();
            return var1 == UseAction.EAT || var1 == UseAction.DRINK;
        } else {
            return false;
        }
    }

    public static boolean id_11097(Vec3d var0) {
        BlockHitResult var1 = mc.world
            .raycast(new RaycastContext(mc.getCameraEntity().getEyePos(), var0, ShapeType.OUTLINE, FluidHandling.NONE, mc.getCameraEntity()));
        return var1 == null || var1.getType() == Type.MISS;
    }

    public static boolean id_11099() {
        if (mc.player == null) {
            int var4 = 0;
            if (Cls_834.id_0661() == 0) {
                var4 = 0 ^ 'ꊑ';
            }

            return var4 != 0;
        } else {
            return mc.world == null
                ? false
                : mc.player.isSubmergedInWater() || mc.world.getBlockState(mc.player.getBlockPos().add(0, 0, 0)).getBlock() == Blocks.WATER;
        }
    }

    public static boolean id_11094(Entity var0, float var1) {
        Box var2 = mc.player.getBoundingBox();
        Box var3 = var0.getBoundingBox().expand(var1, 0.0, var1);
        int var8 = var2.maxX > var3.minX
                && var2.maxY > var3.minY
                && var2.maxZ > var3.minZ
                && var2.minX < var3.maxX
                && var2.minY < var3.maxY
                && var2.minZ < var3.maxZ
            ? 1
            : 0;
        if (Cls_834.id_0661() == 0) {
            var8 ^= 32320;
        }

        return var8 != 0;
    }

    private static boolean id_11096(Box var0, BlockPos var1) {
        return var0.intersects(new Box(var1)) && mc.world != null && mc.world.getBlockState(var1).getBlock() == Blocks.COBWEB;
    }

    public static boolean id_3208(String var0) {
        return id_11091.matcher(var0).matches();
    }

    public static boolean id_2064() {
        boolean var2 = false;

        if (mc.player != null) {
            Box var0 = mc.player.getBoundingBox();
            BlockPos var1 = mc.player.getBlockPos();
            var2 = id_11102(var1).stream().anyMatch(varP -> id_11096(var0, varP));
        } else {
            var2 = false;
        }

        return var2;
    }

    public static Block id_0967(float var0, float var1, float var2) {
        Vec3d var3 = mc.player.getPos();
        return mc.world
            .getBlockState(new BlockPos(new Vec3i((int)(var3.x + var0), (int)(var3.y + var1), (int)(var3.z + var2))))
            .getBlock();
    }

    public static List<BlockPos> id_11102(BlockPos var0) {
        ArrayList var1 = new ArrayList();

        for (int var2 = var0.getX() - 2; var2 <= var0.getX() + 2; var2++) {
            for (int var3 = var0.getY() - 1; var3 <= var0.getY() + 4; var3++) {
                for (int var4 = var0.getZ() - 2; var4 <= var0.getZ() + 2; var4++) {
                    var1.add(new BlockPos(var2, var3, var4));
                }
            }
        }

        return var1;
    }
}
