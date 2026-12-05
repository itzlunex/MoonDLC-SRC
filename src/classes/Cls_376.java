package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public class Cls_376 extends Cls_384 {
    private final double id_4831;
    private static final int exhm5ha5 = -738706455;
    private static final int kris1ek702 = -570499049;

    public Cls_376(double var1) {
        this.id_4831 = var1;
    }



    public double id_6432() {
        int var1 = 280357884;
        var1 = Integer.rotateLeft(var1 * 98694411, 27) ^ 874097424;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 17);
        int var2 = var1 ^ -1175300695;
        if ((var2 ^ var1) != -1175300695) {
            int var10000 = (-1454916011 ^ var1) + -2086257923;
        }

        return this.id_4831;
    }

    private static CallSite gwom0u8vzxi8p6(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateLeft(var4 ^ exhm5ha5 ^ var1.hashCode() ^ var5 + kris1ek702 ^ var8 * -568548039 ^ exhm5ha5, 3) ^ kris1ek702
                );
            }

            String[] var9 = k08z8r1y25lv(new String(var7));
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

    private static String[] k08z8r1y25lv(String var0) {
        return var0.split("\u0001\u000e", -1);
    }
}
