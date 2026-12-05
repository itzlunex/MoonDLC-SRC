package us.m0vy.moondlc.m0vyguard;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public enum Cls_385 {
    id_6679,
    id_1220,
    id_1640;

    private static final Cls_385[] id_6680 = $values();
    private static final int id_6681 = 134494482;
    private static final int id_6682 = 360753231;
    private static final int gxkwgfxb = -1493774390;
    private static final int qtbscf98 = 997954980;

    private static Cls_385[] $values() {
        int var0 = -1591149495;
        var0 = Integer.rotateLeft(var0 * -466498887, 27) ^ -163040474;
        int var1 = var0 ^ 1181794089;
        if ((var1 ^ var0) != 1181794089) {
            int var10000 = (-413645984 ^ var0) - 1519152679;
        }

        return new Cls_385[]{id_6679, id_1220, id_1640};
    }

    private static CallSite as9h091sarw8wd(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ gxkwgfxb ^ var1.hashCode() ^ var5 + qtbscf98 + var8 * 1474282671) + gxkwgfxb) ^ qtbscf98
                );
            }

            String[] var9 = q4n70qcv(new String(var7));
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

    private static String[] lhtxpigx53q(String var0) {
        int var1 = 1035035717;
        var1 = Integer.rotateLeft(var1 * -817541797, 10) ^ 2101207144;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -1206980433;
        if ((var2 ^ var1) != -1206980433) {
            int var10000 = (-2051042070 ^ var1) + -183135340;
        }

        return var0.split("\u0007\u001a", -1);
    }

    private static CallSite duw7x8r573(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 1457505423;
            var15 = Integer.rotateLeft(var15 * 1250364981, 26) ^ -954644924;
            var15 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var15, 18);
            var15 = Integer.rotateLeft((var2 != null ? System.identityHashCode(var2) : 0) ^ var15, 10);
            int var16 = var15 ^ 354283936;
            if ((var16 ^ var15) != 354283936) {
                int var10000 = (1136801071 ^ var15) - -144579542;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateLeft(var4 ^ id_6681 ^ var1.hashCode() ^ var5 + id_6682 ^ var8 * 1296544229 ^ id_6681, 21) ^ id_6682);
            }

            String[] var9 = lhtxpigx53q(new String(var7));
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

    private static String[] q4n70qcv(String var0) {
        return var0.split("\u0003\u0014", -1);
    }
}
