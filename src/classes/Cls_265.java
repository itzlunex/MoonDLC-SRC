package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import net.minecraft.class_1297;

public class Cls_265 extends Cls_384 {
    private final class_1297 id_5241;
    private static final int qgqphpvsleu = -1383218828;
    private static final int j8z3om0vqaz5 = 1473364675;

    public Cls_265(class_1297 var1) {
        this.id_5241 = var1;
    }



    public class_1297 id_5242() {
        int var1 = 460386618;
        var1 = Integer.rotateLeft(var1 * -572392845, 28) ^ 810806994;
        int var2 = var1 ^ -1362026781;
        if ((var2 ^ var1) != -1362026781) {
            int var10000 = (-1247678503 ^ var1) + -1867450384;
        }

        return this.id_5241;
    }

    private static CallSite i5u7ncwe(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ qgqphpvsleu ^ var1.hashCode()) + var5 + j8z3om0vqaz5 + var8 ^ qgqphpvsleu, 17) + j8z3om0vqaz5
                );
            }

            String[] var9 = m7ooe838upw(new String(var7));
            int var10 = Integer.parseInt(var9[1]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[0], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[4], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[4], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }

    private static String[] m7ooe838upw(String var0) {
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
