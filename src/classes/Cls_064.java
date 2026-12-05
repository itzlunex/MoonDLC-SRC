package us.m0vy.moondlc.m0vyguard;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public enum Cls_064 {
    id_1316,
    Cls_102,
    Cls_168;

    private static final Cls_064[] id_1317 = $values();
    private static final int uomis56y = -1710000977;
    private static final int npq2bdsn9r = 298320877;

    private static Cls_064[] $values() {
        int var0 = 457620014;
        var0 = Integer.rotateLeft(var0 * 1795815381, 10) ^ -874371412;
        int var1 = var0 ^ 1052024715;
        if ((var1 ^ var0) != 1052024715) {
            int var10000 = (636626341 ^ var0) + 466998195;
        }

        return new Cls_064[]{id_1316, Cls_102, Cls_168};
    }

    private static CallSite p93p5bdrj(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ uomis56y ^ var1.hashCode() ^ var5 + npq2bdsn9r + var8 * -924053289) + uomis56y) ^ npq2bdsn9r
                );
            }

            String[] var9 = b3q8ifnv5xu(new String(var7));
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

    private static Enum d5pqaqgdhar2j1s(Class var0, String var1) {
        int var2 = -1230978;
        var2 = Integer.rotateLeft(var2 * 2084471099, 24) ^ 536658591;
        var2 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 9);
        int var3 = var2 ^ 381582450;
        if ((var3 ^ var2) != 381582450) {
            int var10000 = (-380417268 ^ var2) + -2137981031;
        }

        return Enum.valueOf(var0, var1);
    }

    private static String[] b3q8ifnv5xu(String var0) {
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
