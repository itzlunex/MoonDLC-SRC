package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import net.minecraft.class_2596;

public class Cls_261 extends Cls_384 {
    private final class_2596 Cls_291;
    private static final int t0e0v0s = 500301392;
    private static final int zhxb3f7fx0x = -251537020;

    public Cls_261(class_2596 var1) {
        this.Cls_291 = var1;
    }



    public class_2596 id_1704() {
        int var1 = -1683751273;
        var1 = Integer.rotateLeft(var1 * 1888107969, 21) ^ -1885823823;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -1313303446;
        if ((var2 ^ var1) != -1313303446) {
            int var10000 = (706439933 ^ var1) - -1782744220;
        }

        return this.Cls_291;
    }

    private static String[] cl38cj1ili(String var0) {
        return var0.split("\u0005\u001f", -1);
    }

    private static CallSite pyzzqhhyo3u(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ t0e0v0s ^ var1.hashCode() ^ var5 + zhxb3f7fx0x + var8 * -641881245) + t0e0v0s) ^ zhxb3f7fx0x
                );
            }

            String[] var9 = cl38cj1ili(new String(var7));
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
}
