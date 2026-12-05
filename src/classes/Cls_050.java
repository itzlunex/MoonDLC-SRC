package us.m0vy.moondlc.m0vyguard;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public enum Cls_050 {
    id_0454,
    id_1074,
    id_1075,
    id_1076,
    id_1077,
    Cls_143;

    private static final Cls_050[] Cls_609 = $values();
    private static final int pm91e4lgo = -1747868770;
    private static final int uwfz56cke6 = 951245561;

    private static Cls_050[] $values() {
        return new Cls_050[]{id_0454, id_1074, id_1075, id_1076, id_1077, Cls_143};
    }

    private static CallSite suwe533ggnxxk(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ pm91e4lgo ^ var1.hashCode() ^ var5 + uwfz56cke6 + var8 * -1312747069) + pm91e4lgo) ^ uwfz56cke6
                );
            }

            String[] var9 = ieepuq1i3(new String(var7));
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

    private static String[] ieepuq1i3(String var0) {
        return var0.split("\u0003\u001d", -1);
    }
}
