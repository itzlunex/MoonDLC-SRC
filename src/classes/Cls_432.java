package us.m0vy.moondlc.m0vyguard;

import com.sun.jna.Pointer;
import com.sun.jna.platform.win32.WinDef.DWORD;
import com.sun.jna.platform.win32.WinDef.HWND;
import com.sun.jna.platform.win32.WinDef.LPVOID;
import com.sun.jna.ptr.IntByReference;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import net.minecraft.class_310;
import org.lwjgl.glfw.GLFWNativeWin32;

public class Cls_432 {
    private static final int id_7403 = 20;
    private static final int id_7404 = -174282517;
    private static final int id_7405 = 1999536518;
    private static final int id_5014 = -1533884740;
    private static final int id_7406 = -1843284739;
    private static final int m17tkvxje9c0x = -1478413820;
    private static final int zjlsi63v1vm = 1489809589;



    private static CallSite id_7407(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -1895191841;
            var15 = Integer.rotateLeft(var15 * -406683031, 19) ^ -1623744825;
            var15 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var15;
            var15 = Integer.rotateRight((var2 != null ? System.identityHashCode(var2) : 0) ^ var15, 26);
            int var16 = var15 ^ 865760998;
            if ((var16 ^ var15) != 865760998) {
                int var10000 = (-1131160519 ^ var15) - 1297384439;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ id_5014 ^ var1.hashCode()) + var5 + id_7406 + var8 ^ id_5014, 9) + id_7406);
            }

            String[] var9 = id_4428(new String(var7));
            int var10 = Integer.parseInt(var9[3]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[2], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[1], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[1], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var17) {
            throw new BootstrapMethodError(var17);
        }
    }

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
            int var2 = -1139681942;
            var2 = Integer.rotateLeft(var2 * -405332307, 4) ^ 2010634664;
            int var3 = var2 ^ -1565170937;
            if ((var3 ^ var2) != -1565170937) {
                int var10000 = (514111085 ^ var2) + 52669899;
            }

            long var0 = class_310.method_1551().method_22683().method_4490();
            id_7408(var0);
        } catch (Exception var4) {
        }
    }

    private static CallSite haxjolm4jk(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8]
                        ^ Integer.rotateLeft(var4 ^ m17tkvxje9c0x ^ var1.hashCode() ^ var5 + zjlsi63v1vm ^ var8 * 1453688419 ^ m17tkvxje9c0x, 17)
                        ^ zjlsi63v1vm
                );
            }

            String[] var9 = xzcf73g4vteuel(new String(var7));
            int var10 = Integer.parseInt(var9[1]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[0], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[4], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[4], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }

    private static void id_1340(long var0, int var2) {
        try {
            int var8 = -2008541503;
            var8 = Integer.rotateLeft(var8 * 961679469, 25) ^ -902338034;
            var8 = (int)var0 ^ var8;
            var8 = var2 ^ var8;
            int var9 = var8 ^ -545894835;
            if ((var9 ^ var8) != -545894835) {
                int var10000 = (1463703692 ^ var8) + -1976538980;
            }

            if ((829 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var11) {
            throw null;
        }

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
                            var5, new DWORD(-9190714862859260622L ^ -9190714862859260634L), var7, new DWORD(-2759929111092421931L ^ -2759929111092421935L)
                        );
                }
            } catch (Exception var10) {
            }
        }
    }

    public static void id_5829() {
        try {
            int var2 = -179206329;
            var2 = Integer.rotateLeft(var2 * 1947853689, 6) ^ -1612161332;
            int var3 = var2 ^ -1121256633;
            if ((var3 ^ var2) != -1121256633) {
                int var10000 = (1216052224 ^ var2) - 808810694;
            }

            long var0 = class_310.method_1551().method_22683().method_4490();
            id_1340(var0, 0);
        } catch (Exception var4) {
        }
    }

    private static void id_7409() {
        int var0 = Cls_566.id_3868(735792811);
        int var1 = var0 ^ 2038853300;
        if ((var1 ^ var0) != 2038853300) {
            int var10000 = (Integer.rotateRight(1381834783 ^ var0, 13) - -39550212) * 1381834783;
        }

        Cls_834.id_0022();
    }

    private static boolean id_7410(String var0, CharSequence var1) {
        int var2 = Cls_566.id_3868(924971511);
        int var3 = var2 ^ 1532870556;
        if ((var3 ^ var2) != 1532870556) {
            int var10000 = Integer.rotateRight(1820085867 ^ var2, 16) + 661331504;
        }

        return var0.contains(var1);
    }

    private static Pointer id_2614(IntByReference var0) {
        int var1 = Cls_566.id_3868(-646455624);
        int var2 = var1 ^ 1099118991;
        if ((var2 ^ var1) != 1099118991) {
            int var10000 = (Integer.rotateRight(-1728780489 ^ var1, 6) - -1979343132) * -1728780489;
        }

        return var0.getPointer();
    }

    private static String[] id_4428(String var0) {
        int var5 = Cls_566.id_3868(-109104137);
        var5 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var5;
        int var6 = var5 ^ 630497885;
        if ((var6 ^ var5) != 630497885) {
            int var10000 = Integer.rotateRight(-588541526 ^ var5, 14) + -991673647;
        }

        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static String NoInteractModule(String var0, int var1, int var2, int var3) {
        try {
            int var6 = 292798699;
            var6 = Integer.rotateLeft(var6 * -621323695, 25) ^ -679919818;
            var6 = Integer.rotateLeft(var1 ^ var6, 8);
            var6 = var2 ^ var6;
            int var7 = var6 ^ 517390533;
            if ((var7 ^ var6) != 517390533) {
                int var10000 = (262471726 ^ var6) - -1167798443;
            }

            if ((779 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var8) {
            throw null;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ 1017730646) + var5 ^ id_7404, 18) ^ var2 + id_7405);
        }

        return new String(var4);
    }

    private static String id_7411(String var0) {
        int var1 = -853788611;
        var1 = Integer.rotateLeft(var1 * -424965817, 27) ^ -1211024293;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 6);
        int var2 = var1 ^ -412830646;
        if ((var2 ^ var1) != -412830646) {
            int var10000 = (712543351 ^ var1) - -1633713732;
        }

        return var0.toLowerCase();
    }

    private static String id_7413(String var0, int var1, int var2, int var3) {
        int var4 = Cls_566.id_3868(1275011414);
        var4 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var4, 27);
        var4 = var2 ^ var4;
        int var5 = var4 ^ 74266214;
        if ((var5 ^ var4) != 74266214) {
            int var10000 = (Integer.rotateLeft(1334974256 ^ var4, 12) + -1492226549) * 1334974257;
        }

        return NoInteractModule(var0, var1, var2, var3);
    }

    private static Pointer id_7412(long var0) {
        int var2 = -159786398;
        var2 = Integer.rotateLeft(var2 * -646600807, 13) ^ -2116559328;
        int var3 = var2 ^ 755846581;
        if ((var3 ^ var2) != 755846581) {
            int var10000 = (-613115945 ^ var2) - 335144882;
        }

        return Pointer.createConstant(var0);
    }

    public static void id_7408(long var0) {
        int var2 = 185997624;
        var2 = Integer.rotateLeft(var2 * -1491608181, 14) ^ -2088826469;
        var2 = (int)var0 ^ var2;
        int var3 = var2 ^ 338213931;
        if ((var3 ^ var2) != 338213931) {
            int var10000 = (524199187 ^ var2) + -1029487761;
        }

        id_1340(var0, 1);
    }
}
