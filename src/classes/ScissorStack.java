package us.m0vy.moondlc.m0vyguard;

import java.util.ArrayDeque;
import java.util.Deque;
import net.minecraft.client.util.math.MatrixStack;
import org.joml.Matrix4f;
import org.lwjgl.opengl.GL11;

public final class ScissorStack implements WindowAccess {
    private static final Deque STACK = new ArrayDeque();

    private ScissorStack() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }

    public static void push(MatrixStack matrices, float x, float y, float width, float height) {
        Matrix4f matrix = matrices.peek().getPositionMatrix();
        MatrixClipRect rect = new MatrixClipRect(x, y, width, height).transform(matrix);
        push(rect);
    }

    public static int getStackCount() {
        return STACK.size();
    }

    @Deprecated
    public static void id_1513(float x, float y, float width, float height) {
        push(x, y, width, height);
    }

    private static MatrixClipRect computeMatrixClipRect(MatrixClipRect matrixClipRect, MatrixClipRect rect) {
        float x = Math.max(matrixClipRect.getX(), rect.getX());
        float y = Math.max(matrixClipRect.getY(), rect.getY());
        float var4 = Math.min(matrixClipRect.getRight(), rect.getRight());
        float var5 = Math.min(matrixClipRect.getBottom(), rect.getBottom());
        float width = Math.max(0.0F, var4 - x);
        float height = Math.max(0.0F, var5 - y);
        return new MatrixClipRect(x, y, width, height);
    }

    private static void push(MatrixClipRect rect) {
        if (!STACK.isEmpty()) {
            rect = computeMatrixClipRect((MatrixClipRect)STACK.peek(), rect);
        }

        STACK.push(rect);
        apply(rect);
    }

    public static void pop() {
        if (!STACK.isEmpty()) {
            STACK.pop();
        }

        if (!STACK.isEmpty()) {
            apply((MatrixClipRect)STACK.peek());
        } else {
            GL11.glDisable(3089);
        }
    }

    @Deprecated
    public static void id_1520(float x, float y, float width, float height, MatrixStack matrices) {
        if (matrices != null) {
            push(matrices, x, y, width, height);
        } else {
            push(x, y, width, height);
        }
    }

    public static void id_1521() {
        STACK.clear();
        GL11.glDisable(3089);
    }

    public static void push(float x, float y, float width, float height) {
        MatrixClipRect matrixClipRect = new MatrixClipRect(x, y, width, height);
        push(matrixClipRect);
    }

    public static void id_1522(Matrix4f matrix, float x, float y, float width, float height) {
        MatrixClipRect matrixClipRect = new MatrixClipRect(x, y, width, height);
        if (matrix != null) {
            matrixClipRect = matrixClipRect.transform(matrix);
        }

        push(matrixClipRect);
    }

    private static void apply(MatrixClipRect rect) {
        int framebufferHeight = WINDOW.getFramebufferHeight();
        double scaleFactor = WINDOW.getScaleFactor();
        float var4 = rect.x * (float)scaleFactor;
        float var5 = rect.y * (float)scaleFactor;
        float var6 = (rect.x + rect.width) * (float)scaleFactor;
        float var7 = (rect.y + rect.height) * (float)scaleFactor;
        int var8 = (int)Math.floor(var4);
        int var9 = (int)Math.floor(framebufferHeight - Math.ceil(var7) + 0.5);
        int var10 = (int)Math.max(0.0F, (int)Math.ceil(var6) - var8);
        int var11 = (int)Math.max(0.0F, (int)Math.ceil(var7) - (int)Math.floor(var5) - 1.0F);
        GL11.glEnable(3089);
        GL11.glScissor(var8, var9, var10, var11);
    }

    public static boolean id_1526() {
        return !STACK.isEmpty();
    }

    @Deprecated
    public static void id_1527(float x, float y, float width, float height, Matrix4f matrix) {
        id_1522(matrix, x, y, width, height);
    }

    @Deprecated
    public static void id_1528() {
        pop();
    }
}
