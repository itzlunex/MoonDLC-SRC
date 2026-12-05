package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import net.minecraft.class_1297;
import net.minecraft.class_243;

public class Cls_327 extends Cls_210 {
    private static final int id_1679 = 360372956;
    private static final int id_0715 = -1519443540;
    private static final int s6jws8qz8x7bx = 1238172779;
    private static final int vdgbjd5n4cc1 = -1170497276;

    public Cls_327() {
        super("Basic");
    }

    @Override
    public Cls_356 id_4398(Cls_356 var1, Cls_356 var2, class_243 var3, class_1297 var4) {
        int var5 = 621004135;
        var5 = Integer.rotateLeft(var5 * -1755212913, 28) ^ -509850957;
        var5 = Integer.rotateRight(System.identityHashCode(this) ^ var5, 21);
        var5 = (var2 != null ? System.identityHashCode(var2) : 0) ^ var5;
        int var6 = var5 ^ 1130845879;
        if ((var6 ^ var5) != 1130845879) {
            int var10000 = (1717867472 ^ var5) - -1745762953;
        }

        return var2;
    }

    private static String id_5879(String var0, int var1, int var2, int var3) {
        try {
            int var6 = 461126420;
            var6 = Integer.rotateLeft(var6 * 22491489, 20) ^ 1932825241;
            var6 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var6, 5);
            var6 = var2 ^ var6;
            int var7 = var6 ^ -705976102;
            if ((var7 ^ var6) != -705976102) {
                int var10000 = (-828927026 ^ var6) + 1583057194;
            }

            if ((710 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var8) {
            throw null;
        }

        if (Cls_834.id_0025()) {
            throw null;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ 10143673 ^ var2 - var5) + id_0715, 11) ^ id_1679 + var5 * 1357597491);
        }

        return new String(var4);
    }

    private static String[] b8aokor3g(String var0) {
        return var0.split("\u0003\u0012", -1);
    }

    private static CallSite we52fmy45r237(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ s6jws8qz8x7bx ^ var1.hashCode()) + var5 + vdgbjd5n4cc1 + var8 ^ s6jws8qz8x7bx, 21) + vdgbjd5n4cc1
                );
            }

            String[] var9 = b8aokor3g(new String(var7));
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


}
