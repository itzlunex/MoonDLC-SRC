package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public final class Cls_636 {
    private static Cls_224 id_9622;
    private static Cls_224 id_9623;
    private static final int id_9624 = 1952082991;
    private static final int id_4742 = -440461186;
    private static final int id_8564 = -1648375533;
    private static final int id_9625 = 1508479800;
    private static final int fixmgvkjl = 1791493271;
    private static final int lw0hs56wkujx8 = -1423264707;

    private Cls_636() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }



    public static Cls_224 id_3463() {
        int var0 = Cls_037.id_0966(-4710272);
        int var1 = var0 ^ 1582829264;
        if ((var1 ^ var0) != 1582829264) {
            int var10000 = (Integer.rotateLeft(-1579143600 ^ var0, 7) + -1635566869) * -1579143599;
        }

        return id_9622;
    }

    private static CallSite id_9626(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -2054452175;
            var15 = Integer.rotateLeft(var15 * -254981835, 10) ^ -2105221262;
            var15 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var15;
            var15 = (var2 != null ? System.identityHashCode(var2) : 0) ^ var15;
            int var16 = var15 ^ 841680453;
            if ((var16 ^ var15) != 841680453) {
                int var10000 = (-1214215564 ^ var15) - 59850667;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateLeft(var4 ^ id_8564 ^ var1.hashCode() ^ var5 + id_9625 ^ var8 * 1496991491 ^ id_8564, 7) ^ id_9625);
            }

            String[] var9 = id_7080(new String(var7));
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
        } catch (Throwable var17) {
            throw new BootstrapMethodError(var17);
        }
    }

    private static String id_5554(String var0, int var1, int var2, int var3) {
        try {
            int var6 = 1933714536;
            var6 = Integer.rotateLeft(var6 * -203042305, 13) ^ -977032318;
            var6 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var6, 22);
            var6 = var2 ^ var6;
            int var7 = var6 ^ 1682629817;
            if ((var7 ^ var6) != 1682629817) {
                int var10000 = (386449617 ^ var6) - -52501318;
            }

            if ((695 & 0) != 0) {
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
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft((var1 ^ var3 ^ 1352091339) + id_9624 ^ Integer.reverse(var2 + var5 * 652934333), 8) - id_4742);
        }

        return new String(var4);
    }

    private static String[] id_7080(String var0) {
        int var1 = -1010378972;
        var1 = Integer.rotateLeft(var1 * -724623899, 28) ^ 1752914567;
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 8);
        int var2 = var1 ^ -2107874775;
        if ((var2 ^ var1) != -2107874775) {
            int var10000 = (1100657933 ^ var1) + -51571011;
        }

        return var0.split("\u0006\u0011", -1);
    }

    public static void id_0015(Cls_224 var0) {
        int var1 = 2114921287;
        var1 = Integer.rotateLeft(var1 * 2027889347, 8) ^ -367774324;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 601080204;
        if ((var2 ^ var1) != 601080204) {
            int var10000 = (1574757067 ^ var1) + -81674922;
        }

        id_9622 = var0;
    }

    public static Cls_224 id_9627() {
        int var0 = -1952534944;
        var0 = Integer.rotateLeft(var0 * -565189439, 12) ^ -447012687;
        int var1 = var0 ^ -1869626801;
        if ((var1 ^ var0) != -1869626801) {
            int var10000 = (454126639 ^ var0) - 500032192;
        }

        return id_9623;
    }

    public static void id_9628(Cls_224 var0) {
        int var1 = 81826322;
        var1 = Integer.rotateLeft(var1 * -1010273723, 28) ^ 135945934;
        int var2 = var1 ^ -1980283821;
        if ((var2 ^ var1) != -1980283821) {
            int var10000 = (-1927817663 ^ var1) - -1809420499;
        }

        id_9623 = var0;
    }

    private static CallSite vrwkmz5l3(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ fixmgvkjl ^ var1.hashCode() ^ var5 + lw0hs56wkujx8 + var8 * -647190335) + fixmgvkjl) ^ lw0hs56wkujx8
                );
            }

            String[] var9 = pkialc8rc(new String(var7));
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

    private static String[] pkialc8rc(String var0) {
        return var0.split("\u0004\u0015", -1);
    }
}
