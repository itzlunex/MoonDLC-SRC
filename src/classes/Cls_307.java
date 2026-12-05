package us.m0vy.moondlc.m0vyguard;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public enum Cls_307 {
    id_4456,
    id_4486,
    id_4485;

    private static final Cls_307[] id_5423 = $values();
    private static final int id_5679 = 1203047947;
    private static final int id_5680 = 1581808792;
    private static final int barxgt3wu8 = 162397690;
    private static final int mblj8bk1 = 920107182;

    private static Cls_307[] $values() {
        int var0 = 1038877201;
        var0 = Integer.rotateLeft(var0 * 1137633255, 15) ^ 2046596014;
        int var1 = var0 ^ 386777851;
        if ((var1 ^ var0) != 386777851) {
            int var10000 = (719438058 ^ var0) + 488314637;
        }

        return new Cls_307[]{id_4456, id_4486, id_4485};
    }

    private static String[] tkm53ktlgx(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static CallSite gg9wo7adlkomu(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ barxgt3wu8 ^ var1.hashCode() ^ var5 + mblj8bk1 + var8 * -1430937915) + barxgt3wu8) ^ mblj8bk1
                );
            }

            String[] var9 = tkm53ktlgx(new String(var7));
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

    private static CallSite u9o8qb8z0dy7(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 840196613;
            var15 = Integer.rotateLeft(var15 * 2131530527, 26) ^ -1919189350;
            var15 = (var2 != null ? System.identityHashCode(var2) : 0) ^ var15;
            var15 = Integer.rotateRight(var5 ^ var15, 24);
            int var16 = var15 ^ 1442893968;
            if ((var16 ^ var15) != 1442893968) {
                int var10000 = (1679078037 ^ var15) - -758775120;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.reverse((var4 ^ id_5679 ^ var1.hashCode() ^ var5 + id_5680 + var8 * -2133194667) + id_5679) ^ id_5680);
            }

            String[] var9 = r76tm54jsc(new String(var7));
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

    private static String[] r76tm54jsc(String var0) {
        int var5 = -1784049621;
        var5 = Integer.rotateLeft(var5 * -1140061025, 26) ^ -452579636;
        int var6 = var5 ^ 1585995284;
        if ((var6 ^ var5) != 1585995284) {
            int var10000 = (-886976961 ^ var5) + -41211978;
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
}
