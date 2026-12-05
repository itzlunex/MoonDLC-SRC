package us.m0vy.moondlc.m0vyguard;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public enum Cls_433 {
    Cls_457,
    id_7414,
    id_7415;

    private static final Cls_433[] id_5565 = $values();
    private static final int aosfpjtydduu = 319308131;
    private static final int vzae7mhmjacv4 = 1098207176;

    private static Cls_433[] $values() {
        return new Cls_433[]{Cls_457, id_7414, id_7415};
    }

    private static CallSite jft4dw73ackxf(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8]
                        ^ Integer.reverse((var4 ^ aosfpjtydduu ^ var1.hashCode() ^ var5 + vzae7mhmjacv4 + var8 * 1996851465) + aosfpjtydduu)
                        ^ vzae7mhmjacv4
                );
            }

            String[] var9 = sb78cd2hgfl(new String(var7));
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

    private static String[] sb78cd2hgfl(String var0) {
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
