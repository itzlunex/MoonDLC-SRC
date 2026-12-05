package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import net.minecraft.class_2960;

public final class Cls_222 {
    private static final int zj51zj8p583 = -956993604;
    private static final int earacm2ym = -1053539652;



    public class_2960 id_4538() {
        int var1 = -657674544;
        var1 = Integer.rotateLeft(var1 * 127134567, 22) ^ -1967538537;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -1114093197;
        if ((var2 ^ var1) != -1114093197) {
            int var10000 = (1700063139 ^ var1) + 998805567;
        }

        return null;
    }

    private static CallSite tq4ip9mc5(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ zj51zj8p583 ^ var1.hashCode() ^ var5 + earacm2ym + var8 * 2138375333) + zj51zj8p583) ^ earacm2ym
                );
            }

            String[] var9 = r9k90mqz(new String(var7));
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

    private static String[] r9k90mqz(String var0) {
        return var0.split("\u0003\u001f", -1);
    }
}
