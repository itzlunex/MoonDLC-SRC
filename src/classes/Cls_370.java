package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public final class Cls_370 {
    public final String Cls_657;
    public final boolean id_6412;
    public final boolean id_4413;
    private static final int di3bd6jh = -1681637597;
    private static final int ydppiy9zm0 = -170530842;

    public Cls_370(String name, boolean friend, boolean self) {
        this.Cls_657 = name;
        this.id_6412 = friend;
        this.id_4413 = self;
    }



    public String name() {
        int var1 = Cls_403.id_2116(-1668927953);
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 17);
        int var2 = var1 ^ 603223609;
        if ((var2 ^ var1) != 603223609) {
            int var10000 = (Integer.rotateRight(-1083025386 ^ var1, 10) - 859195877) * -1083025385;
        }

        return this.Cls_657;
    }

    @Override
    public final boolean equals(Object var1) {
        int var2 = 1073618835;
        var2 = Integer.rotateLeft(var2 * 1888879055, 10) ^ -1884178715;
        var2 = System.identityHashCode(this) ^ var2;
        var2 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 17);
        int var3 = var2 ^ -779197375;
        if ((var3 ^ var2) != -779197375) {
            int var10000 = (-294618158 ^ var2) - -1952666788;
        }

        if (this == var1) return true;
        if (!(var1 instanceof Cls_370 that)) return false;
        return java.util.Objects.equals(this.Cls_657, that.Cls_657) && java.util.Objects.equals(this.id_6412, that.id_6412) && java.util.Objects.equals(this.id_4413, that.id_4413);
    }

    @Override
    public final String toString() {
        int var1 = Cls_403.id_2116(-1831386260);
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -510736739;
        if ((var2 ^ var1) != -510736739) {
            int var10000 = (Integer.rotateLeft(1935246833 ^ var1, 17) + -63645846) * 1935246833;
            var10000 = (int)(-5626355153627714737L ^ var1 ^ -6131506744205455865L);
        }

        return "Cls_370[" + "Cls_657=" + this.Cls_657 + ", " + "id_6412=" + this.id_6412 + ", " + "id_4413=" + this.id_4413 + "]";
    }

    @Override
    public final int hashCode() {
        int var1 = Cls_403.id_2116(-465055082);
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 26);
        int var2 = var1 ^ 1346628354;
        if ((var2 ^ var1) != 1346628354) {
            int var10000 = (Integer.rotateLeft(-1274791532 ^ var1, 9) - -790587353) * -1274791531;
        }

        return java.util.Objects.hash(this.Cls_657, this.id_6412, this.id_4413);
    }

    public boolean self() {
        int var1 = Cls_403.id_2116(-1596854717);
        int var2 = var1 ^ -139557894;
        if ((var2 ^ var1) != -139557894) {
            int var10000 = (Integer.rotateLeft(1467968953 ^ var1, 13) + -1664358238) * 1467968953;
            var10000 = (int)(-7652245219461239985L ^ var1 ^ 8824947618291942986L);
        }

        return this.id_4413;
    }

    private static String[] jn3zy5fnf(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    public boolean friend() {
        int var1 = Cls_403.id_2116(1937709280);
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 5);
        int var2 = var1 ^ -19254420;
        if ((var2 ^ var1) != -19254420) {
            int var10000 = Integer.rotateLeft(-1918555252 ^ var1, 4) - 727573807;
        }

        return this.id_6412;
    }

    private static CallSite qc1vpv5el9cnd(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ di3bd6jh ^ var1.hashCode() ^ var5 + ydppiy9zm0 + var8 * 2093205887) + di3bd6jh) ^ ydppiy9zm0
                );
            }

            String[] var9 = jn3zy5fnf(new String(var7));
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
}
