package us.m0vy.moondlc.m0vyguard;

import net.minecraft.network.packet.Packet;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.network.SequencedPacketCreator;
import net.minecraft.client.network.ClientPlayerEntity;
import us.movy.moondlc.mixin.accessors.ClientPlayerInteractionManagerAccessor;

public class SequencedPacketUtil {
    private static boolean sendingSilently;
    public static boolean id_7290;

    public static boolean isSendingSilently() {
        return sendingSilently;
    }

    // $VF: Could not resugar all assert statements!
    // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
    public static void sendPacket(Packet packet) {
        if (!id_7290) {
            if (SystemUtil.getPlayer() == null) {
                throw new AssertionError();
            }
        }

        SystemUtil.getPlayer().networkHandler.sendPacket(packet);
    }

    public static void updateSendingSilently(SequencedPacketCreator sequencedPacketCreator) {
        try {
            sendingSilently = true;
            sendSequenced(sequencedPacketCreator);
        } finally {
            sendingSilently = false;
        }
    }

    public static void sendPacketSilently(Packet packet) {
        try {
            sendingSilently = true;
            sendPacket(packet);
        } finally {
            sendingSilently = false;
        }
    }

    // $VF: Could not resugar all assert statements!
    // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
    public static void sendSequenced(SequencedPacketCreator sequencedPacketCreator) {
        if (!id_7290) {
            if (SystemUtil.getPlayer() == null) {
                throw new AssertionError();
            }
        }

        ((ClientPlayerInteractionManagerAccessor)MinecraftClient.getInstance().interactionManager).invokeSendSequencedPacket(SystemUtil.getPlayer().clientWorld, sequencedPacketCreator);
    }
}
