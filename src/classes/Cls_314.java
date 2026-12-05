package us.m0vy.moondlc.m0vyguard;

import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_437;

public abstract class Cls_314 extends class_437 {
    protected Cls_314() {
        super(class_2561.method_43473());
    }

    public abstract void render(Cls_128 var1);

    public final void method_25394(class_332 var1, int var2, int var3, float var4) {
        super.method_25394(var1, var2, var3, var4);
        Cls_128 var5 = Cls_128.of(var1, var2, var3, var4);
        this.render(var5);
    }

    public void method_25420(class_332 var1, int var2, int var3, float var4) {
    }

    public final boolean method_25402(double var1, double var3, int var5) {
        Cls_402 var6 = Cls_402.fromButtonIndex(var5);
        this.onMouseClicked(var1, var3, var6);
        return super.method_25402(var1, var3, var5);
    }

    public final boolean method_25406(double var1, double var3, int var5) {
        Cls_402 var6 = Cls_402.fromButtonIndex(var5);
        this.onMouseReleased(var1, var3, var6);
        return super.method_25406(var1, var3, var5);
    }

    public final boolean method_25403(double var1, double var3, int var5, double var6, double var8) {
        Cls_402 var10 = Cls_402.fromButtonIndex(var5);
        this.onMouseDragged(var1, var3, var10, var6, var8);
        return super.method_25403(var1, var3, var5, var6, var8);
    }

    public void onMouseReleased(double var1, double var3, Cls_402 var5) {
    }

    public void onMouseDragged(double var1, double var3, Cls_402 var5, double var6, double var8) {
    }

    public void onMouseClicked(double var1, double var3, Cls_402 var5) {
    }
}
