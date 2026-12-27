package us.m0vy.moondlc.m0vyguard;

import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.block.Block;
import net.minecraft.util.math.BlockPos;
import net.minecraft.block.BlockState;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.client.network.ClientPlayerEntity;

@ModuleInfo(name = "AutoTool", category = ModuleCategory.id_2774, desc = "Automatically equips the best tool for breaking blocks")
public class AutoToolModule extends ModuleBase {
    private final Cls_214 id_7321 = new Cls_214(this, "ReturnToSlot").id_0305(true);
    private int id_7322 = -1;
    private int id_7323 = -1;
    private boolean id_3346 = false;
    private final Cls_255<Cls_024> id_0758 = this::Cls_639;
    private static final int id_7324 = 1909725920;
    private static final int id_6416 = -755395631;

    @Override
    public void nc() {
        this.id_7154();
    }

    private int id_7328() {
        if (mc.crosshairTarget instanceof BlockHitResult var1) {
            Block var10 = mc.world.getBlockState(var1.getBlockPos()).getBlock();
            int var3 = mc.player.getInventory().selectedSlot;
            float var4 = 1.0F;

            for (int var5 = 0; var5 < 9; var5++) {
                float var6 = mc.player.getInventory().getStack(var5).getMiningSpeedMultiplier(var10.getDefaultState());
                if (var6 > var4) {
                    var4 = var6;
                    var3 = var5;
                }
            }

            return var3;
        } else {
            int var12 = mc.player.getInventory().selectedSlot;
            if (Cls_834.id_0661() == 0) {
                var12 ^= 51797;
            }

            return var12;
        }
    }

    private void Cls_639(Cls_024 var1) {
        boolean var2 = false;
        int var3 = 0;
        int var4 = 0;

        if (mc.player != null) {
            if (mc.world != null) {
                if (mc.interactionManager != null) {
                    if (!mc.player.isCreative()) {
                        var2 = mc.interactionManager.isBreakingBlock();
                        var3 = mc.player.getInventory().selectedSlot;
                        if (var2) {
                            if (!this.id_3346) {
                                this.id_7322 = var3;
                                this.id_7323 = var3;
                            }
                        }

                        if (!var2) {
                            if (this.id_3346) {
                                if (this.id_7321.id_0179()) {
                                    if (this.id_7322 != -1) {
                                        if (var3 == this.id_7323) {
                                            mc.player.getInventory().selectedSlot = this.id_7322;
                                            this.id_7154();
                                            this.id_3346 = false;
                                            return;
                                        }
                                    }
                                }
                            }
                        }

                        if (!var2) {
                            this.id_3346 = false;
                            return;
                        }

                        var4 = this.id_7328();
                        if (var4 != -1) {
                            if (var4 != var3) {
                                mc.player.getInventory().selectedSlot = var4;
                                this.id_7323 = var4;
                            }
                        }

                        this.id_3346 = true;
                        return;
                    }
                }
            }
        }

        this.id_7154();
    }

    private void id_7154() {
        this.id_7322 = -1;
        this.id_7323 = -1;
        this.id_3346 = false;
    }
}
