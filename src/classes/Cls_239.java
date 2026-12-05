package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public class Cls_239 extends Cls_627 {
    private static final Cls_239 id_4921 = new Cls_239();
    private static final int rxl5qy0ah = -1197042099;
    private static final int chr05hrei = -1512802525;



    public static Cls_239 Cls_810() {
        int var0 = 713544639;
        var0 = Integer.rotateLeft(var0 * 32744503, 28) ^ -68554202;
        int var1 = var0 ^ -872706785;
        if ((var1 ^ var0) != -872706785) {
            int var10000 = (-511943008 ^ var0) - -1839481219;
        }

        return id_4921;
    }

    private static String[] q5wvl9o4(String var0) {
        return var0.split("\u0004\u0016", -1);
    }

    private static CallSite hl98stsmpury(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateLeft(var4 ^ rxl5qy0ah ^ var1.hashCode() ^ var5 + chr05hrei ^ var8 * 1938791211 ^ rxl5qy0ah, 22) ^ chr05hrei
                );
            }

            String[] var9 = q5wvl9o4(new String(var7));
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
}
