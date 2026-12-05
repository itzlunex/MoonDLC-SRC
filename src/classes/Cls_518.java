package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public class Cls_518 extends Cls_627 {
    private static Cls_518 id_6340 = new Cls_518();
    private static final int m9uorxw62om = 255311218;
    private static final int apfqx29w = 1305774828;



    private static CallSite t2nzogx9(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateLeft(var4 ^ m9uorxw62om ^ var1.hashCode() ^ var5 + apfqx29w ^ var8 * -1249944587 ^ m9uorxw62om, 17) ^ apfqx29w
                );
            }

            String[] var9 = mxz4lavi(new String(var7));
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

    private static String[] mxz4lavi(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    public static Cls_518 id_8521() {
        int var0 = Cls_333.id_2509(-2027980722);
        int var1 = var0 ^ 958072682;
        if ((var1 ^ var0) != 958072682) {
            int var10000 = Integer.rotateLeft(-1107001564 ^ var0, 10) - 115934359;
        }

        return id_6340;
    }
}
