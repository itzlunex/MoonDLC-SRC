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

public class EntityUtil implements ClientHolder {
    private static Pattern pattern = Pattern.compile("^[a-zA-Z0-9_]{3,16}$");

    public static boolean Cls_659(Entity entity) {
        return id_11094(entity, 0.0F);
    }

    public static boolean isUsingItem() {
        if (mc.player != null && mc.player.isUsingItem()) {
            ItemStack activeItem = mc.player.getActiveItem();
            if (activeItem.isEmpty()) {
                return false;
            }

            if (activeItem.getComponents().contains(DataComponentTypes.FOOD)) {
                return true;
            }

            UseAction useAction = activeItem.getUseAction();
            return useAction == UseAction.EAT || useAction == UseAction.DRINK;
        } else {
            return false;
        }
    }

    public static boolean id_11097(Vec3d end) {
        BlockHitResult blockHitResult = mc.world
            .raycast(new RaycastContext(mc.getCameraEntity().getEyePos(), end, ShapeType.OUTLINE, FluidHandling.NONE, mc.getCameraEntity()));
        return blockHitResult == null || blockHitResult.getType() == Type.MISS;
    }

    public static boolean isSubmergedInWater() {
        if (mc.player == null) {
            int var4 = 0;
            if (LauncherSession.getStateCode() == 0) {
                var4 = 0 ^ 'ꊑ';
            }

            return var4 != 0;
        } else {
            return mc.world == null
                ? false
                : mc.player.isSubmergedInWater() || mc.world.getBlockState(mc.player.getBlockPos().add(0, 0, 0)).getBlock() == Blocks.WATER;
        }
    }

    public static boolean id_11094(Entity entity, float x) {
        Box boundingBox = mc.player.getBoundingBox();
        Box box = entity.getBoundingBox().expand(x, 0.0, x);
        int var8 = boundingBox.maxX > box.minX
                && boundingBox.maxY > box.minY
                && boundingBox.maxZ > box.minZ
                && boundingBox.minX < box.maxX
                && boundingBox.minY < box.maxY
                && boundingBox.minZ < box.maxZ
            ? 1
            : 0;
        if (LauncherSession.getStateCode() == 0) {
            var8 ^= 32320;
        }

        return var8 != 0;
    }

    private static boolean id_11096(Box boundingBox, BlockPos pos) {
        return boundingBox.intersects(new Box(pos)) && mc.world != null && mc.world.getBlockState(pos).getBlock() == Blocks.COBWEB;
    }

    public static boolean id_3208(String rawName) {
        return pattern.matcher(rawName).matches();
    }

    public static boolean id_2064() {
        boolean var2 = false;

        if (mc.player != null) {
            Box boundingBox = mc.player.getBoundingBox();
            BlockPos blockPos = mc.player.getBlockPos();
            var2 = findPoses(blockPos).stream().anyMatch(varP -> id_11096(boundingBox, varP));
        } else {
            var2 = false;
        }

        return var2;
    }

    public static Block computeBlock(float var0, float var1, float var2) {
        Vec3d pos = mc.player.getPos();
        return mc.world
            .getBlockState(new BlockPos(new Vec3i((int)(pos.x + var0), (int)(pos.y + var1), (int)(pos.z + var2))))
            .getBlock();
    }

    public static List<BlockPos> findPoses(BlockPos blockPos) {
        ArrayList list = new ArrayList();

        for (int i = blockPos.getX() - 2; i <= blockPos.getX() + 2; i++) {
            for (int j = blockPos.getY() - 1; j <= blockPos.getY() + 4; j++) {
                for (int k = blockPos.getZ() - 2; k <= blockPos.getZ() + 2; k++) {
                    list.add(new BlockPos(i, j, k));
                }
            }
        }

        return list;
    }
}
