package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public class Cls_253 extends Cls_707 {
    private static final int btzbhtnbbk1t = 146907339;
    private static final int obxw2gxz = 317448471;

    public Cls_253(float var1, float var2) {
        super(var1, var2);
    }

    public Cls_253() {
    }



    private static CallSite i2l2zix8lcp1v4(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ btzbhtnbbk1t ^ var1.hashCode()) + var5 + obxw2gxz + var8 ^ btzbhtnbbk1t, 10) + obxw2gxz
                );
            }

            String[] var9 = quv0dr4wx(new String(var7));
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

    private static String[] quv0dr4wx(String var0) {
        return var0.split("\u0002\u001a", -1);
    }

    @Override
    public float ease(float var1, float var2, float var3, float var4) {
        float var5 = this.id_0991();
        float var6 = this.id_0992();
        if (var1 == 0.0F) {
            return var2;
        }

        if ((var1 = var1 / var4) == 1.0F) {
            return var2 + var3;
        }

        if (var6 == 0.0F) {
            var6 = var4 * 0.3F;
        }

        float var7 = 0.0F;
        if (var5 < Math.abs(var3)) {
            var5 = var3;
            var7 = var6 / 4.0F;
        } else {
            var7 = var6 / 6.2831855F * (float)Math.asin(var3 / var5);
        }

        return var5 * (float)Math.pow(2.0, -10.0F * var1) * (float)Cls_478.id_0256((var1 * var4 - var7) * 6.283185307179586 / var6) + var3 + var2;
    }
}
