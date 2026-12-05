package us.m0vy.moondlc.m0vyguard;

import com.sun.jna.Native;
import com.sun.jna.platform.win32.WinDef.DWORD;
import com.sun.jna.platform.win32.WinDef.HWND;
import com.sun.jna.platform.win32.WinDef.LPVOID;
import com.sun.jna.platform.win32.WinNT.HRESULT;
import com.sun.jna.win32.StdCallLibrary;
import com.sun.jna.win32.W32APIOptions;

public interface Cls_684 extends StdCallLibrary {
    Cls_684 INSTANCE = (Cls_684)Native.load("dwmapi", Cls_684.class, W32APIOptions.DEFAULT_OPTIONS);

    HRESULT DwmSetWindowAttribute(HWND var1, DWORD var2, LPVOID var3, DWORD var4);
}
