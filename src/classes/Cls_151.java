package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public final class Cls_151 extends Cls_109 {
    private static final int id_2942 = -948228830;
    private static final int id_2943 = 530932147;

    public Cls_151(Cls_528 var1, Cls_015 var2) {
        super(var1, var2::visible);
    }



    private static String[] id_2944(String var0) {
        int var1 = -1113923333;
        var1 = Integer.rotateLeft(var1 * -501274757, 13) ^ -37627159;
        int var2 = var1 ^ 1764509088;
        if ((var2 ^ var1) != 1764509088) {
            int var10000 = (-726227621 ^ var1) - 1176121676;
        }

        return var0.split("\u0007\u001e", -1);
    }

    private static CallSite id_2945(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -2037419879;
            var15 = Integer.rotateLeft(var15 * 1960536295, 13) ^ -571579827;
            var15 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var15, 14);
            var15 = Integer.rotateLeft((var2 != null ? System.identityHashCode(var2) : 0) ^ var15, 9);
            int var16 = var15 ^ -653432359;
            if ((var16 ^ var15) != -653432359) {
                int var10000 = (1602361664 ^ var15) - -443652388;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateLeft(var4 ^ id_2942 ^ var1.hashCode() ^ var5 + id_2943 ^ var8 * 164419375 ^ id_2942, 14) ^ id_2943);
            }

            String[] var9 = id_2944(new String(var7));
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
