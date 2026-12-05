package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import net.minecraft.class_1282;
import net.minecraft.class_1309;

public class Cls_428 {
    private final class_1309 id_7280;
    private final class_1282 id_7281;
    private static final int v1kgxkxypvi = 80443339;
    private static final int g6zbyip = -822179859;

    public Cls_428(class_1309 var1, class_1282 var2) {
        this.id_7280 = var1;
        this.id_7281 = var2;
    }



    public class_1282 id_1745() {
        int var1 = id_7282.id_7283(-1177436141);
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 29);
        int var2 = var1 ^ 1121482086;
        if ((var2 ^ var1) != 1121482086) {
            int var10000 = (Integer.rotateLeft(-83249803 ^ var1, 18) - 1787467878) * -83249803;
            var10000 = (int)(4159948677526645583L ^ var1 ^ -3755857940767449433L);
        }

        return this.id_7281;
    }

    private static String[] xkd12ucf(String var0) {
        return var0.split("\u0004\u001e", -1);
    }

    private static CallSite xuzdlnt9sd(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateLeft(var4 ^ v1kgxkxypvi ^ var1.hashCode() ^ var5 + g6zbyip ^ var8 * 1379107329 ^ v1kgxkxypvi, 23) ^ g6zbyip
                );
            }

            String[] var9 = xkd12ucf(new String(var7));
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

    public class_1309 id_7284() {
        int var1 = id_7282.id_7283(-1051326134);
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 11);
        int var2 = var1 ^ 2129401585;
        if ((var2 ^ var1) != 2129401585) {
            int var10000 = (Integer.rotateRight(-1078321221 ^ var1, 10) + 1005024992) * -1078321221;
        }

        return this.id_7280;
    }
}
