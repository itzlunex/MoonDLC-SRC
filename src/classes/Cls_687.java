package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public class Cls_687 extends Cls_627 {
    private static Cls_687 id_10285 = new Cls_687();
    private static final int oyrvwui = -247840754;
    private static final int fb86kwx = 1908344988;



    public static Cls_687 id_8087() {
        int var0 = 785670858;
        var0 = Integer.rotateLeft(var0 * 1599457183, 14) ^ 414730870;
        int var1 = var0 ^ -823034532;
        if ((var1 ^ var0) != -823034532) {
            int var10000 = (-534437994 ^ var0) + 1775807247;
        }

        return id_10285;
    }

    private static CallSite pzctvmhdp(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ oyrvwui ^ var1.hashCode()) + var5 + fb86kwx + var8 ^ oyrvwui, 17) + fb86kwx);
            }

            String[] var9 = c9ppld9vvowx8a(new String(var7));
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

    private static String[] c9ppld9vvowx8a(String var0) {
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
