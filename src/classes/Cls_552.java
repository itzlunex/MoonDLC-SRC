package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public final class Cls_552 {
    public final Cls_349 id_4617;
    public final Cls_349 id_4618;
    private static final int rmr0v1h = -1709464601;
    private static final int czb02lkw = 1772966309;

    public Cls_552(Cls_349 primary, Cls_349 secondary) {
        this.id_4617 = primary;
        this.id_4618 = secondary;
    }



    @Override
    public final boolean equals(Object var1) {
        int var2 = id_6164.id_4099(970253142);
        var2 = Integer.rotateLeft(System.identityHashCode(this) ^ var2, 20);
        int var3 = var2 ^ -985164186;
        if ((var3 ^ var2) != -985164186) {
            int var10000 = (Integer.rotateLeft(-57445072 ^ var2, 18) + -1707552757) * -57445071;
        }

        if (this == var1) return true;
        if (!(var1 instanceof Cls_552 that)) return false;
        return java.util.Objects.equals(this.id_4617, that.id_4617) && java.util.Objects.equals(this.id_4618, that.id_4618);
    }

    @Override
    public final String toString() {
        int var1 = id_6164.id_4099(1468693683);
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 1546905922;
        if ((var2 ^ var1) != 1546905922) {
            int var10000 = (Integer.rotateLeft(196711921 ^ var1, 4) + 1876346730) * 196711921;
            var10000 = (int)(-3960005699314586801L ^ var1 ^ -8437349753419186233L);
        }

        return "Cls_552[" + "id_4617=" + this.id_4617 + ", " + "id_4618=" + this.id_4618 + "]";
    }

    @Override
    public final int hashCode() {
        int var1 = 585985102;
        var1 = Integer.rotateLeft(var1 * 337438329, 8) ^ 693185519;
        int var2 = var1 ^ 1120037102;
        if ((var2 ^ var1) != 1120037102) {
            int var10000 = (1613694112 ^ var1) - -591086582;
        }

        return java.util.Objects.hash(this.id_4617, this.id_4618);
    }

    public Cls_349 primary() {
        int var1 = 1016370554;
        var1 = Integer.rotateLeft(var1 * 407401287, 27) ^ -2052442965;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 1607495940;
        if ((var2 ^ var1) != 1607495940) {
            int var10000 = (1665459326 ^ var1) - 1706429047;
        }

        return this.id_4617;
    }

    public Cls_349 secondary() {
        int var1 = id_6164.id_4099(-559886106);
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 2);
        int var2 = var1 ^ 1601856549;
        if ((var2 ^ var1) != 1601856549) {
            int var10000 = Integer.rotateRight(-2116373309 ^ var1, 3) + -1109818664;
        }

        return this.id_4618;
    }

    private static CallSite o3772sx97hcsa(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ rmr0v1h ^ var1.hashCode()) + var5 + czb02lkw + var8 ^ rmr0v1h, 4) + czb02lkw);
            }

            String[] var9 = fdavt12up(new String(var7));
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

    private static String[] fdavt12up(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }
}
