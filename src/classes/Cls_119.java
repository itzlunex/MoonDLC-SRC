package us.m0vy.moondlc.m0vyguard;

import java.lang.reflect.Field;
import java.util.Map;
import java.util.Set;
import net.minecraft.client.MinecraftClient;
import org.lwjgl.glfw.GLFW;

public final class Cls_119 {
    private static Map id_2435 = new java.util.concurrent.ConcurrentHashMap<>();
    private static final int id_1561 = 189307011;
    private static final int id_2436 = 229849201;

    private Cls_119() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }

    public static Set Cls_814() {
        return id_2435.keySet();
    }

    private static String id_2443(String var0) {
        if (var0 == null || var0.isEmpty()) {
            return var0;
        }

        if (var0.startsWith("LEFT_")) {
            return "L" + id_2441(var0.substring(5));
        }

        if (var0.startsWith("RIGHT_")) {
            return "R" + id_2441(var0.substring(6));
        }

        if (var0.startsWith("KP_")) {
            return "Numpad" + id_2441(var0.substring(3));
        }

        if (var0.equals("PRINT_SCREEN")) {
            return "PrintScreen";
        } else if (var0.equals("CAPS_LOCK")) {
            return "CapsLock";
        } else if (var0.equals("NUM_LOCK")) {
            return "NumLock";
        } else if (var0.equals("PAGE_UP")) {
            return "PageUp";
        } else if (var0.equals("PAGE_DOWN")) {
            return "PageDown";
        } else {
            return id_2441(var0.replace("_", ""));
        }
    }

    public static int id_0940(String var0) {
        if (var0 == null || var0.isEmpty()) {
            return -1;
        }

        if (var0.equalsIgnoreCase("None")) {
            return -1;
        }

        if (id_2435.containsKey(var0)) {
            return (int)((Integer)id_2435.get(var0));
        }

        if (var0.startsWith("Mouse")) {
            try {
                int var10 = Integer.parseInt(var0.substring(5)) - 1;
                if (var10 >= 0 && var10 <= 7) {
                    return (-100) + var10;
                }
            } catch (NumberFormatException var8) {
            }

            return -1;
        } else {
            try {
                for (Field var4 : GLFW.class.getDeclaredFields()) {
                    if (var4.getName().startsWith("GLFW_KEY_") && var4.getType() == int.class) {
                        String var5 = var4.getName().substring("GLFW_KEY_".length());
                        if (id_2443(var5).equalsIgnoreCase(var0) || var5.equalsIgnoreCase(var0)) {
                            return var4.getInt(null);
                        }
                    }
                }
            } catch (IllegalAccessException var9) {
                var9.printStackTrace();
            }

            return -1;
        }
    }

    private static String id_2441(String var0) {
        if (Cls_834.id_0025()) {
            throw null;
        } else if (var0 != null && !var0.isEmpty()) {
            String var1 = var0.toLowerCase();
            var1 = var1.replace(
                "accent",
                ""
            );
            var1 = var1.replace("control", "ctrl");
            var1 = var1.replace("super", "Super");
            var1 = var1.replace("minus", "Minus");
            var1 = var1.replace("equals", "Equals");
            return Character.toUpperCase(var1.charAt(0)) + var1.substring(1);
        } else {
            return "";
        }
    }

    public static boolean id_0080(int var0) {
        if (var0 != -1 && var0 != -999) {
            MinecraftClient var1 = MinecraftClient.getInstance();
            if (var1 != null && var1.getWindow() != null) {
                long var2 = var1.getWindow().getHandle();
                return var0 <= -93 ? GLFW.glfwGetMouseButton(var2, 100 + var0) == 1 : GLFW.glfwGetKey(var2, var0) == 1;
            } else {
                return false;
            }
        } else {
            return false;
        }
    }

    public static String id_0944(int var0) {
        if (var0 != -1 && var0 != (-999)) {
            for (int var1 = 0; var1 <= 7; var1++) {
                if (var0 == -100 + var1) {
                    return "Mouse" + (var1 + 1);
                }
            }

            try {
                for (Field var4 : GLFW.class.getDeclaredFields()) {
                    if (var4.getName()
                            .startsWith(
                                "GLFW_KEY_"
                            )
                        && var4.getType() == int.class
                        && var4.getInt(null)
                            == var0) {
                        String var5 = var4.getName().substring("GLFW_KEY_".length());
                        return id_2443(var5);
                    }
                }
            } catch (IllegalAccessException var8) {
                var8.printStackTrace();
            }

            return "None";
        } else {
            return "None";
        }
    }
}
