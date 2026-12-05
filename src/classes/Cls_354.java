package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import net.minecraft.class_2338;

public class Cls_354 {
    public final class_2338 id_3479;
    public final Cls_349 id_3480;
    public final Cls_349 id_3481;
    public final long id_1982;
    public final boolean id_3478;
    private static final int id_6253 = -1131016711;
    private static final int Cls_113 = -1300261539;

    public Cls_354(class_2338 var1, Cls_349 var2, Cls_349 var3, boolean var4) {
        this.id_3479 = var1;
        this.id_3480 = var2;
        this.id_3481 = var3;
        this.id_1982 = System.currentTimeMillis();
        this.id_3478 = var4;
    }



    private static CallSite id_6254(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 757096219;
            var15 = Integer.rotateLeft(var15 * -1374288331, 8) ^ 591924850;
            var15 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var15, 25);
            var15 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var15, 10);
            int var16 = var15 ^ 1162781226;
            if ((var16 ^ var15) != 1162781226) {
                int var10000 = (1752104241 ^ var15) + 643731167;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.reverse((var4 ^ id_6253 ^ var1.hashCode() ^ var5 + Cls_113 + var8 * 47612587) + id_6253) ^ Cls_113);
            }

            String[] var9 = id_6255(new String(var7));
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
        } catch (Throwable var17) {
            throw new BootstrapMethodError(var17);
        }
    }

    private static String[] id_6255(String var0) {
        int var5 = 546159147;
        var5 = Integer.rotateLeft(var5 * -1362066011, 13) ^ 115013591;
        int var6 = var5 ^ 820757730;
        if ((var6 ^ var5) != 820757730) {
            int var10000 = (275152585 ^ var5) - -561063743;
        }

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
