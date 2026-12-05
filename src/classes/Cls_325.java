package us.m0vy.moondlc.m0vyguard;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public enum Cls_325 {
    id_0413,
    id_0414;

    private static final Cls_325[] id_5872 = $values();
    private static final int id_5873 = -1382856918;
    private static final int id_5874 = -1065295735;
    private static final int bocjjfn5zt = 1313105720;
    private static final int rkopxszcqnu4f = -58419673;

    private static Cls_325[] $values() {
        int var0 = 543582192;
        var0 = Integer.rotateLeft(var0 * 1504539843, 23) ^ 369600339;
        int var1 = var0 ^ 2042428496;
        if ((var1 ^ var0) != 2042428496) {
            int var10000 = (1507498912 ^ var0) - 1502309987;
        }

        return new Cls_325[]{id_0413, id_0414};
    }

    private static CallSite e6izgeo4(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -1234138540;
            var15 = Integer.rotateLeft(var15 * -1908943193, 25) ^ -503836521;
            var15 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var15, 20);
            int var16 = var15 ^ 1795732000;
            if ((var16 ^ var15) != 1795732000) {
                int var10000 = (-579323788 ^ var15) - 1853020582;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.reverse((var4 ^ id_5873 ^ var1.hashCode() ^ var5 + id_5874 + var8 * 988175783) + id_5873) ^ id_5874);
            }

            String[] var9 = wapokr1p7mnnw1(new String(var7));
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

    private static CallSite xnqr7v60zmgv(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8]
                        ^ Integer.rotateLeft(var4 ^ bocjjfn5zt ^ var1.hashCode() ^ var5 + rkopxszcqnu4f ^ var8 * -1500887059 ^ bocjjfn5zt, 18)
                        ^ rkopxszcqnu4f
                );
            }

            String[] var9 = j3ureep7vnf(new String(var7));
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

    private static String[] wapokr1p7mnnw1(String var0) {
        int var5 = 707865703;
        var5 = Integer.rotateLeft(var5 * -114207365, 25) ^ -784560458;
        var5 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var5, 11);
        int var6 = var5 ^ -971286084;
        if ((var6 ^ var5) != -971286084) {
            int var10000 = (-332761637 ^ var5) + -841565301;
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

    private static String[] j3ureep7vnf(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }
}
