package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public class Cls_741 extends Cls_175 {
    private static final int iubistvh78 = -270778178;
    private static final int ksmoqvbv = 135755610;

    public Cls_741() {
    }

    public Cls_741(float var1) {
        super(var1);
    }



    private static String[] z5wx8hfus7g(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    @Override
    public float ease(float var1, float var2, float var3, float var4) {
        float var5 = this.id_2668();
        float var6;
        float var7;
        float var8;
        float var9;
        return (var6 = var1 / (var4 / 2.0F)) < 1.0F
            ? var3 / 2.0F * (var6 * var6 * (((var8 = var5 * 1.525F) + 1.0F) * var6 - var8)) + var2
            : var3 / 2.0F * ((var7 = var6 - 2.0F) * var7 * (((var9 = var5 * 1.525F) + 1.0F) * var7 + var9) + 2.0F) + var2;
    }

    private static CallSite qivcy3f8k(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateLeft(var4 ^ iubistvh78 ^ var1.hashCode() ^ var5 + ksmoqvbv ^ var8 * 1984061589 ^ iubistvh78, 8) ^ ksmoqvbv
                );
            }

            String[] var9 = z5wx8hfus7g(new String(var7));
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
}
