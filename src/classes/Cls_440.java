package us.m0vy.moondlc.m0vyguard;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public enum Cls_440 {
    id_6964,
    id_0383,
    id_7471;

    private static final Cls_440[] id_3925 = $values();
    private static final int y8ga5kxmfa = 1280183549;
    private static final int knc6i67g = -1375699565;

    private static Cls_440[] $values() {
        int var0 = -1826124732;
        var0 = Integer.rotateLeft(var0 * 1066929175, 8) ^ -1635312039;
        int var1 = var0 ^ 1526568067;
        if ((var1 ^ var0) != 1526568067) {
            int var10000 = (-908453689 ^ var0) - -452691755;
        }

        return new Cls_440[]{id_6964, id_0383, id_7471};
    }

    private static Enum sdy75c376t4nfz8(Class var0, String var1) {
        int var2 = id_4189.id_6717(1013873157);
        var2 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 12);
        int var3 = var2 ^ 569233561;
        if ((var3 ^ var2) != 569233561) {
            int var10000 = (Integer.rotateLeft(495168156 ^ var2, 6) - -1756411873) * 495168157;
        }

        return Enum.valueOf(var0, var1);
    }

    private static CallSite vo2f5q9je5kk(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateLeft(var4 ^ y8ga5kxmfa ^ var1.hashCode() ^ var5 + knc6i67g ^ var8 * -854943989 ^ y8ga5kxmfa, 13) ^ knc6i67g
                );
            }

            String[] var9 = iss2ett6ibaajq(new String(var7));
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
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }

    private static String[] iss2ett6ibaajq(String var0) {
        return var0.split("\u0003\u0010", -1);
    }
}
