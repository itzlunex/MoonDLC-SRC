package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public class Cls_590 implements Cls_255<Cls_261> {
    public final BacktrackModule Cls_727;
    private static final int y3s5bvpcta = -181574206;
    private static final int jy05ale5x9r0 = -631840573;

    public Cls_590(BacktrackModule var1) {
        this.Cls_727 = var1;
    }



    @Override
    public int getPriority() {
        int var1 = -454976772;
        var1 = Integer.rotateLeft(var1 * 1077986515, 15) ^ -195770760;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 1682937444;
        if ((var2 ^ var1) != 1682937444) {
            int var10000 = (-2136077160 ^ var1) - 1405527347;
        }

        return -1753029704 - -1753029604;
    }

    public void onEvent(Cls_261 var1) {
        this.Cls_727.id_2586();
        if (this.Cls_727.id_4254.id_0172(this.Cls_727.id_4255)) {
            this.Cls_727.Cls_172(var1);
        } else {
            this.Cls_727.id_4336(var1);
        }
    }

    private static CallSite jt5k1zolv(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8]
                        ^ Integer.rotateLeft(var4 ^ y3s5bvpcta ^ var1.hashCode() ^ var5 + jy05ale5x9r0 ^ var8 * 583379855 ^ y3s5bvpcta, 27)
                        ^ jy05ale5x9r0
                );
            }

            String[] var9 = bw4jyb0los5lp(new String(var7));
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

    private static String[] bw4jyb0los5lp(String var0) {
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
