package us.m0vy.moondlc.m0vyguard;

import java.awt.Color;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import net.minecraft.class_4587;
import org.joml.Vector4f;

public final class Cls_373 {
    public static final float id_3764 = 5.0F;
    public static Vector4f id_1780 = new Vector4f();
    private static final int wq6gvwiwz55m = 1344080396;
    private static final int z75ie5b8jt1 = 655503843;

    private Cls_373() {
    }



    public static Color Cls_699(float var0) {
        Color var1 = Cls_217.id_1905();
        int var2 = Math.round((86.0F + 40.0F * id_6421()) * var0);
        return new Color(var1.getRed(), var1.getGreen(), var1.getBlue(), var2);
    }

    private static CallSite pe4zl3lj5pq(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8]
                        ^ Integer.rotateLeft(var4 ^ wq6gvwiwz55m ^ var1.hashCode() ^ var5 + z75ie5b8jt1 ^ var8 * -1907635673 ^ wq6gvwiwz55m, 19)
                        ^ z75ie5b8jt1
                );
            }

            String[] var9 = im7vs9vlx3(new String(var7));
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

    private static float id_6421() {
        return Math.max(0.0F, Math.min(1.0F, HUDModule.id_4115() / 100.0F));
    }

    public static int id_6422(float var0) {
        return id_1788(var0).getRGB();
    }

    public static void id_5828(class_4587 var0, float var1, float var2, float var3, String var4, String var5, Cls_148 var6, float var7) {
        id_1783(var0, var1, var2, var3, var4, var5, var6, var7, 1.0F);
    }

    private static String[] im7vs9vlx3(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    public static void id_5788(class_4587 var0, float var1, float var2, float var3, String var4, String var5, float var6) {
        id_1783(var0, var1, var2, var3, var4, var5, Cls_121.Cls_517, var6, 1.0F);
    }

    private static int id_0452(float var0, float var1) {
        float var2 = 0.82F + id_6421() * 0.78F;
        return Math.round(255.0F * Math.min(0.85F, var0 * var2) * var1);
    }

    public static void id_4282(class_4587 var0, float var1, float var2, float var3, float var4, float var5, float var6) {
        if (HUDModule.id_1884()) {
            float var12 = 7.0F;
            Cls_691 var13 = new Cls_691(var6 * var12 / 2.0F, var6 * var12 / 2.0F, var6 * var12 / 2.0F, var6 * var12 / 2.0F);
            Cls_349 var14 = Cls_349.Cls_121.id_0249(255.0F * var5);
            Cls_097.id_1981(
                var0,
                var1,
                var2,
                var3,
                var4,
                var13,
                var14,
                var5,
                25.0F + (var4 == 240.0F ? 2.0F : 1.0F),
                var14.id_0249(255.0F),
                1.0F,
                true,
                0.0F,
                0.08F,
                var12,
                false
            );
            Cls_691 var10 = Cls_691.all(var6);
            Cls_349 var11 = Cls_312.id_2365().id_0249(51.0F * var5);
            Cls_097.id_1989(var0, var1, var2, var3, var4, var12, var10, var11);
        } else {
            float var7 = id_6421();
            int var8 = HUDModule.id_1887() ? Math.round(255.0F * var5) : Math.round((82.0F + 92.0F * var7) * var5);
            int var9 = HUDModule.id_1887() ? 10 : 15;
            Cls_058.id_1192.id_1790(var0, var1, var2, var3, var4, var6, new Color(var9, var9, var9, var8));
        }
    }

    public static Color id_5657(float var0) {
        return new Color(170, 170, 170, Math.round(255.0F * var0));
    }

    public static float id_1794(String var0, String var1) {
        return 9.0F + Cls_121.id_2586.id_1795(var0, 6.5F) + 8.0F + Cls_121.Cls_517.id_1795(var1, 9.0F) + 8.0F;
    }

    public static void Cls_550(class_4587 var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7) {
        Cls_058.id_1192.id_1790(var0, var1, var2, var3, var4, var5, new Color(0, 0, 0, id_0452(var6, var7)));
    }

    public static Color id_1788(float var0) {
        return new Color(255, 255, 255, Math.round(255.0F * var0));
    }

    public static void id_1779(class_4587 var0, float var1, float var2, float var3, float var4, float var5) {
        id_4282(var0, var1, var2, var3, var4, var5, 5.0F);
    }

    public static void id_1781(class_4587 var0, float var1, float var2, float var3, float var4) {
        Cls_058.id_1192.id_1790(var0, var1, var2, var3, 0.8F, 0.0F, new Color(255, 255, 255, Math.round((5.0F - id_6421()) * var4)));
    }

    public static void id_0044(class_4587 var0, float var1, float var2, float var3, float var4, Vector4f var5, float var6, float var7) {
        Cls_058.id_1192.Cls_207(var0, var1, var2, var3, var4, var5, new Color(0, 0, 0, id_0452(var6, var7)));
    }

    public static Color id_1793(float var0) {
        return Cls_117.id_2408(Cls_217.id_1905(), Math.round(255.0F * var0));
    }

    public static void id_1783(class_4587 var0, float var1, float var2, float var3, String var4, String var5, Cls_148 var6, float var7, float var8) {
        float var9 = 9.0F;
        float var10 = var6.id_1795(var5, var9);
        float var11 = var1 + 7.0F;
        float var12 = var1 + var3 - 8.0F - var10;
        float var13 = var11 * (1.0F - var8) + var12 * var8;
        float var14 = var1 + 7.0F + var10 + 4.5F;
        float var15 = var1 + 9.0F;
        float var16 = var14 * (1.0F - var8) + var15 * var8;
        Cls_121.id_2586.id_1789(var0, var4, var16, var2 + 5.05F, 6.5F, id_1788(var7), 0.0F);
        if (var6 == Cls_121.Cls_517) {
            var6.id_0861(var0, var5, var13, var2 + 3.6F, var9, id_1793(var7), id_1793(var7), 1.1F);
        } else {
            var6.id_1789(var0, var5, var13, var2 + 3.6F, var9, id_1793(var7), 0.0F);
        }
    }

    public static Color id_6423(float var0) {
        return Cls_117.id_2408(Cls_217.id_1905(), Math.round((95.0F + 40.0F * id_6421()) * var0));
    }
}
