package us.movy.moondlc.mixin;

import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.TridentItem;
import net.minecraft.world.World;
import net.minecraft.client.MinecraftClient;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import us.m0vy.moondlc.m0vyguard.Cls_791;
import us.movy.moondlc.MoondlcClientHooks;

@Mixin(TridentItem.class)
public abstract class TridentItemMixin {
    @Inject(method = "onStoppedUsing", at = @At("HEAD"), cancellable = true)
    private void moondlc$onRelease(ItemStack stack, World world, LivingEntity user, int remaining, CallbackInfoReturnable<Boolean> cir) {
        if (user != MinecraftClient.getInstance().player) {
            return;
        }
        Cls_791 event = new Cls_791();
        MoondlcClientHooks.post(event);
        if (event.id_4319()) {
            cir.setReturnValue(true);
        }
    }
}
