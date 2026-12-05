package us.m0vy.moondlc.m0vyguard;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public enum Cls_830 {
    id_4454,
    id_3091,
    id_4451;

    private static final Cls_830[] id_7717 = $values();
    private static final int id_5453 = -1460306073;
    private static final int id_11630 = 437506041;
    private static final int yid0nd1m3g391 = -845178715;
    private static final int yr4pacd2ing = -594078152;

    private static Cls_830[] $values() {
        int var0 = 531016853;
        var0 = Integer.rotateLeft(var0 * 382432031, 19) ^ 1133183339;
        int var1 = var0 ^ 249611745;
        if ((var1 ^ var0) != 249611745) {
            int var10000 = (289827188 ^ var0) + -136128035;
        }

        return new Cls_830[]{id_4454, id_3091, id_4451};
    }

    private static CallSite gajnzszcrmzi(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8]
                        ^ Integer.rotateLeft(var4 ^ yid0nd1m3g391 ^ var1.hashCode() ^ var5 + yr4pacd2ing ^ var8 * 869834047 ^ yid0nd1m3g391, 8)
                        ^ yr4pacd2ing
                );
            }

            String[] var9 = qmq86qagztnqt6(new String(var7));
            int var10 = Integer.parseInt(var9[2]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[3], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[0], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[0], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }

    private static String[] mc2g68fm9bctjr(String var0) {
        int var1 = 2055407839;
        var1 = Integer.rotateLeft(var1 * 343187747, 17) ^ 112798515;
        int var2 = var1 ^ 570575846;
        if ((var2 ^ var1) != 570575846) {
            int var10000 = (1484866361 ^ var1) + -200670812;
        }

        return var0.split("\u0003\u0012", -1);
    }

    private static CallSite nbpj8nejil8k(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -1162988678;
            var15 = Integer.rotateLeft(var15 * 1618024441, 26) ^ 1831260625;
            var15 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var15, 10);
            var15 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var15;
            int var16 = var15 ^ 701331777;
            if ((var16 ^ var15) != 701331777) {
                int var10000 = (-1822209477 ^ var15) + -123057687;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ id_5453 ^ var1.hashCode()) + var5 + id_11630 + var8 ^ id_5453, 13) + id_11630);
            }

            String[] var9 = mc2g68fm9bctjr(new String(var7));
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

    private static String[] qmq86qagztnqt6(String var0) {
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
