package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public class Cls_167 implements Cls_086 {
    public final double id_3161;
    public final double Cls_714;
    public final double id_3060;
    public final double id_3162;
    private static final int ae9zhc9mw = -457720295;
    private static final int nzze0t0dbxh = -1577054616;

    public Cls_167(double var1, double var3, double var5, double var7) {
        this.id_3161 = var1;
        this.Cls_714 = var3;
        this.id_3060 = var5;
        this.id_3162 = var7;
    }



    private static String[] cjeq98ae0z4ry(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static CallSite l25jq03o89p(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ ae9zhc9mw ^ var1.hashCode() ^ var5 + nzze0t0dbxh + var8 * 1286867581) + ae9zhc9mw) ^ nzze0t0dbxh
                );
            }

            String[] var9 = cjeq98ae0z4ry(new String(var7));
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

    private float id_3163(float var1, float var2, float var3) {
        float var4 = 1.0F - var1;
        return 3.0F * var4 * var4 * var1 * var2 + 3.0F * var4 * var1 * var1 * var3 + var1 * var1 * var1;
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
        float var6 = this.id_3164((float)this.id_3161, (float)this.Cls_714, var5);
        return var2 + var3 * this.id_3163(var6, (float)this.id_3060, (float)this.id_3162);
    }

    private float id_3165(float var1, float var2, float var3) {
        float var4 = 1.0F - var1;
        return 3.0F * var4 * var4 * var2 + 6.0F * var4 * var1 * (var3 - var2) + 3.0F * var1 * var1 * (1.0F - var3);
    }

    private float id_3164(float var1, float var2, float var3) {
        float var4 = var3;

        for (int var5 = 0; var5 < 8; var5++) {
            float var6 = this.id_3163(var4, var1, var2);
            float var7 = this.id_3165(var4, var1, var2);
            if (Math.abs(var6 - var3) < 1.0E-5F || Math.abs(var7) < 1.0E-6F) {
                break;
            }

            var4 = Math.max(0.0F, Math.min(1.0F, var4 - (var6 - var3) / var7));
        }

        return var4;
    }
}
