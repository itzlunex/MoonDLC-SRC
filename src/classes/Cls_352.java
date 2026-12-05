package us.m0vy.moondlc.m0vyguard;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public enum Cls_352 {
    id_6230,
    id_6231,
    id_6232,
    id_5098,
    id_6233,
    id_6234,
    id_6235,
    id_3974,
    id_6236;

    private static final Cls_352[] id_6237 = $values();
    private static final int m3n16gt0 = 2039493034;
    private static final int su16bqxlg4s = -1308297992;

    private static Cls_352[] $values() {
        return new Cls_352[]{id_6230, id_6231, id_6232, id_5098, id_6233, id_6234, id_6235, id_3974, id_6236};
    }

    private static CallSite jrxovwegnz48su(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateLeft(var4 ^ m3n16gt0 ^ var1.hashCode() ^ var5 + su16bqxlg4s ^ var8 * 1491149823 ^ m3n16gt0, 26) ^ su16bqxlg4s
                );
            }

            String[] var9 = mcbfz2fj8m1f(new String(var7));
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

    private static String[] mcbfz2fj8m1f(String var0) {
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
