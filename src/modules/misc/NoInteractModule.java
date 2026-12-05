package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

@ModuleInfo(name = "NoInteract", category = ModuleCategory.id_2775, desc = "Blocks selected interactions with world objects")
public class NoInteractModule extends ModuleBase {
    private static final int hilyli01tf = 846086433;
    private static final int a7r5waa = 1631494499;

    public NoInteractModule() {
        this.id_1612(true);
    }



    public boolean id_1613(Object var1) {
        int var2 = -2036171563;
        var2 = Integer.rotateLeft(var2 * 1872989255, 13) ^ 727420385;
        var2 = System.identityHashCode(this) ^ var2;
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ -933157054;
        if ((var3 ^ var2) != -933157054) {
            int var10000 = (1321425815 ^ var2) - 1212719374;
        }

        return false;
    }

    private static String[] l5p32urn(String var0) {
        return var0.split("\u0005\u0014", -1);
    }

    private static CallSite s361z28yu(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ hilyli01tf ^ var1.hashCode()) + var5 + a7r5waa + var8 ^ hilyli01tf, 8) + a7r5waa);
            }

            String[] var9 = l5p32urn(new String(var7));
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
