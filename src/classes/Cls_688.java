package us.m0vy.moondlc.m0vyguard;

import net.minecraft.class_4588;
import org.joml.Matrix4f;

public final class Cls_688 {
    private final int id_10286;
    private final float id_10287;
    private final float id_10288;
    private final float Cls_402;
    private final float id_10289;
    private final float id_10290;
    private final float id_10291;
    private final float id_10292;
    private final float id_3650;

    public Cls_688(Cls_075 var1, float var2, float var3) {
        this.id_10286 = var1.unicode();
        this.id_10290 = var1.advance();
        Cls_275 var4 = var1.atlasBounds();
        if (var4 != null) {
            this.id_10287 = var4.left() / var2;
            this.id_10288 = var4.right() / var2;
            this.Cls_402 = 1.0F - var4.top() / var3;
            this.id_10289 = 1.0F - var4.bottom() / var3;
        } else {
            this.id_10287 = this.id_10288 = this.Cls_402 = this.id_10289 = 0.0F;
        }

        Cls_275 var5 = var1.planeBounds();
        if (var5 != null) {
            this.id_10292 = var5.right() - var5.left();
            this.id_3650 = var5.top() - var5.bottom();
            this.id_10291 = var5.top();
        } else {
            this.id_10292 = this.id_3650 = this.id_10291 = 0.0F;
        }
    }

    public float id_2879(Matrix4f var1, class_4588 var2, float var3, float var4, float var5, float var6, int var7) {
        var5 -= this.id_10291 * var3;
        float var8 = this.id_10292 * var3;
        float var9 = this.id_3650 * var3;
        var2.method_22918(var1, var4, var5, var6).method_22913(this.id_10287, this.Cls_402).method_39415(var7);
        var2.method_22918(var1, var4, var5 + var9, var6).method_22913(this.id_10287, this.id_10289).method_39415(var7);
        var2.method_22918(var1, var4 + var8, var5 + var9, var6).method_22913(this.id_10288, this.id_10289).method_39415(var7);
        var2.method_22918(var1, var4 + var8, var5, var6).method_22913(this.id_10288, this.Cls_402).method_39415(var7);
        return this.id_10290 * var3;
    }

    public float id_2877(float var1) {
        return this.id_10290 * var1;
    }

    public int id_10293() {
        return this.id_10286;
    }
}
