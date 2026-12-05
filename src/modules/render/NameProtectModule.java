package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

@ModuleInfo(name = "NameProtect", category = ModuleCategory.Cls_213, desc = "Protects your username in rendered text")
public class NameProtectModule extends ModuleBase {
    private static final int g9u8d9ucui66 = 1668408423;
    private static final int k6vmzxognu4fz = 259881295;

    public NameProtectModule() {
        this.id_1612(true);
    }



    private static CallSite d2axnbmzq9(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8]
                        ^ Integer.rotateLeft(var4 ^ g9u8d9ucui66 ^ var1.hashCode() ^ var5 + k6vmzxognu4fz ^ var8 * -574998051 ^ g9u8d9ucui66, 23)
                        ^ k6vmzxognu4fz
                );
            }

            String[] var9 = lqlkuqgby(new String(var7));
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

    private static String[] lqlkuqgby(String var0) {
        return var0.split("\u0003\u0017", -1);
    }

    public String id_5145(String var1) {
        int var2 = 1206118575;
        var2 = Integer.rotateLeft(var2 * -159236797, 16) ^ 1614292555;
        var2 = System.identityHashCode(this) ^ var2;
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ 933541707;
        if ((var3 ^ var2) != 933541707) {
            int var10000 = (1883725796 ^ var2) + -2122703178;
        }

        return var1;
    }
}
