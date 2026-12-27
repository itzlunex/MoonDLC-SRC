package us.m0vy.moondlc.m0vyguard;

import net.minecraft.text.Text;
import net.minecraft.client.MinecraftClient;

public final class ChatUtil {
    private ChatUtil() {}

    public static void sendMessage(Text msg) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc != null && mc.player != null) {
            mc.player.sendMessage(msg, false);
        }
    }

    public static void addMessage(Text msg) {
        sendMessage(msg);
    }

    public static void sendWarning(Text msg) {
        sendMessage(msg);
    }
}
