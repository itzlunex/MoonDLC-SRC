package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import net.minecraft.class_1282;
import net.minecraft.class_1309;

public class Cls_235 extends Cls_395 {
    private final class_1309 id_4728;
    private final class_1282 id_4793;
    private static final int yiytgcagwlzo = 1331727320;
    private static final int xicokkl2d = 1168823976;

    public Cls_235(class_1309 var1, class_1282 var2) {
        this.id_4728 = var1;
        this.id_4793 = var2;
    }



    private static String[] ab2p8xmyz49g5(String var0) {
        return var0.split("\b\u000e", -1);
    }

    private static CallSite lymk5j4sun2i(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ yiytgcagwlzo ^ var1.hashCode() ^ var5 + xicokkl2d + var8 * -292160115) + yiytgcagwlzo) ^ xicokkl2d
                );
            }

            String[] var9 = ab2p8xmyz49g5(new String(var7));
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

    public class_1282 id_4148() {
        int var1 = -1664052965;
        var1 = Integer.rotateLeft(var1 * -469395341, 7) ^ -829672397;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 1144064749;
        if ((var2 ^ var1) != 1144064749) {
            int var10000 = (-656303114 ^ var1) - -1269606519;
        }

        return this.id_4793;
    }

    public class_1309 id_4794() {
        int var1 = id_4795.id_4796(-824257839);
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 10);
        int var2 = var1 ^ 292167814;
        if ((var2 ^ var1) != 292167814) {
            int var10000 = (Integer.rotateRight(-541789609 ^ var1, 14) - 457635780) * -541789609;
        }

        return this.id_4728.method_6124();
    }

    public class_1309 id_4797() {
        int var1 = -90085595;
        var1 = Integer.rotateLeft(var1 * -682692151, 8) ^ 265231312;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 203120115;
        if ((var2 ^ var1) != 203120115) {
            int var10000 = (-155567402 ^ var1) + 295325908;
        }

        return this.id_4728;
    }
}
