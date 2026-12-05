package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public class Cls_186 extends Cls_512 {
    private static final int id_3567 = -937144095;
    private static final int id_3568 = 1103158018;
    private static final int qd5ec22dm9 = 1954547370;
    private static final int kg18wwk97cqc = 360872689;

    public Cls_186() {
    }

    public Cls_186(float var1) {
        super(var1);
    }



    @Override
    public float ease(float var1, float var2, float var3, float var4) {
        int var10 = id_3569.id_3570(-2025134884);
        var10 = Integer.rotateLeft(System.identityHashCode(this) ^ var10, 12);
        var10 = Float.floatToIntBits(var1) ^ var10;
        int var11 = var10 ^ 1295588542;
        if ((var11 ^ var10) != 1295588542) {
            int var10000 = Integer.rotateRight(-898369438 ^ var10, 12) + -2006404327;
        }

        float var5 = this.id_1007();
        float var6;
        float var7;
        float var8;
        float var9;
        return (var6 = var1 / (var4 / 2.0F)) < 1.0F
            ? var3 / 2.0F * (var6 * var6 * (((var8 = var5 * Float.intBitsToFloat(254509162 + 815248073)) + 1.0F) * var6 - var8)) + var2
            : var3 / 2.0F * ((var7 = var6 - 2.0F) * var7 * (((var9 = var5 * Float.intBitsToFloat(166828673 ^ 909289906)) + 1.0F) * var7 + var9) + 2.0F) + var2;
    }

    private static CallSite fxalmi2z5e(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ qd5ec22dm9 ^ var1.hashCode() ^ var5 + kg18wwk97cqc + var8 * -573319191) + qd5ec22dm9) ^ kg18wwk97cqc
                );
            }

            String[] var9 = lrzv4zal(new String(var7));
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

    private static String[] lrzv4zal(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static String[] id_3571(String var0) {
        int var5 = -1568070930;
        var5 = Integer.rotateLeft(var5 * -180941615, 18) ^ -832804144;
        int var6 = var5 ^ 1628196963;
        if ((var6 ^ var5) != 1628196963) {
            int var10000 = (-1014664563 ^ var5) - -2035542480;
        }

        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static CallSite id_3572(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -1921372385;
            var15 = Integer.rotateLeft(var15 * 1941898053, 26) ^ 1866759454;
            var15 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var15;
            var15 = (var2 != null ? System.identityHashCode(var2) : 0) ^ var15;
            int var16 = var15 ^ -1709563588;
            if ((var16 ^ var15) != -1709563588) {
                int var10000 = (392171043 ^ var15) + 2087106978;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateLeft(var4 ^ id_3567 ^ var1.hashCode() ^ var5 + id_3568 ^ var8 * -2010664207 ^ id_3567, 17) ^ id_3568);
            }

            String[] var9 = id_3571(new String(var7));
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
        } catch (Throwable var17) {
            throw new BootstrapMethodError(var17);
        }
    }
}
