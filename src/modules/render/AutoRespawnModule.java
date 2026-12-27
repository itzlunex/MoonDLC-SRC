package us.m0vy.moondlc.m0vyguard;

import net.minecraft.client.gui.screen.DeathScreen;

@ModuleInfo(name = "Auto Respawn", category = ModuleCategory.RENDER, desc = "Instantly respawns on death")
public class AutoRespawnModule extends ModuleBase {
    private final EventListener<TickEvent> tickListener = AutoRespawnModule::onTick;

    private static void onTick(TickEvent event) {
        if (mc.currentScreen instanceof DeathScreen) {
            if (mc.player != null) {
                if (!(mc.player.deathTime <= 2)) {
                    mc.player.requestRespawn();
                    mc.setScreen(null);
                }
            }
        }
    }
}
