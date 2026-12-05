package us.m0vy.moondlc.m0vyguard;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public enum Cls_823 implements Cls_290 {
    id_9917("SpeedModule change"),
    id_10542("Dawn"),
    id_11609("Day"),
    id_5242("Noon"),
    id_4273("Dusk"),
    id_9036("Night"),
    id_11610("Mid Night");

    private final String id_11611;
    private static final Cls_823[] id_9591 = $values();
    private static final int id_7389 = -77299845;
    private static final int id_11612 = 1752370293;
    private static final int r6ldmvzeo6 = -805399519;
    private static final int r0gw7np7yw = -2091436655;

    @Override
    public String getName() {
        int var1 = Cls_387.Cls_369(250199982);
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 1240934132;
        if ((var2 ^ var1) != 1240934132) {
            int var10000 = (Integer.rotateRight(1193187674 ^ var1, 11) + -1592643295) * 1193187675;
        }

        return this.id_11611;
    }

    Cls_823(String var3) {
        this.id_11611 = var3;
    }

    private static Cls_823[] $values() {
        int var0 = -1412717813;
        var0 = Integer.rotateLeft(var0 * -559886799, 9) ^ 425256690;
        int var1 = var0 ^ 612765759;
        if ((var1 ^ var0) != 612765759) {
            int var10000 = (-1890733260 ^ var0) + 1775919912;
        }

        Cls_823[] var3 = new Cls_823[Integer.reverse(-1238264949) ^ -775320470];
        var3[0] = id_9917;
        var3[1] = id_10542;
        var3[2] = id_11609;
        var3[3] = id_5242;
        var3[4] = id_4273;
        var3[5] = id_9036;
        var3[Integer.reverse(25235490) ^ 1141408134] = id_11610;
        return var3;
    }

    private static String[] mrpvp90mnnf7mv(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static CallSite ulrylje9aqo(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 919858332;
            var15 = Integer.rotateLeft(var15 * -35835721, 10) ^ -854157287;
            var15 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var15, 17);
            var15 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var15;
            int var16 = var15 ^ -1942945417;
            if ((var16 ^ var15) != -1942945417) {
                int var10000 = (-1159533077 ^ var15) - 357535861;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.reverse((var4 ^ id_7389 ^ var1.hashCode() ^ var5 + id_11612 + var8 * 986754215) + id_7389) ^ id_11612);
            }

            String[] var9 = val17znl(new String(var7));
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

    private static CallSite akxuqzwv(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateLeft(var4 ^ r6ldmvzeo6 ^ var1.hashCode() ^ var5 + r0gw7np7yw ^ var8 * 875519851 ^ r6ldmvzeo6, 25) ^ r0gw7np7yw
                );
            }

            String[] var9 = mrpvp90mnnf7mv(new String(var7));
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

    private static String[] val17znl(String var0) {
        int var5 = Cls_387.Cls_369(-1219675030);
        int var6 = var5 ^ 1361894936;
        if ((var6 ^ var5) != 1361894936) {
            int var10000 = (Integer.rotateRight(-429792654 ^ var5, 15) + -365425911) * -429792653;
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
}
