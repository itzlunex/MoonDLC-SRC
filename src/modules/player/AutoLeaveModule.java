package us.m0vy.moondlc.m0vyguard;

import net.minecraft.client.network.AbstractClientPlayerEntity;

@ModuleInfo(name = "AutoLeave", category = ModuleCategory.PLAYER, desc = "Automatically leaves server when a player is nearby")
public class AutoLeaveModule extends ModuleBase {
    private final SliderSetting distance = new SliderSetting(this, "Distance")
        .min(1.0F)
        .max(100.0F)
        .step(1.0F)
        .defaultValue(50.0F);
    private final ModeSetting action = new ModeSetting(this, "Action");
    private final ModeOption hub = new ModeOption(this.action, "Hub");
    private final ModeOption spawn = new ModeOption(this.action, "Spawn");
    private final ModeOption home = new ModeOption(this.action, "Home");
    private final EventListener<TickEvent> tickListener = this::onTick;
    private static final int id_3204 = 1485719901;
    private static final int id_6548 = -35083701;

    private void onTick(TickEvent event) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        if (mc.player != null && mc.world != null) {
            for (AbstractClientPlayerEntity player : mc.world.getPlayers()) {
                if (player != mc.player && player.getPos().distanceTo(mc.player.getPos()) <= this.distance.getValue()) {
                    this.sendLeaveCommand();
                    this.disable();
                    break;
                }
            }
        }
    }

    private void sendLeaveCommand() {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        }

        if (mc.player != null) {
            if (this.hub.isSelected()) {
                mc.player.networkHandler.sendChatCommand("hub");
            } else if (this.spawn.isSelected()) {
                mc.player.networkHandler.sendChatCommand("spawn");
            } else if (this.home.isSelected()) {
                mc.player.networkHandler.sendChatCommand("home home");
            }
        }
    }
}
