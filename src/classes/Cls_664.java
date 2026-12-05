package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public final class Cls_664 {
    public final float id_2075;
    public final float id_2077;
    public final float id_2076;
    public final float id_10002;
    private static final int d2tnh9ksmapv = 865777618;
    private static final int w02mh1ke = 1844127488;

    public Cls_664(float minX, float minY, float maxX, float maxY) {
        this.id_2075 = minX;
        this.id_2077 = minY;
        this.id_2076 = maxX;
        this.id_10002 = maxY;
    }



    @Override
    public final boolean equals(Object var1) {
        int var2 = -470726848;
        var2 = Integer.rotateLeft(var2 * 1876685227, 21) ^ -961511519;
        var2 = Integer.rotateLeft(System.identityHashCode(this) ^ var2, 22);
        int var3 = var2 ^ 1675417475;
        if ((var3 ^ var2) != 1675417475) {
            int var10000 = (-2144497469 ^ var2) - -43865080;
        }

        if (this == var1) return true;
        if (!(var1 instanceof Cls_664 that)) return false;
        return java.util.Objects.equals(this.id_2075, that.id_2075) && java.util.Objects.equals(this.id_2077, that.id_2077) && java.util.Objects.equals(this.id_2076, that.id_2076) && java.util.Objects.equals(this.id_10002, that.id_10002);
    }

    @Override
    public final String toString() {
        int var1 = 1252972521;
        var1 = Integer.rotateLeft(var1 * -1342079005, 13) ^ 1667379753;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 2);
        int var2 = var1 ^ -2029899873;
        if ((var2 ^ var1) != -2029899873) {
            int var10000 = (-844302218 ^ var1) + 629373142;
        }

        return "Cls_664[" + "id_2075=" + this.id_2075 + ", " + "id_2077=" + this.id_2077 + ", " + "id_2076=" + this.id_2076 + ", " + "id_10002=" + this.id_10002 + "]";
    }

    @Override
    public final int hashCode() {
        int var1 = 439441594;
        var1 = Integer.rotateLeft(var1 * 1846286435, 13) ^ -662580791;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 10);
        int var2 = var1 ^ 644710514;
        if ((var2 ^ var1) != 644710514) {
            int var10000 = (1012717768 ^ var1) - 1304051396;
        }

        return java.util.Objects.hash(this.id_2075, this.id_2077, this.id_2076, this.id_10002);
    }

    public float maxY() {
        int var1 = -2077858815;
        var1 = Integer.rotateLeft(var1 * 1941336209, 8) ^ -1449479756;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 13);
        int var2 = var1 ^ 413517258;
        if ((var2 ^ var1) != 413517258) {
            int var10000 = (-1669094965 ^ var1) - 633553344;
        }

        return this.id_10002;
    }

    public float maxX() {
        int var1 = -1964984455;
        var1 = Integer.rotateLeft(var1 * -1129506307, 15) ^ 1043636843;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -290014308;
        if ((var2 ^ var1) != -290014308) {
            int var10000 = (1683360997 ^ var1) - 1385752932;
        }

        return this.id_2076;
    }

    public float minY() {
        int var1 = 196919360;
        var1 = Integer.rotateLeft(var1 * -1363423591, 28) ^ 2126536787;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 814246562;
        if ((var2 ^ var1) != 814246562) {
            int var10000 = (993307362 ^ var1) + 349674327;
        }

        return this.id_2077;
    }

    public float minX() {
        int var1 = -732636074;
        var1 = Integer.rotateLeft(var1 * -257061649, 7) ^ 106541172;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 4);
        int var2 = var1 ^ -1282595185;
        if ((var2 ^ var1) != -1282595185) {
            int var10000 = (1742338777 ^ var1) - 1660710695;
        }

        return this.id_2075;
    }

    private static CallSite bc0fa93mah7(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ d2tnh9ksmapv ^ var1.hashCode()) + var5 + w02mh1ke + var8 ^ d2tnh9ksmapv, 20) + w02mh1ke
                );
            }

            String[] var9 = yetggms8imy(new String(var7));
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

    private static String[] yetggms8imy(String var0) {
        return var0.split("\u0001\u0010", -1);
    }
}
