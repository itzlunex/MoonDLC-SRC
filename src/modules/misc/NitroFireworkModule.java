package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

@ModuleInfo(name = "Nitro Firework", category = ModuleCategory.id_2775, desc = "Extends firework boost strength while gliding")
public class NitroFireworkModule extends ModuleBase {
    private static NitroFireworkModule id_3774;
    public final Cls_781 id_7407 = new Cls_781();
    private static final int mx0rr3yj9 = 263483605;
    private static final int sfanitd6t9 = -344029488;



    public static NitroFireworkModule id_5948() {
        int var0 = id_6539.id_9322(1374020874);
        int var1 = var0 ^ -212853171;
        if ((var1 ^ var0) != -212853171) {
            int var10000 = Integer.rotateRight(-1565131961 ^ var0, 7) - -1201206060;
        }

        return id_3774;
    }

    private static String[] fph0ra52bl1bk4(String var0) {
        return var0.split("\b\u0014", -1);
    }

    private static CallSite je4yo0004(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateLeft(var4 ^ mx0rr3yj9 ^ var1.hashCode() ^ var5 + sfanitd6t9 ^ var8 * 202767575 ^ mx0rr3yj9, 23) ^ sfanitd6t9
                );
            }

            String[] var9 = fph0ra52bl1bk4(new String(var7));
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
