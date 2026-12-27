package us.m0vy.moondlc.m0vyguard;

import net.minecraft.class_4588;
import org.joml.Matrix4f;

public final class Cls_030 {
    private final int id_0886;
    private final float id_0887;
    private final float id_0888;
    private final float id_0889;
    private final float id_0890;
    private final float id_0891;
    private final float id_0892;
    private final float id_0893;
    private final float id_0894;

    public Cls_030(Cls_491 var1, float var2, float var3) {
        this.id_0886 = var1.unicode();
        this.id_0891 = var1.advance();
        Cls_308 var4 = var1.atlasBounds();
        if (var4 != null) {
            this.id_0887 = var4.left() / var2;
            this.id_0888 = var4.right() / var2;
            this.id_0889 = 1.0F - var4.top() / var3;
            this.id_0890 = 1.0F - var4.bottom() / var3;
        } else {
            this.id_0887 = this.id_0888 = this.id_0889 = this.id_0890 = 0.0F;
        }

        Cls_308 var5 = var1.planeBounds();
        if (var5 != null) {
            this.id_0893 = var5.right() - var5.left();
            this.id_0894 = var5.top() - var5.bottom();
            this.id_0892 = var5.top();
        } else {
            this.id_0893 = this.id_0894 = this.id_0892 = 0.0F;
        }
    }

    public int id_0895() {
        return this.id_0886;
    }

    public float id_0897(float var1) {
        return this.id_0891 * var1;
    }

    public float id_0898(Matrix4f var1, class_4588 var2, float var3, float var4, float var5, float var6, int var7) {
        var5 -= this.id_0892 * var3;
        float var8 = this.id_0893 * var3;
        float var9 = this.id_0894 * var3;
        var2.method_22918(var1, var4, var5, var6).method_22913(this.id_0887, this.id_0889).method_39415(var7);
        var2.method_22918(var1, var4, var5 + var9, var6).method_22913(this.id_0887, this.id_0890).method_39415(var7);
        var2.method_22918(var1, var4 + var8, var5 + var9, var6).method_22913(this.id_0888, this.id_0890).method_39415(var7);
        var2.method_22918(var1, var4 + var8, var5, var6).method_22913(this.id_0888, this.id_0889).method_39415(var7);
        return this.id_0891 * var3;
    }
}
