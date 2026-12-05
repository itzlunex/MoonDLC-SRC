package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public class Cls_101 implements Cls_546 {
    public final double id_2012;
    public final double id_0230;
    public final double id_2013;
    public final double id_2014;
    private static final int xkvwtmdqd = -1035324921;
    private static final int v0vjq0bq = -790203900;

    public Cls_101(double var1, double var3, double var5, double var7) {
        this.id_2012 = var1;
        this.id_0230 = var3;
        this.id_2013 = var5;
        this.id_2014 = var7;
    }



    private static CallSite ut8oo0u0t5d(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateLeft(var4 ^ xkvwtmdqd ^ var1.hashCode() ^ var5 + v0vjq0bq ^ var8 * 2009597767 ^ xkvwtmdqd, 14) ^ v0vjq0bq
                );
            }

            String[] var9 = ebdjzjhq(new String(var7));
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

    private float id_2015(float var1, float var2, float var3) {
        return 3.0F * (1.0F - var1) * (1.0F - var1) * var1 * var2 + 3.0F * (1.0F - var1) * var1 * var1 * var3 + var1 * var1 * var1;
    }

    @Override
    public float ease(float var1, float var2, float var3, float var4) {
        if (var4 <= 0.0F || var1 <= 0.0F) {
            return var2;
        }

        if (var1 >= var4) {
            return var2 + var3;
        }

        float var5 = var1 / var4;
        float var6 = this.id_2016((float)this.id_2012, (float)this.id_0230, var5);
        float var7 = this.id_2017(var6, (float)this.id_2013, (float)this.id_2014);
        return var2 + var3 * var7;
    }

    private static String[] ebdjzjhq(String var0) {
        return var0.split("\u0006\u001d", -1);
    }

    private float id_2017(float var1, float var2, float var3) {
        return 3.0F * (1.0F - var1) * (1.0F - var1) * var1 * var2 + 3.0F * (1.0F - var1) * var1 * var1 * var3 + var1 * var1 * var1;
    }

    private float id_2018(float var1, float var2, float var3) {
        return 3.0F * ((1.0F - var1) * (1.0F - 3.0F * var1) * var2 + (2.0F * var1 - 3.0F * var1 * var1) * var3) + 3.0F * var1 * var1;
    }

    private float id_2016(float var1, float var2, float var3) {
        float var4 = var3;
        byte var5 = 8;
        float var6 = 1.0E-5F;

        for (int var7 = 0; var7 < 8; var7++) {
            float var8 = this.id_2015(var4, var1, var2);
            float var9 = this.id_2018(var4, var1, var2);
            if (Math.abs(var8 - var3) < 1.0E-5F || Math.abs(var9) < 1.0E-6F) {
                break;
            }

            var4 -= (var8 - var3) / var9;
            var4 = Math.max(0.0F, Math.min(1.0F, var4));
        }

        return var4;
    }
}
