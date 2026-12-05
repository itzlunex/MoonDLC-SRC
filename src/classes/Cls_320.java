package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public final class Cls_320 {
    public final int id_5764;
    public final int ElytraBoosterModule;
    private static final int u2701azruyc = -1134096039;
    private static final int rypmln5 = -2125177979;

    public Cls_320(int inventorySlot, int hotbarSlot) {
        this.id_5764 = inventorySlot;
        this.ElytraBoosterModule = hotbarSlot;
    }



    @Override
    public final boolean equals(Object var1) {
        int var2 = 1245388143;
        var2 = Integer.rotateLeft(var2 * 1768352401, 3) ^ -109791988;
        var2 = Integer.rotateRight(System.identityHashCode(this) ^ var2, 24);
        int var3 = var2 ^ -1266538442;
        if ((var3 ^ var2) != -1266538442) {
            int var10000 = (-21416615 ^ var2) + -1312873232;
        }

        if (this == var1) return true;
        if (!(var1 instanceof Cls_320 that)) return false;
        return java.util.Objects.equals(this.id_5764, that.id_5764) && java.util.Objects.equals(this.ElytraBoosterModule, that.ElytraBoosterModule);
    }

    @Override
    public final String toString() {
        int var1 = -725319763;
        var1 = Integer.rotateLeft(var1 * -300979227, 9) ^ -154050698;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 19);
        int var2 = var1 ^ 1562517563;
        if ((var2 ^ var1) != 1562517563) {
            int var10000 = (-1981390954 ^ var1) - 1727633332;
        }

        return "Cls_320[" + "id_5764=" + this.id_5764 + ", " + "ElytraBoosterModule=" + this.ElytraBoosterModule + "]";
    }

    @Override
    public final int hashCode() {
        int var1 = 160325588;
        var1 = Integer.rotateLeft(var1 * -1813626685, 12) ^ -816315392;
        int var2 = var1 ^ -1239547744;
        if ((var2 ^ var1) != -1239547744) {
            int var10000 = (-1081057420 ^ var1) + 1379546723;
        }

        return java.util.Objects.hash(this.id_5764, this.ElytraBoosterModule);
    }

    public int inventorySlot() {
        int var1 = 561549540;
        var1 = Integer.rotateLeft(var1 * 705911321, 15) ^ -211463754;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 22);
        int var2 = var1 ^ -1453003808;
        if ((var2 ^ var1) != -1453003808) {
            int var10000 = (-2011399420 ^ var1) + -410914407;
        }

        return this.id_5764;
    }

    public int hotbarSlot() {
        int var1 = id_5765.id_5766(2047107919);
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 887020776;
        if ((var2 ^ var1) != 887020776) {
            int var10000 = Integer.rotateRight(1322958759 ^ var1, 12) - -1864706956;
        }

        return this.ElytraBoosterModule;
    }

    private static CallSite y0codzlxyfqfp(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ u2701azruyc ^ var1.hashCode()) + var5 + rypmln5 + var8 ^ u2701azruyc, 25) + rypmln5
                );
            }

            String[] var9 = tt6kbolsrt9kot(new String(var7));
            int var10 = Integer.parseInt(var9[1]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[0], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[4], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[4], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }

    private static String[] tt6kbolsrt9kot(String var0) {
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
