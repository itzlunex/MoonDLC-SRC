package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import net.minecraft.class_7837;
import org.joml.Matrix4f;
import org.joml.Vector3f;

public class Cls_612 {
    public final float id_1523;
    public final float id_1524;
    public final float id_1525;
    public final float Cls_183;

    public Cls_612(float var1, float var2, float var3, float var4) {
        this.id_1523 = var1;
        this.id_1524 = var2;
        this.id_1525 = var3;
        this.Cls_183 = var4;
    }



    public Cls_612 id_1510(Matrix4f var1) {
        if (class_7837.method_65174(var1)) {
            return new Cls_612(this.id_1523, this.id_1524, this.id_1525, this.Cls_183);
        }

        Vector3f var2 = new Vector3f(this.id_1523, this.id_1524, 0.0F);
        Vector3f var3 = new Vector3f(this.id_1523 + this.id_1525, this.id_1524 + this.Cls_183, 0.0F);
        var1.transformPosition(var2);
        var1.transformPosition(var3);
        return new Cls_612(var2.x, var2.y, var3.x - var2.x, var3.y - var2.y);
    }

    public float id_1518() {
        return this.id_1524 + this.Cls_183;
    }

    public float id_1515() {
        return this.id_1523;
    }

    public float id_1517() {
        return this.id_1523 + this.id_1525;
    }

    public float id_1516() {
        return this.id_1524;
    }
}
