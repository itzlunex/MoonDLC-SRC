package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public final class Cls_164 {
    public final String id_3154;
    public final int id_3155;
    private static final int ms48zjg0hwck = -806119859;
    private static final int j9v6p14purwd = 1728274151;

    public Cls_164(String name, int confidence) {
        this.id_3154 = name;
        this.id_3155 = confidence;
    }



    public String name() {
        int var1 = 732297915;
        var1 = Integer.rotateLeft(var1 * 23165155, 8) ^ 468349260;
        int var2 = var1 ^ -13220187;
        if ((var2 ^ var1) != -13220187) {
            int var10000 = (-728515554 ^ var1) + -1485755718;
        }

        return this.id_3154;
    }

    @Override
    public final boolean equals(Object var1) {
        int var2 = -950978577;
        var2 = Integer.rotateLeft(var2 * -1980642893, 4) ^ -1890911887;
        var2 = System.identityHashCode(this) ^ var2;
        int var3 = var2 ^ 1997221243;
        if ((var3 ^ var2) != 1997221243) {
            int var10000 = (-1336272236 ^ var2) - -246719203;
        }

        if (this == var1) return true;
        if (!(var1 instanceof Cls_164 that)) return false;
        return java.util.Objects.equals(this.id_3154, that.id_3154) && java.util.Objects.equals(this.id_3155, that.id_3155);
    }

    @Override
    public final String toString() {
        int var1 = -638824873;
        var1 = Integer.rotateLeft(var1 * 577883463, 8) ^ 243199439;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 18);
        int var2 = var1 ^ -387434531;
        if ((var2 ^ var1) != -387434531) {
            int var10000 = (822376842 ^ var1) - 2041070433;
        }

        return "Cls_164[" + "id_3154=" + this.id_3154 + ", " + "id_3155=" + this.id_3155 + "]";
    }

    @Override
    public final int hashCode() {
        int var1 = -1384067180;
        var1 = Integer.rotateLeft(var1 * 1608727199, 10) ^ 1814990229;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 1052188830;
        if ((var2 ^ var1) != 1052188830) {
            int var10000 = (-1825050870 ^ var1) + 1348960817;
        }

        return java.util.Objects.hash(this.id_3154, this.id_3155);
    }

    private static String[] ro22840n(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    public int confidence() {
        int var1 = 1755107556;
        var1 = Integer.rotateLeft(var1 * 1382018363, 7) ^ -433205476;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 21);
        int var2 = var1 ^ -1215388639;
        if ((var2 ^ var1) != -1215388639) {
            int var10000 = (-552438587 ^ var1) - 418855827;
        }

        return this.id_3155;
    }

    private static CallSite ib3qgvuj7p6atv(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ ms48zjg0hwck ^ var1.hashCode() ^ var5 + j9v6p14purwd + var8 * 31798375) + ms48zjg0hwck) ^ j9v6p14purwd
                );
            }

            String[] var9 = ro22840n(new String(var7));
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
