package us.m0vy.moondlc.m0vyguard;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public enum Cls_561 {
    id_8672,
    id_0662;

    private static final Cls_561[] id_9049 = $values();
    private static final int id_7102 = 1576726072;
    private static final int id_0147 = 969831788;
    private static final int zfx64rrn6 = -1724285067;
    private static final int yctzus496 = -1609816877;

    private static Cls_561[] $values() {
        int var0 = -122786481;
        var0 = Integer.rotateLeft(var0 * 42972519, 11) ^ 613156024;
        int var1 = var0 ^ -1997021822;
        if ((var1 ^ var0) != -1997021822) {
            int var10000 = (1884926157 ^ var0) - -1559389458;
        }

        return new Cls_561[]{id_8672, id_0662};
    }

    private static String[] u83pm0ny(String var0) {
        int var5 = -1889676292;
        var5 = Integer.rotateLeft(var5 * 1998903361, 17) ^ 1686313747;
        var5 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var5;
        int var6 = var5 ^ 1121235093;
        if ((var6 ^ var5) != 1121235093) {
            int var10000 = (-846634135 ^ var5) - 1755685556;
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

    private static CallSite pzjwyfxwib(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ zfx64rrn6 ^ var1.hashCode() ^ var5 + yctzus496 + var8 * 66992251) + zfx64rrn6) ^ yctzus496
                );
            }

            String[] var9 = b7r88z4toqlp6k(new String(var7));
            int var10 = Integer.parseInt(var9[2]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[0], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[3], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[3], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }

    private static String[] b7r88z4toqlp6k(String var0) {
        return var0.split("\b\u001c", -1);
    }

    private static CallSite wmeushqxwvumf3(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -606320320;
            var15 = Integer.rotateLeft(var15 * -1361751413, 7) ^ -867794917;
            var15 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var15;
            var15 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var15;
            int var16 = var15 ^ 1880163208;
            if ((var16 ^ var15) != 1880163208) {
                int var10000 = (-1412609336 ^ var15) - -1120724516;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.reverse((var4 ^ id_7102 ^ var1.hashCode() ^ var5 + id_0147 + var8 * -552149227) + id_7102) ^ id_0147);
            }

            String[] var9 = u83pm0ny(new String(var7));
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
}
