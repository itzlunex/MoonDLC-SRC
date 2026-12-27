package us.m0vy.moondlc.m0vyguard;

import net.minecraft.network.packet.Packet;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.network.SequencedPacketCreator;
import net.minecraft.client.network.ClientPlayerEntity;
import us.movy.moondlc.mixin.accessors.ClientPlayerInteractionManagerAccessor;

public class Cls_430 {
    private static boolean id_1359;
    public static boolean id_7290;

    public static boolean id_7297() {
        return id_1359;
    }

    // $VF: Could not resugar all assert statements!
    // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
    public static void Cls_187(Packet var0) {
        if (!id_7290) {
            if (Cls_470.id_6019() == null) {
                throw new AssertionError();
            }
        }

        Cls_470.id_6019().networkHandler.sendPacket(var0);
    }

    public static void id_7299(SequencedPacketCreator var0) {
        try {
            id_1359 = true;
            id_3510(var0);
        } finally {
            id_1359 = false;
        }
    }

    public static void Cls_598(Packet var0) {
        try {
            id_1359 = true;
            Cls_187(var0);
        } finally {
            id_1359 = false;
        }
    }

    // $VF: Could not resugar all assert statements!
    // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
    public static void id_3510(SequencedPacketCreator var0) {
        if (!id_7290) {
            if (Cls_470.id_6019() == null) {
                throw new AssertionError();
            }
        }

        ((ClientPlayerInteractionManagerAccessor)MinecraftClient.getInstance().interactionManager).invokeSendSequencedPacket(Cls_470.id_6019().clientWorld, var0);
    }
}
