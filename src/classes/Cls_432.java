package us.m0vy.moondlc.m0vyguard;

import com.sun.jna.Pointer;
import com.sun.jna.platform.win32.WinDef.DWORD;
import com.sun.jna.platform.win32.WinDef.HWND;
import com.sun.jna.platform.win32.WinDef.LPVOID;
import com.sun.jna.ptr.IntByReference;
import net.minecraft.client.MinecraftClient;
import org.lwjgl.glfw.GLFWNativeWin32;

public class Cls_432 {
    private static final int id_7404 = -174282517;
    private static final int id_7405 = 1999536518;

    private static String[] xzcf73g4vteuel(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    public static void id_6257() {
        try {
            long var0 = MinecraftClient.getInstance().getWindow().getHandle();
            id_7408(var0);
        } catch (Exception var4) {
        }
    }

    private static void id_1340(long var0, int var2) {
        if (!Cls_834.id_0021()) {
            id_7409();
        }

        if (id_7410(id_7411(System.getProperty("os.name")), "windows")) {
            try {
                if (var0 != 0L) {
                    long var3 = GLFWNativeWin32.glfwGetWin32Window(var0);
                    HWND var5 = new HWND(id_7412(var3));
                    IntByReference var6 = new IntByReference(var2);
                    LPVOID var7 = new LPVOID(id_2614(var6));
                    Cls_684.INSTANCE
                        .DwmSetWindowAttribute(
                            var5, new DWORD(20L), var7, new DWORD(4L)
                        );
                }
            } catch (Exception var10) {
            }
        }
    }

    public static void id_5829() {
        try {
            long var0 = MinecraftClient.getInstance().getWindow().getHandle();
            id_1340(var0, 0);
        } catch (Exception var4) {
        }
    }

    private static void id_7409() {
        Cls_834.id_0022();
    }

    private static boolean id_7410(String var0, CharSequence var1) {
        return var0.contains(var1);
    }

    private static Pointer id_2614(IntByReference var0) {
        return var0.getPointer();
    }

    private static String NoInteractModule(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ 1017730646) + var5 ^ id_7404, 18) ^ var2 + id_7405);
        }

        return new String(var4);
    }

    private static String id_7411(String var0) {
        return var0.toLowerCase();
    }

    private static String id_7413(String var0, int var1, int var2, int var3) {
        return NoInteractModule(var0, var1, var2, var3);
    }

    private static Pointer id_7412(long var0) {
        return Pointer.createConstant(var0);
    }

    public static void id_7408(long var0) {
        id_1340(var0, 1);
    }
}
