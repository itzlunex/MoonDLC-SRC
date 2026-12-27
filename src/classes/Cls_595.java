package us.m0vy.moondlc.m0vyguard;

import net.minecraft.network.packet.Packet;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.SequencedPacketCreator;

public interface Cls_595 {
    MinecraftClient mc = MinecraftClient.getInstance();

    static void id_5786(MinecraftClient var0) {
        if (var0 != null && mc != var0) {
            Cls_077.id_1546(var0);
        }
    }

    static MinecraftClient id_0065() {
        MinecraftClient var0 = mc;
        return var0 != null ? var0 : MinecraftClient.getInstance();
    }

    default void HUDModule(SequencedPacketCreator var1) {
        Cls_430.id_7299(var1);
    }

    default void id_9350(SequencedPacketCreator var1) {
        Cls_430.id_3510(var1);
    }

    default void id_9351(Packet var1) {
        Cls_430.Cls_598(var1);
    }

    default void HitboxModule(Packet var1) {
        Cls_430.Cls_187(var1);
    }

    default void Cls_660(String var1) {
    }
}
