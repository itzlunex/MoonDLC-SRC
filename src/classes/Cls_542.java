package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import net.minecraft.class_1657;
import net.minecraft.class_1799;

public class Cls_542 extends Cls_395 {
    private final class_1657 id_8774;
    private final class_1799 id_8775;
    private static final int jm4sdbke9s = -1606912884;
    private static final int vo7buya7rv217 = 735609433;

    public Cls_542(class_1657 var1, class_1799 var2) {
        this.id_8774 = var1;
        this.id_8775 = var2;
    }



    public class_1657 id_3435() {
        int var1 = id_8398.id_8776(1296575722);
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 15);
        int var2 = var1 ^ 1100303743;
        if ((var2 ^ var1) != 1100303743) {
            int var10000 = (Integer.rotateLeft(215835029 ^ var1, 4) - -1825804218) * 215835029;
            var10000 = (int)(-3571407658351793329L ^ var1 ^ 7070795563431112974L);
        }

        return this.id_8774;
    }

    public class_1799 id_7155() {
        int var1 = id_8398.id_8776(394568824);
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 29);
        int var2 = var1 ^ 889056380;
        if ((var2 ^ var1) != 889056380) {
            int var10000 = Integer.rotateLeft(595150852 ^ var1, 7) - 1343051703;
        }

        return this.id_8775;
    }

    private static String[] y9tmklh3h92td(String var0) {
        return var0.split("\u0003\u001e", -1);
    }

    private static CallSite ynvoxyv6k4g0(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ jm4sdbke9s ^ var1.hashCode()) + var5 + vo7buya7rv217 + var8 ^ jm4sdbke9s, 23) + vo7buya7rv217
                );
            }

            String[] var9 = y9tmklh3h92td(new String(var7));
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
