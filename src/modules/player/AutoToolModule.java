package us.m0vy.moondlc.m0vyguard;

import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.block.Block;
import net.minecraft.util.math.BlockPos;
import net.minecraft.block.BlockState;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.client.network.ClientPlayerEntity;

@ModuleInfo(name = "AutoTool", category = ModuleCategory.PLAYER, desc = "Automatically equips the best tool for breaking blocks")
public class AutoToolModule extends ModuleBase {
    private final BooleanSetting returnToSlot = new BooleanSetting(this, "ReturnToSlot").defaultValue(true);
    private int selectedSlot = -1;
    private int selectedSlot2 = -1;
    private boolean id_3346 = false;
    private final EventListener<TickEvent> tickListener = this::onTick;
    private static final int id_7324 = 1909725920;
    private static final int id_6416 = -755395631;

    @Override
    public void onDisable() {
        this.reset();
    }

    private int getSelectedSlot() {
        if (mc.crosshairTarget instanceof BlockHitResult blockHitResult) {
            Block block = mc.world.getBlockState(blockHitResult.getBlockPos()).getBlock();
            int selectedSlot = mc.player.getInventory().selectedSlot;
            float miningSpeedMultiplier2 = 1.0F;

            for (int selectedSlot2 = 0; selectedSlot2 < 9; selectedSlot2++) {
                float miningSpeedMultiplier = mc.player.getInventory().getStack(selectedSlot2).getMiningSpeedMultiplier(block.getDefaultState());
                if (miningSpeedMultiplier > miningSpeedMultiplier2) {
                    miningSpeedMultiplier2 = miningSpeedMultiplier;
                    selectedSlot = selectedSlot2;
                }
            }

            return selectedSlot;
        } else {
            int selectedSlot = mc.player.getInventory().selectedSlot;
            if (LauncherSession.getStateCode() == 0) {
                selectedSlot ^= 51797;
            }

            return selectedSlot;
        }
    }

    private void onTick(TickEvent event) {
        boolean breakingBlock = false;
        int selectedSlot = 0;
        int selectedSlot2 = 0;

        if (mc.player != null) {
            if (mc.world != null) {
                if (mc.interactionManager != null) {
                    if (!mc.player.isCreative()) {
                        breakingBlock = mc.interactionManager.isBreakingBlock();
                        selectedSlot = mc.player.getInventory().selectedSlot;
                        if (breakingBlock) {
                            if (!this.id_3346) {
                                this.selectedSlot = selectedSlot;
                                this.selectedSlot2 = selectedSlot;
                            }
                        }

                        if (!breakingBlock) {
                            if (this.id_3346) {
                                if (this.returnToSlot.isEnabled()) {
                                    if (this.selectedSlot != -1) {
                                        if (selectedSlot == this.selectedSlot2) {
                                            mc.player.getInventory().selectedSlot = this.selectedSlot;
                                            this.reset();
                                            this.id_3346 = false;
                                            return;
                                        }
                                    }
                                }
                            }
                        }

                        if (!breakingBlock) {
                            this.id_3346 = false;
                            return;
                        }

                        selectedSlot2 = this.getSelectedSlot();
                        if (selectedSlot2 != -1) {
                            if (selectedSlot2 != selectedSlot) {
                                mc.player.getInventory().selectedSlot = selectedSlot2;
                                this.selectedSlot2 = selectedSlot2;
                            }
                        }

                        this.id_3346 = true;
                        return;
                    }
                }
            }
        }

        this.reset();
    }

    private void reset() {
        this.selectedSlot = -1;
        this.selectedSlot2 = -1;
        this.id_3346 = false;
    }
}
