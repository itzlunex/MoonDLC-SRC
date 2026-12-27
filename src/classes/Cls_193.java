package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_243;
import net.minecraft.class_3532;
import net.minecraft.class_4184;
import net.minecraft.class_4587;
import net.minecraft.class_7833;

public class Cls_193 extends Cls_493 {
    private final List<id_3807> Cls_446 = new ArrayList<>();
    private float id_3800 = 0.0F;
    private long Cls_180 = 0L;
    private class_1297 id_3801 = null;
    private class_1309 id_3802 = null;

    @Override
    public void id_0448() {
        this.id_3804();
        if (this.id_1493() == null) {
            this.Cls_446.clear();
            this.id_3802 = null;
        } else {
            if (this.id_1493() != this.id_3802) {
                this.id_3802 = this.id_1493();
                this.id_3805();
                this.id_3801 = this.id_3802;
            } else if (this.Cls_446.size() != (int)TargetEspModule.Cls_479().id_3806().id_0175()) {
                this.id_3805();
            }
        }
    }

    @Override
    public void Cls_562(Cls_657 var1) {
        if (this.id_1493() != null && !(this.id_1494() <= 0.0F)) {
            class_1309 var2 = this.id_1493();
            if (this.Cls_446.isEmpty() || var2 != this.id_3802) {
                this.id_3805();
                this.id_3802 = var2;
            }

            class_4587 var3 = var1.id_0335();
            float var4 = this.id_1494();
            float var5 = mc.method_61966().method_60637(false);
            float var6 = class_3532.method_15363((var2.field_6235 - var5) / 20.0F, 0.0F, 1.0F);
            RenderSystem.enableDepthTest();
            class_243 var7 = this.id_1500(var2);
            var7 = var7.method_1020(mc.field_1773.method_19418().method_19326());
            TargetEspModule var8 = TargetEspModule.Cls_479();
            this.id_3800 = (this.id_3800 + 0.7F * var8.id_2508().id_0175()) % 360.0F;
            float var9 = class_3532.method_15363(var6, 0.0F, 1.0F);
            var9 *= var9;
            long var10 = System.currentTimeMillis() - this.Cls_180;
            var3.method_22903();
            var3.method_22904(var7.field_1352, var7.field_1351, var7.field_1350);
            float var12 = this.id_1501(var1.id_0333());
            float var13 = var8.id_1940().id_0175() * var12;
            var3.method_22905(var13, var13, var13);
            var3.method_22907(class_7833.field_40716.rotationDegrees(this.id_3800));
            class_4184 var14 = mc.field_1773.method_19418();
            int var15 = this.id_3640(var2).getRGB();

            for (int var16 = 0; var16 < this.Cls_446.size(); var16++) {
                id_3807 var17 = (id_3807)this.Cls_446.get(var16);
                float var18 = (float)Math.sin(System.currentTimeMillis() / 350.0 + var16 * 0.7) * 0.06F;
                float var19 = (float)Math.cos(System.currentTimeMillis() / 500.0 + var16 * 0.5) * 0.03F;
                var3.method_22903();
                var3.method_46416(var19, var18, var19 * 0.5F);
                var17.id_3808(var3, var4, var15, var9, var14, this.id_3800, var10);
                var3.method_22909();
            }

            var3.method_22909();
            RenderSystem.enableDepthTest();
        }
    }

    private static String[] mcd5s6jaldua(String var0) {
        return var0.split("\b\u0010", -1);
    }

    private void id_3805() {
        if (Cls_834.id_0025()) {
            throw null;
        }

        this.Cls_446.clear();
        Random var1 = new Random();
        int var2 = (int)id_3809(TargetEspModule.Cls_479()).id_0175();

        for (int var3 = 0; var3 < var2; var3++) {
            float var4 = var1.nextFloat() * 360.0F;
            float var5 = 0.4F + id_0199(var1) * 1.6F;
            float var6 = 0.4F + var1.nextFloat() * 0.35F;
            float var7 = (float)Math.cos(Math.toRadians(var4)) * var6;
            float var8 = (float)Math.sin(Math.toRadians(var4)) * var6;
            var7 += (id_3811(var1) - 0.5F) * 0.15F;
            var8 += (var1.nextFloat() - Float.intBitsToFloat(id_3813(16128, 16))) * 0.15F;
            this.Cls_446.add(new id_3807(new class_243(var7, var5, var8), var3));
        }

        this.Cls_180 = System.currentTimeMillis();
    }

    private static float id_3811(Random var0) {
        return var0.nextFloat();
    }

    private Color id_3640(class_1309 var1) {
        Color var2 = id_3816().id_1505();
        if (var1.field_6235 > 0) {
            Color var3 = new Color(
                255, 50, 50, 255
            );
            float var4 = var1.field_6235 / 10.0F;
            int var5 = (int)(var3.getRed() * var4 + var2.getRed() * (1.0F - var4));
            int var6 = (int)(var3.getGreen() * var4 + var2.getGreen() * (1.0F - var4));
            int var7 = (int)(var3.getBlue() * var4 + var2.getBlue() * (1.0F - var4));
            return new Color(var5, var6, var7, 255);
        } else {
            return var2;
        }
    }

    private static Cls_366 id_3809(TargetEspModule var0) {
        return var0.id_3806();
    }

    private static float id_0199(Random var0) {
        return var0.nextFloat();
    }

    private static int id_3813(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    private static String[] Cls_647(String var0) {
        return var0.split("\u0005\u0012", -1);
    }

    private static TargetEspModule id_3816() {
        return TargetEspModule.Cls_479();
    }
}
