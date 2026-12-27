package us.m0vy.moondlc.m0vyguard;

import net.minecraft.entity.Entity;
import net.minecraft.item.BlockItem;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;

@ModuleInfo(name = "Ignore Entity", category = ModuleCategory.id_2772, desc = "Ignore player hitboxes when placing or tracing through them")
public class IgnoreEntityModule extends ModuleBase {
    private static IgnoreEntityModule id_10003;

    {
        id_10003 = this;
    }


    public boolean id_1440(Entity var1) {
        return this.id_0007() && var1 != null && this.id_10004();
    }

    public boolean id_10005(Entity var1) {
        return id_10006(this, var1);
    }

    private boolean id_10004() {
        return mc.player != null && mc.world != null && mc.options != null && mc.options.useKey.isPressed()
            ? this.id_10007(mc.player.getMainHandStack()) || this.id_10007(mc.player.getOffHandStack())
            : false;
    }

    private boolean id_10007(ItemStack var1) {
        return var1 != null
            && !var1.isEmpty()
            && (
                var1.getItem() instanceof BlockItem
                    || var1.isOf(Items.END_CRYSTAL)
                    || var1.isOf(Items.WATER_BUCKET)
                    || var1.isOf(Items.LAVA_BUCKET)
            );
    }

    private static String[] z8mz4skz(String var0) {
        return var0.split("\u0007\u0010", -1);
    }

    private static boolean id_10006(IgnoreEntityModule var0, Entity var1) {
        return var0.id_1440(var1);
    }

    public static IgnoreEntityModule id_10008() {
        return id_10003;
    }
}
