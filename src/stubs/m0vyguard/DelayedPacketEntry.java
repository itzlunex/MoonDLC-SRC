package us.m0vy.moondlc.m0vyguard;

import net.minecraft.network.packet.Packet;

public class DelayedPacketEntry {
    public Packet<?> packet;
    public long time;

    public DelayedPacketEntry(Packet<?> packet, long time) {
        this.packet = packet;
        this.time = time;
    }
}
