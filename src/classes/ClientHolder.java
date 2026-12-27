package us.m0vy.moondlc.m0vyguard;

import net.minecraft.network.packet.Packet;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.SequencedPacketCreator;

public interface ClientHolder {
    MinecraftClient mc = MinecraftClient.getInstance();

    static void id_5786(MinecraftClient client) {
        if (client != null && mc != client) {
            UnsafeWriter.putObjectVolatile(client);
        }
    }

    static MinecraftClient getClient() {
        MinecraftClient mc2 = mc;
        return mc2 != null ? mc2 : MinecraftClient.getInstance();
    }

    default void updateSendingSilently(SequencedPacketCreator sequencedPacketCreator) {
        SequencedPacketUtil.updateSendingSilently(sequencedPacketCreator);
    }

    default void sendSequenced(SequencedPacketCreator sequencedPacketCreator) {
        SequencedPacketUtil.sendSequenced(sequencedPacketCreator);
    }

    default void sendPacketSilently(Packet packet) {
        SequencedPacketUtil.sendPacketSilently(packet);
    }

    default void sendPacket(Packet packet) {
        SequencedPacketUtil.sendPacket(packet);
    }

    default void Cls_660(String text) {
    }
}
