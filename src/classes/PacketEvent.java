package us.m0vy.moondlc.m0vyguard;

import net.minecraft.network.packet.Packet;

public final class PacketEvent {
    private final Packet packet;
    private final PacketDirection packetType;

    public PacketEvent(Packet packet, PacketDirection packetType) {
        this.packet = packet;
        this.packetType = packetType;
    }

    @Override
    public final boolean equals(Object object) {
        if (this == object) return true;
        if (!(object instanceof PacketEvent that)) return false;
        return java.util.Objects.equals(this.packet, that.packet) && java.util.Objects.equals(this.packetType, that.packetType);
    }

    @Override
    public final String toString() {
        return "PacketEvent[packet=" + this.packet + ", " + "packetType=" + this.packetType + "]";
    }

    @Override
    public final int hashCode() {
        return java.util.Objects.hash(this.packet, this.packetType);
    }

    public Packet packet() {
        return this.packet;
    }

    public boolean isSend() {
        int var5 = this.packetType == PacketDirection.SEND ? 1 : 0;
        if (LauncherSession.getStateCode() == 0) {
            var5 ^= 15230;
        }

        return var5 != 0;
    }

    public boolean isReceive() {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        } else {
            return this.packetType == PacketDirection.RECEIVE;
        }
    }

    public PacketDirection packetType() {
        return this.packetType;
    }
}
