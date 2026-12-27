package us.movy.moondlc.mixin;

import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import us.m0vy.moondlc.m0vyguard.AttackEntityEvent;
import us.m0vy.moondlc.m0vyguard.FakePlayerModule;
import us.m0vy.moondlc.m0vyguard.SlotClickEvent;
import us.m0vy.moondlc.m0vyguard.AttackPacketEvent;
import us.m0vy.moondlc.m0vyguard.PostAttackEvent;
import us.movy.moondlc.Moondlc;
import us.movy.moondlc.MoondlcClientHooks;

@Mixin(ClientPlayerInteractionManager.class)
public abstract class ClientPlayerInteractionManagerMixin {
    @Inject(method = "attackEntity", at = @At("HEAD"), cancellable = true)
    private void moondlc$onAttackEntity(PlayerEntity player, Entity target, CallbackInfo ci) {
        AttackPacketEvent limiter = new AttackPacketEvent(target);
        MoondlcClientHooks.post(limiter);
        if (limiter.isCancelled()) {
            ci.cancel();
            return;
        }
        if (Moondlc.INSTANCE.getEventManager() != null) {
            Moondlc.INSTANCE.getEventManager().post(new AttackEntityEvent(target));
        }
        if (target == FakePlayerModule.fakePlayer) {
            ci.cancel();
        }
    }

    @Inject(method = "attackEntity", at = @At("TAIL"))
    private void moondlc$afterAttackEntity(PlayerEntity player, Entity target, CallbackInfo ci) {
        MoondlcClientHooks.post(new PostAttackEvent(target));
    }

    @Inject(method = "clickSlot", at = @At("HEAD"), cancellable = true)
    private void moondlc$onClickSlot(int syncId, int slot, int button, SlotActionType action, PlayerEntity player, CallbackInfo ci) {
        if (slot < 0) {
            return;
        }
        SlotClickEvent event = new SlotClickEvent(action, slot, button, syncId);
        MoondlcClientHooks.post(event);
        if (event.isCancelled()) {
            ci.cancel();
        }
    }
}
