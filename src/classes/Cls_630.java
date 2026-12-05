package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.List;

public final class Cls_630 {
    public final List id_9605;
    public final float id_9606;
    private static final int ck5xqliuw = 1316015856;
    private static final int expsh32eagdbx = -187695943;

    public Cls_630(List segments, float width) {
        this.id_9605 = segments;
        this.id_9606 = width;
    }



    @Override
    public final boolean equals(Object var1) {
        int var2 = id_5658.id_9607(-2050356424);
        var2 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 3);
        int var3 = var2 ^ 1069450195;
        if ((var3 ^ var2) != 1069450195) {
            int var10000 = Integer.rotateRight(-1166767893 ^ var2, 10) + -1736821840;
        }

        if (this == var1) return true;
        if (!(var1 instanceof Cls_630 that)) return false;
        return java.util.Objects.equals(this.id_9605, that.id_9605) && java.util.Objects.equals(this.id_9606, that.id_9606);
    }

    @Override
    public final String toString() {
        int var1 = -1298648223;
        var1 = Integer.rotateLeft(var1 * 988116729, 24) ^ -1480725056;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 10375741;
        if ((var2 ^ var1) != 10375741) {
            int var10000 = (-1308204708 ^ var1) - 818787838;
        }

        return "Cls_630[" + "id_9605=" + this.id_9605 + ", " + "id_9606=" + this.id_9606 + "]";
    }

    @Override
    public final int hashCode() {
        int var1 = id_5658.id_9607(1318540524);
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 727006841;
        if ((var2 ^ var1) != 727006841) {
            int var10000 = (Integer.rotateLeft(1707240085 ^ var1, 15) - 1458079558) * 1707240085;
            var10000 = (int)(-6381384445482177713L ^ var1 ^ 8367832256113861424L);
        }

        return java.util.Objects.hash(this.id_9605, this.id_9606);
    }

    public List segments() {
        int var1 = -1392036295;
        var1 = Integer.rotateLeft(var1 * -1569093673, 9) ^ 886211839;
        int var2 = var1 ^ 1482272707;
        if ((var2 ^ var1) != 1482272707) {
            int var10000 = (-178349574 ^ var1) - 1473949402;
        }

        return this.id_9605;
    }

    public float width() {
        int var1 = -1590200929;
        var1 = Integer.rotateLeft(var1 * -443140401, 14) ^ -263220829;
        int var2 = var1 ^ -267185907;
        if ((var2 ^ var1) != -267185907) {
            int var10000 = (1361339538 ^ var1) + -1525441126;
        }

        return this.id_9606;
    }

    private static String[] cpijqbq8(String var0) {
        return var0.split("\u0007\u0013", -1);
    }

    private static CallSite vxe7n26qu3(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ ck5xqliuw ^ var1.hashCode() ^ var5 + expsh32eagdbx + var8 * 355117511) + ck5xqliuw) ^ expsh32eagdbx
                );
            }

            String[] var9 = cpijqbq8(new String(var7));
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
}
