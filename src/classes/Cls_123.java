package us.m0vy.moondlc.m0vyguard;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public enum Cls_123 {
    id_2608,
    id_2609,
    id_2610,
    id_2611,
    id_2612,
    id_2613,
    Cls_449,
    id_2614,
    id_0336,
    id_2615,
    id_2616,
    id_0768,
    id_1236,
    id_2617;

    private static final Cls_123[] id_2618 = $values();
    private static final int op75dvs068k = 1212981992;
    private static final int hyuqdkr4m4 = -115660286;

    private static Cls_123[] $values() {
        int var0 = 559616954;
        var0 = Integer.rotateLeft(var0 * 502794423, 23) ^ 834974232;
        int var1 = var0 ^ 1160405820;
        if ((var1 ^ var0) != 1160405820) {
            int var10000 = (1685155974 ^ var0) + 1287522768;
        }

        Cls_123[] var3 = new Cls_123[Integer.rotateLeft(686616044 ^ 686617068, 23)];
        var3[0] = id_2608;
        var3[1] = id_2609;
        var3[2] = id_2610;
        var3[3] = id_2611;
        var3[4] = id_2612;
        var3[5] = id_2613;
        var3[1696989854 ^ 1696989848] = Cls_449;
        var3[Integer.rotateLeft(-447481372 ^ 626260453, 2)] = id_2614;
        var3[Integer.reverse(-1240167457) ^ -70178715] = id_0336;
        var3[Integer.reverse(-960135666) ^ 1887347562] = id_2615;
        var3[695161074 ^ 695161080] = id_2616;
        var3[Integer.reverse(307756447) ^ -104863165] = id_0768;
        var3[282550412 + -282550400] = id_1236;
        var3[Integer.reverse(812620569) ^ -1730546175] = id_2617;
        return var3;
    }

    private static CallSite z9lb3d21e(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ op75dvs068k ^ var1.hashCode()) + var5 + hyuqdkr4m4 + var8 ^ op75dvs068k, 15) + hyuqdkr4m4
                );
            }

            String[] var9 = zitj5vxowddmrg(new String(var7));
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

    private static Enum w4kojkwrhxhaw(Class var0, String var1) {
        int var2 = id_2619.id_2620(404835594);
        var2 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 24);
        int var3 = var2 ^ 948439834;
        if ((var3 ^ var2) != 948439834) {
            int var10000 = (Integer.rotateLeft(547964432 ^ var2, 7) + -119727317) * 547964433;
        }

        return Enum.valueOf(var0, var1);
    }

    private static String[] zitj5vxowddmrg(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }
}
