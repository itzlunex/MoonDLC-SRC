package us.m0vy.moondlc.m0vyguard;

import net.minecraft.client.MinecraftClient;
import org.lwjgl.glfw.GLFW;

public final class Cls_799 {
    private static int id_1385;
    private static boolean id_4037;
    private static long id_11345;
    private static String id_11346;

    private Cls_799() {
    }

    public static void id_8327(MinecraftClient var0) {
        if (var0 != null && var0.getWindow() != null) {
            long var1 = System.currentTimeMillis();
            if (var1 >= id_11345) {
                String var3 = id_11347();
                if (!var3.equals(id_11346)) {
                    GLFW.glfwSetWindowTitle(var0.getWindow().getHandle(), var3);
                    id_11346 = var3;
                }

                id_2680(var1);
            }
        }
    }

    public static String id_11347() {
        int var0 = Math.max(0, Math.min(" - You made the right choice".length(), id_1385));
        return id_6226() + " - You made the right choice".substring(0, var0);
    }

    private static String[] rlskutiyvut(String var0) {
        return var0.split("\u0004\u0012", -1);
    }

    public static String id_6226() {
        return "Moondlc 2.0";
    }

    private static void id_2680(long var0) {
        if (!id_4037) {
            if (id_1385 < " - You made the right choice".length()) {
                id_1385++;
                id_11345 = var0 + 95L;
            } else {
                id_4037 = true;
                id_11345 = var0 + 1150L;
            }
        } else if (id_1385 > 0) {
            id_1385--;
            id_11345 = var0 + 45L;
        } else {
            id_4037 = false;
            id_11345 = var0 + 450L;
        }
    }
}
