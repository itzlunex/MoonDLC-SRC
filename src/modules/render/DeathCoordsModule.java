package us.m0vy.moondlc.m0vyguard;

import net.minecraft.text.Text;
import net.minecraft.client.gui.screen.DeathScreen;

@ModuleInfo(name = "Death Coords", category = ModuleCategory.RENDER, desc = "Saves and displays your death coordinates in chat")
public class DeathCoordsModule extends ModuleBase {
    private double x;
    private double y;
    private double z;
    private boolean id_5865 = false;
    private final EventListener<TickEvent> tickListener = this::onTick;
    private static final int id_8932 = -198900693;
    private static final int id_1641 = 1031013574;

    private void onTick(TickEvent event) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        if (mc.player != null) {
            boolean var2 = mc.player.getHealth() <= 0.0F || mc.currentScreen instanceof DeathScreen;
            if (var2 && !this.id_5865) {
                this.x = mc.player.getX();
                this.y = mc.player.getY();
                this.z = mc.player.getZ();
                this.id_5865 = true;
            }

            if (!var2 && this.id_5865 && mc.player.isAlive()) {
                mc.player
                    .sendMessage(
                        Text.literal(String.format("§a[Moondlc] §fDeath coords: §e%d, %d, %d", (int)this.x, (int)this.y, (int)this.z)), false
                    );
                this.id_5865 = false;
            }
        }
    }
}
