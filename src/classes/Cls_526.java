package us.m0vy.moondlc.m0vyguard;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public enum Cls_526 {
    id_3630,
    id_3629;

    private static final Cls_526[] id_8568 = $values();
    private static final int id_4152 = -1425886905;
    private static final int id_7600 = 87967394;
    private static final int yoy7bjz = -1046819077;
    private static final int qs5ig6c9k6t5 = 942184527;

    private static Cls_526[] $values() {
        int var0 = 1361978574;
        var0 = Integer.rotateLeft(var0 * -680237531, 24) ^ -1073233665;
        int var1 = var0 ^ 764099630;
        if ((var1 ^ var0) != 764099630) {
            int var10000 = (2091194592 ^ var0) - 1315154924;
        }

        return new Cls_526[]{id_3630, id_3629};
    }

    private static CallSite qge9792n(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ yoy7bjz ^ var1.hashCode()) + var5 + qs5ig6c9k6t5 + var8 ^ yoy7bjz, 10) + qs5ig6c9k6t5
                );
            }

            String[] var9 = kw4pwi4lsb(new String(var7));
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

    private static String[] kw4pwi4lsb(String var0) {
        return var0.split("\u0004\u0014", -1);
    }

    private static String[] kt472izuhs8z(String var0) {
        int var1 = id_3314.id_7205(1151566783);
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 923698422;
        if ((var2 ^ var1) != 923698422) {
            int var10000 = Integer.rotateLeft(1940719433 ^ var1, 17) + 106004754;
            var10000 = (int)(-5683637888368710833L ^ var1 ^ -5793736772152668178L);
        }

        return var0.split("\u0003\u0019", -1);
    }

    private static CallSite fjj3wwzc95awv0(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 282728770;
            var15 = Integer.rotateLeft(var15 * -377153291, 14) ^ 198734582;
            var15 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var15, 19);
            var15 = var4 ^ var15;
            int var16 = var15 ^ -1834221108;
            if ((var16 ^ var15) != -1834221108) {
                int var10000 = (-2106189682 ^ var15) - 1170962099;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateLeft(var4 ^ id_4152 ^ var1.hashCode() ^ var5 + id_7600 ^ var8 * -340013793 ^ id_4152, 20) ^ id_7600);
            }

            String[] var9 = kt472izuhs8z(new String(var7));
            int var10 = Integer.parseInt(var9[0]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[3], var11);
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
}
