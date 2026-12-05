package us.m0vy.moondlc.m0vyguard;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public enum Cls_809 {
    id_11193,
    id_11199,
    id_9399,
    id_11200,
    id_0460,
    id_8053;

    private static final Cls_809[] id_11478 = $values();
    private static final int id_6527 = 1440263386;
    private static final int id_6950 = 587316889;
    private static final int k1z1pr5 = -1699741395;
    private static final int cyg5lj5 = -70384946;

    private static Cls_809[] $values() {
        int var0 = Cls_269.id_5252(-561174457);
        int var1 = var0 ^ 387579602;
        if ((var1 ^ var0) != 387579602) {
            int var10000 = (Integer.rotateLeft(-912992619 ^ var0, 12) - 1835244358) * -912992619;
            var10000 = (int)(803462247150316367L ^ var0 ^ 873842476169411485L);
        }

        Cls_809[] var3 = new Cls_809[-710094514 ^ -710094520];
        var3[0] = id_11193;
        var3[1] = id_11199;
        var3[2] = id_9399;
        var3[3] = id_11200;
        var3[4] = id_0460;
        var3[5] = id_8053;
        return var3;
    }

    private static CallSite bkdre8sop(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ k1z1pr5 ^ var1.hashCode()) + var5 + cyg5lj5 + var8 ^ k1z1pr5, 5) + cyg5lj5);
            }

            String[] var9 = rd1swr657(new String(var7));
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

    private static String[] rd1swr657(String var0) {
        return var0.split("\u0002\u001d", -1);
    }

    private static String[] oqmrr2x9v25p(String var0) {
        int var5 = Cls_269.id_5252(679667661);
        var5 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var5;
        int var6 = var5 ^ 946118911;
        if ((var6 ^ var5) != 946118911) {
            int var10000 = (Integer.rotateRight(283526962 ^ var5, 5) + 272645705) * 283526963;
        }

        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static CallSite q0xb19544jj4(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -588134090;
            var15 = Integer.rotateLeft(var15 * 456308987, 22) ^ -9950422;
            var15 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var15;
            var15 = (var2 != null ? System.identityHashCode(var2) : 0) ^ var15;
            int var16 = var15 ^ -1007865465;
            if ((var16 ^ var15) != -1007865465) {
                int var10000 = (521992369 ^ var15) - -161034493;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.reverse((var4 ^ id_6527 ^ var1.hashCode() ^ var5 + id_6950 + var8 * -1521353805) + id_6527) ^ id_6950);
            }

            String[] var9 = oqmrr2x9v25p(new String(var7));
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
        } catch (Throwable var17) {
            throw new BootstrapMethodError(var17);
        }
    }
}
