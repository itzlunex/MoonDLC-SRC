package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public class Cls_617 extends Cls_627 {
    private static final Cls_617 FireworkESPModule = new Cls_617();
    private static final int nfml8vt4zidk = -392646260;
    private static final int jgoltb1 = -1986370331;



    public static Cls_617 id_6410() {
        int var0 = Cls_699.id_9550(235719901);
        int var1 = var0 ^ -1186474309;
        if ((var1 ^ var0) != -1186474309) {
            int var10000 = Integer.rotateRight(-1219814810 ^ var0, 9) - 913691029;
        }

        return FireworkESPModule;
    }

    private static String[] tj9w4hhm(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static CallSite rsfu9dbessctak(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ nfml8vt4zidk ^ var1.hashCode()) + var5 + jgoltb1 + var8 ^ nfml8vt4zidk, 25) + jgoltb1
                );
            }

            String[] var9 = tj9w4hhm(new String(var7));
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
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }
}
