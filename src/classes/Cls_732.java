package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public class Cls_732 {
    private boolean id_2262 = false;
    private final Cls_297 id_10710;
    private static final int rhh92yju = -1416472867;
    private static final int wi8ok0ey = -1073399;

    public Cls_732(Cls_297 var1) {
        this.id_10710 = var1;
    }



    public Cls_297 id_3028() {
        return this.id_10710;
    }

    private static CallSite axrc5tdt(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ rhh92yju ^ var1.hashCode()) + var5 + wi8ok0ey + var8 ^ rhh92yju, 16) + wi8ok0ey);
            }

            String[] var9 = bjjo1vapdv6(new String(var7));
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

    private static String[] bjjo1vapdv6(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    public void id_3022(boolean var1) {
        int var2 = Cls_739.id_6280(1170139941);
        var2 = (var1 ? 1 : 0) ^ var2;
        int var3 = var2 ^ -550992007;
        if ((var3 ^ var2) != -550992007) {
            int var10000 = (Integer.rotateLeft(-1701417892 ^ var2, 6) - -1131102625) * -1701417891;
        }

        this.id_2262 = (boolean)var1;
    }

    public boolean id_3020() {
        int var1 = -711129664;
        var1 = Integer.rotateLeft(var1 * 558474197, 16) ^ -993286785;
        int var2 = var1 ^ -1317698006;
        if ((var2 ^ var1) != -1317698006) {
            int var10000 = (1692959722 ^ var1) - -367743807;
        }

        return this.id_2262;
    }
}
