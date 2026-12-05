package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public class Cls_628 extends Cls_627 {
    private static Cls_628 id_3169 = new Cls_628();
    private static final int xcddtba3 = 1102772692;
    private static final int f5funw64kuzvv = 765295679;



    public static Cls_628 id_9597() {
        int var0 = -398323982;
        var0 = Integer.rotateLeft(var0 * 1630093803, 26) ^ -703590356;
        int var1 = var0 ^ -256789813;
        if ((var1 ^ var0) != -256789813) {
            int var10000 = (418626617 ^ var0) - 1051890660;
        }

        return id_3169;
    }

    private static String[] qfj2u5i393ve(String var0) {
        return var0.split("\b\u0018", -1);
    }

    private static CallSite egctnjluqlxeje(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ xcddtba3 ^ var1.hashCode() ^ var5 + f5funw64kuzvv + var8 * -583399103) + xcddtba3) ^ f5funw64kuzvv
                );
            }

            String[] var9 = qfj2u5i393ve(new String(var7));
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
}
