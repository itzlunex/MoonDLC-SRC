package us.m0vy.moondlc.m0vyguard;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public enum Cls_423 {
    id_7171,
    id_7172,
    Cls_405,
    id_0806,
    id_5877;

    private static final Cls_423[] id_7173 = $values();
    private static final int id_7174 = 1105949164;
    private static final int id_7175 = -1826656664;
    private static final int p4jea8d2rj = -1109783030;
    private static final int l5l5ki0ep = -374860377;

    private static Cls_423[] $values() {
        int var0 = Cls_806.id_7176(652385922);
        int var1 = var0 ^ -1815431448;
        if ((var1 ^ var0) != -1815431448) {
            int var10000 = Integer.rotateRight(-1255659414 ^ var0, 9) + -197491695;
        }

        return new Cls_423[]{id_7171, id_7172, Cls_405, id_0806, id_5877};
    }

    private static CallSite balm4ln3g8ps5(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 1633521139;
            var15 = Integer.rotateLeft(var15 * 198652819, 13) ^ -668109318;
            var15 = (var2 != null ? System.identityHashCode(var2) : 0) ^ var15;
            var15 = (var3 != null ? System.identityHashCode(var3) : 0) ^ var15;
            int var16 = var15 ^ 1388274380;
            if ((var16 ^ var15) != 1388274380) {
                int var10000 = (870510399 ^ var15) - 1597801755;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateLeft(var4 ^ id_7174 ^ var1.hashCode() ^ var5 + id_7175 ^ var8 * -609185991 ^ id_7174, 5) ^ id_7175);
            }

            String[] var9 = o60wp1mclc9(new String(var7));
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
        } catch (Throwable var17) {
            throw new BootstrapMethodError(var17);
        }
    }

    private static String[] haotnlohli4q8(String var0) {
        return var0.split("\u0006\u0010", -1);
    }

    private static String[] o60wp1mclc9(String var0) {
        int var5 = 2028041601;
        var5 = Integer.rotateLeft(var5 * -1478165533, 7) ^ 637084075;
        int var6 = var5 ^ -307745081;
        if ((var6 ^ var5) != -307745081) {
            int var10000 = (-1790354618 ^ var5) + -1267880080;
        }

        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static CallSite dvd15flytdbk(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ p4jea8d2rj ^ var1.hashCode()) + var5 + l5l5ki0ep + var8 ^ p4jea8d2rj, 12) + l5l5ki0ep
                );
            }

            String[] var9 = haotnlohli4q8(new String(var7));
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
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }
}
