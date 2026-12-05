package us.m0vy.moondlc.m0vyguard;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public enum Cls_670 {
    Cls_576,
    id_1792,
    id_3617,
    id_3611;

    private static final Cls_670[] id_4150 = $values();
    private static final int tc7bol4ilhh = 1935862516;
    private static final int ptubldyh2 = -306142426;

    private static Cls_670[] $values() {
        int var0 = -1583918166;
        var0 = Integer.rotateLeft(var0 * -2122980085, 20) ^ 894540799;
        int var1 = var0 ^ -480122153;
        if ((var1 ^ var0) != -480122153) {
            int var10000 = (1123465597 ^ var0) - -115007143;
        }

        return new Cls_670[]{Cls_576, id_1792, id_3617, id_3611};
    }

    private static CallSite ts6a5u59v6si(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ tc7bol4ilhh ^ var1.hashCode()) + var5 + ptubldyh2 + var8 ^ tc7bol4ilhh, 12) + ptubldyh2
                );
            }

            String[] var9 = p2j12lw2ytiddq(new String(var7));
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

    private static Enum xqdeijhrdhwe(Class var0, String var1) {
        int var2 = id_7615.id_0981(-1882894688);
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ 186154464;
        if ((var3 ^ var2) != 186154464) {
            int var10000 = Integer.rotateLeft(-2065878208 ^ var2, 3) + 455529467;
        }

        return Enum.valueOf(var0, var1);
    }

    private static String[] p2j12lw2ytiddq(String var0) {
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
