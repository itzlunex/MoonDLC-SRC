package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.ArrayList;
import java.util.List;

public final class Cls_232 {
    public static List id_4777 = new java.util.concurrent.CopyOnWriteArrayList<>();
    private static final int id_4778 = 1054615740;
    private static final int id_4779 = -13339319;
    private static final int id_0191 = 2096099105;
    private static final int DashTrailModule = 784824512;
    private static final int oh37vwqh86x = 1218883849;
    private static final int gzk7yxfytgkt = 1475256611;

    private Cls_232() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }



    private static String id_4780(String var0, int var1, int var2, int var3) {
        int var6 = 1454030509;
        var6 = Integer.rotateLeft(var6 * -1496185413, 28) ^ -127546615;
        var6 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var6;
        var6 = Integer.rotateRight(var1 ^ var6, 19);
        int var7 = var6 ^ 175974857;
        if ((var7 ^ var6) != 175974857) {
            int var10000 = (1557632868 ^ var6) + -1108835796;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft(var1 ^ var3 ^ -341654297 ^ var2 ^ var5 * -757630073 ^ id_4778, 10) ^ id_4779);
        }

        return new String(var4);
    }

    private static CallSite id_4781(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -601113873;
            var15 = Integer.rotateLeft(var15 * 1533581149, 22) ^ 1572486655;
            var15 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var15, 19);
            var15 = Integer.rotateLeft((var2 != null ? System.identityHashCode(var2) : 0) ^ var15, 15);
            int var16 = var15 ^ 197765589;
            if ((var16 ^ var15) != 197765589) {
                int var10000 = (-673049798 ^ var15) - 1814209292;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.reverse((var4 ^ id_0191 ^ var1.hashCode() ^ var5 + DashTrailModule + var8 * -500795811) + id_0191) ^ DashTrailModule);
            }

            String[] var9 = id_4782(new String(var7));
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

    private static CallSite d227fimoy2(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8]
                        ^ Integer.rotateLeft(var4 ^ oh37vwqh86x ^ var1.hashCode() ^ var5 + gzk7yxfytgkt ^ var8 * -1718276591 ^ oh37vwqh86x, 8)
                        ^ gzk7yxfytgkt
                );
            }

            String[] var9 = zyuh46nulp(new String(var7));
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
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }

    private static String[] id_4782(String var0) {
        int var1 = 1631209814;
        var1 = Integer.rotateLeft(var1 * -304615461, 6) ^ -2063139450;
        int var2 = var1 ^ -818995949;
        if ((var2 ^ var1) != -818995949) {
            int var10000 = (-1374333883 ^ var1) + 872350390;
        }

        return var0.split("\u0002\u001d", -1);
    }

    private static String[] zyuh46nulp(String var0) {
        return var0.split("\u0001\u000e", -1);
    }
}
