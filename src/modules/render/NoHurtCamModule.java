package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

@ModuleInfo(name = "NoHurtCam", category = ModuleCategory.Cls_213, desc = "Disables hurt camera shake effect")
public class NoHurtCamModule extends ModuleBase {
    private static NoHurtCamModule Cls_749;
    private static final int kc43qgvw6 = -878036332;
    private static final int z7mqz9xt78zs = -1685365014;

    public NoHurtCamModule() {
        Cls_749 = this;
    }



    private static CallSite yd0yczar2i5(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateLeft(var4 ^ kc43qgvw6 ^ var1.hashCode() ^ var5 + z7mqz9xt78zs ^ var8 * 409881367 ^ kc43qgvw6, 16) ^ z7mqz9xt78zs
                );
            }

            String[] var9 = f1alws266auqmz(new String(var7));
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

    private static String[] f1alws266auqmz(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    public static NoHurtCamModule id_6160() {
        int var0 = Cls_061.id_1304(-659552279);
        int var1 = var0 ^ 1963662501;
        if ((var1 ^ var0) != 1963662501) {
            int var10000 = Integer.rotateLeft(-1380246708 ^ var0, 8) - 235269487;
        }

        return Cls_749;
    }
}
