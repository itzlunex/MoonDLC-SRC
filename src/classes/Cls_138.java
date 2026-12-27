package us.m0vy.moondlc.m0vyguard;

import net.minecraft.class_3532;

public final class Cls_138 implements Cls_412 {
    private static final int Cls_197 = 1981688556;
    private static final int id_2761 = 1188244147;

    private Cls_138() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static float id_2763(float var0, float var1, double var2, double var4, double var6, double var8, float var10) {
        double var11 = var6 - var2;
        double var13 = var8 - var4;
        float var15 = (float)(var11 * var11 + var13 * var13);
        float var16 = var1;
        if (var15 > 0.0025000002F) {
            float var17 = (float)class_3532.method_15349(var13, var11) * 57.295776F - 90.0F;
            float var18 = class_3532.method_15379(class_3532.method_15393(var0) - var17);
            if (95.0F < var18 && var18 < 265.0F) {
                var16 = var17 - 180.0F;
            } else {
                var16 = var17;
            }
        }

        if (var10 > 0.0F) {
            var16 = var0;
        }

        float var21 = class_3532.method_15393(var16 - var1);
        var16 = var1 + var21 * 0.3F;
        float var22 = class_3532.method_15393(var0 - var16);
        float var19 = 50.0F;
        if (Math.abs(var22) > var19) {
            var16 += var22 - Math.signum(var22) * var19;
        }

        return var16;
    }

    private static String id_1137(String var0, int var1, int var2, int var3) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ 2144401983 ^ var2 - var5) + id_2761, 5) ^ Cls_197 + var5 * -641220299);
        }

        return new String(var4);
    }

    public static float[] id_0510(double var0, float var2) {
        double var3 = class_3532.method_15338(var0 - var2);
        float var5;
        float var6;
        if (var3 >= -22.5 && var3 <= 22.5) {
            var5 = 1.0F;
            var6 = 0.0F;
        } else if (var3 > 22.5 && var3 <= 67.5) {
            var5 = 1.0F;
            var6 = -1.0F;
        } else if (var3 > 67.5 && var3 <= 112.5) {
            var5 = 0.0F;
            var6 = -1.0F;
        } else if (var3 > 112.5 && var3 <= 157.5) {
            var5 = -1.0F;
            var6 = -1.0F;
        } else if (var3 > 157.5 || var3 <= -157.5) {
            var5 = -1.0F;
            var6 = 0.0F;
        } else if (var3 < -22.5 && var3 >= -67.5) {
            var5 = 1.0F;
            var6 = 1.0F;
        } else if (var3 < -67.5 && var3 >= -112.5) {
            var5 = 0.0F;
            var6 = 1.0F;
        } else {
            var5 = -1.0F;
            var6 = 1.0F;
        }

        return new float[]{var5, var6};
    }

    private static String[] a71d0i01iczg(String var0) {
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
