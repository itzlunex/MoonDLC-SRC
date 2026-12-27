package us.m0vy.moondlc.m0vyguard;

import net.minecraft.network.packet.Packet;

public class HeldPacket {
    public Packet<?> packet;

    public HeldPacket(Packet<?> packet) {
        this.packet = packet;
    }
}
