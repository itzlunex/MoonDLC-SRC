package us.m0vy.moondlc.m0vyguard;

import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.client.network.ClientPlayerEntity;

public class Cls_391 extends Cls_500 {
    private final int id_6750;
    private static final int id_6751 = 857117643;
    private static final int id_6752 = -1264801838;

    public Cls_391(int var1) {
        if (var1 >= 0 && var1 <= (8)) {
            this.id_6750 = var1;
        } else {
            throw new IllegalArgumentException("Hotbar Slot ID must be between 0 and 8");
        }
    }

    @Override
    public int Cls_649() {
        return 36 + this.id_6750;
    }

    @Override
    public ItemStack Cls_184() {
        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return mc.player != null && mc.player.getInventory() != null ? mc.player.getInventory().getStack(this.id_6750) : ItemStack.EMPTY;
        }
    }

    public int id_5805() {
        return this.id_6750;
    }
}
