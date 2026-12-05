package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import net.minecraft.class_243;

public final class Cls_469 {
    private final Cls_356 id_7979;
    private final class_243 id_7980;
    private static final int id_7981 = -1053762662;
    private static final int id_7982 = -863776156;
    private static final int f207o9urr1 = 1953921144;
    private static final int nchbkikgb = -270466952;

    public Cls_469(Cls_356 rotation, class_243 vec) {
        this.id_7979 = rotation;
        this.id_7980 = vec;
    }



    @Override
    public final boolean equals(Object var1) {
        int var2 = 142663973;
        var2 = Integer.rotateLeft(var2 * -446423947, 12) ^ 438170397;
        var2 = Integer.rotateLeft(System.identityHashCode(this) ^ var2, 24);
        var2 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 8);
        int var3 = var2 ^ 952982125;
        if ((var3 ^ var2) != 952982125) {
            int var10000 = (810400584 ^ var2) - -1745401487;
        }

        if (this == var1) return true;
        if (!(var1 instanceof Cls_469 that)) return false;
        return java.util.Objects.equals(this.id_7979, that.id_7979) && java.util.Objects.equals(this.id_7980, that.id_7980);
    }

    @Override
    public String toString() {
        try {
            int var1 = 968271646;
            var1 = Integer.rotateLeft(var1 * -1659778757, 18) ^ 54681613;
            var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 9);
            int var2 = var1 ^ 115283511;
            if ((var2 ^ var1) != 115283511) {
                int var10000 = (1063891241 ^ var1) + -1268676064;
            }

            if ((163 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        } else {
            return "VecRotation(rotation=" + this.id_7979 + ", vec=" + this.id_7980 + ")";
        }
    }

    @Override
    public final int hashCode() {
        int var1 = id_1108.id_3434(-911657899);
        int var2 = var1 ^ -1696076959;
        if ((var2 ^ var1) != -1696076959) {
            int var10000 = (Integer.rotateLeft(1397677876 ^ var1, 13) - 451585671) * 1397677877;
        }

        return java.util.Objects.hash(this.id_7979, this.id_7980);
    }

    public class_243 vec() {
        int var1 = 1559384669;
        var1 = Integer.rotateLeft(var1 * -433213013, 21) ^ 2102873427;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 2);
        int var2 = var1 ^ -1008521985;
        if ((var2 ^ var1) != -1008521985) {
            int var10000 = (-1626243422 ^ var1) - 1826896903;
        }

        return this.id_7980;
    }

    public Cls_356 rotation() {
        int var1 = -324488805;
        var1 = Integer.rotateLeft(var1 * 2070127871, 28) ^ 1515484732;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -752304523;
        if ((var2 ^ var1) != -752304523) {
            int var10000 = (1065357294 ^ var1) + -866040628;
        }

        return this.id_7979;
    }

    private static String[] cr5957a2n(String var0) {
        int var1 = 1251691613;
        var1 = Integer.rotateLeft(var1 * -812358367, 6) ^ -1482543198;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 26);
        int var2 = var1 ^ 414331097;
        if ((var2 ^ var1) != 414331097) {
            int var10000 = (1378450564 ^ var1) - 2049632737;
        }

        return var0.split("\u0005\u0010", -1);
    }

    private static CallSite s8qzo2g4e(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ f207o9urr1 ^ var1.hashCode() ^ var5 + nchbkikgb + var8 * 2146294419) + f207o9urr1) ^ nchbkikgb
                );
            }

            String[] var9 = vclz38dyfhct(new String(var7));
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

    private static CallSite uewh339px1c1(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 1547451816;
            var15 = Integer.rotateLeft(var15 * -801712351, 12) ^ -1001686000;
            var15 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var15;
            var15 = (var2 != null ? System.identityHashCode(var2) : 0) ^ var15;
            int var16 = var15 ^ -1208565758;
            if ((var16 ^ var15) != -1208565758) {
                int var10000 = (-339018326 ^ var15) + -696311225;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateLeft(var4 ^ id_7981 ^ var1.hashCode() ^ var5 + id_7982 ^ var8 * 1051847927 ^ id_7981, 3) ^ id_7982);
            }

            String[] var9 = cr5957a2n(new String(var7));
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
        } catch (Throwable var17) {
            throw new BootstrapMethodError(var17);
        }
    }

    private static String[] vclz38dyfhct(String var0) {
        return var0.split("\u0005\u0016", -1);
    }
}
