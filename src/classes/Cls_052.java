package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import net.minecraft.class_1309;
import us.movy.moondlc.Moondlc;

public class Cls_052 implements Cls_412 {
    private static final int ixql6per10i = 1971956379;
    private static final int z8hyosrv4c = 229165742;



    private static String[] s2857umpfxoi(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static CallSite uxmnahcawuwe(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8]
                        ^ Integer.rotateLeft(var4 ^ ixql6per10i ^ var1.hashCode() ^ var5 + z8hyosrv4c ^ var8 * 1121024759 ^ ixql6per10i, 22)
                        ^ z8hyosrv4c
                );
            }

            String[] var9 = s2857umpfxoi(new String(var7));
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

    private static Cls_504 id_1117(Moondlc var0) {
        int var1 = -1396866171;
        var1 = Integer.rotateLeft(var1 * 1145077055, 22) ^ -18331934;
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 11);
        int var2 = var1 ^ -1017432182;
        if ((var2 ^ var1) != -1017432182) {
            int var10000 = (1877390351 ^ var1) + 670023492;
        }

        return var0.getTargetManager();
    }

    public static class_1309 id_1118() {
        int var0 = -1112617596;
        var0 = Integer.rotateLeft(var0 * 526764655, 5) ^ 1304327033;
        int var1 = var0 ^ -1076612788;
        if ((var1 ^ var0) != -1076612788) {
            int var10000 = (41614536 ^ var0) + -791194028;
        }

        return id_1119(id_1117(Moondlc.getInstance()));
    }

    private static class_1309 id_1119(Cls_504 var0) {
        int var1 = 1052812217;
        var1 = Integer.rotateLeft(var1 * 708157429, 3) ^ -1981766508;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -1719772657;
        if ((var2 ^ var1) != -1719772657) {
            int var10000 = (-1480656458 ^ var1) + 845454028;
        }

        return var0.Cls_115();
    }
}
