package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public final class Cls_243 {
    private final float id_4971;
    private final float id_4972;
    private final float id_4973;
    private final float id_3704;
    private final float id_4974;
    private final boolean id_4975;
    private static final int x3q3cv3biij2 = -1504494349;
    private static final int ijxmeshv0f2y = -902982949;

    public Cls_243(float x, float y, float z, float u, float v, boolean valid) {
        this.id_4971 = x;
        this.id_4972 = y;
        this.id_4973 = z;
        this.id_3704 = u;
        this.id_4974 = v;
        this.id_4975 = valid;
    }



    @Override
    public final boolean equals(Object var1) {
        int var2 = id_4976.id_4977(-1148899954);
        var2 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 15);
        int var3 = var2 ^ -1782093486;
        if ((var3 ^ var2) != -1782093486) {
            int var10000 = (Integer.rotateLeft(776094940 ^ var2, 8) - -1637616161) * 776094941;
        }

        if (this == var1) return true;
        if (!(var1 instanceof Cls_243 that)) return false;
        return java.util.Objects.equals(this.id_4971, that.id_4971) && java.util.Objects.equals(this.id_4972, that.id_4972) && java.util.Objects.equals(this.id_4973, that.id_4973) && java.util.Objects.equals(this.id_3704, that.id_3704) && java.util.Objects.equals(this.id_4974, that.id_4974) && java.util.Objects.equals(this.id_4975, that.id_4975);
    }

    @Override
    public final String toString() {
        int var1 = id_4976.id_4977(710119235);
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -1791762837;
        if ((var2 ^ var1) != -1791762837) {
            int var10000 = Integer.rotateLeft(-1084206808 ^ var1, 10) + 822571795;
        }

        return "Cls_243[" + "id_4971=" + this.id_4971 + ", " + "id_4972=" + this.id_4972 + ", " + "id_4973=" + this.id_4973 + ", " + "id_3704=" + this.id_3704 + ", " + "id_4974=" + this.id_4974 + ", " + "id_4975=" + this.id_4975 + "]";
    }

    @Override
    public final int hashCode() {
        int var1 = -1923520166;
        var1 = Integer.rotateLeft(var1 * 174502367, 19) ^ -345558475;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 1036188710;
        if ((var2 ^ var1) != 1036188710) {
            int var10000 = (-1331980932 ^ var1) + 826756862;
        }

        return java.util.Objects.hash(this.id_4971, this.id_4972, this.id_4973, this.id_3704, this.id_4974, this.id_4975);
    }

    public float x() {
        int var1 = 783778481;
        var1 = Integer.rotateLeft(var1 * -1512867785, 24) ^ -1631869314;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 18);
        int var2 = var1 ^ 88547819;
        if ((var2 ^ var1) != 88547819) {
            int var10000 = (737190746 ^ var1) - -1879418428;
        }

        return this.id_4971;
    }

    public float v() {
        int var1 = -409944517;
        var1 = Integer.rotateLeft(var1 * 504968581, 8) ^ -1563876079;
        int var2 = var1 ^ 1555005989;
        if ((var2 ^ var1) != 1555005989) {
            int var10000 = (-1153483746 ^ var1) - -2084194250;
        }

        return this.id_4974;
    }

    public float z() {
        int var1 = 1396549642;
        var1 = Integer.rotateLeft(var1 * 1028832889, 27) ^ -591087158;
        int var2 = var1 ^ -1880156972;
        if ((var2 ^ var1) != -1880156972) {
            int var10000 = (-590168866 ^ var1) - 316062975;
        }

        return this.id_4973;
    }

    public float u() {
        int var1 = -766010392;
        var1 = Integer.rotateLeft(var1 * -705449169, 17) ^ 853899965;
        int var2 = var1 ^ -727949116;
        if ((var2 ^ var1) != -727949116) {
            int var10000 = (114031404 ^ var1) + 1533864348;
        }

        return this.id_3704;
    }

    public float y() {
        int var1 = 1099399802;
        var1 = Integer.rotateLeft(var1 * -32679587, 16) ^ 571016990;
        int var2 = var1 ^ 449763738;
        if ((var2 ^ var1) != 449763738) {
            int var10000 = (1531534304 ^ var1) - 49695626;
        }

        return this.id_4972;
    }

    public boolean valid() {
        int var1 = -1851136822;
        var1 = Integer.rotateLeft(var1 * 1865829373, 23) ^ 291899468;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 1466430198;
        if ((var2 ^ var1) != 1466430198) {
            int var10000 = (-959572420 ^ var1) - -1777773877;
        }

        return this.id_4975;
    }

    private static String[] rdpynlnc2(String var0) {
        return var0.split("\u0004\u0017", -1);
    }

    private static CallSite gl0rly265(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ x3q3cv3biij2 ^ var1.hashCode()) + var5 + ijxmeshv0f2y + var8 ^ x3q3cv3biij2, 11) + ijxmeshv0f2y
                );
            }

            String[] var9 = rdpynlnc2(new String(var7));
            int var10 = Integer.parseInt(var9[2]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[0], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[3], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[3], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }
}
