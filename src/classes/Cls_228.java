package us.m0vy.moondlc.m0vyguard;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public enum Cls_228 {
    id_4674,
    id_4675,
    id_4676;

    private static final Cls_228[] id_4677 = $values();
    private static final int id_4678 = 945525437;
    private static final int id_4679 = -1579812854;
    private static final int iqjzx3s8 = -1901284024;
    private static final int f2qry0xat7q = -36301156;

    private static Cls_228[] $values() {
        int var0 = 1227054591;
        var0 = Integer.rotateLeft(var0 * -600435767, 10) ^ -2001143127;
        int var1 = var0 ^ 570920456;
        if ((var1 ^ var0) != 570920456) {
            int var10000 = (1797575671 ^ var0) - -850611675;
        }

        return new Cls_228[]{id_4674, id_4675, id_4676};
    }

    private static CallSite qh5ua788s0(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 1074000391;
            var15 = Integer.rotateLeft(var15 * 1519652573, 27) ^ 647113159;
            var15 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var15;
            var15 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var15, 6);
            int var16 = var15 ^ 1540182205;
            if ((var16 ^ var15) != 1540182205) {
                int var10000 = (466526906 ^ var15) - -609815619;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateLeft(var4 ^ id_4678 ^ var1.hashCode() ^ var5 + id_4679 ^ var8 * 357642293 ^ id_4678, 14) ^ id_4679);
            }

            String[] var9 = lhjbssmr929(new String(var7));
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
        } catch (Throwable var17) {
            throw new BootstrapMethodError(var17);
        }
    }

    private static String[] lhjbssmr929(String var0) {
        int var5 = 1540115504;
        var5 = Integer.rotateLeft(var5 * -1106528333, 9) ^ -227495179;
        var5 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var5;
        int var6 = var5 ^ 1503777561;
        if ((var6 ^ var5) != 1503777561) {
            int var10000 = (40738601 ^ var5) - -188029992;
        }

        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static CallSite wszmzy4nxwixl(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ iqjzx3s8 ^ var1.hashCode()) + var5 + f2qry0xat7q + var8 ^ iqjzx3s8, 4) + f2qry0xat7q
                );
            }

            String[] var9 = f35mayphq10ye(new String(var7));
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

    private static String[] f35mayphq10ye(String var0) {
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
