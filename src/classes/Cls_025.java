package us.m0vy.moondlc.m0vyguard;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public enum Cls_025 {
    id_0863,
    id_0864,
    id_0865;

    private static final Cls_025[] id_0866 = $values();
    private static final int id_0867 = -1660798543;
    private static final int id_0868 = 795495496;
    private static final int tmxsjtiuv59z = 790393468;
    private static final int pj1l6pku = 660206807;

    private static Cls_025[] $values() {
        int var0 = 1670092077;
        var0 = Integer.rotateLeft(var0 * 2130039587, 11) ^ -1348199703;
        int var1 = var0 ^ -1081065141;
        if ((var1 ^ var0) != -1081065141) {
            int var10000 = (-602155930 ^ var0) - -1255734234;
        }

        return new Cls_025[]{id_0863, id_0864, id_0865};
    }

    private static String[] jrp8c6dlsdd0(String var0) {
        int var5 = 358228939;
        var5 = Integer.rotateLeft(var5 * 1150620637, 12) ^ -1813269259;
        var5 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var5, 29);
        int var6 = var5 ^ 11610150;
        if ((var6 ^ var5) != 11610150) {
            int var10000 = (367725549 ^ var5) + 1265957094;
        }

        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static CallSite utf7fsuqtkn9h(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -934861997;
            var15 = Integer.rotateLeft(var15 * 709643779, 10) ^ 1473037492;
            var15 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var15;
            var15 = (var2 != null ? System.identityHashCode(var2) : 0) ^ var15;
            int var16 = var15 ^ 1463259368;
            if ((var16 ^ var15) != 1463259368) {
                int var10000 = (-1620003909 ^ var15) - -1362461373;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ id_0867 ^ var1.hashCode()) + var5 + id_0868 + var8 ^ id_0867, 26) + id_0868);
            }

            String[] var9 = jrp8c6dlsdd0(new String(var7));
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
        } catch (Throwable var17) {
            throw new BootstrapMethodError(var17);
        }
    }

    private static String[] hahtctdswrojk(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static CallSite u07k82cp(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ tmxsjtiuv59z ^ var1.hashCode()) + var5 + pj1l6pku + var8 ^ tmxsjtiuv59z, 8) + pj1l6pku
                );
            }

            String[] var9 = hahtctdswrojk(new String(var7));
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
