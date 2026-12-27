package us.m0vy.moondlc.m0vyguard;

import net.minecraft.util.Hand;
import net.minecraft.entity.Entity;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.item.Items;
import net.minecraft.block.Blocks;
import net.minecraft.util.math.Direction;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.EntityHitResult;

@ModuleInfo(name = "Crystal Tap", category = ModuleCategory.id_2772, desc = "Automatically places and detonates crystals under your crosshair")
public class CrystalTapModule extends ModuleBase {
    private static CrystalTapModule id_2751;

    {
        id_2751 = this;
    }

    public final Cls_214 id_3681 = new Cls_214(this, "Auto Place Crystal").id_0305(true);
    public final Cls_366 id_8278 = new Cls_366(this, "Place Delay").id_0154(0.0F).id_0155(5.0F).id_0156(1.0F).id_0157(0.0F);
    public final Cls_366 id_8279 = new Cls_366(this, "Attack Delay")
        .id_0154(0.0F)
        .id_0155(5.0F)
        .id_0156(1.0F)
        .id_0157(0.0F);
    private int id_2926;
    private int Cls_385;
    private final Cls_255<Cls_024> id_8280 = this::id_8281;
    private static final int id_7180 = -2120891609;
    private static final int id_4522 = 245565919;

    @Override
    public void nt() {
        this.id_2926 = 0;
        this.Cls_385 = 0;
    }

    @Override
    public void nc() {
        this.id_2926 = 0;
        this.Cls_385 = 0;
    }

    private static String[] vtpm20vpj6qvr5(String var0) {
        return var0.split("\u0005\u001b", -1);
    }

    private void id_8281(Cls_024 var1) {
        this.id_8285();
    }

    private static String[] id_8284(String var0) {
        return var0.split("\u0006\u000e", -1);
    }

    public static CrystalTapModule id_8286() {
        return id_2751;
    }

    private static String id_8288(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft((var1 ^ var3 ^ 1175892770) + id_7180 ^ Integer.reverse(var2 + var5 * -1248726917), 18) - id_4522);
        }

        return new String(var4);
    }

    private void id_8289() {
        if (mc.crosshairTarget instanceof BlockHitResult var1) {
            if (mc.world.getBlockState(var1.getBlockPos()).getBlock() != Blocks.OBSIDIAN) {
                this.Cls_385 = 0;
            } else {
                for (Entity var3 : mc.world.getEntities()) {
                    if (var3 instanceof EndCrystalEntity var4 && var4.getBlockPos().down().equals(var1.getBlockPos())) {
                        this.Cls_385 = 0;
                        return;
                    }
                }

                if (mc.player.getMainHandStack().getItem() != Items.END_CRYSTAL) {
                    this.Cls_385 = 0;
                } else {
                    Direction var6 = var1.getSide();
                    BlockHitResult var7 = new BlockHitResult(var1.getPos(), var6, var1.getBlockPos(), true);
                    if (this.Cls_385 >= this.id_8278.id_1840()) {
                        mc.interactionManager.interactBlock(mc.player, Hand.MAIN_HAND, var7);
                        mc.player.swingHand(Hand.MAIN_HAND);
                        this.Cls_385 = 0;
                    } else {
                        this.Cls_385++;
                    }
                }
            }
        } else {
            this.Cls_385 = 0;
        }
    }

    private void id_8285() {
        if (mc.player != null && mc.world != null && mc.interactionManager != null) {
            if (this.id_3681.id_0179()) {
                this.id_8289();
            }

            if (mc.crosshairTarget instanceof EntityHitResult var1 && var1.getEntity() instanceof EndCrystalEntity var2) {
                if (var2.isRemoved() || !var2.isAlive()) {
                    return;
                }

                if (this.id_2926 >= this.id_8279.id_1840()) {
                    mc.interactionManager.attackEntity(mc.player, var2);
                    mc.player.swingHand(Hand.MAIN_HAND);
                    this.id_2926 = 0;
                    return;
                }

                this.id_2926++;
            } else {
                this.id_2926 = 0;
            }
        }
    }
}
