package us.m0vy.moondlc.m0vyguard;

import java.lang.reflect.Field;
import java.util.Map;
import java.util.Set;
import net.minecraft.client.MinecraftClient;
import org.lwjgl.glfw.GLFW;

public final class KeyNameUtil {
    private static Map keyCodes = new java.util.concurrent.ConcurrentHashMap<>();
    private static final int id_1561 = 189307011;
    private static final int id_2436 = 229849201;

    private KeyNameUtil() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }

    public static Set getKeyNames() {
        return keyCodes.keySet();
    }

    private static String shortenName(String name) {
        if (name == null || name.isEmpty()) {
            return name;
        }

        if (name.startsWith("LEFT_")) {
            return "L" + capitalize(name.substring(5));
        }

        if (name.startsWith("RIGHT_")) {
            return "R" + capitalize(name.substring(6));
        }

        if (name.startsWith("KP_")) {
            return "Numpad" + capitalize(name.substring(3));
        }

        if (name.equals("PRINT_SCREEN")) {
            return "PrintScreen";
        } else if (name.equals("CAPS_LOCK")) {
            return "CapsLock";
        } else if (name.equals("NUM_LOCK")) {
            return "NumLock";
        } else if (name.equals("PAGE_UP")) {
            return "PageUp";
        } else if (name.equals("PAGE_DOWN")) {
            return "PageDown";
        } else {
            return capitalize(name.replace("_", ""));
        }
    }

    public static int getKeyCode(String name) {
        if (name == null || name.isEmpty()) {
            return -1;
        }

        if (name.equalsIgnoreCase("None")) {
            return -1;
        }

        if (keyCodes.containsKey(name)) {
            return (int)((Integer)keyCodes.get(name));
        }

        if (name.startsWith("Mouse")) {
            try {
                int var10 = Integer.parseInt(name.substring(5)) - 1;
                if (var10 >= 0 && var10 <= 7) {
                    return (-100) + var10;
                }
            } catch (NumberFormatException exception) {
            }

            return -1;
        } else {
            try {
                for (Field field : GLFW.class.getDeclaredFields()) {
                    if (field.getName().startsWith("GLFW_KEY_") && field.getType() == int.class) {
                        String name2 = field.getName().substring("GLFW_KEY_".length());
                        if (shortenName(name2).equalsIgnoreCase(name) || name2.equalsIgnoreCase(name)) {
                            return field.getInt(null);
                        }
                    }
                }
            } catch (IllegalAccessException exception) {
                exception.printStackTrace();
            }

            return -1;
        }
    }

    private static String capitalize(String text) {
        if (LauncherSession.isTampered()) {
            throw null;
        } else if (text != null && !text.isEmpty()) {
            String text2 = text.toLowerCase();
            text2 = text2.replace(
                "accent",
                ""
            );
            text2 = text2.replace("control", "ctrl");
            text2 = text2.replace("super", "Super");
            text2 = text2.replace("minus", "Minus");
            text2 = text2.replace("equals", "Equals");
            return Character.toUpperCase(text2.charAt(0)) + text2.substring(1);
        } else {
            return "";
        }
    }

    public static boolean isPressed(int key) {
        if (key != -1 && key != -999) {
            MinecraftClient client = MinecraftClient.getInstance();
            if (client != null && client.getWindow() != null) {
                long handle = client.getWindow().getHandle();
                return key <= -93 ? GLFW.glfwGetMouseButton(handle, 100 + key) == 1 : GLFW.glfwGetKey(handle, key) == 1;
            } else {
                return false;
            }
        } else {
            return false;
        }
    }

    public static String getKeyName(int key) {
        if (key != -1 && key != (-999)) {
            for (int i = 0; i <= 7; i++) {
                if (key == -100 + i) {
                    return "Mouse" + (i + 1);
                }
            }

            try {
                for (Field field : GLFW.class.getDeclaredFields()) {
                    if (field.getName()
                            .startsWith(
                                "GLFW_KEY_"
                            )
                        && field.getType() == int.class
                        && field.getInt(null)
                            == key) {
                        String name = field.getName().substring("GLFW_KEY_".length());
                        return shortenName(name);
                    }
                }
            } catch (IllegalAccessException exception) {
                exception.printStackTrace();
            }

            return "None";
        } else {
            return "None";
        }
    }
}
