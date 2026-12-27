package us.m0vy.moondlc.m0vyguard;

import net.minecraft.client.gui.screen.DeathScreen;

@ModuleInfo(name = "Auto Respawn", category = ModuleCategory.Cls_213, desc = "Instantly respawns on death")
public class AutoRespawnModule extends ModuleBase {
    private final Cls_255<Cls_024> id_0182 = AutoRespawnModule::id_0183;

    private static void id_0183(Cls_024 var0) {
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
