package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import net.minecraft.class_5944;
import net.minecraft.class_4668.class_5942;

public class Cls_668 extends class_5942 {
    private final Cls_733 id_9618;
    private static final int cwx1qsatrjpk = -347265759;
    private static final int zhvdic6w8v5v = -777385866;

    public Cls_668(Cls_733 var1) {
        super(var1.id_10025);
        this.id_9618 = var1;
    }



    public void method_23516() {
        super.method_23516();
        class_5944 var1 = RenderSystem.getShader();
        if (var1 != null) {
            this.id_9618.Cls_756(var1);
        }
    }

    private static String[] efi58jlive(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static CallSite nit7jswit(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8]
                        ^ Integer.rotateLeft(var4 ^ cwx1qsatrjpk ^ var1.hashCode() ^ var5 + zhvdic6w8v5v ^ var8 * -1797992037 ^ cwx1qsatrjpk, 17)
                        ^ zhvdic6w8v5v
                );
            }

            String[] var9 = efi58jlive(new String(var7));
            int var10 = Integer.parseInt(var9[3]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[2], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[1], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[1], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }
}
