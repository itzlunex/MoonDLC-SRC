package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import net.minecraft.class_10055;
import net.minecraft.class_1921;
import net.minecraft.class_2960;
import net.minecraft.class_3532;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_4597;
import net.minecraft.class_4608;
import net.minecraft.class_7833;
import net.minecraft.class_4587.class_4665;

public final class Cls_150 {
    private static final int id_2896 = 16;
    private static final float Cls_634 = 0.3125F;
    private static final float id_2897 = 0.0625F;
    private static ThreadLocal id_2898 = ThreadLocal.withInitial(Cls_042::new);
    private static final int kt8r7hp1 = 1076528081;
    private static final int ymkultkeefplh = 1487737415;

    private Cls_150() {
    }



    private static String[] kyds7tv2wlgjr(String var0) {
        return var0.split("\u0005\u0019", -1);
    }

    private static CallSite jpftb7asf0zft(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ kt8r7hp1 ^ var1.hashCode() ^ var5 + ymkultkeefplh + var8 * -264327175) + kt8r7hp1) ^ ymkultkeefplh
                );
            }

            String[] var9 = kyds7tv2wlgjr(new String(var7));
            int var10 = Integer.parseInt(var9[2]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[0], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[3], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[3], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }

    private static int id_2899(int var0, int var1) {
        int var2 = -896659892;
        var2 = Integer.rotateLeft(var2 * 896982895, 24) ^ 890001729;
        var2 = var0 ^ var2;
        var2 = Integer.rotateLeft(var1 ^ var2, 25);
        int var3 = var2 ^ -1881200482;
        if ((var3 ^ var2) != -1881200482) {
            int var10000 = (1162946258 ^ var2) + -985382311;
        }

        return Integer.rotateLeft(var0, var1);
    }

    public static boolean id_2900(CapesModule var0, class_4587 var1, class_4597 var2, int var3, class_10055 var4) {
        Cls_568 var5 = var0.id_2518(var4.field_53528);
        class_2960 var6 = var4.field_53520.comp_1627();
        if (var5 != null && var6 != null) {
            Cls_042 var7 = (Cls_042)id_2898.get();
            Cls_151(var5, var7);
            var1.method_22903();
            var1.method_46416(0.0F, 0.0F, 0.125F);
            var1.method_22907(class_7833.field_40714.rotationDegrees(6.0F));
            var1.method_22907(class_7833.field_40718.rotationDegrees(var4.field_53538 * 0.5F));
            var1.method_22907(class_7833.field_40716.rotationDegrees(180.0F - var4.field_53538 * 0.5F));
            class_4588 var8 = var2.getBuffer(class_1921.method_23578(var6));
            class_4665 var9 = var1.method_23760();

            for (int var10 = 0; var10 < 16; var10++) {
                id_2901(var8, var9, var3, var7, var10);
            }

            var1.method_22909();
            return true;
        } else {
            return false;
        }
    }

    private static void id_2901(class_4588 var0, class_4665 var1, int var2, Cls_042 var3, int var4) {
        int var5 = var4;
        int var6 = var4 + 1;
        float var7 = var3.Cls_615[var5];
        float var8 = var3.Cls_615[var6];
        float var9 = var3.id_0997[var5];
        float var10 = var3.id_0997[var6];
        float var11 = var9 - 0.0625F;
        float var12 = var10 - 0.0625F;
        float var13 = 0.03125F * (var4 + 1);
        float var14 = var13 + 0.03125F;
        id_2902(var0, var1, 0.3125F, var7, var11, 0.171875F, var13, var2, 0.0F, var3.id_0998[var5], var3.id_0697[var5]);
        id_2902(var0, var1, -0.3125F, var7, var11, 0.015625F, var13, var2, 0.0F, var3.id_0998[var5], var3.id_0697[var5]);
        id_2902(var0, var1, -0.3125F, var8, var12, 0.015625F, var14, var2, 0.0F, var3.id_0998[var6], var3.id_0697[var6]);
        id_2902(var0, var1, 0.3125F, var8, var12, 0.171875F, var14, var2, 0.0F, var3.id_0998[var6], var3.id_0697[var6]);
        id_2902(var0, var1, 0.3125F, var7, var9, 0.1875F, var13, var2, 0.0F, -var3.id_0998[var5], -var3.id_0697[var5]);
        id_2902(var0, var1, 0.3125F, var8, var10, 0.1875F, var14, var2, 0.0F, -var3.id_0998[var6], -var3.id_0697[var6]);
        id_2902(var0, var1, -0.3125F, var8, var10, 0.34375F, var14, var2, 0.0F, -var3.id_0998[var6], -var3.id_0697[var6]);
        id_2902(var0, var1, -0.3125F, var7, var9, 0.34375F, var13, var2, 0.0F, -var3.id_0998[var5], -var3.id_0697[var5]);
        id_2902(var0, var1, -0.3125F, var8, var10, 0.0F, var14, var2, -1.0F, 0.0F, 0.0F);
        id_2902(var0, var1, -0.3125F, var8, var12, 0.015625F, var14, var2, -1.0F, 0.0F, 0.0F);
        id_2902(var0, var1, -0.3125F, var7, var11, 0.015625F, var13, var2, -1.0F, 0.0F, 0.0F);
        id_2902(var0, var1, -0.3125F, var7, var9, 0.0F, var13, var2, -1.0F, 0.0F, 0.0F);
        id_2902(var0, var1, 0.3125F, var8, var12, 0.171875F, var14, var2, 1.0F, 0.0F, 0.0F);
        id_2902(var0, var1, 0.3125F, var8, var10, 0.1875F, var14, var2, 1.0F, 0.0F, 0.0F);
        id_2902(var0, var1, 0.3125F, var7, var9, 0.1875F, var13, var2, 1.0F, 0.0F, 0.0F);
        id_2902(var0, var1, 0.3125F, var7, var11, 0.171875F, var13, var2, 1.0F, 0.0F, 0.0F);
        if (var4 == 0) {
            id_2902(var0, var1, 0.3125F, var7, var9, 0.171875F, 0.03125F, var2, 0.0F, -1.0F, 0.0F);
            id_2902(var0, var1, -0.3125F, var7, var9, 0.015625F, 0.03125F, var2, 0.0F, -1.0F, 0.0F);
            id_2902(var0, var1, -0.3125F, var7, var11, 0.015625F, 0.0F, var2, 0.0F, -1.0F, 0.0F);
            id_2902(var0, var1, 0.3125F, var7, var11, 0.171875F, 0.0F, var2, 0.0F, -1.0F, 0.0F);
        }

        if (var4 == 15) {
            id_2902(var0, var1, 0.3125F, var8, var12, 0.328125F, 0.0F, var2, 0.0F, 1.0F, 0.0F);
            id_2902(var0, var1, -0.3125F, var8, var12, 0.171875F, 0.0F, var2, 0.0F, 1.0F, 0.0F);
            id_2902(var0, var1, -0.3125F, var8, var10, 0.171875F, 0.03125F, var2, 0.0F, 1.0F, 0.0F);
            id_2902(var0, var1, 0.3125F, var8, var10, 0.328125F, 0.03125F, var2, 0.0F, 1.0F, 0.0F);
        }
    }

    private static void id_2902(
        class_4588 var0, class_4665 var1, float var2, float var3, float var4, float var5, float var6, int var7, float var8, float var9, float var10
    ) {
        int var11 = Cls_302.id_2903(-737820634);
        var11 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var11;
        var11 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var11, 28);
        int var12 = var11 ^ 232329163;
        if ((var12 ^ var11) != 232329163) {
            int var10000 = Integer.rotateLeft(-639840275 ^ var11, 14) - 1713032430;
            var10000 = (int)(1976624833111583567L ^ var11 ^ 4526261773966875405L);
        }

        var0.method_56824(var1, var2, var3, var4)
            .method_1336(94418502 - 94418247, id_2899(1791359416 ^ 1782249912, 16), -1128757376 + 1128757631, 620865496 + -620865241)
            .method_22913(var5, var6)
            .method_22922(class_4608.field_21444)
            .method_60803(var7)
            .method_60831(var1, var8, var9, var10);
    }

    private static void Cls_151(Cls_568 var0, Cls_042 var1) {
        for (int var2 = 0; var2 <= 16; var2++) {
            var1.Cls_615[var2] = var0.id_2904(var2);
            var1.id_0997[var2] = var0.id_1939(var2);
        }

        for (int var8 = 0; var8 <= 16; var8++) {
            int var3 = Math.max(0, var8 - 1);
            int var4 = Math.min(16, var8 + 1);
            float var5 = var1.Cls_615[var4] - var1.Cls_615[var3];
            float var6 = var1.id_0997[var4] - var1.id_0997[var3];
            float var7 = class_3532.method_15355(var5 * var5 + var6 * var6);
            if (var7 < 1.0E-5F) {
                var1.id_0998[var8] = 0.0F;
                var1.id_0697[var8] = -1.0F;
            } else {
                var1.id_0998[var8] = var6 / var7;
                var1.id_0697[var8] = -var5 / var7;
            }
        }
    }
}
