package us.m0vy.moondlc.m0vyguard;

import java.security.SecureRandom;
import net.minecraft.class_1309;
import net.minecraft.class_3532;

public class Cls_344 implements Cls_288 {
    private final SecureRandom id_5671 = new SecureRandom();
    private float id_6116;
    private float id_6117;
    private float id_0094 = 0.0F;
    private float id_6118 = 0.0F;

    @Override
    public void id_0401() {
        if (!Cls_834.id_0021()) {
            id_6121();
        }

        this.id_6116 = 0.0F;
        this.id_6117 = 0.0F;
        this.id_0094 = 0.0F;
        this.id_6118 = 0.0F;
    }

    @Override
    public Cls_772 Cls_830(Cls_772 var1, Cls_772 var2, class_1309 var3, boolean var4, boolean var5) {
        if (var1 != null && var2 != null) {
            this.id_6116 += 0.065F;
            this.id_6117 += 0.045F;
            float var6 = (float)(Math.sin(this.id_6116) * 0.800000011920929 + Math.cos(this.id_6116 * 0.5) * 0.4000000059604645);
            float var7 = (float)(Math.cos(this.id_6117) * 0.5);
            float var8 = id_0406.id_0407(var1.id_0036(), var2.id_0036() + var6);
            float var9 = class_3532.method_15363(var2.id_0029() + var7, -90.0F, 90.0F);
            float var10 = var8 - var1.id_0036();
            float var11 = var9 - var1.id_0029();
            float var12 = (float)Math.hypot(var10, var11);
            float var13 = var5 ? this.id_6122(40.0F, 60.0F) : this.id_6122(55.0F, 85.0F);
            float var14 = var5 ? this.id_6122(25.0F, 40.0F) : this.id_6122(35.0F, 55.0F);
            this.id_0094 = class_3532.method_16439(0.3F, this.id_0094, var13);
            this.id_6118 = class_3532.method_16439(0.3F, this.id_6118, var14);
            float var15 = class_3532.method_15363(var10, -this.id_0094, this.id_0094);
            float var16 = class_3532.method_15363(var11, -this.id_6118, this.id_6118);
            if (var12 < 6.0F) {
                float var17 = Math.max(0.4F, var12 / 6.0F);
                var15 *= var17;
                var16 *= var17;
            }

            float var19 = var1.id_0036() + var15;
            float var18 = class_3532.method_15363(var1.id_0029() + var16, -90.0F, 90.0F);
            return new Cls_772(var19, var18);
        } else {
            return var1 != null ? var1 : var2;
        }
    }

    private static void id_6121() {
        Cls_834.id_0022();
    }

    private static String[] ki97vwil3(String var0) {
        return var0.split("\u0004\u001e", -1);
    }

    private static String[] id_6123(String var0) {
        return var0.split("\u0005\u001d", -1);
    }

    private float id_6122(float var1, float var2) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        } else {
            return var1 + this.id_5671.nextFloat() * (var2 - var1);
        }
    }
}
