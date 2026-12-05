package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import net.minecraft.class_1309;

public class Cls_479 extends Cls_384 {
    private final class_1309 id_2183;
    private static final int atfgv6oucp = -213154802;
    private static final int uak7opj = 1344074235;

    public Cls_479(class_1309 var1) {
        this.id_2183 = var1;
    }



    private static CallSite wf2kgjfydrce(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateLeft(var4 ^ atfgv6oucp ^ var1.hashCode() ^ var5 + uak7opj ^ var8 * -1862847203 ^ atfgv6oucp, 27) ^ uak7opj
                );
            }

            String[] var9 = ylc47rwkwaxt(new String(var7));
            int var10 = Integer.parseInt(var9[2]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[3], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[0], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[0], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }

    private static String[] ylc47rwkwaxt(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    public class_1309 id_8272() {
        int var1 = -1792869296;
        var1 = Integer.rotateLeft(var1 * -1891830923, 26) ^ -1544663047;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -1980596148;
        if ((var2 ^ var1) != -1980596148) {
            int var10000 = (483425308 ^ var1) - -875972174;
        }

        return this.id_2183;
    }
}
