package us.m0vy.moondlc.m0vyguard;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public enum ModuleCategory {
    id_2772,
    id_2773,
    Cls_213,
    id_2774,
    id_2775,
    OTHER;

    private static final ModuleCategory[] Cls_699 = $values();
    private static final int id_2309 = -705143327;
    private static final int id_2776 = -396213542;
    private static final int oblc1d6ic = 1285451938;
    private static final int hnbx9dhvf = 1348940182;

    private static ModuleCategory[] $values() {
        int var0 = -1417348867;
        var0 = Integer.rotateLeft(var0 * 1864787917, 23) ^ -38472508;
        int var1 = var0 ^ -200132516;
        if ((var1 ^ var0) != -200132516) {
            int var10000 = (1603715233 ^ var0) + 400129193;
        }

        return new ModuleCategory[]{id_2772, id_2773, Cls_213, id_2774, id_2775};
    }

    private static CallSite utqt588o(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ oblc1d6ic ^ var1.hashCode() ^ var5 + hnbx9dhvf + var8 * -1769900765) + oblc1d6ic) ^ hnbx9dhvf
                );
            }

            String[] var9 = lvmb35xcvjgmf(new String(var7));
            int var10 = Integer.parseInt(var9[3]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[2], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[1], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[1], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }

    private static String[] lvmb35xcvjgmf(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static CallSite ept1wdzv1gckp(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -1181818442;
            var15 = Integer.rotateLeft(var15 * 1961607649, 12) ^ -1291794557;
            var15 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var15, 13);
            var15 = (var2 != null ? System.identityHashCode(var2) : 0) ^ var15;
            int var16 = var15 ^ -60492200;
            if ((var16 ^ var15) != -60492200) {
                int var10000 = (1172969454 ^ var15) - 746590855;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.reverse((var4 ^ id_2309 ^ var1.hashCode() ^ var5 + id_2776 + var8 * -601677161) + id_2309) ^ id_2776);
            }

            String[] var9 = p9d9w6elr5ax(new String(var7));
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
        } catch (Throwable var17) {
            throw new BootstrapMethodError(var17);
        }
    }

    private static String[] p9d9w6elr5ax(String var0) {
        int var5 = -1368759322;
        var5 = Integer.rotateLeft(var5 * -1941246657, 5) ^ -1324010676;
        var5 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var5;
        int var6 = var5 ^ 520317836;
        if ((var6 ^ var5) != 520317836) {
            int var10000 = (-1318516630 ^ var5) + -2026955027;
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
