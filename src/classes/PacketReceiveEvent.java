package us.m0vy.moondlc.m0vyguard;

import net.minecraft.network.packet.Packet;

public class PacketReceiveEvent extends CancellableEvent {
    private final Packet packet;

    public PacketReceiveEvent(Packet packet) {
        this.packet = packet;
    }

    public Packet getPacket() {
        return this.packet;
    }
}
