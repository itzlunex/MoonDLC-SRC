package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.List;

public final class Cls_620 implements Cls_046 {
    private final List id_9554;
    private final String id_9555;
    private final List id_2447;
    private final List id_9556;
    private final boolean id_8925;
    private final Cls_719 id_9557;
    private static final int blzgfshfwaqja = -1191636119;
    private static final int w63tvb6n92 = -568073621;

    @Override
    public boolean executable() {
        int var1 = -1240414141;
        var1 = Integer.rotateLeft(var1 * -1166207979, 20) ^ 1012800661;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 28);
        int var2 = var1 ^ -737408472;
        if ((var2 ^ var1) != -737408472) {
            int var10000 = (1646051947 ^ var1) - 849176688;
        }

        return this.id_8925;
    }

    public Cls_620(List names, String description, List parameters, List subcommands, boolean executable, Cls_719 handler) {
        this.id_9554 = names;
        this.id_9555 = description;
        this.id_2447 = parameters;
        this.id_9556 = subcommands;
        this.id_8925 = executable;
        this.id_9557 = handler;
    }



    @Override
    public final boolean equals(Object var1) {
        int var2 = 1585771381;
        var2 = Integer.rotateLeft(var2 * 353442945, 6) ^ 888263157;
        var2 = System.identityHashCode(this) ^ var2;
        int var3 = var2 ^ 119499298;
        if ((var3 ^ var2) != 119499298) {
            int var10000 = (1503369559 ^ var2) + -751371973;
        }

        if (this == var1) return true;
        if (!(var1 instanceof Cls_620 that)) return false;
        return java.util.Objects.equals(this.id_9554, that.id_9554) && java.util.Objects.equals(this.id_9555, that.id_9555) && java.util.Objects.equals(this.id_2447, that.id_2447) && java.util.Objects.equals(this.id_9556, that.id_9556) && java.util.Objects.equals(this.id_8925, that.id_8925) && java.util.Objects.equals(this.id_9557, that.id_9557);
    }

    @Override
    public final String toString() {
        int var1 = -2001878364;
        var1 = Integer.rotateLeft(var1 * -728969549, 26) ^ -388377526;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 9);
        int var2 = var1 ^ 1847572805;
        if ((var2 ^ var1) != 1847572805) {
            int var10000 = (-424510495 ^ var1) - -1641068885;
        }

        return "Cls_620[" + "id_9554=" + this.id_9554 + ", " + "id_9555=" + this.id_9555 + ", " + "id_2447=" + this.id_2447 + ", " + "id_9556=" + this.id_9556 + ", " + "id_8925=" + this.id_8925 + ", " + "id_9557=" + this.id_9557 + "]";
    }

    @Override
    public final int hashCode() {
        int var1 = 422411517;
        var1 = Integer.rotateLeft(var1 * 638961067, 11) ^ 858015788;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 1926165250;
        if ((var2 ^ var1) != 1926165250) {
            int var10000 = (1810075647 ^ var1) - 801274233;
        }

        return java.util.Objects.hash(this.id_9554, this.id_9555, this.id_2447, this.id_9556, this.id_8925, this.id_9557);
    }

    @Override
    public Cls_719 handler() {
        int var1 = id_3583.id_2113(-915392265);
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 1822750837;
        if ((var2 ^ var1) != 1822750837) {
            int var10000 = Integer.rotateRight(-1512783742 ^ var1, 7) + 421588729;
        }

        return this.id_9557;
    }

    @Override
    public List parameters() {
        int var1 = 619373922;
        var1 = Integer.rotateLeft(var1 * 1724655699, 26) ^ -693085334;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -1539526816;
        if ((var2 ^ var1) != -1539526816) {
            int var10000 = (-2133439998 ^ var1) - 1354844961;
        }

        return this.id_2447;
    }

    @Override
    public List names() {
        int var1 = -924259988;
        var1 = Integer.rotateLeft(var1 * 1383001663, 8) ^ -400282541;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 1004792754;
        if ((var2 ^ var1) != 1004792754) {
            int var10000 = (-217382178 ^ var1) + -1126746486;
        }

        return this.id_9554;
    }

    @Override
    public String description() {
        int var1 = -644541585;
        var1 = Integer.rotateLeft(var1 * 2031541887, 12) ^ -1142559844;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 29);
        int var2 = var1 ^ -791712427;
        if ((var2 ^ var1) != -791712427) {
            int var10000 = (156925498 ^ var1) + 1691879649;
        }

        return this.id_9555;
    }

    private static CallSite twfswoit(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ blzgfshfwaqja ^ var1.hashCode()) + var5 + w63tvb6n92 + var8 ^ blzgfshfwaqja, 25) + w63tvb6n92
                );
            }

            String[] var9 = bwsjdcmepuc4(new String(var7));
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

    @Override
    public List subcommands() {
        int var1 = 1302400952;
        var1 = Integer.rotateLeft(var1 * 1418475325, 5) ^ 1729835794;
        int var2 = var1 ^ 1251711268;
        if ((var2 ^ var1) != 1251711268) {
            int var10000 = (121280156 ^ var1) + 1206200400;
        }

        return this.id_9556;
    }

    private static String[] bwsjdcmepuc4(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }
}
