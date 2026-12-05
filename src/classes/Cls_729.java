package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import net.minecraft.class_2596;

public class Cls_729 extends Cls_384 {
    private class_2596 id_6009;
    private static final int d1u6gwkjry = -736046175;
    private static final int qdbzcnex2hfkz = 316613395;

    public Cls_729(class_2596 var1) {
        this.id_6009 = var1;
    }



    public class_2596 id_2280() {
        int var1 = Cls_811.id_10688(1243042770);
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -260240443;
        if ((var2 ^ var1) != -260240443) {
            int var10000 = (Integer.rotateRight(-1167435753 ^ var1, 10) - -1757525500) * -1167435753;
        }

        return this.id_6009;
    }

    private static CallSite b2ymbvi0ap(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8]
                        ^ Integer.rotateLeft(var4 ^ d1u6gwkjry ^ var1.hashCode() ^ var5 + qdbzcnex2hfkz ^ var8 * 1172271411 ^ d1u6gwkjry, 3)
                        ^ qdbzcnex2hfkz
                );
            }

            String[] var9 = ip1bct84l1bo(new String(var7));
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

    public void id_10689(class_2596 var1) {
        int var2 = -1628367800;
        var2 = Integer.rotateLeft(var2 * 506577753, 6) ^ -68109114;
        var2 = Integer.rotateLeft(System.identityHashCode(this) ^ var2, 11);
        var2 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 29);
        int var3 = var2 ^ 1593905046;
        if ((var3 ^ var2) != 1593905046) {
            int var10000 = (-1041228834 ^ var2) - -1362251506;
        }

        this.id_6009 = var1;
    }

    private static String[] ip1bct84l1bo(String var0) {
        return var0.split("\u0001\u0014", -1);
    }
}
