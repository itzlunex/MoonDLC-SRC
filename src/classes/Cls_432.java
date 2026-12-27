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

    public static void id_6257() {
        try {
            long var0 = MinecraftClient.getInstance().getWindow().getHandle();
            id_7408(var0);
        } catch (Exception var4) {
        }
    }

    private static void id_1340(long var0, int var2) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        if (System.getProperty("os.name").toLowerCase().contains("windows")) {
            try {
                if (var0 != 0L) {
                    long var3 = GLFWNativeWin32.glfwGetWin32Window(var0);
                    HWND var5 = new HWND(Pointer.createConstant(var3));
                    IntByReference var6 = new IntByReference(var2);
                    LPVOID var7 = new LPVOID(var6.getPointer());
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

    public static void id_7408(long var0) {
        id_1340(var0, 1);
    }
}
