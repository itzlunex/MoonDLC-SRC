package us.m0vy.moondlc.m0vyguard;

import java.awt.Color;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import net.minecraft.class_3532;

public class Cls_117 {
    private static final int vn9v9o2u = -1522645636;
    private static final int lf2pkrfem = -472213217;



    public static Color id_2397(Color var0, Color var1) {
        return id_2398(var0, var1, 1.0F);
    }

    private static String[] mva54x5dbze(String var0) {
        return var0.split("\u0002\u0013", -1);
    }

    private static CallSite rzy4fzf2gefro(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateLeft(var4 ^ vn9v9o2u ^ var1.hashCode() ^ var5 + lf2pkrfem ^ var8 * -986990393 ^ vn9v9o2u, 18) ^ lf2pkrfem
                );
            }

            String[] var9 = mva54x5dbze(new String(var7));
            int var10 = Integer.parseInt(var9[0]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[3], var11);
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

    public static float[] id_2399(int var0) {
        int[] var1 = id_2400(var0);
        return new float[]{var1[0] / 255.0F, var1[1] / 255.0F, var1[2] / 255.0F, var1[3] / 255.0F};
    }

    public static int[] id_2400(int var0) {
        return new int[]{var0 >> 16 & 0xFF, var0 >> 8 & 0xFF, var0 & 0xFF, var0 >> 24 & 0xFF};
    }

    public static int id_2401(int var0, int var1, float var2, float var3, float var4, float var5) {
        float var6 = 18.0F / var5;
        float var7 = (var4 + var2 / (var3 * var6)) % 1.0F;
        float var8 = (float)Math.sin(var7 * 3.141592653589793 * 2.0) * 0.5F + 0.5F;
        int var9 = var0 >> 24 & 0xFF;
        int var10 = var0 >> 16 & 0xFF;
        int var11 = var0 >> 8 & 0xFF;
        int var12 = var0 & 0xFF;
        int var13 = var1 >> 24 & 0xFF;
        int var14 = var1 >> 16 & 0xFF;
        int var15 = var1 >> 8 & 0xFF;
        int var16 = var1 & 0xFF;
        int var17 = (int)(var9 + (var13 - var9) * var8);
        int var18 = (int)(var10 + (var14 - var10) * var8);
        int var19 = (int)(var11 + (var15 - var11) * var8);
        int var20 = (int)(var12 + (var16 - var12) * var8);
        return var17 << 24 | var18 << 16 | var19 << 8 | var20;
    }

    public static Color id_2402(float var0, Color var1, Color var2) {
        if (var0 < 0.0F || var0 > 1.0F) {
            var0 %= 1.0F;
            if (var0 < 0.0F) {
                var0++;
            }
        }

        int var3 = (int)(var1.getRed() + (var2.getRed() - var1.getRed()) * var0);
        int var4 = (int)(var1.getGreen() + (var2.getGreen() - var1.getGreen()) * var0);
        int var5 = (int)(var1.getBlue() + (var2.getBlue() - var1.getBlue()) * var0);
        return new Color(var3, var4, var5);
    }

    public static Color id_2403(Color var0, Color var1, double var2) {
        return id_2404(var0, var1, (float)var2);
    }

    public static Color id_2398(Color var0, Color var1, float var2) {
        double var3 = System.currentTimeMillis() % 1000L / 1000.0;
        float var5 = (float)(Math.sin(var3 * 3.141592653589793 * 2.0) * 0.5 + 0.5);
        return id_1327(var0, var1, var2, var5);
    }

    public static int id_2405(int var0, int var1) {
        int var2 = var0 >> 16 & 0xFF;
        int var3 = var0 >> 8 & 0xFF;
        int var4 = var0 & 0xFF;
        int var5 = class_3532.method_15340(var1, 0, 255);
        return var5 << 24 | var2 << 16 | var3 << 8 | var4;
    }

    public static Color id_2404(Color var0, Color var1, float var2) {
        float var3 = 1.0F - class_3532.method_15363(var2, 0.0F, 1.0F);
        int var4 = var0.getRed();
        int var5 = var0.getGreen();
        int var6 = var0.getBlue();
        int var7 = var0.getAlpha();
        int var8 = var1.getRed();
        int var9 = var1.getGreen();
        int var10 = var1.getBlue();
        int var11 = var1.getAlpha();
        int var12 = Cls_798.id_2406(var4, var8, var3);
        int var13 = Cls_798.id_2406(var5, var9, var3);
        int var14 = Cls_798.id_2406(var6, var10, var3);
        int var15 = Cls_798.id_2406(var7, var11, var3);
        return new Color(var12, var13, var14, var15);
    }

    public static Color id_1861(int var0, int var1, Color... var2) {
        int var3 = (int)((System.currentTimeMillis() / var0 + var1) % 360L);
        var3 = (var3 > 180 ? 360 - var3 : var3) + 180;
        int var4 = (int)(var3 / 360.0F * var2.length);
        if (var4 == var2.length) {
            var4--;
        }

        Color var5 = var2[var4];
        Color var6 = var2[var4 == var2.length - 1 ? 0 : var4 + 1];
        return id_2404(var5, var6, var3 / 360.0F * var2.length - var4);
    }

    public static Color id_1327(Color var0, Color var1, float var2, float var3) {
        return new Color(id_2407(var0.getRGB(), var1.getRGB(), var2, var3), true);
    }

    public static int Cls_417(int var0, float var1) {
        int var2 = class_3532.method_15340((int)((var0 >> 16 & 0xFF) * var1), 0, 255);
        int var3 = var0 >> 8 & 0xFF;
        int var4 = var0 & 0xFF;
        int var5 = var0 >> 24 & 0xFF;
        return var5 << 24 | var2 << 16 | var3 << 8 | var4;
    }

    public static int Cls_620(int var0, int var1, float var2) {
        float var3 = 1.0F - class_3532.method_15363(var2, 0.0F, 1.0F);
        int var4 = var0 >> 24 & 0xFF;
        int var5 = var0 >> 16 & 0xFF;
        int var6 = var0 >> 8 & 0xFF;
        int var7 = var0 & 0xFF;
        int var8 = var1 >> 24 & 0xFF;
        int var9 = var1 >> 16 & 0xFF;
        int var10 = var1 >> 8 & 0xFF;
        int var11 = var1 & 0xFF;
        int var12 = Cls_798.id_2406(var4, var8, var3);
        int var13 = Cls_798.id_2406(var5, var9, var3);
        int var14 = Cls_798.id_2406(var6, var10, var3);
        int var15 = Cls_798.id_2406(var7, var11, var3);
        return var12 << 24 | var13 << 16 | var14 << 8 | var15;
    }

    public static Color id_2408(Color var0, int var1) {
        return new Color(var0.getRed(), var0.getGreen(), var0.getBlue(), class_3532.method_15340(var1, 0, 255));
    }

    public static int id_2407(int var0, int var1, float var2, float var3) {
        int var4 = var0 >> 24 & 0xFF;
        int var5 = var0 >> 16 & 0xFF;
        int var6 = var0 >> 8 & 0xFF;
        int var7 = var0 & 0xFF;
        int var8 = var1 >> 24 & 0xFF;
        int var9 = var1 >> 16 & 0xFF;
        int var10 = var1 >> 8 & 0xFF;
        int var11 = var1 & 0xFF;
        int var12 = (int)(var5 * var3 + var9 * (1.0F - var3));
        int var13 = (int)(var6 * var3 + var10 * (1.0F - var3));
        int var14 = (int)(var7 * var3 + var11 * (1.0F - var3));
        int var15 = (int)(var2 * 255.0F);
        return var15 << 24 | var12 << 16 | var13 << 8 | var14;
    }

    public static float[] id_2409(Color var0) {
        return new float[]{var0.getRed() / 255.0F, var0.getGreen() / 255.0F, var0.getBlue() / 255.0F, var0.getAlpha() / 255.0F};
    }
}
