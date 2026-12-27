package us.m0vy.moondlc.m0vyguard;

import java.security.SecureRandom;
import net.minecraft.class_1309;
import net.minecraft.class_3532;

public class Cls_068 implements Cls_288 {
    private final SecureRandom id_1464 = new SecureRandom();
    private int id_1465;
    private int id_1466;
    private float id_1467;
    private float id_1468;

    @Override
    public void Cls_787(class_1309 var1) {
        this.id_1466 = 0;
    }

    @Override
    public void id_0401() {
        this.id_1465 = 0;
        this.id_1466 = 0;
        this.id_1467 = 0.0F;
        this.id_1468 = 0.0F;
    }

    @Override
    public Cls_772 Cls_830(Cls_772 var1, Cls_772 var2, class_1309 var3, boolean var4, boolean var5) {
        this.id_1465++;
        this.id_1466++;
        float var6 = id_0406.id_1475(var1.id_0036(), var2.id_0036());
        float var7 = var2.id_0029() - var1.id_0029();
        if (this.id_1465 % 5 == 0) {
            float var8 = var5 ? this.id_1476(-1.0F, 1.0F) : this.id_1476(-3.0F, 3.0F);
            float var9 = var5 ? this.id_1476(-0.5F, 0.5F) : this.id_1476(-1.5F, 1.5F);
            if (Math.abs(var6) < 8.0F && Math.abs(var7) < 6.0F) {
                var8 *= 0.2F;
                var9 *= 0.2F;
            }

            float var10 = this.id_1466 > 20 ? 0.45F : 0.25F;
            this.id_1467 = class_3532.method_16439(var10, this.id_1467, var8);
            this.id_1468 = class_3532.method_16439(var10, this.id_1468, var9);
        }

        float var14 = var4 ? this.id_1476(80.0F, 130.0F) : this.id_1476(50.0F, 80.0F);
        float var15 = var4 ? this.id_1476(50.0F, 80.0F) : this.id_1476(30.0F, 50.0F);
        float var16 = class_3532.method_15363(var6 + this.id_1467, -var14, var14);
        float var11 = class_3532.method_15363(var7 + this.id_1468, -var15, var15);
        float var12 = var1.id_0036() + var16;
        float var13 = class_3532.method_15363(var1.id_0029() + var11, -90.0F, 90.0F);
        return new Cls_772(var12, var13);
    }

    private static String[] ii80o1klqxc3cn(String var0) {
        return var0.split("\u0005\u0018", -1);
    }

    private float id_1476(float var1, float var2) {
        float var3 = 0.0F;

        if (Cls_834.id_0025()) {
            throw null;
        }

        var3 = var1 + this.id_1464.nextFloat() * (var2 - var1);
        return var3;
    }
}
