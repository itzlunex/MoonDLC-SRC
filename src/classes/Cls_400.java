package us.m0vy.moondlc.m0vyguard;

import java.security.SecureRandom;
import net.minecraft.class_1309;
import net.minecraft.class_3532;

public class Cls_400 implements Cls_288 {
    private final SecureRandom id_6979 = new SecureRandom();
    private float id_6980 = 0.0F;
    private float id_6981 = 0.0F;

    @Override
    public void id_0401() {
        if (Cls_834.id_0021()) {
            this.id_6980 = 0.0F;
            this.id_6981 = 0.0F;
            return;
        }

        id_6984();
        throw null;
    }

    @Override
    public Cls_772 Cls_830(Cls_772 var1, Cls_772 var2, class_1309 var3, boolean var4, boolean var5) {
        if (var1 != null && var2 != null) {
            float var6 = id_0406.id_1475(var1.id_0036(), var2.id_0036());
            float var7 = var2.id_0029() - var1.id_0029();
            float var8 = (float)Math.hypot(var6, var7);
            float var9;
            if (!var5) {
                var9 = this.id_6985(45.0F, 65.0F);
            } else if (var4) {
                var9 = this.id_6985(35.0F, 50.0F);
            } else {
                var9 = this.id_6985(28.0F, 42.0F);
            }

            this.id_6980 = class_3532.method_16439(0.35F, this.id_6980, var9);
            this.id_6981 = class_3532.method_16439(0.3F, this.id_6981, var9 * 0.75F);
            float var10 = class_3532.method_15363(var6, -this.id_6980, this.id_6980);
            float var11 = class_3532.method_15363(var7, -this.id_6981, this.id_6981);
            if (var8 < 8.0F) {
                float var12 = Math.max(0.45F, var8 / 8.0F);
                var10 *= var12;
                var11 *= var12;
            }

            float var14 = var1.id_0036() + var10;
            float var13 = class_3532.method_15363(var1.id_0029() + var11, -90.0F, 90.0F);
            return new Cls_772(var14, var13);
        } else {
            return var1 != null ? var1 : var2;
        }
    }

    private float id_6985(float var1, float var2) {
        return var1 + this.id_6979.nextFloat() * (var2 - var1);
    }

    private static String[] x9a9e4fbaiw(String var0) {
        return var0.split("\u0001\u0011", -1);
    }

    private static void id_6984() {
        Cls_834.id_0022();
    }

    private static String[] id_6987(String var0) {
        return var0.split("\u0001\u001c", -1);
    }
}
