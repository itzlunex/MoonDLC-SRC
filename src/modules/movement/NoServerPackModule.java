package us.m0vy.moondlc.m0vyguard;

import net.minecraft.network.packet.s2c.common.ResourcePackSendS2CPacket;
import net.minecraft.network.packet.c2s.common.ResourcePackStatusC2SPacket;
import net.minecraft.network.packet.c2s.common.ResourcePackStatusC2SPacket.Status;

@ModuleInfo(name = "No Server Pack", category = ModuleCategory.MOVEMENT, desc = "Blocks server resource pack requests")
public class NoServerPackModule extends ModuleBase {
    private final EventListener<PacketReceiveEvent> packetReceiveListener = NoServerPackModule::onPacketReceive;

    private static void onPacketReceive(PacketReceiveEvent event) {
        if (event.getPacket() instanceof ResourcePackSendS2CPacket packet && mc.getNetworkHandler() != null) {
            mc.getNetworkHandler().sendPacket(new ResourcePackStatusC2SPacket(packet.id(), Status.ACCEPTED));
            mc.getNetworkHandler().sendPacket(new ResourcePackStatusC2SPacket(packet.id(), Status.SUCCESSFULLY_LOADED));
            event.cancel();
        }
    }
}
