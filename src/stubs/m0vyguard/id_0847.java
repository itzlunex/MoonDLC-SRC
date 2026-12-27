package us.m0vy.moondlc.m0vyguard;

import net.minecraft.text.Text;
import net.minecraft.client.MinecraftClient;

public final class id_0847 {
    private id_0847() {}

    public static void id_0848(Text msg) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc != null && mc.player != null) {
            mc.player.sendMessage(msg, false);
        }
    }

    public static void id_0850(Text msg) {
        id_0848(msg);
    }

    public static void id_4240(Text msg) {
        id_0848(msg);
    }
}
