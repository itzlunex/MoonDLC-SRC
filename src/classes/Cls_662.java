package us.m0vy.moondlc.m0vyguard;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public enum Cls_662 {
    id_9983,
    id_9984,
    id_1386;

    private static final Cls_662[] id_1167 = $values();
    private static final int id_5211 = 1649671465;
    private static final int id_4771 = 851616340;
    private static final int vq32j62iwz0f = 200500925;
    private static final int zyttxyu83ok = -1457583563;

    private static Cls_662[] $values() {
        int var0 = 1836279530;
        var0 = Integer.rotateLeft(var0 * -1860416515, 13) ^ 1726137589;
        int var1 = var0 ^ 2055036336;
        if ((var1 ^ var0) != 2055036336) {
            int var10000 = (386808666 ^ var0) + -2109227611;
        }

        return new Cls_662[]{id_9983, id_9984, id_1386};
    }

    private static String[] jqbzqifay(String var0) {
        int var1 = -899427892;
        var1 = Integer.rotateLeft(var1 * 847183153, 28) ^ 496042867;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 23);
        int var2 = var1 ^ -1091851681;
        if ((var2 ^ var1) != -1091851681) {
            int var10000 = (1955101587 ^ var1) - -612262311;
        }

        return var0.split("\u0006\u001a", -1);
    }

    private static String[] vy7tflmpkm(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static CallSite koo4utq9u04(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 462815942;
            var15 = Integer.rotateLeft(var15 * -205733497, 28) ^ -2050188761;
            var15 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var15;
            var15 = Integer.rotateLeft(var4 ^ var15, 23);
            int var16 = var15 ^ 1667624904;
            if ((var16 ^ var15) != 1667624904) {
                int var10000 = (2029251854 ^ var15) - -1817963095;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.reverse((var4 ^ id_5211 ^ var1.hashCode() ^ var5 + id_4771 + var8 * -2102452285) + id_5211) ^ id_4771);
            }

            String[] var9 = jqbzqifay(new String(var7));
            int var10 = Integer.parseInt(var9[2]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[0], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[3], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[3], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var17) {
            throw new BootstrapMethodError(var17);
        }
    }

    private static CallSite ul51qr8k5hkiax(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8]
                        ^ Integer.rotateLeft(var4 ^ vq32j62iwz0f ^ var1.hashCode() ^ var5 + zyttxyu83ok ^ var8 * -271896315 ^ vq32j62iwz0f, 27)
                        ^ zyttxyu83ok
                );
            }

            String[] var9 = vy7tflmpkm(new String(var7));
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
}
