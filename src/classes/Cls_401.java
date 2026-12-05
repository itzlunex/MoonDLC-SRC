package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public final class Cls_401 {
    private final float id_6988;
    private final float id_6989;
    private final float id_4004;
    private final float id_6990;
    private final float id_6991;
    private final boolean id_6992;
    private static final int vr0u6zpmopgi3 = -100848827;
    private static final int pbrwtkct6ywj = -1309843621;

    public Cls_401(float x, float y, float z, float u, float v, boolean valid) {
        this.id_6988 = x;
        this.id_6989 = y;
        this.id_4004 = z;
        this.id_6990 = u;
        this.id_6991 = v;
        this.id_6992 = valid;
    }



    @Override
    public final boolean equals(Object var1) {
        int var2 = id_6993.id_6347(800386801);
        var2 = Integer.rotateLeft(System.identityHashCode(this) ^ var2, 27);
        int var3 = var2 ^ 547851686;
        if ((var3 ^ var2) != 547851686) {
            int var10000 = (Integer.rotateRight(252928855 ^ var2, 4) - -675895612) * 252928855;
        }

        if (this == var1) return true;
        if (!(var1 instanceof Cls_401 that)) return false;
        return java.util.Objects.equals(this.id_6988, that.id_6988) && java.util.Objects.equals(this.id_6989, that.id_6989) && java.util.Objects.equals(this.id_4004, that.id_4004) && java.util.Objects.equals(this.id_6990, that.id_6990) && java.util.Objects.equals(this.id_6991, that.id_6991) && java.util.Objects.equals(this.id_6992, that.id_6992);
    }

    @Override
    public final String toString() {
        int var1 = id_6993.id_6347(2120311784);
        int var2 = var1 ^ -609107690;
        if ((var2 ^ var1) != -609107690) {
            int var10000 = (Integer.rotateRight(-1513053442 ^ var1, 7) - 413228029) * -1513053441;
        }

        return "Cls_401[" + "id_6988=" + this.id_6988 + ", " + "id_6989=" + this.id_6989 + ", " + "id_4004=" + this.id_4004 + ", " + "id_6990=" + this.id_6990 + ", " + "id_6991=" + this.id_6991 + ", " + "id_6992=" + this.id_6992 + "]";
    }

    @Override
    public final int hashCode() {
        int var1 = -1991206437;
        var1 = Integer.rotateLeft(var1 * 1360235009, 15) ^ -1396912261;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 499758964;
        if ((var2 ^ var1) != 499758964) {
            int var10000 = (-1801900369 ^ var1) + -1215287782;
        }

        return java.util.Objects.hash(this.id_6988, this.id_6989, this.id_4004, this.id_6990, this.id_6991, this.id_6992);
    }

    public float x() {
        int var1 = id_6993.id_6347(100253545);
        int var2 = var1 ^ -590346173;
        if ((var2 ^ var1) != -590346173) {
            int var10000 = Integer.rotateRight(-651577558 ^ var1, 14) + 1349176657;
        }

        return this.id_6988;
    }

    public float v() {
        int var1 = 2141047770;
        var1 = Integer.rotateLeft(var1 * -1118807189, 9) ^ 1543646962;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 6);
        int var2 = var1 ^ -32877427;
        if ((var2 ^ var1) != -32877427) {
            int var10000 = (-2120769705 ^ var1) - 1801376166;
        }

        return this.id_6991;
    }

    public float z() {
        int var1 = 1723335690;
        var1 = Integer.rotateLeft(var1 * 1987315179, 10) ^ -1031326689;
        int var2 = var1 ^ 33411217;
        if ((var2 ^ var1) != 33411217) {
            int var10000 = (1732629659 ^ var1) + -2101221501;
        }

        return this.id_4004;
    }

    public float u() {
        int var1 = -534396976;
        var1 = Integer.rotateLeft(var1 * 708592189, 12) ^ -1892897417;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -1908356702;
        if ((var2 ^ var1) != -1908356702) {
            int var10000 = (1852143218 ^ var1) - 2061900655;
        }

        return this.id_6990;
    }

    public float y() {
        int var1 = 768017827;
        var1 = Integer.rotateLeft(var1 * 1588309859, 19) ^ -1563269968;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 484025237;
        if ((var2 ^ var1) != 484025237) {
            int var10000 = (824092214 ^ var1) - -403457485;
        }

        return this.id_6989;
    }

    public boolean valid() {
        int var1 = 1560022274;
        var1 = Integer.rotateLeft(var1 * 1604226985, 15) ^ 1103794740;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -1755248396;
        if ((var2 ^ var1) != -1755248396) {
            int var10000 = (-878901770 ^ var1) - 1532480994;
        }

        return this.id_6992;
    }

    private static String[] zwbbm6ewi3ydj(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static CallSite j6coakmcmxg81k(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8]
                        ^ Integer.rotateLeft(var4 ^ vr0u6zpmopgi3 ^ var1.hashCode() ^ var5 + pbrwtkct6ywj ^ var8 * -418280655 ^ vr0u6zpmopgi3, 6)
                        ^ pbrwtkct6ywj
                );
            }

            String[] var9 = zwbbm6ewi3ydj(new String(var7));
            int var10 = Integer.parseInt(var9[3]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[2], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[1], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[1], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }
}
