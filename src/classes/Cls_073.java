package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.platform.GlStateManager.class_4534;
import com.mojang.blaze3d.platform.GlStateManager.class_4535;
import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import net.minecraft.class_10142;
import net.minecraft.class_1309;
import net.minecraft.class_243;
import net.minecraft.class_286;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_4587;
import net.minecraft.class_293.class_5596;
import org.joml.Matrix4f;
import org.joml.Quaternionf;

public class Cls_073 extends Cls_493 {
    private float Cls_789 = 0.0F;
    private float Cls_287 = 0.0F;
    private static final int id_1490 = 2056698235;
    private static final int id_1491 = 1049260738;
    private static final int ycsa13he8 = -996202227;
    private static final int p2p0x1933g = 1318057947;



    private void Cls_626(class_287 var1, class_4587 var2, float var3, float var4, float var5, float var6, int var7, float var8, float var9, float var10) {
        var2.method_22903();
        var2.method_46416(var3, var4, var5);
        var2.method_22907(new Quaternionf().rotationY((float)Math.toRadians(var9)));
        var2.method_22907(new Quaternionf().rotationX((float)Math.toRadians(var10)));
        Matrix4f var11 = var2.method_23760().method_23761();
        int var12 = var7 >> 16 & 0xFF;
        int var13 = var7 >> 8 & 0xFF;
        int var14 = var7 & 0xFF;
        int var15 = (int)((var7 >> 24 & 0xFF) * var8);
        float var16 = var6 / 2.0F;
        this.id_1492(var1, var11, -var16, -var16, var16, var16, -var16, var16, var16, var16, var16, -var16, var16, var16, var12, var13, var14, var15);
        this.id_1492(
            var1,
            var11,
            -var16,
            -var16,
            -var16,
            -var16,
            var16,
            -var16,
            var16,
            var16,
            -var16,
            var16,
            -var16,
            -var16,
            (int)(var12 * 0.9),
            (int)(var13 * 0.9),
            (int)(var14 * 0.9),
            var15
        );
        this.id_1492(
            var1,
            var11,
            -var16,
            -var16,
            -var16,
            -var16,
            -var16,
            var16,
            -var16,
            var16,
            var16,
            -var16,
            var16,
            -var16,
            (int)(var12 * 0.8),
            (int)(var13 * 0.8),
            (int)(var14 * 0.8),
            var15
        );
        this.id_1492(
            var1,
            var11,
            var16,
            -var16,
            -var16,
            var16,
            var16,
            -var16,
            var16,
            var16,
            var16,
            var16,
            -var16,
            var16,
            (int)(var12 * 0.8),
            (int)(var13 * 0.8),
            (int)(var14 * 0.8),
            var15
        );
        this.id_1492(
            var1,
            var11,
            -var16,
            var16,
            -var16,
            -var16,
            var16,
            var16,
            var16,
            var16,
            var16,
            var16,
            var16,
            -var16,
            (int)Math.min(255.0, var12 * 1.1),
            (int)Math.min(255.0, var13 * 1.1),
            (int)Math.min(255.0, var14 * 1.1),
            var15
        );
        this.id_1492(
            var1,
            var11,
            -var16,
            -var16,
            -var16,
            var16,
            -var16,
            -var16,
            var16,
            -var16,
            var16,
            -var16,
            -var16,
            var16,
            (int)(var12 * 0.7),
            (int)(var13 * 0.7),
            (int)(var14 * 0.7),
            var15
        );
        var2.method_22909();
    }

    @Override
    public void id_0448() {
    }

    @Override
    public void Cls_562(Cls_657 var1) {
        if (this.id_1493() != null && !(this.id_1494() <= 0.0F)) {
            class_1309 var2 = this.id_1493();
            TargetEspModule var3 = TargetEspModule.Cls_479();
            float var4 = var3.id_1495().id_0175();
            float var5 = var3.id_1496().id_0175();
            float var6 = var3.id_1497().id_0175();
            float var7 = var3.id_1498().id_0175();
            float var8 = var3.id_1499().id_0175();
            this.Cls_789 += var6;
            this.Cls_287 += var6 * 0.375F;
            class_4587 var9 = var1.id_0335();
            float var10 = var1.id_0333();
            class_243 var11 = this.id_1500(var2);
            class_243 var12 = mc.field_1773.method_19418().method_19326();
            class_243 var13 = var11.method_1020(var12);
            var9.method_22903();
            var9.method_22904(var13.field_1352, var13.field_1351, var13.field_1350);
            RenderSystem.enableBlend();
            RenderSystem.blendFuncSeparate(class_4535.SRC_ALPHA, class_4534.ONE, class_4535.ONE, class_4534.ZERO);
            RenderSystem.disableCull();
            RenderSystem.disableDepthTest();
            RenderSystem.depthMask(false);
            RenderSystem.setShader(class_10142.field_53876);
            int var14 = (int)var4;
            float var15 = this.id_1501(var10);
            float var16 = var5 * var15;
            float var17 = (mc.field_1724.field_6012 + var10) * 0.15F;
            float var18 = var2.method_17682();
            float var19 = var2.method_17681();
            float var20 = var19 * 0.5F;
            int var21 = this.id_1502(var2).getRGB();
            float var22 = this.id_1494();
            class_289 var23 = class_289.method_1348();
            class_287 var24 = var23.method_60827(class_5596.field_27379, class_290.field_1576);

            for (int var25 = 0; var25 < var14; var25++) {
                float var26 = (float)Math.sin(var25 * 1.7F + 0.3F) * 0.5F + 0.5F;
                float var27 = (float)Math.cos(var25 * 2.3F + 0.7F) * 0.5F + 0.5F;
                float var28 = (float)Math.sin(var25 * 3.1F + 1.1F) * 0.5F + 0.5F;
                float var29 = var25 * (360.0F / var14) + var26 * 12.0F;
                float var30 = (var17 + mc.field_1724.field_6012) * var7 + var29;
                float var31 = (var20 + 0.25F + var28 * 0.15F) * var8 * var15;
                float var32 = var31 * (float)Math.cos(Math.toRadians(var30));
                float var33 = var31 * (float)Math.sin(Math.toRadians(var30));
                float var34 = (float)Math.sin(var17 * 0.05F + var25 * 0.3F) * 0.1F;
                float var35 = var27 * var18 * 1.05F + var34;
                this.Cls_626(var24, var9, var32, var35, var33, var16, var21, var22 * 0.5F, this.Cls_789, this.Cls_287);
            }

            class_286.method_43433(var24.method_60800());
            RenderSystem.defaultBlendFunc();
            RenderSystem.depthMask(true);
            RenderSystem.enableDepthTest();
            RenderSystem.enableCull();
            var9.method_22909();
        }
    }

    private void id_1492(
        class_287 var1,
        Matrix4f var2,
        float var3,
        float var4,
        float var5,
        float var6,
        float var7,
        float var8,
        float var9,
        float var10,
        float var11,
        float var12,
        float var13,
        float var14,
        int var15,
        int var16,
        int var17,
        int var18
    ) {
        var1.method_22918(var2, var3, var4, var5).method_1336(var15, var16, var17, var18);
        var1.method_22918(var2, var6, var7, var8).method_1336(var15, var16, var17, var18);
        var1.method_22918(var2, var9, var10, var11).method_1336(var15, var16, var17, var18);
        var1.method_22918(var2, var3, var4, var5).method_1336(var15, var16, var17, var18);
        var1.method_22918(var2, var9, var10, var11).method_1336(var15, var16, var17, var18);
        var1.method_22918(var2, var12, var13, var14).method_1336(var15, var16, var17, var18);
    }

    private static CallSite er9ehkzgdtfl(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ ycsa13he8 ^ var1.hashCode() ^ var5 + p2p0x1933g + var8 * -1289447301) + ycsa13he8) ^ p2p0x1933g
                );
            }

            String[] var9 = j7rzlx02d5c34y(new String(var7));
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

    private static String[] j7rzlx02d5c34y(String var0) {
        return var0.split("\u0004\u0018", -1);
    }

    private Color id_1502(class_1309 var1) {
        int var8 = id_0478.id_1503(-1288031223);
        var8 = Integer.rotateLeft(System.identityHashCode(this) ^ var8, 18);
        var8 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var8;
        int var9 = var8 ^ 659855647;
        if ((var9 ^ var8) != 659855647) {
            int var10000 = (Integer.rotateRight(-1804686058 ^ var8, 5) - -37448475) * -1804686057;
        }

        Color var2 = id_1504().id_1505();
        if (var1.field_6235 > 0) {
            Color var3 = new Color(
                id_1506(-528880116) ^ 813145848, -1663569127 + 1663569177, Integer.reverse(-528560443) ^ -1552712139, Integer.rotateLeft(734199212 ^ 742063532, 13)
            );
            float var4 = var1.field_6235 / Float.intBitsToFloat(-1426820965 - 1775530139);
            int var5 = (int)(var3.getRed() * var4 + var2.getRed() * (1.0F - var4));
            int var6 = (int)(var3.getGreen() * var4 + var2.getGreen() * (1.0F - var4));
            int var7 = (int)(id_1507(var3) * var4 + var2.getBlue() * (1.0F - var4));
            return new Color(var5, var6, var7, 1173344080 + -1173343825);
        } else {
            return var2;
        }
    }

    private static TargetEspModule id_1504() {
        int var0 = id_0478.id_1503(-1174407638);
        int var1 = var0 ^ -1628596695;
        if ((var1 ^ var0) != -1628596695) {
            int var10000 = Integer.rotateRight(655515651 ^ var0, 7) + -1080606824;
        }

        return TargetEspModule.Cls_479();
    }

    private static int id_1507(Color var0) {
        int var1 = -778346892;
        var1 = Integer.rotateLeft(var1 * -1458915599, 5) ^ 1885983627;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 10);
        int var2 = var1 ^ -360834020;
        if ((var2 ^ var1) != -360834020) {
            int var10000 = (1004880488 ^ var1) - -551810349;
        }

        return var0.getBlue();
    }

    private static CallSite id_1508(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -267671771;
            var15 = Integer.rotateLeft(var15 * 1080301329, 18) ^ -748547505;
            var15 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var15, 27);
            var15 = (var2 != null ? System.identityHashCode(var2) : 0) ^ var15;
            int var16 = var15 ^ 383173611;
            if ((var16 ^ var15) != 383173611) {
                int var10000 = (-421698354 ^ var15) - 745800312;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.reverse((var4 ^ id_1490 ^ var1.hashCode() ^ var5 + id_1491 + var8 * 1638625843) + id_1490) ^ id_1491);
            }

            String[] var9 = id_1509(new String(var7));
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

    private static String[] id_1509(String var0) {
        int var1 = id_0478.id_1503(1644499358);
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 13);
        int var2 = var1 ^ 1751387330;
        if ((var2 ^ var1) != 1751387330) {
            int var10000 = (Integer.rotateLeft(174136668 ^ var1, 4) - 1176513887) * 174136669;
        }

        return var0.split("\u0001\u0015", -1);
    }

    private static int id_1506(int var0) {
        int var1 = 769466435;
        var1 = Integer.rotateLeft(var1 * -914061987, 14) ^ 1424497845;
        var1 = Integer.rotateLeft(var0 ^ var1, 3);
        int var2 = var1 ^ 454394745;
        if ((var2 ^ var1) != 454394745) {
            int var10000 = (919118650 ^ var1) - 566751503;
        }

        return Integer.reverse(var0);
    }
}
