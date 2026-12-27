package us.m0vy.moondlc.m0vyguard;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.BlockItem;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Blocks;
import net.minecraft.block.Block;
import net.minecraft.util.math.BlockPos;
import net.minecraft.client.MinecraftClient;

public class Cls_727 implements Cls_255<Cls_024> {
    public final AutoWebModule id_9970;

    public Cls_727(AutoWebModule var1) {
        this.id_9970 = var1;
    }

    @Override
    public int getPriority() {
        return 100;
    }

    private static boolean id_4652(MinecraftClient var0, BlockPos var1) {
        return var0.world.getBlockState(var1).isReplaceable();
    }

    public void onEvent(Cls_024 var1) {
        MinecraftClient var2 = MinecraftClient.getInstance();
        this.id_9970.id_4317 = false;
        if (var2.player != null && var2.world != null) {
            long var3 = var2.world.getTime();
            if (var3 < this.id_9970.id_3452) {
                this.id_9970.id_3452 = 0L;
            }

            if (!((float)(var3 - this.id_9970.id_3452) < this.id_9970.id_0914.id_0175())) {
                PlayerEntity var5 = this.id_9970.id_9816();
                if (var5 != null) {
                    ArrayList<BlockPos> var6 = new ArrayList<>();
                    ArrayList<BlockPos> var7 = new ArrayList<>();
                    this.id_9970.id_9826(var5, var6, var7);
                    List<BlockPos> var8 = var6.stream().distinct().filter(varP -> id_10652(var2, varP)).collect(Collectors.toList());
                    List<BlockPos> var9 = var7.stream().distinct().filter(varP -> id_4652(var2, varP)).collect(Collectors.toList());
                    var8 = this.id_9970.id_9827(var5, var8);
                    var9 = this.id_9970.id_9827(var5, var9);
                    if (!var8.isEmpty() || !var9.isEmpty()) {
                        boolean var10 = false;
                        if (!var8.isEmpty()) {
                            var10 = this.id_9970.id_3501(var8, List.of(Blocks.COBWEB));
                        }

                        boolean var11 = false;
                        if (!var9.isEmpty()) {
                            int var12 = this.id_9970.id_9829();
                            if (var12 != -1) {
                                ItemStack var13 = var2.player.getInventory().getStack(var12);
                                if (var13.getItem() instanceof BlockItem var14) {
                                    Block var18 = var14.getBlock();
                                    this.id_9970.id_7939.addAll(var9);
                                    var11 = this.id_9970.id_3501(var9, List.of(var18));
                                }
                            }
                        }

                        this.id_9970.id_4317 = var10 || var11;
                    }
                }
            }
        }
    }

    private static boolean id_10652(MinecraftClient var0, BlockPos var1) {
        return var0.world.getBlockState(var1).isReplaceable();
    }

    private static String[] t4ey8gs92akh(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }
}
