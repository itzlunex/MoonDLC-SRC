package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public class Cls_246 extends Cls_627 {
    private static Cls_246 id_4979 = new Cls_246();
    private static final int o3r9crm = 1555999155;
    private static final int lgs0k9qxb6s = -1276167962;



    public static Cls_246 id_4980() {
        int var0 = -838964722;
        var0 = Integer.rotateLeft(var0 * -1652116345, 24) ^ -80978482;
        int var1 = var0 ^ 866665063;
        if ((var1 ^ var0) != 866665063) {
            int var10000 = (-27907991 ^ var0) + -1626908871;
        }

        return id_4979;
    }

    private static String[] lwevw3ygjhscfh(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static CallSite ki09b50e237(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ o3r9crm ^ var1.hashCode()) + var5 + lgs0k9qxb6s + var8 ^ o3r9crm, 22) + lgs0k9qxb6s
                );
            }

            String[] var9 = lwevw3ygjhscfh(new String(var7));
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
}
