package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public final class Cls_308 {
    private float left;
    private float top;
    private float right;
    private float bottom;
    private static final int hgs0hd7a48 = -1390518751;
    private static final int qu1no5tf1i = -1914637339;



    public float bottom() {
        int var1 = Cls_564.id_5681(-940299078);
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 1982088743;
        if ((var2 ^ var1) != 1982088743) {
            int var10000 = (Integer.rotateLeft(-1311741283 ^ var1, 9) - -1936029634) * -1311741283;
            var10000 = (int)(8314424054221433679L ^ var1 ^ 8372335855741258516L);
        }

        return this.bottom;
    }

    public float top() {
        int var1 = Cls_564.id_5681(184784785);
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 20);
        int var2 = var1 ^ 1266545904;
        if ((var2 ^ var1) != 1266545904) {
            int var10000 = Integer.rotateLeft(1082024801 ^ var1, 11) + -743725062;
            var10000 = (int)(-9021610157840995505L ^ var1 ^ 7478371329708173384L);
        }

        return this.top;
    }

    public float left() {
        int var1 = Cls_564.id_5681(-198514520);
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 26);
        int var2 = var1 ^ -482280135;
        if ((var2 ^ var1) != -482280135) {
            int var10000 = (Integer.rotateLeft(392828305 ^ var1, 5) + -633979958) * 392828305;
            var10000 = (int)(-3037471600584365233L ^ var1 ^ -8491392948947646880L);
        }

        return this.left;
    }

    public float right() {
        int var1 = 1442760870;
        var1 = Integer.rotateLeft(var1 * 976660687, 4) ^ -1447033653;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 3);
        int var2 = var1 ^ 612074270;
        if ((var2 ^ var1) != 612074270) {
            int var10000 = (1904561080 ^ var1) + -1540319718;
        }

        return this.right;
    }

    private static String[] cqoyt53b8(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static CallSite sx6uui96q(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ hgs0hd7a48 ^ var1.hashCode()) + var5 + qu1no5tf1i + var8 ^ hgs0hd7a48, 28) + qu1no5tf1i
                );
            }

            String[] var9 = cqoyt53b8(new String(var7));
            int var10 = Integer.parseInt(var9[2]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[3], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[0], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[0], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }
}
