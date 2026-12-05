package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public final class Cls_042 {
    public final float[] Cls_615 = new float[-536088314 + 536088331];
    public final float[] id_0997 = new float[Integer.rotateLeft(-798446819 ^ -802378979, 14)];
    public final float[] id_0998 = new float[1166655590 - 1166655573];
    public final float[] id_0697 = new float[1724451326 + -1724451309];
    private static final int Cls_433 = -1931939005;
    private static final int Cls_343 = -1167191336;

    public Cls_042() {
    }



    private static CallSite id_0999(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -567665346;
            var15 = Integer.rotateLeft(var15 * -432451773, 9) ^ 2147331042;
            var15 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var15, 21);
            var15 = Integer.rotateRight((var3 != null ? System.identityHashCode(var3) : 0) ^ var15, 17);
            int var16 = var15 ^ 880350630;
            if ((var16 ^ var15) != 880350630) {
                int var10000 = (-363657064 ^ var15) - 1997203626;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.reverse((var4 ^ Cls_433 ^ var1.hashCode() ^ var5 + Cls_343 + var8 * 1983886799) + Cls_433) ^ Cls_343);
            }

            String[] var9 = id_1000(new String(var7));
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
        } catch (Throwable var17) {
            throw new BootstrapMethodError(var17);
        }
    }

    private static String[] id_1000(String var0) {
        int var1 = 1358616175;
        var1 = Integer.rotateLeft(var1 * -180813827, 24) ^ 1558482843;
        int var2 = var1 ^ 1456197325;
        if ((var2 ^ var1) != 1456197325) {
            int var10000 = (103880866 ^ var1) - -1668785488;
        }

        return var0.split("\u0001\u000e", -1);
    }
}
