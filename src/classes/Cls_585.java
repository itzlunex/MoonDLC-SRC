package us.m0vy.moondlc.m0vyguard;

import net.minecraft.class_4588;
import org.joml.Matrix4f;

public final class Cls_585 {
    private final int id_3185;
    private final float id_9297;
    private final float id_9298;
    private final float id_4328;
    private final float id_9299;
    private final float id_9300;
    private final float id_9301;
    private final float id_4263;
    private final float id_4602;

    public Cls_585(Cls_666 var1, float var2, float var3) {
        this.id_3185 = var1.unicode();
        this.id_9300 = var1.advance();
        Cls_081 var4 = var1.atlasBounds();
        if (var4 != null) {
            this.id_9297 = var4.left() / var2;
            this.id_9298 = var4.right() / var2;
            this.id_4328 = 1.0F - var4.top() / var3;
            this.id_9299 = 1.0F - var4.bottom() / var3;
        } else {
            this.id_9297 = this.id_9298 = this.id_4328 = this.id_9299 = 0.0F;
        }

        Cls_081 var5 = var1.planeBounds();
        if (var5 != null) {
            this.id_4263 = var5.right() - var5.left();
            this.id_4602 = var5.top() - var5.bottom();
            this.id_9301 = var5.top();
        } else {
            this.id_4263 = this.id_4602 = this.id_9301 = 0.0F;
        }
    }

    public int id_6498() {
        return this.id_3185;
    }

    private static String[] vkmpo63t93(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    public float id_9302(float var1) {
        return this.id_9300 * var1;
    }

    public float id_9303(Matrix4f var1, class_4588 var2, float var3, float var4, float var5, float var6, int var7) {
        var5 -= this.id_9301 * var3;
        float var8 = this.id_4263 * var3;
        float var9 = this.id_4602 * var3;
        var2.method_22918(var1, var4, var5, var6).method_22913(this.id_9297, this.id_4328).method_39415(var7);
        var2.method_22918(var1, var4, var5 + var9, var6).method_22913(this.id_9297, this.id_9299).method_39415(var7);
        var2.method_22918(var1, var4 + var8, var5 + var9, var6).method_22913(this.id_9298, this.id_9299).method_39415(var7);
        var2.method_22918(var1, var4 + var8, var5, var6).method_22913(this.id_9298, this.id_4328).method_39415(var7);
        return this.id_9300 * var3;
    }
}
