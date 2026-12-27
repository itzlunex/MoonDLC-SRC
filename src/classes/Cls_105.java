package us.m0vy.moondlc.m0vyguard;

import java.util.Arrays;
import java.util.Random;
import net.minecraft.class_1309;
import net.minecraft.class_3532;

public class Cls_105 implements Cls_288 {
    private final float[] id_2205 = new float[30];
    private int id_2206 = 0;
    private int id_2207 = 0;
    private int id_2208 = 0;
    private final Random id_2209 = new Random();

    public Cls_105() {
        this.id_0401();
    }

    private float id_2211(float var1, float var2, float var3) {
        float var4 = class_3532.method_15363(var3, 0.0F, 1.0F);
        float var5 = id_0406.id_1475(var1, var2);
        if (id_2212(var5) < 0.5F) {
            return var2;
        }

        float var6 = var1 + var5 * var4;
        float var7 = this.id_2213(var1, var6);
        float var8 = id_2214(var7, var2);
        return Math.abs(var8) < 0.5F ? var2 : var7;
    }

    @Override
    public void Cls_787(class_1309 var1) {
        float var2 = mc.field_1724 != null ? mc.field_1724.method_36455() : 0.0F;
        Arrays.fill(this.id_2205, var2);
        this.id_2206 = 0;
    }

    @Override
    public void id_0401() {
        float var1 = mc.field_1724 != null ? mc.field_1724.method_36455() : 0.0F;
        Arrays.fill(this.id_2205, var1);
        this.id_2206 = 0;
        this.id_2207 = 0;
        this.id_2208 = 0;
    }

    @Override
    public int id_2215(Cls_772 var1, Cls_772 var2) {
        if (var1 != null && var2 != null) {
            float var3 = Math.abs(id_0406.id_1475(var1.id_0036(), var2.id_0036()));
            float var4 = Math.abs(var2.id_0029() - var1.id_0029());
            int var5 = (int)Math.ceil(Math.max(var3 / 45.0F, var4 / 25.0F));
            return class_3532.method_15340(var5, 0, 8);
        } else {
            return 0;
        }
    }

    @Override
    public Cls_772 Cls_830(Cls_772 var1, Cls_772 var2, class_1309 var3, boolean var4, boolean var5) {
        if (var1 != null && var2 != null) {
            System.arraycopy(this.id_2205, 0, this.id_2205, 1, 29);
            this.id_2205[0] = var2.id_0029();
            this.id_2206++;
            if (var4) {
                this.id_2208 = 2;
            } else if (this.id_2208 > 0) {
                this.id_2208--;
            }

            float var6 = (mc.field_1724 != null ? mc.field_1724.field_6012 : 0) + (mc.method_61966() != null ? mc.method_61966().method_60637(false) : 0.0F);
            float var7 = (float)(Math.sin(var6 * 0.4000000008323731) * 3.0 + Math.sin(var6 * 0.9500002390239708 + 1.4000004888461306) * 2.0);
            float var8 = (float)(Math.cos(var6 * 0.5 + 0.7000001555309916) * 0.5 + Math.cos(var6 * 0.7800000620494261 + 3.10000031689524) * 1.5);
            int var9 = class_3532.method_15340(10 - this.id_2206, 0, 29);
            float var10 = this.id_2205[var9] + var8 * 1.5F;
            float var11 = this.id_2211(var1.id_0029(), var10, this.id_2216(0.1F, 0.5F));
            float var12 = this.id_2211(var1.id_0036(), var2.id_0036() + var7, this.id_2216(0.1F, 0.4F));
            boolean var13 = var4 || this.id_2208 > 0;
            if (var13) {
                if (!var5) {
                    var12 = var2.id_0036();
                    var11 = var2.id_0029();
                }

                var7 = class_3532.method_15363(var7, -0.05F, 0.05F);
                var8 = class_3532.method_15363(var8, -0.05F, 0.05F);
            }

            if (this.id_2206 <= 4 && this.id_2207 % 2 == 0 && mc.field_1724 != null && !var4) {
                var12 = mc.field_1724.method_36454();
            }

            if (var4) {
                this.id_2207++;
                this.id_2206 = 0;
            }

            float var14 = var12 + var7;
            float var15 = class_3532.method_15363(var11 + var8, -90.0F, 90.0F);
            return new Cls_772(var14, var15);
        } else {
            return var1 != null ? var1 : var2;
        }
    }

    @Override
    public float id_0417() {
        return 25.0F;
    }

    @Override
    public float id_0418() {
        return 45.0F;
    }

    private float id_2213(float var1, float var2) {
        float var3 = 0.0F;
        float var4 = 0.0F;
        int var5 = 0;
        float var6 = 0.0F;

        block1: {
            var3 = id_0406.id_2221();
            if (!(var3 <= 1.0E-6F)) {
                if (Float.isFinite(var3)) {
                    var4 = var2 - var1;
                    var5 = Math.round(var4 / var3);
                    var6 = var1 + var5 * var3;
                    break block1;
                }
            }

            var6 = var2;
        }

        return var6;
    }

    private float id_2216(float var1, float var2) {
        return var1 + this.id_2209.nextFloat() * (var2 - var1);
    }

    private static float id_2214(float var0, float var1) {
        return id_0406.id_1475(var0, var1);
    }

    private static float id_2212(float var0) {
        return Math.abs(var0);
    }
}
