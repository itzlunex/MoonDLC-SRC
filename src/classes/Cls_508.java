package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public class Cls_508 extends Cls_627 {
    private static final Cls_508 id_8484 = new Cls_508();
    private static final int ueqj7jufeg = -471881626;
    private static final int mymxy763 = 1654374299;



    public static Cls_508 id_8485() {
        int var0 = 4489078;
        var0 = Integer.rotateLeft(var0 * 2089546151, 9) ^ 93682065;
        int var1 = var0 ^ -1578192408;
        if ((var1 ^ var0) != -1578192408) {
            int var10000 = (-1582641506 ^ var0) + -893983628;
        }

        return id_8484;
    }

    private static CallSite qzjozm8vwp(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateLeft(var4 ^ ueqj7jufeg ^ var1.hashCode() ^ var5 + mymxy763 ^ var8 * -10007235 ^ ueqj7jufeg, 15) ^ mymxy763
                );
            }

            String[] var9 = v25od83s20(new String(var7));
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

    private static String[] v25od83s20(String var0) {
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
