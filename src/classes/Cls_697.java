package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public class Cls_697 extends Cls_512 {
    private static final int xbk2mq9olork = -565346815;
    private static final int vzmxka4fd8s = 479492718;

    public Cls_697() {
    }

    public Cls_697(float var1) {
        super(var1);
    }



    @Override
    public float ease(float var1, float var2, float var3, float var4) {
        try {
            int var7 = 683053231;
            var7 = Integer.rotateLeft(var7 * 1703046131, 12) ^ -294548362;
            var7 = Float.floatToIntBits(var2) ^ var7;
            var7 = Integer.rotateLeft(Float.floatToIntBits(var3) ^ var7, 19);
            int var8 = var7 ^ -1873409629;
            if ((var8 ^ var7) != -1873409629) {
                int var10000 = (-1193240308 ^ var7) + -350516042;
            }

            if ((382 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var9) {
            throw null;
        }

        if (!Cls_834.id_0021()) {
            id_10334();
        }

        float var5 = id_5329(this);
        float var6;
        return var3 * (var6 = var1 / var4) * var6 * ((var5 + 1.0F) * var6 - var5) + var2;
    }

    private static float id_5329(Cls_697 var0) {
        int var1 = -1742583523;
        var1 = Integer.rotateLeft(var1 * 1624121977, 24) ^ -1407259487;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -1386557087;
        if ((var2 ^ var1) != -1386557087) {
            int var10000 = (897095804 ^ var1) - 183491471;
        }

        return var0.id_1007();
    }

    private static void id_10334() {
        int var0 = -1654196669;
        var0 = Integer.rotateLeft(var0 * 1551724437, 13) ^ 557440343;
        int var1 = var0 ^ -113690896;
        if ((var1 ^ var0) != -113690896) {
            int var10000 = (1683996851 ^ var0) - -556855718;
        }

        Cls_834.id_0022();
    }

    private static CallSite wsw0p8zkh(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ xbk2mq9olork ^ var1.hashCode()) + var5 + vzmxka4fd8s + var8 ^ xbk2mq9olork, 21) + vzmxka4fd8s
                );
            }

            String[] var9 = e3si1zjqj1t(new String(var7));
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

    private static String[] e3si1zjqj1t(String var0) {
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
