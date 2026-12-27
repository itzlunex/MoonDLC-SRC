package us.m0vy.moondlc.m0vyguard;

import net.minecraft.class_243;
import net.minecraft.class_3532;

public class Cls_356 {
    private float id_6259;
    private float CrystalOptimizerModule;
    public static final Cls_356 id_6260 = new Cls_356(0.0F, 0.0F);

    public Cls_356(float var1, float var2) {
        this.id_6259 = var1;
        this.CrystalOptimizerModule = var2;
    }

    public float id_4529() {
        return this.id_6259;
    }

    public float id_6263() {
        return this.CrystalOptimizerModule;
    }

    public class_243 id_6265() {
        float var1 = this.CrystalOptimizerModule * 0.017453292F;
        float var2 = -this.id_6259 * 0.017453292F;
        float var3 = class_3532.method_15362(var2);
        float var4 = id_5103(var2);
        float var5 = class_3532.method_15362(var1);
        float var6 = Cls_476(var1);
        return new class_243(var4 * var5, -var6, var3 * var5);
    }

    private static float Cls_476(float var0) {
        return class_3532.method_15374(var0);
    }

    private static float id_6266(Cls_356 var0, float var1, float var2, double var3) {
        return var0.id_1890(var1, var2, var3);
    }

    public void id_3883(float var1) {
        this.CrystalOptimizerModule = var1;
    }

    private static Cls_767 Cls_416() {
        return Cls_767.id_6267();
    }

    public void id_6268(float var1) {
        this.id_6259 = var1;
    }

    private static float id_5103(float var0) {
        return class_3532.method_15374(var0);
    }

    private float id_1890(float var1, float var2, double var3) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        float var5 = var1 - var2;
        return var2 + (float)Math.round(var5 / var3) * (float)var3;
    }

    public Cls_356 id_6269() {
        double var1 = Cls_009.id_0282();
        Cls_356 var3 = Cls_416().id_0563();
        float var4 = id_6266(this, this.id_6259, var3.id_6259, var1);
        float var5 = this.id_1890(this.CrystalOptimizerModule, var3.CrystalOptimizerModule, var1);
        return new Cls_356(
            var4,
            class_3532.method_15363(
                var5, -90.0F, 90.0F
            )
        );
    }

    public String id_6270() {
        return "Rotation(yaw=" + this.id_6259 + ", pitch=" + this.CrystalOptimizerModule + ")";
    }

    public Cls_356 Cls_765(Cls_356 var1) {
        return id_2334(this, var1);
    }

    private static String[] id_6272(String var0) {
        return var0.split("\u0007\u0013", -1);
    }

    private static Cls_356 id_2334(Cls_356 var0, Cls_356 var1) {
        return Cls_449.Cls_002(var0, var1);
    }
}
