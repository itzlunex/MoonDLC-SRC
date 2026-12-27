package us.m0vy.moondlc.m0vyguard;

import net.minecraft.client.render.Camera;
import net.minecraft.client.util.math.MatrixStack;
import org.joml.Matrix4f;

public class Render3DEvent extends Event {
    private final MatrixStack matrices;
    private final Matrix4f matrix;
    private final Matrix4f matrix2;
    private final Camera camera;
    private final float tickDelta;

    public Render3DEvent(MatrixStack matrixStack, Matrix4f positionMatrix, Matrix4f projectionMatrix, Camera camera, float tickDelta) {
        this.matrices = matrixStack;
        this.matrix = positionMatrix;
        this.matrix2 = projectionMatrix;
        this.camera = camera;
        this.tickDelta = tickDelta;
    }

    public Camera getCamera() {
        return this.camera;
    }

    public Matrix4f getMatrix() {
        return this.matrix;
    }

    public Matrix4f getMatrix2() {
        return this.matrix2;
    }

    public float getTickDelta() {
        return this.tickDelta;
    }

    public MatrixStack getMatrices() {
        return this.matrices;
    }
}
