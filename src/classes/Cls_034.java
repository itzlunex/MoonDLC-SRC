package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public final class Cls_034 implements Cls_714 {
    private final Object id_0925;
    private static final int c9om3y8n = -539470709;
    private static final int qym3i859r = 980102950;

    public Cls_034(Object value) {
        this.id_0925 = value;
    }



    public Object value() {
        int var1 = 2107169240;
        var1 = Integer.rotateLeft(var1 * -823303257, 23) ^ 2009558237;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 139263334;
        if ((var2 ^ var1) != 139263334) {
            int var10000 = (1976837310 ^ var1) + -273759602;
        }

        return this.id_0925;
    }

    @Override
    public final boolean equals(Object var1) {
        int var2 = id_0926.id_0927(-1216895911);
        var2 = Integer.rotateRight(System.identityHashCode(this) ^ var2, 23);
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ -2137059276;
        if ((var3 ^ var2) != -2137059276) {
            int var10000 = Integer.rotateLeft(937997421 ^ var2, 9) - -913606546;
            var10000 = (int)(-767271854945277105L ^ var2 ^ -3904476728470780059L);
        }

        if (this == var1) return true;
        if (!(var1 instanceof Cls_034 that)) return false;
        return java.util.Objects.equals(this.id_0925, that.id_0925);
    }

    @Override
    public final String toString() {
        int var1 = -939451702;
        var1 = Integer.rotateLeft(var1 * 1756289651, 8) ^ -1655206137;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 4);
        int var2 = var1 ^ 419950375;
        if ((var2 ^ var1) != 419950375) {
            int var10000 = (-788072979 ^ var1) + 104301217;
        }

        return "Cls_034[" + "id_0925=" + this.id_0925 + "]";
    }

    @Override
    public final int hashCode() {
        int var1 = -1181316414;
        var1 = Integer.rotateLeft(var1 * -169287629, 20) ^ 929999256;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 10);
        int var2 = var1 ^ 621968788;
        if ((var2 ^ var1) != 621968788) {
            int var10000 = (-1669007530 ^ var1) + -97691635;
        }

        return java.util.Objects.hash(this.id_0925);
    }

    private static CallSite w75ml3m2fq(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ c9om3y8n ^ var1.hashCode()) + var5 + qym3i859r + var8 ^ c9om3y8n, 7) + qym3i859r);
            }

            String[] var9 = spydxa1mhuc(new String(var7));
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

    private static String[] spydxa1mhuc(String var0) {
        return var0.split("\u0002\u0018", -1);
    }
}
