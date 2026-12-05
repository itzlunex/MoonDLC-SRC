package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public class Cls_789 {
    private final Object id_1774;
    private final Object id_11263;
    private static final int lee1b9tkt5 = 1474898219;
    private static final int w0u996g4 = 885442306;

    public Cls_789(Object var1, Object var2) {
        this.id_1774 = var1;
        this.id_11263 = var2;
    }



    public Object id_2872() {
        int var1 = -1068716416;
        var1 = Integer.rotateLeft(var1 * -1994024437, 8) ^ -748668944;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -1494055427;
        if ((var2 ^ var1) != -1494055427) {
            int var10000 = (1723739005 ^ var1) + -2133074407;
        }

        return this.id_1774;
    }

    public Object id_0180() {
        int var1 = -867821978;
        var1 = Integer.rotateLeft(var1 * -622786719, 6) ^ 480364442;
        int var2 = var1 ^ -728391487;
        if ((var2 ^ var1) != -728391487) {
            int var10000 = (416528039 ^ var1) - 606944378;
        }

        return this.id_11263;
    }

    private static String[] cmup7i9sjmr83v(String var0) {
        return var0.split("\u0007\u000e", -1);
    }

    private static CallSite i6furaewo6l5e(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ lee1b9tkt5 ^ var1.hashCode()) + var5 + w0u996g4 + var8 ^ lee1b9tkt5, 9) + w0u996g4);
            }

            String[] var9 = cmup7i9sjmr83v(new String(var7));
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
