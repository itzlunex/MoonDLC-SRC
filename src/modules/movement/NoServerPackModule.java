package us.m0vy.moondlc.m0vyguard;

import net.minecraft.network.packet.s2c.common.ResourcePackSendS2CPacket;
import net.minecraft.network.packet.c2s.common.ResourcePackStatusC2SPacket;
import net.minecraft.network.packet.c2s.common.ResourcePackStatusC2SPacket.Status;

@ModuleInfo(name = "SpeedModule Server Pack", category = ModuleCategory.id_2773, desc = "Blocks server resource pack requests")
public class NoServerPackModule extends ModuleBase {
    private final Cls_255<Cls_261> id_5075 = NoServerPackModule::id_5576;

    private static void id_5576(Cls_261 var0) {
        if (var0.id_1704() instanceof ResourcePackSendS2CPacket var1 && mc.getNetworkHandler() != null) {
            mc.getNetworkHandler().sendPacket(new ResourcePackStatusC2SPacket(var1.id(), Status.ACCEPTED));
            mc.getNetworkHandler().sendPacket(new ResourcePackStatusC2SPacket(var1.id(), Status.SUCCESSFULLY_LOADED));
            var0.id_4322();
        }
    }
}
