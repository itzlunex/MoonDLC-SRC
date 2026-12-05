package us.m0vy.moondlc.m0vyguard;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public enum Cls_294 {
    id_5517(-2),
    id_5518(0),
    id_5519(2),
    id_3497(5),
    id_5520(4),
    id_5521(6);

    private final int id_5522;
    private static final Cls_294[] id_5523 = $values();
    private static final int WingsModule = 1440238039;
    private static final int id_5524 = -384025987;
    private static final int v4axp2esq3eti = 1146933114;
    private static final int jrincoe = 1747834239;

    Cls_294(int var3) {
        this.id_5522 = var3;
    }

    public int getPriority() {
        int var1 = id_3903.id_5525(1514709073);
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 13);
        int var2 = var1 ^ -2014040900;
        if ((var2 ^ var1) != -2014040900) {
            int var10000 = Integer.rotateLeft(-574845715 ^ var1, 14) - -567103506;
            var10000 = (int)(2237764342266522447L ^ var1 ^ -5129455827115469875L);
        }

        return this.id_5522;
    }

    private static Cls_294[] $values() {
        int var0 = id_3903.id_5525(986175872);
        int var1 = var0 ^ -1657127541;
        if ((var1 ^ var0) != -1657127541) {
            int var10000 = Integer.rotateRight(-1476533237 ^ var0, 7) + 1545354384;
        }

        Cls_294[] var2 = new Cls_294[2133766277 - 2133766271];
        var2[0] = id_5517;
        var2[1] = id_5518;
        var2[2] = id_5519;
        var2[3] = id_3497;
        var2[4] = id_5520;
        var2[5] = id_5521;
        return var2;
    }

    private static CallSite j3rvjw94w8acs2(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -1674386555;
            var15 = Integer.rotateLeft(var15 * 101188435, 13) ^ 1279332134;
            var15 = Integer.rotateLeft((var2 != null ? System.identityHashCode(var2) : 0) ^ var15, 5);
            var15 = Integer.rotateRight((var3 != null ? System.identityHashCode(var3) : 0) ^ var15, 20);
            int var16 = var15 ^ 1684020143;
            if ((var16 ^ var15) != 1684020143) {
                int var10000 = (-128780246 ^ var15) + 140401373;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateLeft(var4 ^ WingsModule ^ var1.hashCode() ^ var5 + id_5524 ^ var8 * -1983976679 ^ WingsModule, 27) ^ id_5524);
            }

            String[] var9 = rnu6uuwuf(new String(var7));
            int var10 = Integer.parseInt(var9[2]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[0], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[3], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[3], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var17) {
            throw new BootstrapMethodError(var17);
        }
    }

    private static String[] pb4l77s21k3b(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static String[] rnu6uuwuf(String var0) {
        int var1 = -1665093154;
        var1 = Integer.rotateLeft(var1 * -924820347, 6) ^ 1007112757;
        int var2 = var1 ^ -768354336;
        if ((var2 ^ var1) != -768354336) {
            int var10000 = (1324574270 ^ var1) - 2016174871;
        }

        return var0.split("\u0001\u001a", -1);
    }

    private static CallSite htvpxgsll(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ v4axp2esq3eti ^ var1.hashCode()) + var5 + jrincoe + var8 ^ v4axp2esq3eti, 27) + jrincoe
                );
            }

            String[] var9 = pb4l77s21k3b(new String(var7));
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
