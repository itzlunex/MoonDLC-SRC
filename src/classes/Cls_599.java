package us.m0vy.moondlc.m0vyguard;

import net.minecraft.network.packet.c2s.play.ChatCommandSignedC2SPacket;
import us.movy.moondlc.Moondlc;

public class Cls_599 implements Cls_412 {
    private final Cls_255<Cls_729> id_9360 = Cls_599::id_8553;
    private static final int id_7933 = 400588825;
    private static final int id_9361 = 379480554;

    public Cls_599() {
        Moondlc.getInstance().getEventManager().id_3618(this);
    }

    private static void id_8553(Cls_729 var0) {
        if (var0.id_2280() instanceof ChatCommandSignedC2SPacket var1) {
            if (mc.player == null) {
                return;
            }

            String var7 = var1.command();
            if (var7.startsWith("ah me")) {
                mc.player.networkHandler.sendChatMessage("/ah " + mc.player.getName().getString());
                var0.id_4322();
            }

            if (var7.startsWith("ah sell ")) {
                String var3 = var7.replaceFirst("ah sell ", "");
                String var4 = Cls_478.id_8253(var3);
                mc.player.networkHandler.sendChatMessage("/ah sell " + Math.round(Float.parseFloat(var4)));
                var0.id_4322();
            }
        }
    }
}
