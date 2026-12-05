package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import net.minecraft.class_1113;

public class Cls_011 extends Cls_395 {
    public class_1113 id_0427;
    private static final int mnj5dsdk53 = -1437461514;
    private static final int hm54msoh5 = -149904714;

    public Cls_011(class_1113 var1) {
        this.id_0427 = var1;
    }



    public class_1113 id_0428() {
        int var1 = id_0429.id_0430(69724716);
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 1717706012;
        if ((var2 ^ var1) != 1717706012) {
            int var10000 = (Integer.rotateLeft(1648752432 ^ var1, 15) + -355037685) * 1648752433;
        }

        return this.id_0427;
    }

    private static CallSite peg5o98g03w(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ mnj5dsdk53 ^ var1.hashCode() ^ var5 + hm54msoh5 + var8 * 683089891) + mnj5dsdk53) ^ hm54msoh5
                );
            }

            String[] var9 = myyx4ass(new String(var7));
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

    private static String[] myyx4ass(String var0) {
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
