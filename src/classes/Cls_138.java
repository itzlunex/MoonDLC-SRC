package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import net.minecraft.class_3532;

public final class Cls_138 implements Cls_412 {
    private static final int Cls_197 = 1981688556;
    private static final int id_2761 = 1188244147;
    private static final int Cls_804 = 2111677629;
    private static final int id_2762 = -1982336373;
    private static final int teyuxo2wt = -1343236869;
    private static final int pwf8gfaqd6zr = 532752017;

    private Cls_138() {
        throw new UnsupportedOperationException("Utility".concat(" class"));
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
        try {
            int var6 = 444790613;
            var6 = Integer.rotateLeft(var6 * -1228465157, 24) ^ 1206552908;
            var6 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var6;
            var6 = Integer.rotateLeft(var2 ^ var6, 23);
            int var7 = var6 ^ -340326618;
            if ((var7 ^ var6) != -340326618) {
                int var10000 = (-248123277 ^ var6) + 1629791289;
            }

            if ((682 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var8) {
            throw null;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ 2144401983 ^ var2 - var5) + id_2761, 5) ^ Cls_197 + var5 * -641220299);
        }

        return new String(var4);
    }

    private static String[] id_2764(String var0) {
        int var5 = 631170511;
        var5 = Integer.rotateLeft(var5 * 531021017, 23) ^ 1088552081;
        int var6 = var5 ^ 1035235841;
        if ((var6 ^ var5) != 1035235841) {
            int var10000 = (405444558 ^ var5) - 688449281;
        }

        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static CallSite x0spnnuc8(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ teyuxo2wt ^ var1.hashCode() ^ var5 + pwf8gfaqd6zr + var8 * -646301519) + teyuxo2wt) ^ pwf8gfaqd6zr
                );
            }

            String[] var9 = a71d0i01iczg(new String(var7));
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

    private static CallSite id_2765(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -2121742047;
            var15 = Integer.rotateLeft(var15 * -148956873, 6) ^ -2068473085;
            var15 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var15, 5);
            var15 = Integer.rotateRight((var2 != null ? System.identityHashCode(var2) : 0) ^ var15, 9);
            int var16 = var15 ^ 588800847;
            if ((var16 ^ var15) != 588800847) {
                int var10000 = (-1567577490 ^ var15) - 1344460566;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateLeft(var4 ^ Cls_804 ^ var1.hashCode() ^ var5 + id_2762 ^ var8 * 1159281913 ^ Cls_804, 12) ^ id_2762);
            }

            String[] var9 = id_2764(new String(var7));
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
        } catch (Throwable var17) {
            throw new BootstrapMethodError(var17);
        }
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
