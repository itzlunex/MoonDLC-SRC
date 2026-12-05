package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import net.minecraft.class_639;
import net.minecraft.class_642;
import net.minecraft.class_9112;

public class Cls_063 extends Cls_395 {
    private final class_639 id_1308;
    private final class_642 id_1309;
    private final class_9112 id_1310;
    private static final int fmxbbljwrf = -961717144;
    private static final int rgagdl3 = -1080275962;

    public Cls_063(class_639 var1, class_642 var2, class_9112 var3) {
        this.id_1308 = var1;
        this.id_1309 = var2;
        this.id_1310 = var3;
    }



    public class_642 id_1311() {
        int var1 = -980559454;
        var1 = Integer.rotateLeft(var1 * -8882013, 11) ^ -1160080437;
        int var2 = var1 ^ -1236406700;
        if ((var2 ^ var1) != -1236406700) {
            int var10000 = (1941977078 ^ var1) + 1435185843;
        }

        return this.id_1309;
    }

    public class_9112 id_1312() {
        int var1 = id_1313.id_1314(-257800495);
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 29);
        int var2 = var1 ^ 1470807718;
        if ((var2 ^ var1) != 1470807718) {
            int var10000 = (Integer.rotateRight(-1492584329 ^ var1, 7) - 1047770532) * -1492584329;
        }

        return this.id_1310;
    }

    public class_639 id_1315() {
        int var1 = 562440891;
        var1 = Integer.rotateLeft(var1 * 830424101, 14) ^ -160562070;
        int var2 = var1 ^ 1276230097;
        if ((var2 ^ var1) != 1276230097) {
            int var10000 = (1838650218 ^ var1) - 1589670271;
        }

        return this.id_1308;
    }

    private static CallSite umpbc90m(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ fmxbbljwrf ^ var1.hashCode()) + var5 + rgagdl3 + var8 ^ fmxbbljwrf, 8) + rgagdl3);
            }

            String[] var9 = buitqwlayj(new String(var7));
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

    private static String[] buitqwlayj(String var0) {
        return var0.split("\u0006\u0018", -1);
    }
}
