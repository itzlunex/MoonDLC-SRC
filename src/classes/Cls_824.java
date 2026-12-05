package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import net.minecraft.class_1309;
import net.minecraft.class_243;

public final class Cls_824 {
    public final class_1309 JumpEffectModule;
    public final String id_9106;
    public final float id_9105;
    public final class_243 id_9103;
    public final long id_9102;
    public final long id_0075;
    private static final int id_9037 = 1494186605;
    private static final int id_8317 = -900921849;

    public Cls_824(class_1309 var1, String var2, float var3, class_243 var4, long var5, long var7) {
        this.JumpEffectModule = var1;
        this.id_9106 = var2;
        this.id_9105 = var3;
        this.id_9103 = var4;
        this.id_9102 = var5;
        this.id_0075 = Math.max(1L, var7);
    }



    private static String[] id_2943(String var0) {
        int var1 = 1116049931;
        var1 = Integer.rotateLeft(var1 * -1994775359, 15) ^ -2020209959;
        int var2 = var1 ^ -720341979;
        if ((var2 ^ var1) != -720341979) {
            int var10000 = (-1751783890 ^ var1) + -498369814;
        }

        return var0.split("\u0002\u0011", -1);
    }

    private static CallSite id_10289(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 1429567044;
            var15 = Integer.rotateLeft(var15 * -1823630211, 27) ^ -343670009;
            var15 = Integer.rotateLeft((var3 != null ? System.identityHashCode(var3) : 0) ^ var15, 19);
            var15 = var4 ^ var15;
            int var16 = var15 ^ -1436104377;
            if ((var16 ^ var15) != -1436104377) {
                int var10000 = (-11288829 ^ var15) + -222748821;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.reverse((var4 ^ id_9037 ^ var1.hashCode() ^ var5 + id_8317 + var8 * -2039595473) + id_9037) ^ id_8317);
            }

            String[] var9 = id_2943(new String(var7));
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
        } catch (Throwable var17) {
            throw new BootstrapMethodError(var17);
        }
    }
}
