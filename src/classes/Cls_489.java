package us.m0vy.moondlc.m0vyguard;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public enum Cls_489 {
    id_8334,
    id_8335,
    id_8177,
    id_0106;

    private static final Cls_489[] id_3280 = $values();
    private static final int la8pynjxzx3ik = 367057582;
    private static final int yd63awg9uo1it = 2041886829;

    private static Cls_489[] $values() {
        return new Cls_489[]{id_8334, id_8335, id_8177, id_0106};
    }

    private static String[] sapmhj9otroeq(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static CallSite me1qhnvi(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8]
                        ^ Integer.rotateRight((var4 ^ la8pynjxzx3ik ^ var1.hashCode()) + var5 + yd63awg9uo1it + var8 ^ la8pynjxzx3ik, 21) + yd63awg9uo1it
                );
            }

            String[] var9 = sapmhj9otroeq(new String(var7));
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
