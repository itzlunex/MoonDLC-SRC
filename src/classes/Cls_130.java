package us.m0vy.moondlc.m0vyguard;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public enum Cls_130 {
    id_2671,
    id_0244,
    id_2672,
    id_2673;

    private static final Cls_130[] Cls_144 = $values();
    private static final int id_1064 = 663036752;
    private static final int id_2674 = -2115399504;
    private static final int qw8icp3en1vv1 = -1270065482;
    private static final int u48qt4aqkryb = -1502068482;

    private static Cls_130[] $values() {
        int var0 = id_2675.id_2676(1954190365);
        int var1 = var0 ^ -1790554749;
        if ((var1 ^ var0) != -1790554749) {
            int var10000 = (Integer.rotateRight(-516105826 ^ var0, 15) - 1253833053) * -516105825;
        }

        return new Cls_130[]{id_2671, id_0244, id_2672, id_2673};
    }

    private static String[] cx1as17vs(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static CallSite wg54vwgb(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 1477001851;
            var15 = Integer.rotateLeft(var15 * -425956855, 21) ^ 7028925;
            var15 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var15, 2);
            var15 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var15, 20);
            int var16 = var15 ^ 1704625307;
            if ((var16 ^ var15) != 1704625307) {
                int var10000 = (1033094880 ^ var15) - -939964047;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateLeft(var4 ^ id_1064 ^ var1.hashCode() ^ var5 + id_2674 ^ var8 * -1865053509 ^ id_1064, 26) ^ id_2674);
            }

            String[] var9 = g7kmvfnqxgn6(new String(var7));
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

    private static String[] g7kmvfnqxgn6(String var0) {
        int var1 = -2091179438;
        var1 = Integer.rotateLeft(var1 * 397210941, 11) ^ -1642742065;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 13);
        int var2 = var1 ^ 1967633702;
        if ((var2 ^ var1) != 1967633702) {
            int var10000 = (-165898380 ^ var1) + -1787570886;
        }

        return var0.split("\u0003\u0018", -1);
    }

    private static CallSite frw0nll7ndy(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8]
                        ^ Integer.reverse((var4 ^ qw8icp3en1vv1 ^ var1.hashCode() ^ var5 + u48qt4aqkryb + var8 * -1761001169) + qw8icp3en1vv1)
                        ^ u48qt4aqkryb
                );
            }

            String[] var9 = cx1as17vs(new String(var7));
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
