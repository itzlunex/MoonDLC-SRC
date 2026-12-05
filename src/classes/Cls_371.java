package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public class Cls_371 extends Cls_723 {
    private static final int xs0djeks9v665 = -285250508;
    private static final int y6o1ab7bsy = -288223043;

    public Cls_371(float var1, float var2) {
        super(var1, var2);
    }

    public Cls_371() {
    }



    private static CallSite bx42bev7lsh1(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8]
                        ^ Integer.rotateLeft(var4 ^ xs0djeks9v665 ^ var1.hashCode() ^ var5 + y6o1ab7bsy ^ var8 * 1282883731 ^ xs0djeks9v665, 22)
                        ^ y6o1ab7bsy
                );
            }

            String[] var9 = jfafntda(new String(var7));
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

    private static String[] jfafntda(String var0) {
        return var0.split("\u0006\u000f", -1);
    }

    @Override
    public float ease(float var1, float var2, float var3, float var4) {
        float var5 = this.id_4724();
        float var6 = this.id_1002();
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

        return var5 * (float)Math.pow(2.0, -10.0F * var1) * (float)id_1757.Cls_026((var1 * var4 - var7) * 6.283185307179586 / var6) + var3 + var2;
    }
}
