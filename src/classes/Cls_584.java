package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public class Cls_584 implements Cls_412 {
    private static final int d5mpffr = 368436597;
    private static final int rjwagn8svl7 = 1242210189;



    private static CallSite lcte8lf4fpj(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ d5mpffr ^ var1.hashCode() ^ var5 + rjwagn8svl7 + var8 * -2131424599) + d5mpffr) ^ rjwagn8svl7
                );
            }

            String[] var9 = gbi71qj8gy(new String(var7));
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

    public void id_9296() {
        int var1 = 1726347823;
        var1 = Integer.rotateLeft(var1 * 458769713, 19) ^ 23839864;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -289193790;
        if ((var2 ^ var1) != -289193790) {
            int var10000 = (-2010727699 ^ var1) + 1265911889;
        }
    }

    private static String[] gbi71qj8gy(String var0) {
        return var0.split("\u0006\u0011", -1);
    }
}
