package us.m0vy.moondlc.m0vyguard;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public enum Cls_299 {
    id_2450,
    id_3499,
    id_3496;

    private static final Cls_299[] id_5569 = $values();
    private static final int id_5570 = -1269830214;
    private static final int id_5571 = -414422845;
    private static final int pdkwsituf = 1451708563;
    private static final int cnvpml913qi4 = -849821015;

    private static Cls_299[] $values() {
        int var0 = -529311509;
        var0 = Integer.rotateLeft(var0 * -1430467707, 8) ^ 2109979490;
        int var1 = var0 ^ -2084596310;
        if ((var1 ^ var0) != -2084596310) {
            int var10000 = (1674366273 ^ var0) - -267257189;
        }

        return new Cls_299[]{id_2450, id_3499, id_3496};
    }

    private static CallSite wvl41mayi8d8eo(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -1030181869;
            var15 = Integer.rotateLeft(var15 * 206563805, 12) ^ -157176881;
            var15 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var15;
            var15 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var15, 4);
            int var16 = var15 ^ 1146277367;
            if ((var16 ^ var15) != 1146277367) {
                int var10000 = (-2033557020 ^ var15) + 1456082382;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.reverse((var4 ^ id_5570 ^ var1.hashCode() ^ var5 + id_5571 + var8 * -884594269) + id_5570) ^ id_5571);
            }

            String[] var9 = ng9wrp6eracoh(new String(var7));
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

    private static CallSite zsae3pu7slfnam(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8]
                        ^ Integer.rotateLeft(var4 ^ pdkwsituf ^ var1.hashCode() ^ var5 + cnvpml913qi4 ^ var8 * -1186511481 ^ pdkwsituf, 21)
                        ^ cnvpml913qi4
                );
            }

            String[] var9 = i6f3jwsp4(new String(var7));
            int var10 = Integer.parseInt(var9[3]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[2], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[1], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[1], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }

    private static String[] ng9wrp6eracoh(String var0) {
        int var1 = -362142195;
        var1 = Integer.rotateLeft(var1 * 1795151845, 4) ^ 9087934;
        int var2 = var1 ^ 1419693351;
        if ((var2 ^ var1) != 1419693351) {
            int var10000 = (-1091245270 ^ var1) + -222005429;
        }

        return var0.split("\u0002\u001d", -1);
    }

    private static String[] i6f3jwsp4(String var0) {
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
