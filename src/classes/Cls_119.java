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

    private static String id_2438(String var0, int var1, int var2, int var3) {
        return id_2439(var0, var1, var2, var3);
    }

    private static String id_2440(String var0) {
        return id_2441(var0);
    }

    public static Set Cls_814() {
        return id_2435.keySet();
    }

    private static String[] xpo3pbd9eml5(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static int id_1301(int var0) {
        return Integer.reverse(var0);
    }

    private static String id_2443(String var0) {
        if (var0 == null || var0.isEmpty()) {
            return var0;
        }

        if (var0.startsWith("LEFT_")) {
            return "L" + id_2444(var0.substring(5));
        }

        if (var0.startsWith("RIGHT_")) {
            return "R" + id_2445(var0.substring(id_2446(3072, 23)));
        }

        if (var0.startsWith(id_2439("⚑郐丱", -1634841475, id_2447(1044993096, 15), 1943923241))) {
            return "Numpad" + id_2441(var0.substring(3));
        }

        if (var0.equals("PRINT_S".concat(id_2448("䦛\uffd0℩嚒飿", -107053779, id_2449(-133654927) ^ -2082426128, 1943923241)))) {
            return id_2450(
                "id_2451䯳锆\ue2baⳆ穌잦ᇐ彭ꢓ\uf63d", -774161625, 624888840, id_2452(347729653, 9)
            );
        } else if (var0.equals("CAPS_LOCK")) {
            return "CapsLock";
        } else if (var0.equals("NUM_LOCK")) {
            return id_2439(
                "︒䡳隅\ue11f⽚移쐩", -495199325, -146670516, id_1301(-806494356) ^ 1160142298
            );
        } else if (var0.equals("PAGE_UP")) {
            return "PageUp";
        } else if (var0.equals(id_2453("᭦괭珅Ѽ쨀鲶Ⅷ\uf718릫", id_2454(-2046032108, 1), 1132960703, 1943923241))) {
            return "PageDown";
        } else {
            return id_2440(id_2455(var0, "_", ""));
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
            return id_2456((Integer)id_2435.get(var0));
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
                id_2464("뎷ׯ\udb01겼拑㑦", id_2465(-462345551, 12), -1777445882, -2131826156),
                ""
            );
            var1 = var1.replace("control", "ctrl");
            var1 = var1.replace("super", "Super");
            var1 = var1.replace("minus", "Minus");
            var1 = var1.replace(id_2438("\uf06a䘤风\uef61ℊ瞸", 461300149, 1772926948, id_2466(1081570570, 1)), "Equals");
            return Character.toUpperCase(var1.charAt(0)) + var1.substring(1);
        } else {
            return "";
        }
    }

    private static String Cls_116(String var0, int var1, int var2, int var3) {
        return id_2439(var0, var1, var2, var3);
    }

    private static String id_2467(String var0, int var1, int var2, int var3) {
        return id_2439(var0, var1, var2, var3);
    }

    private static String id_2464(String var0, int var1, int var2, int var3) {
        return id_2439(var0, var1, var2, var3);
    }

    private static String id_2445(String var0) {
        return id_2441(var0);
    }

    private static String id_2468(String var0, int var1, int var2, int var3) {
        return id_2439(var0, var1, var2, var3);
    }

    private static String id_2469(String var0, int var1, int var2, int var3) {
        return id_2439(var0, var1, var2, var3);
    }

    private static String id_2455(String var0, CharSequence var1, CharSequence var2) {
        return var0.replace(var1, var2);
    }

    private static int id_2466(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    private static int id_2456(Integer var0) {
        return var0;
    }

    private static String id_2470(String var0, int var1, int var2, int var3) {
        return id_2439(var0, var1, var2, var3);
    }

    private static int id_2449(int var0) {
        return Integer.reverse(var0);
    }

    private static String id_2448(String var0, int var1, int var2, int var3) {
        return id_2439(var0, var1, var2, var3);
    }

    private static int id_2452(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    private static int id_2465(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    private static String id_2453(String var0, int var1, int var2, int var3) {
        return id_2439(var0, var1, var2, var3);
    }

    private static String id_2450(String var0, int var1, int var2, int var3) {
        return id_2439(var0, var1, var2, var3);
    }

    private static String id_2471(String var0, int var1, int var2, int var3) {
        return id_2439(var0, var1, var2, var3);
    }

    public static boolean id_0080(int var0) {
        if (var0 != -1 && var0 != -999) {
            MinecraftClient var1 = id_2472();
            if (var1 != null && var1.getWindow() != null) {
                long var2 = var1.getWindow().getHandle();
                return var0 <= -93 ? id_2473(var2, (100) + var0) == 1 : GLFW.glfwGetKey(var2, var0) == 1;
            } else {
                return false;
            }
        } else {
            return false;
        }
    }

    private static MinecraftClient id_2472() {
        return MinecraftClient.getInstance();
    }

    private static String id_2474(String var0, int var1, int var2, int var3) {
        return id_2439(var0, var1, var2, var3);
    }

    private static String id_2444(String var0) {
        return id_2441(var0);
    }

    private static int id_2454(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    private static int Cls_267(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    private static String id_1810(String var0, int var1, int var2, int var3) {
        return id_2439(var0, var1, var2, var3);
    }

    private static int id_2447(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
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
                                id_2439("윷煦꾂\ud828ᙆ䃿id_2476⭐旼", id_2477(-1636108896) ^ 1898370274, -1515891936, -53948685)
                            )
                        && var4.getType() == int.class
                        && var4.getInt(null)
                            == var0) {
                        String var5 = var4.getName().substring("GLFW_KEY_".length());
                        return id_1761(var5);
                    }
                }
            } catch (IllegalAccessException var8) {
                var8.printStackTrace();
            }

            return id_2468("蛩を\uee7d駍", -1397304633, Cls_267(70535574, 1), -53948685);
        } else {
            return "None";
        }
    }

    private static int id_2477(int var0) {
        return Integer.reverse(var0);
    }

    private static String id_1761(String var0) {
        return id_2443(var0);
    }

    private static String id_2439(String var0, int var1, int var2, int var3) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft(var1 ^ var3 ^ -420754572 ^ var2 ^ var5 * -1768178195 ^ id_1561, 10) ^ id_2436);
        }

        return new String(var4);
    }

    private static String id_2478(String var0, int var1, int var2, int var3) {
        return id_2439(var0, var1, var2, var3);
    }

    private static int id_2473(long var0, int var2) {
        return GLFW.glfwGetMouseButton(var0, var2);
    }

    private static int id_2446(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }
}
