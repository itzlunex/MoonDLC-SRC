package us.movy.moondlc.mixin;

import io.netty.channel.ChannelHandlerContext;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_2535;
import net.minecraft.class_2596;
import net.minecraft.class_2598;
import net.minecraft.class_2602;
import net.minecraft.class_7648;
import net.minecraft.class_8042;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import us.m0vy.moondlc.m0vyguard.Cls_261;
import us.m0vy.moondlc.m0vyguard.Cls_729;
import us.movy.moondlc.MoondlcClientHooks;

/** Fires the packet receive (Cls_261) and packet send (Cls_729) events for the client's own connection. */
@Mixin(class_2535.class)
public abstract class ClientConnectionMixin {
    /** Packets a send handler sends itself must not trigger the event again. */
    @Unique
    private static final ThreadLocal<Boolean> moondlc$sending = ThreadLocal.withInitial(() -> false);

    @Shadow
    @Final
    private class_2598 field_11643;

    @SuppressWarnings({"unchecked", "rawtypes"})
    @ModifyVariable(method = "method_10770", at = @At("HEAD"), argsOnly = true)
    private class_2596<?> moondlc$filterBundle(class_2596<?> packet) {
        if (this.field_11643 != class_2598.field_11942 || !(packet instanceof class_8042 bundle)) {
            return packet;
        }

        List<class_2596<? super class_2602>> kept = new ArrayList<>();
        boolean changed = false;
        for (class_2596<? super class_2602> part : bundle.method_48324()) {
            Cls_261 event = new Cls_261(part);
            MoondlcClientHooks.post(event);
            if (event.id_4319()) {
                changed = true;
            } else {
                kept.add(part);
            }
        }
        return changed ? new class_8042(kept) : packet;
    }

    @Inject(method = "method_10770", at = @At("HEAD"), cancellable = true)
    private void moondlc$onReceive(ChannelHandlerContext context, class_2596<?> packet, CallbackInfo ci) {
        if (this.field_11643 != class_2598.field_11942 || packet instanceof class_8042) {
            return;
        }
        Cls_261 event = new Cls_261(packet);
        MoondlcClientHooks.post(event);
        if (event.id_4319()) {
            ci.cancel();
        }
    }

    @Inject(method = "method_52906", at = @At("HEAD"), cancellable = true)
    private void moondlc$onSend(class_2596<?> packet, class_7648 callbacks, boolean flush, CallbackInfo ci) {
        if (this.field_11643 != class_2598.field_11942 || moondlc$sending.get()) {
            return;
        }
        Cls_729 event = new Cls_729(packet);
        moondlc$sending.set(true);
        try {
            MoondlcClientHooks.post(event);
        } finally {
            moondlc$sending.set(false);
        }
        if (event.id_4319()) {
            ci.cancel();
        }
    }
}
