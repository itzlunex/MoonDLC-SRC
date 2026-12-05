package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public class Cls_044 extends Cls_512 {
    private static final int llli0t88b = -8325708;
    private static final int nnbh6gw5r = 281244429;

    public Cls_044() {
    }

    public Cls_044(float var1) {
        super(var1);
    }



    @Override
    public float ease(float var1, float var2, float var3, float var4) {
        int var7 = 475571616;
        var7 = Integer.rotateLeft(var7 * -403545017, 9) ^ 1897217712;
        var7 = System.identityHashCode(this) ^ var7;
        var7 = Integer.rotateLeft(Float.floatToIntBits(var3) ^ var7, 19);
        int var8 = var7 ^ -1486642508;
        if ((var8 ^ var7) != -1486642508) {
            int var10000 = (-1153759468 ^ var7) - -297337930;
        }

        float var5 = this.id_1007();
        float var6;
        return var3 * ((var6 = var1 / var4 - 1.0F) * var6 * ((var5 + 1.0F) * var6 + var5) + 1.0F) + var2;
    }

    private static CallSite g8zpoejus5c(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ llli0t88b ^ var1.hashCode()) + var5 + nnbh6gw5r + var8 ^ llli0t88b, 8) + nnbh6gw5r);
            }

            String[] var9 = y4hy2jxwgayt(new String(var7));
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

    private static String[] y4hy2jxwgayt(String var0) {
        return var0.split("\u0005\u000e", -1);
    }
}
