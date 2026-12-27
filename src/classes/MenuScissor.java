package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import java.util.Stack;
import net.minecraft.client.util.math.MatrixStack;
import org.joml.Matrix4f;
import org.joml.Vector4f;

public class MenuScissor implements ClientHolder {
    private static Stack list = new Stack();

    public static void push(MatrixStack matrices, float x, float y, float w, float height2) {
        float scaleFactor = (float)mc.getWindow().getScaleFactor();
        int framebufferHeight = mc.getWindow().getFramebufferHeight();
        Matrix4f positionMatrix = matrices.peek().getPositionMatrix();
        Vector4f vector4f = new Vector4f(x, y, 0.0F, 1.0F);
        Vector4f vector4f2 = new Vector4f(x + w, y + height2, 0.0F, 1.0F);
        positionMatrix.transform(vector4f);
        positionMatrix.transform(vector4f2);
        float var10 = Math.min(vector4f.x(), vector4f2.x());
        float var11 = Math.min(vector4f.y(), vector4f2.y());
        float var12 = Math.max(vector4f.x(), vector4f2.x());
        float var13 = Math.max(vector4f.y(), vector4f2.y());
        int var14 = Math.round(var10 * scaleFactor);
        int var15 = Math.round(framebufferHeight - var13 * scaleFactor);
        int width = Math.round((var12 - var10) * scaleFactor);
        int height = Math.round((var13 - var11) * scaleFactor);
        matrices.push();
        ScissorRect scissorRect = new ScissorRect(var14, var15, width, height);
        if (!list.isEmpty()) {
            ScissorRect scissorRect2 = (ScissorRect)list.peek();
            int var20 = Math.max(scissorRect2.id_8036, scissorRect.id_8036);
            int var21 = Math.max(scissorRect2.id_8037, scissorRect.id_8037);
            int var22 = Math.min(scissorRect2.id_8036 + scissorRect2.width, scissorRect.id_8036 + scissorRect.width);
            int var23 = Math.min(scissorRect2.id_8037 + scissorRect2.height, scissorRect.id_8037 + scissorRect.height);
            scissorRect.id_8036 = var20;
            scissorRect.id_8037 = var21;
            scissorRect.width = Math.max(0, var22 - var20);
            scissorRect.height = Math.max(0, var23 - var21);
        }

        list.push(scissorRect);
        RenderSystem.enableScissor(scissorRect.id_8036, scissorRect.id_8037, scissorRect.width, scissorRect.height);
    }

    public static void pop(MatrixStack matrices) {
        if (!list.isEmpty()) {
            list.pop();
        }

        if (list.isEmpty()) {
            RenderSystem.disableScissor();
        } else {
            ScissorRect scissorRect = (ScissorRect)list.peek();
            RenderSystem.enableScissor(scissorRect.id_8036, scissorRect.id_8037, scissorRect.width, scissorRect.height);
        }

        matrices.pop();
    }
}
