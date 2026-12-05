package us.m0vy.moondlc.m0vyguard;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public enum Cls_663 {
    id_0656,
    id_0655,
    id_9985;

    private static final Cls_663[] id_9986 = $values();
    private static final int id_9987 = -1620076784;
    private static final int id_8123 = -1484755109;
    private static final int mqgqa0kf = -1351884023;
    private static final int fyydwhn = -2025874859;

    private static Cls_663[] $values() {
        int var0 = 393521095;
        var0 = Integer.rotateLeft(var0 * 1111050315, 15) ^ 1378146619;
        int var1 = var0 ^ 743974222;
        if ((var1 ^ var0) != 743974222) {
            int var10000 = (992772745 ^ var0) - -584015375;
        }

        return new Cls_663[]{id_0656, id_0655, id_9985};
    }

    private static String[] lpxdk3mr1hss(String var0) {
        int var5 = id_3821.id_9988(829329432);
        int var6 = var5 ^ 1723852693;
        if ((var6 ^ var5) != 1723852693) {
            int var10000 = Integer.rotateLeft(1473345421 ^ var5, 13) - -1497687730;
            var10000 = (int)(-7682057188758197425L ^ var5 ^ 5625140083045205782L);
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

    private static String[] zokhqig0z0r53(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static CallSite nzyx10dhc(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ mqgqa0kf ^ var1.hashCode()) + var5 + fyydwhn + var8 ^ mqgqa0kf, 14) + fyydwhn);
            }

            String[] var9 = zokhqig0z0r53(new String(var7));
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

    private static CallSite sazsw807r(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -1785715479;
            var15 = Integer.rotateLeft(var15 * -855797921, 14) ^ 1717479566;
            var15 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var15, 15);
            var15 = Integer.rotateLeft((var2 != null ? System.identityHashCode(var2) : 0) ^ var15, 12);
            int var16 = var15 ^ -480438148;
            if ((var16 ^ var15) != -480438148) {
                int var10000 = (1993161877 ^ var15) - 1634825566;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.reverse((var4 ^ id_9987 ^ var1.hashCode() ^ var5 + id_8123 + var8 * -938436537) + id_9987) ^ id_8123);
            }

            String[] var9 = lpxdk3mr1hss(new String(var7));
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
        } catch (Throwable var17) {
            throw new BootstrapMethodError(var17);
        }
    }
}
