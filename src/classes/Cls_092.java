package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public class Cls_092 extends Cls_627 {
    private static Cls_092 id_1920 = new Cls_092();
    private static final int o4psx05sc = 603894575;
    private static final int kctpc4a3v1b9y = 82243171;



    public static Cls_092 id_1921() {
        int var0 = Cls_071.id_1486(-765913919);
        int var1 = var0 ^ -1824829356;
        if ((var1 ^ var0) != -1824829356) {
            int var10000 = (Integer.rotateLeft(1096959125 ^ var0, 11) - -280761018) * 1096959125;
            var10000 = (int)(-8948394451641504945L ^ var0 ^ 2891455109231323760L);
        }

        return id_1920;
    }

    private static String[] gojujnssxsran(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static CallSite sn88h4r32y6(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ o4psx05sc ^ var1.hashCode()) + var5 + kctpc4a3v1b9y + var8 ^ o4psx05sc, 4) + kctpc4a3v1b9y
                );
            }

            String[] var9 = gojujnssxsran(new String(var7));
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
}
