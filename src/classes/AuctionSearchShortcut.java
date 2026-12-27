package us.m0vy.moondlc.m0vyguard;

import net.minecraft.network.packet.c2s.play.ChatCommandSignedC2SPacket;
import us.movy.moondlc.Moondlc;

public class AuctionSearchShortcut implements ClientAccess {
    private final EventListener<PacketSendEvent> packetSendListener = AuctionSearchShortcut::onPacketSend;
    private static final int id_7933 = 400588825;
    private static final int id_9361 = 379480554;

    public AuctionSearchShortcut() {
        Moondlc.getInstance().getEventManager().register(this);
    }

    private static void onPacketSend(PacketSendEvent event) {
        if (event.getPacket() instanceof ChatCommandSignedC2SPacket packet) {
            if (mc.player == null) {
                return;
            }

            String command = packet.command();
            if (command.startsWith("ah me")) {
                mc.player.networkHandler.sendChatMessage("/ah " + mc.player.getName().getString());
                event.cancel();
            }

            if (command.startsWith("ah sell ")) {
                String expression = command.replaceFirst("ah sell ", "");
                String text = MathUtil.evaluateExpression(expression);
                mc.player.networkHandler.sendChatMessage("/ah sell " + Math.round(Float.parseFloat(text)));
                event.cancel();
            }
        }
    }
}
