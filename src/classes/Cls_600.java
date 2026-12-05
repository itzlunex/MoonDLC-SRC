package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public final class Cls_600 {
    public final float id_4612;
    public final float id_4613;
    public final float id_2136;
    public final float id_4614;
    private static final int yksmwdl1 = 1736410990;
    private static final int a3ixqfj0zfo9 = -1480331903;

    public Cls_600(float minX, float minY, float maxX, float maxY) {
        this.id_4612 = minX;
        this.id_4613 = minY;
        this.id_2136 = maxX;
        this.id_4614 = maxY;
    }



    @Override
    public final boolean equals(Object var1) {
        int var2 = 1665622025;
        var2 = Integer.rotateLeft(var2 * 1062400981, 11) ^ 88132849;
        var2 = System.identityHashCode(this) ^ var2;
        int var3 = var2 ^ 1137149810;
        if ((var3 ^ var2) != 1137149810) {
            int var10000 = (545318779 ^ var2) + 1082658867;
        }

        if (this == var1) return true;
        if (!(var1 instanceof Cls_600 that)) return false;
        return java.util.Objects.equals(this.id_4612, that.id_4612) && java.util.Objects.equals(this.id_4613, that.id_4613) && java.util.Objects.equals(this.id_2136, that.id_2136) && java.util.Objects.equals(this.id_4614, that.id_4614);
    }

    @Override
    public final String toString() {
        int var1 = 1466460092;
        var1 = Integer.rotateLeft(var1 * 716842353, 18) ^ 657130593;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 19);
        int var2 = var1 ^ -223216823;
        if ((var2 ^ var1) != -223216823) {
            int var10000 = (-1512465163 ^ var1) + -494085098;
        }

        return "Cls_600[" + "id_4612=" + this.id_4612 + ", " + "id_4613=" + this.id_4613 + ", " + "id_2136=" + this.id_2136 + ", " + "id_4614=" + this.id_4614 + "]";
    }

    @Override
    public final int hashCode() {
        int var1 = 127791516;
        var1 = Integer.rotateLeft(var1 * -1294950023, 7) ^ 546597095;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 964397756;
        if ((var2 ^ var1) != 964397756) {
            int var10000 = (1055292192 ^ var1) - 1080547726;
        }

        return java.util.Objects.hash(this.id_4612, this.id_4613, this.id_2136, this.id_4614);
    }

    public float centerX() {
        try {
            int var1 = 293958217;
            var1 = Integer.rotateLeft(var1 * -527407749, 28) ^ -506554479;
            int var2 = var1 ^ -1484567387;
            if ((var2 ^ var1) != -1484567387) {
                int var10000 = (-1241104660 ^ var1) + 75223050;
            }

            if ((355 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        return (this.id_4612 + this.id_2136) * j27bilx501xc(-353652211 ^ -705973747);
    }

    public float maxY() {
        int var1 = 1130521071;
        var1 = Integer.rotateLeft(var1 * 144224963, 18) ^ -1157247789;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 160237523;
        if ((var2 ^ var1) != 160237523) {
            int var10000 = (1257203260 ^ var1) - -1860815408;
        }

        return this.id_4614;
    }

    public float maxX() {
        int var1 = 1829911998;
        var1 = Integer.rotateLeft(var1 * -1977774321, 4) ^ 210175320;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 2);
        int var2 = var1 ^ -1335104786;
        if ((var2 ^ var1) != -1335104786) {
            int var10000 = (-579217584 ^ var1) + 634090517;
        }

        return this.id_2136;
    }

    public float minY() {
        int var1 = -1827648648;
        var1 = Integer.rotateLeft(var1 * 1689189707, 5) ^ -164066638;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -927269946;
        if ((var2 ^ var1) != -927269946) {
            int var10000 = (1537913022 ^ var1) + 1999983978;
        }

        return this.id_4613;
    }

    public float minX() {
        int var1 = -632132205;
        var1 = Integer.rotateLeft(var1 * 1985038453, 19) ^ -1269240564;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 95025022;
        if ((var2 ^ var1) != 95025022) {
            int var10000 = (-537158931 ^ var1) + 1195642416;
        }

        return this.id_4612;
    }

    private static float j27bilx501xc(int var0) {
        int var1 = 1611395209;
        var1 = Integer.rotateLeft(var1 * 1760892829, 7) ^ -1403257588;
        int var2 = var1 ^ -611889185;
        if ((var2 ^ var1) != -611889185) {
            int var10000 = (-1148403882 ^ var1) + -2137232826;
        }

        return Float.intBitsToFloat(var0);
    }

    private static CallSite amvjnu71ryi(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ yksmwdl1 ^ var1.hashCode() ^ var5 + a3ixqfj0zfo9 + var8 * -1682383537) + yksmwdl1) ^ a3ixqfj0zfo9
                );
            }

            String[] var9 = q4omdcox0(new String(var7));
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

    private static String[] q4omdcox0(String var0) {
        return var0.split("\b\u0017", -1);
    }
}
