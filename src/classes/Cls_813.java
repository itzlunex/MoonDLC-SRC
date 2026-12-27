package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.class_10142;
import net.minecraft.class_286;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_2960;
import net.minecraft.class_3532;
import net.minecraft.class_9801;
import net.minecraft.class_293.class_5596;
import org.joml.Matrix4f;
import org.joml.Vector3f;

public final class Cls_813 {
    public final class_2960 id_11520;
    public float[] id_11521 = new float[4096];
    public int id_11522 = 0;

    public Cls_813(class_2960 var1) {
        this.id_11520 = var1;
    }

    public void Cls_834() {
        this.id_11522 = 0;
    }

    public void id_9258(float var1, float var2, float var3, float var4, int var5, float var6) {
        int var7 = 0;
        int var8 = 0;

        var7 = (this.id_11522 + 1) * 6;
        if (!(var7 <= this.id_11521.length)) {
            float[] var19 = new float[Math.max(this.id_11521.length * 2, var7)];
            System.arraycopy(this.id_11521, 0, var19, 0, this.id_11522 * (6));
            this.id_11521 = var19;
        }

        var8 = this.id_11522 * (6);
        this.id_11521[var8] = var1;
        this.id_11521[var8 + 1] = var2;
        this.id_11521[var8 + 2] = var3;
        this.id_11521[var8 + 3] = var4;
        this.id_11521[var8 + 4] = id_11524(var5);
        this.id_11521[var8 + 5] = var6;
        this.id_11522++;
    }

    public void id_7149(Matrix4f var1, Vector3f var2, Vector3f var3) {
        if (this.id_11522 != 0) {
            RenderSystem.setShaderTexture(0, this.id_11520);
            RenderSystem.setShader(class_10142.field_53880);
            class_287 var4 = class_289.method_1348().method_60827(class_5596.field_27382, class_290.field_1575);
            float var5 = var2.x;
            float var6 = var2.y;
            float var7 = var2.z;
            float var8 = var3.x;
            float var9 = var3.y;
            float var10 = var3.z;

            for (int var11 = 0; var11 < this.id_11522; var11++) {
                int var12 = var11 * 6;
                float var13 = this.id_11521[var12];
                float var14 = this.id_11521[var12 + 1];
                float var15 = this.id_11521[var12 + 2];
                float var16 = this.id_11521[var12 + 3];
                int var17 = Float.floatToRawIntBits(this.id_11521[var12 + 4]);
                float var18 = this.id_11521[var12 + 5];
                float var19;
                float var20;
                float var21;
                float var22;
                float var23;
                float var24;
                if (var18 != 0.0F) {
                    float var25 = class_3532.method_15362(var18);
                    float var26 = class_3532.method_15374(var18);
                    var19 = (var5 * var25 - var8 * var26) * var16;
                    var20 = (var6 * var25 - var9 * var26) * var16;
                    var21 = (var7 * var25 - var10 * var26) * var16;
                    var22 = (var5 * var26 + var8 * var25) * var16;
                    var23 = (var6 * var26 + var9 * var25) * var16;
                    var24 = (var7 * var26 + var10 * var25) * var16;
                } else {
                    var19 = var5 * var16;
                    var20 = var6 * var16;
                    var21 = var7 * var16;
                    var22 = var8 * var16;
                    var23 = var9 * var16;
                    var24 = var10 * var16;
                }

                var4.method_22918(var1, var13 - var19 + var22, var14 - var20 + var23, var15 - var21 + var24).method_22913(0.0F, 1.0F).method_39415(var17);
                var4.method_22918(var1, var13 + var19 + var22, var14 + var20 + var23, var15 + var21 + var24).method_22913(1.0F, 1.0F).method_39415(var17);
                var4.method_22918(var1, var13 + var19 - var22, var14 + var20 - var23, var15 + var21 - var24).method_22913(1.0F, 0.0F).method_39415(var17);
                var4.method_22918(var1, var13 - var19 - var22, var14 - var20 - var23, var15 - var21 - var24).method_22913(0.0F, 0.0F).method_39415(var17);
            }

            class_9801 var27 = var4.method_60794();
            if (var27 != null) {
                class_286.method_43433(var27);
            }
        }
    }

    private static String[] xqyoifwksuqah(String var0) {
        return var0.split("\u0004\u0019", -1);
    }

    private static float id_11524(int var0) {
        return Float.intBitsToFloat(var0);
    }

    private static String[] id_5982(String var0) {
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
