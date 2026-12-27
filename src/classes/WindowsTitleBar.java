package us.m0vy.moondlc.m0vyguard;

import com.sun.jna.Pointer;
import com.sun.jna.platform.win32.WinDef.DWORD;
import com.sun.jna.platform.win32.WinDef.HWND;
import com.sun.jna.platform.win32.WinDef.LPVOID;
import com.sun.jna.ptr.IntByReference;
import net.minecraft.client.MinecraftClient;
import org.lwjgl.glfw.GLFWNativeWin32;

public class WindowsTitleBar {
    private static final int id_7404 = -174282517;
    private static final int id_7405 = 1999536518;

    public static void id_6257() {
        try {
            long handle = MinecraftClient.getInstance().getWindow().getHandle();
            applyColor(handle);
        } catch (Exception exception) {
        }
    }

    private static void applyColor(long handle, int var2) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        if (System.getProperty("os.name").toLowerCase().contains("windows")) {
            try {
                if (handle != 0L) {
                    long var3 = GLFWNativeWin32.glfwGetWin32Window(handle);
                    HWND hwnd = new HWND(Pointer.createConstant(var3));
                    IntByReference intByReference = new IntByReference(var2);
                    LPVOID lpvoid = new LPVOID(intByReference.getPointer());
                    DwmApi.INSTANCE
                        .DwmSetWindowAttribute(
                            hwnd, new DWORD(20L), lpvoid, new DWORD(4L)
                        );
                }
            } catch (Exception exception) {
            }
        }
    }

    public static void id_5829() {
        try {
            long handle = MinecraftClient.getInstance().getWindow().getHandle();
            applyColor(handle, 0);
        } catch (Exception exception) {
        }
    }

    public static void applyColor(long handle) {
        applyColor(handle, 1);
    }
}
