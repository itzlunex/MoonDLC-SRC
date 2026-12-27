package us.m0vy.moondlc.m0vyguard;

import net.minecraft.entity.Entity;
import net.minecraft.item.BlockItem;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;

@ModuleInfo(name = "Ignore Entity", category = ModuleCategory.COMBAT, desc = "Ignore player hitboxes when placing or tracing through them")
public class IgnoreEntityModule extends ModuleBase {
    private static IgnoreEntityModule instance;

    {
        instance = this;
    }


    public boolean isPressed(Entity entity) {
        return this.isEnabled() && entity != null && this.isPressed();
    }

    public boolean id_10005(Entity entity) {
        return this.isPressed(entity);
    }

    private boolean isPressed() {
        return mc.player != null && mc.world != null && mc.options != null && mc.options.useKey.isPressed()
            ? this.isOf(mc.player.getMainHandStack()) || this.isOf(mc.player.getOffHandStack())
            : false;
    }

    private boolean isOf(ItemStack mainHandStack) {
        return mainHandStack != null
            && !mainHandStack.isEmpty()
            && (
                mainHandStack.getItem() instanceof BlockItem
                    || mainHandStack.isOf(Items.END_CRYSTAL)
                    || mainHandStack.isOf(Items.WATER_BUCKET)
                    || mainHandStack.isOf(Items.LAVA_BUCKET)
            );
    }

    public static IgnoreEntityModule getInstance() {
        return instance;
    }
}
