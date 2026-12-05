package us.m0vy.moondlc.m0vyguard;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public enum Cls_700 {
    id_9090,
    Cls_115,
    id_0076,
    id_8457;

    private static final Cls_700[] id_8617 = $values();
    private static final int id_3482 = 1956245683;
    private static final int id_5416 = 612293858;
    private static final int lbrc1xdo = 1239232737;
    private static final int i4q0mlmbfky = -1374722654;

    private static Cls_700[] $values() {
        int var0 = id_3948.id_10382(-438771972);
        int var1 = var0 ^ -943221582;
        if ((var1 ^ var0) != -943221582) {
            int var10000 = Integer.rotateRight(572475982 ^ var0, 7) - 640130733;
        }

        return new Cls_700[]{id_9090, Cls_115, id_0076, id_8457};
    }

    private static CallSite fo1mqd8it(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ lbrc1xdo ^ var1.hashCode()) + var5 + i4q0mlmbfky + var8 ^ lbrc1xdo, 11) + i4q0mlmbfky
                );
            }

            String[] var9 = g3wv5bwz(new String(var7));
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

    private static String[] g3wv5bwz(String var0) {
        return var0.split("\u0002\u001b", -1);
    }

    private static CallSite muxg7oys(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 1122436033;
            var15 = Integer.rotateLeft(var15 * -36353391, 16) ^ 929957997;
            var15 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var15, 25);
            var15 = Integer.rotateRight((var2 != null ? System.identityHashCode(var2) : 0) ^ var15, 20);
            int var16 = var15 ^ -1563376239;
            if ((var16 ^ var15) != -1563376239) {
                int var10000 = (-533215664 ^ var15) - 228523801;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.reverse((var4 ^ id_3482 ^ var1.hashCode() ^ var5 + id_5416 + var8 * 2114918431) + id_3482) ^ id_5416);
            }

            String[] var9 = zbccrvot7vopo(new String(var7));
            int var10 = Integer.parseInt(var9[0]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[3], var11);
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

    private static String[] zbccrvot7vopo(String var0) {
        int var1 = 1062423939;
        var1 = Integer.rotateLeft(var1 * 623121999, 16) ^ 1369819072;
        int var2 = var1 ^ 1864558670;
        if ((var2 ^ var1) != 1864558670) {
            int var10000 = (1349625293 ^ var1) + -2130482475;
        }

        return var0.split("\u0001\u001a", -1);
    }
}
