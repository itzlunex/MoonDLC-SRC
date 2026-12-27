package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.platform.GlStateManager.class_4534;
import com.mojang.blaze3d.platform.GlStateManager.class_4535;
import com.mojang.blaze3d.systems.RenderSystem;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.class_10142;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_243;
import net.minecraft.class_286;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_3532;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_7833;
import net.minecraft.class_293.class_5596;
import org.joml.Matrix4f;

public final class Cls_746 extends Cls_493 {
    private static final float[][] id_8757 = new float[0][0];
    private static final float[][] id_6190 = new float[0][0];
    private static final float[][] Cls_337 = new float[0][0];
    private static final float[][] id_10774 = new float[0][0];
    private final double[] Cls_792 = new double[3];
    private final double[] id_5493 = new double[3];
    private final double[] id_0482 = new double[3];
    private final long[] id_9482 = new long[3];
    private final long[] id_10775 = new long[3];
    private final int[] id_6026 = new int[8];
    private final int[] id_1233 = new int[8];
    private final long id_10776 = System.nanoTime();
    private int id_5463 = -2147483648;
    private int id_5438 = 1;
    private int id_10777 = 1;
    private int id_0483 = -2147483648;
    private long id_6169 = -9223372036854775808L;
    private int id_9701 = -2147483648;
    private int id_5053;
    private static final int Cls_167 = 592002071;
    private static final int id_10778 = 1534065020;

    private static void id_10779() {
        Cls_834.id_0022();
    }

    private void id_0321(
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
        int var12,
        int var13,
        int var14,
        int var15
    ) {
        id_4086(var1, var2, var3, var4, var5).method_1336(var12, var13, var14, var15);
        var1.method_22918(var2, var6, var7, var8).method_1336(var12, var13, var14, var15);
        id_10780(var1, var2, var9, var10, var11).method_1336(var12, var13, var14, var15);
    }

    private static boolean id_4414(Cls_575 var0, String var1) {
        return var0.id_1907(var1);
    }

    private static String id_1559(String var0, int var1, int var2, int var3) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft((var1 ^ var3 ^ -2061712333) + Cls_167 ^ Integer.reverse(var2 + var5 * -1603720413), 11) - id_10778);
        }

        return new String(var4);
    }

    private void id_5947(
        class_287 var1,
        Matrix4f var2,
        float var3,
        float var4,
        float var5,
        int var6,
        int var7,
        int var8,
        int var9,
        float var10,
        float var11,
        float var12,
        float var13,
        int var14,
        int var15,
        int var16,
        int var17,
        int var18,
        int var19
    ) {
        float var20 = var3 - (var9 == 0 ? var6 * var10 : 0.0F);
        float var21 = var4 - (var9 == 1 ? var7 * var10 : 0.0F);
        float var22 = var5 - (var9 == 2 ? var8 * var10 : 0.0F);
        float var23 = 1.0F - var12;
        float var24 = var9 == 0 ? (var3 + var20) * 0.5F : var6 * var11 * var23;
        float var25 = var9 == 1 ? (var4 + var21) * 0.5F : var7 * var11 * var23;
        float var26 = var9 == 2 ? (var5 + var22) * 0.5F : var8 * var11 * var23;
        float var27 = var3;
        float var28 = var4;
        float var29 = var5;

        for (int var30 = 1; var30 <= var14; var30++) {
            float var31 = (float)var30 / var14;
            float var32 = 1.0F - var31;
            float var33 = var32 * var32;
            float var34 = 2.0F * var32 * var31;
            float var35 = var31 * var31;
            float var36 = var33 * var3 + var34 * var24 + var35 * var20;
            float var37 = var33 * var4 + var34 * var25 + var35 * var21;
            float var38 = var33 * var5 + var34 * var26 + var35 * var22;
            this.id_8576(var1, var2, var27, var28, var29, var36, var37, var38, var13, var15, var16, var17, var18, var19);
            if (var30 == var14) {
                this.id_10784(var1, var2, var36, var37, var38, var13, var15, var16, var17, var18, var19);
            }

            var27 = var36;
            var28 = var37;
            var29 = var38;
        }
    }

    private float id_3159(long var1, TargetEspModule var3) {
        float var4 = var3.id_3188().id_0175();
        if (var4 <= 0.001F) {
            return 1.0F;
        }

        double var5 = this.id_10785(var1) * var3.id_8201().id_0175() * 6.2831854820251465;
        return 1.0F + (float)Math.sin(var5) * var4;
    }

    private void id_2024(TargetEspModule var1) {
        if (var1.id_8206().id_0179()) {
            for (int var5 = 0; var5 < 8; var5++) {
                int var6 = var1.id_8186(var5 * 45, 255).getRGB();
                this.id_6026[var5] = var6;
                this.id_1233[var5] = var6;
            }
        } else {
            int var2 = var1.id_7195().id_0337().Cls_623();
            int var3 = var1.id_2781().id_0337().Cls_623();

            for (int var4 = 0; var4 < 8; var4++) {
                this.id_6026[var4] = var2;
                this.id_1233[var4] = var3;
            }
        }
    }

    private static String id_5184(String var0, int var1, int var2, int var3) {
        return id_1559(var0, var1, var2, var3);
    }

    private void id_5909(int var1, TargetEspModule var2, long var3) {
        if (Cls_834.id_0025()) {
            throw null;
        }

        if (this.id_9701 == var1 && this.id_5053 > 0) {
            int var5 = this.id_5053;
            this.id_9701 = -2147483648;
            this.id_5053 = 0;

            for (int var6 = 0; var6 < var5; var6++) {
                this.id_2837(var1, var2, var3);
            }
        }
    }

    @Override
    public void id_0448() {
        class_1309 var1 = this.id_1493();
        if (var1 == null || var1.method_31481()) {
            this.id_5463 = -2147483648;
        }
    }

    private static Cls_575 Cls_779(TargetEspModule var0) {
        return var0.id_8205();
    }

    private static boolean id_10786() {
        return Cls_834.id_0021();
    }

    public void id_8173(class_1297 var1) {
        if (!Cls_834.id_0021()) {
            id_10779();
            throw null;
        }

        if (var1 instanceof class_1309 var2 && !id_10787(var2)) {
            int var3 = id_7540(var2);
            class_1309 var4 = this.id_1493();
            if (var4 != null && var4.method_5628() == var3) {
                TargetEspModule var5 = id_10788();
                long var6 = System.nanoTime();
                if (this.id_5463 != var3) {
                    id_10561(this, var3);
                }

                this.id_5909(var3, var5, var6);
                id_6469(this, var3, var5, var6);
            } else {
                if (this.id_9701 != var3) {
                    this.id_9701 = var3;
                    this.id_5053 = 0;
                }

                this.id_5053 = Math.min(8, this.id_5053 + 1);
            }
        }
    }

    @Override
    public void Cls_562(Cls_657 var1) {
        class_1309 var2 = this.id_1493();
        float var3 = this.id_1494();
        if (var2 != null && !var2.method_31481() && !(var3 <= 0.001F)) {
            int var4 = var2.method_5628();
            if (this.id_5463 != var4) {
                this.id_0206(var4);
            }

            TargetEspModule var5 = TargetEspModule.Cls_479();
            long var6 = System.nanoTime();
            this.id_5909(var4, var5, var6);
            double var8 = this.Cls_454(0, var6, var5) + var5.id_8164().id_0175();
            double var10 = this.Cls_454(1, var6, var5) + var5.id_8197().id_0175();
            double var12 = this.Cls_454(2, var6, var5);
            var10 += this.id_10785(var6) * var5.id_8202().id_0175() % 360.0;
            float var14 = var1.id_0333();
            float var15 = Math.max(0.0F, class_3532.method_16439(var14, this.id_8360, (float)id_8358.id_1127()));
            float var16 = this.id_3159(var6, var5);
            float var17 = var15 * var16;
            if (!(var17 <= 0.001F)) {
                float var18 = var5.id_7842().id_0175() * var17;
                float var19 = var18 * 0.5F;
                float var20 = var5.id_8194().id_0175() / 100.0F;
                float var21 = Math.min(var19, var18 * var20);
                float var22 = var5.id_7666().id_0175() * var17;
                float var23 = var5.id_8198().id_0175();
                int var24 = class_3532.method_15340(Math.round(var5.id_8199().id_0175()), 3, 10);
                int var25 = class_3532.method_15340(Math.round(var5.id_8196().id_0175()), 6, 16);
                this.id_2024(var5);
                float var26 = this.id_10789(var6, var4, var5);
                int var27 = var5.id_2841().id_0337().Cls_623();
                float var28 = class_3532.method_15363(var3 * var5.id_8167().id_0175(), 0.0F, 1.0F);
                class_243 var29 = this.id_1500(var2);
                class_243 var30 = var1.id_2095().method_19326();
                class_4587 var31 = var1.id_0335();
                var31.method_22903();

                try {
                    var31.method_22904(
                        var29.field_1352 - var30.field_1352,
                        var29.field_1351 - var30.field_1351 + var2.method_17682() * var5.id_4419().id_0175() / 100.0F,
                        var29.field_1350 - var30.field_1350
                    );
                    if (var5.id_5938().id_0179()) {
                        var31.method_22907(class_7833.field_40716.rotationDegrees(-var1.id_2095().method_19330()));
                    }

                    var31.method_22907(class_7833.field_40714.rotationDegrees((float)var8));
                    var31.method_22907(class_7833.field_40716.rotationDegrees((float)var10));
                    var31.method_22907(class_7833.field_40718.rotationDegrees((float)var12));
                    RenderSystem.enableBlend();
                    RenderSystem.disableCull();
                    RenderSystem.depthMask(false);
                    if (var5.id_7976().id_0179()) {
                        RenderSystem.disableDepthTest();
                    } else {
                        RenderSystem.enableDepthTest();
                    }

                    RenderSystem.setShader(class_10142.field_53876);
                    float var32 = var5.id_8200().id_0175();
                    if (var32 > 0.001F) {
                        RenderSystem.blendFunc(class_4535.SRC_ALPHA, class_4534.ONE);
                        float var33 = var5.id_1820().id_0175();
                        int var34 = Math.max(3, var24 / 2 + 1);
                        int var35 = Math.max(6, var25 - 4);
                        this.id_10790(
                            var31.method_23760().method_23761(),
                            var19,
                            var21,
                            var22 * var33 * 1.35F,
                            var23,
                            var34,
                            var35,
                            var28 * var32 * 0.045F,
                            var26,
                            var27,
                            this.id_1233
                        );
                        this.id_10790(
                            var31.method_23760().method_23761(), var19, var21, var22 * var33, var23, var34, var35, var28 * var32 * 0.1F, var26, var27, this.id_1233
                        );
                    }

                    RenderSystem.blendFunc(class_4535.SRC_ALPHA, class_4534.ONE_MINUS_SRC_ALPHA);
                    this.id_10790(var31.method_23760().method_23761(), var19, var21, var22, var23, var24, var25, var28, var26, var27, this.id_6026);
                } finally {
                    RenderSystem.defaultBlendFunc();
                    RenderSystem.disableBlend();
                    RenderSystem.enableCull();
                    RenderSystem.depthMask(true);
                    RenderSystem.enableDepthTest();
                    var31.method_22909();
                }
            }
        }
    }

    private int id_8901(TargetEspModule var1) {
        if (var1.id_8203().id_1907("Left")) {
            return -1;
        } else if (var1.id_8203().id_1907("Alternating")) {
            int var2 = this.id_10777;
            this.id_10777 = -this.id_10777;
            return var2;
        } else {
            return 1;
        }
    }

    private static double id_10061(double var0, double var2, double var4) {
        return class_3532.method_15350(var0, var2, var4);
    }

    private static class_4588 id_4086(class_287 var0, Matrix4f var1, float var2, float var3, float var4) {
        return var0.method_22918(var1, var2, var3, var4);
    }

    private static boolean id_10624() {
        return Cls_834.id_0025();
    }

    private double id_10611(double var1) {
        return var1
            * var1
            * (
                3.0
                    - 2.0 * var1
            );
    }

    private static void id_6469(Cls_746 var0, int var1, TargetEspModule var2, long var3) {
        var0.id_2837(var1, var2, var3);
    }

    private void id_2837(int var1, TargetEspModule var2, long var3) {
        int var5 = this.id_10791(var2);
        double var6 = id_10792(this, var5, var3, var2);
        double var8 = var2.id_8204().id_0175();
        int var10 = this.id_8901(var2);
        this.Cls_792[var5] = var6;
        this.id_5493[var5] = this.id_1915(this.id_5493[var5], var8) + var8 * var10;
        this.id_9482[var5] = var3;
        long var11 = Math.max(1L, Math.round(id_10793(var2.id_0215()))) * (1000000L);
        this.id_10775[var5] = var11;
        this.id_0483 = var1;
        this.id_6169 = var3;
    }

    public void id_7039() {
        this.id_5463 = -2147483648;
        this.id_0483 = -2147483648;
        this.id_6169 = -9223372036854775808L;
        this.id_9701 = -2147483648;
        this.id_5053 = 0;
        this.id_5438 = 1;
        this.id_10777 = 1;
        this.id_10796();
    }

    private void id_10790(Matrix4f var1, float var2, float var3, float var4, float var5, int var6, int var7, float var8, float var9, int var10, int[] var11) {
        int var12 = var10 >> 16 & 0xFF;
        int var13 = var10 >> 8 & 0xFF;
        int var14 = var10 & 0xFF;
        int var15 = class_3532.method_15340(Math.round(var8 * 255.0F), 0, 255);
        class_287 var16 = class_289.method_1348().method_60827(class_5596.field_27379, class_290.field_1576);
        int var17 = 0;

        for (byte var18 = -1; var18 <= 1; var18 += 2) {
            for (byte var19 = -1; var19 <= 1; var19 += 2) {
                for (byte var20 = -1; var20 <= 1; var20 += 2) {
                    int var21 = var11[var17++];
                    int var22 = this.id_10797(var21 >> 16 & 0xFF, var12, var9);
                    int var23 = this.id_10797(var21 >> 8 & 0xFF, var13, var9);
                    int var24 = this.id_10797(var21 & 0xFF, var14, var9);
                    float var25 = var18 * var2;
                    float var26 = var19 * var2;
                    float var27 = var20 * var2;
                    this.id_10784(var16, var1, var25, var26, var27, var4, var7, var22, var23, var24, var15);
                    this.id_5947(var16, var1, var25, var26, var27, var18, var19, var20, 0, var3, var2, var5, var4, var6, var7, var22, var23, var24, var15);
                    this.id_5947(var16, var1, var25, var26, var27, var18, var19, var20, 1, var3, var2, var5, var4, var6, var7, var22, var23, var24, var15);
                    this.id_5947(var16, var1, var25, var26, var27, var18, var19, var20, 2, var3, var2, var5, var4, var6, var7, var22, var23, var24, var15);
                }
            }
        }

        class_286.method_43433(var16.method_60800());
    }

    private double Cls_454(int var1, long var2, TargetEspModule var4) {
        long var5 = 0L;
        double var7 = 0.0;
        double var9 = 0.0;
        double var11 = 0.0;

        if (id_10786()) {
            var5 = this.id_10775[var1];
            if (var5 <= 0L) {
                this.id_0482[var1] = this.id_5493[var1];
                var11 = this.id_0482[var1];
            } else {
                var7 = id_10061((double)(var2 - this.id_9482[var1]) / var5, 0.0, 1.0);
                if (var7 >= 1.0) {
                    var9 = class_3532.method_15338(this.id_5493[var1]);
                    this.id_0482[var1] = var9;
                    this.Cls_792[var1] = var9;
                    this.id_5493[var1] = var9;
                    this.id_10775[var1] = 0L;
                    var11 = this.id_0482[var1];
                } else {
                    var9 = id_10516(this, var7, var4);
                    this.id_0482[var1] = id_10798(var9, this.Cls_792[var1], this.id_5493[var1]);
                    var11 = this.id_0482[var1];
                }
            }

            return var11;
        }

        Cls_834.id_0022();
        throw null;
    }

    private float id_10789(long var1, int var3, TargetEspModule var4) {
        if (var4.ItemChamsModule().id_0179() && var3 == this.id_0483 && this.id_6169 != -9223372036854775808L) {
            long var5 = Math.max(1L, Math.round(var4.id_0215().id_0175())) * 1000000L;
            float var7 = class_3532.method_15363((float)(var1 - this.id_6169) / (float)var5, 0.0F, 1.0F);
            float var8 = 1.0F - this.id_10799(var7);
            return class_3532.method_15363(var8 * var4.Cls_105().id_0175(), 0.0F, 1.0F);
        } else {
            return 0.0F;
        }
    }

    private double id_10785(long var1) {
        return (var1 - this.id_10776) / 1.0E9;
    }

    private void id_10784(class_287 var1, Matrix4f var2, float var3, float var4, float var5, float var6, int var7, int var8, int var9, int var10, int var11) {
        if (id_10624()) {
            throw null;
        }

        float[] var12 = id_8757[var7];
        float[] var13 = id_6190[var7];
        float[] var14 = Cls_337[var7];
        float[] var15 = id_10774[var7];
        int var16 = var14.length - 1;

        for (int var17 = 0; var17 < var16; var17++) {
            float var18 = var6 * var14[var17];
            float var19 = var4 + var6 * var15[var17];
            float var20 = var6 * var14[var17 + 1];
            float var21 = var4 + var6 * var15[var17 + 1];

            for (int var22 = 0; var22 < var7; var22++) {
                int var23 = var22 + 1 == var7 ? 0 : var22 + 1;
                float var24 = var3 + var18 * var12[var22];
                float var25 = var5 + var18 * var13[var22];
                float var26 = var3 + var18 * var12[var23];
                float var27 = var5 + var18 * var13[var23];
                float var28 = var3 + var20 * var12[var22];
                float var29 = var5 + var20 * var13[var22];
                float var30 = var3 + var20 * var12[var23];
                float var31 = var5 + var20 * var13[var23];
                if (var17 == 0) {
                    id_10800(this, var1, var2, var3, var19, var5, var30, var21, var31, var28, var21, var29, var8, var9, var10, var11);
                } else if (var17 == var16 - 1) {
                    this.id_0321(var1, var2, var24, var19, var25, var26, var19, var27, var3, var21, var5, var8, var9, var10, var11);
                } else {
                    this.id_0321(var1, var2, var24, var19, var25, var26, var19, var27, var30, var21, var31, var8, var9, var10, var11);
                    this.id_0321(var1, var2, var24, var19, var25, var30, var21, var31, var28, var21, var29, var8, var9, var10, var11);
                }
            }
        }
    }

    private void id_8576(
        class_287 var1,
        Matrix4f var2,
        float var3,
        float var4,
        float var5,
        float var6,
        float var7,
        float var8,
        float var9,
        int var10,
        int var11,
        int var12,
        int var13,
        int var14
    ) {
        float var15 = var6 - var3;
        float var16 = var7 - var4;
        float var17 = var8 - var5;
        float var18 = var15 * var15 + var16 * var16 + var17 * var17;
        if (!(var18 <= 1.0E-8F)) {
            float var19 = class_3532.method_48119(var18);
            var15 *= var19;
            var16 *= var19;
            var17 *= var19;
            float var20 = var9 * 0.55F;
            float var21 = var3 - var15 * var20;
            float var22 = var4 - var16 * var20;
            float var23 = var5 - var17 * var20;
            float var24 = var6 + var15 * var20;
            float var25 = var7 + var16 * var20;
            float var26 = var8 + var17 * var20;
            float var27;
            float var28;
            float var29;
            if (Math.abs(var16) < 0.9F) {
                var27 = -var17;
                var28 = 0.0F;
                var29 = var15;
            } else {
                var27 = 0.0F;
                var28 = var17;
                var29 = -var16;
            }

            float var30 = var27 * var27 + var28 * var28 + var29 * var29;
            float var31 = class_3532.method_48119(var30);
            var27 *= var31;
            var28 *= var31;
            var29 *= var31;
            float var32 = var16 * var29 - var17 * var28;
            float var33 = var17 * var27 - var15 * var29;
            float var34 = var15 * var28 - var16 * var27;
            float[] var35 = id_8757[var10];
            float[] var36 = id_6190[var10];

            for (int var37 = 0; var37 < var10; var37++) {
                int var38 = var37 + 1 == var10 ? 0 : var37 + 1;
                float var39 = (var27 * var35[var37] + var32 * var36[var37]) * var9;
                float var40 = (var28 * var35[var37] + var33 * var36[var37]) * var9;
                float var41 = (var29 * var35[var37] + var34 * var36[var37]) * var9;
                float var42 = (var27 * var35[var38] + var32 * var36[var38]) * var9;
                float var43 = (var28 * var35[var38] + var33 * var36[var38]) * var9;
                float var44 = (var29 * var35[var38] + var34 * var36[var38]) * var9;
                id_10801(
                    this,
                    var1,
                    var2,
                    var21 + var39,
                    var22 + var40,
                    var23 + var41,
                    var24 + var39,
                    var25 + var40,
                    var26 + var41,
                    var24 + var42,
                    var25 + var43,
                    var26 + var44,
                    var11,
                    var12,
                    var13,
                    var14
                );
                id_10802(
                    this,
                    var1,
                    var2,
                    var21 + var39,
                    var22 + var40,
                    var23 + var41,
                    var24 + var42,
                    var25 + var43,
                    var26 + var44,
                    var21 + var42,
                    var22 + var43,
                    var23 + var44,
                    var11,
                    var12,
                    var13,
                    var14
                );
            }
        }
    }

    private double id_1915(double var1, double var3) {
        double var5 = 0.0;

        if (!Cls_834.id_0021()) {
            id_1955();
        }

        if (var3 <= 0.0) {
            var5 = var1;
        } else {
            var5 = Math.rint(var1 / var3) * var3;
        }

        return var5;
    }

    private double id_10803(double var1, TargetEspModule var3) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        if (var3.id_8207().id_1907("Linear")) {
            return var1;
        } else if (id_4414(var3.id_8207(), "Snappy")) {
            double var4 = 1.0 - var1;
            return 1.0 - var4 * var4 * var4 * var4;
        } else {
            return this.id_10611(var1);
        }
    }

    private int id_10791(TargetEspModule var1) {
        if (id_10804(var1).id_1907("Sideways")) {
            return 1;
        }

        if (id_10805(var1.id_8205(), "Flip")) {
            return 0;
        }

        if (var1.id_8205().id_1907("Roll")) {
            return 2;
        }

        if (Cls_779(var1).id_1907("Random")) {
            return id_5797(ThreadLocalRandom.current(), 3);
        }

        int var2 = this.id_5438;

        this.id_5438 = switch (this.id_5438) {
            case 0 -> 2;
            case 1 -> 0;
            default -> 1;
        };
        return var2;
    }

    private float id_10799(float var1) {
        if (id_7159()) {
            return var1 * var1 * (3.0F - 2.0F * var1);
        }

        id_10806();
        throw null;
    }

    private void id_10796() {
        int var1 = 0;

        var1 = 0;
        while (!(var1 >= 3)) {
            this.Cls_792[var1] = 0.0;
            this.id_5493[var1] = 0.0;
            this.id_0482[var1] = 0.0;
            this.id_9482[var1] = 0L;
            this.id_10775[var1] = 0L;
            var1++;
        }
    }

    private int id_10797(int var1, int var2, float var3) {
        return class_3532.method_15340(Math.round(var1 + (var2 - var1) * var3), 0, 255);
    }

    private void id_0206(int var1) {
        this.id_5463 = var1;
        this.id_5438 = 1;
        this.id_10777 = 1;
        this.id_0483 = -2147483648;
        this.id_6169 = -9223372036854775808L;
        this.id_10796();
    }

    private static void id_10800(
        Cls_746 var0,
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
        int var12,
        int var13,
        int var14,
        int var15
    ) {
        var0.id_0321(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14, var15);
    }

    private static int id_7540(class_1309 var0) {
        return var0.method_5628();
    }

    private static double id_10516(Cls_746 var0, double var1, TargetEspModule var3) {
        return var0.id_10803(var1, var3);
    }

    private static String[] id_10795(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static boolean id_10787(class_1309 var0) {
        return var0.method_31481();
    }

    private static void id_1955() {
        Cls_834.id_0022();
    }

    private static String id_4742(String var0, int var1, int var2, int var3) {
        return id_1559(var0, var1, var2, var3);
    }

    private static void id_10561(Cls_746 var0, int var1) {
        var0.id_0206(var1);
    }

    private static float id_10793(Cls_366 var0) {
        return var0.id_0175();
    }

    private static boolean id_7159() {
        return Cls_834.id_0021();
    }

    private static void id_10806() {
        Cls_834.id_0022();
    }

    private static TargetEspModule id_10788() {
        return TargetEspModule.Cls_479();
    }

    private static void id_10801(
        Cls_746 var0,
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
        int var12,
        int var13,
        int var14,
        int var15
    ) {
        var0.id_0321(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14, var15);
    }

    private static double id_10798(double var0, double var2, double var4) {
        return class_3532.method_16436(var0, var2, var4);
    }

    private static boolean id_10805(Cls_575 var0, String var1) {
        return var0.id_1907(var1);
    }

    private static class_4588 id_10780(class_287 var0, Matrix4f var1, float var2, float var3, float var4) {
        return var0.method_22918(var1, var2, var3, var4);
    }

    private static void id_10802(
        Cls_746 var0,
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
        int var12,
        int var13,
        int var14,
        int var15
    ) {
        var0.id_0321(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14, var15);
    }

    private static String id_10807(String var0, int var1, int var2, int var3) {
        return id_1559(var0, var1, var2, var3);
    }

    private static Cls_575 id_10804(TargetEspModule var0) {
        return var0.id_8205();
    }

    private static int id_5797(ThreadLocalRandom var0, int var1) {
        return var0.nextInt(var1);
    }

    private static double id_10792(Cls_746 var0, int var1, long var2, TargetEspModule var4) {
        return var0.Cls_454(var1, var2, var4);
    }
}
