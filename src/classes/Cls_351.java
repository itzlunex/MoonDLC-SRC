package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.List;
import net.minecraft.class_10142;
import net.minecraft.class_286;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_4587;
import net.minecraft.class_293.class_5596;
import org.joml.Matrix4f;

public class Cls_351 extends Cls_248 {
    private static final int id_6219 = 40;
    private static final float id_3786 = 86.0F;
    private static final float id_6220 = 36.0F;
    private static final float id_0507 = 16.0F;
    private static final float id_2382 = 5.0F;
    private static final float Cls_055 = 31.0F;
    private static final float id_6221 = 12.0F;
    private static final float id_6222 = 10.0F;
    private final float[] id_6223 = new float[40];
    private int id_2226;
    private long id_6224;
    private float id_6225 = 1.0F;
    private final Cls_619 id_6226 = new Cls_619("Emotka", List.of("Right", "Left"), "Right");
    private final Cls_619 id_6001 = new Cls_619("Speed Unit", List.of("BPS", "KM/H"), "BPS");
    private final Cls_454 Cls_328 = new Cls_454("Widget Size", 0.6F, 1.5F, 0.05F, this.id_1768().getScale(), "%.1f");
    private static final int shk3d2e2 = -125335498;
    private static final int kv98sgl = 15170056;

    @Override
    public String getName() {
        return "Moondlc Speed Graph";
    }

    public Cls_351() {
        super(80.0F, 120.0F);
        this.Cls_328.id_1769(v -> this.Cls_429((Float)v));
        this.id_1771(this.id_6226);
        this.id_1771(this.id_6001);
        this.id_1771(this.Cls_328);
    }



    private void Cls_429(Float var1) {
        this.id_1768().setScale(var1);
        Cls_133.id_1797().id_1798();
    }

    private void Cls_083(float var1) {
        long var2 = System.currentTimeMillis();
        if (var2 - this.id_6224 >= 80L) {
            this.id_6223[this.id_2226] = var1;
            this.id_2226 = (this.id_2226 + 1) % 40;
            this.id_6224 = var2;
        }
    }

    @Override
    public void id_1772(class_4587 var1) {
        if (mc.field_1724 != null) {
            float var2 = (float)Cls_798.id_6227(mc.field_1724);
            this.Cls_083(var2);
            float var3 = this.id_1773();
            float var4 = this.id_1775(true, var3);
            if (this.id_0232()) {
                float var5 = this.id_1778(this.id_1768().getX());
                float var6 = this.id_1778(this.id_1768().getY());
                var1.method_22903();
                float var7 = 0.92F + 0.08F * var4;
                var1.method_46416(var5 + 43.0F, var6 + 18.0F, 0.0F);
                var1.method_22905(var7, var7, 1.0F);
                var1.method_46416(-(var5 + 43.0F), -(var6 + 18.0F), 0.0F);
                Cls_373.id_4282(var1, var5, var6, 86.0F, 36.0F, var4, 6.0F);
                Cls_373.id_0044(var1, var5, var6, 86.0F, 16.0F, Cls_373.id_1780, 0.35F, var4);
                Cls_373.id_1781(var1, var5 + 1.0F, var6 + 16.0F, 84.0F, var4);
                this.id_6225 = this.id_1776(this.id_6225, this.id_6226.id_1782("Right") ? 1.0F : 0.0F, var3, 12.0F);
                Cls_373.id_1783(var1, var5, var6, 86.0F, "Speed", "y", Cls_121.Cls_517, var4, this.id_6225);
                boolean var8 = this.id_6001.id_1782("KM/H");
                float var9 = var8 ? var2 * 3.6F : var2;
                String var10 = var8 ? String.format("%.1f km/h", var9) : String.format("%.2f bps", var9);
                this.id_1786().id_1789(var1, var10, var5 + 6.0F, var6 + 19.0F, 6.4F, Cls_373.id_1788(var4), 0.0F);
                float var11 = var5 + 5.0F;
                float var12 = var6 + 31.0F;
                float var13 = 76.0F;
                this.id_5507(var1, var11, var6 + 18.0F, var13, 14.0F, var4);
                this.id_6228(var1, var11, var12, var13, 12.0F, var4);
                var1.method_22909();
                this.id_1768().setWidth(86.0F);
                this.id_1768().setHeight(36.0F);
            }
        }
    }

    private void id_5507(class_4587 var1, float var2, float var3, float var4, float var5, float var6) {
        Color var7 = Cls_217.id_1905();
        Color var8 = new Color(var7.getRed(), var7.getGreen(), var7.getBlue(), Math.round(38.0F * var6));
        Cls_058.id_1192.id_1790(var1, var2, var3 + var5 / 2.0F, var4, 0.5F, 0.0F, var8);
        Cls_058.id_1192.id_1790(var1, var2 + var4 / 2.0F, var3, 0.5F, var5, 0.0F, var8);
    }

    private float id_6229(float var1, float var2, float var3, float var4, float var5) {
        float var6 = var5 * var5;
        float var7 = var6 * var5;
        return 0.5F
            * (
                2.0F * var2
                    + (-var1 + var3) * var5
                    + (2.0F * var1 - 5.0F * var2 + 4.0F * var3 - var4) * var6
                    + (-var1 + 3.0F * var2 - 3.0F * var3 + var4) * var7
            );
    }

    private void id_6228(class_4587 var1, float var2, float var3, float var4, float var5, float var6) {
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.setShader(class_10142.field_53876);
        Matrix4f var7 = var1.method_23760().method_23761();
        class_287 var8 = class_289.method_1348().method_60827(class_5596.field_29344, class_290.field_1576);
        Color var9 = Cls_217.id_1787(Math.round(235.0F * var6));
        byte var10 = 3;

        for (int var11 = 0; var11 < 39; var11++) {
            int var12 = (this.id_2226 + Math.max(0, var11 - 1)) % 40;
            int var13 = (this.id_2226 + var11) % 40;
            int var14 = (this.id_2226 + var11 + 1) % 40;
            int var15 = (this.id_2226 + Math.min(39, var11 + 2)) % 40;
            float var16 = var3 - Math.min(this.id_6223[var12], 10.0F) / 10.0F * var5;
            float var17 = var3 - Math.min(this.id_6223[var13], 10.0F) / 10.0F * var5;
            float var18 = var3 - Math.min(this.id_6223[var14], 10.0F) / 10.0F * var5;
            float var19 = var3 - Math.min(this.id_6223[var15], 10.0F) / 10.0F * var5;
            float var20 = var2 + var11 / 39.0F * var4;
            float var21 = var2 + (var11 + 1) / 39.0F * var4;
            float var22 = var20;
            float var23 = var17;

            for (int var24 = 1; var24 <= var10; var24++) {
                float var25 = (float)var24 / var10;
                float var26 = var20 + (var21 - var20) * var25;
                float var27 = this.id_6229(var16, var17, var18, var19, var25);
                var8.method_22918(var7, var22, var23, 0.0F).method_39415(var9.getRGB());
                var8.method_22918(var7, var26, var27, 0.0F).method_39415(var9.getRGB());
                var22 = var26;
                var23 = var27;
            }
        }

        class_286.method_43433(var8.method_60800());
        RenderSystem.disableBlend();
    }

    private static String[] h53mf3tm(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static CallSite cydki5621f82s6(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ shk3d2e2 ^ var1.hashCode()) + var5 + kv98sgl + var8 ^ shk3d2e2, 13) + kv98sgl);
            }

            String[] var9 = h53mf3tm(new String(var7));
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
}
