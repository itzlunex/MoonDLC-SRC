package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public final class Cls_346 {
    public final float id_6133;
    public final float id_3944;
    public final float id_6134;
    public final float Cls_743;
    public final long id_6135;
    private static final int h9hjgqz = -249192471;
    private static final int y23nxyg = 402473540;

    public Cls_346(float var1, float var2, float var3, float var4, long var5) {
        this.id_6133 = var1;
        this.id_3944 = var2;
        this.id_6134 = var3;
        this.Cls_743 = var4;
        this.id_6135 = var5;
    }



    public float id_6136(long var1) {
        int var3 = id_5356.id_6137(-1488992657);
        var3 = Integer.rotateRight(System.identityHashCode(this) ^ var3, 2);
        var3 = Integer.rotateRight((int)var1 ^ var3, 26);
        int var4 = var3 ^ 1992609703;
        if ((var4 ^ var3) != 1992609703) {
            int var10000 = Integer.rotateLeft(-772077112 ^ var3, 13) + 1908657779;
        }

        return (float)(var1 - this.id_6135) / this.Cls_743;
    }

    private static CallSite ersimudm8vc9bn(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ h9hjgqz ^ var1.hashCode()) + var5 + y23nxyg + var8 ^ h9hjgqz, 17) + y23nxyg);
            }

            String[] var9 = pyr1nica(new String(var7));
            int var10 = Integer.parseInt(var9[1]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[0], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[4], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[4], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }

    private static String[] pyr1nica(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }
}
