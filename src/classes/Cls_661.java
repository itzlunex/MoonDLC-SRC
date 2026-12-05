package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.UUID;
import net.minecraft.class_243;

public final class Cls_661 {
    public final UUID id_5060;
    public final String id_5022;
    public final class_243 id_5023;
    public final float id_2073;
    public final float id_5024;
    public final boolean id_5021;
    private static final int tqdaprmp5n = 1956344990;
    private static final int lc097ffii = 1171571191;

    public Cls_661(UUID uuid, String name, class_243 position, float width, float height, boolean friend) {
        this.id_5060 = uuid;
        this.id_5022 = name;
        this.id_5023 = position;
        this.id_2073 = width;
        this.id_5024 = height;
        this.id_5021 = friend;
    }



    public String name() {
        int var1 = -113989502;
        var1 = Integer.rotateLeft(var1 * -154092121, 28) ^ -907086306;
        int var2 = var1 ^ 269045580;
        if ((var2 ^ var1) != 269045580) {
            int var10000 = (-381818930 ^ var1) + 1261464106;
        }

        return this.id_5022;
    }

    @Override
    public final boolean equals(Object var1) {
        int var2 = 1875973913;
        var2 = Integer.rotateLeft(var2 * -1919058553, 7) ^ 494023255;
        var2 = Integer.rotateLeft(System.identityHashCode(this) ^ var2, 28);
        var2 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 9);
        int var3 = var2 ^ 1180127145;
        if ((var3 ^ var2) != 1180127145) {
            int var10000 = (696670384 ^ var2) - 488041099;
        }

        if (this == var1) return true;
        if (!(var1 instanceof Cls_661 that)) return false;
        return java.util.Objects.equals(this.id_5060, that.id_5060) && java.util.Objects.equals(this.id_5022, that.id_5022) && java.util.Objects.equals(this.id_5023, that.id_5023) && java.util.Objects.equals(this.id_2073, that.id_2073) && java.util.Objects.equals(this.id_5024, that.id_5024) && java.util.Objects.equals(this.id_5021, that.id_5021);
    }

    @Override
    public final String toString() {
        int var1 = 86895545;
        var1 = Integer.rotateLeft(var1 * -1103298695, 26) ^ -2103648913;
        int var2 = var1 ^ 1095223665;
        if ((var2 ^ var1) != 1095223665) {
            int var10000 = (1147806408 ^ var1) - 86776105;
        }

        return "Cls_661[" + "id_5060=" + this.id_5060 + ", " + "id_5022=" + this.id_5022 + ", " + "id_5023=" + this.id_5023 + ", " + "id_2073=" + this.id_2073 + ", " + "id_5024=" + this.id_5024 + ", " + "id_5021=" + this.id_5021 + "]";
    }

    @Override
    public final int hashCode() {
        int var1 = 402905081;
        var1 = Integer.rotateLeft(var1 * 1353596377, 11) ^ 1007399167;
        int var2 = var1 ^ -398070861;
        if ((var2 ^ var1) != -398070861) {
            int var10000 = (-263832502 ^ var1) - 305492072;
        }

        return java.util.Objects.hash(this.id_5060, this.id_5022, this.id_5023, this.id_2073, this.id_5024, this.id_5021);
    }

    public class_243 position() {
        int var1 = -1970408182;
        var1 = Integer.rotateLeft(var1 * 1644553637, 27) ^ -1069111351;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 1801929105;
        if ((var2 ^ var1) != 1801929105) {
            int var10000 = (-504712037 ^ var1) - -1678187029;
        }

        return this.id_5023;
    }

    public float width() {
        int var1 = -1862589873;
        var1 = Integer.rotateLeft(var1 * -1213553913, 22) ^ -538106526;
        int var2 = var1 ^ -1635552339;
        if ((var2 ^ var1) != -1635552339) {
            int var10000 = (242766306 ^ var1) + -48815268;
        }

        return this.id_2073;
    }

    public UUID uuid() {
        int var1 = 1682814781;
        var1 = Integer.rotateLeft(var1 * 1648312283, 22) ^ -1070523575;
        int var2 = var1 ^ 106418263;
        if ((var2 ^ var1) != 106418263) {
            int var10000 = (1645897578 ^ var1) + 2085362024;
        }

        return this.id_5060;
    }

    public float height() {
        int var1 = 1273008849;
        var1 = Integer.rotateLeft(var1 * -1678724549, 23) ^ -328788871;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -248702805;
        if ((var2 ^ var1) != -248702805) {
            int var10000 = (-1160934790 ^ var1) - -1601453828;
        }

        return this.id_5024;
    }

    public boolean friend() {
        int var1 = id_8800.id_9982(-1846512726);
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 19);
        int var2 = var1 ^ 1401428981;
        if ((var2 ^ var1) != 1401428981) {
            int var10000 = (Integer.rotateRight(-1032296353 ^ var1, 11) - -1863171396) * -1032296353;
        }

        return this.id_5021;
    }

    private static CallSite q96j3jg2(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ tqdaprmp5n ^ var1.hashCode() ^ var5 + lc097ffii + var8 * -563995857) + tqdaprmp5n) ^ lc097ffii
                );
            }

            String[] var9 = eqamxejj1(new String(var7));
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

    private static String[] eqamxejj1(String var0) {
        return var0.split("\u0007\u001d", -1);
    }
}
