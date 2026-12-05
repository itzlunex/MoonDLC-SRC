package us.m0vy.moondlc.m0vyguard;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public enum Cls_474 {
    id_8213("en_us"),
    Cls_259("ru_ru"),
    id_8214("uk_ua"),
    id_6067("pl_pl");

    private final String id_3828;
    private static final Cls_474[] id_8215 = $values();
    private static final int id_5209 = 739392904;
    private static final int id_8216 = 233612057;
    private static final int u80zy0dkbt5c = -1578444487;
    private static final int ti6kg3gfunaj = 415413929;

    Cls_474(String var3) {
        this.id_3828 = var3;
    }

    private static Cls_474[] $values() {
        int var0 = -1753475094;
        var0 = Integer.rotateLeft(var0 * 338630577, 15) ^ 277985918;
        int var1 = var0 ^ -1348596200;
        if ((var1 ^ var0) != -1348596200) {
            int var10000 = (954341874 ^ var0) + 1630488451;
        }

        return new Cls_474[]{id_8213, Cls_259, id_8214, id_6067};
    }

    public String getCode() {
        int var1 = Cls_197.id_3879(1055514108);
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 82956587;
        if ((var2 ^ var1) != 82956587) {
            int var10000 = (Integer.rotateRight(974654679 ^ var1, 10) - 222768452) * 974654679;
        }

        return this.id_3828;
    }

    private static String[] xlcowj51nni4jo(String var0) {
        return var0.split("\u0003\u0013", -1);
    }

    private static CallSite c3besbtqrjyuaz(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ u80zy0dkbt5c ^ var1.hashCode()) + var5 + ti6kg3gfunaj + var8 ^ u80zy0dkbt5c, 21) + ti6kg3gfunaj
                );
            }

            String[] var9 = xlcowj51nni4jo(new String(var7));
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

    private static String[] m0ro9gulxd8u8(String var0) {
        int var5 = -887850072;
        var5 = Integer.rotateLeft(var5 * -1001509325, 24) ^ -1895601205;
        int var6 = var5 ^ 1065619514;
        if ((var6 ^ var5) != 1065619514) {
            int var10000 = (-191861870 ^ var5) - -453500194;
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

    private static CallSite w790k9wjonm(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -1867044681;
            var15 = Integer.rotateLeft(var15 * 325316333, 27) ^ 626151148;
            var15 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var15, 13);
            var15 = (var2 != null ? System.identityHashCode(var2) : 0) ^ var15;
            int var16 = var15 ^ -756745704;
            if ((var16 ^ var15) != -756745704) {
                int var10000 = (1112789679 ^ var15) - -442364405;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.reverse((var4 ^ id_5209 ^ var1.hashCode() ^ var5 + id_8216 + var8 * 695320167) + id_5209) ^ id_8216);
            }

            String[] var9 = m0ro9gulxd8u8(new String(var7));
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
