package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public final class Cls_295 {
    public static Cls_258 id_1147 = load("bold", "bold");
    public static Cls_258 id_2372 = load("semibold", "semibold");
    public static Cls_258 id_1294 = load("regular", "regular");
    public static Cls_258 Cls_821 = load("medium", "medium");
    public static Cls_258 id_5526 = load("icons", "icons");
    public static Cls_258 id_0415 = load("hud_icons", "hud_icons");
    public static Cls_258 Cls_313 = load("roundbold", "roundbold");
    public static Cls_258 id_5527 = load("lucide", "lucide");
    public static Cls_258 Cls_132 = load("lupa", "lupa");
    public static Cls_258 Cls_456 = load("moon_logo", "moon_logo");

    private static boolean loaded = false;

    public static void ensureLoaded() {
        if (loaded) return;
        Cls_258 test = load("bold", "bold");
        if (test.id_1187() == 0) return;
        loaded = true;
        id_1147 = test;
        id_2372 = load("semibold", "semibold");
        id_1294 = load("regular", "regular");
        Cls_821 = load("medium", "medium");
        id_5526 = load("icons", "icons");
        id_0415 = load("hud_icons", "hud_icons");
        Cls_313 = load("roundbold", "roundbold");
        id_5527 = load("lucide", "lucide");
        Cls_132 = load("lupa", "lupa");
        Cls_456 = load("moon_logo", "moon_logo");
    }

    private static Cls_258 load(String name, String file) {
        try {
            return Cls_258.id_5151().id_1252(name).id_2953(file).id_0956(file).id_2955();
        } catch (Throwable t) {
            t.printStackTrace();
            return Cls_258.fallback(name);
        }
    }
    private static final int id_5528 = -845891133;
    private static final int id_5529 = 2030437396;
    private static final int z3c17sopzn = -710024705;
    private static final int wd23pep9gaw9 = 1549338340;

    private Cls_295() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }



    private static String[] quq5vlugxy4q8a(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static String id_4718(String var0, int var1, int var2, int var3) {
        try {
            int var6 = -1044007220;
            var6 = Integer.rotateLeft(var6 * -959944257, 19) ^ -732621446;
            var6 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var6;
            var6 = Integer.rotateRight(var1 ^ var6, 29);
            int var7 = var6 ^ -1624471617;
            if ((var7 ^ var6) != -1624471617) {
                int var10000 = (1592340851 ^ var6) - 1286827424;
            }

            if ((596 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var8) {
            throw null;
        }

        if (Cls_834.id_0025()) {
            throw null;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ -2072056741 ^ var2 - var5) + id_5529, 26) ^ id_5528 + var5 * 898370713);
        }

        return new String(var4);
    }

    private static CallSite usl20slm7(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8]
                        ^ Integer.rotateLeft(var4 ^ z3c17sopzn ^ var1.hashCode() ^ var5 + wd23pep9gaw9 ^ var8 * -1378307331 ^ z3c17sopzn, 26)
                        ^ wd23pep9gaw9
                );
            }

            String[] var9 = quq5vlugxy4q8a(new String(var7));
            int var10 = Integer.parseInt(var9[3]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[1], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[2], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[2], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }
}
