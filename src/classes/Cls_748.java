package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.List;
import net.minecraft.class_1542;
import net.minecraft.class_243;

public final class Cls_748 {
    public final List<class_1542> id_6807;
    public final class_243 id_6856;
    public final double id_6857;
    private static final int vxtd6x4qiwo = -1285636846;
    private static final int zb1r03d40 = 111624619;

    public Cls_748(List<class_1542> items, class_243 anchor, double distance) {
        this.id_6807 = items;
        this.id_6856 = anchor;
        this.id_6857 = distance;
    }



    @Override
    public final boolean equals(Object var1) {
        int var2 = 1469689560;
        var2 = Integer.rotateLeft(var2 * 1045622887, 19) ^ 323464503;
        var2 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 22);
        int var3 = var2 ^ 566752165;
        if ((var3 ^ var2) != 566752165) {
            int var10000 = (1985895805 ^ var2) - -1394978652;
        }

        if (this == var1) return true;
        if (!(var1 instanceof Cls_748 that)) return false;
        return java.util.Objects.equals(this.id_6807, that.id_6807) && java.util.Objects.equals(this.id_6856, that.id_6856) && java.util.Objects.equals(this.id_6857, that.id_6857);
    }

    @Override
    public final String toString() {
        int var1 = id_8453.id_10823(2075895489);
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 22);
        int var2 = var1 ^ 547210754;
        if ((var2 ^ var1) != 547210754) {
            int var10000 = Integer.rotateRight(1529241795 ^ var1, 14) + 235099864;
        }

        return "Cls_748[" + "id_6807=" + this.id_6807 + ", " + "id_6856=" + this.id_6856 + ", " + "id_6857=" + this.id_6857 + "]";
    }

    @Override
    public final int hashCode() {
        int var1 = id_8453.id_10823(729492906);
        int var2 = var1 ^ 1659318761;
        if ((var2 ^ var1) != 1659318761) {
            int var10000 = Integer.rotateRight(1234967619 ^ var1, 12) + -297465000;
        }

        return java.util.Objects.hash(this.id_6807, this.id_6856, this.id_6857);
    }

    public class_243 anchor() {
        return this.id_6856;
    }

    public double distance() {
        int var1 = 1030473384;
        var1 = Integer.rotateLeft(var1 * 1343507129, 3) ^ 290212891;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 7);
        int var2 = var1 ^ -525940208;
        if ((var2 ^ var1) != -525940208) {
            int var10000 = (-573764424 ^ var1) - 1856677933;
        }

        return this.id_6857;
    }

    public List items() {
        int var1 = id_8453.id_10823(-367045432);
        int var2 = var1 ^ 913251481;
        if ((var2 ^ var1) != 913251481) {
            int var10000 = (Integer.rotateLeft(-596621231 ^ var1, 14) + -1242144502) * -596621231;
            var10000 = (int)(2216587318818827087L ^ var1 ^ 3578254052405383252L);
        }

        return this.id_6807;
    }

    private static String[] vnrtymbws3j(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static CallSite zr3ccfw97(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateLeft(var4 ^ vxtd6x4qiwo ^ var1.hashCode() ^ var5 + zb1r03d40 ^ var8 * -622876067 ^ vxtd6x4qiwo, 26) ^ zb1r03d40
                );
            }

            String[] var9 = vnrtymbws3j(new String(var7));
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
