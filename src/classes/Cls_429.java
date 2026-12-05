package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public class Cls_429 implements Cls_412 {
    private long id_7285;
    private int id_7286;
    private final boolean Cls_093;
    private int id_7287 = 0;
    private long id_7288 = 0L;
    private static final int fyzuhto = -1410766060;
    private static final int kfpcm4xbi0r6s = -337792035;

    public Cls_429(boolean var1) {
        this.id_7285 = System.nanoTime();
        this.Cls_093 = var1;
        this.id_7286 = 0;
    }



    public void id_7289(int var1, Cls_223... var2) {
        if (this.id_7287 != var1) {
            this.id_7288 = 1000000000L / var1;
            this.id_7287 = var1;
        }

        long var3 = System.nanoTime();
        long var5 = var3 - this.id_7285;
        this.id_7286 = this.id_7286 + (int)(var5 / this.id_7288);
        this.id_7285 = this.id_7285 + this.id_7286 * this.id_7288;

        for (this.id_7286 = Math.min(this.id_7286, this.Cls_093 ? Math.min(this.id_7287, mc.method_47599()) : this.id_7287); this.id_7286 > 0; this.id_7286--) {
            for (Cls_223 var10 : var2) {
                var10.id_4539();
            }
        }
    }

    private static CallSite baskmzbd(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateLeft(var4 ^ fyzuhto ^ var1.hashCode() ^ var5 + kfpcm4xbi0r6s ^ var8 * -1396448267 ^ fyzuhto, 13) ^ kfpcm4xbi0r6s
                );
            }

            String[] var9 = sjfc3bfqi8s7f(new String(var7));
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

    private static String[] sjfc3bfqi8s7f(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }
}
