package us.m0vy.moondlc.m0vyguard;

import java.awt.Color;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.regex.Pattern;
import net.minecraft.class_3532;

public final class Cls_424 {
    public static int id_7177;
    private static Pattern id_5981 = Pattern.compile("(?i)§[0-9A-FK-OR]");
    private static final int mquj675z = 1053085587;
    private static final int s17so0g1pg = -950438445;

    private Cls_424() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }



    public static int Cls_335(int var0, float var1) {
        return id_3733(id_5162(var0), id_5163(var0), id_5164(var0), Math.round(id_5165(var0) * var1));
    }

    public static float[] id_7178(int var0) {
        return new float[]{id_7179(var0), id_7180(var0), id_7181(var0), id_7182(var0)};
    }

    public static int[] id_7183(int var0) {
        return new int[]{id_5162(var0), id_5163(var0), id_5164(var0), id_5165(var0)};
    }

    public static float[] id_7184(int var0) {
        return new float[]{id_7179(var0), id_7180(var0), id_7181(var0)};
    }

    public static int id_5163(int var0) {
        return var0 >> 8 & 0xFF;
    }

    private static CallSite kqy5dn6h(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ mquj675z ^ var1.hashCode() ^ var5 + s17so0g1pg + var8 * 1284018073) + mquj675z) ^ s17so0g1pg
                );
            }

            String[] var9 = s630xdc1d(new String(var7));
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

    public static int id_5164(int var0) {
        return var0 & 0xFF;
    }

    public static int id_5162(int var0) {
        return var0 >> 16 & 0xFF;
    }

    public static int id_5165(int var0) {
        return var0 >> 24 & 0xFF;
    }

    public static float id_7182(int var0) {
        return id_5165(var0) / 255.0F;
    }

    public static int id_7185(int var0) {
        return Cls_126.getInstance().getThemeManager().id_1646(var0).id_2231();
    }

    public static Cls_259 id_7186(String var0, Cls_259 var1) {
        if (!id_4154(var0)) {
            return var1;
        }

        int var2 = Integer.parseInt(var0, 16);
        int var3 = var2 >> 16 & 0xFF;
        int var4 = var2 >> 8 & 0xFF;
        int var5 = var2 & 0xFF;
        return new Cls_259(new Color(var3, var4, var5));
    }

    public static Cls_259 id_7187(int var0, int var1, Cls_259 var2, Cls_259 var3) {
        int var4 = (int)((System.currentTimeMillis() / var0 + var1) % 360L);
        var4 = (var4 >= 180 ? 360 - var4 : var4) * 2;
        return id_7188(var2, var3, var4 / 360.0F);
    }

    public static Cls_259 id_1647(int var0, int var1, Cls_259... var2) {
        int var3 = (int)((System.currentTimeMillis() / var0 + var1) % 360L);
        var3 = (var3 > 180 ? 360 - var3 : var3) + 180;
        int var4 = (int)(var3 / 360.0F * var2.length);
        if (var4 == var2.length) {
            var4--;
        }

        Cls_259 var5 = var2[var4];
        Cls_259 var6 = var2[var4 == var2.length - 1 ? 0 : var4 + 1];
        return id_7188(var5, var6, var3 / 360.0F * var2.length - var4);
    }

    private static String[] s630xdc1d(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    public static String id_7189(Cls_259 var0) {
        int var1 = var0.id_2231();
        return String.format("%06X", var1 & 16777215);
    }

    public static String id_4139(String var0) {
        return var0 != null && !var0.isEmpty() ? id_5981.matcher(var0).replaceAll("") : null;
    }

    public static Cls_259 id_7188(Cls_259 var0, Cls_259 var1, float var2) {
        return var0.id_5171(var1, var2);
    }

    public static float id_7180(int var0) {
        return id_5163(var0) / 255.0F;
    }

    public static float id_7179(int var0) {
        return id_5162(var0) / 255.0F;
    }

    public static int[] id_0621(int var0) {
        return new int[]{id_5162(var0), id_5163(var0), id_5164(var0)};
    }

    public static float id_7181(int var0) {
        return id_5164(var0) / 255.0F;
    }

    private static int id_3733(int var0, int var1, int var2, int var3) {
        return class_3532.method_15340(var3, 0, 255) << 24
            | class_3532.method_15340(var0, 0, 255) << 16
            | class_3532.method_15340(var1, 0, 255) << 8
            | class_3532.method_15340(var2, 0, 255);
    }

    public static boolean id_4154(String var0) {
        return var0 != null && var0.matches("(?i)^[a-f0-9]{6}$");
    }
}
