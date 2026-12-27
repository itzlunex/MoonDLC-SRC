package us.m0vy.moondlc.m0vyguard;

import net.minecraft.util.math.MatrixUtil;
import org.joml.Matrix4f;
import org.joml.Vector3f;

public class MatrixClipRect {
    public final float x;
    public final float y;
    public final float width;
    public final float height;

    public MatrixClipRect(float x, float y, float width, float height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    public MatrixClipRect transform(Matrix4f matrix) {
        if (MatrixUtil.isIdentity(matrix)) {
            return new MatrixClipRect(this.x, this.y, this.width, this.height);
        }

        Vector3f vector3f = new Vector3f(this.x, this.y, 0.0F);
        Vector3f vector3f2 = new Vector3f(this.x + this.width, this.y + this.height, 0.0F);
        matrix.transformPosition(vector3f);
        matrix.transformPosition(vector3f2);
        return new MatrixClipRect(vector3f.x, vector3f.y, vector3f2.x - vector3f.x, vector3f2.y - vector3f.y);
    }

    public float getBottom() {
        return this.y + this.height;
    }

    public float getX() {
        return this.x;
    }

    public float getRight() {
        return this.x + this.width;
    }

    public float getY() {
        return this.y;
    }
}
