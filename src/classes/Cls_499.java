package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public class Cls_499 extends Cls_627 {
    private static Cls_499 id_1785 = new Cls_499();
    private static final int izzil526 = 816418246;
    private static final int idpuf15b = 449113595;



    public static Cls_499 id_8398() {
        int var0 = 124017655;
        var0 = Integer.rotateLeft(var0 * -328764977, 20) ^ 1004932830;
        int var1 = var0 ^ 1651033656;
        if ((var1 ^ var0) != 1651033656) {
            int var10000 = (1695325647 ^ var0) - 982026594;
        }

        return id_1785;
    }

    private static CallSite qhxi9jj23fnmy(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ izzil526 ^ var1.hashCode()) + var5 + idpuf15b + var8 ^ izzil526, 24) + idpuf15b);
            }

            String[] var9 = hw8w1wkirsbvir(new String(var7));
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

    private static String[] hw8w1wkirsbvir(String var0) {
        return var0.split("\u0005\u0012", -1);
    }
}
