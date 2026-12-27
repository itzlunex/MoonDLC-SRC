package us.m0vy.moondlc.m0vyguard;

import net.minecraft.network.packet.Packet;

public final class Cls_724 {
    private final Packet id_4704;
    private final Cls_184 id_10648;

    public Cls_724(Packet packet, Cls_184 packetType) {
        this.id_4704 = packet;
        this.id_10648 = packetType;
    }

    @Override
    public final boolean equals(Object var1) {
        if (this == var1) return true;
        if (!(var1 instanceof Cls_724 that)) return false;
        return java.util.Objects.equals(this.id_4704, that.id_4704) && java.util.Objects.equals(this.id_10648, that.id_10648);
    }

    @Override
    public final String toString() {
        return "Cls_724[" + "id_4704=" + this.id_4704 + ", " + "id_10648=" + this.id_10648 + "]";
    }

    @Override
    public final int hashCode() {
        return java.util.Objects.hash(this.id_4704, this.id_10648);
    }

    public Packet packet() {
        return this.id_4704;
    }

    public boolean isSend() {
        int var5 = this.id_10648 == Cls_184.id_3562 ? 1 : 0;
        if (Cls_834.id_0661() == 0) {
            var5 ^= 15230;
        }

        return var5 != 0;
    }

    public boolean isReceive() {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        } else {
            return this.id_10648 == Cls_184.id_2661;
        }
    }

    public Cls_184 packetType() {
        return this.id_10648;
    }
}
