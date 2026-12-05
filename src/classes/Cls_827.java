package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import org.joml.Vector2f;

public final class Cls_827 {
    public final Vector2f id_3566;
    public final Vector2f id_0096;
    public final float id_11618;
    public final float id_6899;
    public final float id_3559;
    public final float id_8560;
    private static final int ap78u2to = 405890102;
    private static final int b2t848f = -907053367;

    public Cls_827(Vector2f top, Vector2f bottom, float minX, float minY, float maxX, float maxY) {
        this.id_3566 = top;
        this.id_0096 = bottom;
        this.id_11618 = minX;
        this.id_6899 = minY;
        this.id_3559 = maxX;
        this.id_8560 = maxY;
    }



    public Vector2f bottom() {
        int var1 = id_8688.id_11619(974986046);
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 28);
        int var2 = var1 ^ 1612626791;
        if ((var2 ^ var1) != 1612626791) {
            int var10000 = (Integer.rotateLeft(1510187097 ^ var1, 14) + -355595774) * 1510187097;
            var10000 = (int)(-7444152885738935473L ^ var1 ^ -2181849871001543501L);
        }

        return this.id_0096;
    }

    @Override
    public final boolean equals(Object var1) {
        int var2 = 2051430753;
        var2 = Integer.rotateLeft(var2 * 472645693, 18) ^ -1447915691;
        var2 = System.identityHashCode(this) ^ var2;
        int var3 = var2 ^ -380744002;
        if ((var3 ^ var2) != -380744002) {
            int var10000 = (-1828186145 ^ var2) - 1906106711;
        }

        if (this == var1) return true;
        if (!(var1 instanceof Cls_827 that)) return false;
        return java.util.Objects.equals(this.id_3566, that.id_3566) && java.util.Objects.equals(this.id_0096, that.id_0096) && java.util.Objects.equals(this.id_11618, that.id_11618) && java.util.Objects.equals(this.id_6899, that.id_6899) && java.util.Objects.equals(this.id_3559, that.id_3559) && java.util.Objects.equals(this.id_8560, that.id_8560);
    }

    @Override
    public final String toString() {
        int var1 = -2095078898;
        var1 = Integer.rotateLeft(var1 * -1282349603, 23) ^ 1028247832;
        int var2 = var1 ^ 2071047160;
        if ((var2 ^ var1) != 2071047160) {
            int var10000 = (-127006218 ^ var1) + -876647196;
        }

        return "Cls_827[" + "id_3566=" + this.id_3566 + ", " + "id_0096=" + this.id_0096 + ", " + "id_11618=" + this.id_11618 + ", " + "id_6899=" + this.id_6899 + ", " + "id_3559=" + this.id_3559 + ", " + "id_8560=" + this.id_8560 + "]";
    }

    @Override
    public final int hashCode() {
        int var1 = id_8688.id_11619(732840117);
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 571717802;
        if ((var2 ^ var1) != 571717802) {
            int var10000 = (Integer.rotateRight(163444767 ^ var1, 4) - 845064956) * 163444767;
        }

        return java.util.Objects.hash(this.id_3566, this.id_0096, this.id_11618, this.id_6899, this.id_3559, this.id_8560);
    }

    public Vector2f top() {
        int var1 = id_8688.id_11619(858537252);
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 29);
        int var2 = var1 ^ -1983929822;
        if ((var2 ^ var1) != -1983929822) {
            int var10000 = Integer.rotateRight(-1164730618 ^ var1, 10) - -1673666315;
        }

        return this.id_3566;
    }

    public float maxY() {
        int var1 = 641489495;
        var1 = Integer.rotateLeft(var1 * -1602015227, 26) ^ 1798536604;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 6);
        int var2 = var1 ^ 1827418948;
        if ((var2 ^ var1) != 1827418948) {
            int var10000 = (1255172371 ^ var1) - -1037924248;
        }

        return this.id_8560;
    }

    public float maxX() {
        int var1 = 74615823;
        var1 = Integer.rotateLeft(var1 * 720695951, 23) ^ -1635496817;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 23);
        int var2 = var1 ^ -413807199;
        if ((var2 ^ var1) != -413807199) {
            int var10000 = (-483966546 ^ var1) + 1791058765;
        }

        return this.id_3559;
    }

    public float minY() {
        int var1 = 1007639199;
        var1 = Integer.rotateLeft(var1 * -216308009, 6) ^ 2077529159;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 26);
        int var2 = var1 ^ -1371182720;
        if ((var2 ^ var1) != -1371182720) {
            int var10000 = (-1840631009 ^ var1) + -1520720094;
        }

        return this.id_6899;
    }

    public float minX() {
        int var1 = -89463611;
        var1 = Integer.rotateLeft(var1 * 476375299, 18) ^ 1196163285;
        int var2 = var1 ^ -1937177684;
        if ((var2 ^ var1) != -1937177684) {
            int var10000 = (1982064489 ^ var1) - -1048367800;
        }

        return this.id_11618;
    }

    private static CallSite seewgq2pdniw02(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateLeft(var4 ^ ap78u2to ^ var1.hashCode() ^ var5 + b2t848f ^ var8 * -1285715655 ^ ap78u2to, 22) ^ b2t848f
                );
            }

            String[] var9 = gptokw44z36vg(new String(var7));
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

    private static String[] gptokw44z36vg(String var0) {
        return var0.split("\u0005\u0010", -1);
    }
}
