package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public final class Cls_377 {
    private final Runnable id_6465;
    private static final int id_6466 = -2033899011;
    private static final int id_6467 = 715674882;
    private static final int unxqtxy2902p = -977252333;
    private static final int kcid749426ow = -12636539;

    public Cls_377(Runnable action) {
        this.id_6465 = action;
    }



    @Override
    public final boolean equals(Object var1) {
        int var2 = -896363951;
        var2 = Integer.rotateLeft(var2 * -704563785, 14) ^ 455633480;
        var2 = Integer.rotateLeft(System.identityHashCode(this) ^ var2, 21);
        var2 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 22);
        int var3 = var2 ^ -2001606441;
        if ((var3 ^ var2) != -2001606441) {
            int var10000 = (1109621382 ^ var2) + -154908520;
        }

        if (this == var1) return true;
        if (!(var1 instanceof Cls_377 that)) return false;
        return java.util.Objects.equals(this.id_6465, that.id_6465);
    }

    @Override
    public final String toString() {
        int var1 = id_3923.id_6468(1442198252);
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 588284213;
        if ((var2 ^ var1) != 588284213) {
            int var10000 = (Integer.rotateLeft(1994830809 ^ var1, 17) + 1783457410) * 1994830809;
            var10000 = (int)(-5452700383080813745L ^ var1 ^ -4127404910025587335L);
        }

        return "Cls_377[" + "id_6465=" + this.id_6465 + "]";
    }

    @Override
    public final int hashCode() {
        int var1 = -1396614077;
        var1 = Integer.rotateLeft(var1 * -1242054557, 4) ^ -649230695;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 5);
        int var2 = var1 ^ 910507391;
        if ((var2 ^ var1) != 910507391) {
            int var10000 = (-1702600388 ^ var1) + 1109472859;
        }

        return java.util.Objects.hash(this.id_6465);
    }

    public Runnable action() {
        int var1 = 304918084;
        var1 = Integer.rotateLeft(var1 * -424498181, 9) ^ -218584131;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -1918263695;
        if ((var2 ^ var1) != -1918263695) {
            int var10000 = (-1618661323 ^ var1) - 463251682;
        }

        return this.id_6465;
    }

    public void unsubscribe() {
        int var1 = id_3923.id_6468(1521290327);
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 598947773;
        if ((var2 ^ var1) != 598947773) {
            int var10000 = Integer.rotateRight(2032024554 ^ var1, 18) + -1358503791;
        }

        this.id_6465.run();
    }

    private static CallSite ptrgn2x6snsa(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8]
                        ^ Integer.reverse((var4 ^ unxqtxy2902p ^ var1.hashCode() ^ var5 + kcid749426ow + var8 * -242308707) + unxqtxy2902p)
                        ^ kcid749426ow
                );
            }

            String[] var9 = d8crnlwe0o6p(new String(var7));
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

    private static String[] xl8344ciwckyvi(String var0) {
        int var1 = id_3923.id_6468(1411310850);
        int var2 = var1 ^ 1579086876;
        if ((var2 ^ var1) != 1579086876) {
            int var10000 = (Integer.rotateRight(167776542 ^ var1, 4) - 979349981) * 167776543;
        }

        return var0.split("\u0002\u0019", -1);
    }

    private static String[] d8crnlwe0o6p(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static CallSite nno8v5e0y(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 73354547;
            var15 = Integer.rotateLeft(var15 * -1406612559, 10) ^ 1458010045;
            var15 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var15, 12);
            var15 = Integer.rotateLeft((var3 != null ? System.identityHashCode(var3) : 0) ^ var15, 13);
            int var16 = var15 ^ 229701376;
            if ((var16 ^ var15) != 229701376) {
                int var10000 = (166705715 ^ var15) + -2115195012;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.reverse((var4 ^ id_6466 ^ var1.hashCode() ^ var5 + id_6467 + var8 * 1371036869) + id_6466) ^ id_6467);
            }

            String[] var9 = xl8344ciwckyvi(new String(var7));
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
        } catch (Throwable var17) {
            throw new BootstrapMethodError(var17);
        }
    }
}
