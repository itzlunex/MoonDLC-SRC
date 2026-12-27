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

public class AutoWebTickListener implements EventListener<TickEvent> {
    public final AutoWebModule autoWebModule;

    public AutoWebTickListener(AutoWebModule autoWebModule) {
        this.autoWebModule = autoWebModule;
    }

    @Override
    public int getPriority() {
        return 100;
    }

    public void onEvent(TickEvent event) {
        MinecraftClient client = MinecraftClient.getInstance();
        this.autoWebModule.id_4317 = false;
        if (client.player != null && client.world != null) {
            long time = client.world.getTime();
            if (time < this.autoWebModule.time) {
                this.autoWebModule.time = 0L;
            }

            if (!((float)(time - this.autoWebModule.time) < this.autoWebModule.delayPerAction.getValue())) {
                PlayerEntity entity = this.autoWebModule.getPlayer();
                if (entity != null) {
                    ArrayList<BlockPos> poses = new ArrayList<>();
                    ArrayList<BlockPos> poses2 = new ArrayList<>();
                    this.autoWebModule.id_9826(entity, poses, poses2);
                    List<BlockPos> distinct = poses.stream().distinct().filter(varP -> client.world.getBlockState(varP).isReplaceable()).collect(Collectors.toList());
                    List<BlockPos> distinct2 = poses2.stream().distinct().filter(varP -> client.world.getBlockState(varP).isReplaceable()).collect(Collectors.toList());
                    distinct = this.autoWebModule.computePoses(entity, distinct);
                    distinct2 = this.autoWebModule.computePoses(entity, distinct2);
                    if (!distinct.isEmpty() || !distinct2.isEmpty()) {
                        boolean var10 = false;
                        if (!distinct.isEmpty()) {
                            var10 = this.autoWebModule.placeBlocks(distinct, List.of(Blocks.COBWEB));
                        }

                        boolean var11 = false;
                        if (!distinct2.isEmpty()) {
                            int webSlot = this.autoWebModule.findWebSlot();
                            if (webSlot != -1) {
                                ItemStack stack = client.player.getInventory().getStack(webSlot);
                                if (stack.getItem() instanceof BlockItem blockItem) {
                                    Block block = blockItem.getBlock();
                                    this.autoWebModule.poses.addAll(distinct2);
                                    var11 = this.autoWebModule.placeBlocks(distinct2, List.of(block));
                                }
                            }
                        }

                        this.autoWebModule.id_4317 = var10 || var11;
                    }
                }
            }
        }
    }
}
