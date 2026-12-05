package us.m0vy.moondlc.m0vyguard;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public enum Cls_785 {
    id_3929,
    id_10908;

    private static final Cls_785[] id_9062 = $values();
    private static final int id_11255 = -433532014;
    private static final int id_9200 = -1558921660;
    private static final int b339n9g68e = 248684969;
    private static final int cbhhz3un = 930747086;

    private static Cls_785[] $values() {
        int var0 = id_11256.id_11257(-492897621);
        int var1 = var0 ^ 1775497730;
        if ((var1 ^ var0) != 1775497730) {
            int var10000 = Integer.rotateLeft(-1957885783 ^ var0, 4) + -491672654;
            var10000 = (int)(5332163639083592527L ^ var0 ^ -5739693576624194002L);
        }

        return new Cls_785[]{id_3929, id_10908};
    }

    private static CallSite tya5c0y0yrg0(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateLeft(var4 ^ b339n9g68e ^ var1.hashCode() ^ var5 + cbhhz3un ^ var8 * 818205151 ^ b339n9g68e, 23) ^ cbhhz3un
                );
            }

            String[] var9 = ag3m34dc264ag(new String(var7));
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

    private static String[] ag3m34dc264ag(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static String[] oxozhvaq1cpzxk(String var0) {
        int var5 = -1568241735;
        var5 = Integer.rotateLeft(var5 * -1515036391, 21) ^ -480742710;
        var5 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var5, 4);
        int var6 = var5 ^ 978437508;
        if ((var6 ^ var5) != 978437508) {
            int var10000 = (-1730723267 ^ var5) + 133881584;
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

    private static CallSite hkwloqn4q(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -1106553008;
            var15 = Integer.rotateLeft(var15 * -1985190911, 5) ^ 1686388069;
            var15 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var15;
            var15 = Integer.rotateLeft((var3 != null ? System.identityHashCode(var3) : 0) ^ var15, 10);
            int var16 = var15 ^ -1815907447;
            if ((var16 ^ var15) != -1815907447) {
                int var10000 = (768091353 ^ var15) + -913462208;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.reverse((var4 ^ id_11255 ^ var1.hashCode() ^ var5 + id_9200 + var8 * -1508861931) + id_11255) ^ id_9200);
            }

            String[] var9 = oxozhvaq1cpzxk(new String(var7));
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
}
