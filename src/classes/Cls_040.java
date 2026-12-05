package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public class Cls_040 extends Cls_707 {
    private static final int ld1puw64ym = 1408773003;
    private static final int loes5jkb42a = 954882640;

    public Cls_040(float var1, float var2) {
        super(var1, var2);
    }

    public Cls_040() {
    }



    private static String[] lrw46tx3e50ht(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    @Override
    public float ease(float var1, float var2, float var3, float var4) {
        float var5 = this.id_0991();
        float var6 = this.id_0992();
        if (var1 == 0.0F) {
            return var2;
        }

        if ((var1 = var1 / (var4 / 2.0F)) == 2.0F) {
            return var2 + var3;
        }

        if (var6 == 0.0F) {
            var6 = var4 * 0.45000002F;
        }

        float var7 = 0.0F;
        if (var5 < Math.abs(var3)) {
            var5 = var3;
            var7 = var6 / 4.0F;
        } else {
            var7 = var6 / 6.2831855F * (float)Math.asin(var3 / var5);
        }

        return var1 < 1.0F
            ? -0.5F * (var5 * (float)Math.pow(2.0, 10.0F * --var1) * (float)Cls_478.id_0256((var1 * var4 - var7) * 6.283185307179586 / var6)) + var2
            : var5 * (float)Math.pow(2.0, -10.0F * --var1) * (float)Cls_478.id_0256((var1 * var4 - var7) * 6.283185307179586 / var6) * 0.5F + var3 + var2;
    }

    private static CallSite fvdnwpjo(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ ld1puw64ym ^ var1.hashCode() ^ var5 + loes5jkb42a + var8 * 1745711317) + ld1puw64ym) ^ loes5jkb42a
                );
            }

            String[] var9 = lrw46tx3e50ht(new String(var7));
            int var10 = Integer.parseInt(var9[3]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[1], var11);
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
