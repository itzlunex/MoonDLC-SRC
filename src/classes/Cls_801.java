package us.m0vy.moondlc.m0vyguard;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public enum Cls_801 {
    id_11375,
    Cls_434,
    id_3628,
    id_3625;

    private static final Cls_801[] id_11376 = $values();
    private static final int id_1996 = -598897469;
    private static final int id_11377 = -217915072;
    private static final int vuelde34 = 109568790;
    private static final int fgwokhldx4 = 1101445480;

    private static Cls_801[] $values() {
        int var0 = 1055568311;
        var0 = Integer.rotateLeft(var0 * -1940973685, 23) ^ -815416189;
        int var1 = var0 ^ 1752719393;
        if ((var1 ^ var0) != 1752719393) {
            int var10000 = (1452462486 ^ var0) + -1191974643;
        }

        return new Cls_801[]{id_11375, Cls_434, id_3628, id_3625};
    }

    private static CallSite stql8v49(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 1846076458;
            var15 = Integer.rotateLeft(var15 * -1849955599, 10) ^ -1427602109;
            var15 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var15;
            var15 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var15, 3);
            int var16 = var15 ^ 1768785605;
            if ((var16 ^ var15) != 1768785605) {
                int var10000 = (124084975 ^ var15) - 1263485779;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ id_1996 ^ var1.hashCode()) + var5 + id_11377 + var8 ^ id_1996, 5) + id_11377);
            }

            String[] var9 = b8spto5nlzn(new String(var7));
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

    private static CallSite cmdfrxm7w(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ vuelde34 ^ var1.hashCode()) + var5 + fgwokhldx4 + var8 ^ vuelde34, 16) + fgwokhldx4
                );
            }

            String[] var9 = g4k99a9jtpouf(new String(var7));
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
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }

    private static String[] b8spto5nlzn(String var0) {
        int var5 = 1345188519;
        var5 = Integer.rotateLeft(var5 * 1785507127, 14) ^ -1345142279;
        int var6 = var5 ^ -1512974931;
        if ((var6 ^ var5) != -1512974931) {
            int var10000 = (-168024310 ^ var5) - 651434995;
        }

        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static String[] g4k99a9jtpouf(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }
}
