package us.m0vy.moondlc.m0vyguard;

import net.minecraft.network.packet.Packet;

public class PacketSendEvent extends CancellableEvent {
    private Packet packet;

    public PacketSendEvent(Packet packet) {
        this.packet = packet;
    }

    public Packet getPacket() {
        return this.packet;
    }

    public void setPacket(Packet packet) {
        this.packet = packet;
    }
}
