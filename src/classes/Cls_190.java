package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public final class Cls_190 {
    private final int id_3646;
    private final int id_3647;
    private final boolean id_3648;
    private static final int vntwu9nzfdm0 = 1186427724;
    private static final int hea2tx6h5k = -2009336291;

    public Cls_190(int key, int action, boolean mouse) {
        this.id_3646 = key;
        this.id_3647 = action;
        this.id_3648 = mouse;
    }



    @Override
    public final boolean equals(Object var1) {
        int var2 = -1300106514;
        var2 = Integer.rotateLeft(var2 * 964673259, 18) ^ -1592748293;
        var2 = System.identityHashCode(this) ^ var2;
        int var3 = var2 ^ 839273187;
        if ((var3 ^ var2) != 839273187) {
            int var10000 = (-2138589171 ^ var2) - 253725033;
        }

        if (this == var1) return true;
        if (!(var1 instanceof Cls_190 that)) return false;
        return java.util.Objects.equals(this.id_3646, that.id_3646) && java.util.Objects.equals(this.id_3647, that.id_3647) && java.util.Objects.equals(this.id_3648, that.id_3648);
    }

    @Override
    public final String toString() {
        int var1 = id_3649.id_3650(2116135001);
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 365004093;
        if ((var2 ^ var1) != 365004093) {
            int var10000 = Integer.rotateLeft(1809853796 ^ var1, 16) - 344137303;
        }

        return "Cls_190[" + "id_3646=" + this.id_3646 + ", " + "id_3647=" + this.id_3647 + ", " + "id_3648=" + this.id_3648 + "]";
    }

    @Override
    public final int hashCode() {
        int var1 = id_3649.id_3650(1072464445);
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -129683354;
        if ((var2 ^ var1) != -129683354) {
            int var10000 = (Integer.rotateRight(-945180069 ^ var1, 11) + 837433408) * -945180069;
        }

        return java.util.Objects.hash(this.id_3646, this.id_3647, this.id_3648);
    }

    public int key() {
        int var1 = 1268716338;
        var1 = Integer.rotateLeft(var1 * -537536185, 10) ^ 1929937422;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 29);
        int var2 = var1 ^ -29809450;
        if ((var2 ^ var1) != -29809450) {
            int var10000 = (-1247397916 ^ var1) + 1210486391;
        }

        return this.id_3646;
    }

    public int action() {
        int var1 = -1700058838;
        var1 = Integer.rotateLeft(var1 * 1363896589, 5) ^ -1741144627;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 590801729;
        if ((var2 ^ var1) != 590801729) {
            int var10000 = (-1180843413 ^ var1) - -742120565;
        }

        return this.id_3647;
    }

    public boolean mouse() {
        return this.id_3648;
    }

    private static CallSite sbweekgt(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8]
                        ^ Integer.rotateLeft(var4 ^ vntwu9nzfdm0 ^ var1.hashCode() ^ var5 + hea2tx6h5k ^ var8 * -1809882899 ^ vntwu9nzfdm0, 23)
                        ^ hea2tx6h5k
                );
            }

            String[] var9 = drqzg4iwcord(new String(var7));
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

    private static String[] drqzg4iwcord(String var0) {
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
