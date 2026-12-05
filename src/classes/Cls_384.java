package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public class Cls_384 extends Cls_395 {
    private boolean id_2095;
    private static final int prbphul4 = -1069753259;
    private static final int z421zbqb8n1u = -1764929039;



    public boolean id_4319() {
        int var1 = 1466847694;
        var1 = Integer.rotateLeft(var1 * 970282857, 9) ^ 320779598;
        int var2 = var1 ^ 1345497269;
        if ((var2 ^ var1) != 1345497269) {
            int var10000 = (123533691 ^ var1) + 1761174699;
        }

        return this.id_2095;
    }

    public void id_4322() {
        int var1 = id_6677.id_6678(2018859803);
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -1733131917;
        if ((var2 ^ var1) != -1733131917) {
            int var10000 = Integer.rotateLeft(-521676184 ^ var1, 15) + 1081151955;
        }

        this.id_2095 = true;
    }

    private static CallSite at4yvczo(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ prbphul4 ^ var1.hashCode() ^ var5 + z421zbqb8n1u + var8 * -1877441771) + prbphul4) ^ z421zbqb8n1u
                );
            }

            String[] var9 = nuz36x36(new String(var7));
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

    private static String[] nuz36x36(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }
}
