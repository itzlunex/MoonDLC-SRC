package us.m0vy.moondlc.m0vyguard;

import net.minecraft.network.packet.Packet;

public class Cls_729 extends Cls_384 {
    private Packet id_6009;

    public Cls_729(Packet var1) {
        this.id_6009 = var1;
    }

    public Packet id_2280() {
        return this.id_6009;
    }

    public void id_10689(Packet var1) {
        this.id_6009 = var1;
    }

    private static String[] ip1bct84l1bo(String var0) {
        return var0.split("\u0001\u0014", -1);
    }
}
