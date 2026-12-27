package us.m0vy.moondlc.m0vyguard;

import net.minecraft.client.MinecraftClient;
import org.lwjgl.glfw.GLFW;

public final class WindowTitleAnimator {
    private static int visibleCharacters;
    private static boolean id_4037;
    private static long id_11345;
    private static String text2;

    private WindowTitleAnimator() {
    }

    public static void id_8327(MinecraftClient client) {
        if (client != null && client.getWindow() != null) {
            long now = System.currentTimeMillis();
            if (now >= id_11345) {
                String text = getAnimatedTitle();
                if (!text.equals(text2)) {
                    GLFW.glfwSetWindowTitle(client.getWindow().getHandle(), text);
                    text2 = text;
                }

                id_2680(now);
            }
        }
    }

    public static String getAnimatedTitle() {
        int var0 = Math.max(0, Math.min(" - You made the right choice".length(), visibleCharacters));
        return id_6226() + " - You made the right choice".substring(0, var0);
    }

    public static String id_6226() {
        return "Moondlc 2.0";
    }

    private static void id_2680(long now) {
        if (!id_4037) {
            if (visibleCharacters < " - You made the right choice".length()) {
                visibleCharacters++;
                id_11345 = now + 95L;
            } else {
                id_4037 = true;
                id_11345 = now + 1150L;
            }
        } else if (visibleCharacters > 0) {
            visibleCharacters--;
            id_11345 = now + 45L;
        } else {
            id_4037 = false;
            id_11345 = now + 450L;
        }
    }
}
