package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import net.minecraft.class_243;

public final class Cls_204 {
    public final class_243 id_0503;
    public final float Cls_633;
    public final float id_4069;
    public final float id_4070;
    public final float id_4071;
    private static final int c90o2mzfe = 570096197;
    private static final int g9c2h74l = 208296250;

    public Cls_204(class_243 position, float size, float alpha, float bodyYaw, float spinYaw) {
        this.id_0503 = position;
        this.Cls_633 = size;
        this.id_4069 = alpha;
        this.id_4070 = bodyYaw;
        this.id_4071 = spinYaw;
    }



    public float size() {
        int var1 = id_4072.id_3524(-807290676);
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 554185043;
        if ((var2 ^ var1) != 554185043) {
            int var10000 = (Integer.rotateRight(-286684769 ^ var1, 16) - -224048772) * -286684769;
        }

        return this.Cls_633;
    }

    @Override
    public final boolean equals(Object var1) {
        int var2 = id_4072.id_3524(1793025347);
        var2 = System.identityHashCode(this) ^ var2;
        int var3 = var2 ^ -904919123;
        if ((var3 ^ var2) != -904919123) {
            int var10000 = Integer.rotateRight(-1597021458 ^ var2, 7) - 2105186829;
        }

        if (this == var1) return true;
        if (!(var1 instanceof Cls_204 that)) return false;
        return java.util.Objects.equals(this.id_0503, that.id_0503) && java.util.Objects.equals(this.Cls_633, that.Cls_633) && java.util.Objects.equals(this.id_4069, that.id_4069) && java.util.Objects.equals(this.id_4070, that.id_4070) && java.util.Objects.equals(this.id_4071, that.id_4071);
    }

    @Override
    public final String toString() {
        int var1 = 1323070124;
        var1 = Integer.rotateLeft(var1 * -580658379, 27) ^ -781434043;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 21);
        int var2 = var1 ^ 1672751359;
        if ((var2 ^ var1) != 1672751359) {
            int var10000 = (761813587 ^ var1) - 1360983998;
        }

        return "Cls_204[" + "id_0503=" + this.id_0503 + ", " + "Cls_633=" + this.Cls_633 + ", " + "id_4069=" + this.id_4069 + ", " + "id_4070=" + this.id_4070 + ", " + "id_4071=" + this.id_4071 + "]";
    }

    @Override
    public final int hashCode() {
        int var1 = 1911365954;
        var1 = Integer.rotateLeft(var1 * -171854855, 23) ^ -50440161;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 29);
        int var2 = var1 ^ -1062065424;
        if ((var2 ^ var1) != -1062065424) {
            int var10000 = (-1319171150 ^ var1) + 911490857;
        }

        return java.util.Objects.hash(this.id_0503, this.Cls_633, this.id_4069, this.id_4070, this.id_4071);
    }

    public class_243 position() {
        int var1 = id_4072.id_3524(-1870379519);
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 105112077;
        if ((var2 ^ var1) != 105112077) {
            int var10000 = Integer.rotateLeft(-1765301236 ^ var1, 5) - 1183481007;
        }

        return this.id_0503;
    }

    public float alpha() {
        int var1 = id_4072.id_3524(-1785633649);
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 11);
        int var2 = var1 ^ 466479895;
        if ((var2 ^ var1) != 466479895) {
            int var10000 = (Integer.rotateLeft(-1906536552 ^ var1, 4) + 1100153507) * -1906536551;
        }

        return this.id_4069;
    }

    private static CallSite i1jde8jkoug(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateLeft(var4 ^ c90o2mzfe ^ var1.hashCode() ^ var5 + g9c2h74l ^ var8 * -1324672717 ^ c90o2mzfe, 22) ^ g9c2h74l
                );
            }

            String[] var9 = fs2v9xh9z(new String(var7));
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

    private static String[] fs2v9xh9z(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    public float spinYaw() {
        int var1 = -888770837;
        var1 = Integer.rotateLeft(var1 * 1136868535, 28) ^ 339125941;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 26);
        int var2 = var1 ^ -436014454;
        if ((var2 ^ var1) != -436014454) {
            int var10000 = (755276897 ^ var1) + -1373499691;
        }

        return this.id_4071;
    }

    public float bodyYaw() {
        int var1 = -2018598579;
        var1 = Integer.rotateLeft(var1 * 1701751473, 13) ^ -1453253258;
        int var2 = var1 ^ 788953865;
        if ((var2 ^ var1) != 788953865) {
            int var10000 = (-1465329084 ^ var1) + -1938612146;
        }

        return this.id_4070;
    }
}
