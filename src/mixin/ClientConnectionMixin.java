package us.movy.moondlc.mixin;

import io.netty.channel.ChannelHandlerContext;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.network.ClientConnection;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.NetworkSide;
import net.minecraft.network.listener.ClientPlayPacketListener;
import net.minecraft.network.PacketCallbacks;
import net.minecraft.network.packet.s2c.play.BundleS2CPacket;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import us.m0vy.moondlc.m0vyguard.PacketReceiveEvent;
import us.m0vy.moondlc.m0vyguard.PacketSendEvent;
import us.movy.moondlc.MoondlcClientHooks;

/** Fires the packet receive (Cls_261) and packet send (Cls_729) events for the client's own connection. */
@Mixin(ClientConnection.class)
public abstract class ClientConnectionMixin {
    /** Packets a send handler sends itself must not trigger the event again. */
    @Unique
    private static final ThreadLocal<Boolean> moondlc$sending = ThreadLocal.withInitial(() -> false);

    @Shadow
    @Final
    private NetworkSide side;

    @SuppressWarnings({"unchecked", "rawtypes"})
    @ModifyVariable(method = "channelRead0", at = @At("HEAD"), argsOnly = true)
    private Packet<?> moondlc$filterBundle(Packet<?> packet) {
        if (this.side != NetworkSide.CLIENTBOUND || !(packet instanceof BundleS2CPacket bundle)) {
            return packet;
        }

        List<Packet<? super ClientPlayPacketListener>> kept = new ArrayList<>();
        boolean changed = false;
        for (Packet<? super ClientPlayPacketListener> part : bundle.getPackets()) {
            PacketReceiveEvent event = new PacketReceiveEvent(part);
            MoondlcClientHooks.post(event);
            if (event.isCancelled()) {
                changed = true;
            } else {
                kept.add(part);
            }
        }
        return changed ? new BundleS2CPacket(kept) : packet;
    }

    @Inject(method = "channelRead0", at = @At("HEAD"), cancellable = true)
    private void moondlc$onReceive(ChannelHandlerContext context, Packet<?> packet, CallbackInfo ci) {
        if (this.side != NetworkSide.CLIENTBOUND || packet instanceof BundleS2CPacket) {
            return;
        }
        PacketReceiveEvent event = new PacketReceiveEvent(packet);
        MoondlcClientHooks.post(event);
        if (event.isCancelled()) {
            ci.cancel();
        }
    }

    @Inject(method = "send(Lnet/minecraft/network/packet/Packet;Lnet/minecraft/network/PacketCallbacks;Z)V", at = @At("HEAD"), cancellable = true)
    private void moondlc$onSend(Packet<?> packet, PacketCallbacks callbacks, boolean flush, CallbackInfo ci) {
        if (this.side != NetworkSide.CLIENTBOUND || moondlc$sending.get()) {
            return;
        }
        PacketSendEvent event = new PacketSendEvent(packet);
        moondlc$sending.set(true);
        try {
            MoondlcClientHooks.post(event);
        } finally {
            moondlc$sending.set(false);
        }
        if (event.isCancelled()) {
            ci.cancel();
        }
    }
}
