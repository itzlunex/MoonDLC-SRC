package us.m0vy.moondlc.m0vyguard;

import net.minecraft.network.packet.s2c.play.PlayerPositionLookS2CPacket;
import net.minecraft.network.packet.s2c.play.UpdateSelectedSlotS2CPacket;
import us.movy.moondlc.mixin.accessors.PlayerPositionAccessor;

@ModuleInfo(name = "No Desync", category = ModuleCategory.MOVEMENT, desc = "Prevents client-server desynchronization")
public class NoDesyncModule extends ModuleBase {
    private final BooleanSetting noRotate = new BooleanSetting(this, "No Rotate").defaultValue(true);
    private final EventListener<PacketReceiveEvent> packetReceiveListener = this::onPacketReceive;
    private static final int id_6813 = -29511760;
    private static final int id_6744 = 295350290;

    private void onPacketReceive(PacketReceiveEvent event) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        }

        if (mc.player != null) {
            if (event.getPacket() instanceof UpdateSelectedSlotS2CPacket) {
                event.cancel();
                SlotActions.id_7150(mc.player.getInventory().selectedSlot);
            }

            if (this.noRotate.isEnabled() && event.getPacket() instanceof PlayerPositionLookS2CPacket) {
                PlayerPositionLookS2CPacket packet = (PlayerPositionLookS2CPacket)event.getPacket();
                if (packet.change() != null) {
                    PlayerPositionAccessor change = (PlayerPositionAccessor)(Object)packet.change();
                    change.setYaw(mc.player.getYaw());
                    change.setPitch(mc.player.getPitch());
                }
            }
        }
    }
}
