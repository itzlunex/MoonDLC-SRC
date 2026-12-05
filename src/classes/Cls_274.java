package us.m0vy.moondlc.m0vyguard;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public enum Cls_274 {
    id_5374,
    id_4411,
    Cls_715;

    private static final Cls_274[] id_5375 = $values();
    private static final int x24i6fvru7a = -658511548;
    private static final int ikqozvuc4oos = 828045680;

    private static Cls_274[] $values() {
        return new Cls_274[]{id_5374, id_4411, Cls_715};
    }

    private static String[] p2t9e9jc(String var0) {
        return var0.split("\u0003\u001c", -1);
    }

    private static CallSite bbauo8edh(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ x24i6fvru7a ^ var1.hashCode() ^ var5 + ikqozvuc4oos + var8 * 1994796033) + x24i6fvru7a) ^ ikqozvuc4oos
                );
            }

            String[] var9 = p2t9e9jc(new String(var7));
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
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }
}
