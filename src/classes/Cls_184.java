package us.m0vy.moondlc.m0vyguard;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public enum Cls_184 {
    id_3562,
    id_2661;

    private static final Cls_184[] id_3563 = $values();
    private static final int id_3564 = -886100560;
    private static final int id_0327 = 1872213055;
    private static final int ttcwrv8h3 = -449742633;
    private static final int ofm7d1co995 = -2015087778;

    private static Cls_184[] $values() {
        int var0 = Cls_247.id_3565(-541184001);
        int var1 = var0 ^ 842326898;
        if ((var1 ^ var0) != 842326898) {
            int var10000 = Integer.rotateLeft(-309670771 ^ var0, 16) - -936614834;
            var10000 = (int)(3402578027200441167L ^ var0 ^ 4039873014210884513L);
        }

        return new Cls_184[]{id_3562, id_2661};
    }

    private static CallSite jwmwh1q9(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -576317041;
            var15 = Integer.rotateLeft(var15 * -1922395937, 13) ^ 1455866619;
            var15 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var15;
            var15 = Integer.rotateRight((var2 != null ? System.identityHashCode(var2) : 0) ^ var15, 20);
            int var16 = var15 ^ 66484596;
            if ((var16 ^ var15) != 66484596) {
                int var10000 = (-565157637 ^ var15) - 201450722;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateLeft(var4 ^ id_3564 ^ var1.hashCode() ^ var5 + id_0327 ^ var8 * -72045433 ^ id_3564, 13) ^ id_0327);
            }

            String[] var9 = gxxv180nqc(new String(var7));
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
        } catch (Throwable var17) {
            throw new BootstrapMethodError(var17);
        }
    }

    private static String[] gxxv180nqc(String var0) {
        int var5 = Cls_247.id_3565(722096827);
        var5 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var5, 11);
        int var6 = var5 ^ 99664628;
        if ((var6 ^ var5) != 99664628) {
            int var10000 = Integer.rotateRight(788172879 ^ var5, 8) - -1263200052;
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

    private static String[] lua85wei5(String var0) {
        return var0.split("\u0001\u0016", -1);
    }

    private static CallSite d4t0r7tgp342(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ ttcwrv8h3 ^ var1.hashCode()) + var5 + ofm7d1co995 + var8 ^ ttcwrv8h3, 28) + ofm7d1co995
                );
            }

            String[] var9 = lua85wei5(new String(var7));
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
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }
}
