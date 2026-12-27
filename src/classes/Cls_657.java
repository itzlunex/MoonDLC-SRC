package us.m0vy.moondlc.m0vyguard;

import net.minecraft.client.render.Camera;
import net.minecraft.client.util.math.MatrixStack;
import org.joml.Matrix4f;

public class Cls_657 extends Cls_395 {
    private final MatrixStack id_9285;
    private final Matrix4f id_7703;
    private final Matrix4f id_9956;
    private final Camera id_9957;
    private final float id_9958;

    public Cls_657(MatrixStack var1, Matrix4f var2, Matrix4f var3, Camera var4, float var5) {
        this.id_9285 = var1;
        this.id_7703 = var2;
        this.id_9956 = var3;
        this.id_9957 = var4;
        this.id_9958 = var5;
    }

    public Camera id_2095() {
        return this.id_9957;
    }

    public Matrix4f id_9959() {
        return this.id_7703;
    }

    public Matrix4f id_7095() {
        return this.id_9956;
    }

    public float id_0333() {
        return this.id_9958;
    }

    public MatrixStack id_0335() {
        return this.id_9285;
    }
}
