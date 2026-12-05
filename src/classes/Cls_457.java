package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public class Cls_457 extends Cls_627 {
    private static Cls_457 id_7897 = new Cls_457();
    private static final int wcmq4p57 = 922769581;
    private static final int cvoymh80jw6 = 166832749;



    public static Cls_457 id_7898() {
        int var0 = Cls_267.id_0160(-1685964872);
        int var1 = var0 ^ -58162394;
        if ((var1 ^ var0) != -58162394) {
            int var10000 = (Integer.rotateRight(1728754846 ^ var0, 15) - 2125037149) * 1728754847;
        }

        return id_7897;
    }

    private static CallSite epxex9z0f1(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ wcmq4p57 ^ var1.hashCode() ^ var5 + cvoymh80jw6 + var8 * 319283073) + wcmq4p57) ^ cvoymh80jw6
                );
            }

            String[] var9 = y3lngyuubjnf(new String(var7));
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

    private static String[] y3lngyuubjnf(String var0) {
        return var0.split("\u0002\u0012", -1);
    }
}
