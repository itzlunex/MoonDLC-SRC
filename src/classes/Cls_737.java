package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public class Cls_737 extends Cls_627 {
    private static Cls_737 id_6808 = new Cls_737();
    private static final int i5abtd82l = 1666213253;
    private static final int zxumoaux7r8g = 710696168;



    public static Cls_737 id_10732() {
        int var0 = -121350859;
        var0 = Integer.rotateLeft(var0 * -1156449081, 15) ^ 1978615877;
        int var1 = var0 ^ 1256152633;
        if ((var1 ^ var0) != 1256152633) {
            int var10000 = (-1306850548 ^ var0) - 544134953;
        }

        return id_6808;
    }

    private static CallSite r8nwbdxrhb(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ i5abtd82l ^ var1.hashCode()) + var5 + zxumoaux7r8g + var8 ^ i5abtd82l, 16) + zxumoaux7r8g
                );
            }

            String[] var9 = wcs5prjz8s(new String(var7));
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

    private static String[] wcs5prjz8s(String var0) {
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
