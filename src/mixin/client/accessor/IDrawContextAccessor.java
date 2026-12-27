package us.movy.moondlc.mixin.client.accessor;

import net.minecraft.item.ItemStack;
import net.minecraft.client.gui.DrawContext;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(DrawContext.class)
public interface IDrawContextAccessor {
    @Invoker("drawCooldownProgress")
    void callDrawCooldownProgress(ItemStack item, int var2, int var3);

    @Invoker("drawItemBar")
    void callDrawItemBar(ItemStack item, int var2, int var3);
}
