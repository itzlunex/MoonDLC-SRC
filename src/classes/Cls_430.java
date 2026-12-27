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

    private static ClientPlayerEntity id_7291() {
        return Cls_470.id_6019();
    }

    private static MinecraftClient id_7292() {
        return MinecraftClient.getInstance();
    }

    private static ClientPlayerEntity id_7294() {
        return id_7291();
    }

    private static ClientPlayerEntity id_7295() {
        return id_7294();
    }

    private static ClientPlayerEntity id_7296() {
        return id_7294();
    }

    private static ClientPlayerEntity id_1442() {
        return id_7294();
    }

    public static boolean id_7297() {
        return id_1359;
    }

    // $VF: Could not resugar all assert statements!
    // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
    public static void Cls_187(Packet var0) {
        if (!id_7290) {
            if (id_1442() == null) {
                throw new AssertionError();
            }
        }

        id_7298(id_7295().networkHandler, var0);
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
            id_7300(var0);
        } finally {
            id_1359 = false;
        }
    }

    // $VF: Could not resugar all assert statements!
    // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
    public static void id_3510(SequencedPacketCreator var0) {
        if (!id_7290) {
            if (id_7294() == null) {
                throw new AssertionError();
            }
        }

        ((ClientPlayerInteractionManagerAccessor)id_7292().interactionManager).invokeSendSequencedPacket(id_7296().clientWorld, var0);
    }

    private static void id_7298(ClientPlayNetworkHandler var0, Packet var1) {
        var0.sendPacket(var1);
    }

    private static void id_7300(Packet var0) {
        Cls_187(var0);
    }
}
