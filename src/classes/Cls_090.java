package us.m0vy.moondlc.m0vyguard;

import java.awt.Color;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.class_2338;
import net.minecraft.class_4587;

public final class Cls_090 {
    private static Map id_1910 = new java.util.concurrent.ConcurrentHashMap<>();
    private static final int wpqta9b7lg = 1597607440;
    private static final int u2uw2gg = -1836384498;



    private static CallSite pe1yiv8lsfr(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ wpqta9b7lg ^ var1.hashCode() ^ var5 + u2uw2gg + var8 * -1439786625) + wpqta9b7lg) ^ u2uw2gg
                );
            }

            String[] var9 = ai5frf32(new String(var7));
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

    private static void id_1911(class_4587 var0, Cls_780 var1, Long var2) {
        if (System.currentTimeMillis() - var2 > var1.id_1912) {
            id_1910.remove(var1);
        } else {
            var1.renderWithTime(System.currentTimeMillis() - var2, var0);
        }
    }

    public static boolean id_1913(class_2338 var0) {
        return id_1910.keySet().stream().anyMatch(x -> id_1914(var0, (Cls_780)x));
    }

    private static String[] ai5frf32(String var0) {
        return var0.split("\u0001\u001d", -1);
    }

    private static boolean id_1914(class_2338 var0, Cls_780 var1) {
        return var1.pos().equals(var0);
    }

    public static void Cls_322(class_2338 var0, Color var1, int var2, Color var3, Cls_352 var4, Cls_489 var5, long var6) {
        if (var5 != Cls_489.id_0106) {
            id_1910.put(new Cls_780(var0, var1, var2, var3, var4, var5, var6), System.currentTimeMillis());
        }
    }

    public static void Cls_191(class_4587 var0) {
        id_1910.forEach((k, v) -> id_1911(var0, (Cls_780)k, (Long)v));
    }
}
