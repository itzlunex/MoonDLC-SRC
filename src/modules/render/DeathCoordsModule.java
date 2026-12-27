package us.m0vy.moondlc.m0vyguard;

import net.minecraft.text.Text;
import net.minecraft.client.gui.screen.DeathScreen;

@ModuleInfo(name = "Death Coords", category = ModuleCategory.Cls_213, desc = "Saves and displays your death coordinates in chat")
public class DeathCoordsModule extends ModuleBase {
    private double id_8967;
    private double id_8968;
    private double id_6022;
    private boolean id_5865 = false;
    private final Cls_255<Cls_024> id_8969 = this::Cls_435;
    private static final int id_8932 = -198900693;
    private static final int id_1641 = 1031013574;

    private static String id_8970(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ (Integer.reverse((var1 ^ var3 ^ -619501329) + var2 ^ var5 * 439215827) ^ id_8932) + id_1641);
        }

        return new String(var4);
    }

    private void Cls_435(Cls_024 var1) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        if (mc.player != null) {
            boolean var2 = mc.player.getHealth() <= 0.0F || mc.currentScreen instanceof DeathScreen;
            if (var2 && !this.id_5865) {
                this.id_8967 = mc.player.getX();
                this.id_8968 = mc.player.getY();
                this.id_6022 = mc.player.getZ();
                this.id_5865 = true;
            }

            if (!var2 && this.id_5865 && mc.player.isAlive()) {
                mc.player
                    .sendMessage(
                        Text.literal(String.format("§a[Moondlc] §fDeath coords: §e%d, %d, %d", (int)this.id_8967, (int)this.id_8968, (int)this.id_6022)), false
                    );
                this.id_5865 = false;
            }
        }
    }
}
