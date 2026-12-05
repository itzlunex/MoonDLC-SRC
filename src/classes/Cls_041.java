package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.List;

public final class Cls_041 {
    private final Cls_046 id_0993;
    private final List id_0994;
    private static final int kxi0igzq3c = -1841378458;
    private static final int t3ckwcodp97 = -243476303;

    public Cls_041(Cls_046 command, List arguments) {
        this.id_0993 = command;
        this.id_0994 = arguments;
    }



    @Override
    public final boolean equals(Object var1) {
        int var2 = id_0995.id_0996(-1614173701);
        var2 = Integer.rotateRight(System.identityHashCode(this) ^ var2, 13);
        var2 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 27);
        int var3 = var2 ^ 2019496829;
        if ((var3 ^ var2) != 2019496829) {
            int var10000 = Integer.rotateRight(-409552250 ^ var2, 15) - 262026613;
        }

        if (this == var1) return true;
        if (!(var1 instanceof Cls_041 that)) return false;
        return java.util.Objects.equals(this.id_0993, that.id_0993) && java.util.Objects.equals(this.id_0994, that.id_0994);
    }

    @Override
    public final String toString() {
        int var1 = 491726615;
        var1 = Integer.rotateLeft(var1 * 926294759, 24) ^ -1377507968;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 1631204678;
        if ((var2 ^ var1) != 1631204678) {
            int var10000 = (2088047185 ^ var1) - 818983355;
        }

        return "Cls_041[" + "id_0993=" + this.id_0993 + ", " + "id_0994=" + this.id_0994 + "]";
    }

    @Override
    public final int hashCode() {
        int var1 = -794502331;
        var1 = Integer.rotateLeft(var1 * -1050786855, 28) ^ 1558648778;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 76917405;
        if ((var2 ^ var1) != 76917405) {
            int var10000 = (-734957096 ^ var1) + -463409674;
        }

        return java.util.Objects.hash(this.id_0993, this.id_0994);
    }

    public List arguments() {
        int var1 = id_0995.id_0996(1830228772);
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 21);
        int var2 = var1 ^ -160990504;
        if ((var2 ^ var1) != -160990504) {
            int var10000 = (Integer.rotateLeft(-1687131652 ^ var1, 6) - -688229185) * -1687131651;
        }

        return this.id_0994;
    }

    public Cls_046 command() {
        int var1 = id_0995.id_0996(1586984868);
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 4);
        int var2 = var1 ^ -1757504658;
        if ((var2 ^ var1) != -1757504658) {
            int var10000 = Integer.rotateRight(-911610678 ^ var1, 12) + 1878084529;
        }

        return this.id_0993;
    }

    private static CallSite h5c2qunlb(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ kxi0igzq3c ^ var1.hashCode() ^ var5 + t3ckwcodp97 + var8 * 931321905) + kxi0igzq3c) ^ t3ckwcodp97
                );
            }

            String[] var9 = c90h1wsubcw(new String(var7));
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

    private static String[] c90h1wsubcw(String var0) {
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
