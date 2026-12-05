package us.m0vy.moondlc.m0vyguard;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public enum Cls_240 {
    id_0652,
    id_0651,
    id_0653;

    private static final Cls_240[] Cls_221 = $values();
    private static final int id_1100 = 786241860;
    private static final int id_4934 = 326727770;
    private static final int vuegfex = -141968099;
    private static final int cw45x0hwot = -1169310567;

    private static Cls_240[] $values() {
        int var0 = id_3564.BoatTpModule(1737610363);
        int var1 = var0 ^ 534940545;
        if ((var1 ^ var0) != 534940545) {
            int var10000 = (Integer.rotateRight(2020827130 ^ var0, 18) + -1705623935) * 2020827131;
        }

        return new Cls_240[]{id_0652, id_0651, id_0653};
    }

    private static String[] se8m32zcnyaxjf(String var0) {
        int var1 = id_3564.BoatTpModule(566950710);
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -58735189;
        if ((var2 ^ var1) != -58735189) {
            int var10000 = (Integer.rotateLeft(-575324515 ^ var1, 14) - -581946306) * -575324515;
            var10000 = (int)(2235914757550173007L ^ var1 ^ -2580418438023769122L);
        }

        return var0.split("\u0001\u001e", -1);
    }

    private static CallSite vs5228qtihh(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateLeft(var4 ^ vuegfex ^ var1.hashCode() ^ var5 + cw45x0hwot ^ var8 * 1313582783 ^ vuegfex, 28) ^ cw45x0hwot
                );
            }

            String[] var9 = iy7dm0enqwvee(new String(var7));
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

    private static CallSite zocc1x7bi0yd5v(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -1473075320;
            var15 = Integer.rotateLeft(var15 * 174759131, 21) ^ 251944066;
            var15 = (var2 != null ? System.identityHashCode(var2) : 0) ^ var15;
            var15 = Integer.rotateLeft(var4 ^ var15, 18);
            int var16 = var15 ^ -1973626096;
            if ((var16 ^ var15) != -1973626096) {
                int var10000 = (577666200 ^ var15) + -1160484963;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.reverse((var4 ^ id_1100 ^ var1.hashCode() ^ var5 + id_4934 + var8 * -1642811501) + id_1100) ^ id_4934);
            }

            String[] var9 = se8m32zcnyaxjf(new String(var7));
            int var10 = Integer.parseInt(var9[0]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[3], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[2], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[2], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var17) {
            throw new BootstrapMethodError(var17);
        }
    }

    private static String[] iy7dm0enqwvee(String var0) {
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
