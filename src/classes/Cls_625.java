package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public class Cls_625 extends Cls_627 {
    private static Cls_625 Cls_334 = new Cls_625();
    private static final int gzmedkbhnvvef = -235760166;
    private static final int mb5ucvh1pi0p = 97562305;



    public static Cls_625 id_9592() {
        int var0 = 496961296;
        var0 = Integer.rotateLeft(var0 * 1389313939, 15) ^ -846994717;
        int var1 = var0 ^ 1010193739;
        if ((var1 ^ var0) != 1010193739) {
            int var10000 = (564744795 ^ var0) - -2070294013;
        }

        return Cls_334;
    }

    private static CallSite mkyc1yj9(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8]
                        ^ Integer.reverse((var4 ^ gzmedkbhnvvef ^ var1.hashCode() ^ var5 + mb5ucvh1pi0p + var8 * -696094915) + gzmedkbhnvvef)
                        ^ mb5ucvh1pi0p
                );
            }

            String[] var9 = zgd3tg4rg(new String(var7));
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

    private static String[] zgd3tg4rg(String var0) {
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
